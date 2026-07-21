/*    */ package com.moulberry.axiom.clipboard;
/*    */ 
/*    */ import com.moulberry.axiom.collections.PositionSet;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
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
/*    */ public final class Set
/*    */   extends Record
/*    */   implements SelectionHistoryElement
/*    */ {
/*    */   private final PositionSet blocks;
/*    */   
/*    */   public Set(PositionSet blocks) {
/* 25 */     this.blocks = blocks; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 25 */     //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set; } public PositionSet blocks() { return this.blocks; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #25	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set;
/*    */     //   0	8	1	o	Ljava/lang/Object; } public void applyToSelection() {
/* 28 */     Selection.clearSelectionNoHistory();
/* 29 */     Selection.modifyWithHistory(region -> { region.addAll(this.blocks); return region; }false);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\SelectionHistoryElement$Set.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */