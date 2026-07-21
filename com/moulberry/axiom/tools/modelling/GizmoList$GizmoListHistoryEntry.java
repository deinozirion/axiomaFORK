/*    */ package com.moulberry.axiom.tools.modelling;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class GizmoListHistoryEntry
/*    */   extends Record
/*    */ {
/*    */   private final GizmoList.GizmoListHistoryAction undo;
/*    */   private final GizmoList.GizmoListHistoryAction redo;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/tools/modelling/GizmoList$GizmoListHistoryEntry;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public GizmoListHistoryEntry(GizmoList.GizmoListHistoryAction undo, GizmoList.GizmoListHistoryAction redo) {
/* 28 */     this.undo = undo; this.redo = redo; } public GizmoList.GizmoListHistoryAction undo() { return this.undo; } public GizmoList.GizmoListHistoryAction redo() { return this.redo; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\modelling\GizmoList$GizmoListHistoryEntry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */