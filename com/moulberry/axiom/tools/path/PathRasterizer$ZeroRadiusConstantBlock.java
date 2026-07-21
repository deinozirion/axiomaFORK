/*    */ package com.moulberry.axiom.tools.path;
/*    */ 
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ZeroRadiusConstantBlock
/*    */   extends Record
/*    */   implements PathRasterizer
/*    */ {
/*    */   private final class_2680 constantBlock;
/*    */   
/*    */   public ZeroRadiusConstantBlock(class_2680 constantBlock) {
/* 49 */     this.constantBlock = constantBlock; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #49	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 49 */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock; } public class_2680 constantBlock() { return this.constantBlock; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #49	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock; } public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #49	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/tools/path/PathRasterizer$ZeroRadiusConstantBlock;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   } public void rasterize(ChunkedBlockRegion chunkedBlockRegion, MaskElement destinationMask, MaskContext maskContext, Vector3d from, Vector3d to, int index, float minPartial, float partialLength) {
/* 53 */     Rasterization3D.dda(from, to, (x, y, z) -> {
/*    */           if (!destinationMask.test(maskContext.reset(), x, y, z))
/*    */             return; 
/*    */           chunkedBlockRegion.addBlockWithoutDirty(x, y, z, this.constantBlock);
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathRasterizer$ZeroRadiusConstantBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */