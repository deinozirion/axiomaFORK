/*    */ package com.moulberry.axiom.editor.windows.selection;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.operations.DistortSelection;
/*    */ import imgui.ImGui;
/*    */ 
/*    */ public class SmoothSelectionWindow
/*    */ {
/* 11 */   private static final float[] stddev = new float[] { 2.0F };
/* 12 */   private static final float[] threshold = new float[] { 0.5F };
/*    */   
/*    */   public static void render() {
/* 15 */     if (!EditorWindowType.SMOOTH_SELECTION.isOpen())
/*    */       return; 
/* 17 */     if (EditorWindowType.SMOOTH_SELECTION.begin("###SmoothSelection", true)) {
/* 18 */       boolean docked = ImGui.isWindowDocked();
/*    */       
/* 20 */       if (docked) {
/* 21 */         ImGui.sliderFloat(AxiomI18n.get("axiom.editorui.window.smooth_selection.stddev") + "##StdDev", stddev, 1.0F, 10.0F);
/*    */         
/* 23 */         ImGui.sliderFloat(AxiomI18n.get("axiom.editorui.window.smooth_selection.threshold") + "##Threshold", threshold, 0.0F, 1.0F);
/*    */       } else {
/*    */         
/* 26 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.smooth_selection.stddev"));
/* 27 */         ImGui.sliderFloat("##StdDev", stddev, 1.0F, 10.0F);
/*    */         
/* 29 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.smooth_selection.threshold"));
/* 30 */         ImGui.sliderFloat("##Threshold", threshold, 0.0F, 1.0F);
/*    */       } 
/*    */       
/* 33 */       if (!docked) {
/* 34 */         if (!ImGui.isWindowDocked() && ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/* 35 */           EditorWindowType.SMOOTH_SELECTION.setOpen(false);
/*    */         }
/* 37 */         ImGui.sameLine();
/*    */       } 
/*    */ 
/*    */ 
/*    */       
/* 42 */       boolean disable = Selection.getSelectionBuffer().isEmpty();
/*    */       
/* 44 */       if (disable) ImGui.beginDisabled(); 
/* 45 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.smooth_selection.do_smooth") + "###SmoothButton"))
/*    */       {
/* 47 */         DistortSelection.smooth(stddev[0], threshold[0]);
/*    */       }
/* 49 */       if (disable) ImGui.endDisabled(); 
/*    */     } 
/* 51 */     EditorWindowType.SMOOTH_SELECTION.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\selection\SmoothSelectionWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */