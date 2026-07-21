/*    */ package com.moulberry.axiom.editor.windows.global_mask;
/*    */ 
/*    */ import com.moulberry.axiom.editor.windows.global_mask.visualcode.MaskWidget;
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
/*    */ final class FloatingWidget
/*    */   extends Record
/*    */ {
/*    */   private final float x;
/*    */   private final float y;
/*    */   private final MaskWidget widget;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/ToolMaskWindow$FloatingWidget;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   private FloatingWidget(float x, float y, MaskWidget widget) {
/* 35 */     this.x = x; this.y = y; this.widget = widget; } public float x() { return this.x; } public float y() { return this.y; } public MaskWidget widget() { return this.widget; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\ToolMaskWindow$FloatingWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */