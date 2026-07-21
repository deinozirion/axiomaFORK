/*     */ package com.moulberry.axiom.tools.gradient_painter;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.block_maps.FamilyMap;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.EditorMovementControls;
/*     */ import com.moulberry.axiom.editor.EditorUI;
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
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.BezierOperator;
/*     */ import com.moulberry.axiom.utils.BlockManipulation;
/*     */ import com.moulberry.axiom.utils.BlockWithFloat;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import com.moulberry.axiom.utils.ProjectedText;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import imgui.type.ImString;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import java.util.function.DoubleUnaryOperator;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ public class GradientPainterTool
/*     */   implements Tool
/*     */ {
/*  74 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */   
/*  76 */   private AxiomDrawBuffer gridBuffer = null;
/*     */   
/*     */   private boolean usingTool = false;
/*  79 */   private AsyncToolPathProvider pathProvider = null;
/*     */   
/*  81 */   private class_2338 pendingTargetPos = null;
/*     */   
/*  83 */   private class_243 pos1 = null;
/*  84 */   private class_243 pos2 = null;
/*  85 */   private class_243 direction = null;
/*     */ 
/*     */   
/*  88 */   private final BrushWidget brushWidget = new BrushWidget();
/*     */   private boolean maskSurface = true;
/*  90 */   private final int[] gradientShape = new int[] { 0 };
/*  91 */   private final int[] gradientInterpolation = new int[] { 0 };
/*  92 */   private final int[] lockedGradient = new int[] { 0 };
/*     */   private boolean clampToEdge = false;
/*  94 */   private final ImString noiseSeed = new ImString();
/*     */   
/*  96 */   public final List<BlockWithFloat> blockPercentages = new ArrayList<>();
/*  97 */   private final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*     */   
/*     */   private boolean copyProperties = false;
/*     */   private boolean typeReplace = false;
/* 101 */   private final PresetWidget presetWidget = new PresetWidget(this, "gradient_painter");
/*     */   
/* 103 */   private final int defaultRandomValue = ThreadLocalRandom.current().nextInt();
/*     */   
/*     */   public GradientPainterTool() {
/* 106 */     this.blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_10340.method_9564(), new float[] { 50.0F }, null));
/* 107 */     this.blockPercentages.add(new BlockWithFloat((CustomBlockState)class_2246.field_10474.method_9564(), new float[] { 50.0F }, null));
/* 108 */     this.noiseSeed.set(String.valueOf(this.defaultRandomValue), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 113 */     this.usingTool = false;
/* 114 */     this.chunkedBlockRegion.clear();
/*     */     
/* 116 */     this.pendingTargetPos = null;
/*     */     
/* 118 */     if (this.lockedGradient[0] == 0) {
/* 119 */       this.pos1 = null;
/* 120 */       this.pos2 = null;
/* 121 */       this.direction = null;
/* 122 */     } else if (this.lockedGradient[0] == 1 && this.pos1 != null) {
/* 123 */       this.pendingTargetPos = class_2338.method_49638((class_2374)this.pos1);
/* 124 */       this.pos1 = null;
/* 125 */       this.pos2 = null;
/* 126 */       this.direction = null;
/*     */     } 
/*     */     
/* 129 */     if (this.gridBuffer != null) {
/* 130 */       this.gridBuffer.close();
/* 131 */       this.gridBuffer = null;
/*     */     } 
/*     */     
/* 134 */     if (this.pathProvider != null) {
/* 135 */       this.pathProvider.close();
/* 136 */       this.pathProvider = null;
/*     */     } 
/*     */   } public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     RayCaster.RaycastResult result;
/*     */     class_1297 cameraEntity;
/*     */     AsyncToolPather pather;
/* 142 */     switch (action) {
/*     */       case ESCAPE:
/* 144 */         if (this.usingTool || this.pendingTargetPos != null) {
/* 145 */           reset();
/* 146 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/* 148 */         if (this.lockedGradient[0] != 0) {
/* 149 */           this.lockedGradient[0] = 0;
/* 150 */           reset();
/* 151 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */       case UNDO:
/* 155 */         if (this.usingTool) return UserAction.ActionResult.USED_STOP; 
/* 156 */         if (this.pos1 != null || this.pos2 != null || this.direction != null || this.pendingTargetPos != null) {
/* 157 */           this.pos1 = null;
/* 158 */           this.pos2 = null;
/* 159 */           this.direction = null;
/* 160 */           this.pendingTargetPos = null;
/* 161 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */       case RIGHT_MOUSE:
/* 165 */         result = Tool.raycastBlock(false, false, false);
/* 166 */         if (result == null) return UserAction.ActionResult.USED_STOP; 
/* 167 */         cameraEntity = class_310.method_1551().method_1560();
/* 168 */         if (cameraEntity == null) return UserAction.ActionResult.USED_STOP;
/*     */         
/* 170 */         if (this.lockedGradient[0] != 2 || this.pos1 == null || this.pos2 == null) {
/* 171 */           if (this.pendingTargetPos == null) {
/* 172 */             this.pendingTargetPos = result.blockPos();
/* 173 */             return UserAction.ActionResult.USED_STOP;
/*     */           } 
/*     */           
/* 176 */           class_2338 currentTargetPos = this.pendingTargetPos;
/* 177 */           reset();
/*     */           
/* 179 */           this.pos1 = class_243.method_24953((class_2382)currentTargetPos);
/* 180 */           this.pos2 = class_243.method_24953((class_2382)result.blockPos());
/* 181 */           this.direction = this.pos2.method_1020(this.pos1).method_1029();
/*     */         } 
/*     */         
/* 184 */         pather = createToolPather(this.brushWidget.getBrushShape());
/* 185 */         if (pather == null) return UserAction.ActionResult.USED_STOP;
/*     */         
/* 187 */         this.usingTool = true;
/* 188 */         this.pathProvider = (new AsyncToolPathProvider(pather)).includeNonSolid(false);
/* 189 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/* 192 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 197 */     if (!this.usingTool) {
/* 198 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 199 */       if (result == null) {
/* 200 */         if (EditorUI.movementControls == EditorMovementControls.none() && this.lockedGradient[0] == 0) {
/* 201 */           this.pendingTargetPos = null;
/*     */         }
/*     */         
/* 204 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 208 */       Selection.render(camera, time, matrices, projection, 4);
/* 209 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3);
/*     */ 
/*     */       
/* 212 */       if (this.pendingTargetPos != null) {
/* 213 */         renderTargetTrianglePreview(camera, matrices, projection, result);
/*     */       }
/* 215 */     } else if (Tool.cancelUsing()) {
/* 216 */       reset();
/* 217 */     } else if (!Tool.isMouseDown(1)) {
/* 218 */       this.pathProvider.finish();
/*     */       
/* 220 */       String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/* 221 */       String historyDescription = AxiomI18n.get("axiom.history_description.painted", new Object[] { countString });
/* 222 */       RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription);
/* 223 */       reset();
/*     */     } else {
/* 225 */       class_638 level = (class_310.method_1551()).field_1687;
/* 226 */       if (level == null)
/*     */         return; 
/* 228 */       this.pathProvider.update();
/*     */       
/* 230 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/* 231 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */     } 
/*     */     
/* 234 */     if (this.pos1 != null && this.pos2 != null && (this.usingTool || this.lockedGradient[0] == 2)) {
/* 235 */       class_243 offsetPos1 = this.pos1;
/* 236 */       class_243 offsetPos2 = this.pos2;
/* 237 */       double distance = offsetPos1.method_1022(offsetPos2);
/*     */       
/* 239 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 240 */       if (result != null) {
/* 241 */         double amount; class_243 from = this.pos1;
/* 242 */         class_243 to = result.worldPos();
/* 243 */         class_243 mid = from.method_35590(to, 0.5D);
/* 244 */         from = from.method_1020(mid);
/* 245 */         to = to.method_1020(mid);
/*     */         
/* 247 */         double dx = to.field_1352 - from.field_1352;
/* 248 */         double dy = to.field_1351 - from.field_1351;
/* 249 */         double dz = to.field_1350 - from.field_1350;
/* 250 */         double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
/*     */         
/* 252 */         float nx = (float)(dx / dist);
/* 253 */         float ny = (float)(dy / dist);
/* 254 */         float nz = (float)(dz / dist);
/*     */         
/* 256 */         matrices.method_22903();
/* 257 */         matrices.method_22904(mid.field_1352 - (camera.method_19326()).field_1352, mid.field_1351 - (camera.method_19326()).field_1351, mid.field_1350 - (camera.method_19326()).field_1350);
/* 258 */         class_4587.class_4665 pose = matrices.method_23760();
/*     */         
/* 260 */         VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 261 */         class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 262 */         bufferBuilder.method_56824(pose, (float)from.field_1352, (float)from.field_1351, (float)from.field_1350)
/* 263 */           .method_39415(-16729344).method_60831(pose, nx, ny, nz);
/* 264 */         bufferBuilder.method_56824(pose, (float)to.field_1352, (float)to.field_1351, (float)to.field_1350)
/* 265 */           .method_39415(-16729344).method_60831(pose, nx, ny, nz);
/*     */         
/* 267 */         AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 268 */         AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(bufferBuilder.method_60794());
/*     */         
/* 270 */         int x = result.blockPos().method_10263();
/* 271 */         int y = result.blockPos().method_10264();
/* 272 */         int z = result.blockPos().method_10260();
/*     */ 
/*     */         
/* 275 */         if (this.gradientShape[0] == 0) {
/* 276 */           amount = (x + 0.5D - offsetPos1.field_1352) * this.direction.field_1352 + (y + 0.5D - offsetPos1.field_1351) * this.direction.field_1351 + (z + 0.5D - offsetPos1.field_1350) * this.direction.field_1350;
/*     */         }
/*     */         else {
/*     */           
/* 280 */           amount = Math.sqrt(offsetPos1.method_1028(x + 0.5D, y + 0.5D, z + 0.5D));
/*     */         } 
/*     */         
/* 283 */         amount /= distance;
/* 284 */         if (amount < 0.0D) amount = 0.0D; 
/* 285 */         if (amount > 1.0D) amount = 1.0D;
/*     */         
/* 287 */         String text = "" + (int)(amount * 100.0D) + "%";
/* 288 */         renderInfoText(matrices, projection, text);
/*     */         
/* 290 */         matrices.method_22909();
/*     */       } 
/*     */     }  } @Nullable
/*     */   private AsyncToolPather createToolPather(BrushShape brushShape) {
/*     */     DoubleUnaryOperator[] interpolationArray;
/*     */     int seed;
/* 296 */     class_638 level = (class_310.method_1551()).field_1687;
/* 297 */     if (level == null) return null;
/*     */     
/* 299 */     MaskElement solidDestMask = MaskManager.createSolidDestMask();
/* 300 */     MaskContext maskContext = new MaskContext((class_1937)level);
/* 301 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 303 */     class_243 pos1 = this.pos1;
/* 304 */     double distance = pos1.method_1022(this.pos2);
/* 305 */     boolean planeGradientShape = (this.gradientShape[0] == 0);
/*     */ 
/*     */ 
/*     */     
/* 309 */     if (this.gradientInterpolation[0] == 1)
/* 310 */     { interpolationArray = new DoubleUnaryOperator[this.blockPercentages.size() - 1];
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
/* 322 */       int count = this.blockPercentages.size();
/* 323 */       for (int i = 0; i < this.blockPercentages.size(); i++) {
/* 324 */         if (i < interpolationArray.length) {
/* 325 */           interpolationArray[i] = new LinearOperator(i, count);
/*     */         }
/*     */       }  }
/* 328 */     else if (this.gradientInterpolation[0] == 2)
/* 329 */     { interpolationArray = new DoubleUnaryOperator[this.blockPercentages.size() - 1];
/*     */       
/* 331 */       int count = this.blockPercentages.size();
/* 332 */       for (int i = 0; i < this.blockPercentages.size(); i++) {
/* 333 */         if (i < interpolationArray.length) {
/* 334 */           interpolationArray[i] = (DoubleUnaryOperator)new BezierOperator(i, count);
/*     */         }
/*     */       }  }
/*     */     else
/* 338 */     { interpolationArray = null; }  static final class LinearOperator extends Record implements DoubleUnaryOperator {
/*     */       private final int index;
/*     */       private final int count;
/*     */       LinearOperator(int index, int count) { this.index = index; this.count = count; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/gradient_painter/GradientPainterTool$1LinearOperator;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #312	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lcom/moulberry/axiom/tools/gradient_painter/GradientPainterTool$1LinearOperator; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/gradient_painter/GradientPainterTool$1LinearOperator;)I
/*     */         //   6: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #312	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lcom/moulberry/axiom/tools/gradient_painter/GradientPainterTool$1LinearOperator; } public final boolean equals(Object o) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/gradient_painter/GradientPainterTool$1LinearOperator;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Line number table:
/*     */         //   Java source line number -> byte code offset
/*     */         //   #312	-> 0
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lcom/moulberry/axiom/tools/gradient_painter/GradientPainterTool$1LinearOperator;
/* 341 */         //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; } public int count() { return this.count; } public double applyAsDouble(double operand) { if (this.index == 0 && operand * this.count < 0.5D) return 1.0D;  return 1.0D - Math.abs(this.index + 0.5D - this.count * operand); } }; boolean copyProperties = (canCopyProperties() && this.copyProperties);
/* 342 */     boolean typeReplace = (canTypeReplace() && this.typeReplace);
/*     */     
/* 344 */     if (interpolationArray == null) {
/* 345 */       float totalAmount = 0.0F;
/* 346 */       for (BlockWithFloat blockPercentage : this.blockPercentages) {
/* 347 */         totalAmount += blockPercentage.percentage()[0] / 100.0F;
/*     */       }
/* 349 */       if (totalAmount <= 0.0F) return null;
/*     */       
/* 351 */       float totalAmountF = totalAmount;
/* 352 */       return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */             double amount;
/*     */             
/*     */             if (!solidDestMask.test(maskContext.reset(), x, y, z)) {
/*     */               return;
/*     */             }
/*     */             
/*     */             if (this.maskSurface && level.method_8320((class_2338)mutableBlockPos.method_10103(x + 1, y, z)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x - 1, y, z)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x, y + 1, z)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z + 1)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z - 1)).method_51366()) {
/*     */               return;
/*     */             }
/*     */             
/*     */             if (planeGradientShape) {
/*     */               amount = (x + 0.5D - pos1.field_1352) * this.direction.field_1352 + (y + 0.5D - pos1.field_1351) * this.direction.field_1351 + (z + 0.5D - pos1.field_1350) * this.direction.field_1350;
/*     */             } else {
/*     */               amount = Math.sqrt(pos1.method_1028(x + 0.5D, y + 0.5D, z + 0.5D));
/*     */             } 
/*     */             
/*     */             amount /= distance;
/*     */             
/*     */             if (amount < 0.0D) {
/*     */               if (this.clampToEdge) {
/*     */                 return;
/*     */               }
/*     */               
/*     */               amount = 0.0D;
/*     */             } 
/*     */             
/*     */             if (amount > 1.0D) {
/*     */               if (this.clampToEdge) {
/*     */                 return;
/*     */               }
/*     */               
/*     */               amount = 1.0D;
/*     */             } 
/*     */             
/*     */             for (BlockWithFloat blockPercentage : this.blockPercentages) {
/*     */               amount -= (blockPercentage.percentage()[0] / 100.0F / totalAmountF);
/*     */               
/*     */               if (amount < 0.0D) {
/*     */                 CustomBlockState blockState = blockPercentage.blockState();
/*     */                 
/*     */                 BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, blockState, typeReplace, copyProperties, blockPercentage.randomProperties(), maskContext, mutableBlockPos);
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */             BlockWithFloat last = this.blockPercentages.get(this.blockPercentages.size() - 1);
/*     */             BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, last.blockState(), typeReplace, copyProperties, last.randomProperties(), maskContext, mutableBlockPos);
/*     */           });
/*     */     } 
/* 401 */     String seedStr = ImGuiHelper.getString(this.noiseSeed).trim();
/* 402 */     if (seedStr.isEmpty()) {
/* 403 */       seed = this.defaultRandomValue;
/*     */     } else {
/*     */       try {
/* 406 */         seed = Integer.parseInt(seedStr);
/* 407 */       } catch (NumberFormatException numberFormatException) {
/* 408 */         seed = 0;
/* 409 */         for (char c : seedStr.toCharArray()) {
/* 410 */           seed = 31 * seed + c;
/*     */         }
/*     */       } 
/*     */     } 
/* 414 */     WhiteNoise whiteNoise = new WhiteNoise(seed);
/*     */     
/* 416 */     return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */           double amount;
/*     */           if (!solidDestMask.test(maskContext.reset(), x, y, z)) {
/*     */             return;
/*     */           }
/*     */           if (this.maskSurface && level.method_8320((class_2338)mutableBlockPos.method_10103(x + 1, y, z)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x - 1, y, z)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x, y + 1, z)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z + 1)).method_51366() && level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z - 1)).method_51366()) {
/*     */             return;
/*     */           }
/*     */           if (planeGradientShape) {
/*     */             amount = (x + 0.5D - pos1.field_1352) * this.direction.field_1352 + (y + 0.5D - pos1.field_1351) * this.direction.field_1351 + (z + 0.5D - pos1.field_1350) * this.direction.field_1350;
/*     */           } else {
/*     */             amount = Math.sqrt(pos1.method_1028(x + 0.5D, y + 0.5D, z + 0.5D));
/*     */           } 
/*     */           amount /= distance;
/*     */           if (amount < 0.0D) {
/*     */             if (this.clampToEdge) {
/*     */               return;
/*     */             }
/*     */             amount = 0.0D;
/*     */           } 
/*     */           if (amount > 1.0D) {
/*     */             if (this.clampToEdge) {
/*     */               return;
/*     */             }
/*     */             amount = 1.0D;
/*     */           } 
/*     */           double randomValue = whiteNoise.evaluate(x + 0.5D, y + 0.5D, z + 0.5D);
/*     */           int i = 0;
/*     */           for (DoubleUnaryOperator operator : interpolationArray) {
/*     */             randomValue -= Math.max(0.0D, operator.applyAsDouble(amount));
/*     */             if (randomValue < 0.0D) {
/*     */               CustomBlockState blockState = ((BlockWithFloat)this.blockPercentages.get(i)).blockState();
/*     */               Set<class_2769<?>> randomizedProperties = ((BlockWithFloat)this.blockPercentages.get(i)).randomProperties();
/*     */               BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, blockState, typeReplace, copyProperties, randomizedProperties, maskContext, mutableBlockPos);
/*     */               return;
/*     */             } 
/*     */             i++;
/*     */           } 
/*     */           BlockWithFloat last = this.blockPercentages.get(this.blockPercentages.size() - 1);
/*     */           BlockManipulation.setWithCopyPropertiesAndTypeReplace(this.chunkedBlockRegion, x, y, z, last.blockState(), typeReplace, copyProperties, last.randomProperties(), maskContext, mutableBlockPos);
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
/*     */   private void renderTargetTrianglePreview(class_4184 camera, class_4587 matrix, Matrix4f projection, RayCaster.RaycastResult result) {
/* 470 */     class_243 from = class_243.method_24953((class_2382)this.pendingTargetPos);
/* 471 */     class_243 to = result.worldPos();
/* 472 */     class_243 mid = from.method_35590(to, 0.5D);
/* 473 */     from = from.method_1020(mid);
/* 474 */     to = to.method_1020(mid);
/*     */     
/* 476 */     double dx = to.field_1352 - from.field_1352;
/* 477 */     double dy = to.field_1351 - from.field_1351;
/* 478 */     double dz = to.field_1350 - from.field_1350;
/* 479 */     double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
/*     */     
/* 481 */     float nx = (float)(dx / dist);
/* 482 */     float ny = (float)(dy / dist);
/* 483 */     float nz = (float)(dz / dist);
/*     */     
/* 485 */     matrix.method_22903();
/* 486 */     matrix.method_22904(mid.field_1352 - (camera.method_19326()).field_1352, mid.field_1351 - (camera.method_19326()).field_1351, mid.field_1350 - (camera.method_19326()).field_1350);
/* 487 */     class_4587.class_4665 pose = matrix.method_23760();
/*     */     
/* 489 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 490 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 491 */     bufferBuilder.method_56824(pose, (float)from.field_1352, (float)from.field_1351, (float)from.field_1350)
/* 492 */       .method_39415(-7829249).method_60831(pose, nx, ny, nz);
/* 493 */     bufferBuilder.method_56824(pose, (float)to.field_1352, (float)to.field_1351, (float)to.field_1350)
/* 494 */       .method_39415(-7829249).method_60831(pose, nx, ny, nz);
/*     */     
/* 496 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 497 */     AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*     */     
/* 499 */     renderInfoText(matrix, projection, String.format("%.2f", new Object[] { Double.valueOf(dist) }));
/*     */     
/* 501 */     matrix.method_22909();
/*     */   }
/*     */   
/*     */   private void renderInfoText(class_4587 matrix, Matrix4f projection, String text) {
/* 505 */     ProjectedText.setupProjectedText();
/* 506 */     ProjectedText.renderProjectedText(text, matrix, projection, 0.0F, 0.0F, 0.0F);
/* 507 */     ProjectedText.finishProjectedText();
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 512 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 513 */     boolean changed = this.brushWidget.displayImgui();
/*     */     
/* 515 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.generic.mask_surface"), this.maskSurface)) {
/* 516 */       this.maskSurface = !this.maskSurface;
/* 517 */       changed = true;
/*     */     } 
/*     */     
/* 520 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.gradient_painter.gradient"));
/* 521 */     changed |= ImGuiHelper.radio(AxiomI18n.get("axiom.tool.gradient_painter.gradient_shape"), this.gradientShape, new String[] {
/* 522 */           AxiomI18n.get("axiom.tool.gradient_painter.gradient_shape_plane"), 
/* 523 */           AxiomI18n.get("axiom.tool.gradient_painter.gradient_shape_sphere")
/*     */         });
/* 525 */     changed |= ImGuiHelper.radio(AxiomI18n.get("axiom.tool.gradient_painter.gradient_interpolation"), this.gradientInterpolation, new String[] {
/* 526 */           AxiomI18n.get("axiom.tool.gradient_painter.gradient_interpolation_nearest"), 
/* 527 */           AxiomI18n.get("axiom.tool.gradient_painter.gradient_interpolation_linear"), 
/* 528 */           AxiomI18n.get("axiom.tool.gradient_painter.gradient_interpolation_bezier")
/*     */         });
/*     */     
/* 531 */     if (ImGuiHelper.combo(AxiomI18n.get("axiom.tool.gradient_painter.locking"), this.lockedGradient, new String[] {
/* 532 */           AxiomI18n.get("axiom.tool.gradient_painter.lock_none"), 
/* 533 */           AxiomI18n.get("axiom.tool.gradient_painter.lock_pos1"), 
/* 534 */           AxiomI18n.get("axiom.tool.gradient_painter.lock_both")
/*     */         })) {
/* 536 */       changed = true;
/* 537 */       reset();
/*     */     } 
/*     */     
/* 540 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.gradient_painter.clamp_to_edge"), this.clampToEdge)) {
/* 541 */       this.clampToEdge = !this.clampToEdge;
/* 542 */       changed = true;
/*     */     } 
/*     */     
/* 545 */     if (this.gradientInterpolation[0] != 0) {
/* 546 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.noise"));
/* 547 */       changed |= ImGui.inputText(AxiomI18n.get("axiom.tool.generic.noise_seed"), this.noiseSeed);
/* 548 */       if (ImGui.button(AxiomI18n.get("axiom.tool.generic.noise_seed_do_randomize"))) {
/* 549 */         this.noiseSeed.set(String.valueOf(ThreadLocalRandom.current().nextInt()), false);
/* 550 */         changed = true;
/*     */       } 
/*     */     } 
/*     */     
/* 554 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.noise_painter.blocks"));
/*     */ 
/*     */     
/* 557 */     BlockWithFloat.ExtraRenderType extraRenderType = (this.gradientInterpolation[0] == 0) ? BlockWithFloat.ExtraRenderType.PERCENTAGE : BlockWithFloat.ExtraRenderType.BLOCKNAME;
/* 558 */     changed |= BlockWithFloat.renderList(this.blockPercentages, this.selectBlockWidget, extraRenderType, 2, true);
/*     */     
/* 560 */     if (canCopyProperties() && 
/* 561 */       ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.replace.copy_properties"), this.copyProperties)) {
/* 562 */       this.copyProperties = !this.copyProperties;
/*     */     }
/*     */     
/* 565 */     if (canTypeReplace() && 
/* 566 */       ImGui.checkbox(AxiomI18n.get("axiom.contextmenu.type_replace"), this.typeReplace)) {
/* 567 */       this.typeReplace = !this.typeReplace;
/*     */     }
/*     */ 
/*     */     
/* 571 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 572 */     this.presetWidget.displayImgui(changed);
/*     */   }
/*     */   
/*     */   private boolean canCopyProperties() {
/* 576 */     for (BlockWithFloat blockThreshold : this.blockPercentages) {
/* 577 */       if (!blockThreshold.blockState().getProperties().isEmpty()) {
/* 578 */         return true;
/*     */       }
/*     */     } 
/* 581 */     return false;
/*     */   }
/*     */   
/*     */   private boolean canTypeReplace() {
/* 585 */     for (BlockWithFloat blockThreshold : this.blockPercentages) {
/* 586 */       if (FamilyMap.getFamilyForBase(blockThreshold.blockState().getVanillaState().method_26204()) == null) {
/* 587 */         return false;
/*     */       }
/*     */     } 
/* 590 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 595 */     if (this.usingTool || this.pendingTargetPos != null)
/* 596 */       return AxiomI18n.get("axiom.widget.cancel"); 
/* 597 */     if (this.lockedGradient[0] != 0) {
/* 598 */       return "Unlock";
/*     */     }
/* 600 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 605 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 610 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 615 */     return AxiomI18n.get("axiom.tool.gradient_painter");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 620 */     this.brushWidget.writeSettings(tag);
/* 621 */     tag.method_10556("MaskSurface", this.maskSurface);
/*     */     
/* 623 */     tag.method_10569("GradientShape", this.gradientShape[0]);
/* 624 */     tag.method_10569("GradientInterpolation", this.gradientInterpolation[0]);
/* 625 */     tag.method_10556("ClampToEdge", this.clampToEdge);
/*     */     
/* 627 */     tag.method_10582("NoiseSeed", ImGuiHelper.getString(this.noiseSeed));
/*     */     
/* 629 */     class_2499 blockPercentages = new class_2499();
/* 630 */     for (BlockWithFloat blockWithFloat : this.blockPercentages) {
/* 631 */       class_2487 blockWithFloatTag = new class_2487();
/* 632 */       blockWithFloatTag.method_10582("Block", ServerCustomBlocks.serialize(blockWithFloat.blockState()));
/* 633 */       blockWithFloatTag.method_10548("Percentage", blockWithFloat.percentage()[0]);
/* 634 */       blockPercentages.add(blockWithFloatTag);
/*     */     } 
/* 636 */     tag.method_10566("BlockPercentages", (class_2520)blockPercentages);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 641 */     this.brushWidget.loadSettings(tag);
/* 642 */     this.maskSurface = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "MaskSurface", true);
/*     */     
/* 644 */     this.gradientShape[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "GradientShape", 0);
/* 645 */     this.gradientInterpolation[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "GradientInterpolation", 0);
/* 646 */     this.clampToEdge = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "ClampToEdge", false);
/*     */     
/* 648 */     this.noiseSeed.set(VersionUtilsNbt.helperCompoundTagGetStringOr(tag, "NoiseSeed", String.valueOf(this.defaultRandomValue)), false);
/*     */     
/* 650 */     this.blockPercentages.clear();
/* 651 */     class_2499 blockPercentagesList = NbtHelper.getList(tag, "BlockPercentages", 10);
/* 652 */     for (class_2520 blockPercentageTag : blockPercentagesList) {
/* 653 */       class_2487 blockPercentage = (class_2487)blockPercentageTag;
/* 654 */       String block = VersionUtilsNbt.helperCompoundTagGetString(blockPercentage, "Block").get();
/* 655 */       float percentage = ((Float)VersionUtilsNbt.helperCompoundTagGetFloat(blockPercentage, "Percentage").get()).floatValue();
/*     */       
/* 657 */       this.blockPercentages.add(new BlockWithFloat(
/* 658 */             (CustomBlockState)Objects.requireNonNullElse(ServerCustomBlocks.deserialize(block), class_2246.field_10340.method_9564()), new float[] { percentage }, null));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 663 */     BlockWithFloat.ensureFilledToMinimum(this.blockPercentages, 2);
/*     */   }
/*     */   
/*     */   public void setBlocks(List<CustomBlockState> blocks) {
/* 667 */     this.blockPercentages.clear();
/* 668 */     for (CustomBlockState block : blocks) {
/* 669 */       this.blockPercentages.add(new BlockWithFloat(block, new float[] { 100.0F / blocks.size() }, null));
/*     */     } 
/*     */     
/* 672 */     BlockWithFloat.ensureFilledToMinimum(this.blockPercentages, 2);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 677 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 682 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 687 */     return "gradient_painter";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 692 */     return EnumSet.of(AxiomPermission.TOOL_GRADIENTPAINTER, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\gradient_painter\GradientPainterTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */