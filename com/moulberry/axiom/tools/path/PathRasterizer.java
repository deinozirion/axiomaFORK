/*     */ package com.moulberry.axiom.tools.path;
/*     */ 
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.noise.WhiteNoise;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector3dc;
/*     */ import org.joml.Vector4d;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface PathRasterizer
/*     */ {
/*     */   static int[] createOffsetArray(int radius) {
/*  26 */     IntArrayList intArrayList = new IntArrayList();
/*     */     
/*  28 */     int radiusSq = radius * radius + radius;
/*  29 */     for (int xo = -radius; xo <= radius; xo++) {
/*  30 */       for (int yo = -radius; yo <= radius; yo++) {
/*  31 */         for (int zo = -radius; zo <= radius; zo++) {
/*  32 */           if ((xo != 0 || yo != 0 || zo != 0) && 
/*  33 */             xo * xo + yo * yo + zo * zo <= radiusSq) {
/*  34 */             intArrayList.add(xo);
/*  35 */             intArrayList.add(yo);
/*  36 */             intArrayList.add(zo);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  42 */     return intArrayList.toIntArray();
/*     */   }
/*     */   void rasterize(ChunkedBlockRegion paramChunkedBlockRegion, MaskElement paramMaskElement, MaskContext paramMaskContext, Vector3d paramVector3d1, Vector3d paramVector3d2, int paramInt, float paramFloat1, float paramFloat2);
/*     */   default void finish(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext) {}
/*     */   
/*     */   public static final class ZeroRadiusConstantBlock extends Record implements PathRasterizer { private final class_2680 constantBlock;
/*     */     
/*  49 */     public ZeroRadiusConstantBlock(class_2680 constantBlock) { this.constantBlock = constantBlock; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #49	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  49 */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock; } public class_2680 constantBlock() { return this.constantBlock; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #49	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock; } public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #49	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */     } public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/*  53 */       Rasterization3D.dda(from, to, (x, y, z) -> {
/*     */             if (!destinationMask.test(maskContext.reset(), x, y, z))
/*     */               return; 
/*     */             chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.constantBlock);
/*     */           });
/*     */     } }
/*     */   public static final class ZeroRadiusDynamicBlock extends Record implements PathRasterizer { private final FloatUnaryOperator[] easings; private final class_2680[] blocks; private final WhiteNoise whiteNoise;
/*  60 */     public ZeroRadiusDynamicBlock(FloatUnaryOperator[] easings, class_2680[] blocks, WhiteNoise whiteNoise) { this.easings = easings; this.blocks = blocks; this.whiteNoise = whiteNoise; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;
/*  60 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public class_2680[] blocks() { return this.blocks; } public WhiteNoise whiteNoise() { return this.whiteNoise; }
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/*  64 */       Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */             if (!destinationMask.test(maskContext.reset(), x, y, z))
/*     */               return; 
/*     */             float partial = minPartial + partialLength * f;
/*     */             partial = this.easings[index].apply(partial);
/*     */             if (this.whiteNoise.evaluate(x, y, z) > partial) {
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.blocks[index]);
/*     */             } else {
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.blocks[index + 1]);
/*     */             } 
/*     */           });
/*     */     } }
/*     */   public static final class ConstantRadiusConstantBlock extends Record implements PathRasterizer { private final int[] offsetArray; private final float realRadiusSquared;
/*     */     private final class_2680 constantBlock;
/*     */     
/*  79 */     public ConstantRadiusConstantBlock(int[] offsetArray, float realRadiusSquared, class_2680 constantBlock) { this.offsetArray = offsetArray; this.realRadiusSquared = realRadiusSquared; this.constantBlock = constantBlock; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #79	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #79	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #79	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusConstantBlock;
/*  79 */       //   0	8	1	o	Ljava/lang/Object; } public int[] offsetArray() { return this.offsetArray; } public float realRadiusSquared() { return this.realRadiusSquared; } public class_2680 constantBlock() { return this.constantBlock; }
/*     */      public ConstantRadiusConstantBlock(float radius, class_2680 constantBlock) {
/*  81 */       this(PathRasterizer.createOffsetArray((int)Math.ceil(radius) + 1), radius * radius + radius, constantBlock);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/*  87 */       Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */             double targetX = from.x * (1.0F - f) + to.x * f;
/*     */             double targetY = from.y * (1.0F - f) + to.y * f;
/*     */             double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */             if (destinationMask.test(maskContext.reset(), x, y, z))
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.constantBlock); 
/*     */             for (int i1 = 0; i1 < this.offsetArray.length; i1 += 3) {
/*     */               int xo = this.offsetArray[i1];
/*     */               int yo = this.offsetArray[i1 + 1];
/*     */               int zo = this.offsetArray[i1 + 2];
/*     */               double dx = (x + xo) + 0.5D - targetX;
/*     */               double dy = (y + yo) + 0.5D - targetY;
/*     */               double dz = (z + zo) + 0.5D - targetZ;
/*     */               double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */               if (realDistanceSq <= this.realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo))
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, this.constantBlock); 
/*     */             } 
/*     */           });
/*     */     } }
/*     */   
/*     */   public static final class ConstantRadiusDynamicBlock extends Record implements PathRasterizer { private final FloatUnaryOperator[] easings;
/*     */     private final int[] offsetArray;
/*     */     private final float realRadiusSquared;
/*     */     private final class_2680[] blocks;
/*     */     private final WhiteNoise whiteNoise;
/*     */     private final Position2FloatMap closestMap;
/*     */     
/* 114 */     public ConstantRadiusDynamicBlock(FloatUnaryOperator[] easings, int[] offsetArray, float realRadiusSquared, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) { this.easings = easings; this.offsetArray = offsetArray; this.realRadiusSquared = realRadiusSquared; this.blocks = blocks; this.whiteNoise = whiteNoise; this.closestMap = closestMap; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #114	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #114	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #114	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ConstantRadiusDynamicBlock;
/* 114 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public int[] offsetArray() { return this.offsetArray; } public float realRadiusSquared() { return this.realRadiusSquared; } public class_2680[] blocks() { return this.blocks; } public WhiteNoise whiteNoise() { return this.whiteNoise; } public Position2FloatMap closestMap() { return this.closestMap; }
/*     */ 
/*     */     
/*     */     public ConstantRadiusDynamicBlock(FloatUnaryOperator[] easings, float radius, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) {
/* 118 */       this(easings, PathRasterizer.createOffsetArray((int)Math.ceil(radius) + 1), radius * radius + radius, blocks, whiteNoise, closestMap);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 124 */       Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */             float partial = minPartial + partialLength * f;
/*     */             partial = this.easings[index].apply(partial);
/*     */             class_2680 fromState = this.blocks[index];
/*     */             class_2680 toState = this.blocks[index + 1];
/*     */             if (destinationMask.test(maskContext.reset(), x, y, z)) {
/*     */               if (this.whiteNoise.evaluate(x, y, z) > partial) {
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x, y, z, fromState);
/*     */               } else {
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x, y, z, toState);
/*     */               } 
/*     */             }
/*     */             double targetX = from.x * (1.0F - f) + to.x * f;
/*     */             double targetY = from.y * (1.0F - f) + to.y * f;
/*     */             double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */             for (int i1 = 0; i1 < this.offsetArray.length; i1 += 3) {
/*     */               int xo = this.offsetArray[i1];
/*     */               int yo = this.offsetArray[i1 + 1];
/*     */               int zo = this.offsetArray[i1 + 2];
/*     */               double dx = (x + xo) + 0.5D - targetX;
/*     */               double dy = (y + yo) + 0.5D - targetY;
/*     */               double dz = (z + zo) + 0.5D - targetZ;
/*     */               double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */               if (realDistanceSq <= this.realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo) && this.closestMap.min(x + xo, y + yo, z + zo, (float)realDistanceSq))
/*     */                 if (this.whiteNoise.evaluate((x + xo), (y + yo), (z + zo)) > partial) {
/*     */                   chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, fromState);
/*     */                 } else {
/*     */                   chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, toState);
/*     */                 }  
/*     */             } 
/*     */           });
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class DynamicRadiusConstantBlock
/*     */     extends Record
/*     */     implements PathRasterizer
/*     */   {
/*     */     private final FloatUnaryOperator[] easings;
/*     */     private final float[] radii;
/*     */     private final class_2680 constantBlock;
/*     */     
/*     */     public DynamicRadiusConstantBlock(FloatUnaryOperator[] easings, float[] radii, class_2680 constantBlock) {
/* 167 */       this.easings = easings; this.radii = radii; this.constantBlock = constantBlock; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #167	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #167	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #167	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusConstantBlock;
/* 167 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] radii() { return this.radii; } public class_2680 constantBlock() { return this.constantBlock; }
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 171 */       Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */             float partial = minPartial + partialLength * f;
/*     */             partial = this.easings[index].apply(partial);
/*     */             float realRadius = this.radii[index] * (1.0F - partial) + this.radii[index + 1] * partial;
/*     */             float realRadiusSquared = realRadius * realRadius + realRadius;
/*     */             int bigRadius = (int)realRadius + 1;
/*     */             int bigRadiusSquared = bigRadius * bigRadius + bigRadius;
/*     */             double targetX = from.x * (1.0F - f) + to.x * f;
/*     */             double targetY = from.y * (1.0F - f) + to.y * f;
/*     */             double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */             for (int xo = -bigRadius; xo <= bigRadius; xo++) {
/*     */               for (int yo = -bigRadius; yo <= bigRadius; yo++) {
/*     */                 for (int zo = -bigRadius; zo <= bigRadius; zo++) {
/*     */                   if (xo == 0 && yo == 0 && zo == 0) {
/*     */                     if (destinationMask.test(maskContext.reset(), x, y, z))
/*     */                       chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.constantBlock); 
/*     */                   } else if (xo * xo + yo * yo + zo * zo <= bigRadiusSquared) {
/*     */                     double dx = (x + xo) + 0.5D - targetX;
/*     */                     double dy = (y + yo) + 0.5D - targetY;
/*     */                     double dz = (z + zo) + 0.5D - targetZ;
/*     */                     double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */                     if (realDistanceSq <= realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo))
/*     */                       chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, this.constantBlock); 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class DynamicRadiusDynamicBlock extends Record implements PathRasterizer {
/*     */     private final FloatUnaryOperator[] easings;
/*     */     private final float[] radii;
/*     */     private final class_2680[] blocks;
/*     */     private final WhiteNoise whiteNoise;
/*     */     private final Position2FloatMap closestMap;
/*     */     
/*     */     public DynamicRadiusDynamicBlock(FloatUnaryOperator[] easings, float[] radii, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) {
/* 210 */       this.easings = easings; this.radii = radii; this.blocks = blocks; this.whiteNoise = whiteNoise; this.closestMap = closestMap; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusDynamicBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #210	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusDynamicBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusDynamicBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #210	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusDynamicBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusDynamicBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #210	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$DynamicRadiusDynamicBlock;
/* 210 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] radii() { return this.radii; } public class_2680[] blocks() { return this.blocks; } public WhiteNoise whiteNoise() { return this.whiteNoise; } public Position2FloatMap closestMap() { return this.closestMap; }
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 214 */       Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */             float partial = minPartial + partialLength * f;
/*     */             partial = this.easings[index].apply(partial);
/*     */             class_2680 fromState = this.blocks[index];
/*     */             class_2680 toState = this.blocks[index + 1];
/*     */             float realRadius = this.radii[index] * (1.0F - partial) + this.radii[index + 1] * partial;
/*     */             float realRadiusSquared = realRadius * realRadius + realRadius;
/*     */             int bigRadius = (int)realRadius + 1;
/*     */             int bigRadiusSquared = bigRadius * bigRadius + bigRadius;
/*     */             double targetX = from.x * (1.0F - f) + to.x * f;
/*     */             double targetY = from.y * (1.0F - f) + to.y * f;
/*     */             double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */             for (int xo = -bigRadius; xo <= bigRadius; xo++) {
/*     */               for (int yo = -bigRadius; yo <= bigRadius; yo++) {
/*     */                 for (int zo = -bigRadius; zo <= bigRadius; zo++) {
/*     */                   if (xo == 0 && yo == 0 && zo == 0) {
/*     */                     if (destinationMask.test(maskContext.reset(), x, y, z))
/*     */                       if (this.whiteNoise.evaluate(x, y, z) > partial) {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(x, y, z, fromState);
/*     */                       } else {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(x, y, z, toState);
/*     */                       }  
/*     */                   } else if (xo * xo + yo * yo + zo * zo <= bigRadiusSquared) {
/*     */                     double dx = (x + xo) + 0.5D - targetX;
/*     */                     double dy = (y + yo) + 0.5D - targetY;
/*     */                     double dz = (z + zo) + 0.5D - targetZ;
/*     */                     double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */                     if (realDistanceSq <= realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo) && this.closestMap.min(x + xo, y + yo, z + zo, (float)realDistanceSq))
/*     */                       if (this.whiteNoise.evaluate((x + xo), (y + yo), (z + zo)) > partial) {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, fromState);
/*     */                       } else {
/*     */                         chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, toState);
/*     */                       }  
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Custom
/*     */     extends Record implements PathRasterizer {
/*     */     private final FloatUnaryOperator[] easings;
/*     */     private final float[] nodeAngles;
/*     */     private final float[] lineAngles;
/*     */     private final float[] accumulatedDistance;
/*     */     private final Position2FloatMap minDistance;
/*     */     private final ChunkedBlockRegion sourceRegion;
/*     */     
/*     */     public Custom(FloatUnaryOperator[] easings, float[] nodeAngles, float[] lineAngles, float[] accumulatedDistance, Position2FloatMap minDistance, ChunkedBlockRegion sourceRegion) {
/* 265 */       this.easings = easings; this.nodeAngles = nodeAngles; this.lineAngles = lineAngles; this.accumulatedDistance = accumulatedDistance; this.minDistance = minDistance; this.sourceRegion = sourceRegion; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #265	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #265	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #265	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$Custom;
/* 265 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] nodeAngles() { return this.nodeAngles; } public float[] lineAngles() { return this.lineAngles; } public float[] accumulatedDistance() { return this.accumulatedDistance; } public Position2FloatMap minDistance() { return this.minDistance; } public ChunkedBlockRegion sourceRegion() { return this.sourceRegion; }
/*     */ 
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 270 */       Vector3d leftBuffer = new Vector3d();
/* 271 */       Vector3d rightBuffer = new Vector3d();
/*     */       
/* 273 */       double distance = from.distance((Vector3dc)to);
/* 274 */       float divisions = (float)Math.ceil(distance) * 32.0F;
/*     */       
/* 276 */       for (int i = 0; i <= (int)divisions; i++) {
/* 277 */         float angleLeft, angleRight, f = i / divisions;
/*     */         
/* 279 */         float partial = minPartial + partialLength * f;
/* 280 */         partial = this.easings[index].apply(partial);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 285 */         if (partial < 0.5D) {
/* 286 */           angleLeft = this.nodeAngles[index];
/* 287 */           angleRight = this.lineAngles[index];
/* 288 */           partial *= 2.0F;
/*     */         } else {
/* 290 */           angleLeft = this.lineAngles[index];
/* 291 */           angleRight = this.nodeAngles[index + 1];
/* 292 */           partial = (partial - 0.5F) * 2.0F;
/*     */         } 
/*     */         
/* 295 */         float delta = angleRight - angleLeft;
/* 296 */         delta = (float)(delta % 6.283185307179586D);
/* 297 */         if (delta < -3.141592653589793D) {
/* 298 */           delta = (float)(delta + 6.283185307179586D);
/*     */         }
/* 300 */         if (delta > Math.PI) {
/* 301 */           delta = (float)(delta - 6.283185307179586D);
/*     */         }
/* 303 */         float realAngle = angleLeft + delta * partial + 1.5707964F;
/*     */         
/* 305 */         double targetX = from.x * (1.0F - f) + to.x * f;
/* 306 */         double targetY = from.y * (1.0F - f) + to.y * f;
/* 307 */         double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */         
/* 309 */         class_2338 min = this.sourceRegion.min();
/* 310 */         class_2338 max = this.sourceRegion.max();
/*     */         
/* 312 */         int sizeX = max.method_10263() - min.method_10263() + 1;
/* 313 */         int sizeY = max.method_10264() - min.method_10264() + 1;
/* 314 */         int sizeZ = max.method_10260() - min.method_10260() + 1;
/* 315 */         int currentDistance = (int)Math.round(this.accumulatedDistance[0] + distance * f);
/*     */ 
/*     */         
/* 318 */         float sideX = (float)Math.sin(realAngle) * (sizeX - 1) / 2.0F;
/* 319 */         float sideZ = (float)Math.cos(realAngle) * (sizeX - 1) / 2.0F;
/*     */         
/* 321 */         leftBuffer.set(targetX - sideX, targetY, targetZ - sideZ);
/* 322 */         rightBuffer.set(targetX + sideX, targetY, targetZ + sideZ);
/* 323 */         Rasterization3D.ddaPartial(leftBuffer, rightBuffer, (x1, y1, z1, amount) -> {
/*     */               Vector3d actualPosition = leftBuffer.lerp((Vector3dc)rightBuffer, amount, new Vector3d());
/*     */               
/*     */               double errorDistanceSq = actualPosition.distanceSquared(x1 + 0.5D, y1 + 0.5D, z1 + 0.5D);
/*     */               
/*     */               for (int y = 0; y < sizeY; y++) {
/*     */                 if (destinationMask.test(maskContext.reset(), x1, y1 + y, z1)) {
/*     */                   int blockX = min.method_10263() + Math.min(Math.round((sizeX - 1) * amount), sizeX - 1);
/*     */                   
/*     */                   int blockY = min.method_10264() + y;
/*     */                   int blockZ = min.method_10260() + currentDistance % sizeZ;
/*     */                   class_2680 blockState = this.sourceRegion.getBlockStateOrNull(blockX, blockY, blockZ);
/*     */                   if (blockState != null && this.minDistance.min(x1, y1 + y, z1, (float)errorDistanceSq)) {
/*     */                     chunkedBlockRegion.addBlockWithoutDirty(x1, y1 + y, z1, blockState);
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */             });
/*     */       } 
/* 342 */       this.accumulatedDistance[0] = (float)(this.accumulatedDistance[0] + distance);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Spike
/*     */     implements PathRasterizer {
/*     */     private final FloatUnaryOperator[] easings;
/*     */     private final float startRadius;
/*     */     private final float endRadius;
/*     */     private final class_2680[] blocks;
/*     */     private final WhiteNoise whiteNoise;
/*     */     private final Position2FloatMap closestMap;
/* 354 */     private final List<Vector4d> positions = new ArrayList<>();
/* 355 */     private Vector4d lastPosition = new Vector4d();
/*     */     
/*     */     public Spike(FloatUnaryOperator[] easings, float startRadius, float endRadius, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) {
/* 358 */       this.easings = easings;
/* 359 */       this.startRadius = startRadius;
/* 360 */       this.endRadius = endRadius;
/* 361 */       this.blocks = blocks;
/* 362 */       this.whiteNoise = whiteNoise;
/* 363 */       this.closestMap = closestMap;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 369 */       this.positions.add(new Vector4d(from.x, from.y, from.z, (index + minPartial)));
/* 370 */       this.lastPosition.set(to.x, to.y, to.z, (index + minPartial + partialLength));
/*     */     }
/*     */ 
/*     */     
/*     */     public void finish(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext) {
/* 375 */       this.positions.add(this.lastPosition);
/* 376 */       this.lastPosition = null;
/*     */       
/* 378 */       Vector3d from = new Vector3d();
/* 379 */       Vector3d to = new Vector3d();
/*     */       
/* 381 */       double totalDistance = 0.0D;
/* 382 */       Vector4d last = null;
/* 383 */       for (Vector4d position : this.positions) {
/* 384 */         if (last == null) {
/* 385 */           last = position;
/*     */           
/*     */           continue;
/*     */         } 
/* 389 */         from.set(last.x, last.y, last.z);
/* 390 */         to.set(position.x, position.y, position.z);
/*     */         
/* 392 */         totalDistance += from.distance((Vector3dc)to);
/* 393 */         last = position;
/*     */       } 
/*     */       
/* 396 */       double currentDistance = 0.0D;
/*     */       
/* 398 */       last = null;
/* 399 */       for (Iterator<Vector4d> iterator = this.positions.iterator(); iterator.hasNext(); ) { Vector4d position = iterator.next();
/* 400 */         if (last == null) {
/* 401 */           last = position;
/*     */           
/*     */           continue;
/*     */         } 
/* 405 */         from.set(last.x, last.y, last.z);
/* 406 */         to.set(position.x, position.y, position.z);
/*     */         
/* 408 */         if (from.equals(to)) {
/* 409 */           last = position;
/*     */           
/*     */           continue;
/*     */         } 
/* 413 */         int index = (int)Math.floor(last.w);
/* 414 */         double minPartial = last.w - index;
/* 415 */         double partialLength = last.w - position.w;
/*     */         
/* 417 */         float fromRadius = this.startRadius + (this.endRadius - this.startRadius) * (float)(currentDistance / totalDistance);
/* 418 */         currentDistance += from.distance((Vector3dc)to);
/* 419 */         float toRadius = this.startRadius + (this.endRadius - this.startRadius) * (float)(currentDistance / totalDistance);
/*     */         
/* 421 */         Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*     */               float partial = (float)(minPartial + partialLength * f);
/*     */               
/*     */               partial = this.easings[index].apply(partial);
/*     */               
/*     */               class_2680 fromState = this.blocks[index];
/*     */               
/*     */               class_2680 toState = this.blocks[index + 1];
/*     */               
/*     */               float realRadius = fromRadius + (toRadius - fromRadius) * f;
/*     */               
/*     */               float realRadiusSquared = realRadius * realRadius + realRadius;
/*     */               
/*     */               int bigRadius = (int)realRadius + 1;
/*     */               
/*     */               int bigRadiusSquared = bigRadius * bigRadius + bigRadius;
/*     */               
/*     */               double targetX = from.x * (1.0F - f) + to.x * f;
/*     */               
/*     */               double targetY = from.y * (1.0F - f) + to.y * f;
/*     */               double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */               for (int xo = -bigRadius; xo <= bigRadius; xo++) {
/*     */                 for (int yo = -bigRadius; yo <= bigRadius; yo++) {
/*     */                   for (int zo = -bigRadius; zo <= bigRadius; zo++) {
/*     */                     if (xo == 0 && yo == 0 && zo == 0) {
/*     */                       if (destinationMask.test(maskContext.reset(), x, y, z)) {
/*     */                         if (this.whiteNoise.evaluate(x, y, z) > partial) {
/*     */                           chunkedBlockRegion.addBlockWithoutDirty(x, y, z, fromState);
/*     */                         } else {
/*     */                           chunkedBlockRegion.addBlockWithoutDirty(x, y, z, toState);
/*     */                         } 
/*     */                       }
/*     */                     } else if (xo * xo + yo * yo + zo * zo <= bigRadiusSquared) {
/*     */                       double dx = ((x + xo) + 0.5F) - targetX;
/*     */                       double dy = ((y + yo) + 0.5F) - targetY;
/*     */                       double dz = ((z + zo) + 0.5F) - targetZ;
/*     */                       double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */                       if (realDistanceSq <= realRadiusSquared && destinationMask.test(maskContext.reset(), x + xo, y + yo, z + zo) && this.closestMap.min(x + xo, y + yo, z + zo, (float)realDistanceSq)) {
/*     */                         if (this.whiteNoise.evaluate((x + xo), (y + yo), (z + zo)) > partial) {
/*     */                           chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, fromState);
/*     */                         } else {
/*     */                           chunkedBlockRegion.addBlockWithoutDirty(x + xo, y + yo, z + zo, toState);
/*     */                         } 
/*     */                       }
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             });
/* 470 */         last = position; }
/*     */     
/*     */     } }
/*     */   public static final class FlatConstantRadiusConstantBlock extends Record implements PathRasterizer { private final FloatUnaryOperator[] easings; private final float[] nodeAngles; private final float[] lineAngles; private final float distance; private final int depth; private final class_2680 constantBlock;
/*     */     
/* 475 */     public FlatConstantRadiusConstantBlock(FloatUnaryOperator[] easings, float[] nodeAngles, float[] lineAngles, float distance, int depth, class_2680 constantBlock) { this.easings = easings; this.nodeAngles = nodeAngles; this.lineAngles = lineAngles; this.distance = distance; this.depth = depth; this.constantBlock = constantBlock; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusConstantBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #475	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusConstantBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusConstantBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #475	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusConstantBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusConstantBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #475	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusConstantBlock;
/* 475 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] nodeAngles() { return this.nodeAngles; } public float[] lineAngles() { return this.lineAngles; } public float distance() { return this.distance; } public int depth() { return this.depth; } public class_2680 constantBlock() { return this.constantBlock; }
/*     */ 
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 480 */       Vector3d leftBuffer = new Vector3d();
/* 481 */       Vector3d rightBuffer = new Vector3d();
/*     */       
/* 483 */       float divisions = (float)Math.ceil(from.distance((Vector3dc)to)) * 32.0F;
/*     */       
/* 485 */       for (int i = 0; i <= (int)divisions; i++) {
/* 486 */         float angleLeft, angleRight, f = i / divisions;
/*     */         
/* 488 */         float partial = minPartial + partialLength * f;
/* 489 */         partial = this.easings[index].apply(partial);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 494 */         if (partial < 0.5D) {
/* 495 */           angleLeft = this.nodeAngles[index];
/* 496 */           angleRight = this.lineAngles[index];
/* 497 */           partial *= 2.0F;
/*     */         } else {
/* 499 */           angleLeft = this.lineAngles[index];
/* 500 */           angleRight = this.nodeAngles[index + 1];
/* 501 */           partial = (partial - 0.5F) * 2.0F;
/*     */         } 
/*     */         
/* 504 */         float delta = angleRight - angleLeft;
/* 505 */         delta = (float)(delta % 6.283185307179586D);
/* 506 */         if (delta < -3.141592653589793D) {
/* 507 */           delta = (float)(delta + 6.283185307179586D);
/*     */         }
/* 509 */         if (delta > Math.PI) {
/* 510 */           delta = (float)(delta - 6.283185307179586D);
/*     */         }
/* 512 */         float realAngle = angleLeft + delta * partial + 1.5707964F;
/*     */         
/* 514 */         double targetX = from.x * (1.0F - f) + to.x * f;
/* 515 */         double targetY = from.y * (1.0F - f) + to.y * f;
/* 516 */         double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */         
/* 518 */         float sideX = (float)Math.sin(realAngle) * this.distance;
/* 519 */         float sideZ = (float)Math.cos(realAngle) * this.distance;
/*     */         
/* 521 */         leftBuffer.set(targetX - sideX, targetY, targetZ - sideZ);
/* 522 */         rightBuffer.set(targetX + sideX, targetY, targetZ + sideZ);
/* 523 */         Rasterization3D.dda(leftBuffer, rightBuffer, (x1, y1, z1) -> {
/*     */               for (int d = 0; d <= this.depth; d++) {
/*     */                 if (destinationMask.test(maskContext.reset(), x1, y1 - d, z1))
/*     */                   chunkedBlockRegion.addBlockWithoutDirty(x1, y1 - d, z1, this.constantBlock); 
/*     */               } 
/*     */             });
/*     */       } 
/*     */     } }
/*     */   public static final class FlatDynamicRadiusConstantBlock extends Record implements PathRasterizer { private final FloatUnaryOperator[] easings; private final float[] nodeAngles; private final float[] lineAngles; private final float[] radii; private final int depth;
/*     */     private final class_2680 constantBlock;
/*     */     
/* 534 */     public FlatDynamicRadiusConstantBlock(FloatUnaryOperator[] easings, float[] nodeAngles, float[] lineAngles, float[] radii, int depth, class_2680 constantBlock) { this.easings = easings; this.nodeAngles = nodeAngles; this.lineAngles = lineAngles; this.radii = radii; this.depth = depth; this.constantBlock = constantBlock; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #534	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #534	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #534	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusConstantBlock;
/* 534 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] nodeAngles() { return this.nodeAngles; } public float[] lineAngles() { return this.lineAngles; } public float[] radii() { return this.radii; } public int depth() { return this.depth; } public class_2680 constantBlock() { return this.constantBlock; }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 540 */       Vector3d leftBuffer = new Vector3d();
/* 541 */       Vector3d rightBuffer = new Vector3d();
/*     */       
/* 543 */       float divisions = (float)Math.ceil(from.distance((Vector3dc)to)) * 32.0F;
/*     */       
/* 545 */       for (int i = 0; i <= (int)divisions; i++) {
/* 546 */         float angleLeft, angleRight, f = i / divisions;
/*     */         
/* 548 */         float partial = minPartial + partialLength * f;
/* 549 */         partial = this.easings[index].apply(partial);
/* 550 */         float realRadius = this.radii[index] * (1.0F - partial) + this.radii[index + 1] * partial;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 555 */         if (partial < 0.5D) {
/* 556 */           angleLeft = this.nodeAngles[index];
/* 557 */           angleRight = this.lineAngles[index];
/* 558 */           partial *= 2.0F;
/*     */         } else {
/* 560 */           angleLeft = this.lineAngles[index];
/* 561 */           angleRight = this.nodeAngles[index + 1];
/* 562 */           partial = (partial - 0.5F) * 2.0F;
/*     */         } 
/*     */         
/* 565 */         float delta = angleRight - angleLeft;
/* 566 */         delta = (float)(delta % 6.283185307179586D);
/* 567 */         if (delta < -3.141592653589793D) {
/* 568 */           delta = (float)(delta + 6.283185307179586D);
/*     */         }
/* 570 */         if (delta > Math.PI) {
/* 571 */           delta = (float)(delta - 6.283185307179586D);
/*     */         }
/* 573 */         float realAngle = angleLeft + delta * partial + 1.5707964F;
/*     */         
/* 575 */         double targetX = from.x * (1.0F - f) + to.x * f;
/* 576 */         double targetY = from.y * (1.0F - f) + to.y * f;
/* 577 */         double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */         
/* 579 */         float sideX = (float)Math.sin(realAngle) * realRadius;
/* 580 */         float sideZ = (float)Math.cos(realAngle) * realRadius;
/*     */         
/* 582 */         leftBuffer.set(targetX - sideX, targetY, targetZ - sideZ);
/* 583 */         rightBuffer.set(targetX + sideX, targetY, targetZ + sideZ);
/* 584 */         Rasterization3D.dda(leftBuffer, rightBuffer, (x1, y1, z1) -> {
/*     */               for (int d = 0; d <= this.depth; d++) {
/*     */                 if (destinationMask.test(maskContext.reset(), x1, y1 - d, z1))
/*     */                   chunkedBlockRegion.addBlockWithoutDirty(x1, y1 - d, z1, this.constantBlock); 
/*     */               } 
/*     */             });
/*     */       } 
/*     */     } }
/*     */   public static final class FlatConstantRadiusDynamicBlock extends Record implements PathRasterizer { private final FloatUnaryOperator[] easings; private final float[] nodeAngles; private final float[] lineAngles; private final float distance; private final int depth; private final class_2680[] blocks; private final WhiteNoise whiteNoise;
/*     */     private final Position2FloatMap closestMap;
/*     */     
/* 595 */     public FlatConstantRadiusDynamicBlock(FloatUnaryOperator[] easings, float[] nodeAngles, float[] lineAngles, float distance, int depth, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) { this.easings = easings; this.nodeAngles = nodeAngles; this.lineAngles = lineAngles; this.distance = distance; this.depth = depth; this.blocks = blocks; this.whiteNoise = whiteNoise; this.closestMap = closestMap; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusDynamicBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #595	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusDynamicBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusDynamicBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #595	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusDynamicBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusDynamicBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #595	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatConstantRadiusDynamicBlock;
/* 595 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] nodeAngles() { return this.nodeAngles; } public float[] lineAngles() { return this.lineAngles; } public float distance() { return this.distance; } public int depth() { return this.depth; } public class_2680[] blocks() { return this.blocks; } public WhiteNoise whiteNoise() { return this.whiteNoise; } public Position2FloatMap closestMap() { return this.closestMap; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 602 */       Vector3d leftBuffer = new Vector3d();
/* 603 */       Vector3d rightBuffer = new Vector3d();
/*     */       
/* 605 */       float divisions = (float)Math.ceil(from.distance((Vector3dc)to)) * 32.0F;
/*     */       
/* 607 */       class_2680 fromState = this.blocks[index];
/* 608 */       class_2680 toState = this.blocks[index + 1];
/*     */       
/* 610 */       for (int i = 0; i <= (int)divisions; i++) {
/* 611 */         float angleLeft, angleRight, newPartial, f = i / divisions;
/*     */         
/* 613 */         float partial = this.easings[index].apply(minPartial + partialLength * f);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 619 */         if (partial < 0.5D) {
/* 620 */           angleLeft = this.nodeAngles[index];
/* 621 */           angleRight = this.lineAngles[index];
/* 622 */           newPartial = partial * 2.0F;
/*     */         } else {
/* 624 */           angleLeft = this.lineAngles[index];
/* 625 */           angleRight = this.nodeAngles[index + 1];
/* 626 */           newPartial = (partial - 0.5F) * 2.0F;
/*     */         } 
/*     */         
/* 629 */         float delta = angleRight - angleLeft;
/* 630 */         delta = (float)(delta % 6.283185307179586D);
/* 631 */         if (delta < -3.141592653589793D) {
/* 632 */           delta = (float)(delta + 6.283185307179586D);
/*     */         }
/* 634 */         if (delta > Math.PI) {
/* 635 */           delta = (float)(delta - 6.283185307179586D);
/*     */         }
/* 637 */         float realAngle = angleLeft + delta * newPartial + 1.5707964F;
/*     */         
/* 639 */         double targetX = from.x * (1.0F - f) + to.x * f;
/* 640 */         double targetY = from.y * (1.0F - f) + to.y * f;
/* 641 */         double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */         
/* 643 */         float sideX = (float)Math.sin(realAngle) * this.distance;
/* 644 */         float sideZ = (float)Math.cos(realAngle) * this.distance;
/*     */         
/* 646 */         leftBuffer.set(targetX - sideX, targetY, targetZ - sideZ);
/* 647 */         rightBuffer.set(targetX + sideX, targetY, targetZ + sideZ);
/* 648 */         Rasterization3D.dda(leftBuffer, rightBuffer, (x1, y1, z1) -> {
/*     */               for (int d = 0; d <= this.depth; d++) {
/*     */                 if (destinationMask.test(maskContext.reset(), x1, y1 - d, z1)) {
/*     */                   double dx = x1 + 0.5D - targetX;
/*     */                   double dy = (y1 - d) + 0.5D - targetY;
/*     */                   double dz = z1 + 0.5D - targetZ;
/*     */                   double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */                   if (this.closestMap.min(x1, y1 - d, z1, (float)realDistanceSq))
/*     */                     if (this.whiteNoise.evaluate(x1, (y1 - d), z1) > partial) {
/*     */                       chunkedBlockRegion.addBlockWithoutDirty(x1, y1 - d, z1, fromState);
/*     */                     } else {
/*     */                       chunkedBlockRegion.addBlockWithoutDirty(x1, y1 - d, z1, toState);
/*     */                     }  
/*     */                 } 
/*     */               } 
/*     */             });
/*     */       } 
/*     */     } }
/*     */   public static final class FlatDynamicRadiusDynamicBlock extends Record implements PathRasterizer { private final FloatUnaryOperator[] easings; private final float[] nodeAngles; private final float[] lineAngles; private final float[] radii; private final int depth; private final class_2680[] blocks;
/*     */     private final WhiteNoise whiteNoise;
/*     */     private final Position2FloatMap closestMap;
/*     */     
/* 670 */     public FlatDynamicRadiusDynamicBlock(FloatUnaryOperator[] easings, float[] nodeAngles, float[] lineAngles, float[] radii, int depth, class_2680[] blocks, WhiteNoise whiteNoise, Position2FloatMap closestMap) { this.easings = easings; this.nodeAngles = nodeAngles; this.lineAngles = lineAngles; this.radii = radii; this.depth = depth; this.blocks = blocks; this.whiteNoise = whiteNoise; this.closestMap = closestMap; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusDynamicBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #670	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusDynamicBlock; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusDynamicBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #670	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusDynamicBlock; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusDynamicBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #670	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$FlatDynamicRadiusDynamicBlock;
/* 670 */       //   0	8	1	o	Ljava/lang/Object; } public FloatUnaryOperator[] easings() { return this.easings; } public float[] nodeAngles() { return this.nodeAngles; } public float[] lineAngles() { return this.lineAngles; } public float[] radii() { return this.radii; } public int depth() { return this.depth; } public class_2680[] blocks() { return this.blocks; } public WhiteNoise whiteNoise() { return this.whiteNoise; } public Position2FloatMap closestMap() { return this.closestMap; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 677 */       Vector3d leftBuffer = new Vector3d();
/* 678 */       Vector3d rightBuffer = new Vector3d();
/*     */       
/* 680 */       float divisions = (float)Math.ceil(from.distance((Vector3dc)to)) * 32.0F;
/*     */       
/* 682 */       class_2680 fromState = this.blocks[index];
/* 683 */       class_2680 toState = this.blocks[index + 1];
/*     */       
/* 685 */       for (int i = 0; i <= (int)divisions; i++) {
/* 686 */         float angleLeft, angleRight, newPartial, f = i / divisions;
/*     */         
/* 688 */         float partial = this.easings[index].apply(minPartial + partialLength * f);
/* 689 */         float realRadius = this.radii[index] * (1.0F - partial) + this.radii[index + 1] * partial;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 695 */         if (partial < 0.5D) {
/* 696 */           angleLeft = this.nodeAngles[index];
/* 697 */           angleRight = this.lineAngles[index];
/* 698 */           newPartial = partial * 2.0F;
/*     */         } else {
/* 700 */           angleLeft = this.lineAngles[index];
/* 701 */           angleRight = this.nodeAngles[index + 1];
/* 702 */           newPartial = (partial - 0.5F) * 2.0F;
/*     */         } 
/*     */         
/* 705 */         float delta = angleRight - angleLeft;
/* 706 */         delta = (float)(delta % 6.283185307179586D);
/* 707 */         if (delta < -3.141592653589793D) {
/* 708 */           delta = (float)(delta + 6.283185307179586D);
/*     */         }
/* 710 */         if (delta > Math.PI) {
/* 711 */           delta = (float)(delta - 6.283185307179586D);
/*     */         }
/* 713 */         float realAngle = angleLeft + delta * newPartial + 1.5707964F;
/*     */         
/* 715 */         double targetX = from.x * (1.0F - f) + to.x * f;
/* 716 */         double targetY = from.y * (1.0F - f) + to.y * f;
/* 717 */         double targetZ = from.z * (1.0F - f) + to.z * f;
/*     */         
/* 719 */         float sideX = (float)Math.sin(realAngle) * realRadius;
/* 720 */         float sideZ = (float)Math.cos(realAngle) * realRadius;
/*     */         
/* 722 */         leftBuffer.set(targetX - sideX, targetY, targetZ - sideZ);
/* 723 */         rightBuffer.set(targetX + sideX, targetY, targetZ + sideZ);
/* 724 */         Rasterization3D.dda(leftBuffer, rightBuffer, (x1, y1, z1) -> {
/*     */               for (int d = 0; d <= this.depth; d++) {
/*     */                 if (destinationMask.test(maskContext.reset(), x1, y1 - d, z1)) {
/*     */                   double dx = x1 + 0.5D - targetX;
/*     */                   double dy = (y1 - d) + 0.5D - targetY;
/*     */                   double dz = z1 + 0.5D - targetZ;
/*     */                   double realDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */                   if (this.closestMap.min(x1, y1 - d, z1, (float)realDistanceSq))
/*     */                     if (this.whiteNoise.evaluate(x1, (y1 - d), z1) > partial) {
/*     */                       chunkedBlockRegion.addBlockWithoutDirty(x1, y1 - d, z1, fromState);
/*     */                     } else {
/*     */                       chunkedBlockRegion.addBlockWithoutDirty(x1, y1 - d, z1, toState);
/*     */                     }  
/*     */                 } 
/*     */               } 
/*     */             });
/*     */       } 
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */