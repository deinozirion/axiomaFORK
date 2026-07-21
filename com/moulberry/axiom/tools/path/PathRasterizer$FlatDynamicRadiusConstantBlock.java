/*     */ package com.moulberry.axiom.tools.path;
/*     */ 
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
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
/*     */ public final class FlatDynamicRadiusConstantBlock
/*     */   extends Record
/*     */   implements PathRasterizer
/*     */ {
/*     */   private final FloatUnaryOperator[] easings;
/*     */   private final float[] nodeAngles;
/*     */   private final float[] lineAngles;
/*     */   private final float[] radii;
/*     */   private final int depth;
/*     */   private final class_2680 constantBlock;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #534	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #534	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #534	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public FlatDynamicRadiusConstantBlock(FloatUnaryOperator[] easings, float[] nodeAngles, float[] lineAngles, float[] radii, int depth, class_2680 constantBlock) {
/* 534 */     this.easings = easings; this.nodeAngles = nodeAngles; this.lineAngles = lineAngles; this.radii = radii; this.depth = depth; this.constantBlock = constantBlock; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] nodeAngles() { return this.nodeAngles; } public float[] lineAngles() { return this.lineAngles; } public float[] radii() { return this.radii; } public int depth() { return this.depth; } public class_2680 constantBlock() { return this.constantBlock; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 540 */     Vector3d leftBuffer = new Vector3d();
/* 541 */     Vector3d rightBuffer = new Vector3d();
/*     */     
/* 543 */     float divisions = (float)Math.ceil(from.distance((Vector3dc)to)) * 32.0F;
/*     */     
/* 545 */     for (int i = 0; i <= (int)divisions; i++) {
/* 546 */       float angleLeft, angleRight, f = i / divisions;
/*     */       
/* 548 */       float partial = minPartial + partialLength * f;
/* 549 */       partial = this.easings[index].apply(partial);
/* 550 */       float realRadius = this.radii[index] * (1.0F - partial) + this.radii[index + 1] * partial;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 555 */       if (partial < 0.5D) {
/* 556 */         angleLeft = this.nodeAngles[index];
/* 557 */         angleRight = this.lineAngles[index];
/* 558 */         partial *= 2.0F;
/*     */       } else {
/* 560 */         angleLeft = this.lineAngles[index];
/* 561 */         angleRight = this.nodeAngles[index + 1];
/* 562 */         partial = (partial - 0.5F) * 2.0F;
/*     */       } 
/*     */       
/* 565 */       float delta = angleRight - angleLeft;
/* 566 */       delta = (float)(delta % 6.283185307179586D);
/* 567 */       if (delta < -3.141592653589793D) {
/* 568 */         delta = (float)(delta + 6.283185307179586D);
/*     */       }
/* 570 */       if (delta > Math.PI) {
/* 571 */         delta = (float)(delta - 6.283185307179586D);
/*     */       }
/* 573 */       float realAngle = angleLeft + delta * partial + 1.5707964F;
/*     */       
/* 575 */       double targetX = from.x * (1.0F - f) + to.x * f;
/* 576 */       double targetY = from.y * (1.0F - f) + to.y * f;
/* 577 */       double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */       
/* 579 */       float sideX = (float)Math.sin(realAngle) * realRadius;
/* 580 */       float sideZ = (float)Math.cos(realAngle) * realRadius;
/*     */       
/* 582 */       leftBuffer.set(targetX - sideX, targetY, targetZ - sideZ);
/* 583 */       rightBuffer.set(targetX + sideX, targetY, targetZ + sideZ);
/* 584 */       Rasterization3D.dda(leftBuffer, rightBuffer, (x1, y1, z1) -> {
/*     */             for (int d = 0; d <= this.depth; d++) {
/*     */               if (destinationMask.test(maskContext.reset(), x1, y1 - d, z1))
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x1, y1 - d, z1, this.constantBlock); 
/*     */             } 
/*     */           });
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer$FlatDynamicRadiusConstantBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */