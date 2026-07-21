/*    */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*    */ 
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ 
/*    */ public class NotMaskWidget
/*    */   extends MaskWidgetWithChildren {
/*    */   public NotMaskWidget() {
/*  8 */     super(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_not"), 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public MaskWidget copy() {
/* 13 */     NotMaskWidget widget = new NotMaskWidget();
/* 14 */     for (MaskWidget child : this.children) {
/* 15 */       widget.addChild(-1, child.copy());
/*    */     }
/* 17 */     return widget;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\NotMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */