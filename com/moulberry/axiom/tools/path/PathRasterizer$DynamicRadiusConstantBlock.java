/*     */ package com.moulberry.axiom.tools.path;
/*     */ 
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Vector3d;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class DynamicRadiusConstantBlock
/*     */   extends Record
/*     */   implements PathRasterizer
/*     */ {
/*     */   private final FloatUnaryOperator[] easings;
/*     */   private final float[] radii;
/*     */   private final class_2680 constantBlock;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #167	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #167	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #167	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public DynamicRadiusConstantBlock(FloatUnaryOperator[] easings, float[] radii, class_2680 constantBlock) {
/* 167 */     this.easings = easings; this.radii = radii; this.constantBlock = constantBlock; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] radii() { return this.radii; } public class_2680 constantBlock() { return this.constantBlock; }
/*     */ 
/*     */   
/*     */   public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 171 */     Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */           float partial = minPartial + partialLength * f;
/*     */           partial = this.easings[index].apply(partial);
/*     */           float realRadius = this.radii[index] * (1.0F - partial) + this.radii[index + 1] * partial;
/*     */           float realRadiusSquared = realRadius * realRadius + realRadius;
/*     */           int bigRadius = (int)realRadius + 1;
/*     */           int bigRadiusSquared = bigRadius * bigRadius + bigRadius;
/*     */           double targetX = from.x * (1.0F - f) + to.x * f;
/*     */           double targetY = from.y * (1.0F - f) + to.y * f;
/*     */           double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */           for (int xo = -bigRadius; xo <= bigRadius; xo++) {
/*     */             for (int yo = -bigRadius; yo <= bigRadius; yo++) {
/*     */               for (int zo = -bigRadius; zo <= bigRadius; zo++) {
/*     */                 if (xo == 0 && yo == 0 && zo == 0) {
/*     */                   if (destinationMask.test(maskContext.reset(), x, y, z))
/*     */                     chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.constantBlock); 
/*     */                 } else if (xo * xo + yo * yo + zo * zo <= bigRadiusSquared) {
/*     */                   double dx = (x + xo) + 0.5D - targetX;
/*     */                   double dy = (y + yo) + 0.5D - targetY;
/*     */                   double dz = (z + zo) + 0.5D - targetZ;
/*     */                   double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */                   if (realDistanceSq <= realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo))
/*     */                     chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, this.constantBlock); 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer$DynamicRadiusConstantBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */