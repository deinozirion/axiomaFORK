/*    */ package com.moulberry.axiom.world_modification.undo;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.UUID;
/*    */ 
/*    */ public final class DeleteEntityAdditionalUndoOperation extends Record implements AdditionalUndoOperation {
/*    */   private final List<UUID> entitiesToDelete;
/*    */   
/*  9 */   public DeleteEntityAdditionalUndoOperation(List<UUID> entitiesToDelete) { this.entitiesToDelete = entitiesToDelete; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/undo/DeleteEntityAdditionalUndoOperation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*  9 */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/DeleteEntityAdditionalUndoOperation; } public List<UUID> entitiesToDelete() { return this.entitiesToDelete; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/undo/DeleteEntityAdditionalUndoOperation;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/DeleteEntityAdditionalUndoOperation; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/undo/DeleteEntityAdditionalUndoOperation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_modification/undo/DeleteEntityAdditionalUndoOperation;
/*    */     //   0	8	1	o	Ljava/lang/Object; } public void perform() {
/* 12 */     (new AxiomServerboundDeleteEntity(new ArrayList<>(entitiesToDelete()))).send();
/* 13 */     entitiesToDelete().clear();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modificatio\\undo\DeleteEntityAdditionalUndoOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */