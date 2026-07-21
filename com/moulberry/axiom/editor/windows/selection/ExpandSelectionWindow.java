/*    */ package com.moulberry.axiom.editor.windows.selection;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.operations.ExpandSelection;
/*    */ import imgui.ImGui;
/*    */ 
/*    */ public class ExpandSelectionWindow
/*    */ {
/* 12 */   private static final int[] expandAmount = new int[] { 2 };
/*    */   
/*    */   public static void render() {
/* 15 */     if (!EditorWindowType.EXPAND_SELECTION.isOpen())
/*    */       return; 
/* 17 */     if (EditorWindowType.EXPAND_SELECTION.begin("###ExpandSelection", true)) {
/* 18 */       boolean docked = ImGui.isWindowDocked();
/*    */ 
/*    */ 
/*    */       
/* 22 */       if (!docked) ImGui.text(AxiomI18n.get("axiom.editorui.window.expand_selection.expand_selection_by")); 
/* 23 */       ImGuiHelper.inputInt("##ExpandAmount", expandAmount);
/*    */       
/* 25 */       if (!docked && ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/* 26 */         EditorWindowType.EXPAND_SELECTION.setOpen(false);
/*    */       }
/* 28 */       ImGui.sameLine();
/*    */       
/* 30 */       int i = Selection.getSelectionBuffer().isEmpty() | ((expandAmount[0] == 0) ? 1 : 0);
/*    */       
/* 32 */       if (i != 0) ImGui.beginDisabled();
/*    */ 
/*    */       
/* 35 */       String expandText = (expandAmount[0] < 0) ? AxiomI18n.get("axiom.editorui.window.shrink_selection.do_shrink") : AxiomI18n.get("axiom.editorui.window.expand_selection.do_expand");
/* 36 */       if (ImGui.button(expandText + "###ExpandButton")) {
/* 37 */         ExpandSelection.expand(expandAmount[0]);
/*    */       }
/* 39 */       if (i != 0) ImGui.endDisabled(); 
/*    */     } 
/* 41 */     EditorWindowType.EXPAND_SELECTION.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\selection\ExpandSelectionWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */