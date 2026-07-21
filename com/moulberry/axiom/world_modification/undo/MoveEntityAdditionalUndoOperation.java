/*    */ package com.moulberry.axiom.world_modification.undo;
/*    */ public final class MoveEntityAdditionalUndoOperation extends Record implements AdditionalUndoOperation { private final List<UUIDAndPosition> entitiesToMove;
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation;
/*    */   }
/*    */   
/* 11 */   public MoveEntityAdditionalUndoOperation(List<UUIDAndPosition> entitiesToMove) { this.entitiesToMove = entitiesToMove; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation;
/* 11 */     //   0	8	1	o	Ljava/lang/Object; } public List<UUIDAndPosition> entitiesToMove() { return this.entitiesToMove; }
/*    */    public static final class UUIDAndPosition extends Record { private final UUID uuid; private final class_243 position; private final float yaw; private final float pitch;
/* 13 */     public UUIDAndPosition(UUID uuid, class_243 position, float yaw, float pitch) { this.uuid = uuid; this.position = position; this.yaw = yaw; this.pitch = pitch; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation$UUIDAndPosition;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #13	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation$UUIDAndPosition; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation$UUIDAndPosition;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #13	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation$UUIDAndPosition; } public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation$UUIDAndPosition;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #13	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lcom/moulberry/axiom/world_modification/undo/MoveEntityAdditionalUndoOperation$UUIDAndPosition;
/* 13 */       //   0	8	1	o	Ljava/lang/Object; } public UUID uuid() { return this.uuid; } public class_243 position() { return this.position; } public float yaw() { return this.yaw; } public float pitch() { return this.pitch; }
/*    */      }
/*    */   
/*    */   public void perform() {
/* 17 */     List<AxiomServerboundManipulateEntity.ManipulateEntry> entries = new ArrayList<>();
/*    */     
/* 19 */     for (UUIDAndPosition uuidAndPosition : entitiesToMove()) {
/* 20 */       entries.add(new AxiomServerboundManipulateEntity.ManipulateEntry(uuidAndPosition.uuid(), 
/* 21 */             Set.of(), uuidAndPosition.position(), uuidAndPosition.yaw(), uuidAndPosition.pitch(), null));
/*    */     }
/*    */     
/* 24 */     (new AxiomServerboundManipulateEntity(entries)).send();
/* 25 */     entitiesToMove().clear();
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modificatio\\undo\MoveEntityAdditionalUndoOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */