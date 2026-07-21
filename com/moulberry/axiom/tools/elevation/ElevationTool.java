/*     */ package com.moulberry.axiom.tools.elevation;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.Position2dToFloatMap;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.FalloffWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.pather.ToolPatherPoint;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.HeightmapApplier;
/*     */ import com.moulberry.axiom.tools.ImageHeightmapProvider;
/*     */ import com.moulberry.axiom.tools.ServerHeightmaps;
/*     */ import com.moulberry.axiom.tools.SimpleRadiusAdjustment;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.AutoCleaningDynamicTexture;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiom.utils.ColourUtils;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.WritableRaster;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2902;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ElevationTool
/*     */   implements Tool
/*     */ {
/*  58 */   private final ChunkedBooleanRegion previewRegion = new ChunkedBooleanRegion();
/*  59 */   private int lastPreviewRadius = -1;
/*  60 */   private int lastPreviewHeight = -1;
/*     */   
/*     */   private boolean usingTool = false;
/*  63 */   private int initialY = 70;
/*  64 */   private ToolPatherPoint toolPatherPoint = null;
/*  65 */   private final HeightmapApplier heightmapApplier = new HeightmapApplier();
/*  66 */   private final Position2dToFloatMap heightAccumulation = new Position2dToFloatMap();
/*  67 */   private final Position2dToFloatMap maxFalloffForApplyModeOnce = new Position2dToFloatMap(Float.MIN_VALUE);
/*     */   
/*  69 */   public MaskElement cachedSourceMask = null;
/*  70 */   private MaskContext cachedMaskContext = null;
/*     */   
/*  72 */   private final float[] falloffLut = new float[1057];
/*  73 */   private int falloffLutSize = this.falloffLut.length;
/*     */   
/*  75 */   private long lastUpdateMillis = 0L;
/*     */   
/*  77 */   private CompletableFuture<BufferedImage> loadHeightmapFuture = null;
/*  78 */   private int customHeightmapSize = 0;
/*  79 */   private float customHeightmapZoom = 1.0F;
/*  80 */   private float[] customHeightmap = null;
/*     */   
/*  82 */   private AutoCleaningDynamicTexture heightmapDisplay = null;
/*     */   
/*     */   private boolean heightmapDisplayDirty = false;
/*     */   
/*  86 */   private final int[] radius = new int[] { 8 };
/*  87 */   private final int[] height = new int[] { 63 };
/*  88 */   private final float[] smoothing = new float[] { 1.0F };
/*     */   
/*     */   private static final int APPLY_MODE_CONTINUOUS = 0;
/*     */   private static final int APPLY_MODE_ONCE = 1;
/*  92 */   private final int[] applyMode = new int[] { 0 };
/*  93 */   private final int[] rate = new int[] { 8 };
/*     */   
/*     */   private static final int MODE_RAISE = 0;
/*     */   private static final int MODE_LOWER = 1;
/*     */   private static final int MODE_FLATTEN = 2;
/*     */   private static final int MODE_FLATTEN_UP = 3;
/*     */   private static final int MODE_FLATTEN_DOWN = 4;
/* 100 */   private final int[] mode = new int[] { 0 };
/*     */   
/* 102 */   private final FalloffWidget falloffWidget = new FalloffWidget();
/* 103 */   private final PresetWidget presetWidget = new PresetWidget(this, "elevation");
/*     */   
/*     */   private boolean settingsChanged = false;
/*     */   
/*     */   public void reset() {
/* 108 */     partialReset();
/* 109 */     this.heightAccumulation.clear();
/* 110 */     this.cachedSourceMask = null;
/* 111 */     this.cachedMaskContext = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void toolDeselected() {
/* 116 */     if (this.heightmapDisplay != null) {
/* 117 */       this.heightmapDisplay.close();
/* 118 */       this.heightmapDisplay = null;
/*     */     } 
/* 120 */     this.falloffWidget.unload();
/* 121 */     this.heightmapDisplayDirty = true;
/*     */   }
/*     */   
/*     */   private void partialReset() {
/* 125 */     if (this.usingTool) {
/* 126 */       this.usingTool = false;
/* 127 */       ChunkRenderOverrider.INSTANCE.release("elevation_tool");
/*     */     } 
/* 129 */     this.previewRegion.clear();
/* 130 */     this.lastPreviewRadius = -1;
/* 131 */     this.lastPreviewHeight = -1;
/* 132 */     this.heightmapApplier.reset(this.smoothing[0]);
/* 133 */     this.lastUpdateMillis = System.currentTimeMillis();
/* 134 */     this.maxFalloffForApplyModeOnce.clear(); } public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     RayCaster.RaycastResult result;
/*     */     int radius;
/*     */     FloatUnaryOperator operator;
/*     */     int i;
/* 139 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/* 141 */         result = Tool.raycastBlock(false, false, Tool.defaultIncludeFluids());
/* 142 */         if (result == null) return UserAction.ActionResult.NOT_HANDLED;
/*     */         
/* 144 */         partialReset();
/*     */         
/* 146 */         radius = this.radius[0];
/* 147 */         this.falloffLutSize = Math.min(this.falloffLut.length, radius * radius + radius + 1);
/*     */         
/* 149 */         operator = this.falloffWidget.getFalloffFunction();
/* 150 */         for (i = 0; i < this.falloffLutSize; i++) {
/* 151 */           double distance = Math.sqrt(i) / Math.sqrt((this.falloffLutSize - 1));
/* 152 */           this.falloffLut[i] = operator.apply((float)distance);
/*     */         } 
/*     */         
/* 155 */         if (!this.usingTool) {
/* 156 */           this.usingTool = true;
/* 157 */           ChunkRenderOverrider.INSTANCE.acquire("elevation_tool");
/*     */         } 
/* 159 */         this.toolPatherPoint = new ToolPatherPoint(false);
/* 160 */         this.initialY = result.blockPos().method_10264();
/* 161 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 164 */         if (this.usingTool) {
/* 165 */           partialReset();
/* 166 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 170 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void afterBlockBufferUndo() {
/* 175 */     reset();
/*     */   }
/*     */ 
/*     */   
/*     */   public void afterBlockBufferRedo() {
/* 180 */     reset();
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 185 */     Selection.render(camera, time, matrices, projection, 4);
/*     */     
/* 187 */     if (!this.usingTool) {
/* 188 */       if (this.loadHeightmapFuture != null && this.loadHeightmapFuture.isDone()) {
/* 189 */         BufferedImage image = this.loadHeightmapFuture.join();
/* 190 */         setHeightmapImage(image);
/*     */       } 
/*     */       
/* 193 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, false, Tool.defaultIncludeFluids());
/* 194 */       if (result == null) {
/* 195 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 199 */       int radius = this.radius[0];
/* 200 */       int height = this.height[0];
/*     */       
/* 202 */       if (this.lastPreviewRadius != radius || this.lastPreviewHeight != height) {
/* 203 */         this.lastPreviewRadius = radius;
/* 204 */         this.lastPreviewHeight = height;
/* 205 */         this.previewRegion.clear();
/*     */         
/* 207 */         float maxRadiusSq = (radius + 0.5F) * (radius + 0.5F);
/* 208 */         for (int x = -radius; x <= radius; x++) {
/* 209 */           for (int z = -radius; z <= radius; z++) {
/* 210 */             if ((x * x + z * z) < maxRadiusSq) {
/* 211 */               for (int y = -height; y <= height; y++) {
/* 212 */                 this.previewRegion.add(x, y, z);
/*     */               }
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 219 */       Selection.render(camera, time, matrices, projection, 4);
/* 220 */       this.previewRegion.render(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 2);
/* 221 */     } else if (Tool.cancelUsing()) {
/* 222 */       partialReset();
/* 223 */     } else if (!Tool.isMouseDown(1)) {
/* 224 */       String countString = NumberFormat.getInstance().format(this.heightmapApplier.blockRegion.count());
/* 225 */       String historyDescription = AxiomI18n.get("axiom.history_description.elevation_tool", new Object[] { countString });
/* 226 */       RegionHelper.pushBlockRegionChange(this.heightmapApplier.blockRegion, historyDescription);
/*     */ 
/*     */       
/* 229 */       this.heightmapApplier.iterateOriginalY((x, z, v) -> {
/*     */             int constrainedY = this.heightmapApplier.getConstrainedY(x, z);
/*     */             
/*     */             if (constrainedY != Integer.MIN_VALUE) {
/*     */               int delta = constrainedY - v;
/*     */               float accumulated = this.heightAccumulation.get(x, z);
/*     */               if (accumulated > 0.0F) {
/*     */                 if (delta < 0 || delta > accumulated) {
/*     */                   this.heightAccumulation.put(x, z, 0.0F);
/*     */                 } else {
/*     */                   this.heightAccumulation.put(x, z, accumulated - delta);
/*     */                 } 
/*     */               } else if (accumulated < 0.0F) {
/*     */                 if (delta > 0 || delta < accumulated) {
/*     */                   this.heightAccumulation.put(x, z, 0.0F);
/*     */                 } else {
/*     */                   this.heightAccumulation.put(x, z, accumulated - delta);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           });
/* 250 */       partialReset();
/*     */     } else {
/* 252 */       class_638 level = (class_310.method_1551()).field_1687;
/* 253 */       if (level == null)
/* 254 */         return;  class_746 player = (class_310.method_1551()).field_1724;
/* 255 */       if (player == null)
/* 256 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 258 */       process(level);
/*     */       
/* 260 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 261 */       this.heightmapApplier.blockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/* 262 */       this.heightmapApplier.removeRegion.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void setHeightmapImage(BufferedImage image) {
/* 267 */     this.loadHeightmapFuture = null;
/* 268 */     this.heightmapDisplayDirty = true;
/* 269 */     this.settingsChanged = true;
/*     */     
/* 271 */     if (image != null) {
/* 272 */       int size = Math.max(image.getWidth(), image.getHeight());
/* 273 */       int offsetX = (size - image.getWidth()) / 2;
/* 274 */       int offsetY = (size - image.getHeight()) / 2;
/* 275 */       float minValue = 0.2F;
/* 276 */       float maxValue = 0.8F;
/*     */       
/* 278 */       float[] values = new float[size * size];
/*     */       
/* 280 */       WritableRaster raster = image.getRaster();
/* 281 */       int type = image.getType();
/*     */       
/* 283 */       int index = 0;
/* 284 */       for (int x = 0; x < size; x++) {
/* 285 */         for (int y = 0; y < size; y++) {
/* 286 */           float value = 0.0F;
/* 287 */           if (x >= offsetX && y >= offsetY && x - offsetX < image.getWidth() && y - offsetY < image.getHeight()) {
/* 288 */             int sample; int argb; int red; int green; int blue; switch (type) {
/*     */               case 10:
/* 290 */                 sample = raster.getSample(x - offsetX, y - offsetY, 0);
/* 291 */                 value = sample / 255.0F;
/*     */                 break;
/*     */               case 11:
/* 294 */                 sample = raster.getSample(x - offsetX, y - offsetY, 0);
/* 295 */                 value = sample / 65535.0F;
/*     */                 break;
/*     */               default:
/* 298 */                 argb = image.getRGB(x - offsetX, y - offsetY);
/* 299 */                 red = argb >> 16 & 0xFF;
/* 300 */                 green = argb >> 8 & 0xFF;
/* 301 */                 blue = argb & 0xFF;
/* 302 */                 value = (red + green + blue) / 765.0F;
/*     */                 break;
/*     */             } 
/*     */             
/* 306 */             if (value < minValue) minValue = value; 
/* 307 */             if (value > maxValue) maxValue = value;
/*     */           
/*     */           } 
/* 310 */           values[index++] = value;
/*     */         } 
/*     */       } 
/*     */       
/* 314 */       float delta = maxValue - minValue;
/* 315 */       index = 0;
/* 316 */       float maxDistanceSq = 0.5625F;
/* 317 */       for (int i = 0; i < size; i++) {
/* 318 */         for (int y = 0; y < size; y++) {
/* 319 */           int j = index++;
/*     */           
/* 321 */           float value = (values[j] - minValue) / delta;
/* 322 */           values[j] = value;
/*     */           
/* 324 */           if (value > 0.05F) {
/* 325 */             float distanceX = i / (size - 1) * 2.0F - 1.0F;
/* 326 */             float distanceY = y / (size - 1) * 2.0F - 1.0F;
/* 327 */             float distanceSq = distanceX * distanceX + distanceY * distanceY;
/* 328 */             if (distanceSq > maxDistanceSq) maxDistanceSq = distanceSq;
/*     */           
/*     */           } 
/*     */         } 
/*     */       } 
/* 333 */       this.customHeightmapZoom = 1.0F / (float)Math.sqrt(maxDistanceSq);
/* 334 */       this.customHeightmapSize = size;
/* 335 */       this.customHeightmap = values;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void process(class_638 level) {
/* 340 */     int radius = this.radius[0];
/* 341 */     int height = this.height[0];
/*     */     
/* 343 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 344 */     BooleanWrapper modified = new BooleanWrapper(false);
/*     */     
/* 346 */     long currentTime = System.currentTimeMillis();
/*     */     
/* 348 */     if (currentTime < this.lastUpdateMillis) {
/*     */       
/* 350 */       this.lastUpdateMillis = currentTime; return;
/*     */     } 
/* 352 */     if (currentTime == this.lastUpdateMillis) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 357 */     long timeSince = currentTime - this.lastUpdateMillis;
/* 358 */     if (timeSince > 1000L) timeSince = 1000L; 
/* 359 */     this.lastUpdateMillis = currentTime;
/*     */ 
/*     */     
/* 362 */     float weightThisFrame = (float)(this.rate[0] * timeSince) / 1000.0F;
/*     */ 
/*     */     
/* 365 */     Position2dToFloatMap maxAccumulateWeight = (weightThisFrame > 0.0F && this.applyMode[0] == 0) ? new Position2dToFloatMap(0.0F) : null;
/*     */     
/* 367 */     this.toolPatherPoint.update((x, y, z) -> {
/*     */           modified.value = true;
/*     */           
/*     */           apply(level, radius, height, maxAccumulateWeight, mutableBlockPos, x, y, z);
/*     */         });
/* 372 */     if (!modified.value && maxAccumulateWeight != null) {
/* 373 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, false, Tool.defaultIncludeFluids());
/* 374 */       if (result != null) {
/* 375 */         apply(level, radius, height, maxAccumulateWeight, mutableBlockPos, result
/* 376 */             .blockPos().method_10263(), result.blockPos().method_10264(), result.blockPos().method_10260());
/*     */       }
/*     */     } 
/*     */     
/* 380 */     if (maxAccumulateWeight != null) {
/* 381 */       maxAccumulateWeight.forEachEntry((x, z, weight) -> {
/*     */             int delta;
/*     */             int originalY = this.heightmapApplier.getOriginalY(x, z);
/*     */             switch (this.mode[0]) {
/*     */               default:
/*     */               
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               case 1:
/*     */               
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               case 2:
/*     */                 delta = originalY - this.initialY;
/*     */                 if (delta > 0) {
/*     */                   float heightAccum = this.heightAccumulation.get(x, z);
/*     */                   float newHeightAccum = heightAccum - weightThisFrame * weight;
/*     */                   if (newHeightAccum <= -delta) {
/*     */                     this.heightAccumulation.put(x, z, -delta);
/*     */                   }
/*     */                   this.heightAccumulation.put(x, z, newHeightAccum);
/*     */                 } 
/*     */                 if (delta < 0) {
/*     */                   float heightAccum = this.heightAccumulation.get(x, z);
/*     */                   float newHeightAccum = heightAccum + weightThisFrame * weight;
/*     */                   if (newHeightAccum >= -delta) {
/*     */                     this.heightAccumulation.put(x, z, -delta);
/*     */                   }
/*     */                   this.heightAccumulation.put(x, z, newHeightAccum);
/*     */                 } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               case 3:
/*     */                 delta = originalY - this.initialY;
/*     */                 if (delta < 0) {
/*     */                   float heightAccum = this.heightAccumulation.get(x, z);
/*     */                   float newHeightAccum = heightAccum + weightThisFrame * weight;
/*     */                   if (newHeightAccum >= -delta) {
/*     */                     this.heightAccumulation.put(x, z, -delta);
/*     */                   }
/*     */                   this.heightAccumulation.put(x, z, newHeightAccum);
/*     */                 } 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               case 4:
/*     */                 delta = originalY - this.initialY;
/*     */                 if (delta > 0) {
/*     */                   float heightAccum = this.heightAccumulation.get(x, z);
/*     */                   float newHeightAccum = heightAccum - weightThisFrame * weight;
/*     */                   if (newHeightAccum <= -delta) {
/*     */                     this.heightAccumulation.put(x, z, -delta);
/*     */                   }
/*     */                   this.heightAccumulation.put(x, z, newHeightAccum);
/*     */                 } 
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             int count = Integer.MIN_VALUE;
/*     */             if (count == Integer.MIN_VALUE) {
/*     */               return;
/*     */             }
/*     */             this.heightmapApplier.setModifiedY(x, z, originalY + count);
/*     */           });
/*     */     }
/* 456 */     this.heightmapApplier.update();
/*     */   }
/*     */ 
/*     */   
/*     */   private void apply(class_638 level, int radius, int height, Position2dToFloatMap maxAccumulateWeight, class_2338.class_2339 mutableBlockPos, int x, int y, int z) {
/* 461 */     int maxRadiusSq = radius * radius + radius;
/* 462 */     float expandedMaxRadiusSq = (radius + 1.5F) * (radius + 1.5F);
/*     */     
/* 464 */     int mode = this.mode[0];
/* 465 */     int rate = this.rate[0];
/*     */     
/* 467 */     if (this.cachedSourceMask == null) {
/* 468 */       this.cachedSourceMask = MaskManager.getSourceMask();
/* 469 */       this.cachedMaskContext = new MaskContext((class_1937)level);
/*     */     } 
/*     */     
/* 472 */     class_746 player = (class_310.method_1551()).field_1724;
/* 473 */     if (player == null)
/* 474 */       return;  double angle = Math.atan2((player.method_19538()).field_1352 - x, (player.method_19538()).field_1350 - z);
/*     */     
/* 476 */     for (int xo = -radius - 1; xo <= radius + 1; xo++) {
/*     */       int zo;
/* 478 */       label59: for (zo = -radius - 1; zo <= radius + 1; zo++) {
/* 479 */         int radiusSq = xo * xo + zo * zo;
/* 480 */         if (radiusSq <= expandedMaxRadiusSq) {
/* 481 */           int originalY = this.heightmapApplier.getOriginalY(x + xo, z + zo);
/* 482 */           if (originalY != Integer.MIN_VALUE) {
/* 483 */             if (radiusSq <= maxRadiusSq) {
/* 484 */               float falloff = calculateFalloff(radiusSq, radius, angle, xo, zo);
/*     */               
/* 486 */               if (maxAccumulateWeight != null) {
/* 487 */                 maxAccumulateWeight.max(x + xo, z + zo, falloff);
/* 488 */               } else if (this.maxFalloffForApplyModeOnce.max(x + xo, z + zo, falloff)) {
/* 489 */                 int amount = Math.round(rate * falloff + 0.4F);
/* 490 */                 int newY = calculateNewY(mode, amount, originalY);
/* 491 */                 this.heightmapApplier.setModifiedY(x + xo, z + zo, newY);
/*     */               }
/*     */             
/*     */             } 
/*     */           } else {
/*     */             
/* 497 */             int motionBlockingHeight = level.method_8624(class_2902.class_2903.field_13197, x + xo, z + zo);
/* 498 */             int startY = Math.min(motionBlockingHeight, y + height);
/* 499 */             for (int h = startY; h >= y - height; h--) {
/* 500 */               mutableBlockPos.method_10103(x + xo, h, z + zo);
/* 501 */               class_2680 block = level.method_8320((class_2338)mutableBlockPos);
/*     */               
/* 503 */               if (block.method_51366()) {
/* 504 */                 if (radiusSq <= maxRadiusSq && this.cachedSourceMask.test(this.cachedMaskContext.reset(), x + xo, h, z + zo)) {
/* 505 */                   this.heightmapApplier.setOriginalY(x + xo, z + zo, h);
/*     */                   
/* 507 */                   float falloff = calculateFalloff(radiusSq, radius, angle, xo, zo);
/*     */                   
/* 509 */                   if (maxAccumulateWeight != null) {
/* 510 */                     this.heightmapApplier.setModifiedY(x + xo, z + zo, h);
/* 511 */                     maxAccumulateWeight.max(x + xo, z + zo, falloff); continue label59;
/* 512 */                   }  if (this.maxFalloffForApplyModeOnce.max(x + xo, z + zo, falloff) || this.heightmapApplier
/* 513 */                     .getModifiedY(x + xo, z + zo) == Integer.MIN_VALUE) {
/* 514 */                     int amount = Math.round(rate * falloff + 0.4F);
/* 515 */                     int newY = calculateNewY(mode, amount, h);
/* 516 */                     this.heightmapApplier.setModifiedY(x + xo, z + zo, newY); continue label59;
/*     */                   } 
/*     */                   continue label59;
/*     */                 } 
/* 520 */                 int i = this.heightmapApplier.getModifiedY(x + xo, z + zo);
/* 521 */                 if (i == Integer.MIN_VALUE || i > h) {
/* 522 */                   this.heightmapApplier.setModifiedY(x + xo, z + zo, h);
/*     */                   
/*     */                   continue label59;
/*     */                 } 
/*     */                 
/*     */                 continue label59;
/*     */               } 
/*     */             } 
/* 530 */             int temporaryHeight = Math.min(motionBlockingHeight, y - height - 1);
/* 531 */             int oldModifiedY = this.heightmapApplier.getModifiedY(x + xo, z + zo);
/* 532 */             if (oldModifiedY == Integer.MIN_VALUE || oldModifiedY > temporaryHeight)
/* 533 */               this.heightmapApplier.setModifiedY(x + xo, z + zo, temporaryHeight); 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private int calculateNewY(int mode, int rate, int h) {
/* 541 */     switch (mode) { default: case 1: case 2: return 
/*     */ 
/*     */ 
/*     */           
/* 545 */           (h > this.initialY) ? (
/* 546 */           (h - rate <= this.initialY) ? 
/* 547 */           this.initialY : (
/*     */           
/* 549 */           h - rate)) : (
/*     */           
/* 551 */           (h < this.initialY) ? (
/* 552 */           (h + rate >= this.initialY) ? 
/* 553 */           this.initialY : (
/*     */           
/* 555 */           h + rate)) : 
/*     */ 
/*     */           
/* 558 */           h);
/*     */ 
/*     */       
/*     */       case 3:
/* 562 */         return (h < this.initialY) ? (
/* 563 */           (h + rate >= this.initialY) ? 
/* 564 */           this.initialY : (
/*     */           
/* 566 */           h + rate)) : 
/*     */ 
/*     */           
/* 569 */           h;
/*     */       case 4:
/*     */         break; }
/*     */     
/* 573 */     return (h > this.initialY) ? (
/* 574 */       (h - rate <= this.initialY) ? 
/* 575 */       this.initialY : (
/*     */       
/* 577 */       h - rate)) : 
/*     */ 
/*     */       
/* 580 */       h;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float calculateFalloff(int distanceSq, int maxRadius, double angle, int xo, int zo) {
/* 588 */     if (maxRadius <= 0) return 1.0F;
/*     */     
/* 590 */     float falloff = this.falloffLut[distanceSq * (this.falloffLutSize - 1) / (maxRadius * maxRadius + maxRadius)];
/*     */     
/* 592 */     if (this.customHeightmap != null) {
/* 593 */       float rotatedX = xo * (float)Math.cos(angle) - zo * (float)Math.sin(angle);
/* 594 */       float rotatedZ = xo * (float)Math.sin(angle) + zo * (float)Math.cos(angle);
/*     */       
/* 596 */       float partialX = rotatedX / this.customHeightmapZoom * 2.0F * maxRadius;
/* 597 */       float partialZ = rotatedZ / this.customHeightmapZoom * 2.0F * maxRadius;
/*     */       
/* 599 */       int size = this.customHeightmapSize;
/* 600 */       float imageX = (partialX + 0.5F) * (size - 1) + 0.5F;
/* 601 */       float imageY = (partialZ + 0.5F) * (size - 1) + 0.5F;
/*     */       
/* 603 */       int imageXI = (int)Math.floor(imageX);
/* 604 */       if (imageXI == size) imageXI = size - 1; 
/* 605 */       int imageYI = (int)Math.floor(imageY);
/* 606 */       if (imageYI == size) imageYI = size - 1;
/*     */       
/* 608 */       if (imageXI >= 0 && imageXI < size && imageYI >= 0 && imageYI < size) {
/* 609 */         float fracX = imageX - imageXI;
/* 610 */         float fracY = imageY - imageYI;
/*     */         
/* 612 */         float totalGray = 0.0F;
/*     */         
/* 614 */         for (int pxo = -1; pxo <= 1; pxo++) {
/* 615 */           float weightX = 1.0F - Math.min(1.0F, Math.abs(pxo - fracX + 0.5F));
/* 616 */           for (int pyo = -1; pyo <= 1; pyo++) {
/* 617 */             float weightXY = weightX * (1.0F - Math.min(1.0F, Math.abs(pyo - fracY + 0.5F)));
/* 618 */             int pixelX = imageXI + pxo;
/* 619 */             int pixelY = imageYI + pyo;
/* 620 */             if (weightXY > 0.0F && pixelX >= 0 && pixelX < size && pixelY >= 0 && pixelY < size) {
/* 621 */               totalGray += this.customHeightmap[pixelX * size + pixelY] * weightXY;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 626 */         falloff *= totalGray;
/*     */       } else {
/* 628 */         falloff = 0.0F;
/*     */       } 
/*     */     } 
/*     */     
/* 632 */     return falloff;
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 637 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 638 */     this.settingsChanged |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.generic.brush_radius"), this.radius, 1, 32);
/*     */     
/* 640 */     int[] modifiedHeight = { this.height[0] + 1 };
/* 641 */     this.settingsChanged |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.heightmap.y_limit"), modifiedHeight, 1, 64);
/* 642 */     this.height[0] = modifiedHeight[0] - 1;
/*     */     
/* 644 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.elevation"));
/*     */     
/* 646 */     this.settingsChanged |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.elevation.mode"), this.mode, new String[] {
/* 647 */           AxiomI18n.get("axiom.tool.elevation.mode_raise"), 
/* 648 */           AxiomI18n.get("axiom.tool.elevation.mode_lower"), 
/* 649 */           AxiomI18n.get("axiom.tool.elevation.mode_flatten"), 
/* 650 */           AxiomI18n.get("axiom.tool.elevation.mode_flatten_up"), 
/* 651 */           AxiomI18n.get("axiom.tool.elevation.flatten_down")
/*     */         });
/*     */     
/* 654 */     this.settingsChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.heightmap.smoothing"), this.smoothing, 0.0F, 1.0F);
/*     */     
/* 656 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.elevation.dynamics"));
/*     */     
/* 658 */     this.settingsChanged |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.elevation.apply_mode"), this.applyMode, new String[] {
/* 659 */           AxiomI18n.get("axiom.tool.elevation.apply_mode.continuous"), 
/* 660 */           AxiomI18n.get("axiom.tool.elevation.apply_mode.once")
/*     */         });
/* 662 */     if (this.applyMode[0] == 0) {
/* 663 */       this.settingsChanged |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.heightmap.rate"), this.rate, 0, 32);
/*     */     } else {
/* 665 */       this.settingsChanged |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.heightmap.amount"), this.rate, 0, 32);
/*     */     } 
/*     */     
/* 668 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.heightmap.falloff"));
/* 669 */     this.settingsChanged |= this.falloffWidget.displayImgui();
/*     */     
/* 671 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.elevation.custom_heightmap"));
/*     */     
/* 673 */     if (ImGui.button(AxiomI18n.get("axiom.tool.elevation.load_heightmap"))) {
/* 674 */       this.loadHeightmapFuture = ImageHeightmapProvider.chooseHeightmap();
/* 675 */       this.settingsChanged = true;
/*     */     } 
/*     */     
/* 678 */     boolean hasServerHeightmaps = false;
/* 679 */     if (ServerHeightmaps.hasHeightmaps()) {
/* 680 */       hasServerHeightmaps = true;
/* 681 */       if (ImGui.button("Browse Server Heightmaps")) {
/* 682 */         ServerHeightmaps.openHeightmapModal();
/*     */       }
/* 684 */       BufferedImage image = ServerHeightmaps.showHeightmapModalIfOpen();
/* 685 */       if (image != null) {
/* 686 */         setHeightmapImage(image);
/*     */       }
/*     */     } 
/*     */     
/* 690 */     if (this.customHeightmap != null) {
/* 691 */       if (!hasServerHeightmaps) {
/* 692 */         ImGui.sameLine();
/*     */       }
/* 694 */       if (ImGui.button(AxiomI18n.get("axiom.widget.clear"))) {
/* 695 */         this.loadHeightmapFuture = null;
/* 696 */         this.customHeightmap = null;
/* 697 */         this.heightmapDisplayDirty = true;
/* 698 */         this.settingsChanged = true;
/*     */       } 
/*     */     } 
/*     */     
/* 702 */     float fbScale = Math.max(EditorUI.getIO().getDisplayFramebufferScaleX(), EditorUI.getIO().getDisplayFramebufferScaleY());
/*     */     
/* 704 */     int heightmapDisplaySize = (int)(256.0F * EditorUI.getUiScale());
/* 705 */     int heightmapFramebufferSize = (int)(heightmapDisplaySize * fbScale);
/* 706 */     if (this.heightmapDisplay != null) {
/* 707 */       class_1011 pixels = this.heightmapDisplay.method_4525();
/* 708 */       if (pixels != null && pixels.method_4307() != heightmapFramebufferSize) this.heightmapDisplayDirty = true; 
/*     */     } 
/* 710 */     if (this.heightmapDisplayDirty) {
/* 711 */       this.heightmapDisplayDirty = false;
/* 712 */       uploadHeightmapPreview(heightmapFramebufferSize);
/*     */     } 
/* 714 */     if (this.heightmapDisplay != null) {
/* 715 */       ImGui.image(this.heightmapDisplay.method_4624(), heightmapDisplaySize, heightmapDisplaySize, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */     
/* 718 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 719 */     this.presetWidget.displayImgui(this.settingsChanged);
/* 720 */     this.settingsChanged = false;
/*     */   }
/*     */   
/*     */   private void uploadHeightmapPreview(int heightmapFramebufferSize) {
/* 724 */     if (this.customHeightmap == null) {
/* 725 */       if (this.heightmapDisplay != null) {
/* 726 */         this.heightmapDisplay.close();
/* 727 */         this.heightmapDisplay = null;
/*     */       } 
/*     */     } else {
/*     */       class_1011 pixels;
/* 731 */       if (this.heightmapDisplay == null) {
/* 732 */         this.heightmapDisplay = new AutoCleaningDynamicTexture(heightmapFramebufferSize, heightmapFramebufferSize, true);
/* 733 */         pixels = this.heightmapDisplay.method_4525();
/*     */       } else {
/* 735 */         pixels = this.heightmapDisplay.method_4525();
/* 736 */         if (pixels == null || pixels.method_4307() != heightmapFramebufferSize) {
/* 737 */           this.heightmapDisplay.close();
/* 738 */           this.heightmapDisplay = new AutoCleaningDynamicTexture(heightmapFramebufferSize, heightmapFramebufferSize, true);
/* 739 */           pixels = this.heightmapDisplay.method_4525();
/*     */         } 
/*     */       } 
/* 742 */       Objects.requireNonNull(pixels);
/*     */       
/* 744 */       float maxDistanceSq = 1.0019531F;
/* 745 */       int frameBackgroundABGR = ImGui.getColorU32(7);
/*     */       
/* 747 */       for (int x = 0; x < heightmapFramebufferSize; x++) {
/* 748 */         for (int y = 0; y < heightmapFramebufferSize; y++) {
/* 749 */           float distanceX = x / (heightmapFramebufferSize - 1) * 2.0F - 1.0F;
/* 750 */           float distanceY = y / (heightmapFramebufferSize - 1) * 2.0F - 1.0F;
/*     */           
/* 752 */           float distanceSq = distanceX * distanceX + distanceY * distanceY;
/* 753 */           if (distanceSq > maxDistanceSq) {
/* 754 */             pixels.method_61941(x, y, ColourUtils.abgrToArgb(frameBackgroundABGR));
/*     */           } else {
/* 756 */             float partialX = distanceX / this.customHeightmapZoom * 2.0F;
/* 757 */             float partialY = distanceY / this.customHeightmapZoom * 2.0F;
/*     */             
/* 759 */             int size = this.customHeightmapSize;
/* 760 */             float imageX = (partialX + 0.5F) * (size - 1) + 0.5F;
/* 761 */             float imageY = (partialY + 0.5F) * (size - 1) + 0.5F;
/*     */             
/* 763 */             int imageXI = (int)Math.floor(imageX);
/* 764 */             if (imageXI == size) imageXI = size - 1; 
/* 765 */             int imageYI = (int)Math.floor(imageY);
/* 766 */             if (imageYI == size) imageYI = size - 1;
/*     */             
/* 768 */             float falloff = 0.0F;
/* 769 */             if (imageXI >= 0 && imageXI < size && imageYI >= 0 && imageYI < size) {
/* 770 */               float fracX = imageX - imageXI;
/* 771 */               float fracY = imageY - imageYI;
/*     */               
/* 773 */               float totalGray = 0.0F;
/*     */               
/* 775 */               for (int xo = -1; xo <= 1; xo++) {
/* 776 */                 float weightX = 1.0F - Math.min(1.0F, Math.abs(xo - fracX + 0.5F));
/* 777 */                 for (int yo = -1; yo <= 1; yo++) {
/* 778 */                   float weightXY = weightX * (1.0F - Math.min(1.0F, Math.abs(yo - fracY + 0.5F)));
/* 779 */                   int pixelX = imageXI + xo;
/* 780 */                   int pixelY = imageYI + yo;
/* 781 */                   if (weightXY > 0.0F && pixelX >= 0 && pixelX < size && pixelY >= 0 && pixelY < size) {
/* 782 */                     totalGray += this.customHeightmap[pixelX * size + pixelY] * weightXY;
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */               
/* 787 */               falloff = totalGray;
/*     */             } 
/*     */             
/* 790 */             int gray = (int)(falloff * 255.0F);
/* 791 */             int argb = 0xFF000000 | gray << 16 | gray << 8 | gray;
/* 792 */             pixels.method_61941(x, y, argb);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 797 */       this.heightmapDisplay.method_4524();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 803 */     if (!this.usingTool) return null; 
/* 804 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */   
/* 807 */   private final float[] baseRadiusAdjustment = new float[] { 0.0F };
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 811 */     return SimpleRadiusAdjustment.initiateAdjustment(this.radius, this.baseRadiusAdjustment);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 816 */     return SimpleRadiusAdjustment.renderAdjustment(mouseX, mouseY, mouseDelta, 32, this.radius, this.baseRadiusAdjustment);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String name() {
/* 822 */     return AxiomI18n.get("axiom.tool.elevation");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 827 */     this.falloffWidget.writeSettings(tag);
/* 828 */     tag.method_10569("BrushRadius", this.radius[0]);
/* 829 */     tag.method_10569("Height", this.height[0]);
/* 830 */     tag.method_10569("Mode", this.mode[0]);
/* 831 */     tag.method_10548("Smoothing", this.smoothing[0]);
/* 832 */     tag.method_10567("ApplyMode", (byte)this.applyMode[0]);
/* 833 */     tag.method_10569("Rate", this.rate[0]);
/*     */ 
/*     */     
/* 836 */     if (this.customHeightmap != null) {
/*     */       
/* 838 */       tag.method_10548("CustomHeightmapZoom", this.customHeightmapZoom);
/* 839 */       tag.method_10569("CustomHeightmapSize", this.customHeightmapSize);
/*     */       
/* 841 */       int[] customHeightmapAsInts = new int[this.customHeightmap.length];
/* 842 */       for (int i = 0; i < this.customHeightmap.length; i++) {
/* 843 */         customHeightmapAsInts[i] = Float.floatToIntBits(this.customHeightmap[i]);
/*     */       }
/* 845 */       tag.method_10539("CustomHeightmapAsInts", customHeightmapAsInts);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 852 */     this.falloffWidget.loadSettings(tag);
/* 853 */     this.radius[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BrushRadius", 8);
/* 854 */     this.height[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Height", 63);
/* 855 */     this.mode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Mode", 0);
/* 856 */     this.smoothing[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "Smoothing", 1.0F);
/* 857 */     this.applyMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "ApplyMode", 0);
/* 858 */     this.rate[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Rate", 8);
/*     */     
/* 860 */     this.customHeightmap = null;
/* 861 */     if (tag.method_10545("CustomHeightmapAsInts")) {
/* 862 */       int[] customHeightmapAsInts = VersionUtilsNbt.helperCompoundTagGetIntArray(tag, "CustomHeightmapAsInts").orElse(new int[0]);
/* 863 */       int size = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "CustomHeightmapSize", 0);
/* 864 */       if (size * size == customHeightmapAsInts.length) {
/* 865 */         this.customHeightmapZoom = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "CustomHeightmapZoom", 1.0F);
/* 866 */         this.customHeightmapSize = size;
/* 867 */         this.customHeightmap = new float[customHeightmapAsInts.length];
/* 868 */         for (int i = 0; i < customHeightmapAsInts.length; i++) {
/* 869 */           this.customHeightmap[i] = Float.intBitsToFloat(customHeightmapAsInts[i]);
/*     */         }
/*     */       } 
/*     */     } 
/* 873 */     this.heightmapDisplayDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 878 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 883 */     return "elevation";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 888 */     return 69;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 893 */     return EnumSet.of(AxiomPermission.TOOL_ELEVATION, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\elevation\ElevationTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */