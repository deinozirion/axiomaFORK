/*    */ package com.moulberry.axiom.operations;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class InformationEntry
/*    */   extends Record
/*    */ {
/*    */   private final CustomBlock block;
/*    */   private final int count;
/*    */   
/*    */   public InformationEntry(CustomBlock block, int count) {
/* 18 */     this.block = block; this.count = count; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry;
/* 18 */     //   0	8	1	o	Ljava/lang/Object; } public CustomBlock block() { return this.block; } public int count() { return this.count; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\AnalyzeBlocksOperation$InformationEntry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */