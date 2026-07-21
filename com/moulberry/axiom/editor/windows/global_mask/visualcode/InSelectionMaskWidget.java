/*    */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*    */ 
/*    */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.utils.BooleanWrapper;
/*    */ import imgui.ImGui;
/*    */ 
/*    */ 
/*    */ public class InSelectionMaskWidget
/*    */   extends MaskWidget
/*    */ {
/*    */   public void doRender(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/* 13 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_inselection"));
/* 14 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 15 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/* 16 */       ToolMaskWindow.setDragDroppingWidget(this);
/* 17 */       ImGui.endDragDropSource();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public MaskWidget copy() {
/* 23 */     return new InSelectionMaskWidget();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\InSelectionMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */