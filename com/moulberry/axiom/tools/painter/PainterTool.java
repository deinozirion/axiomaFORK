/*     */ package com.moulberry.axiom.tools.painter;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.block_maps.FamilyMap;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.brush_shapes.SinglePointBrushShape;
/*     */ import com.moulberry.axiom.clipboard.Clipboard;
/*     */ import com.moulberry.axiom.clipboard.ClipboardObject;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.noise.WhiteNoise;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherMinSDF;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.BezierOperator;
/*     */ import com.moulberry.axiom.utils.BlockManipulation;
/*     */ import com.moulberry.axiom.utils.BlockWithFloat;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import imgui.type.ImString;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import java.util.function.DoubleUnaryOperator;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class PainterTool
/*     */   implements Tool
/*     */ {
/*  68 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  69 */   private final ChunkedBooleanRegion airRegion = new ChunkedBooleanRegion();
/*     */   
/*     */   private boolean paintingAir = false;
/*     */   private boolean usingTool = false;
/*  73 */   private AsyncToolPathProvider pathProvider = null;
/*     */ 
/*     */   
/*  76 */   private final BrushWidget brushWidget = new BrushWidget();
/*     */   private boolean maskSurface = true;
/*     */   private boolean copyProperties = false;
/*     */   private boolean typeReplace = false;
/*  80 */   private final int[] mode = new int[] { 0 };
/*     */ 
/*     */   
/*  83 */   private Position2FloatMap minDistances = new Position2FloatMap(Float.MAX_VALUE);
/*  84 */   private final int[] gradientInterpolation = new int[] { 0 };
/*  85 */   private final List<BlockWithFloat> blockPercentages = new ArrayList<>();
/*  86 */   private final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*  87 */   private final ImString noiseSeed = new ImString();
/*  88 */   private final int defaultRandomValue = ThreadLocalRandom.current().nextInt();
/*     */   private boolean softEdge = false;
/*     */   private boolean mergeStrokes = true;
/*  91 */   private final float[] minimumRadius = new float[] { 0.0F };
/*     */ 
/*     */   
/*  94 */   private final PresetWidget presetWidget = new PresetWidget(this, "painter");
/*     */   
/*     */   public PainterTool() {
/*  97 */     this.blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_10340.method_9564(), new float[] { 50.0F }, null));
/*  98 */     this.blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_10474.method_9564(), new float[] { 50.0F }, null));
/*  99 */     this.noiseSeed.set(String.valueOf(this.defaultRandomValue), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 104 */     partialReset();
/* 105 */     this.minDistances.clear();
/*     */   }
/*     */   
/*     */   private void partialReset() {
/* 109 */     this.usingTool = false;
/* 110 */     this.chunkedBlockRegion.clear();
/* 111 */     this.airRegion.clear();
/* 112 */     if (this.pathProvider != null) {
/* 113 */       this.pathProvider.close();
/* 114 */       this.pathProvider = null;
/*     */     } 
/*     */   }
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     BrushShape brushShape;
/*     */     AsyncToolPather pather;
/* 120 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/* 122 */         partialReset();
/*     */         
/* 124 */         brushShape = this.brushWidget.getBrushShape();
/* 125 */         pather = createToolPather(brushShape);
/*     */         
/* 127 */         if (pather != null) {
/* 128 */           this.usingTool = true;
/* 129 */           this.pathProvider = (new AsyncToolPathProvider(pather)).includeNonSolid(false);
/*     */         } 
/*     */         
/* 132 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 135 */         if (this.usingTool) {
/* 136 */           partialReset();
/* 137 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 141 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void afterBlockBufferUndo() {
/* 146 */     reset();
/*     */   }
/*     */ 
/*     */   
/*     */   public void afterBlockBufferRedo() {
/* 151 */     reset();
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 156 */     if (!this.usingTool) {
/* 157 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, false, Tool.defaultIncludeFluids());
/* 158 */       if (result == null) {
/* 159 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 163 */       Selection.render(camera, time, matrices, projection, 4);
/* 164 */       if (this.mode[0] != 2) {
/* 165 */         this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3);
/*     */       }
/*     */     }
/* 168 */     else if (Tool.cancelUsing()) {
/* 169 */       partialReset();
/* 170 */     } else if (!Tool.isMouseDown(1)) {
/* 171 */       this.pathProvider.finish();
/*     */       
/* 173 */       String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/* 174 */       String historyDescription = AxiomI18n.get("axiom.history_description.painted", new Object[] { countString });
/* 175 */       RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/* 176 */       partialReset();
/*     */     } else {
/* 178 */       class_638 level = (class_310.method_1551()).field_1687;
/* 179 */       if (level == null)
/* 180 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 182 */       this.pathProvider.update();
/*     */       
/* 184 */       if (this.paintingAir) {
/* 185 */         this.airRegion.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*     */       } else {
/* 187 */         float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 188 */         this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static <T extends Comparable<T>> class_2680 copyProperty(class_2680 blockState, class_2680 blockState2, class_2769<T> property) {
/* 194 */     return (class_2680)blockState2.method_11657(property, blockState.method_11654(property)); } @Nullable private AsyncToolPather createToolPather(BrushShape brushShape) { class_2680 blockState; ClipboardObject clipboardObject; FamilyMap.AxiomBlockFamily typeReplaceFamily; ChunkedBlockRegion copyFrom; DoubleUnaryOperator[] interpolationArray; class_2338.class_2339 mutableBlockPos;
/*     */     int minX;
/*     */     BlockWithFloat[] blockArray;
/*     */     int minY, minZ, seed, maxX, maxY, maxZ, sizeX, sizeY, sizeZ;
/* 198 */     MaskElement destMask = MaskManager.createSolidDestMask();
/* 199 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*     */     
/* 201 */     this.paintingAir = false;
/*     */     
/* 203 */     boolean copyProperties = (canCopyProperties() && this.copyProperties);
/* 204 */     boolean typeReplace = (canTypeReplace() && this.typeReplace);
/*     */     
/* 206 */     switch (this.mode[0]) {
/*     */       default:
/* 208 */         blockState = Tool.getActiveBlock();
/* 209 */         if (blockState.method_26215()) {
/* 210 */           this.paintingAir = true;
/*     */         }
/*     */         
/* 213 */         typeReplaceFamily = typeReplace ? FamilyMap.getFamilyForBase(blockState.method_26204()) : null;
/* 214 */         mutableBlockPos = new class_2338.class_2339();
/* 215 */         return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */               if (!destMask.test(maskContext.reset(), x, y, z)) {
/*     */                 return;
/*     */               }
/*     */               if (this.maskSurface && maskContext.getBlockState(x, y, z, 1, 0, 0).method_51366() && maskContext.getBlockState(x, y, z, -1, 0, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, 1, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, -1, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, 0, 1).method_51366() && maskContext.getBlockState(x, y, z, 0, 0, -1).method_51366()) {
/*     */                 return;
/*     */               }
/*     */               if (typeReplaceFamily != null) {
/*     */                 class_2680 existing = maskContext.getBlockState(x, y, z);
/*     */                 class_2680 to = FamilyMap.typeReplace(existing, typeReplaceFamily, (class_2338)mutableBlockPos.method_10103(x, y, z), (class_1937)(class_310.method_1551()).field_1687);
/*     */                 if (to != null) {
/*     */                   this.chunkedBlockRegion.addBlock(x, y, z, to);
/*     */                 }
/*     */               } else if (copyProperties) {
/*     */                 class_2680 existing = maskContext.getBlockState(x, y, z);
/*     */                 class_2680 newState = blockState;
/*     */                 for (class_2769<?> property : (Iterable<class_2769<?>>)existing.method_28501()) {
/*     */                   if (!newState.method_28498(property)) {
/*     */                     continue;
/*     */                   }
/*     */                   newState = copyProperty(existing, newState, property);
/*     */                 } 
/*     */                 this.chunkedBlockRegion.addBlock(x, y, z, newState);
/*     */               } else {
/*     */                 this.chunkedBlockRegion.addBlock(x, y, z, blockState);
/*     */                 if (this.paintingAir) {
/*     */                   this.airRegion.add(x, y, z);
/*     */                 }
/*     */               } 
/*     */             });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 1:
/* 251 */         clipboardObject = Clipboard.INSTANCE.getClipboard();
/* 252 */         if (clipboardObject == null) return null;
/*     */         
/* 254 */         copyFrom = clipboardObject.blockRegion();
/* 255 */         if (copyFrom.isEmpty() || copyFrom.min() == null || copyFrom.max() == null) return null;
/*     */         
/* 257 */         minX = copyFrom.min().method_10263();
/* 258 */         minY = copyFrom.min().method_10264();
/* 259 */         minZ = copyFrom.min().method_10260();
/* 260 */         maxX = copyFrom.max().method_10263();
/* 261 */         maxY = copyFrom.max().method_10264();
/* 262 */         maxZ = copyFrom.max().method_10260();
/*     */         
/* 264 */         sizeX = maxX - minX + 1;
/* 265 */         sizeY = maxY - minY + 1;
/* 266 */         sizeZ = maxZ - minZ + 1;
/*     */         
/* 268 */         return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */               if (!destMask.test(maskContext.reset(), x, y, z)) {
/*     */                 return;
/*     */               }
/*     */               if (this.maskSurface && maskContext.getBlockState(x, y, z, 1, 0, 0).method_51366() && maskContext.getBlockState(x, y, z, -1, 0, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, 1, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, -1, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, 0, 1).method_51366() && maskContext.getBlockState(x, y, z, 0, 0, -1).method_51366()) {
/*     */                 return;
/*     */               }
/*     */               int modX = x % sizeX;
/*     */               if (modX < 0) {
/*     */                 modX += sizeX;
/*     */               }
/*     */               int modY = y % sizeY;
/*     */               if (modY < 0) {
/*     */                 modY += sizeY;
/*     */               }
/*     */               int modZ = z % sizeZ;
/*     */               if (modZ < 0) {
/*     */                 modZ += sizeZ;
/*     */               }
/*     */               class_2680 blockState = copyFrom.getBlockStateOrAir(minX + modX, minY + modY, minZ + modZ);
/*     */               if (!blockState.method_26215()) {
/*     */                 this.chunkedBlockRegion.addBlock(x, y, z, blockState);
/*     */               }
/*     */             });
/*     */ 
/*     */       
/*     */       case 2:
/* 295 */         clipboardObject = Clipboard.INSTANCE.getClipboard();
/* 296 */         if (clipboardObject == null) return null;
/*     */         
/* 298 */         copyFrom = clipboardObject.blockRegion();
/* 299 */         if (copyFrom.isEmpty() || copyFrom.min() == null || copyFrom.max() == null) return null;
/*     */         
/* 301 */         minX = copyFrom.min().method_10263();
/* 302 */         minY = copyFrom.min().method_10264();
/* 303 */         minZ = copyFrom.min().method_10260();
/* 304 */         maxX = copyFrom.max().method_10263();
/* 305 */         maxY = copyFrom.max().method_10264();
/* 306 */         maxZ = copyFrom.max().method_10260();
/*     */         
/* 308 */         return (AsyncToolPather)new AsyncToolPatherUnique((BrushShape)new SinglePointBrushShape(), (x, y, z) -> {
/*     */               for (int xo = minX; xo <= maxX; xo++) {
/*     */                 for (int yo = minY; yo <= maxY; yo++) {
/*     */                   for (int zo = minZ; zo <= maxZ; zo++) {
/*     */                     if (destMask.test(maskContext.reset(), x + xo, y + yo, z + zo)) {
/*     */                       if (!this.maskSurface || !maskContext.getBlockState(x + xo, y + yo, z + zo, 1, 0, 0).method_51366() || !maskContext.getBlockState(x + xo, y + yo, z + zo, -1, 0, 0).method_51366() || !maskContext.getBlockState(x + xo, y + yo, z + zo, 0, 1, 0).method_51366() || !maskContext.getBlockState(x + xo, y + yo, z + zo, 0, -1, 0).method_51366() || !maskContext.getBlockState(x + xo, y + yo, z + zo, 0, 0, 1).method_51366() || !maskContext.getBlockState(x + xo, y + yo, z + zo, 0, 0, -1).method_51366()) {
/*     */                         class_2680 blockState = copyFrom.getBlockStateOrAir(xo, yo, zo);
/*     */                         if (!blockState.method_26215()) {
/*     */                           this.chunkedBlockRegion.addBlock(x + xo, y + yo, z + zo, blockState);
/*     */                         }
/*     */                       } 
/*     */                     }
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     PositionSet blacklistedPositions = new PositionSet();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 341 */     if (this.gradientInterpolation[0] == 1)
/* 342 */     { int size = this.softEdge ? (this.blockPercentages.size() + 1) : this.blockPercentages.size();
/*     */       
/* 344 */       interpolationArray = new DoubleUnaryOperator[size - 1];
/* 345 */       blockArray = new BlockWithFloat[size];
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
/* 357 */       for (int i = 0; i < size; i++) {
/* 358 */         if (i < interpolationArray.length) {
/* 359 */           interpolationArray[i] = new LinearOperator(i, size);
/*     */         }
/*     */         
/* 362 */         if (i < this.blockPercentages.size()) {
/* 363 */           blockArray[i] = this.blockPercentages.get(i);
/*     */         }
/*     */       }  }
/* 366 */     else if (this.gradientInterpolation[0] == 2)
/* 367 */     { int size = this.softEdge ? (this.blockPercentages.size() + 1) : this.blockPercentages.size();
/*     */       
/* 369 */       interpolationArray = new DoubleUnaryOperator[size - 1];
/* 370 */       blockArray = new BlockWithFloat[size];
/*     */       
/* 372 */       for (int i = 0; i < size; i++) {
/* 373 */         if (i < interpolationArray.length) {
/* 374 */           interpolationArray[i] = (DoubleUnaryOperator)new BezierOperator(i, size);
/*     */         }
/*     */         
/* 377 */         if (i < this.blockPercentages.size()) {
/* 378 */           blockArray[i] = this.blockPercentages.get(i);
/*     */         }
/*     */       }  }
/*     */     else
/* 382 */     { interpolationArray = null;
/* 383 */       blockArray = null; }  static final class LinearOperator extends Record implements DoubleUnaryOperator {
/*     */       private final int index;
/*     */       private final int count;
/*     */       LinearOperator(int index, int count) { this.index = index; this.count = count; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/painter/PainterTool$1LinearOperator;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #347	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lcom/moulberry/axiom/tools/painter/PainterTool$1LinearOperator; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/painter/PainterTool$1LinearOperator;)I
/*     */         //   6: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #347	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lcom/moulberry/axiom/tools/painter/PainterTool$1LinearOperator; } public final boolean equals(Object o) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/painter/PainterTool$1LinearOperator;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #347	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lcom/moulberry/axiom/tools/painter/PainterTool$1LinearOperator;
/* 386 */         //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; } public int count() { return this.count; } public double applyAsDouble(double operand) { if (this.index == 0 && operand * this.count < 0.5D) return 1.0D;  return 1.0D - Math.abs(this.index + 0.5D - this.count * operand); } }; class_2338.class_2339 class_23391 = new class_2338.class_2339();
/*     */     
/* 388 */     if (blockArray == null || interpolationArray == null) {
/* 389 */       float totalAmount = 0.0F;
/* 390 */       for (BlockWithFloat blockPercentage : this.blockPercentages) {
/* 391 */         totalAmount += blockPercentage.percentage()[0] / 100.0F;
/*     */       }
/* 393 */       if (totalAmount <= 0.0F) return null;
/*     */       
/* 395 */       float totalAmountF = totalAmount;
/* 396 */       return (AsyncToolPather)new AsyncToolPatherMinSDF(brushShape, (x, y, z, sdf) -> {
/*     */             if (blacklistedPositions.contains(x, y, z)) {
/*     */               return;
/*     */             }
/*     */             
/*     */             if (!destMask.test(maskContext.reset(), x, y, z)) {
/*     */               blacklistedPositions.add(x, y, z);
/*     */               
/*     */               return;
/*     */             } 
/*     */             
/*     */             if (this.maskSurface && maskContext.getBlockState(x, y, z, 1, 0, 0).method_51366() && maskContext.getBlockState(x, y, z, -1, 0, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, 1, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, -1, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, 0, 1).method_51366() && maskContext.getBlockState(x, y, z, 0, 0, -1).method_51366()) {
/*     */               blacklistedPositions.add(x, y, z);
/*     */               
/*     */               return;
/*     */             } 
/*     */             
/*     */             if (this.mergeStrokes) {
/*     */               float old = this.minDistances.get(x, y, z);
/*     */               
/*     */               if (old < sdf) {
/*     */                 sdf = old;
/*     */               } else {
/*     */                 this.minDistances.put(x, y, z, sdf);
/*     */               } 
/*     */             } 
/*     */             
/*     */             for (BlockWithFloat blockPercentage : this.blockPercentages) {
/*     */               sdf -= blockPercentage.percentage()[0] / 100.0F / totalAmountF;
/*     */               
/*     */               if (sdf < 0.0F) {
/*     */                 BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, blockPercentage.blockState(), typeReplace, copyProperties, blockPercentage.randomProperties(), maskContext, mutableBlockPos);
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */             
/*     */             BlockWithFloat last = this.blockPercentages.get(this.blockPercentages.size() - 1);
/*     */             
/*     */             BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, last.blockState(), typeReplace, copyProperties, last.randomProperties(), maskContext, mutableBlockPos);
/*     */           });
/*     */     } 
/*     */     
/* 439 */     String seedStr = ImGuiHelper.getString(this.noiseSeed).trim();
/* 440 */     if (seedStr.isEmpty()) {
/* 441 */       seed = this.defaultRandomValue;
/*     */     } else {
/*     */       try {
/* 444 */         seed = Integer.parseInt(seedStr);
/* 445 */       } catch (NumberFormatException numberFormatException) {
/* 446 */         seed = 0;
/* 447 */         for (char[] arrayOfChar = seedStr.toCharArray(); sizeY < sizeX; ) { char c = arrayOfChar[sizeY];
/* 448 */           seed = 31 * seed + c; sizeY++; }
/*     */       
/*     */       } 
/*     */     } 
/* 452 */     WhiteNoise whiteNoise = new WhiteNoise(seed);
/* 453 */     float minimumRadius = (this.gradientInterpolation[0] == 2) ? this.minimumRadius[0] : 0.0F;
/* 454 */     return (AsyncToolPather)new AsyncToolPatherMinSDF(brushShape, (x, y, z, sdf) -> {
/*     */           if (blacklistedPositions.contains(x, y, z)) {
/*     */             return;
/*     */           }
/*     */           if (!destMask.test(maskContext.reset(), x, y, z)) {
/*     */             blacklistedPositions.add(x, y, z);
/*     */             return;
/*     */           } 
/*     */           if (this.maskSurface && maskContext.getBlockState(x, y, z, 1, 0, 0).method_51366() && maskContext.getBlockState(x, y, z, -1, 0, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, 1, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, -1, 0).method_51366() && maskContext.getBlockState(x, y, z, 0, 0, 1).method_51366() && maskContext.getBlockState(x, y, z, 0, 0, -1).method_51366()) {
/*     */             blacklistedPositions.add(x, y, z);
/*     */             return;
/*     */           } 
/*     */           if (this.mergeStrokes) {
/*     */             float old = this.minDistances.get(x, y, z);
/*     */             if (old < sdf) {
/*     */               sdf = old;
/*     */             } else {
/*     */               this.minDistances.put(x, y, z, sdf);
/*     */             } 
/*     */           } 
/*     */           if (sdf <= minimumRadius) {
/*     */             BlockWithFloat blockWithFloat1 = blockArray[0];
/*     */             if (blockWithFloat1 != null) {
/*     */               BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, blockWithFloat1.blockState(), typeReplace, copyProperties, blockWithFloat1.randomProperties(), maskContext, mutableBlockPos);
/*     */             }
/*     */             return;
/*     */           } 
/*     */           sdf = (sdf - minimumRadius) / (1.0F - minimumRadius);
/*     */           double randomValue = whiteNoise.evaluate(x + 0.5D, y + 0.5D, z + 0.5D);
/*     */           int i = 0;
/*     */           for (DoubleUnaryOperator operator : interpolationArray) {
/*     */             randomValue -= Math.max(0.0D, operator.applyAsDouble(sdf));
/*     */             if (randomValue < 0.0D) {
/*     */               BlockWithFloat blockWithFloat1 = blockArray[i];
/*     */               if (blockWithFloat1 != null) {
/*     */                 BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, blockWithFloat1.blockState(), typeReplace, copyProperties, blockWithFloat1.randomProperties(), maskContext, mutableBlockPos);
/*     */               }
/*     */               return;
/*     */             } 
/*     */             i++;
/*     */           } 
/*     */           BlockWithFloat blockWithFloat = blockArray[blockArray.length - 1];
/*     */           if (blockWithFloat != null) {
/*     */             BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, blockWithFloat.blockState(), typeReplace, copyProperties, blockWithFloat.randomProperties(), maskContext, mutableBlockPos);
/*     */           }
/*     */         }); }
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
/* 521 */     boolean changed = false;
/*     */     
/* 523 */     if (this.mode[0] != 2) {
/* 524 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 525 */       changed |= this.brushWidget.displayImgui();
/*     */     } 
/*     */     
/* 528 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.painter"));
/*     */     
/* 530 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.generic.mask_surface"), this.maskSurface)) {
/* 531 */       this.maskSurface = !this.maskSurface;
/* 532 */       changed = true;
/*     */     } 
/*     */     
/* 535 */     if (this.mode[0] == 0) {
/* 536 */       boolean showCopyProperties = true;
/* 537 */       boolean filledLine = false;
/*     */       
/* 539 */       if (FamilyMap.getFamilyForBase(Tool.getActiveBlock().method_26204()) != null) {
/* 540 */         ImGui.sameLine();
/* 541 */         if (ImGui.checkbox(AxiomI18n.get("axiom.contextmenu.type_replace"), this.typeReplace)) {
/* 542 */           this.typeReplace = !this.typeReplace;
/*     */         }
/* 544 */         if (this.typeReplace) {
/* 545 */           showCopyProperties = false;
/*     */         }
/* 547 */         filledLine = true;
/*     */       } 
/*     */       
/* 550 */       if (showCopyProperties && !Tool.getActiveBlock().method_28501().isEmpty()) {
/* 551 */         if (!filledLine) {
/* 552 */           ImGui.sameLine();
/*     */         }
/* 554 */         if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.replace.copy_properties"), this.copyProperties)) {
/* 555 */           this.copyProperties = !this.copyProperties;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 560 */     changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.painter.paint_mode"), this.mode, new String[] {
/* 561 */           AxiomI18n.get("axiom.tool.painter.paint_mode.active_block"), 
/* 562 */           AxiomI18n.get("axiom.tool.painter.paint_mode.tiled_clipboard"), 
/* 563 */           AxiomI18n.get("axiom.tool.painter.paint_mode.stamped_clipboard"), 
/* 564 */           AxiomI18n.get("axiom.tool.painter.paint_mode.gradient")
/*     */         });
/*     */     
/* 567 */     if (this.mode[0] == 1) {
/*     */       boolean showEmptyWarning;
/*     */       
/* 570 */       ClipboardObject clipboardObject = Clipboard.INSTANCE.getClipboard();
/* 571 */       if (clipboardObject == null) {
/* 572 */         showEmptyWarning = true;
/*     */       } else {
/* 574 */         ChunkedBlockRegion copyFrom = clipboardObject.blockRegion();
/* 575 */         showEmptyWarning = (copyFrom.isEmpty() || copyFrom.min() == null || copyFrom.max() == null);
/*     */       } 
/*     */       
/* 578 */       if (showEmptyWarning) {
/* 579 */         ImGuiHelper.setupBorder();
/* 580 */         ImGui.text("⚠ " + AxiomI18n.get("axiom.tool.painter.clipboard_empty_warning"));
/* 581 */         ImGuiHelper.finishBorder();
/*     */       } 
/* 583 */     } else if (this.mode[0] == 3) {
/* 584 */       ImGuiHelper.setupBorder();
/*     */       
/* 586 */       changed |= ImGuiHelper.radio(AxiomI18n.get("axiom.tool.gradient_painter.gradient_interpolation"), this.gradientInterpolation, new String[] {
/* 587 */             AxiomI18n.get("axiom.tool.gradient_painter.gradient_interpolation_nearest"), 
/* 588 */             AxiomI18n.get("axiom.tool.gradient_painter.gradient_interpolation_linear"), 
/* 589 */             AxiomI18n.get("axiom.tool.gradient_painter.gradient_interpolation_bezier")
/*     */           });
/*     */       
/* 592 */       if (this.gradientInterpolation[0] != 0) {
/* 593 */         ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.noise"));
/* 594 */         changed |= ImGui.inputText(AxiomI18n.get("axiom.tool.generic.noise_seed"), this.noiseSeed);
/* 595 */         if (ImGui.button(AxiomI18n.get("axiom.tool.generic.noise_seed_do_randomize"))) {
/* 596 */           this.noiseSeed.set(String.valueOf(ThreadLocalRandom.current().nextInt()), false);
/* 597 */           changed = true;
/*     */         } 
/*     */         
/* 600 */         ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/* 601 */         if (ImGui.checkbox(AxiomI18n.get("axiom.tool.painter.soft_edge"), this.softEdge)) {
/* 602 */           this.softEdge = !this.softEdge;
/* 603 */           changed = true;
/*     */         } 
/*     */       } else {
/* 606 */         ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*     */       } 
/*     */       
/* 609 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.painter.merge_strokes"), this.mergeStrokes)) {
/* 610 */         this.mergeStrokes = !this.mergeStrokes;
/* 611 */         changed = true;
/*     */       } 
/*     */       
/* 614 */       if (this.gradientInterpolation[0] == 2) {
/* 615 */         changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.painter.inner_radius"), this.minimumRadius, 0.0F, 1.0F, "%.2f");
/*     */       }
/*     */       
/* 618 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.noise_painter.blocks"));
/*     */ 
/*     */       
/* 621 */       BlockWithFloat.ExtraRenderType extraRenderType = (this.gradientInterpolation[0] == 0) ? BlockWithFloat.ExtraRenderType.PERCENTAGE : BlockWithFloat.ExtraRenderType.BLOCKNAME;
/* 622 */       changed |= BlockWithFloat.renderList(this.blockPercentages, this.selectBlockWidget, extraRenderType, this.softEdge ? 1 : 2, true);
/*     */       
/* 624 */       if (this.mode[0] == 3) {
/* 625 */         if (canCopyProperties() && 
/* 626 */           ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.replace.copy_properties"), this.copyProperties)) {
/* 627 */           this.copyProperties = !this.copyProperties;
/*     */         }
/*     */         
/* 630 */         if (canTypeReplace() && 
/* 631 */           ImGui.checkbox(AxiomI18n.get("axiom.contextmenu.type_replace"), this.typeReplace)) {
/* 632 */           this.typeReplace = !this.typeReplace;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 637 */       ImGuiHelper.finishBorder();
/*     */     } 
/*     */     
/* 640 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 641 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canCopyProperties() {
/* 646 */     if (this.mode[0] == 0) {
/* 647 */       class_2680 blockState = Tool.getActiveBlock();
/* 648 */       return !blockState.method_28501().isEmpty();
/* 649 */     }  if (this.mode[0] == 3) {
/* 650 */       for (BlockWithFloat blockThreshold : this.blockPercentages) {
/* 651 */         if (!blockThreshold.blockState().getProperties().isEmpty()) {
/* 652 */           return true;
/*     */         }
/*     */       } 
/*     */     }
/* 656 */     return false;
/*     */   }
/*     */   
/*     */   private boolean canTypeReplace() {
/* 660 */     if (this.mode[0] == 0) {
/* 661 */       class_2680 blockState = Tool.getActiveBlock();
/* 662 */       return (FamilyMap.getFamilyForBase(blockState.method_26204()) != null);
/* 663 */     }  if (this.mode[0] == 3) {
/* 664 */       for (BlockWithFloat blockThreshold : this.blockPercentages) {
/* 665 */         if (!blockThreshold.blockState().getProperties().isEmpty()) {
/* 666 */           return true;
/*     */         }
/*     */       } 
/*     */     }
/* 670 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 675 */     if (!this.usingTool) return null; 
/* 676 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 681 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 686 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 691 */     return AxiomI18n.get("axiom.tool.painter");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 696 */     this.brushWidget.writeSettings(tag);
/* 697 */     tag.method_10556("MaskSurface", this.maskSurface);
/*     */     
/* 699 */     tag.method_10567("Mode", (byte)this.mode[0]);
/*     */ 
/*     */     
/* 702 */     tag.method_10567("GradientInterpolation", (byte)this.gradientInterpolation[0]);
/*     */     
/* 704 */     class_2499 blockPercentages = new class_2499();
/* 705 */     for (BlockWithFloat blockWithFloat : this.blockPercentages) {
/* 706 */       class_2487 blockWithFloatTag = new class_2487();
/* 707 */       blockWithFloatTag.method_10582("Block", ServerCustomBlocks.serialize(blockWithFloat.blockState()));
/* 708 */       blockWithFloatTag.method_10548("Percentage", blockWithFloat.percentage()[0]);
/* 709 */       blockPercentages.add(blockWithFloatTag);
/*     */     } 
/* 711 */     tag.method_10566("BlockPercentages", (class_2520)blockPercentages);
/*     */     
/* 713 */     tag.method_10582("NoiseSeed", ImGuiHelper.getString(this.noiseSeed));
/*     */     
/* 715 */     tag.method_10556("SoftEdge", this.softEdge);
/* 716 */     tag.method_10556("MergeStrokes", this.mergeStrokes);
/* 717 */     tag.method_10548("MinimumRadius", this.minimumRadius[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 722 */     this.brushWidget.loadSettings(tag);
/* 723 */     this.maskSurface = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "MaskSurface", true);
/*     */     
/* 725 */     this.mode[0] = VersionUtilsNbt.helperCompoundTagGetByteOr(tag, "Mode", (byte)0);
/* 726 */     this.gradientInterpolation[0] = VersionUtilsNbt.helperCompoundTagGetByteOr(tag, "GradientInterpolation", (byte)0);
/*     */     
/* 728 */     this.blockPercentages.clear();
/* 729 */     class_2499 blockPercentagesList = NbtHelper.getList(tag, "BlockPercentages", 10);
/* 730 */     for (class_2520 blockPercentageTag : blockPercentagesList) {
/* 731 */       class_2487 blockPercentage = (class_2487)blockPercentageTag;
/* 732 */       String block = VersionUtilsNbt.helperCompoundTagGetString(blockPercentage, "Block").get();
/* 733 */       float percentage = ((Float)VersionUtilsNbt.helperCompoundTagGetFloat(blockPercentage, "Percentage").get()).floatValue();
/*     */       
/* 735 */       this.blockPercentages.add(new BlockWithFloat(
/* 736 */             (CustomBlockState)Objects.requireNonNullElse(ServerCustomBlocks.deserialize(block), class_2246.field_10340.method_9564()), new float[] { percentage }, null));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 741 */     if (this.blockPercentages.isEmpty()) {
/* 742 */       this.blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_10340.method_9564(), new float[] { 50.0F }, null));
/* 743 */       this.blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_10474.method_9564(), new float[] { 50.0F }, null));
/*     */     } 
/*     */     
/* 746 */     this.noiseSeed.set(VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "NoiseSeed", String.valueOf(this.defaultRandomValue)), false);
/*     */     
/* 748 */     this.softEdge = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "SoftEdge", false);
/* 749 */     this.mergeStrokes = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "MergeStrokes", true);
/* 750 */     this.minimumRadius[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "MinimumRadius", 0.0F);
/*     */   }
/*     */   
/*     */   public void setGradientBlocks(List<CustomBlockState> blocks) {
/* 754 */     this.mode[0] = 3;
/*     */     
/* 756 */     this.blockPercentages.clear();
/* 757 */     for (CustomBlockState block : blocks) {
/* 758 */       this.blockPercentages.add(new BlockWithFloat(block, new float[] { 100.0F / blocks.size() }, null));
/*     */     } 
/*     */     
/* 761 */     BlockWithFloat.ensureFilledToMinimum(this.blockPercentages, 2);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 766 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 771 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 776 */     return "painter";
/*     */   }
/*     */ 
/*     */   
/*     */   public int defaultKeybind() {
/* 781 */     return 80;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 786 */     return EnumSet.of(AxiomPermission.TOOL_PAINTER, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\painter\PainterTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */