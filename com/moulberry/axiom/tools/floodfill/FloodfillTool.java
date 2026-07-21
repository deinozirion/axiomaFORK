/*     */ package com.moulberry.axiom.tools.floodfill;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.magic_select.MagicSelectionTask;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import imgui.ImGui;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Future;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3611;
/*     */ import net.minecraft.class_3612;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class FloodfillTool implements Tool {
/*  43 */   private ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*     */   
/*  45 */   private class_2338 lastFloodedBlockPos = null;
/*  46 */   private class_2338 justAppliedBlockPos = null;
/*     */ 
/*     */   
/*  49 */   private final float[] limit = new float[] { 100000.0F };
/*     */   
/*     */   private boolean propagateUp = false;
/*     */   
/*     */   private boolean propagateDown = true;
/*     */   private boolean propagateHorizontal = true;
/*     */   private boolean propagateCorners = false;
/*  56 */   private Future<FloodfillTask> livePreviewFuture = null;
/*     */ 
/*     */   
/*     */   public void reset() {
/*  60 */     this.lastFloodedBlockPos = null;
/*     */     
/*  62 */     this.region.clear();
/*     */     
/*  64 */     if (this.livePreviewFuture != null) {
/*  65 */       this.livePreviewFuture.cancel(true);
/*  66 */       this.livePreviewFuture = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  72 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  74 */         rightClick();
/*  75 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/*  78 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void rightClick() {
/*     */     FloodfillTask task;
/*  84 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/*  85 */     if (result == null) {
/*     */       return;
/*     */     }
/*     */     
/*  89 */     class_2338 offset = result.getBlockPos().method_10093(result.getDirection());
/*  90 */     if (offset.equals(this.justAppliedBlockPos)) {
/*     */       return;
/*     */     }
/*  93 */     this.justAppliedBlockPos = offset;
/*     */     
/*  95 */     class_2680 activeBlock = Tool.getActiveBlock();
/*  96 */     boolean isWater = (activeBlock == class_2246.field_10382.method_9564());
/*     */ 
/*     */     
/*  99 */     if (isWater) {
/* 100 */       task = new FloodfillWaterTask(new PositionSet(), (class_1937)(class_310.method_1551()).field_1687, offset, getPropagationFlags());
/*     */     } else {
/* 102 */       task = new FloodfillTask(new PositionSet(), (class_1937)(class_310.method_1551()).field_1687, offset, getPropagationFlags());
/*     */     } 
/* 104 */     task.fill((int)this.limit[0]);
/*     */     
/* 106 */     PositionSet positionSet = task.positionSet;
/*     */     
/* 108 */     if (positionSet.count() <= 0)
/*     */       return; 
/* 110 */     class_638 world = (class_310.method_1551()).field_1687;
/* 111 */     if (world == null)
/*     */       return; 
/* 113 */     BlockBuffer setOperation = new BlockBuffer();
/* 114 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 116 */     IntWrapper count = new IntWrapper();
/*     */     
/* 118 */     positionSet.forEachChunk((cx, cy, cz, data) -> {
/*     */           if (cy < world.method_32891() || cy > world.method_31597()) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2818 chunk = (class_2818)world.method_8402(cx, cz, class_2806.field_12803, false);
/*     */           
/*     */           if (chunk == null) {
/*     */             return;
/*     */           }
/*     */           class_2826 section = chunk.method_38259(world.method_31603(cy));
/*     */           class_2841<class_2680> container = section.method_12265();
/*     */           int wcx = cx * 16;
/*     */           int wcy = cy * 16;
/*     */           int wcz = cz * 16;
/*     */           int index = 0;
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               short line = data[index++];
/*     */               if (line != 0) {
/*     */                 for (int x = 0; x < 16; x++) {
/*     */                   if ((line & 1 << x) != 0) {
/*     */                     class_2680 oldBlock = (class_2680)container.method_12321(x, y, z);
/*     */                     if (oldBlock.method_26204() != class_2246.field_10243 && (!isWater || !oldBlock.method_26227().method_39360((class_3611)class_3612.field_15910))) {
/*     */                       class_2680 to;
/*     */                       if (isWater && oldBlock.method_28498((class_2769)class_2741.field_12508)) {
/*     */                         to = (class_2680)oldBlock.method_11657((class_2769)class_2741.field_12508, Boolean.valueOf(true));
/*     */                       } else {
/*     */                         to = activeBlock;
/*     */                       } 
/*     */                       if (to != oldBlock) {
/*     */                         count.value++;
/*     */                         setOperation.set(wcx + x, wcy + y, wcz + z, to);
/*     */                         previousBlocksForUndo.set(wcx + x, wcy + y, wcz + z, oldBlock);
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           } 
/*     */         });
/* 160 */     if (count.value == 0)
/*     */       return; 
/* 162 */     String countString = NumberFormat.getInstance().format(count.value);
/* 163 */     String historyDescription = AxiomI18n.get("axiom.history_description.floodfilled", new Object[] { countString });
/* 164 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, offset, historyDescription, 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 169 */     if (Tool.getLookDirection() == null) {
/* 170 */       Selection.render(camera, time, matrices, projection, 7);
/*     */       return;
/*     */     } 
/* 173 */     Selection.render(camera, time, matrices, projection, 4);
/*     */ 
/*     */     
/* 176 */     if (this.livePreviewFuture != null && this.livePreviewFuture.isDone()) {
/*     */       try {
/* 178 */         FloodfillTask task = this.livePreviewFuture.get();
/* 179 */         this.region.clear();
/* 180 */         Objects.requireNonNull(this.region); task.positionSet.forEach(this.region::add);
/* 181 */       } catch (InterruptedException|java.util.concurrent.ExecutionException e) {
/* 182 */         throw new RuntimeException(e);
/*     */       } 
/* 184 */       this.livePreviewFuture = null;
/*     */     } 
/*     */     
/* 187 */     if (this.livePreviewFuture == null) {
/* 188 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 189 */       if (result == null) {
/*     */         return;
/*     */       }
/*     */       
/* 193 */       class_2338 offset = result.getBlockPos().method_10093(result.getDirection());
/*     */       
/* 195 */       if (offset.equals(this.justAppliedBlockPos)) {
/*     */         return;
/*     */       }
/* 198 */       this.justAppliedBlockPos = null;
/*     */ 
/*     */       
/* 201 */       if (!offset.equals(this.lastFloodedBlockPos)) {
/* 202 */         FloodfillTask task; this.lastFloodedBlockPos = offset;
/*     */         
/* 204 */         if (Tool.getActiveBlock() == class_2246.field_10382.method_9564()) {
/* 205 */           task = new FloodfillWaterTask(new PositionSet(), (class_1937)(class_310.method_1551()).field_1687, offset, getPropagationFlags());
/*     */         } else {
/* 207 */           task = new FloodfillTask(new PositionSet(), (class_1937)(class_310.method_1551()).field_1687, offset, getPropagationFlags());
/*     */         } 
/* 209 */         this.livePreviewFuture = Tool.sharedPoolThreadExecutor.submit(() -> {
/*     */               task.fill((int)this.limit[0]);
/*     */               
/*     */               return task;
/*     */             });
/*     */       } 
/*     */     } 
/* 216 */     this.region.render(camera, class_243.field_1353, matrices, projection, time, 1);
/*     */   }
/*     */   
/*     */   private int getPropagationFlags() {
/* 220 */     int flags = 0;
/* 221 */     if (this.propagateUp) {
/* 222 */       flags |= MagicSelectionTask.PROPAGATION_FLAG_UP;
/*     */     }
/* 224 */     if (this.propagateDown) {
/* 225 */       flags |= MagicSelectionTask.PROPAGATION_FLAG_DOWN;
/*     */     }
/* 227 */     if (this.propagateHorizontal) {
/* 228 */       flags |= MagicSelectionTask.PROPAGATION_FLAG_HORIZONTAL;
/*     */     }
/* 230 */     if (this.propagateCorners) {
/* 231 */       flags |= MagicSelectionTask.PROPAGATION_FLAG_CORNERS;
/*     */     }
/* 233 */     return flags;
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 238 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.floodfill"));
/*     */     
/* 240 */     ImGui.sliderFloat(AxiomI18n.get("axiom.tool.generic.limit"), this.limit, 2.0F, 1.0E7F, "%'.0f", 32);
/*     */ 
/*     */ 
/*     */     
/* 244 */     if (ImGui.checkbox("Up", this.propagateUp)) {
/* 245 */       this.propagateUp = !this.propagateUp;
/*     */     }
/* 247 */     ImGui.sameLine();
/* 248 */     if (ImGui.checkbox("Down", this.propagateDown)) {
/* 249 */       this.propagateDown = !this.propagateDown;
/*     */     }
/*     */     
/* 252 */     if (ImGui.checkbox("Horizontal", this.propagateHorizontal)) {
/* 253 */       this.propagateHorizontal = !this.propagateHorizontal;
/*     */     }
/* 255 */     if (!this.propagateHorizontal) {
/* 256 */       this.propagateCorners = false;
/*     */     } else {
/* 258 */       ImGui.sameLine();
/* 259 */       if (ImGui.checkbox("Corners", this.propagateCorners)) {
/* 260 */         this.propagateCorners = !this.propagateCorners;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 267 */     return AxiomI18n.get("axiom.tool.floodfill");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 272 */     tag.method_10569("Limit", (int)this.limit[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 277 */     this.limit[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Limit", 100000);
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 282 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 287 */     return "floodfill";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 292 */     return EnumSet.of(AxiomPermission.TOOL_FLOODFILL, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\floodfill\FloodfillTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */