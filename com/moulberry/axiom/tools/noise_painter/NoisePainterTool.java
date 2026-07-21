/*      */ package com.moulberry.axiom.tools.noise_painter;
/*      */ import com.moulberry.axiom.RayCaster;
/*      */ import com.moulberry.axiom.UserAction;
/*      */ import com.moulberry.axiom.VersionUtilsNbt;
/*      */ import com.moulberry.axiom.block_maps.FamilyMap;
/*      */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*      */ import com.moulberry.axiom.clipboard.Selection;
/*      */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*      */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*      */ import com.moulberry.axiom.editor.ImGuiHelper;
/*      */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*      */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*      */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*      */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.mask.MaskContext;
/*      */ import com.moulberry.axiom.mask.MaskElement;
/*      */ import com.moulberry.axiom.mask.MaskManager;
/*      */ import com.moulberry.axiom.noise.NoiseInterface;
/*      */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*      */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*      */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*      */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import com.moulberry.axiom.utils.AutoCleaningDynamicTexture;
/*      */ import com.moulberry.axiom.utils.BlockManipulation;
/*      */ import com.moulberry.axiom.utils.BlockWithFloat;
/*      */ import com.moulberry.axiom.utils.NbtHelper;
/*      */ import com.moulberry.axiom.utils.RegionHelper;
/*      */ import imgui.ImGui;
/*      */ import imgui.type.ImInt;
/*      */ import imgui.type.ImString;
/*      */ import java.text.NumberFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.EnumSet;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.Random;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.ForkJoinPool;
/*      */ import java.util.concurrent.ForkJoinTask;
/*      */ import java.util.concurrent.ThreadLocalRandom;
/*      */ import net.minecraft.class_1011;
/*      */ import net.minecraft.class_1937;
/*      */ import net.minecraft.class_2246;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2382;
/*      */ import net.minecraft.class_241;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2499;
/*      */ import net.minecraft.class_2520;
/*      */ import net.minecraft.class_2769;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_638;
/*      */ import org.jetbrains.annotations.NotNull;
/*      */ import org.joml.Matrix4f;
/*      */ 
/*      */ public class NoisePainterTool implements Tool {
/*   64 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*      */   
/*      */   private boolean painting = false;
/*   67 */   private AsyncToolPathProvider pathProvider = null;
/*   68 */   private NoiseInterface currentNoise = null;
/*      */   
/*   70 */   private AutoCleaningDynamicTexture previewTexture = null;
/*   71 */   private AutoCleaningDynamicTexture cumulativeDistributionTexture = null;
/*   72 */   private AutoCleaningDynamicTexture probabilityDensityTexture = null;
/*      */   
/*   74 */   private final int[] frequencyCounts = new int[64];
/*   75 */   private int frequencyIterations = 0;
/*   76 */   private int maxFrequency = 0;
/*      */   
/*      */   private boolean previewDirty = false;
/*      */   
/*   80 */   private final BrushWidget brushWidget = new BrushWidget();
/*      */   
/*      */   private boolean threeDimensionalMode = true;
/*      */   private boolean maskSurface = true;
/*      */   private boolean anisotropic = false;
/*      */   private boolean copyProperties = false;
/*      */   private boolean typeReplace = false;
/*   87 */   private final ImInt noiseScaleX = new ImInt(8);
/*   88 */   private final ImInt noiseScaleY = new ImInt(8);
/*   89 */   private final ImInt noiseScaleZ = new ImInt(8);
/*      */   
/*   91 */   private final int[] noiseType = new int[] { 0 };
/*   92 */   private final ImString noiseSeed = new ImString();
/*      */   
/*   94 */   private final int[] octaves = new int[] { 1 };
/*   95 */   private final float[] lacunarity = new float[] { 2.0F };
/*   96 */   private final float[] gain = new float[] { 0.5F };
/*      */ 
/*      */   
/*   99 */   private final float[] jitter = new float[] { 1.0F };
/*      */ 
/*      */   
/*  102 */   private final float[] worleyFirstFactor = new float[] { -1.0F };
/*  103 */   private final float[] worleySecondFactor = new float[] { 0.7F };
/*  104 */   private final float[] worleyThirdFactor = new float[] { 0.3F };
/*      */ 
/*      */   
/*  107 */   private final float[] metaballRange = new float[] { 1.0F };
/*      */ 
/*      */   
/*  110 */   private final int[] blockMode = new int[] { 0 };
/*  111 */   private final List<BlockWithFloat> blockThresholds = new ArrayList<>();
/*  112 */   private final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*      */   
/*  114 */   private final PresetWidget presetWidget = new PresetWidget(this, "noise_painter");
/*      */   
/*  116 */   private final int defaultRandomValue = ThreadLocalRandom.current().nextInt();
/*      */   
/*      */   public NoisePainterTool() {
/*  119 */     this.blockThresholds.add(new BlockWithFloat((CustomBlockState)class_2246.field_10340.method_9564(), new float[] { 50.0F }, null));
/*  120 */     this.noiseSeed.set(String.valueOf(this.defaultRandomValue), false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void reset() {
/*  125 */     this.painting = false;
/*  126 */     this.chunkedBlockRegion.clear();
/*      */     
/*  128 */     if (this.pathProvider != null) {
/*  129 */       this.pathProvider.close();
/*  130 */       this.pathProvider = null;
/*      */     } 
/*      */   }
/*      */   
/*      */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*      */     AsyncToolPather pather;
/*  136 */     switch (action) {
/*      */       case RIGHT_MOUSE:
/*  138 */         reset();
/*      */         
/*  140 */         pather = createToolPather(this.brushWidget.getBrushShape());
/*  141 */         if (pather == null) return UserAction.ActionResult.NOT_HANDLED;
/*      */         
/*  143 */         this.painting = true;
/*  144 */         this.pathProvider = new AsyncToolPathProvider(pather);
/*      */         
/*  146 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case ESCAPE:
/*  149 */         if (this.painting) {
/*  150 */           reset();
/*  151 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         break;
/*      */     } 
/*  155 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */ 
/*      */   
/*      */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/*  160 */     if (this.previewTexture == null) {
/*  161 */       this.previewTexture = new AutoCleaningDynamicTexture(64, 64, true);
/*  162 */       this.cumulativeDistributionTexture = new AutoCleaningDynamicTexture(256, 64, true);
/*  163 */       this.probabilityDensityTexture = new AutoCleaningDynamicTexture(256, 64, true);
/*      */     } 
/*      */     
/*  166 */     if (!this.painting) {
/*  167 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/*  168 */       if (result == null) {
/*  169 */         Selection.render(camera, time, matrices, projection, 7);
/*      */         
/*      */         return;
/*      */       } 
/*  173 */       Selection.render(camera, time, matrices, projection, 4);
/*  174 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3);
/*      */     }
/*  176 */     else if (Tool.cancelUsing()) {
/*  177 */       reset();
/*  178 */     } else if (!Tool.isMouseDown(1)) {
/*  179 */       this.pathProvider.finish();
/*      */       
/*  181 */       String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/*  182 */       String historyDescription = AxiomI18n.get("axiom.history_description.painted", new Object[] { countString });
/*  183 */       RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/*  184 */       reset();
/*      */     } else {
/*  186 */       class_638 level = (class_310.method_1551()).field_1687;
/*  187 */       if (level == null)
/*  188 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*      */       
/*  190 */       this.pathProvider.update();
/*      */       
/*  192 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/*  193 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*      */     } 
/*      */   }
/*      */   
/*      */   private AsyncToolPather createToolPather(BrushShape brushShape) {
/*  198 */     class_638 level = (class_310.method_1551()).field_1687;
/*  199 */     if (level == null) return null;
/*      */     
/*  201 */     MaskElement solidDestMask = MaskManager.createSolidDestMask();
/*  202 */     MaskContext maskContext = new MaskContext((class_1937)level);
/*  203 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*      */     
/*  205 */     if (this.currentNoise == null) {
/*      */       
/*  207 */       Arrays.fill(this.frequencyCounts, 0);
/*  208 */       this.frequencyIterations = 0;
/*  209 */       this.maxFrequency = 0;
/*      */     } 
/*      */ 
/*      */     
/*  213 */     updateNoise();
/*  214 */     NoiseInterface noiseInterface = this.currentNoise;
/*      */     
/*  216 */     int scaleX = (this.noiseType[0] == 4) ? 1 : this.noiseScaleX.get();
/*  217 */     int scaleY = (this.noiseType[0] == 4) ? 1 : (this.anisotropic ? this.noiseScaleY.get() : this.noiseScaleX.get());
/*  218 */     int scaleZ = (this.noiseType[0] == 4) ? 1 : (this.anisotropic ? this.noiseScaleZ.get() : this.noiseScaleX.get());
/*      */ 
/*      */     
/*  221 */     if (this.blockMode[0] == 0 && this.noiseType[0] != 4 && this.frequencyIterations < 128) {
/*  222 */       if (Runtime.getRuntime().availableProcessors() <= 1) {
/*  223 */         while (this.frequencyIterations < 128) {
/*  224 */           updateFrequenciesWithSampling();
/*      */         }
/*      */       } else {
/*  227 */         ForkJoinPool forkJoinPool = new ForkJoinPool();
/*      */         
/*  229 */         List<ForkJoinTask<int[]>> futures = new ArrayList<>();
/*      */         
/*  231 */         boolean threeDimensionalMode = this.threeDimensionalMode;
/*  232 */         int frequencyLength = this.frequencyCounts.length;
/*  233 */         int count = 128 - this.frequencyIterations;
/*      */         
/*  235 */         for (int i = 0; i < count; i++) {
/*  236 */           ForkJoinTask<int[]> future = (ForkJoinTask)forkJoinPool.submit(() -> {
/*      */                 int[] samples = new int[frequencyLength];
/*      */                 updateFrequenciesWithSamplingForArray(samples, scaleX, scaleY, scaleZ, threeDimensionalMode);
/*      */                 return samples;
/*      */               });
/*  241 */           futures.add(future);
/*      */         } 
/*      */ 
/*      */         
/*  245 */         for (ForkJoinTask<int[]> future : futures) {
/*  246 */           int[] samples = future.join();
/*  247 */           for (int j = 0; j < samples.length; j++) {
/*  248 */             this.frequencyCounts[j] = this.frequencyCounts[j] + samples[j];
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/*  253 */         for (int frequencyCount : this.frequencyCounts) {
/*  254 */           if (frequencyCount > this.maxFrequency) this.maxFrequency = frequencyCount;
/*      */         
/*      */         } 
/*  257 */         this.frequencyIterations = 128;
/*      */       } 
/*  259 */       this.previewDirty = true;
/*      */     } 
/*      */ 
/*      */     
/*  263 */     List<CalculatedBlockThreshold> thresholdInformation = calculateBlockThresholds();
/*  264 */     if (thresholdInformation.isEmpty()) return null;
/*      */     
/*  266 */     boolean copyProperties = (canCopyProperties() && this.copyProperties);
/*  267 */     boolean typeReplace = (canTypeReplace() && this.typeReplace);
/*      */     
/*  269 */     return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*      */           float noise;
/*      */           if (!solidDestMask.test(maskContext.reset(), x, y, z)) {
/*      */             return;
/*      */           }
/*      */           if (this.maskSurface && !level.method_8320((class_2338)mutableBlockPos.method_10103(x + 1, y, z)).method_45474() && !level.method_8320((class_2338)mutableBlockPos.method_10103(x - 1, y, z)).method_45474() && !level.method_8320((class_2338)mutableBlockPos.method_10103(x, y + 1, z)).method_45474() && !level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z)).method_45474() && !level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z + 1)).method_45474() && !level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z - 1)).method_45474()) {
/*      */             return;
/*      */           }
/*      */           if (this.threeDimensionalMode) {
/*      */             noise = noiseInterface.evaluate((x + 0.5D) / scaleX, (y + 0.5D) / scaleY, (z + 0.5D) / scaleZ);
/*      */           } else {
/*      */             noise = noiseInterface.evaluate((x + 0.5D) / scaleX, (z + 0.5D) / scaleY);
/*      */           } 
/*      */           for (CalculatedBlockThreshold information : thresholdInformation) {
/*      */             if (noise <= information.threshold) {
/*      */               BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, information.blockState, typeReplace, copyProperties, information.randomizedProperties, maskContext, mutableBlockPos);
/*      */               return;
/*      */             } 
/*      */           } 
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void displayImguiOptions() {
/*  301 */     if (this.previewTexture == null) {
/*  302 */       this.previewTexture = new AutoCleaningDynamicTexture(64, 64, true);
/*  303 */       this.cumulativeDistributionTexture = new AutoCleaningDynamicTexture(256, 64, true);
/*  304 */       this.probabilityDensityTexture = new AutoCleaningDynamicTexture(256, 64, true);
/*      */     } 
/*      */     
/*  307 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/*  308 */     boolean settingsChanged = this.brushWidget.displayImgui();
/*  309 */     boolean frequencyChanged = false;
/*      */     
/*  311 */     if (this.noiseType[0] != 4) {
/*  312 */       if (!this.anisotropic) {
/*  313 */         frequencyChanged |= ImGui.sliderScalar(AxiomI18n.get("axiom.tool.noise_painter.scale"), 4, this.noiseScaleX, 1, 64, "%d");
/*      */       } else {
/*      */         
/*  316 */         frequencyChanged |= ImGui.sliderScalar(AxiomI18n.get("axiom.tool.noise_painter.scale") + " X", 4, this.noiseScaleX, 1, 64, "%d");
/*      */         
/*  318 */         frequencyChanged |= ImGui.sliderScalar(AxiomI18n.get("axiom.tool.noise_painter.scale") + " Y", 4, this.noiseScaleY, 1, 64, "%d");
/*      */         
/*  320 */         if (this.threeDimensionalMode) {
/*  321 */           frequencyChanged |= ImGui.sliderScalar(AxiomI18n.get("axiom.tool.noise_painter.scale") + " Z", 4, this.noiseScaleZ, 1, 64, "%d");
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  327 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.noise_painter.3d_mode"), this.threeDimensionalMode)) {
/*  328 */       this.threeDimensionalMode = !this.threeDimensionalMode;
/*  329 */       frequencyChanged = true;
/*      */     } 
/*  331 */     ImGui.sameLine();
/*  332 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.generic.mask_surface_short"), this.maskSurface)) {
/*  333 */       this.maskSurface = !this.maskSurface;
/*  334 */       settingsChanged = true;
/*      */     } 
/*  336 */     if (this.noiseType[0] != 4) {
/*  337 */       ImGui.sameLine();
/*  338 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.noise_painter.anisotropic"), this.anisotropic)) {
/*  339 */         this.anisotropic = !this.anisotropic;
/*  340 */         frequencyChanged = true;
/*      */       } 
/*      */     } 
/*      */     
/*  344 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.noise"));
/*      */     
/*  346 */     frequencyChanged |= ImGuiHelper.combo("##NoiseCombo", this.noiseType, new String[] {
/*  347 */           AxiomI18n.get("axiom.tool.noise_painter.simplex_noise"), 
/*  348 */           AxiomI18n.get("axiom.tool.noise_painter.voronoi_edges"), 
/*  349 */           AxiomI18n.get("axiom.tool.noise_painter.worley_noise"), 
/*  350 */           AxiomI18n.get("axiom.tool.noise_painter.metaball_noise"), 
/*  351 */           AxiomI18n.get("axiom.tool.noise_painter.white_noise"), 
/*  352 */           AxiomI18n.get("axiom.tool.noise_painter.splatter_noise")
/*      */         });
/*      */     
/*  355 */     switch (this.noiseType[0]) {
/*      */       case 1:
/*  357 */         frequencyChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.noise_painter.jitter"), this.jitter, 0.0F, 1.0F, "%.2f");
/*      */         break;
/*      */       case 2:
/*  360 */         frequencyChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.noise_painter.jitter"), this.jitter, 0.0F, 1.0F, "%.2f");
/*  361 */         frequencyChanged |= ImGui.sliderFloat("W1", this.worleyFirstFactor, -1.0F, 1.0F, "%.2f");
/*  362 */         frequencyChanged |= ImGui.sliderFloat("W2", this.worleySecondFactor, -1.0F, 1.0F, "%.2f");
/*  363 */         frequencyChanged |= ImGui.sliderFloat("W3", this.worleyThirdFactor, -1.0F, 1.0F, "%.2f");
/*      */         break;
/*      */       case 3:
/*  366 */         frequencyChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.noise_painter.jitter"), this.jitter, 0.0F, 1.0F, "%.2f");
/*  367 */         frequencyChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.noise_painter.metaball_range"), this.metaballRange, 0.0F, 1.5F, "%.2f");
/*      */         break;
/*      */     } 
/*      */     
/*  371 */     if (this.noiseType[0] != 4 && this.noiseType[0] != 5) {
/*  372 */       frequencyChanged |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.noise_painter.octaves"), this.octaves, 1, 8);
/*  373 */       if (this.octaves[0] > 1) {
/*  374 */         frequencyChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.noise_painter.lacunarity"), this.lacunarity, 1.0F, 3.0F);
/*  375 */         frequencyChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.noise_painter.gain"), this.gain, 0.0F, 1.0F);
/*      */       } 
/*      */     } 
/*      */     
/*  379 */     settingsChanged |= ImGui.inputText(AxiomI18n.get("axiom.tool.generic.noise_seed"), this.noiseSeed);
/*      */     
/*  381 */     if (ImGui.button(AxiomI18n.get("axiom.tool.generic.noise_seed_do_randomize"))) {
/*  382 */       settingsChanged = true;
/*  383 */       this.noiseSeed.set(String.valueOf(ThreadLocalRandom.current().nextInt()), false);
/*      */     } 
/*      */     
/*  386 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.noise_painter.blocks"));
/*  387 */     settingsChanged |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.noise_painter.block_mode") + "##BlockMode", this.blockMode, new String[] {
/*  388 */           AxiomI18n.get("axiom.tool.noise_painter.block_mode_count"), 
/*  389 */           AxiomI18n.get("axiom.tool.noise_painter.block_mode_threshold")
/*      */         });
/*      */     
/*  392 */     BlockWithFloat.ExtraRenderType extraRenderType = (this.blockMode[0] == 0) ? BlockWithFloat.ExtraRenderType.PERCENTAGE : BlockWithFloat.ExtraRenderType.FLOAT;
/*  393 */     if (BlockWithFloat.renderList(this.blockThresholds, this.selectBlockWidget, extraRenderType, 1, true)) {
/*  394 */       settingsChanged = true;
/*      */     }
/*      */     
/*  397 */     if (canCopyProperties() && 
/*  398 */       ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.replace.copy_properties"), this.copyProperties)) {
/*  399 */       this.copyProperties = !this.copyProperties;
/*      */     }
/*      */     
/*  402 */     if (canTypeReplace() && 
/*  403 */       ImGui.checkbox(AxiomI18n.get("axiom.contextmenu.type_replace"), this.typeReplace)) {
/*  404 */       this.typeReplace = !this.typeReplace;
/*      */     }
/*      */ 
/*      */     
/*  408 */     settingsChanged |= frequencyChanged;
/*      */ 
/*      */     
/*  411 */     if (frequencyChanged || this.currentNoise == null) {
/*  412 */       Arrays.fill(this.frequencyCounts, 0);
/*  413 */       this.frequencyIterations = 0;
/*  414 */       this.maxFrequency = 0;
/*  415 */       this.previewDirty = true;
/*      */     } 
/*      */ 
/*      */     
/*  419 */     if (settingsChanged || this.currentNoise == null) {
/*  420 */       updateNoise();
/*  421 */       this.previewDirty = true;
/*      */     } 
/*      */     
/*  424 */     if (this.frequencyIterations < 128) {
/*  425 */       updateFrequenciesWithSampling();
/*  426 */       this.previewDirty = true;
/*      */     } 
/*      */     
/*  429 */     if (this.previewDirty) {
/*  430 */       this.previewDirty = false;
/*      */       
/*  432 */       class_1011 pixels = this.previewTexture.method_4525();
/*      */       
/*  434 */       List<CalculatedBlockThreshold> colourInformation = calculateBlockThresholds();
/*      */       
/*  436 */       int scaleX = (this.noiseType[0] == 4) ? 1 : this.noiseScaleX.get();
/*  437 */       int scaleY = (this.noiseType[0] == 4) ? 1 : (this.anisotropic ? this.noiseScaleY.get() : this.noiseScaleX.get());
/*      */       
/*  439 */       for (int x = 0; x < 64; x++) {
/*  440 */         for (int y = 0; y < 64; y++) {
/*      */           float noise;
/*  442 */           if (this.threeDimensionalMode) {
/*  443 */             noise = this.currentNoise.evaluate((x + 0.5D) / scaleX, (y + 0.5D) / scaleY, 0.5D);
/*      */           } else {
/*  445 */             noise = this.currentNoise.evaluate((x + 0.5D) / scaleX, (y + 0.5D) / scaleY);
/*      */           } 
/*      */           
/*  448 */           int argb = 0;
/*      */           
/*  450 */           for (CalculatedBlockThreshold information : colourInformation) {
/*  451 */             if (noise <= information.threshold) {
/*  452 */               argb = information.argb;
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*  457 */           pixels.method_61941(x, y, argb);
/*      */         } 
/*      */       } 
/*      */       
/*  461 */       this.previewTexture.method_4524();
/*      */       
/*  463 */       class_1011 cumulativePixels = this.cumulativeDistributionTexture.method_4525();
/*  464 */       class_1011 densityPixels = this.probabilityDensityTexture.method_4525();
/*      */       
/*  466 */       List<BlockWithFloat> nonZeroBlockThresholds = new ArrayList<>();
/*  467 */       for (BlockWithFloat blockWithFloat : this.blockThresholds) {
/*  468 */         if (blockWithFloat.percentage()[0] > 1.0E-5D) nonZeroBlockThresholds.add(blockWithFloat);
/*      */       
/*      */       } 
/*  471 */       boolean[] thresholdMarkers = new boolean[256];
/*  472 */       if (!nonZeroBlockThresholds.isEmpty()) {
/*  473 */         if (this.blockMode[0] == 1 || this.noiseType[0] == 4) {
/*      */           
/*  475 */           float thresholdTotal = 0.0F;
/*  476 */           for (int j = 0; j < nonZeroBlockThresholds.size(); j++) {
/*  477 */             BlockWithFloat blockThreshold = nonZeroBlockThresholds.get(j);
/*  478 */             thresholdTotal += blockThreshold.percentage()[0] / 100.0F;
/*      */           } 
/*  480 */           if (thresholdTotal < 1.0F) thresholdTotal = 1.0F;
/*      */ 
/*      */           
/*  483 */           float thresholdSum = 0.0F;
/*  484 */           for (int k = 0; k < nonZeroBlockThresholds.size(); k++) {
/*  485 */             BlockWithFloat blockThreshold = nonZeroBlockThresholds.get(k);
/*  486 */             thresholdSum += blockThreshold.percentage()[0] / 100.0F / thresholdTotal;
/*  487 */             if (thresholdSum > 0.99F && k == nonZeroBlockThresholds.size() - 1) {
/*  488 */               thresholdSum = 1.0F;
/*      */             }
/*  490 */             if (thresholdSum > 1.0F) thresholdSum = 1.0F;
/*      */             
/*  492 */             int lowerThreshold = Math.round(thresholdSum * 255.0F - 1.0F);
/*  493 */             int upperThreshold = Math.round(thresholdSum * 255.0F + 1.0F);
/*      */             
/*  495 */             if (lowerThreshold < 0) lowerThreshold = 0; 
/*  496 */             if (upperThreshold > 255) upperThreshold = 255;
/*      */             
/*  498 */             for (int m = lowerThreshold; m <= upperThreshold; m++) {
/*  499 */               thresholdMarkers[m] = true;
/*      */             }
/*      */           } 
/*      */         } else {
/*      */           
/*  504 */           float thresholdTotal = 0.0F;
/*  505 */           for (int j = 0; j < nonZeroBlockThresholds.size(); j++) {
/*  506 */             BlockWithFloat blockThreshold = nonZeroBlockThresholds.get(j);
/*  507 */             thresholdTotal += blockThreshold.percentage()[0] / 100.0F;
/*      */           } 
/*  509 */           if (thresholdTotal < 1.0F) thresholdTotal = 1.0F;
/*      */ 
/*      */           
/*  512 */           float totalSamples = (this.frequencyIterations * 8192);
/*  513 */           int thresholdIndex = 0;
/*  514 */           float thresholdAmount = ((BlockWithFloat)nonZeroBlockThresholds.get(0)).percentage()[0] / 100.0F / thresholdTotal;
/*  515 */           float currentAmount = 0.0F;
/*  516 */           float totalThreshold = thresholdAmount;
/*      */           
/*  518 */           for (int frequencyIndex = 0; frequencyIndex < this.frequencyCounts.length; frequencyIndex++) {
/*  519 */             float oldCurrentAmount = currentAmount;
/*  520 */             currentAmount += this.frequencyCounts[frequencyIndex] / totalSamples;
/*      */             
/*  522 */             if (currentAmount >= thresholdAmount) {
/*      */               
/*  524 */               float partialDistance = (thresholdAmount - oldCurrentAmount) / (currentAmount - oldCurrentAmount);
/*  525 */               float thresholdSum = ((frequencyIndex - 1) + partialDistance) / 63.0F;
/*      */ 
/*      */               
/*  528 */               if (totalThreshold > 0.995F && thresholdIndex == nonZeroBlockThresholds.size() - 1) {
/*  529 */                 thresholdSum = 1.0F;
/*      */               }
/*      */ 
/*      */               
/*  533 */               int lowerThreshold = Math.round(thresholdSum * 255.0F - 1.0F);
/*  534 */               int upperThreshold = Math.round(thresholdSum * 255.0F + 1.0F);
/*  535 */               if (lowerThreshold < 0) lowerThreshold = 0; 
/*  536 */               if (upperThreshold > 255) upperThreshold = 255; 
/*  537 */               for (int k = lowerThreshold; k <= upperThreshold; k++) {
/*  538 */                 thresholdMarkers[k] = true;
/*      */               }
/*      */ 
/*      */               
/*  542 */               thresholdIndex++;
/*  543 */               currentAmount -= thresholdAmount;
/*  544 */               if (thresholdIndex >= nonZeroBlockThresholds.size())
/*  545 */                 break;  thresholdAmount = ((BlockWithFloat)nonZeroBlockThresholds.get(thresholdIndex)).percentage()[0] / 100.0F / thresholdTotal;
/*  546 */               totalThreshold += thresholdAmount;
/*      */             } 
/*      */           } 
/*      */           
/*  550 */           if (thresholdIndex < nonZeroBlockThresholds.size()) {
/*  551 */             thresholdMarkers[254] = true;
/*  552 */             thresholdMarkers[255] = true;
/*      */           } 
/*      */         } 
/*      */       }
/*      */       
/*  557 */       int minSize = 0;
/*  558 */       if (this.noiseType[0] == 3 && this.metaballRange[0] > 0.0F) {
/*  559 */         minSize = 1;
/*      */       }
/*      */       
/*  562 */       float sum = 0.0F;
/*  563 */       float[] cumulative = new float[256]; int i;
/*  564 */       for (i = 0; i < 256; i++) {
/*  565 */         float indexF = i / 255.0F * 63.0F;
/*  566 */         int indexLower = (int)Math.floor(indexF);
/*  567 */         int indexUpper = (int)Math.ceil(indexF);
/*  568 */         float frac = indexF - indexLower;
/*      */         
/*  570 */         float frequencyCountLower = this.frequencyCounts[indexLower];
/*  571 */         float frequencyCountUpper = this.frequencyCounts[indexUpper];
/*      */         
/*  573 */         float count = frequencyCountLower * (1.0F - frac) + frequencyCountUpper * frac;
/*  574 */         sum += count;
/*  575 */         cumulative[i] = sum;
/*      */         
/*  577 */         int size = (int)Math.floor((count / this.maxFrequency * 64.0F));
/*  578 */         if (size > 64) size = 64; 
/*  579 */         if (size < minSize) size = minSize;
/*      */         
/*  581 */         int set = -1;
/*  582 */         int unset = -16777216;
/*      */         
/*  584 */         if (thresholdMarkers[i]) {
/*  585 */           set = -65536;
/*  586 */           unset = -8388608;
/*      */         } 
/*      */         int y;
/*  589 */         for (y = 0; y < size; y++) {
/*  590 */           densityPixels.method_61941(i, y, set);
/*      */         }
/*  592 */         for (y = size; y < 64; y++) {
/*  593 */           densityPixels.method_61941(i, y, unset);
/*      */         }
/*      */       } 
/*      */       
/*  597 */       for (i = 0; i < 256; i++) {
/*  598 */         int size = (int)Math.floor((cumulative[i] / sum * 64.0F));
/*  599 */         if (size > 64) size = 64; 
/*  600 */         if (size < minSize) size = minSize;
/*      */         
/*  602 */         int set = -1;
/*  603 */         int unset = -16777216;
/*      */         
/*  605 */         if (thresholdMarkers[i]) {
/*  606 */           set = -65536;
/*  607 */           unset = -8388608;
/*      */         } 
/*      */         int y;
/*  610 */         for (y = 0; y < size; y++) {
/*  611 */           cumulativePixels.method_61941(i, y, set);
/*      */         }
/*  613 */         for (y = size; y < 64; y++) {
/*  614 */           cumulativePixels.method_61941(i, y, unset);
/*      */         }
/*      */       } 
/*      */       
/*  618 */       this.cumulativeDistributionTexture.method_4524();
/*  619 */       this.probabilityDensityTexture.method_4524();
/*      */     } 
/*      */     
/*  622 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/*  623 */     this.presetWidget.displayImgui(settingsChanged);
/*      */     
/*  625 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.noise_painter.noise_preview"));
/*  626 */     ImGui.image(this.previewTexture.method_4624(), 256.0F, 256.0F, 0.0F, 1.0F, 1.0F, 0.0F);
/*      */     
/*  628 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.noise_painter.cumulative_distribution"));
/*  629 */     ImGui.image(this.cumulativeDistributionTexture.method_4624(), 256.0F, 64.0F, 0.0F, 1.0F, 1.0F, 0.0F);
/*      */     
/*  631 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.noise_painter.probability_density"));
/*  632 */     ImGui.image(this.probabilityDensityTexture.method_4624(), 256.0F, 64.0F, 0.0F, 1.0F, 1.0F, 0.0F);
/*      */   }
/*      */   
/*      */   private boolean canCopyProperties() {
/*  636 */     for (BlockWithFloat blockThreshold : this.blockThresholds) {
/*  637 */       if (!blockThreshold.blockState().getProperties().isEmpty()) {
/*  638 */         return true;
/*      */       }
/*      */     } 
/*  641 */     return false;
/*      */   }
/*      */   
/*      */   private boolean canTypeReplace() {
/*  645 */     for (BlockWithFloat blockThreshold : this.blockThresholds) {
/*  646 */       if (FamilyMap.getFamilyForBase(blockThreshold.blockState().getVanillaState().method_26204()) == null) {
/*  647 */         return false;
/*      */       }
/*      */     } 
/*  650 */     return true;
/*      */   }
/*      */   
/*      */   private void updateFrequenciesWithSampling() {
/*  654 */     if (this.currentNoise == null) updateNoise();
/*      */     
/*  656 */     int scaleX = (this.noiseType[0] == 4) ? 1 : this.noiseScaleX.get();
/*  657 */     int scaleY = (this.noiseType[0] == 4) ? 1 : (this.anisotropic ? this.noiseScaleY.get() : this.noiseScaleX.get());
/*  658 */     int scaleZ = (this.noiseType[0] == 4) ? 1 : (this.anisotropic ? this.noiseScaleZ.get() : this.noiseScaleX.get());
/*      */     
/*  660 */     updateFrequenciesWithSamplingForArray(this.frequencyCounts, scaleX, scaleY, scaleZ, this.threeDimensionalMode);
/*  661 */     for (int frequencyCount : this.frequencyCounts) {
/*  662 */       if (frequencyCount > this.maxFrequency) this.maxFrequency = frequencyCount; 
/*      */     } 
/*  664 */     this.frequencyIterations++;
/*      */   }
/*      */   
/*      */   private void updateFrequenciesWithSamplingForArray(int[] frequencyCounts, int scaleX, int scaleY, int scaleZ, boolean threeDimensionalMode) {
/*  668 */     if (this.currentNoise == null) throw new FaultyImplementationError();
/*      */     
/*  670 */     Random random = ThreadLocalRandom.current();
/*  671 */     for (int i = 0; i < 8192; i++) {
/*      */       float noise;
/*  673 */       int x = random.nextInt() & 0xBFFFFFFF;
/*  674 */       int y = random.nextInt() & 0xBFFFFFFF;
/*  675 */       if (threeDimensionalMode) {
/*  676 */         int z = random.nextInt() & 0xBFFFFFFF;
/*  677 */         noise = this.currentNoise.evaluate((x + 0.5D) / scaleX, (y + 0.5D) / scaleY, (z + 0.5D) / scaleZ);
/*      */       } else {
/*  679 */         noise = this.currentNoise.evaluate((x + 0.5D) / scaleX, (y + 0.5D) / scaleY);
/*      */       } 
/*      */       
/*  682 */       int index = Math.round(noise * (frequencyCounts.length - 1));
/*  683 */       frequencyCounts[index] = frequencyCounts[index] + 1;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void updateNoise() {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: getfield octaves : [I
/*      */     //   4: iconst_0
/*      */     //   5: iaload
/*      */     //   6: istore_1
/*      */     //   7: aload_0
/*      */     //   8: getfield noiseSeed : Limgui/type/ImString;
/*      */     //   11: invokestatic getString : (Limgui/type/ImString;)Ljava/lang/String;
/*      */     //   14: invokevirtual trim : ()Ljava/lang/String;
/*      */     //   17: astore_3
/*      */     //   18: aload_3
/*      */     //   19: invokevirtual isEmpty : ()Z
/*      */     //   22: ifeq -> 33
/*      */     //   25: aload_0
/*      */     //   26: getfield defaultRandomValue : I
/*      */     //   29: istore_2
/*      */     //   30: goto -> 87
/*      */     //   33: aload_3
/*      */     //   34: invokestatic parseInt : (Ljava/lang/String;)I
/*      */     //   37: istore_2
/*      */     //   38: goto -> 87
/*      */     //   41: astore #4
/*      */     //   43: iconst_0
/*      */     //   44: istore_2
/*      */     //   45: aload_3
/*      */     //   46: invokevirtual toCharArray : ()[C
/*      */     //   49: astore #5
/*      */     //   51: aload #5
/*      */     //   53: arraylength
/*      */     //   54: istore #6
/*      */     //   56: iconst_0
/*      */     //   57: istore #7
/*      */     //   59: iload #7
/*      */     //   61: iload #6
/*      */     //   63: if_icmpge -> 87
/*      */     //   66: aload #5
/*      */     //   68: iload #7
/*      */     //   70: caload
/*      */     //   71: istore #8
/*      */     //   73: bipush #31
/*      */     //   75: iload_2
/*      */     //   76: imul
/*      */     //   77: iload #8
/*      */     //   79: iadd
/*      */     //   80: istore_2
/*      */     //   81: iinc #7, 1
/*      */     //   84: goto -> 59
/*      */     //   87: aload_0
/*      */     //   88: aload_0
/*      */     //   89: getfield noiseType : [I
/*      */     //   92: iconst_0
/*      */     //   93: iaload
/*      */     //   94: tableswitch default -> 631, 0 -> 132, 1 -> 211, 2 -> 307, 3 -> 434, 4 -> 537, 5 -> 549
/*      */     //   132: iload_1
/*      */     //   133: iconst_1
/*      */     //   134: if_icmpgt -> 149
/*      */     //   137: new com/moulberry/axiom/noise/SimplexNoise
/*      */     //   140: dup
/*      */     //   141: iload_2
/*      */     //   142: i2l
/*      */     //   143: invokespecial <init> : (J)V
/*      */     //   146: goto -> 639
/*      */     //   149: iload_1
/*      */     //   150: anewarray com/moulberry/axiom/noise/NoiseInterface
/*      */     //   153: astore #4
/*      */     //   155: iconst_0
/*      */     //   156: istore #5
/*      */     //   158: iload #5
/*      */     //   160: iload_1
/*      */     //   161: if_icmpge -> 187
/*      */     //   164: aload #4
/*      */     //   166: iload #5
/*      */     //   168: new com/moulberry/axiom/noise/SimplexNoise
/*      */     //   171: dup
/*      */     //   172: iload_2
/*      */     //   173: iload #5
/*      */     //   175: iadd
/*      */     //   176: i2l
/*      */     //   177: invokespecial <init> : (J)V
/*      */     //   180: aastore
/*      */     //   181: iinc #5, 1
/*      */     //   184: goto -> 158
/*      */     //   187: new com/moulberry/axiom/noise/FBMNoise
/*      */     //   190: dup
/*      */     //   191: aload_0
/*      */     //   192: getfield lacunarity : [F
/*      */     //   195: iconst_0
/*      */     //   196: faload
/*      */     //   197: aload_0
/*      */     //   198: getfield gain : [F
/*      */     //   201: iconst_0
/*      */     //   202: faload
/*      */     //   203: aload #4
/*      */     //   205: invokespecial <init> : (FF[Lcom/moulberry/axiom/noise/NoiseInterface;)V
/*      */     //   208: goto -> 639
/*      */     //   211: aload_0
/*      */     //   212: getfield jitter : [F
/*      */     //   215: iconst_0
/*      */     //   216: faload
/*      */     //   217: fstore #4
/*      */     //   219: iload_1
/*      */     //   220: iconst_1
/*      */     //   221: if_icmpgt -> 238
/*      */     //   224: new com/moulberry/axiom/noise/VoronoiEdgesNoise
/*      */     //   227: dup
/*      */     //   228: iload_2
/*      */     //   229: i2l
/*      */     //   230: fload #4
/*      */     //   232: invokespecial <init> : (JF)V
/*      */     //   235: goto -> 639
/*      */     //   238: iload_1
/*      */     //   239: anewarray com/moulberry/axiom/noise/NoiseInterface
/*      */     //   242: astore #5
/*      */     //   244: iconst_0
/*      */     //   245: istore #6
/*      */     //   247: iload #6
/*      */     //   249: iload_1
/*      */     //   250: if_icmpge -> 283
/*      */     //   253: aload #5
/*      */     //   255: iload #6
/*      */     //   257: new com/moulberry/axiom/noise/VoronoiEdgesNoise
/*      */     //   260: dup
/*      */     //   261: iload_2
/*      */     //   262: i2l
/*      */     //   263: ldc2_w 10
/*      */     //   266: iload #6
/*      */     //   268: i2l
/*      */     //   269: lmul
/*      */     //   270: ladd
/*      */     //   271: fload #4
/*      */     //   273: invokespecial <init> : (JF)V
/*      */     //   276: aastore
/*      */     //   277: iinc #6, 1
/*      */     //   280: goto -> 247
/*      */     //   283: new com/moulberry/axiom/noise/FBMNoise
/*      */     //   286: dup
/*      */     //   287: aload_0
/*      */     //   288: getfield lacunarity : [F
/*      */     //   291: iconst_0
/*      */     //   292: faload
/*      */     //   293: aload_0
/*      */     //   294: getfield gain : [F
/*      */     //   297: iconst_0
/*      */     //   298: faload
/*      */     //   299: aload #5
/*      */     //   301: invokespecial <init> : (FF[Lcom/moulberry/axiom/noise/NoiseInterface;)V
/*      */     //   304: goto -> 639
/*      */     //   307: aload_0
/*      */     //   308: getfield jitter : [F
/*      */     //   311: iconst_0
/*      */     //   312: faload
/*      */     //   313: fstore #4
/*      */     //   315: aload_0
/*      */     //   316: getfield worleyFirstFactor : [F
/*      */     //   319: iconst_0
/*      */     //   320: faload
/*      */     //   321: fstore #5
/*      */     //   323: aload_0
/*      */     //   324: getfield worleySecondFactor : [F
/*      */     //   327: iconst_0
/*      */     //   328: faload
/*      */     //   329: fstore #6
/*      */     //   331: aload_0
/*      */     //   332: getfield worleyThirdFactor : [F
/*      */     //   335: iconst_0
/*      */     //   336: faload
/*      */     //   337: fstore #7
/*      */     //   339: iload_1
/*      */     //   340: iconst_1
/*      */     //   341: if_icmpgt -> 364
/*      */     //   344: new com/moulberry/axiom/noise/WorleyNoise
/*      */     //   347: dup
/*      */     //   348: iload_2
/*      */     //   349: i2l
/*      */     //   350: fload #4
/*      */     //   352: fload #5
/*      */     //   354: fload #6
/*      */     //   356: fload #7
/*      */     //   358: invokespecial <init> : (JFFFF)V
/*      */     //   361: goto -> 639
/*      */     //   364: iload_1
/*      */     //   365: anewarray com/moulberry/axiom/noise/NoiseInterface
/*      */     //   368: astore #8
/*      */     //   370: iconst_0
/*      */     //   371: istore #9
/*      */     //   373: iload #9
/*      */     //   375: iload_1
/*      */     //   376: if_icmpge -> 410
/*      */     //   379: aload #8
/*      */     //   381: iload #9
/*      */     //   383: new com/moulberry/axiom/noise/WorleyNoise
/*      */     //   386: dup
/*      */     //   387: iload_2
/*      */     //   388: iload #9
/*      */     //   390: iadd
/*      */     //   391: i2l
/*      */     //   392: fload #4
/*      */     //   394: fload #5
/*      */     //   396: fload #6
/*      */     //   398: fload #7
/*      */     //   400: invokespecial <init> : (JFFFF)V
/*      */     //   403: aastore
/*      */     //   404: iinc #9, 1
/*      */     //   407: goto -> 373
/*      */     //   410: new com/moulberry/axiom/noise/FBMNoise
/*      */     //   413: dup
/*      */     //   414: aload_0
/*      */     //   415: getfield lacunarity : [F
/*      */     //   418: iconst_0
/*      */     //   419: faload
/*      */     //   420: aload_0
/*      */     //   421: getfield gain : [F
/*      */     //   424: iconst_0
/*      */     //   425: faload
/*      */     //   426: aload #8
/*      */     //   428: invokespecial <init> : (FF[Lcom/moulberry/axiom/noise/NoiseInterface;)V
/*      */     //   431: goto -> 639
/*      */     //   434: aload_0
/*      */     //   435: getfield jitter : [F
/*      */     //   438: iconst_0
/*      */     //   439: faload
/*      */     //   440: fstore #4
/*      */     //   442: iload_1
/*      */     //   443: iconst_1
/*      */     //   444: if_icmpgt -> 467
/*      */     //   447: new com/moulberry/axiom/noise/MetaballNoise
/*      */     //   450: dup
/*      */     //   451: iload_2
/*      */     //   452: i2l
/*      */     //   453: fload #4
/*      */     //   455: aload_0
/*      */     //   456: getfield metaballRange : [F
/*      */     //   459: iconst_0
/*      */     //   460: faload
/*      */     //   461: invokespecial <init> : (JFF)V
/*      */     //   464: goto -> 639
/*      */     //   467: iload_1
/*      */     //   468: anewarray com/moulberry/axiom/noise/NoiseInterface
/*      */     //   471: astore #5
/*      */     //   473: iconst_0
/*      */     //   474: istore #6
/*      */     //   476: iload #6
/*      */     //   478: iload_1
/*      */     //   479: if_icmpge -> 513
/*      */     //   482: aload #5
/*      */     //   484: iload #6
/*      */     //   486: new com/moulberry/axiom/noise/MetaballNoise
/*      */     //   489: dup
/*      */     //   490: iload_2
/*      */     //   491: iload #6
/*      */     //   493: iadd
/*      */     //   494: i2l
/*      */     //   495: fload #4
/*      */     //   497: aload_0
/*      */     //   498: getfield metaballRange : [F
/*      */     //   501: iconst_0
/*      */     //   502: faload
/*      */     //   503: invokespecial <init> : (JFF)V
/*      */     //   506: aastore
/*      */     //   507: iinc #6, 1
/*      */     //   510: goto -> 476
/*      */     //   513: new com/moulberry/axiom/noise/FBMNoise
/*      */     //   516: dup
/*      */     //   517: aload_0
/*      */     //   518: getfield lacunarity : [F
/*      */     //   521: iconst_0
/*      */     //   522: faload
/*      */     //   523: aload_0
/*      */     //   524: getfield gain : [F
/*      */     //   527: iconst_0
/*      */     //   528: faload
/*      */     //   529: aload #5
/*      */     //   531: invokespecial <init> : (FF[Lcom/moulberry/axiom/noise/NoiseInterface;)V
/*      */     //   534: goto -> 639
/*      */     //   537: new com/moulberry/axiom/noise/WhiteNoise
/*      */     //   540: dup
/*      */     //   541: iload_2
/*      */     //   542: i2l
/*      */     //   543: invokespecial <init> : (J)V
/*      */     //   546: goto -> 639
/*      */     //   549: aload_0
/*      */     //   550: getfield noiseScaleX : Limgui/type/ImInt;
/*      */     //   553: invokevirtual get : ()I
/*      */     //   556: istore #4
/*      */     //   558: aload_0
/*      */     //   559: getfield anisotropic : Z
/*      */     //   562: ifeq -> 575
/*      */     //   565: aload_0
/*      */     //   566: getfield noiseScaleY : Limgui/type/ImInt;
/*      */     //   569: invokevirtual get : ()I
/*      */     //   572: goto -> 582
/*      */     //   575: aload_0
/*      */     //   576: getfield noiseScaleX : Limgui/type/ImInt;
/*      */     //   579: invokevirtual get : ()I
/*      */     //   582: istore #5
/*      */     //   584: aload_0
/*      */     //   585: getfield anisotropic : Z
/*      */     //   588: ifeq -> 601
/*      */     //   591: aload_0
/*      */     //   592: getfield noiseScaleZ : Limgui/type/ImInt;
/*      */     //   595: invokevirtual get : ()I
/*      */     //   598: goto -> 608
/*      */     //   601: aload_0
/*      */     //   602: getfield noiseScaleX : Limgui/type/ImInt;
/*      */     //   605: invokevirtual get : ()I
/*      */     //   608: istore #6
/*      */     //   610: new com/moulberry/axiom/noise/SplatterNoise
/*      */     //   613: dup
/*      */     //   614: iload_2
/*      */     //   615: i2l
/*      */     //   616: iload #4
/*      */     //   618: i2f
/*      */     //   619: iload #5
/*      */     //   621: i2f
/*      */     //   622: iload #6
/*      */     //   624: i2f
/*      */     //   625: invokespecial <init> : (JFFF)V
/*      */     //   628: goto -> 639
/*      */     //   631: new com/moulberry/axiom/exceptions/FaultyImplementationError
/*      */     //   634: dup
/*      */     //   635: invokespecial <init> : ()V
/*      */     //   638: athrow
/*      */     //   639: putfield currentNoise : Lcom/moulberry/axiom/noise/NoiseInterface;
/*      */     //   642: return
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #688	-> 0
/*      */     //   #691	-> 7
/*      */     //   #692	-> 18
/*      */     //   #693	-> 25
/*      */     //   #696	-> 33
/*      */     //   #702	-> 38
/*      */     //   #697	-> 41
/*      */     //   #698	-> 43
/*      */     //   #699	-> 45
/*      */     //   #700	-> 73
/*      */     //   #699	-> 81
/*      */     //   #705	-> 87
/*      */     //   #707	-> 132
/*      */     //   #708	-> 137
/*      */     //   #710	-> 149
/*      */     //   #711	-> 155
/*      */     //   #712	-> 164
/*      */     //   #711	-> 181
/*      */     //   #714	-> 187
/*      */     //   #718	-> 211
/*      */     //   #719	-> 219
/*      */     //   #720	-> 224
/*      */     //   #722	-> 238
/*      */     //   #723	-> 244
/*      */     //   #724	-> 253
/*      */     //   #723	-> 277
/*      */     //   #726	-> 283
/*      */     //   #730	-> 307
/*      */     //   #731	-> 315
/*      */     //   #732	-> 323
/*      */     //   #733	-> 331
/*      */     //   #735	-> 339
/*      */     //   #736	-> 344
/*      */     //   #738	-> 364
/*      */     //   #739	-> 370
/*      */     //   #740	-> 379
/*      */     //   #739	-> 404
/*      */     //   #742	-> 410
/*      */     //   #746	-> 434
/*      */     //   #747	-> 442
/*      */     //   #748	-> 447
/*      */     //   #750	-> 467
/*      */     //   #751	-> 473
/*      */     //   #752	-> 482
/*      */     //   #751	-> 507
/*      */     //   #754	-> 513
/*      */     //   #757	-> 537
/*      */     //   #759	-> 549
/*      */     //   #760	-> 558
/*      */     //   #761	-> 584
/*      */     //   #763	-> 610
/*      */     //   #765	-> 631
/*      */     //   #768	-> 642
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   30	3	2	seed	I
/*      */     //   38	3	2	seed	I
/*      */     //   73	8	8	c	C
/*      */     //   43	44	4	numberFormatException	Ljava/lang/NumberFormatException;
/*      */     //   158	29	5	i	I
/*      */     //   155	56	4	noises	[Lcom/moulberry/axiom/noise/NoiseInterface;
/*      */     //   247	36	6	i	I
/*      */     //   244	63	5	noises	[Lcom/moulberry/axiom/noise/NoiseInterface;
/*      */     //   219	88	4	jitter	F
/*      */     //   373	37	9	i	I
/*      */     //   370	64	8	noises	[Lcom/moulberry/axiom/noise/NoiseInterface;
/*      */     //   315	119	4	jitter	F
/*      */     //   323	111	5	firstFactor	F
/*      */     //   331	103	6	secondFactor	F
/*      */     //   339	95	7	thirdFactor	F
/*      */     //   476	37	6	i	I
/*      */     //   473	64	5	noises	[Lcom/moulberry/axiom/noise/NoiseInterface;
/*      */     //   442	95	4	jitter	F
/*      */     //   558	73	4	scaleX	I
/*      */     //   584	47	5	scaleY	I
/*      */     //   610	21	6	scaleZ	I
/*      */     //   0	643	0	this	Lcom/moulberry/axiom/tools/noise_painter/NoisePainterTool;
/*      */     //   7	636	1	octaves	I
/*      */     //   45	598	2	seed	I
/*      */     //   18	625	3	seedStr	Ljava/lang/String;
/*      */     // Exception table:
/*      */     //   from	to	target	type
/*      */     //   33	38	41	java/lang/NumberFormatException
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static final class CalculatedBlockThreshold
/*      */     extends Record
/*      */   {
/*      */     private final float threshold;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private final int argb;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private final CustomBlockState blockState;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private final Set<class_2769<?>> randomizedProperties;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/noise_painter/NoisePainterTool$CalculatedBlockThreshold;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #770	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/tools/noise_painter/NoisePainterTool$CalculatedBlockThreshold;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/noise_painter/NoisePainterTool$CalculatedBlockThreshold;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #770	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/tools/noise_painter/NoisePainterTool$CalculatedBlockThreshold;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public final boolean equals(Object o) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/noise_painter/NoisePainterTool$CalculatedBlockThreshold;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #770	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/tools/noise_painter/NoisePainterTool$CalculatedBlockThreshold;
/*      */       //   0	8	1	o	Ljava/lang/Object;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     CalculatedBlockThreshold(float threshold, int argb, CustomBlockState blockState, Set<class_2769<?>> randomizedProperties) {
/*  770 */       this.threshold = threshold; this.argb = argb; this.blockState = blockState; this.randomizedProperties = randomizedProperties; } public float threshold() { return this.threshold; } public int argb() { return this.argb; } public CustomBlockState blockState() { return this.blockState; } public Set<class_2769<?>> randomizedProperties() { return this.randomizedProperties; }
/*      */      }
/*      */   @NotNull
/*      */   private List<CalculatedBlockThreshold> calculateBlockThresholds() {
/*  774 */     List<CalculatedBlockThreshold> thresholdInformation = new ArrayList<>();
/*      */     
/*  776 */     List<BlockWithFloat> nonZeroBlockThresholds = new ArrayList<>();
/*  777 */     for (BlockWithFloat blockWithFloat : this.blockThresholds) {
/*  778 */       if (blockWithFloat.percentage()[0] > 1.0E-5D) nonZeroBlockThresholds.add(blockWithFloat);
/*      */     
/*      */     } 
/*  781 */     if (nonZeroBlockThresholds.isEmpty()) return List.of();
/*      */     
/*  783 */     if (this.blockMode[0] == 1 || this.noiseType[0] == 4) {
/*      */       
/*  785 */       float thresholdTotal = 0.0F;
/*  786 */       for (int i = 0; i < nonZeroBlockThresholds.size(); i++) {
/*  787 */         BlockWithFloat blockThreshold = nonZeroBlockThresholds.get(i);
/*  788 */         thresholdTotal += blockThreshold.percentage()[0] / 100.0F;
/*      */       } 
/*  790 */       if (thresholdTotal < 1.0F) thresholdTotal = 1.0F;
/*      */ 
/*      */       
/*  793 */       float thresholdSum = 0.0F;
/*  794 */       for (int j = 0; j < nonZeroBlockThresholds.size(); j++) {
/*  795 */         BlockWithFloat blockThreshold = nonZeroBlockThresholds.get(j);
/*  796 */         thresholdSum += blockThreshold.percentage()[0] / 100.0F / thresholdTotal;
/*      */ 
/*      */         
/*  799 */         if (thresholdSum > 0.99F && j == nonZeroBlockThresholds.size() - 1) {
/*  800 */           thresholdSum = 1.0F;
/*      */         }
/*      */ 
/*      */         
/*  804 */         int colour = Math.round(255.0F - 255.0F * j / nonZeroBlockThresholds.size());
/*  805 */         thresholdInformation.add(new CalculatedBlockThreshold(thresholdSum, 0xFF000000 | colour * 65793, blockThreshold
/*  806 */               .blockState(), blockThreshold.randomProperties()));
/*      */       } 
/*      */     } else {
/*      */       
/*  810 */       float thresholdTotal = 0.0F;
/*  811 */       for (int i = 0; i < nonZeroBlockThresholds.size(); i++) {
/*  812 */         BlockWithFloat blockThreshold = nonZeroBlockThresholds.get(i);
/*  813 */         thresholdTotal += blockThreshold.percentage()[0] / 100.0F;
/*      */       } 
/*  815 */       if (thresholdTotal < 1.0F) thresholdTotal = 1.0F;
/*      */ 
/*      */       
/*  818 */       float totalSamples = (this.frequencyIterations * 8192);
/*  819 */       int thresholdIndex = 0;
/*  820 */       float thresholdAmount = ((BlockWithFloat)nonZeroBlockThresholds.get(0)).percentage()[0] / 100.0F / thresholdTotal;
/*  821 */       float currentAmount = 0.0F;
/*  822 */       float totalThreshold = thresholdAmount;
/*      */       
/*      */       int frequencyIndex;
/*  825 */       label63: for (frequencyIndex = 0; frequencyIndex < this.frequencyCounts.length; frequencyIndex++) {
/*  826 */         float oldCurrentAmount = currentAmount;
/*  827 */         currentAmount += this.frequencyCounts[frequencyIndex] / totalSamples;
/*      */         
/*  829 */         while (currentAmount >= thresholdAmount) {
/*      */           
/*  831 */           float partialDistance = (thresholdAmount - oldCurrentAmount) / (currentAmount - oldCurrentAmount);
/*  832 */           float thresholdSum = ((frequencyIndex - 1) + partialDistance) / 63.0F;
/*      */ 
/*      */           
/*  835 */           if (totalThreshold > 0.995F && thresholdIndex == nonZeroBlockThresholds.size() - 1) {
/*  836 */             thresholdSum = 1.0F;
/*      */           }
/*      */           
/*  839 */           int distanceFromEnd = nonZeroBlockThresholds.size() - 1 - thresholdIndex;
/*  840 */           float thresholdSumMax = 1.0F - 0.001F * distanceFromEnd;
/*  841 */           if (thresholdSum > thresholdSumMax) thresholdSum = thresholdSumMax;
/*      */ 
/*      */           
/*  844 */           int colour = Math.round(255.0F - 255.0F * thresholdIndex / nonZeroBlockThresholds.size());
/*  845 */           BlockWithFloat blockWithFloat = nonZeroBlockThresholds.get(thresholdIndex);
/*  846 */           thresholdInformation.add(new CalculatedBlockThreshold(thresholdSum, 0xFF000000 | colour * 65793, blockWithFloat.blockState(), blockWithFloat.randomProperties()));
/*      */ 
/*      */           
/*  849 */           thresholdIndex++;
/*  850 */           currentAmount -= thresholdAmount;
/*  851 */           if (thresholdIndex >= nonZeroBlockThresholds.size())
/*  852 */             break label63;  thresholdAmount = ((BlockWithFloat)nonZeroBlockThresholds.get(thresholdIndex)).percentage()[0] / 100.0F / thresholdTotal;
/*  853 */           totalThreshold += thresholdAmount;
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  858 */       if (thresholdIndex < nonZeroBlockThresholds.size()) {
/*  859 */         int colour = Math.round(255.0F - 255.0F * thresholdIndex / nonZeroBlockThresholds.size());
/*  860 */         BlockWithFloat blockWithFloat = nonZeroBlockThresholds.get(thresholdIndex);
/*  861 */         thresholdInformation.add(new CalculatedBlockThreshold(1.0F, 0xFF000000 | colour * 65793, blockWithFloat.blockState(), blockWithFloat.randomProperties()));
/*      */       } 
/*      */     } 
/*      */     
/*  865 */     return thresholdInformation;
/*      */   }
/*      */ 
/*      */   
/*      */   public String listenForEsc() {
/*  870 */     if (!this.painting) return null; 
/*  871 */     return AxiomI18n.get("axiom.widget.cancel");
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean initiateAdjustment() {
/*  876 */     return this.brushWidget.initiateAdjustment();
/*      */   }
/*      */ 
/*      */   
/*      */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/*  881 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*      */   }
/*      */ 
/*      */   
/*      */   public String name() {
/*  886 */     return AxiomI18n.get("axiom.tool.noise_painter");
/*      */   }
/*      */ 
/*      */   
/*      */   public void writeSettings(class_2487 tag) {
/*  891 */     this.brushWidget.writeSettings(tag);
/*      */     
/*  893 */     tag.method_10556("ThreeDimensional", this.threeDimensionalMode);
/*  894 */     tag.method_10556("MaskSurface", this.maskSurface);
/*  895 */     tag.method_10556("Anisotropic", this.anisotropic);
/*  896 */     tag.method_10569("NoiseScaleX", this.noiseScaleX.get());
/*  897 */     tag.method_10569("NoiseScaleY", this.noiseScaleY.get());
/*  898 */     tag.method_10569("NoiseScaleZ", this.noiseScaleZ.get());
/*      */     
/*  900 */     tag.method_10569("NoiseType", this.noiseType[0]);
/*  901 */     tag.method_10582("NoiseSeed", ImGuiHelper.getString(this.noiseSeed));
/*      */     
/*  903 */     tag.method_10569("Octaves", this.octaves[0]);
/*  904 */     tag.method_10548("Lacunarity", this.lacunarity[0]);
/*  905 */     tag.method_10548("Gain", this.gain[0]);
/*      */ 
/*      */     
/*  908 */     tag.method_10548("Jitter", this.jitter[0]);
/*      */ 
/*      */     
/*  911 */     tag.method_10548("W1", this.worleyFirstFactor[0]);
/*  912 */     tag.method_10548("W2", this.worleySecondFactor[0]);
/*  913 */     tag.method_10548("W3", this.worleyThirdFactor[0]);
/*      */ 
/*      */     
/*  916 */     tag.method_10548("MetaballRange", this.metaballRange[0]);
/*      */ 
/*      */     
/*  919 */     tag.method_10569("BlockMode", this.blockMode[0]);
/*  920 */     class_2499 blockThresholds = new class_2499();
/*  921 */     for (BlockWithFloat blockWithFloat : this.blockThresholds) {
/*  922 */       class_2487 blockWithFloatTag = new class_2487();
/*  923 */       blockWithFloatTag.method_10582("Block", ServerCustomBlocks.serialize(blockWithFloat.blockState()));
/*  924 */       blockWithFloatTag.method_10548("Percentage", blockWithFloat.percentage()[0]);
/*  925 */       blockThresholds.add(blockWithFloatTag);
/*      */     } 
/*  927 */     tag.method_10566("BlockThresholds", (class_2520)blockThresholds);
/*      */   }
/*      */ 
/*      */   
/*      */   public void loadSettings(class_2487 tag) {
/*  932 */     this.brushWidget.loadSettings(tag);
/*      */     
/*  934 */     this.threeDimensionalMode = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "ThreeDimensional", true);
/*  935 */     this.maskSurface = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "MaskSurface", true);
/*  936 */     this.anisotropic = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "Anisotropic", false);
/*  937 */     this.noiseScaleX.set(VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "NoiseScaleX", 8));
/*  938 */     this.noiseScaleY.set(VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "NoiseScaleY", 8));
/*  939 */     this.noiseScaleZ.set(VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "NoiseScaleZ", 8));
/*      */     
/*  941 */     this.noiseType[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "NoiseType", 0);
/*  942 */     this.noiseSeed.set(VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "NoiseSeed", String.valueOf(this.defaultRandomValue)), false);
/*      */     
/*  944 */     this.octaves[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Octaves", 1);
/*  945 */     this.lacunarity[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Lacunarity", 2.0F);
/*  946 */     this.gain[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Gain", 0.5F);
/*      */ 
/*      */     
/*  949 */     this.jitter[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Jitter", 1.0F);
/*      */ 
/*      */     
/*  952 */     this.worleyFirstFactor[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "W1", -1.0F);
/*  953 */     this.worleySecondFactor[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "W2", 0.7F);
/*  954 */     this.worleyThirdFactor[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "W3", 0.3F);
/*      */ 
/*      */     
/*  957 */     this.metaballRange[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "MetaballRange", 1.0F);
/*      */ 
/*      */     
/*  960 */     this.blockMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BlockMode", 0);
/*      */     
/*  962 */     this.blockThresholds.clear();
/*  963 */     class_2499 blockPercentages = NbtHelper.getList(tag, "BlockThresholds", 10);
/*  964 */     for (class_2520 blockPercentageTag : blockPercentages) {
/*  965 */       class_2487 blockPercentage = (class_2487)blockPercentageTag;
/*  966 */       String block = VersionUtilsNbt.helperCompoundTagGetString(blockPercentage, "Block").get();
/*  967 */       float percentage = ((Float)VersionUtilsNbt.helperCompoundTagGetFloat(blockPercentage, "Percentage").get()).floatValue();
/*      */       
/*  969 */       this.blockThresholds.add(new BlockWithFloat(
/*  970 */             (CustomBlockState)Objects.requireNonNullElse(ServerCustomBlocks.deserialize(block), class_2246.field_10340.method_9564()), new float[] { percentage }, null));
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  976 */     if (this.blockThresholds.isEmpty()) {
/*  977 */       this.blockThresholds.add(new BlockWithFloat((CustomBlockState)class_2246.field_10340.method_9564(), new float[] { 50.0F }, null));
/*      */     }
/*      */     
/*  980 */     this.currentNoise = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean showToolSmoothing() {
/*  985 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public char iconChar() {
/*  990 */     return '';
/*      */   }
/*      */ 
/*      */   
/*      */   public String keybindId() {
/*  995 */     return "noise_painter";
/*      */   }
/*      */ 
/*      */   
/*      */   public int defaultKeybind() {
/* 1000 */     return 79;
/*      */   }
/*      */ 
/*      */   
/*      */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 1005 */     return EnumSet.of(AxiomPermission.TOOL_NOISEPAINTER, AxiomPermission.BUILD_SECTION);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\noise_painter\NoisePainterTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */