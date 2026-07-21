/*     */ package com.moulberry.axiom.tools.path;
/*     */ 
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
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
/*     */ public final class ConstantRadiusConstantBlock
/*     */   extends Record
/*     */   implements PathRasterizer
/*     */ {
/*     */   private final int[] offsetArray;
/*     */   private final float realRadiusSquared;
/*     */   private final class_2680 constantBlock;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #79	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #79	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #79	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public ConstantRadiusConstantBlock(int[] offsetArray, float realRadiusSquared, class_2680 constantBlock) {
/*  79 */     this.offsetArray = offsetArray; this.realRadiusSquared = realRadiusSquared; this.constantBlock = constantBlock; } public int[] offsetArray() { return this.offsetArray; } public float realRadiusSquared() { return this.realRadiusSquared; } public class_2680 constantBlock() { return this.constantBlock; }
/*     */    public ConstantRadiusConstantBlock(float radius, class_2680 constantBlock) {
/*  81 */     this(PathRasterizer.createOffsetArray((int)Math.ceil(radius) + 1), radius * radius + radius, constantBlock);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/*  87 */     Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */           double targetX = from.x * (1.0F - f) + to.x * f;
/*     */           double targetY = from.y * (1.0F - f) + to.y * f;
/*     */           double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */           if (destinationMask.test(maskContext.reset(), x, y, z))
/*     */             chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.constantBlock); 
/*     */           for (int i1 = 0; i1 < this.offsetArray.length; i1 += 3) {
/*     */             int xo = this.offsetArray[i1];
/*     */             int yo = this.offsetArray[i1 + 1];
/*     */             int zo = this.offsetArray[i1 + 2];
/*     */             double dx = (x + xo) + 0.5D - targetX;
/*     */             double dy = (y + yo) + 0.5D - targetY;
/*     */             double dz = (z + zo) + 0.5D - targetZ;
/*     */             double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */             if (realDistanceSq <= this.realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo))
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, this.constantBlock); 
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer$ConstantRadiusConstantBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */