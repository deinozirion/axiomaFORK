/*    */ package com.moulberry.axiom.editor.windows.operations;
/*    */ 
/*    */ final class BiomeWithIndex
/*    */   extends Record
/*    */ {
/*    */   private final String prettyName;
/*    */   private final int index;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #22	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #22	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #22	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   private BiomeWithIndex(String prettyName, int index) {
/* 22 */     this.prettyName = prettyName; this.index = index; } public String prettyName() { return this.prettyName; } public int index() { return this.index; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\SetBiomeWindow$BiomeWithIndex.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */