/*    */ package com.moulberry.axiom.world_modification.undo;
/*    */ public final class CreatePathAdditionalUndoOperation extends Record implements AdditionalUndoOperation {
/*    */   private final List<class_2338> points;
/*    */   private final List<PointConfig> pointConfigs;
/*    */   private final int curveType;
/*    */   private final boolean looped;
/*    */   private final boolean useStairsAndSlabs;
/*    */   private final int shape;
/*    */   
/* 10 */   public CreatePathAdditionalUndoOperation(List<class_2338> points, List<PointConfig> pointConfigs, int curveType, boolean looped, boolean useStairsAndSlabs, int shape, int radius, int depth, int endRadius, boolean inverted, int slack, boolean keepExisting, boolean extendToGround) { this.points = points; this.pointConfigs = pointConfigs; this.curveType = curveType; this.looped = looped; this.useStairsAndSlabs = useStairsAndSlabs; this.shape = shape; this.radius = radius; this.depth = depth; this.endRadius = endRadius; this.inverted = inverted; this.slack = slack; this.keepExisting = keepExisting; this.extendToGround = extendToGround; } private final int radius; private final int depth; private final int endRadius; private final boolean inverted; private final int slack; private final boolean keepExisting; private final boolean extendToGround; public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/undo/CreatePathAdditionalUndoOperation;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/CreatePathAdditionalUndoOperation; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/undo/CreatePathAdditionalUndoOperation;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/undo/CreatePathAdditionalUndoOperation; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/undo/CreatePathAdditionalUndoOperation;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_modification/undo/CreatePathAdditionalUndoOperation;
/* 10 */     //   0	8	1	o	Ljava/lang/Object; } public List<class_2338> points() { return this.points; } public List<PointConfig> pointConfigs() { return this.pointConfigs; } public int curveType() { return this.curveType; } public boolean looped() { return this.looped; } public boolean useStairsAndSlabs() { return this.useStairsAndSlabs; } public int shape() { return this.shape; } public int radius() { return this.radius; } public int depth() { return this.depth; } public int endRadius() { return this.endRadius; } public boolean inverted() { return this.inverted; } public int slack() { return this.slack; } public boolean keepExisting() { return this.keepExisting; } public boolean extendToGround() { return this.extendToGround; }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void perform() {
/* 16 */     if (ToolManager.isToolActive()) {
/* 17 */       Tool tool = ToolManager.getCurrentTool(); if (tool instanceof PathTool) { PathTool pathTool = (PathTool)tool;
/* 18 */         pathTool.restore(this.points, this.pointConfigs, this.curveType, this.looped, this.useStairsAndSlabs, this.shape, this.radius, this.endRadius, this.depth, this.inverted, this.slack, this.keepExisting, this.extendToGround); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modificatio\\undo\CreatePathAdditionalUndoOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */