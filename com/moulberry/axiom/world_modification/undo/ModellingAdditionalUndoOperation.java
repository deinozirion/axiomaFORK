/*    */ package com.moulberry.axiom.world_modification.undo;
/*    */ 
/*    */ 
/*    */ public final class ModellingAdditionalUndoOperation extends Record implements AdditionalUndoOperation {
/*    */   private final List<List<class_2338>> positions;
/*    */   private final int mode;
/*    */   private final int thickness;
/*    */   private final boolean keepExisting;
/*    */   private final boolean extendToGround;
/*    */   
/* 11 */   public ModellingAdditionalUndoOperation(List<List<class_2338>> positions, int mode, int thickness, boolean keepExisting, boolean extendToGround) { this.positions = positions; this.mode = mode; this.thickness = thickness; this.keepExisting = keepExisting; this.extendToGround = extendToGround; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/undo/ModellingAdditionalUndoOperation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 11 */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/ModellingAdditionalUndoOperation; } public List<List<class_2338>> positions() { return this.positions; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/undo/ModellingAdditionalUndoOperation;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/ModellingAdditionalUndoOperation; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/undo/ModellingAdditionalUndoOperation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_modification/undo/ModellingAdditionalUndoOperation;
/* 11 */     //   0	8	1	o	Ljava/lang/Object; } public int mode() { return this.mode; } public int thickness() { return this.thickness; } public boolean keepExisting() { return this.keepExisting; } public boolean extendToGround() { return this.extendToGround; }
/*    */ 
/*    */   
/*    */   public void perform() {
/* 15 */     if (ToolManager.isToolActive()) { Tool tool = ToolManager.getCurrentTool(); if (tool instanceof ModellingTool) { ModellingTool modellingTool = (ModellingTool)tool;
/* 16 */         modellingTool.restore(this.positions, this.mode, this.thickness, this.keepExisting, this.extendToGround); }
/*    */        }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modificatio\\undo\ModellingAdditionalUndoOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */