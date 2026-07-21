/*     */ package com.moulberry.axiom.render.annotations;
/*     */ 
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.annotations.data.OutlineAnnotationData;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.core_rendering.AxiomBufferUsage;
/*     */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.render.ShaderManager;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_2464;
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4076;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_9801;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ public class OutlineAnnotation
/*     */   implements Annotation
/*     */ {
/*     */   private final OutlineAnnotationData data;
/*  48 */   private AxiomDrawBuffer vertexBuffer = null; private final class_4076 minSectionPos; private final class_4076 maxSectionPos; private final class_2338 center; private boolean empty = false;
/*     */   private boolean fullyBuilt = false;
/*     */   private static final int SHADE_X = 178;
/*     */   private static final int SHADE_PLUS_Y = 255;
/*     */   private static final int SHADE_MINUS_Y = 153;
/*     */   private static final int SHADE_Z = 222;
/*     */   
/*     */   public OutlineAnnotation(OutlineAnnotationData data) {
/*  56 */     this.data = data;
/*     */     
/*  58 */     IntWrapper minSectionX = new IntWrapper(2147483647);
/*  59 */     IntWrapper minSectionY = new IntWrapper(2147483647);
/*  60 */     IntWrapper minSectionZ = new IntWrapper(2147483647);
/*  61 */     IntWrapper maxSectionX = new IntWrapper(-2147483648);
/*  62 */     IntWrapper maxSectionY = new IntWrapper(-2147483648);
/*  63 */     IntWrapper maxSectionZ = new IntWrapper(-2147483648);
/*     */     
/*  65 */     this.data.iteratePositions((x, y, z) -> {
/*     */           minSectionX.value = Math.min(minSectionX.value, x >> 4);
/*     */           
/*     */           minSectionY.value = Math.min(minSectionY.value, y >> 4);
/*     */           minSectionZ.value = Math.min(minSectionZ.value, z >> 4);
/*     */           maxSectionX.value = Math.max(maxSectionX.value, x >> 4);
/*     */           maxSectionY.value = Math.max(maxSectionY.value, y >> 4);
/*     */           maxSectionZ.value = Math.max(maxSectionZ.value, z >> 4);
/*     */         });
/*  74 */     this.minSectionPos = class_4076.method_18676(minSectionX.value, minSectionY.value, minSectionZ.value);
/*  75 */     this.maxSectionPos = class_4076.method_18676(maxSectionX.value, maxSectionY.value, maxSectionZ.value);
/*  76 */     this.center = new class_2338(minSectionX.value * 8 + maxSectionX.value * 8 + 8, minSectionY.value * 8 + maxSectionY.value * 8 + 8, minSectionZ.value * 8 + maxSectionZ.value * 8 + 8);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnnotationData getData() {
/*  85 */     return (AnnotationData)this.data;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_4076 getMinSectionY() {
/*  90 */     return this.minSectionPos;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_4076 getMaxSection() {
/*  95 */     return this.maxSectionPos;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Gizmo getGizmo() {
/* 100 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean renderPost() {
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(UUID uuid, class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection, class_276 renderTarget) {
/* 110 */     class_638 level = (class_310.method_1551()).field_1687;
/* 111 */     if (level == null || this.empty) {
/*     */       return;
/*     */     }
/*     */     
/* 115 */     if (this.vertexBuffer == null) {
/* 116 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 117 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27382, class_290.field_1576);
/*     */       
/* 119 */       this.fullyBuilt = build(level, bufferBuilder, this.data, this.center.method_35830(-1));
/*     */       
/* 121 */       class_9801 meshData = bufferBuilder.method_60794();
/* 122 */       if (meshData == null) {
/* 123 */         this.empty = true;
/*     */         return;
/*     */       } 
/* 126 */       this.vertexBuffer = new AxiomDrawBuffer(AxiomBufferUsage.STATIC_WRITE);
/* 127 */       this.vertexBuffer.upload(meshData);
/*     */     } 
/*     */ 
/*     */     
/* 131 */     matrices.method_22903();
/* 132 */     matrices.method_22904(this.center.method_10263() - (camera.method_19326()).field_1352, this.center.method_10264() - (camera.method_19326()).field_1351, this.center.method_10260() - (camera.method_19326()).field_1350);
/*     */     
/* 134 */     RenderHelper.pushModelViewMatrix(matrices.method_23760().method_23761());
/*     */     
/* 136 */     int colour = this.data.getColour();
/* 137 */     float red = (colour >> 16 & 0xFF) / 255.0F;
/* 138 */     float green = (colour >> 8 & 0xFF) / 255.0F;
/* 139 */     float blue = (colour & 0xFF) / 255.0F;
/*     */     
/* 141 */     AxiomRenderer.setShaderColour(red, green, blue, 1.0F);
/* 142 */     class_276 selectionTarget = ShaderManager.getSelectionOutlineTarget(true);
/* 143 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.OUTLINE_WITH_DEPTH, selectionTarget, this.vertexBuffer);
/*     */     
/* 145 */     AxiomRenderer.setShaderColour(red, green, blue, 0.25F);
/* 146 */     AxiomRenderPipelines.POSITION_COLOR_POLYGON_OFFSET.render(renderTarget, this.vertexBuffer);
/* 147 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 149 */     RenderHelper.popModelViewStack();
/*     */     
/* 151 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   public static void drawStatic(class_4184 camera, class_638 level, class_4587 matrices, Matrix4f projection, OutlineAnnotationData data) {
/* 155 */     class_2338 center = camera.method_19328();
/*     */     
/* 157 */     matrices.method_22903();
/* 158 */     matrices.method_22904(center.method_10263() - (camera.method_19326()).field_1352, center.method_10264() - (camera.method_19326()).field_1351, center.method_10260() - (camera.method_19326()).field_1350);
/*     */     
/* 160 */     RenderHelper.pushModelViewMatrix(matrices.method_23760().method_23761());
/*     */     
/* 162 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 163 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27382, class_290.field_1576);
/* 164 */     build(level, bufferBuilder, data, center.method_35830(-1));
/*     */     
/* 166 */     class_9801 meshData = bufferBuilder.method_60794();
/* 167 */     if (meshData != null) {
/* 168 */       int colour = data.getColour();
/* 169 */       float red = (colour >> 16 & 0xFF) / 255.0F;
/* 170 */       float green = (colour >> 8 & 0xFF) / 255.0F;
/* 171 */       float blue = (colour & 0xFF) / 255.0F;
/*     */       
/* 173 */       AxiomRenderer.setShaderColour(red, green, blue, 1.0F);
/* 174 */       class_276 selectionTarget = ShaderManager.getSelectionOutlineTarget(true);
/* 175 */       AxiomRenderer.renderPipeline(AxiomRenderPipelines.OUTLINE_WITH_DEPTH, selectionTarget, meshData, false);
/*     */       
/* 177 */       AxiomRenderer.setShaderColour(red, green, blue, 0.25F);
/* 178 */       AxiomRenderPipelines.POSITION_COLOR_POLYGON_OFFSET.render(meshData);
/* 179 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */     
/* 182 */     RenderHelper.popModelViewStack();
/*     */     
/* 184 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   private static class BoxConsumer implements class_259.class_260 {
/*     */     public class_287 bufferBuilder;
/*     */     public int x;
/*     */     public int y;
/*     */     public int z;
/*     */     public int offsetX;
/*     */     public int offsetY;
/*     */     public int offsetZ;
/* 195 */     public int allowedDirections = 0;
/*     */ 
/*     */     
/*     */     public void consume(double x1, double y1, double z1, double x2, double y2, double z2) {
/* 199 */       if (x1 != 0.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_MINUS_X; 
/* 200 */       if (x2 != 1.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_PLUS_X; 
/* 201 */       if (y1 != 0.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_MINUS_Y; 
/* 202 */       if (y2 != 1.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_PLUS_Y; 
/* 203 */       if (z1 != 0.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_MINUS_Z; 
/* 204 */       if (z2 != 1.0D) this.allowedDirections |= OutlineAnnotation.DIRECTION_PLUS_Z;
/*     */       
/* 206 */       int x = this.x + this.offsetX;
/* 207 */       int y = this.y + this.offsetY;
/* 208 */       int z = this.z + this.offsetZ;
/* 209 */       OutlineAnnotation.buildBox(this.bufferBuilder, this.allowedDirections, x + (float)x1, y + (float)y1, z + (float)z1, x + (float)x2, y + (float)y2, z + (float)z2);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 219 */   private static final int DIRECTION_MINUS_X = 1 << class_2350.field_11039.method_10146();
/* 220 */   private static final int DIRECTION_PLUS_X = 1 << class_2350.field_11034.method_10146();
/* 221 */   private static final int DIRECTION_MINUS_Y = 1 << class_2350.field_11033.method_10146();
/* 222 */   private static final int DIRECTION_PLUS_Y = 1 << class_2350.field_11036.method_10146();
/* 223 */   private static final int DIRECTION_MINUS_Z = 1 << class_2350.field_11043.method_10146();
/* 224 */   private static final int DIRECTION_PLUS_Z = 1 << class_2350.field_11035.method_10146();
/*     */   
/*     */   private static void buildBox(class_287 bufferBuilder, int allowedDirections, float x1, float y1, float z1, float x2, float y2, float z2) {
/* 227 */     if ((allowedDirections & DIRECTION_MINUS_X) != 0) {
/* 228 */       bufferBuilder.method_22912(x1, y1, z1).method_1336(178, 178, 178, 255);
/* 229 */       bufferBuilder.method_22912(x1, y1, z2).method_1336(178, 178, 178, 255);
/* 230 */       bufferBuilder.method_22912(x1, y2, z2).method_1336(178, 178, 178, 255);
/* 231 */       bufferBuilder.method_22912(x1, y2, z1).method_1336(178, 178, 178, 255);
/*     */     } 
/*     */     
/* 234 */     if ((allowedDirections & DIRECTION_PLUS_X) != 0) {
/* 235 */       bufferBuilder.method_22912(x2, y2, z1).method_1336(178, 178, 178, 255);
/* 236 */       bufferBuilder.method_22912(x2, y2, z2).method_1336(178, 178, 178, 255);
/* 237 */       bufferBuilder.method_22912(x2, y1, z2).method_1336(178, 178, 178, 255);
/* 238 */       bufferBuilder.method_22912(x2, y1, z1).method_1336(178, 178, 178, 255);
/*     */     } 
/*     */     
/* 241 */     if ((allowedDirections & DIRECTION_PLUS_Y) != 0) {
/* 242 */       bufferBuilder.method_22912(x1, y2, z1).method_1336(255, 255, 255, 255);
/* 243 */       bufferBuilder.method_22912(x1, y2, z2).method_1336(255, 255, 255, 255);
/* 244 */       bufferBuilder.method_22912(x2, y2, z2).method_1336(255, 255, 255, 255);
/* 245 */       bufferBuilder.method_22912(x2, y2, z1).method_1336(255, 255, 255, 255);
/*     */     } 
/*     */     
/* 248 */     if ((allowedDirections & DIRECTION_MINUS_Y) != 0) {
/* 249 */       bufferBuilder.method_22912(x2, y1, z1).method_1336(153, 153, 153, 255);
/* 250 */       bufferBuilder.method_22912(x2, y1, z2).method_1336(153, 153, 153, 255);
/* 251 */       bufferBuilder.method_22912(x1, y1, z2).method_1336(153, 153, 153, 255);
/* 252 */       bufferBuilder.method_22912(x1, y1, z1).method_1336(153, 153, 153, 255);
/*     */     } 
/*     */     
/* 255 */     if ((allowedDirections & DIRECTION_PLUS_Z) != 0) {
/* 256 */       bufferBuilder.method_22912(x1, y1, z2).method_1336(222, 222, 222, 255);
/* 257 */       bufferBuilder.method_22912(x2, y1, z2).method_1336(222, 222, 222, 255);
/* 258 */       bufferBuilder.method_22912(x2, y2, z2).method_1336(222, 222, 222, 255);
/* 259 */       bufferBuilder.method_22912(x1, y2, z2).method_1336(222, 222, 222, 255);
/*     */     } 
/*     */     
/* 262 */     if ((allowedDirections & DIRECTION_MINUS_Z) != 0) {
/* 263 */       bufferBuilder.method_22912(x1, y2, z1).method_1336(222, 222, 222, 255);
/* 264 */       bufferBuilder.method_22912(x2, y2, z1).method_1336(222, 222, 222, 255);
/* 265 */       bufferBuilder.method_22912(x2, y1, z1).method_1336(222, 222, 222, 255);
/* 266 */       bufferBuilder.method_22912(x1, y1, z1).method_1336(222, 222, 222, 255);
/*     */     } 
/*     */   }
/*     */   private static final class BlockPosWithState extends Record { private final int x; private final int y; private final int z; private final class_2680 blockState; private final class_265 shape; private final boolean isEmptyVoxelShape;
/* 270 */     private BlockPosWithState(int x, int y, int z, class_2680 blockState, class_265 shape, boolean isEmptyVoxelShape) { this.x = x; this.y = y; this.z = z; this.blockState = blockState; this.shape = shape; this.isEmptyVoxelShape = isEmptyVoxelShape; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #270	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 270 */       //   0	7	0	this	Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState; } public int x() { return this.x; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #270	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #270	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/render/annotations/OutlineAnnotation$BlockPosWithState;
/* 270 */       //   0	8	1	o	Ljava/lang/Object; } public int y() { return this.y; } public int z() { return this.z; } public class_2680 blockState() { return this.blockState; } public class_265 shape() { return this.shape; } public boolean isEmptyVoxelShape() { return this.isEmptyVoxelShape; }
/*     */     
/*     */     private void renderBlockFace(class_638 level, class_2338.class_2339 position, class_2338.class_2339 neighborPosition, OutlineAnnotation.BoxConsumer boxConsumer, class_2350 lastDirection, class_2350 nextDirection) {
/* 273 */       if (this.isEmptyVoxelShape) {
/* 274 */         boxConsumer.allowedDirections = 63;
/*     */         
/* 276 */         if (lastDirection != null) {
/* 277 */           boxConsumer.allowedDirections &= 1 << lastDirection.method_10146() ^ 0xFFFFFFFF;
/*     */         }
/* 279 */         if (nextDirection != null) {
/* 280 */           boxConsumer.allowedDirections &= 1 << nextDirection.method_10146() ^ 0xFFFFFFFF;
/*     */         }
/*     */         
/* 283 */         boxConsumer.x = this.x;
/* 284 */         boxConsumer.y = this.y;
/* 285 */         boxConsumer.z = this.z;
/* 286 */         class_259.method_1077().method_1089(boxConsumer);
/*     */       } else {
/* 288 */         boxConsumer.allowedDirections = 0;
/*     */         
/* 290 */         position.method_10103(this.x, this.y, this.z);
/* 291 */         for (class_2350 direction : OutlineAnnotation.DIRECTIONS) {
/* 292 */           neighborPosition.method_25505((class_2382)position, direction);
/*     */           
/* 294 */           if (direction != lastDirection && direction != nextDirection)
/*     */           {
/*     */ 
/*     */             
/* 298 */             if (VersionUtils.shouldRenderFace(this.blockState, (class_1922)level, (class_2338)position, direction, (class_2338)neighborPosition)) {
/* 299 */               boxConsumer.allowedDirections |= 1 << direction.method_10146();
/*     */             }
/*     */           }
/*     */         } 
/* 303 */         if (boxConsumer.allowedDirections != 0) {
/* 304 */           boxConsumer.x = this.x;
/* 305 */           boxConsumer.y = this.y;
/* 306 */           boxConsumer.z = this.z;
/* 307 */           this.shape.method_1089(boxConsumer);
/*     */         } 
/*     */       } 
/*     */     } }
/*     */ 
/*     */   
/*     */   private static boolean build(class_638 level, class_287 bufferBuilder, OutlineAnnotationData data, class_2338 offset) {
/* 314 */     BooleanWrapper fullyBuilt = new BooleanWrapper(true);
/*     */     
/* 316 */     class_2338.class_2339 position = new class_2338.class_2339();
/* 317 */     class_2338.class_2339 neighborPosition = new class_2338.class_2339();
/*     */     
/* 319 */     BoxConsumer boxConsumer = new BoxConsumer();
/* 320 */     boxConsumer.bufferBuilder = bufferBuilder;
/* 321 */     boxConsumer.offsetX = offset.method_10263();
/* 322 */     boxConsumer.offsetY = offset.method_10264();
/* 323 */     boxConsumer.offsetZ = offset.method_10260();
/*     */     
/* 325 */     List<BlockPosWithState> lastPositions = new ArrayList<>();
/*     */     
/* 327 */     PositionSet visited = new PositionSet();
/*     */     
/* 329 */     boolean allowAir = data instanceof com.moulberry.axiom.annotations.data.LinesOutlineAnnotationData;
/*     */     
/* 331 */     data.iteratePositions((x, y, z) -> {
/*     */           class_2680 newBlockState = level.method_8320((class_2338)position.method_10103(x, y, z));
/*     */           class_265 newVoxelShape = newBlockState.method_26218((class_1922)level, (class_2338)position);
/* 334 */           BlockPosWithState newState = new BlockPosWithState(x, y, z, newBlockState, newVoxelShape, (newVoxelShape.method_1110() || newVoxelShape == class_259.method_1073() || newBlockState.method_26217() == class_2464.field_11455));
/*     */           
/*     */           if (lastPositions.isEmpty()) {
/*     */             lastPositions.add(newState);
/*     */           } else if (lastPositions.size() == 1) {
/*     */             BlockPosWithState last = lastPositions.get(0);
/*     */             
/*     */             if (last.blockState.method_26204() == class_2246.field_10243) {
/*     */               fullyBuilt.value = false;
/*     */             }
/*     */             
/*     */             if (visited.add(last.x, last.y, last.z)) {
/*     */               class_2350 nextDirection;
/*     */               
/*     */               if (last.isEmptyVoxelShape) {
/*     */                 nextDirection = PositionUtils.directionFromDelta(x - last.x, y - last.y, z - last.z);
/*     */               } else {
/* 351 */                 nextDirection = (allowAir && newState.isEmptyVoxelShape) ? PositionUtils.directionFromDelta(x - last.x, y - last.y, z - last.z) : null;
/*     */               } 
/*     */               
/*     */               if (allowAir || !last.blockState.method_26215()) {
/*     */                 last.renderBlockFace(level, position, neighborPosition, boxConsumer, null, nextDirection);
/*     */               }
/*     */             } 
/*     */             
/*     */             lastPositions.add(newState);
/*     */           } else {
/*     */             BlockPosWithState lastLast = lastPositions.get(0);
/*     */             
/*     */             BlockPosWithState last = lastPositions.get(1);
/*     */             
/*     */             lastPositions.remove(0);
/*     */             
/*     */             lastPositions.add(newState);
/*     */             if (last.blockState.method_26204() == class_2246.field_10243) {
/*     */               fullyBuilt.value = false;
/*     */               return;
/*     */             } 
/*     */             if (visited.add(last.x, last.y, last.z)) {
/*     */               class_2350 lastDirection;
/*     */               class_2350 nextDirection;
/*     */               if (last.isEmptyVoxelShape) {
/*     */                 lastDirection = PositionUtils.directionFromDelta(lastLast.x - last.x, lastLast.y - last.y, lastLast.z - last.z);
/*     */                 nextDirection = PositionUtils.directionFromDelta(x - last.x, y - last.y, z - last.z);
/*     */               } else {
/* 379 */                 lastDirection = (allowAir && lastLast.isEmptyVoxelShape) ? PositionUtils.directionFromDelta(lastLast.x - last.x, lastLast.y - last.y, lastLast.z - last.z) : null;
/* 380 */                 nextDirection = (allowAir && newState.isEmptyVoxelShape) ? PositionUtils.directionFromDelta(x - last.x, y - last.y, z - last.z) : null;
/*     */               } 
/*     */               
/*     */               if (allowAir || !last.blockState.method_26215()) {
/*     */                 last.renderBlockFace(level, position, neighborPosition, boxConsumer, lastDirection, nextDirection);
/*     */               }
/*     */             } 
/*     */           } 
/*     */         });
/*     */     
/* 390 */     if (lastPositions.size() == 1) {
/* 391 */       BlockPosWithState last = lastPositions.get(0);
/*     */       
/* 393 */       if (last.blockState.method_26204() == class_2246.field_10243) {
/* 394 */         fullyBuilt.value = false;
/*     */       }
/*     */       
/* 397 */       if (visited.add(last.x, last.y, last.z) && (
/* 398 */         allowAir || !last.blockState.method_26215())) {
/* 399 */         last.renderBlockFace(level, position, neighborPosition, boxConsumer, null, null);
/*     */       }
/*     */     }
/* 402 */     else if (lastPositions.size() == 2) {
/* 403 */       BlockPosWithState lastLast = lastPositions.get(0);
/* 404 */       BlockPosWithState last = lastPositions.get(1);
/*     */       
/* 406 */       if (last.blockState.method_26204() == class_2246.field_10243) {
/* 407 */         fullyBuilt.value = false;
/*     */       }
/*     */       
/* 410 */       if (visited.add(last.x, last.y, last.z)) {
/*     */         class_2350 lastDirection;
/* 412 */         if (last.isEmptyVoxelShape) {
/* 413 */           lastDirection = PositionUtils.directionFromDelta(lastLast.x - last.x, lastLast.y - last.y, lastLast.z - last.z);
/*     */         } else {
/* 415 */           lastDirection = (allowAir && lastLast.isEmptyVoxelShape) ? PositionUtils.directionFromDelta(lastLast.x - last.x, lastLast.y - last.y, lastLast.z - last.z) : null;
/*     */         } 
/*     */         
/* 418 */         if (allowAir || !last.blockState.method_26215()) {
/* 419 */           last.renderBlockFace(level, position, neighborPosition, boxConsumer, lastDirection, null);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 424 */     return fullyBuilt.value;
/*     */   }
/*     */   
/* 427 */   private static final class_2350[] DIRECTIONS = class_2350.values();
/*     */ 
/*     */   
/*     */   public void sectionChanged() {
/* 431 */     if (!this.fullyBuilt) {
/* 432 */       this.empty = false;
/* 433 */       close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 439 */     if (this.vertexBuffer != null) {
/* 440 */       this.vertexBuffer.close();
/* 441 */       this.vertexBuffer = null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\annotations\OutlineAnnotation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */