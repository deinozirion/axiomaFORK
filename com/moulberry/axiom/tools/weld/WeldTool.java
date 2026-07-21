/*     */ package com.moulberry.axiom.tools.weld;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.ConcurrentLevelPredicateSet;
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.GaussianBlurTable;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ExecutionException;
/*     */ import java.util.concurrent.Future;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4970;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class WeldTool implements Tool {
/*     */   private boolean usingTool = false;
/*  52 */   private final Position2FloatMap weights = new Position2FloatMap();
/*  53 */   protected GaussianBlurTable blurTable = null;
/*  54 */   protected ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  55 */   protected final ChunkedBooleanRegion removeRegion = new ChunkedBooleanRegion();
/*  56 */   protected ConcurrentLevelPredicateSet blocksMotionPredicateSet = null;
/*  57 */   protected final List<Future<Position2FloatMap>> futures = new ArrayList<>();
/*     */   
/*  59 */   private AsyncToolPathProvider pathProvider = null;
/*  60 */   private PositionSet inputSet = new PositionSet();
/*     */ 
/*     */   
/*  63 */   private final BrushWidget brushWidget = new BrushWidget();
/*  64 */   private final float[] blurStddev = new float[] { 2.0F };
/*  65 */   protected final float[] threshold = new float[] { 0.1F };
/*  66 */   private final PresetWidget presetWidget = new PresetWidget(this, "weld");
/*     */   
/*     */   private boolean replaceSolidBlocks = false;
/*  69 */   private static final class_2680 AIR = class_2246.field_10124.method_9564();
/*     */ 
/*     */   
/*     */   public void reset() {
/*  73 */     if (this.usingTool) {
/*  74 */       ChunkRenderOverrider.INSTANCE.release("Weld Tool");
/*  75 */       this.usingTool = false;
/*     */     } 
/*  77 */     for (Future<?> future : this.futures) {
/*  78 */       future.cancel(true);
/*     */     }
/*  80 */     this.futures.clear();
/*  81 */     this.blurTable = null;
/*  82 */     this.weights.clear();
/*  83 */     this.chunkedBlockRegion = null;
/*  84 */     this.removeRegion.clear();
/*  85 */     if (this.pathProvider != null) {
/*  86 */       this.pathProvider.close();
/*  87 */       this.pathProvider = null;
/*     */     } 
/*  89 */     this.blocksMotionPredicateSet = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  94 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  96 */         reset();
/*  97 */         this.blurTable = new GaussianBlurTable(this.blurStddev[0], 0.01F);
/*  98 */         if (this.blurTable.isSingleValued()) {
/*  99 */           this.blurTable = null;
/* 100 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         
/* 103 */         this.usingTool = true;
/* 104 */         ChunkRenderOverrider.INSTANCE.acquire("Weld Tool");
/* 105 */         this.chunkedBlockRegion = new ChunkedBlockRegion();
/* 106 */         this.blocksMotionPredicateSet = new ConcurrentLevelPredicateSet((class_1937)(class_310.method_1551()).field_1687, class_4970.class_4971::method_51366);
/* 107 */         this.pathProvider = new AsyncToolPathProvider((AsyncToolPather)new AsyncToolPatherUnique(this.brushWidget.getBrushShape(), (x, y, z) -> this.inputSet.add(x, y, z)));
/*     */ 
/*     */         
/* 110 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 113 */         if (this.usingTool) {
/* 114 */           reset();
/* 115 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 119 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 124 */     if (!this.usingTool) {
/* 125 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 126 */       if (result == null) {
/* 127 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 131 */       Selection.render(camera, time, matrices, projection, 4);
/* 132 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 1);
/* 133 */     } else if (Tool.cancelUsing()) {
/* 134 */       reset();
/* 135 */     } else if (!Tool.isMouseDown(1)) {
/* 136 */       this.pathProvider.finish();
/* 137 */       addInputsToTool();
/*     */       
/* 139 */       float threshold = this.threshold[0];
/* 140 */       class_2680 block = Tool.getActiveBlock();
/* 141 */       for (Future<Position2FloatMap> future : this.futures) {
/*     */         try {
/* 143 */           Position2FloatMap map = future.get();
/* 144 */           if (map != null) {
/* 145 */             map.forEachEntry((x, y, z, v) -> {
/*     */                   float newValue = this.weights.add(x, y, z, v);
/*     */                   if (newValue >= threshold && newValue - v < threshold) {
/*     */                     this.chunkedBlockRegion.addBlock(x, y, z, block);
/*     */                   }
/*     */                 });
/*     */           }
/* 152 */         } catch (ExecutionException|InterruptedException e) {
/* 153 */           throw new RuntimeException(e);
/*     */         } 
/*     */       } 
/* 156 */       String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/* 157 */       String historyDescription = AxiomI18n.get("axiom.history_description.welded", new Object[] { countString });
/* 158 */       RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/* 159 */       reset();
/*     */     } else {
/* 161 */       class_638 level = (class_310.method_1551()).field_1687;
/* 162 */       if (level == null) {
/* 163 */         reset();
/*     */         return;
/*     */       } 
/* 166 */       Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 168 */       if (this.futures.size() > 0) {
/* 169 */         Iterator<Future<Position2FloatMap>> iterator = this.futures.iterator();
/* 170 */         float threshold = this.threshold[0];
/* 171 */         class_2680 block = Tool.getActiveBlock();
/* 172 */         while (iterator.hasNext()) {
/* 173 */           Future<Position2FloatMap> future = iterator.next();
/*     */           
/* 175 */           if (future.isDone()) {
/*     */             try {
/* 177 */               Position2FloatMap map = future.get();
/* 178 */               if (map != null) {
/* 179 */                 if (!block.method_26216()) {
/* 180 */                   map.forEachEntry((x, y, z, v) -> {
/*     */                         float newValue = this.weights.add(x, y, z, v);
/*     */                         if (newValue >= threshold && newValue - v < threshold) {
/*     */                           this.chunkedBlockRegion.addBlock(x, y, z, block);
/*     */                           ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, AIR);
/*     */                           if (block == AIR) {
/*     */                             this.removeRegion.add(x, y, z);
/*     */                           }
/*     */                         } 
/*     */                       });
/*     */                 } else {
/* 191 */                   map.forEachEntry((x, y, z, v) -> {
/*     */                         float newValue = this.weights.add(x, y, z, v);
/*     */                         if (newValue >= threshold && newValue - v < threshold) {
/*     */                           this.chunkedBlockRegion.addBlock(x, y, z, block);
/*     */                         }
/*     */                       });
/*     */                 } 
/*     */               }
/* 199 */             } catch (ExecutionException|InterruptedException e) {
/* 200 */               throw new RuntimeException(e);
/*     */             } 
/* 202 */             iterator.remove();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 207 */       updateTool();
/*     */       
/* 209 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 210 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/* 211 */       this.removeRegion.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateTool() {
/* 216 */     this.pathProvider.update();
/* 217 */     addInputsToTool();
/*     */   }
/*     */   
/*     */   private void addInputsToTool() {
/* 221 */     if (!this.inputSet.isEmpty()) {
/* 222 */       PositionSet input = this.inputSet;
/* 223 */       this.inputSet = new PositionSet();
/*     */       
/* 225 */       Future<Position2FloatMap> future = Tool.sharedPoolThreadExecutor.submit(() -> updateToolTask(input, new ConcurrentLevelPredicateSet(this.blocksMotionPredicateSet), this.blurTable));
/*     */ 
/*     */       
/* 228 */       this.futures.add(future);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected Position2FloatMap updateToolTask(PositionSet input, ConcurrentLevelPredicateSet blocksMotionPredicateSet, GaussianBlurTable blurTable) {
/* 233 */     float[] table = blurTable.getTable();
/* 234 */     int radius = table.length / 2;
/* 235 */     if (radius == 0) throw new FaultyImplementationError();
/*     */     
/* 237 */     MaskElement sourceMaskElement = MaskManager.getSourceMask();
/* 238 */     MaskElement destMaskElement = MaskManager.getDestMask();
/* 239 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*     */     
/* 241 */     Position2FloatMap smoothedX = new Position2FloatMap();
/* 242 */     input.forEach((x, y, z) -> {
/*     */           if (sourceMaskElement.test(maskContext.reset(), x, y, z) && blocksMotionPredicateSet.contains(x, y, z))
/*     */             for (int i = -radius; i <= radius; i++) {
/*     */               smoothedX.add(x + i, y, z, table[i + radius]);
/*     */             } 
/*     */         });
/* 248 */     Position2FloatMap smoothedZ = new Position2FloatMap();
/* 249 */     smoothedX.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             smoothedZ.add(x, y, z + i, v * table[i + radius]); 
/*     */         });
/* 253 */     Position2FloatMap output = new Position2FloatMap();
/* 254 */     smoothedZ.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++) {
/*     */             if (destMaskElement.test(maskContext.reset(), x, y + i, z) && (this.replaceSolidBlocks || !blocksMotionPredicateSet.contains(x, y + i, z))) {
/*     */               output.add(x, y + i, z, v * table[i + radius]);
/*     */             }
/*     */           } 
/*     */         });
/* 261 */     return output;
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 266 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 267 */     boolean changed = this.brushWidget.displayImgui();
/*     */     
/* 269 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.smoothing_options"));
/* 270 */     changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.weld.strength"), this.blurStddev, 0.75F, 10.0F, "%.2f", 32);
/*     */     
/* 272 */     changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.weld.threshold"), this.threshold, 0.01F, 1.0F, "%.2f", 32);
/*     */ 
/*     */     
/* 275 */     ImGuiHelper.separatorWithText("Other");
/* 276 */     if (ImGui.checkbox("Replace Solid Blocks", this.replaceSolidBlocks)) {
/* 277 */       this.replaceSolidBlocks = !this.replaceSolidBlocks;
/*     */     }
/*     */     
/* 280 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 281 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 286 */     if (!this.usingTool) return null; 
/* 287 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 292 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 297 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 302 */     return AxiomI18n.get("axiom.tool.weld");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 307 */     this.brushWidget.writeSettings(tag);
/* 308 */     tag.method_10548("SmoothStrength", this.blurStddev[0]);
/* 309 */     tag.method_10548("SmoothThreshold", this.threshold[0]);
/* 310 */     tag.method_10556("ReplaceSolidBlocks", this.replaceSolidBlocks);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 315 */     this.brushWidget.loadSettings(tag);
/* 316 */     this.blurStddev[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "SmoothStrength", 2.0F);
/* 317 */     this.threshold[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "SmoothThreshold", 0.1F);
/* 318 */     this.replaceSolidBlocks = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "ReplaceSolidBlocks", false);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 323 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 328 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 333 */     return "weld";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 338 */     return 74;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 343 */     return EnumSet.of(AxiomPermission.TOOL_WELD, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\weld\WeldTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */