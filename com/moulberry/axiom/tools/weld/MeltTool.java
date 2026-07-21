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
/*     */ import net.minecraft.class_2338;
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
/*     */ public class MeltTool implements Tool {
/*     */   private boolean usingTool = false;
/*  53 */   private final Position2FloatMap weights = new Position2FloatMap();
/*  54 */   protected GaussianBlurTable blurTable = null;
/*  55 */   protected ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  56 */   protected final ChunkedBooleanRegion removeRegion = new ChunkedBooleanRegion();
/*  57 */   protected ConcurrentLevelPredicateSet blocksMotionPredicateSet = null;
/*  58 */   protected final List<Future<Position2FloatMap>> futures = new ArrayList<>();
/*     */   
/*  60 */   private AsyncToolPathProvider pathProvider = null;
/*  61 */   private PositionSet inputSet = new PositionSet();
/*     */ 
/*     */   
/*  64 */   private final BrushWidget brushWidget = new BrushWidget();
/*  65 */   private final float[] blurStddev = new float[] { 2.0F };
/*  66 */   protected final float[] threshold = new float[] { 0.1F };
/*  67 */   private final PresetWidget presetWidget = new PresetWidget(this, "melt");
/*     */   
/*  69 */   private static final class_2680 AIR = class_2246.field_10124.method_9564();
/*     */ 
/*     */   
/*     */   public void reset() {
/*  73 */     if (this.usingTool) {
/*  74 */       ChunkRenderOverrider.INSTANCE.release("Melt Tool");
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
/* 104 */         ChunkRenderOverrider.INSTANCE.acquire("Melt Tool");
/* 105 */         this.chunkedBlockRegion = new ChunkedBlockRegion();
/* 106 */         this.blocksMotionPredicateSet = new ConcurrentLevelPredicateSet((class_1937)(class_310.method_1551()).field_1687, class_4970.class_4971::method_51366);
/* 107 */         this.pathProvider = new AsyncToolPathProvider((AsyncToolPather)new AsyncToolPatherUnique(this.brushWidget.getBrushShape(), (x, y, z) -> this.inputSet.add(x, y, z)));
/*     */         
/* 109 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 112 */         if (this.usingTool) {
/* 113 */           reset();
/* 114 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 118 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 123 */     if (!this.usingTool) {
/* 124 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 125 */       if (result == null) {
/* 126 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 130 */       Selection.render(camera, time, matrices, projection, 4);
/* 131 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3);
/*     */     }
/* 133 */     else if (Tool.cancelUsing()) {
/* 134 */       reset();
/* 135 */     } else if (!Tool.isMouseDown(1)) {
/* 136 */       float threshold = this.threshold[0];
/* 137 */       class_638 level = (class_310.method_1551()).field_1687;
/* 138 */       if (level == null) {
/* 139 */         reset();
/*     */         
/*     */         return;
/*     */       } 
/* 143 */       this.pathProvider.finish();
/* 144 */       addInputsToTool();
/*     */       
/* 146 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */       
/* 148 */       for (Future<Position2FloatMap> future : this.futures) {
/*     */         try {
/* 150 */           Position2FloatMap map = future.get();
/* 151 */           if (map != null) {
/* 152 */             map.forEachEntry((x, y, z, v) -> {
/*     */                   float newValue = this.weights.add(x, y, z, v);
/*     */ 
/*     */                   
/*     */                   if (newValue >= threshold && newValue - v < threshold && !level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)).method_26215()) {
/*     */                     this.chunkedBlockRegion.addBlock(x, y, z, AIR);
/*     */                   }
/*     */                 });
/*     */           }
/* 161 */         } catch (ExecutionException|InterruptedException e) {
/* 162 */           throw new RuntimeException(e);
/*     */         } 
/*     */       } 
/* 165 */       String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/* 166 */       String historyDescription = AxiomI18n.get("axiom.history_description.melted", new Object[] { countString });
/* 167 */       RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/* 168 */       reset();
/*     */     } else {
/* 170 */       class_638 level = (class_310.method_1551()).field_1687;
/* 171 */       if (level == null)
/* 172 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 174 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */       
/* 176 */       if (this.futures.size() > 0) {
/* 177 */         Iterator<Future<Position2FloatMap>> iterator = this.futures.iterator();
/* 178 */         float threshold = this.threshold[0];
/* 179 */         while (iterator.hasNext()) {
/* 180 */           Future<Position2FloatMap> future = iterator.next();
/*     */           
/* 182 */           if (future.isDone()) {
/*     */             try {
/* 184 */               Position2FloatMap map = future.get();
/* 185 */               if (map != null) {
/* 186 */                 map.forEachEntry((x, y, z, v) -> {
/*     */                       float newValue = this.weights.add(x, y, z, v);
/*     */                       
/*     */                       if (newValue >= threshold && newValue - v < threshold && !level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)).method_26215()) {
/*     */                         this.chunkedBlockRegion.addBlock(x, y, z, AIR);
/*     */                         
/*     */                         ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, AIR);
/*     */                         this.removeRegion.add(x, y, z);
/*     */                       } 
/*     */                     });
/*     */               }
/* 197 */             } catch (ExecutionException|InterruptedException e) {
/* 198 */               throw new RuntimeException(e);
/*     */             } 
/* 200 */             iterator.remove();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 205 */       updateTool();
/*     */       
/* 207 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 208 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/* 209 */       this.removeRegion.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateTool() {
/* 214 */     this.pathProvider.update();
/* 215 */     addInputsToTool();
/*     */   }
/*     */   
/*     */   private void addInputsToTool() {
/* 219 */     if (!this.inputSet.isEmpty()) {
/* 220 */       PositionSet input = this.inputSet;
/* 221 */       this.inputSet = new PositionSet();
/*     */       
/* 223 */       Future<Position2FloatMap> future = Tool.sharedPoolThreadExecutor.submit(() -> updateToolTask(input, new ConcurrentLevelPredicateSet(this.blocksMotionPredicateSet), this.blurTable));
/*     */ 
/*     */       
/* 226 */       this.futures.add(future);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected Position2FloatMap updateToolTask(PositionSet input, ConcurrentLevelPredicateSet blocksMotionPredicateSet, GaussianBlurTable blurTable) {
/* 231 */     float[] table = blurTable.getTable();
/* 232 */     int radius = table.length / 2;
/* 233 */     if (radius == 0) throw new FaultyImplementationError();
/*     */     
/* 235 */     MaskElement maskElement = MaskManager.getDestMask();
/* 236 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*     */     
/* 238 */     Position2FloatMap smoothedX = new Position2FloatMap();
/* 239 */     input.forEach((x, y, z) -> {
/*     */           if (!blocksMotionPredicateSet.contains(x, y, z))
/*     */             for (int i = -radius; i <= radius; i++) {
/*     */               smoothedX.add(x + i, y, z, table[i + radius]);
/*     */             } 
/*     */         });
/* 245 */     Position2FloatMap smoothedZ = new Position2FloatMap();
/* 246 */     smoothedX.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++)
/*     */             smoothedZ.add(x, y, z + i, v * table[i + radius]); 
/*     */         });
/* 250 */     Position2FloatMap output = new Position2FloatMap();
/* 251 */     smoothedZ.forEachEntry((x, y, z, v) -> {
/*     */           for (int i = -radius; i <= radius; i++) {
/*     */             maskContext.reset();
/*     */             if (maskElement.test(maskContext, x, y + i, z)) {
/*     */               output.add(x, y + i, z, v * table[i + radius]);
/*     */             }
/*     */           } 
/*     */         });
/* 259 */     return output;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 265 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 266 */     boolean changed = this.brushWidget.displayImgui();
/*     */     
/* 268 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.smoothing_options"));
/* 269 */     changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.weld.strength"), this.blurStddev, 0.75F, 10.0F, "%.2f", 32);
/*     */     
/* 271 */     changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.weld.threshold"), this.threshold, 0.01F, 1.0F, "%.2f", 32);
/*     */ 
/*     */     
/* 274 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 275 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 280 */     if (!this.usingTool) return null; 
/* 281 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 286 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 291 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 296 */     return AxiomI18n.get("axiom.tool.melt");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 301 */     this.brushWidget.writeSettings(tag);
/* 302 */     tag.method_10548("SmoothStrength", this.blurStddev[0]);
/* 303 */     tag.method_10548("SmoothThreshold", this.threshold[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 308 */     this.brushWidget.loadSettings(tag);
/* 309 */     this.blurStddev[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "SmoothStrength", 2.0F);
/* 310 */     this.threshold[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "SmoothThreshold", 0.1F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 315 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 320 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 325 */     return "melt";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 330 */     return 75;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 335 */     return EnumSet.of(AxiomPermission.TOOL_MELT, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\weld\MeltTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */