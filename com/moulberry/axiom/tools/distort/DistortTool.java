/*     */ package com.moulberry.axiom.tools.distort;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.noise.SimplexDomainWarp;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherMinSDF;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import it.unimi.dsi.fastutil.objects.Object2FloatArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2FloatMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import java.util.concurrent.ThreadLocalRandom;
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
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector3d;
/*     */ 
/*     */ public class DistortTool
/*     */   implements Tool
/*     */ {
/*  49 */   private final ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */   
/*     */   private boolean usingTool = false;
/*  52 */   private AsyncToolPathProvider pathProvider = null;
/*     */ 
/*     */   
/*  55 */   private final BrushWidget brushWidget = new BrushWidget();
/*  56 */   private final float[] distance = new float[] { 2.0F };
/*  57 */   private final int[] scale = new int[] { 16 };
/*  58 */   private final int[] iterations = new int[] { 2 };
/*  59 */   private final int[] seed = new int[] { 0 };
/*     */   
/*     */   private boolean separateAxis = false;
/*  62 */   private final float[] distanceX = new float[] { 2.0F };
/*  63 */   private final float[] distanceY = new float[] { 2.0F };
/*  64 */   private final float[] distanceZ = new float[] { 2.0F };
/*     */   
/*     */   private boolean smoothEdges = true;
/*  67 */   private final PresetWidget presetWidget = new PresetWidget(this, "distort");
/*     */   
/*  69 */   private static final class_2680 AIR = class_2246.field_10124.method_9564();
/*     */ 
/*     */   
/*     */   public void reset() {
/*  73 */     if (this.usingTool) {
/*  74 */       this.usingTool = false;
/*  75 */       ChunkRenderOverrider.INSTANCE.release("distort");
/*     */     } 
/*  77 */     this.blockRegion.clear();
/*  78 */     if (this.pathProvider != null) {
/*  79 */       this.pathProvider.close();
/*  80 */       this.pathProvider = null;
/*     */     }  } public UserAction.ActionResult callAction(UserAction action, Object object) { class_638 level; class_2338.class_2339 mutableBlockPos; int iterations; float amplitudeX;
/*     */     float amplitudeY;
/*     */     float amplitudeZ;
/*     */     float frequency;
/*     */     int seed;
/*  86 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  88 */         reset();
/*  89 */         if (!this.usingTool) {
/*  90 */           this.usingTool = true;
/*  91 */           ChunkRenderOverrider.INSTANCE.acquire("distort");
/*     */         } 
/*     */         
/*  94 */         level = (class_310.method_1551()).field_1687;
/*  95 */         if (level == null) return UserAction.ActionResult.NOT_HANDLED;
/*     */         
/*  97 */         mutableBlockPos = new class_2338.class_2339();
/*     */         
/*  99 */         iterations = this.iterations[0];
/*     */         
/* 101 */         if (this.separateAxis) {
/* 102 */           amplitudeX = this.distanceX[0] * 50.0F / iterations;
/* 103 */           amplitudeY = this.distanceY[0] * 50.0F / iterations;
/* 104 */           amplitudeZ = this.distanceZ[0] * 50.0F / iterations;
/*     */         } else {
/* 106 */           amplitudeX = amplitudeY = amplitudeZ = this.distance[0] * 50.0F / iterations;
/*     */         } 
/*     */         
/* 109 */         frequency = 1.0F / this.scale[0];
/* 110 */         seed = this.seed[0];
/*     */         
/* 112 */         if (this.smoothEdges) {
/* 113 */           AsyncToolPather pather = createToolPatherSmoothEdges(level, mutableBlockPos, iterations, amplitudeX, amplitudeY, amplitudeZ, frequency, seed);
/*     */           
/* 115 */           this.pathProvider = new AsyncToolPathProvider(pather);
/*     */         } else {
/* 117 */           AsyncToolPather pather = createToolPatherNoSmoothEdges(level, mutableBlockPos, iterations, amplitudeX, amplitudeY, amplitudeZ, frequency, seed);
/*     */           
/* 119 */           this.pathProvider = new AsyncToolPathProvider(pather);
/*     */         } 
/* 121 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 124 */         if (this.usingTool) {
/* 125 */           reset();
/* 126 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 130 */     return UserAction.ActionResult.NOT_HANDLED; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrix, Matrix4f projection) {
/* 135 */     if (!this.usingTool) {
/* 136 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 137 */       if (result == null) {
/* 138 */         Selection.render(camera, time, matrix, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 142 */       Selection.render(camera, time, matrix, projection, 4);
/* 143 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrix, projection, time, 3);
/*     */     }
/* 145 */     else if (Tool.cancelUsing()) {
/* 146 */       reset();
/* 147 */     } else if (!Tool.isMouseDown(1)) {
/* 148 */       this.pathProvider.finish();
/*     */       
/* 150 */       String countString = NumberFormat.getInstance().format(this.blockRegion.count());
/* 151 */       String historyDescription = AxiomI18n.get("axiom.history_description.distorted", new Object[] { countString });
/* 152 */       RegionHelper.pushBlockRegionChange(this.blockRegion, historyDescription);
/* 153 */       reset();
/*     */     } else {
/* 155 */       this.pathProvider.update();
/*     */       
/* 157 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 158 */       this.blockRegion.render(camera, class_243.field_1353, matrix, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private AsyncToolPather createToolPatherNoSmoothEdges(class_638 level, class_2338.class_2339 mutableBlockPos, int iterations, float amplitudeX, float amplitudeY, float amplitudeZ, float frequency, int seed) {
/* 165 */     MaskElement sourceMaskElement = MaskManager.getSourceMask();
/* 166 */     MaskElement destMaskElement = MaskManager.getDestMask();
/* 167 */     MaskContext maskContext = new MaskContext((class_1937)level);
/*     */     
/* 169 */     class_2680 air = class_2246.field_10124.method_9564();
/*     */     
/* 171 */     return (AsyncToolPather)new AsyncToolPatherUnique(this.brushWidget.getBrushShape(), (x, y, z) -> {
/*     */           if (!destMaskElement.test(maskContext.reset(), x, y, z)) {
/*     */             return;
/*     */           }
/*     */           Vector3d vector3d = new Vector3d(x + 0.5D, y + 0.5D, z + 0.5D);
/*     */           for (int i = 0; i < iterations; i++) {
/*     */             SimplexDomainWarp.SingleDomainWarpOpenSimplex2Gradient(seed, amplitudeX, amplitudeY, amplitudeZ, frequency, vector3d);
/*     */           }
/*     */           float replacableWeight = 0.0F;
/*     */           float nonreplacableWeight = 0.0F;
/*     */           Object2FloatArrayMap<class_2680> blockWeights = new Object2FloatArrayMap();
/*     */           int blockX = (int)Math.floor(vector3d.x);
/*     */           int blockY = (int)Math.floor(vector3d.y);
/*     */           int blockZ = (int)Math.floor(vector3d.z);
/*     */           float fracX = (float)(vector3d.x - blockX);
/*     */           float fracY = (float)(vector3d.y - blockY);
/*     */           float fracZ = (float)(vector3d.z - blockZ);
/*     */           for (int xo = -1; xo <= 1; xo++) {
/*     */             float weightX = 1.0F - Math.min(1.0F, Math.abs(xo - fracX + 0.5F));
/*     */             for (int yo = -1; yo <= 1; yo++) {
/*     */               float weightXY = weightX * (1.0F - Math.min(1.0F, Math.abs(yo - fracY + 0.5F)));
/*     */               for (int zo = -1; zo <= 1; zo++) {
/*     */                 float weightXYZ = weightXY * (1.0F - Math.min(1.0F, Math.abs(zo - fracZ + 0.5F)));
/*     */                 if (weightXYZ > 0.0F) {
/*     */                   class_2680 blockState;
/*     */                   if (!sourceMaskElement.test(maskContext.reset(), blockX + xo, blockY + yo, blockZ + zo)) {
/*     */                     blockState = air;
/*     */                   } else {
/*     */                     blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(blockX + xo, blockY + yo, blockZ + zo));
/*     */                   } 
/*     */                   if (blockState.method_26215()) {
/*     */                     blockState = class_2246.field_10124.method_9564();
/*     */                   }
/*     */                   if (blockState.method_45474()) {
/*     */                     replacableWeight += weightXYZ;
/*     */                   } else {
/*     */                     nonreplacableWeight += weightXYZ;
/*     */                   } 
/*     */                   blockWeights.computeFloat(blockState, ());
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           boolean useCanBeReplaced = (replacableWeight >= nonreplacableWeight);
/*     */           class_2680 closestState = AIR;
/*     */           float closestWeight = Float.MIN_VALUE;
/*     */           ObjectIterator<Object2FloatMap.Entry<class_2680>> objectIterator = blockWeights.object2FloatEntrySet().iterator();
/*     */           while (objectIterator.hasNext()) {
/*     */             Object2FloatMap.Entry<class_2680> entry = objectIterator.next();
/*     */             class_2680 blockState = (class_2680)entry.getKey();
/*     */             if (blockState.method_45474() == useCanBeReplaced && entry.getFloatValue() > closestWeight) {
/*     */               closestState = blockState;
/*     */               closestWeight = entry.getFloatValue();
/*     */             } 
/*     */           } 
/*     */           if (!closestState.method_26216()) {
/*     */             ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, AIR);
/*     */           }
/*     */           this.blockRegion.addBlock(x, y, z, closestState);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private AsyncToolPather createToolPatherSmoothEdges(class_638 level, class_2338.class_2339 mutableBlockPos, int iterations, float amplitudeX, float amplitudeY, float amplitudeZ, float frequency, int seed) {
/* 240 */     MaskElement sourceMaskElement = MaskManager.getSourceMask();
/* 241 */     MaskElement destMaskElement = MaskManager.getDestMask();
/* 242 */     MaskContext maskContext = new MaskContext((class_1937)level);
/*     */     
/* 244 */     class_2680 air = class_2246.field_10124.method_9564();
/*     */     
/* 246 */     return (AsyncToolPather)new AsyncToolPatherMinSDF(this.brushWidget.getBrushShape(), (x, y, z, distance) -> {
/*     */           if (!destMaskElement.test(maskContext.reset(), x, y, z)) {
/*     */             return;
/*     */           }
/*     */           float falloff = 0.0F;
/*     */           if (distance > 0.6D) {
/*     */             falloff = (distance - 0.6F) / 0.4F;
/*     */           }
/*     */           float scaledAmplitudeX = amplitudeX * (1.0F - falloff);
/*     */           float scaledAmplitudeY = amplitudeY * (1.0F - falloff);
/*     */           float scaledAmplitudeZ = amplitudeZ * (1.0F - falloff);
/*     */           Vector3d vector3d = new Vector3d(x + 0.5D, y + 0.5D, z + 0.5D);
/*     */           for (int i = 0; i < iterations; i++) {
/*     */             SimplexDomainWarp.SingleDomainWarpOpenSimplex2Gradient(seed, scaledAmplitudeX, scaledAmplitudeY, scaledAmplitudeZ, frequency, vector3d);
/*     */           }
/*     */           float replacableWeight = 0.0F;
/*     */           float nonreplacableWeight = 0.0F;
/*     */           Object2FloatArrayMap<class_2680> blockWeights = new Object2FloatArrayMap();
/*     */           int blockX = (int)Math.floor(vector3d.x);
/*     */           int blockY = (int)Math.floor(vector3d.y);
/*     */           int blockZ = (int)Math.floor(vector3d.z);
/*     */           float fracX = (float)(vector3d.x - blockX);
/*     */           float fracY = (float)(vector3d.y - blockY);
/*     */           float fracZ = (float)(vector3d.z - blockZ);
/*     */           for (int xo = -1; xo <= 1; xo++) {
/*     */             float weightX = 1.0F - Math.min(1.0F, Math.abs(xo - fracX + 0.5F));
/*     */             for (int yo = -1; yo <= 1; yo++) {
/*     */               float weightXY = weightX * (1.0F - Math.min(1.0F, Math.abs(yo - fracY + 0.5F)));
/*     */               for (int zo = -1; zo <= 1; zo++) {
/*     */                 class_2680 blockState;
/*     */                 float weightXYZ = weightXY * (1.0F - Math.min(1.0F, Math.abs(zo - fracZ + 0.5F)));
/*     */                 if (!sourceMaskElement.test(maskContext.reset(), blockX + xo, blockY + yo, blockZ + zo)) {
/*     */                   blockState = air;
/*     */                 } else {
/*     */                   blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(blockX + xo, blockY + yo, blockZ + zo));
/*     */                 } 
/*     */                 if (blockState.method_26215()) {
/*     */                   blockState = class_2246.field_10124.method_9564();
/*     */                 }
/*     */                 if (blockState.method_45474()) {
/*     */                   replacableWeight += weightXYZ;
/*     */                 } else {
/*     */                   nonreplacableWeight += weightXYZ;
/*     */                 } 
/*     */                 blockWeights.computeFloat(blockState, ());
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           boolean useCanBeReplaced = (replacableWeight >= nonreplacableWeight);
/*     */           class_2680 closestState = class_2246.field_10124.method_9564();
/*     */           float closestWeight = Float.MIN_VALUE;
/*     */           ObjectIterator<Object2FloatMap.Entry<class_2680>> objectIterator = blockWeights.object2FloatEntrySet().iterator();
/*     */           while (objectIterator.hasNext()) {
/*     */             Object2FloatMap.Entry<class_2680> entry = objectIterator.next();
/*     */             class_2680 blockState = (class_2680)entry.getKey();
/*     */             if (blockState.method_45474() == useCanBeReplaced && entry.getFloatValue() > closestWeight) {
/*     */               closestState = blockState;
/*     */               closestWeight = entry.getFloatValue();
/*     */             } 
/*     */           } 
/*     */           if (!closestState.method_26216()) {
/*     */             ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, AIR);
/*     */           }
/*     */           this.blockRegion.addBlock(x, y, z, closestState);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 324 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 325 */     boolean changed = this.brushWidget.displayImgui();
/*     */     
/* 327 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.distort.distortion"));
/* 328 */     changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.distort.scale"), this.scale, 2, 32);
/* 329 */     if (this.separateAxis) {
/* 330 */       changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.distort.distance_x"), this.distanceX, 0.0F, 16.0F, "%.2f");
/* 331 */       changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.distort.distance_y"), this.distanceY, 0.0F, 16.0F, "%.2f");
/* 332 */       changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.distort.distance_z"), this.distanceZ, 0.0F, 16.0F, "%.2f");
/*     */     } else {
/* 334 */       changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.distort.distance"), this.distance, 1.0F, 16.0F, "%.2f");
/*     */     } 
/* 336 */     changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.distort.iterations"), this.iterations, 1, 5);
/*     */     
/* 338 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.distort.separate_axis"), this.separateAxis)) {
/* 339 */       this.separateAxis = !this.separateAxis;
/* 340 */       if (this.separateAxis) {
/* 341 */         this.distanceX[0] = this.distance[0];
/* 342 */         this.distanceY[0] = this.distance[0];
/* 343 */         this.distanceZ[0] = this.distance[0];
/*     */       } else {
/* 345 */         this.distance[0] = (this.distanceX[0] + this.distanceY[0] + this.distanceZ[0]) / 3.0F;
/*     */       } 
/* 347 */       changed = true;
/*     */     } 
/*     */     
/* 350 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.noise"));
/* 351 */     changed |= ImGuiHelper.inputInt(AxiomI18n.get("axiom.tool.generic.noise_seed"), this.seed);
/* 352 */     if (ImGui.button(AxiomI18n.get("axiom.tool.generic.noise_seed_do_randomize"))) {
/* 353 */       this.seed[0] = ThreadLocalRandom.current().nextInt();
/* 354 */       changed = true;
/*     */     } 
/*     */     
/* 357 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.advanced_options"));
/* 358 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.distort.smooth_edges"), this.smoothEdges)) {
/* 359 */       this.smoothEdges = !this.smoothEdges;
/* 360 */       changed = true;
/*     */     } 
/*     */     
/* 363 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 364 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 369 */     if (!this.usingTool) return null; 
/* 370 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 375 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 380 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 385 */     return AxiomI18n.get("axiom.tool.distort");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 390 */     this.brushWidget.writeSettings(tag);
/*     */     
/* 392 */     tag.method_10569("DistortionScale", this.scale[0]);
/* 393 */     tag.method_10556("SeparateAxis", this.separateAxis);
/* 394 */     if (this.separateAxis) {
/* 395 */       tag.method_10548("DistanceX", this.distanceX[0]);
/* 396 */       tag.method_10548("DistanceY", this.distanceY[0]);
/* 397 */       tag.method_10548("DistanceZ", this.distanceZ[0]);
/*     */     } else {
/* 399 */       tag.method_10548("Distance", this.distance[0]);
/*     */     } 
/* 401 */     tag.method_10567("Iterations", (byte)this.iterations[0]);
/* 402 */     tag.method_10569("Seed", this.seed[0]);
/* 403 */     tag.method_10556("SmoothEdges", this.smoothEdges);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 408 */     this.brushWidget.loadSettings(tag);
/*     */     
/* 410 */     this.scale[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "DistortionScale", 16);
/* 411 */     this.separateAxis = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "SeparateAxis", false);
/* 412 */     if (this.separateAxis) {
/* 413 */       this.distanceX[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "DistanceX", 2.0F);
/* 414 */       this.distanceY[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "DistanceY", 2.0F);
/* 415 */       this.distanceZ[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "DistanceZ", 2.0F);
/*     */     } else {
/* 417 */       this.distance[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Distance", 2.0F);
/*     */     } 
/* 419 */     this.iterations[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Iterations", 2);
/* 420 */     this.seed[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Seed", 0);
/* 421 */     this.smoothEdges = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "SmoothEdges", true);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 426 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 431 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 436 */     return "distort";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 441 */     return EnumSet.of(AxiomPermission.TOOL_DISTORT, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\distort\DistortTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */