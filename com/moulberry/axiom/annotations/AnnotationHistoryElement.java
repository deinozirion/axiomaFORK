/*    */ package com.moulberry.axiom.annotations;
/*    */ public final class AnnotationHistoryElement extends Record { private final List<AnnotationUpdateAction> undo; private final List<AnnotationUpdateAction> redo;
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/annotations/AnnotationHistoryElement;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationHistoryElement;
/*    */   }
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/annotations/AnnotationHistoryElement;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/annotations/AnnotationHistoryElement;
/*    */   }
/*    */   
/* 10 */   public AnnotationHistoryElement(List<AnnotationUpdateAction> undo, List<AnnotationUpdateAction> redo) { this.undo = undo; this.redo = redo; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/annotations/AnnotationHistoryElement;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #10	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/annotations/AnnotationHistoryElement;
/* 10 */     //   0	8	1	o	Ljava/lang/Object; } public List<AnnotationUpdateAction> undo() { return this.undo; } public List<AnnotationUpdateAction> redo() { return this.redo; }
/*    */   
/*    */   public AnnotationHistoryElement(AnnotationUpdateAction undo, AnnotationUpdateAction redo) {
/* 13 */     this(List.of(undo), List.of(redo));
/*    */   }
/*    */   
/*    */   public AnnotationUpdateAction singleUndo() {
/* 17 */     if (this.undo.size() == 1) {
/* 18 */       return this.undo.get(0);
/*    */     }
/* 20 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public AnnotationUpdateAction singleRedo() {
/* 25 */     if (this.redo.size() == 1) {
/* 26 */       return this.redo.get(0);
/*    */     }
/* 28 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public static AnnotationHistoryElement makeDeleteAnnotation(UUID uuid, AnnotationData annotation) {
/* 33 */     return new AnnotationHistoryElement(
/* 34 */         List.of(new AnnotationUpdateAction.CreateAnnotation(uuid, annotation)), 
/* 35 */         List.of(new AnnotationUpdateAction.DeleteAnnotation(uuid)));
/*    */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\annotations\AnnotationHistoryElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */