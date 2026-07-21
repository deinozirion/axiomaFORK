/*    */ package com.moulberry.axiom.editor.windows.selection;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.operations.ExpandSelection;
/*    */ import imgui.ImGui;
/*    */ 
/*    */ public class ShrinkSelectionWindow
/*    */ {
/* 12 */   private static final int[] shrinkAmount = new int[] { 2 };
/*    */   
/*    */   public static void render() {
/* 15 */     if (!EditorWindowType.SHRINK_SELECTION.isOpen())
/*    */       return; 
/* 17 */     if (EditorWindowType.SHRINK_SELECTION.begin("###ShrinkSelection", true)) {
/* 18 */       boolean docked = ImGui.isWindowDocked();
/*    */       
/* 20 */       if (!docked) ImGui.text(AxiomI18n.get("axiom.editorui.window.shrink_selection.shrink_selection_by")); 
/* 21 */       ImGuiHelper.inputInt("##ShrinkAmount", shrinkAmount);
/*    */       
/* 23 */       if (!docked && ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/* 24 */         EditorWindowType.SHRINK_SELECTION.setOpen(false);
/*    */       }
/* 26 */       ImGui.sameLine();
/*    */       
/* 28 */       int i = Selection.getSelectionBuffer().isEmpty() | ((shrinkAmount[0] == 0) ? 1 : 0);
/*    */       
/* 30 */       if (i != 0) ImGui.beginDisabled();
/*    */ 
/*    */ 
/*    */       
/* 34 */       String shrinkText = (shrinkAmount[0] < 0) ? AxiomI18n.get("axiom.editorui.window.expand_selection.do_expand") : AxiomI18n.get("axiom.editorui.window.shrink_selection.do_shrink");
/* 35 */       if (ImGui.button(shrinkText + "###ShrinkButton")) {
/* 36 */         ExpandSelection.shrink(shrinkAmount[0]);
/*    */       }
/* 38 */       if (i != 0) ImGui.endDisabled(); 
/*    */     } 
/* 40 */     EditorWindowType.SHRINK_SELECTION.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\selection\ShrinkSelectionWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */