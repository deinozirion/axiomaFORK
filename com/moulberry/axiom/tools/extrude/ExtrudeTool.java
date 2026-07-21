/*     */ package com.moulberry.axiom.tools.extrude;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Future;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class ExtrudeTool
/*     */   implements Tool
/*     */ {
/*  33 */   private ChunkedBooleanRegion shrinkRegion = new ChunkedBooleanRegion();
/*  34 */   private ChunkedBlockRegion expandRegion = new ChunkedBlockRegion();
/*     */ 
/*     */   
/*  37 */   private class_2338 lastHoveredBlockPos = null;
/*  38 */   private class_2350 lastHoveredDirection = null;
/*  39 */   private long lastUseMillis = 0L;
/*     */   
/*     */   private boolean shrink = false;
/*     */   
/*     */   private boolean displace = false;
/*  44 */   private int[] compareMode = new int[] { 0 };
/*  45 */   private final float[] limit = new float[] { 100000.0F };
/*  46 */   private int[] count = new int[] { 1 };
/*     */   
/*     */   private boolean corners = false;
/*  49 */   private Future<Object> livePreviewFuture = null;
/*     */ 
/*     */   
/*     */   public void reset() {
/*  53 */     this.lastHoveredBlockPos = null;
/*  54 */     this.lastHoveredDirection = null;
/*  55 */     this.lastUseMillis = System.currentTimeMillis();
/*     */     
/*  57 */     this.expandRegion.clear();
/*  58 */     this.shrinkRegion.clear();
/*     */     
/*  60 */     if (this.livePreviewFuture != null) {
/*  61 */       this.livePreviewFuture.cancel(true);
/*  62 */       this.livePreviewFuture = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  68 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  70 */         rightClick();
/*  71 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/*  74 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rightClick() {
/*  80 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/*  81 */     if (result == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  86 */     class_638 world = (class_310.method_1551()).field_1687;
/*  87 */     if (this.shrink) {
/*  88 */       ExtrudeShrinkTask task = new ExtrudeShrinkTask((class_1937)world, result.getBlockPos(), result.getDirection(), this.compareMode[0], true, this.displace, this.count[0], this.corners);
/*     */       
/*  90 */       task.perform((int)this.limit[0]);
/*  91 */       String countString = NumberFormat.getInstance().format(task.chunkedBlockRegion.count());
/*  92 */       String historyDescription = AxiomI18n.get("axiom.history_description.extrude_tool", new Object[] { countString });
/*  93 */       RegionHelper.pushBlockRegionChange(task.chunkedBlockRegion, historyDescription);
/*     */     } else {
/*  95 */       ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */       
/*  97 */       ExtrudeExpandTask task = new ExtrudeExpandTask((class_1937)world, result.getBlockPos(), result.getDirection(), this.compareMode[0], this.displace, this.count[0], this.corners);
/*  98 */       task.perform((int)this.limit[0]);
/*  99 */       Objects.requireNonNull(chunkedBlockRegion); task.expandBlocks.forEachEntry(chunkedBlockRegion::addBlock);
/*     */       
/* 101 */       String countString = NumberFormat.getInstance().format(chunkedBlockRegion.count());
/* 102 */       String historyDescription = AxiomI18n.get("axiom.history_description.extrude_tool", new Object[] { countString });
/* 103 */       RegionHelper.pushBlockRegionChange(chunkedBlockRegion, historyDescription);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 109 */     if (Tool.getLookDirection() == null) {
/* 110 */       Selection.render(camera, time, matrices, projection, 7);
/*     */       return;
/*     */     } 
/* 113 */     Selection.render(camera, time, matrices, projection, 4);
/*     */ 
/*     */     
/* 116 */     if (this.livePreviewFuture != null && this.livePreviewFuture.isDone()) {
/*     */       try {
/* 118 */         Object extrudeTask = this.livePreviewFuture.get();
/* 119 */         if (extrudeTask instanceof ExtrudeExpandTask) { ExtrudeExpandTask extrudeExpandTask = (ExtrudeExpandTask)extrudeTask;
/* 120 */           if (!this.shrink) {
/* 121 */             this.lastHoveredDirection = extrudeExpandTask.direction;
/* 122 */             this.lastHoveredBlockPos = extrudeExpandTask.initialPosition;
/*     */             
/* 124 */             this.expandRegion.clear();
/* 125 */             Objects.requireNonNull(this.expandRegion); extrudeExpandTask.expandBlocks.forEachEntry(this.expandRegion::addBlockWithoutDirty);
/* 126 */             this.expandRegion.dirtyAll();
/*     */           }  }
/* 128 */         else if (extrudeTask instanceof ExtrudeShrinkTask) { ExtrudeShrinkTask extrudeShrinkTask = (ExtrudeShrinkTask)extrudeTask;
/* 129 */           if (this.shrink) {
/* 130 */             this.lastHoveredDirection = extrudeShrinkTask.direction;
/* 131 */             this.lastHoveredBlockPos = extrudeShrinkTask.initialPosition;
/*     */             
/* 133 */             this.shrinkRegion.clear();
/* 134 */             Objects.requireNonNull(this.shrinkRegion); extrudeShrinkTask.shrinkBlocks.forEach(this.shrinkRegion::add);
/*     */           }
/*     */            }
/*     */       
/* 138 */       } catch (InterruptedException|java.util.concurrent.ExecutionException e) {
/* 139 */         throw new RuntimeException(e);
/*     */       } 
/* 141 */       this.livePreviewFuture = null;
/*     */     } 
/*     */     
/* 144 */     if (this.livePreviewFuture == null) {
/* 145 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 146 */       if (result == null) {
/*     */         return;
/*     */       }
/*     */       
/* 150 */       if (!result.getDirection().equals(this.lastHoveredDirection)) {
/* 151 */         updateSelectedBlocks(result);
/* 152 */       } else if (!result.getBlockPos().equals(this.lastHoveredBlockPos)) {
/* 153 */         updateSelectedBlocks(result);
/*     */       } 
/*     */     } 
/*     */     
/* 157 */     if (this.shrink) {
/* 158 */       this.shrinkRegion.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*     */     } else {
/* 160 */       long sinceLastUse = System.currentTimeMillis() - this.lastUseMillis;
/*     */       
/* 162 */       if (sinceLastUse > 1000000.0D) {
/* 163 */         this.lastUseMillis = System.currentTimeMillis() - 2000L;
/*     */       }
/*     */       
/* 166 */       float opacity = (float)Math.sin(((float)sinceLastUse / 400.0F - 3.429F));
/*     */       
/* 168 */       if (sinceLastUse > 0L && sinceLastUse < 2000L) {
/* 169 */         this.expandRegion.render(camera, class_243.field_1353, matrices, projection, (float)sinceLastUse / 2000.0F, 0.75F - opacity * 0.5F);
/*     */       } else {
/* 171 */         this.expandRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.75F - opacity * 0.5F);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateSelectedBlocks(RayCaster.RaycastResult result) {
/* 177 */     class_638 world = (class_310.method_1551()).field_1687;
/* 178 */     if (this.shrink) {
/* 179 */       ExtrudeShrinkTask task = new ExtrudeShrinkTask((class_1937)world, result.getBlockPos(), result.getDirection(), this.compareMode[0], false, false, this.count[0], this.corners);
/*     */       
/* 181 */       this.livePreviewFuture = Tool.sharedPoolThreadExecutor.submit(() -> {
/*     */             task.perform((int)this.limit[0]);
/*     */             return task;
/*     */           });
/*     */     } else {
/* 186 */       ExtrudeExpandTask task = new ExtrudeExpandTask((class_1937)world, result.getBlockPos(), result.getDirection(), this.compareMode[0], false, this.count[0], this.corners);
/* 187 */       this.livePreviewFuture = Tool.sharedPoolThreadExecutor.submit(() -> {
/*     */             task.perform((int)this.limit[0]);
/*     */             return task;
/*     */           });
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 196 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.extrude.mode"));
/*     */     
/* 198 */     int newShrink = -1;
/* 199 */     if (!this.shrink) ImGui.beginDisabled(); 
/* 200 */     if (ImGui.button(AxiomI18n.get("axiom.tool.extrude.mode.expand"))) newShrink = 0; 
/* 201 */     if (!this.shrink) ImGui.endDisabled(); 
/* 202 */     ImGui.sameLine();
/* 203 */     if (this.shrink) ImGui.beginDisabled(); 
/* 204 */     if (ImGui.button(AxiomI18n.get("axiom.tool.extrude.mode.shrink"))) newShrink = 1; 
/* 205 */     if (this.shrink) ImGui.endDisabled();
/*     */     
/* 207 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.extrude.displace"), this.displace)) {
/* 208 */       this.displace = !this.displace;
/*     */     }
/* 210 */     ImGui.sameLine();
/* 211 */     if (this.shrink) {
/* 212 */       ImGuiHelper.helpMarker(AxiomI18n.get("axiom.tool.extrude.displace_shrink_description"));
/*     */     } else {
/* 214 */       ImGuiHelper.helpMarker(AxiomI18n.get("axiom.tool.extrude.displace_expand_description"));
/*     */     } 
/*     */     
/* 217 */     if (newShrink != -1) {
/* 218 */       this.shrink = (newShrink == 1);
/* 219 */       if (this.shrink) {
/* 220 */         this.expandRegion.clear();
/*     */       } else {
/* 222 */         this.shrinkRegion.clear();
/*     */       } 
/* 224 */       if (this.livePreviewFuture != null) {
/* 225 */         this.livePreviewFuture.cancel(true);
/* 226 */         this.livePreviewFuture = null;
/*     */       } 
/*     */     } 
/*     */     
/* 230 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.extrude"));
/*     */     
/* 232 */     ImGuiHelper.Label compare = ImGuiHelper.translateLabel("axiom.tool.magic_select.compare_mode");
/* 233 */     ImGuiHelper.Label limit = ImGuiHelper.translateLabel("axiom.tool.generic.limit");
/* 234 */     ImGuiHelper.LabelPosition labelPosition = ImGuiHelper.calcLabelPosition(new ImGuiHelper.Label[] { compare, limit });
/*     */     
/* 236 */     ImGuiHelper.drawLabelledWidget(compare, labelPosition, label -> ImGuiHelper.combo(label, this.compareMode, new String[] { AxiomI18n.get("axiom.tool.magic_select.compare_block"), AxiomI18n.get("axiom.tool.magic_select.compare_blockstate"), AxiomI18n.get("axiom.tool.magic_select.compare_solid"), AxiomI18n.get("axiom.tool.magic_select.compare_any") }));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 243 */     ImGuiHelper.drawLabelledWidget(limit, labelPosition, label -> ImGui.sliderFloat(label, this.limit, 2.0F, 1.0E7F, "%'.0f", 32));
/*     */ 
/*     */     
/* 246 */     if (!this.displace) {
/* 247 */       ImGui.sliderInt("Count", this.count, 1, 32);
/*     */     }
/* 249 */     if (ImGui.checkbox("Corners", this.corners)) {
/* 250 */       this.corners = !this.corners;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 256 */     return AxiomI18n.get("axiom.tool.extrude");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 261 */     tag.method_10556("Shrink", this.shrink);
/* 262 */     tag.method_10556("Displace", this.displace);
/* 263 */     tag.method_10569("Compare", this.compareMode[0]);
/* 264 */     tag.method_10569("Limit", (int)this.limit[0]);
/* 265 */     tag.method_10569("Count", this.count[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 270 */     this.shrink = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "Shrink", false);
/* 271 */     this.displace = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "Displace", false);
/* 272 */     this.compareMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Compare", 0);
/* 273 */     this.limit[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Limit", 100000);
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 278 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 283 */     return "extrude";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 288 */     return 89;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 293 */     return EnumSet.of(AxiomPermission.TOOL_EXTRUDE, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\extrude\ExtrudeTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */