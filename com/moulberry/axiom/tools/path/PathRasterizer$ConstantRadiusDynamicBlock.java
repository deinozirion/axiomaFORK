/*     */ package com.moulberry.axiom.tools.path;
/*     */ 
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.noise.WhiteNoise;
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
/*     */ public final class ConstantRadiusDynamicBlock
/*     */   extends Record
/*     */   implements PathRasterizer
/*     */ {
/*     */   private final FloatUnaryOperator[] easings;
/*     */   private final int[] offsetArray;
/*     */   private final float realRadiusSquared;
/*     */   private final class_2680[] blocks;
/*     */   private final WhiteNoise whiteNoise;
/*     */   private final Position2FloatMap closestMap;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #114	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #114	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #114	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public ConstantRadiusDynamicBlock(FloatUnaryOperator[] easings, int[] offsetArray, float realRadiusSquared, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) {
/* 114 */     this.easings = easings; this.offsetArray = offsetArray; this.realRadiusSquared = realRadiusSquared; this.blocks = blocks; this.whiteNoise = whiteNoise; this.closestMap = closestMap; } public FloatUnaryOperator[] easings() { return this.easings; } public int[] offsetArray() { return this.offsetArray; } public float realRadiusSquared() { return this.realRadiusSquared; } public class_2680[] blocks() { return this.blocks; } public WhiteNoise whiteNoise() { return this.whiteNoise; } public Position2FloatMap closestMap() { return this.closestMap; }
/*     */ 
/*     */   
/*     */   public ConstantRadiusDynamicBlock(FloatUnaryOperator[] easings, float radius, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) {
/* 118 */     this(easings, PathRasterizer.createOffsetArray((int)Math.ceil(radius) + 1), radius * radius + radius, blocks, whiteNoise, closestMap);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 124 */     Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */           float partial = minPartial + partialLength * f;
/*     */           partial = this.easings[index].apply(partial);
/*     */           class_2680 fromState = this.blocks[index];
/*     */           class_2680 toState = this.blocks[index + 1];
/*     */           if (destinationMask.test(maskContext.reset(), x, y, z))
/*     */             if (this.whiteNoise.evaluate(x, y, z) > partial) {
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, fromState);
/*     */             } else {
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, toState);
/*     */             }  
/*     */           double targetX = from.x * (1.0F - f) + to.x * f;
/*     */           double targetY = from.y * (1.0F - f) + to.y * f;
/*     */           double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */           for (int i1 = 0; i1 < this.offsetArray.length; i1 += 3) {
/*     */             int xo = this.offsetArray[i1];
/*     */             int yo = this.offsetArray[i1 + 1];
/*     */             int zo = this.offsetArray[i1 + 2];
/*     */             double dx = (x + xo) + 0.5D - targetX;
/*     */             double dy = (y + yo) + 0.5D - targetY;
/*     */             double dz = (z + zo) + 0.5D - targetZ;
/*     */             double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */             if (realDistanceSq <= this.realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo) && this.closestMap.min(x + xo, y + yo, z + zo, (float)realDistanceSq))
/*     */               if (this.whiteNoise.evaluate((x + xo), (y + yo), (z + zo)) > partial) {
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, fromState);
/*     */               } else {
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, toState);
/*     */               }  
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer$ConstantRadiusDynamicBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */