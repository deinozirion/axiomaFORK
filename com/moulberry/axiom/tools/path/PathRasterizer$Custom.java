/*     */ package com.moulberry.axiom.tools.path;
/*     */ 
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector3dc;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Custom
/*     */   extends Record
/*     */   implements PathRasterizer
/*     */ {
/*     */   private final FloatUnaryOperator[] easings;
/*     */   private final float[] nodeAngles;
/*     */   private final float[] lineAngles;
/*     */   private final float[] accumulatedDistance;
/*     */   private final Position2FloatMap minDistance;
/*     */   private final ChunkedBlockRegion sourceRegion;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #265	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #265	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #265	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Custom(FloatUnaryOperator[] easings, float[] nodeAngles, float[] lineAngles, float[] accumulatedDistance, Position2FloatMap minDistance, ChunkedBlockRegion sourceRegion) {
/* 265 */     this.easings = easings; this.nodeAngles = nodeAngles; this.lineAngles = lineAngles; this.accumulatedDistance = accumulatedDistance; this.minDistance = minDistance; this.sourceRegion = sourceRegion; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] nodeAngles() { return this.nodeAngles; } public float[] lineAngles() { return this.lineAngles; } public float[] accumulatedDistance() { return this.accumulatedDistance; } public Position2FloatMap minDistance() { return this.minDistance; } public ChunkedBlockRegion sourceRegion() { return this.sourceRegion; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 270 */     Vector3d leftBuffer = new Vector3d();
/* 271 */     Vector3d rightBuffer = new Vector3d();
/*     */     
/* 273 */     double distance = from.distance((Vector3dc)to);
/* 274 */     float divisions = (float)Math.ceil(distance) * 32.0F;
/*     */     
/* 276 */     for (int i = 0; i <= (int)divisions; i++) {
/* 277 */       float angleLeft, angleRight, f = i / divisions;
/*     */       
/* 279 */       float partial = minPartial + partialLength * f;
/* 280 */       partial = this.easings[index].apply(partial);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 285 */       if (partial < 0.5D) {
/* 286 */         angleLeft = this.nodeAngles[index];
/* 287 */         angleRight = this.lineAngles[index];
/* 288 */         partial *= 2.0F;
/*     */       } else {
/* 290 */         angleLeft = this.lineAngles[index];
/* 291 */         angleRight = this.nodeAngles[index + 1];
/* 292 */         partial = (partial - 0.5F) * 2.0F;
/*     */       } 
/*     */       
/* 295 */       float delta = angleRight - angleLeft;
/* 296 */       delta = (float)(delta % 6.283185307179586D);
/* 297 */       if (delta < -3.141592653589793D) {
/* 298 */         delta = (float)(delta + 6.283185307179586D);
/*     */       }
/* 300 */       if (delta > Math.PI) {
/* 301 */         delta = (float)(delta - 6.283185307179586D);
/*     */       }
/* 303 */       float realAngle = angleLeft + delta * partial + 1.5707964F;
/*     */       
/* 305 */       double targetX = from.x * (1.0F - f) + to.x * f;
/* 306 */       double targetY = from.y * (1.0F - f) + to.y * f;
/* 307 */       double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */       
/* 309 */       class_2338 min = this.sourceRegion.min();
/* 310 */       class_2338 max = this.sourceRegion.max();
/*     */       
/* 312 */       int sizeX = max.method_10263() - min.method_10263() + 1;
/* 313 */       int sizeY = max.method_10264() - min.method_10264() + 1;
/* 314 */       int sizeZ = max.method_10260() - min.method_10260() + 1;
/* 315 */       int currentDistance = (int)Math.round(this.accumulatedDistance[0] + distance * f);
/*     */ 
/*     */       
/* 318 */       float sideX = (float)Math.sin(realAngle) * (sizeX - 1) / 2.0F;
/* 319 */       float sideZ = (float)Math.cos(realAngle) * (sizeX - 1) / 2.0F;
/*     */       
/* 321 */       leftBuffer.set(targetX - sideX, targetY, targetZ - sideZ);
/* 322 */       rightBuffer.set(targetX + sideX, targetY, targetZ + sideZ);
/* 323 */       Rasterization3D.ddaPartial(leftBuffer, rightBuffer, (x1, y1, z1, amount) -> {
/*     */             Vector3d actualPosition = leftBuffer.lerp((Vector3dc)rightBuffer, amount, new Vector3d());
/*     */             
/*     */             double errorDistanceSq = actualPosition.distanceSquared(x1 + 0.5D, y1 + 0.5D, z1 + 0.5D);
/*     */             
/*     */             for (int y = 0; y < sizeY; y++) {
/*     */               if (destinationMask.test(maskContext.reset(), x1, y1 + y, z1)) {
/*     */                 int blockX = min.method_10263() + Math.min(Math.round((sizeX - 1) * amount), sizeX - 1);
/*     */                 
/*     */                 int blockY = min.method_10264() + y;
/*     */                 int blockZ = min.method_10260() + currentDistance % sizeZ;
/*     */                 class_2680 blockState = this.sourceRegion.getBlockStateOrNull(blockX, blockY, blockZ);
/*     */                 if (blockState != null && this.minDistance.min(x1, y1 + y, z1, (float)errorDistanceSq)) {
/*     */                   chunkedBlockRegion.addBlockWithoutDirty(x1, y1 + y, z1, blockState);
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           });
/*     */     } 
/* 342 */     this.accumulatedDistance[0] = (float)(this.accumulatedDistance[0] + distance);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer$Custom.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */