/*    */ package com.moulberry.axiom.editor;
/*    */ import com.moulberry.axiom.utils.BlockWithFloat;
/*    */ 
/*    */ public class DragDropPayloads {
/*    */   public static final class PaletteBlock extends Record { private final CustomBlockState state;
/*    */     private final EditorPalette paletteFrom;
/*    */     private final int indexFrom;
/*    */     
/*  9 */     public PaletteBlock(CustomBlockState state, EditorPalette paletteFrom, int indexFrom) { this.state = state; this.paletteFrom = paletteFrom; this.indexFrom = indexFrom; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/DragDropPayloads$PaletteBlock;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #9	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*  9 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$PaletteBlock; } public CustomBlockState state() { return this.state; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/DragDropPayloads$PaletteBlock;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #9	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$PaletteBlock; } public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/DragDropPayloads$PaletteBlock;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #9	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$PaletteBlock;
/*  9 */       //   0	8	1	o	Ljava/lang/Object; } public EditorPalette paletteFrom() { return this.paletteFrom; } public int indexFrom() { return this.indexFrom; }
/*    */      } public static final class NoisePainterBlock extends Record { private final int index; private final BlockWithFloat block;
/* 11 */     public NoisePainterBlock(int index, BlockWithFloat block) { this.index = index; this.block = block; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #11	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #11	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock; } public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #11	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lcom/moulberry/axiom/editor/DragDropPayloads$NoisePainterBlock;
/* 11 */       //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; } public BlockWithFloat block() { return this.block; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\DragDropPayloads.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */