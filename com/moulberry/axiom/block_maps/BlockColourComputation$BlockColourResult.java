/*    */ package com.moulberry.axiom.block_maps;
/*    */ 
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ public final class BlockColourResult extends Record {
/*    */   private final class_2680 blockState;
/*    */   private final double l;
/*    */   private final double a;
/*    */   private final double b;
/*    */   private final int numTextures;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/block_maps/BlockColourComputation$BlockColourResult;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockColourResult(class_2680 blockState, double l, double a, double b, int numTextures) {
/* 25 */     this.blockState = blockState; this.l = l; this.a = a; this.b = b; this.numTextures = numTextures; } public class_2680 blockState() { return this.blockState; } public double l() { return this.l; } public double a() { return this.a; } public double b() { return this.b; } public int numTextures() { return this.numTextures; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\BlockColourComputation$BlockColourResult.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */