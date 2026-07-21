/*    */ package com.moulberry.axiom.tools.path;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import com.moulberry.axiom.noise.WhiteNoise;
/*    */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*    */ import net.minecraft.class_2680;
/*    */ import org.joml.Vector3d;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ZeroRadiusDynamicBlock
/*    */   extends Record
/*    */   implements PathRasterizer
/*    */ {
/*    */   private final FloatUnaryOperator[] easings;
/*    */   private final class_2680[] blocks;
/*    */   private final WhiteNoise whiteNoise;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #60	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #60	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #60	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusDynamicBlock;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ZeroRadiusDynamicBlock(FloatUnaryOperator[] easings, class_2680[] blocks, WhiteNoise whiteNoise) {
/* 60 */     this.easings = easings; this.blocks = blocks; this.whiteNoise = whiteNoise; } public FloatUnaryOperator[] easings() { return this.easings; } public class_2680[] blocks() { return this.blocks; } public WhiteNoise whiteNoise() { return this.whiteNoise; }
/*    */ 
/*    */   
/*    */   public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 64 */     Rasterization3D.ddaPartial(from, to, (x, y, z, f) -> {
/*    */           if (!destinationMask.test(maskContext.reset(), x, y, z))
/*    */             return; 
/*    */           float partial = minPartial + partialLength * f;
/*    */           partial = this.easings[index].apply(partial);
/*    */           if (this.whiteNoise.evaluate(x, y, z) > partial) {
/*    */             chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.blocks[index]);
/*    */           } else {
/*    */             chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.blocks[index + 1]);
/*    */           } 
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer$ZeroRadiusDynamicBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */