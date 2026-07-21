/*     */ package com.moulberry.axiom.tools.rock;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.funcinterfaces.IntIntIntFloatConsumer;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.noise.NoiseInterface;
/*     */ import com.moulberry.axiom.noise.SimplexNoise;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherMinSDF;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.GaussianBlurTable;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import imgui.type.ImString;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Objects;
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
/*     */ 
/*     */ public class RockTool implements Tool {
/*  50 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */   
/*     */   private boolean painting = false;
/*  53 */   private final Position2FloatMap influenceMap = new Position2FloatMap();
/*  54 */   private final PositionSet calculatedSet = new PositionSet();
/*  55 */   private final Position2FloatMap smoothedInfluenceMap = new Position2FloatMap();
/*  56 */   private GaussianBlurTable gaussianBlur = null;
/*  57 */   private AsyncToolPathProvider pathProvider = null;
/*  58 */   private NoiseInterface noise = null;
/*     */   
/*  60 */   private MaskElement cachedDestMask = null;
/*  61 */   private MaskContext cachedMaskContext = null;
/*     */ 
/*     */   
/*  64 */   private final BrushWidget brushWidget = new BrushWidget();
/*  65 */   private final int[] noiseRadius = new int[] { 5 };
/*  66 */   private final float[] noisiness = new float[] { 0.5F };
/*  67 */   private final float[] smoothingStddev = new float[] { 2.0F };
/*  68 */   private final ImString noiseSeed = new ImString();
/*  69 */   private final float[] solidBlockInfluence = new float[] { 2.0F };
/*     */   
/*     */   private boolean replaceSolidBlocks = false;
/*     */   private boolean extendToGround = false;
/*  73 */   private final PresetWidget presetWidget = new PresetWidget(this, "rock");
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  77 */     switch (action) {
/*     */       case UNDO:
/*  79 */         if (!this.painting) return UserAction.ActionResult.NOT_HANDLED; 
/*  80 */         reset();
/*  81 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/*  84 */         if (this.painting) {
/*  85 */           reset();
/*  86 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*  88 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */       
/*     */       case RIGHT_MOUSE:
/*  91 */         rightClick();
/*  92 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/*  95 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/* 102 */     this.painting = false;
/* 103 */     if (this.pathProvider != null) {
/* 104 */       this.pathProvider.close();
/* 105 */       this.pathProvider = null;
/*     */     } 
/*     */     
/* 108 */     this.cachedDestMask = null;
/* 109 */     this.cachedMaskContext = null;
/*     */     
/* 111 */     this.influenceMap.clear();
/* 112 */     this.calculatedSet.clear();
/* 113 */     this.smoothedInfluenceMap.clear();
/* 114 */     this.chunkedBlockRegion.clear();
/*     */   }
/*     */   
/*     */   private void rightClick() {
/* 118 */     if (!this.painting) {
/* 119 */       long seed; this.influenceMap.clear();
/* 120 */       this.calculatedSet.clear();
/* 121 */       this.chunkedBlockRegion.clear();
/* 122 */       this.painting = true;
/*     */       
/* 124 */       String seedStr = ImGuiHelper.getString(this.noiseSeed).trim();
/*     */       
/* 126 */       if (seedStr.isEmpty()) {
/* 127 */         seed = ThreadLocalRandom.current().nextLong();
/*     */       } else {
/*     */         try {
/* 130 */           seed = Long.parseLong(seedStr);
/* 131 */         } catch (NumberFormatException numberFormatException) {
/* 132 */           seed = 0L;
/* 133 */           for (char c : seedStr.toCharArray()) {
/* 134 */             seed = 31L * seed + c;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 139 */       this.noise = (NoiseInterface)new SimplexNoise(seed);
/*     */       
/* 141 */       BrushShape brushShape = this.brushWidget.getBrushShape();
/*     */       
/* 143 */       this.pathProvider = new AsyncToolPathProvider((AsyncToolPather)new AsyncToolPatherMinSDF(brushShape, createPatherTask()));
/*     */       
/* 145 */       float threshold = 0.01F;
/* 146 */       if (this.solidBlockInfluence[0] > 1.5F) {
/* 147 */         float solidBlockReinfluenceFactor = (this.solidBlockInfluence[0] - 1.0F) * 2.0F;
/* 148 */         threshold = 0.01F / solidBlockReinfluenceFactor;
/*     */       } 
/* 150 */       this.gaussianBlur = new GaussianBlurTable(this.smoothingStddev[0], threshold);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 156 */     if (!this.painting) {
/* 157 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 158 */       if (result == null) {
/* 159 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 163 */       Selection.render(camera, time, matrices, projection, 4);
/* 164 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 1);
/* 165 */     } else if (Tool.cancelUsing()) {
/* 166 */       reset();
/* 167 */     } else if (!Tool.isMouseDown(1)) {
/* 168 */       class_638 world = Objects.<class_638>requireNonNull((class_310.method_1551()).field_1687);
/* 169 */       class_2680 activeBlock = Tool.getActiveBlock();
/*     */       
/* 171 */       if (this.cachedDestMask == null) {
/* 172 */         this.cachedDestMask = MaskManager.getDestMask();
/* 173 */         this.cachedMaskContext = new MaskContext((class_1937)world);
/*     */       } 
/*     */       
/* 176 */       this.pathProvider.finish();
/* 177 */       performSmoothing(world, this.cachedDestMask, this.cachedMaskContext, activeBlock);
/* 178 */       this.smoothedInfluenceMap.clear();
/*     */       
/* 180 */       class_638 level = (class_310.method_1551()).field_1687;
/*     */       
/* 182 */       if (this.extendToGround && level != null) {
/* 183 */         class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 184 */         Position2ObjectMap<class_2680> newBlocks = new Position2ObjectMap(k -> new class_2680[4096]);
/*     */         
/* 186 */         this.chunkedBlockRegion.forEachEntry((x, y, z, block) -> {
/*     */               int yo = 1;
/*     */               
/*     */               while (yo < 256 && this.chunkedBlockRegion.getBlockStateOrAir(x, y - yo, z).method_26215()) {
/*     */                 class_2680 below = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - yo, z));
/*     */                 
/*     */                 if (below.method_26204() == class_2246.field_10243 || !below.method_45474()) {
/*     */                   break;
/*     */                 }
/*     */                 
/*     */                 newBlocks.put(x, y - yo, z, block);
/*     */                 
/*     */                 yo++;
/*     */               } 
/*     */             });
/* 201 */         Objects.requireNonNull(this.chunkedBlockRegion); newBlocks.forEachEntry(this.chunkedBlockRegion::addBlock);
/*     */       } 
/*     */       
/* 204 */       String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/* 205 */       String historyDescription = AxiomI18n.get("axiom.history_description.rock_tool", new Object[] { countString });
/* 206 */       RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/* 207 */       reset();
/*     */     } else {
/* 209 */       class_638 world = Objects.<class_638>requireNonNull((class_310.method_1551()).field_1687);
/* 210 */       class_2680 block = Tool.getActiveBlock();
/*     */       
/* 212 */       Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 214 */       if (this.cachedDestMask == null) {
/* 215 */         this.cachedDestMask = MaskManager.getDestMask();
/* 216 */         this.cachedMaskContext = new MaskContext((class_1937)world);
/*     */       } 
/*     */ 
/*     */       
/* 220 */       this.pathProvider.update();
/* 221 */       performSmoothing(world, this.cachedDestMask, this.cachedMaskContext, block);
/* 222 */       this.smoothedInfluenceMap.clear();
/*     */ 
/*     */       
/* 225 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 226 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void performSmoothing(class_638 world, MaskElement destMask, MaskContext maskContext, class_2680 block) {
/* 231 */     if (!this.gaussianBlur.isSingleValued()) {
/* 232 */       Position2FloatMap reinfluenceMap = new Position2FloatMap();
/*     */       
/* 234 */       float[] table = this.gaussianBlur.getTable();
/* 235 */       float threshold = 0.08F + table[table.length / 2] * 0.92F;
/* 236 */       float solidBlockReinfluenceFactor = (this.solidBlockInfluence[0] < 1.1F) ? 0.0F : ((this.solidBlockInfluence[0] - 1.0F) * 2.0F);
/*     */       
/* 238 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 239 */       this.gaussianBlur.applyBlurCheckThreshold(this.smoothedInfluenceMap, this.influenceMap, threshold, (x, y, z) -> {
/*     */             if (!destMask.test(maskContext.reset(), x, y, z)) {
/*     */               return;
/*     */             }
/*     */             if (!world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)).method_51366()) {
/*     */               this.chunkedBlockRegion.addBlock(x, y, z, block);
/*     */             } else if (solidBlockReinfluenceFactor > 0.0F) {
/*     */               if (this.replaceSolidBlocks) {
/*     */                 this.chunkedBlockRegion.addBlock(x, y, z, block);
/*     */               }
/*     */               reinfluenceMap.put(x, y, z, solidBlockReinfluenceFactor);
/*     */             } 
/*     */           });
/* 252 */       if (solidBlockReinfluenceFactor > 0.0F)
/* 253 */         this.gaussianBlur.applyBlurCheckThreshold(reinfluenceMap, this.influenceMap, threshold, (x, y, z) -> {
/*     */               if (!destMask.test(maskContext.reset(), x, y, z)) {
/*     */                 return;
/*     */               }
/*     */               if (this.replaceSolidBlocks || !world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)).method_51366()) {
/*     */                 this.chunkedBlockRegion.addBlock(x, y, z, block);
/*     */               }
/*     */             }); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private IntIntIntFloatConsumer createPatherTask() {
/* 265 */     class_638 world = Objects.<class_638>requireNonNull((class_310.method_1551()).field_1687);
/* 266 */     class_2338.class_2339 mutable = new class_2338.class_2339();
/* 267 */     MaskElement destMaskElement = MaskManager.getDestMask();
/* 268 */     MaskContext maskContext = new MaskContext((class_1937)world);
/* 269 */     float noisiness = this.noisiness[0];
/* 270 */     float scale = 1.0F / this.noiseRadius[0];
/*     */     
/* 272 */     class_2680 blockState = Tool.getActiveBlock();
/*     */     
/* 274 */     return (x, y, z, distance) -> {
/*     */         float noise;
/*     */         if (this.calculatedSet.contains(x, y, z))
/*     */           return; 
/*     */         if (noisiness >= 0.01D) {
/*     */           float v = this.noise.evaluate((x + 0.5D) * scale, (y + 0.5D) * scale, (z + 0.5D) * scale);
/*     */           noise = v * noisiness + 1.0F - noisiness;
/*     */         } else {
/*     */           noise = 1.0F;
/*     */         } 
/*     */         if (distance < noise) {
/*     */           this.calculatedSet.add(x, y, z);
/*     */           boolean isAir = !world.method_8320((class_2338)mutable.method_10103(x, y, z)).method_51366();
/*     */           if (this.gaussianBlur.isSingleValued()) {
/*     */             if (!isAir && !this.replaceSolidBlocks)
/*     */               return; 
/*     */             if (!destMaskElement.test(maskContext.reset(), x, y, z))
/*     */               return; 
/*     */             this.chunkedBlockRegion.addBlock(x, y, z, blockState);
/*     */           } else {
/*     */             this.smoothedInfluenceMap.put(x, y, z, isAir ? 1.0F : (1.0F + Math.min(1.0F, this.solidBlockInfluence[0])));
/*     */           } 
/*     */         } 
/*     */       };
/*     */   }
/*     */   
/*     */   public void displayImguiOptions() {
/* 301 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 302 */     boolean changed = this.brushWidget.displayImgui();
/*     */     
/* 304 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.noise"));
/*     */     
/* 306 */     ImGuiHelper.Label noiseRadius = ImGuiHelper.translateLabel("axiom.tool.rock.noise_radius");
/* 307 */     ImGuiHelper.Label noisiness = ImGuiHelper.translateLabel("axiom.tool.rock.noisiness");
/* 308 */     ImGuiHelper.Label noiseFieldSeed = ImGuiHelper.translateLabel("axiom.tool.rock.noise_field_seed");
/* 309 */     ImGuiHelper.LabelPosition labelPosition = ImGuiHelper.calcLabelPosition(new ImGuiHelper.Label[] { noiseRadius, noisiness, noiseFieldSeed });
/*     */     
/* 311 */     changed |= ImGuiHelper.drawLabelledWidget(noiseRadius, labelPosition, label -> ImGui.sliderInt(label, this.noiseRadius, 5, 30));
/*     */     
/* 313 */     changed |= ImGuiHelper.drawLabelledWidget(noisiness, labelPosition, label -> ImGui.sliderFloat(label, this.noisiness, 0.0F, 1.0F, "%.2f"));
/*     */     
/* 315 */     changed |= ImGuiHelper.drawLabelledWidget(noiseFieldSeed, labelPosition, label -> ImGui.inputTextWithHint(label, AxiomI18n.get("axiom.tool.rock.noise_field_seed.hint"), this.noiseSeed));
/*     */ 
/*     */     
/* 318 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.smoothing_options"));
/*     */     
/* 320 */     ImGuiHelper.Label smoothingStdDev = ImGuiHelper.translateLabel("axiom.tool.rock.smoothing_stddev");
/* 321 */     ImGuiHelper.Label meldStrength = ImGuiHelper.translateLabel("axiom.tool.rock.meld_strength");
/* 322 */     labelPosition = ImGuiHelper.calcLabelPosition(new ImGuiHelper.Label[] { smoothingStdDev, meldStrength });
/*     */     
/* 324 */     changed |= ImGuiHelper.drawLabelledWidget(smoothingStdDev, labelPosition, label -> ImGui.sliderFloat(label, this.smoothingStddev, 0.0F, 5.0F, "%.2f"));
/*     */     
/* 326 */     changed |= ImGuiHelper.drawLabelledWidget(meldStrength, labelPosition, label -> ImGui.sliderFloat(label, this.solidBlockInfluence, 0.0F, 3.0F, "%.2f"));
/*     */ 
/*     */     
/* 329 */     ImGuiHelper.separatorWithText("Other");
/* 330 */     if (ImGui.checkbox("Replace Solid Blocks", this.replaceSolidBlocks)) {
/* 331 */       this.replaceSolidBlocks = !this.replaceSolidBlocks;
/*     */     }
/* 333 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.extend_to_ground"), this.extendToGround)) {
/* 334 */       this.extendToGround = !this.extendToGround;
/*     */     }
/*     */     
/* 337 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 338 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 343 */     if (!this.painting) return null; 
/* 344 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 349 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 354 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 359 */     return AxiomI18n.get("axiom.tool.rock");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 364 */     this.brushWidget.writeSettings(tag);
/*     */     
/* 366 */     tag.method_10569("NoiseRadius", this.noiseRadius[0]);
/* 367 */     tag.method_10548("Noisiness", this.noisiness[0]);
/* 368 */     tag.method_10548("SmoothingStddev", this.smoothingStddev[0]);
/* 369 */     tag.method_10582("NoiseSeed", ImGuiHelper.getString(this.noiseSeed));
/* 370 */     tag.method_10548("SolidBlockInfluence", this.solidBlockInfluence[0]);
/* 371 */     tag.method_10556("ReplaceSolidBlocks", this.replaceSolidBlocks);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 376 */     this.brushWidget.loadSettings(tag);
/*     */     
/* 378 */     this.noiseRadius[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "NoiseRadius", 5);
/* 379 */     this.noisiness[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Noisiness", 0.5F);
/* 380 */     this.smoothingStddev[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "SmoothingStddev", 2.0F);
/* 381 */     this.noiseSeed.set(VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "NoiseSeed", ""), false);
/* 382 */     this.solidBlockInfluence[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "SolidBlockInfluence", 2.0F);
/* 383 */     this.replaceSolidBlocks = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "ReplaceSolidBlocks", false);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 388 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 393 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 398 */     return "rock";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 403 */     return 72;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 408 */     return EnumSet.of(AxiomPermission.TOOL_ROCK, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\rock\RockTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */