/*    */ package com.moulberry.axiom.clipboard;
/*    */ 
/*    */ import com.moulberry.axiom.collections.PositionSet;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*    */ import com.moulberry.axiom.world_modification.undo.AdditionalUndoOperation;
/*    */ import net.minecraft.class_2338;
/*    */ 
/*    */ public interface SelectionHistoryElement extends AdditionalUndoOperation {
/*  9 */   public static final Empty EMPTY = new Empty();
/*    */ 
/*    */   
/*    */   void applyToSelection();
/*    */   
/*    */   default void perform() {
/* 15 */     applyToSelection();
/*    */   }
/*    */   
/*    */   public static class Empty
/*    */     implements SelectionHistoryElement {
/*    */     public void applyToSelection() {
/* 21 */       Selection.clearSelectionNoHistory();
/*    */     } }
/*    */   public static final class Set extends Record implements SelectionHistoryElement { private final PositionSet blocks;
/*    */     
/* 25 */     public Set(PositionSet blocks) { this.blocks = blocks; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #25	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 25 */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set; } public PositionSet blocks() { return this.blocks; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #25	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set; }
/*    */     public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #25	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$Set;
/*    */       //   0	8	1	o	Ljava/lang/Object; } public void applyToSelection() {
/* 28 */       Selection.clearSelectionNoHistory();
/* 29 */       Selection.modifyWithHistory(region -> { region.addAll(this.blocks); return region; }false);
/*    */     } }
/*    */ 
/*    */   
/*    */   public static final class AABB extends Record implements SelectionHistoryElement { private final class_2338 min;
/*    */     private final class_2338 max;
/*    */     
/* 36 */     public AABB(class_2338 min, class_2338 max) { this.min = min; this.max = max; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$AABB;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #36	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$AABB; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$AABB;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #36	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$AABB; } public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$AABB;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #36	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lcom/moulberry/axiom/clipboard/SelectionHistoryElement$AABB;
/* 36 */       //   0	8	1	o	Ljava/lang/Object; } public class_2338 min() { return this.min; } public class_2338 max() { return this.max; }
/*    */     
/*    */     public void applyToSelection() {
/* 39 */       Selection.clearSelectionNoHistory();
/* 40 */       Selection.addAABBWithHistory(this.min, this.max, false);
/*    */     } }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\SelectionHistoryElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */