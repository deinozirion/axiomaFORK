/*    */ package com.moulberry.axiom.editor;public final class NoisePainterBlock extends Record { private final int index; private final BlockWithFloat block;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;
/*    */   }
/*    */   
/* 11 */   public NoisePainterBlock(int index, BlockWithFloat block) { this.index = index; this.block = block; } public int index() { return this.index; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;
/* 11 */     //   0	8	1	o	Ljava/lang/Object; } public BlockWithFloat block() { return this.block; }
/*    */    }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\DragDropPayloads$NoisePainterBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */