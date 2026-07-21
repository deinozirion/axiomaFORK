/*    */ package com.moulberry.axiom.editor.windows.selection;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.operations.DistortSelection;
/*    */ import imgui.ImGui;
/*    */ 
/*    */ public class DistortSelectionWindow
/*    */ {
/* 12 */   private static final float[] noiseRadius = new float[] { 5.0F };
/* 13 */   private static final float[] stddev = new float[] { 2.0F };
/*    */   
/*    */   public static void render() {
/* 16 */     if (!EditorWindowType.DISTORT_SELECTION.isOpen())
/*    */       return; 
/* 18 */     if (EditorWindowType.DISTORT_SELECTION.begin("###DistortSelection", true)) {
/* 19 */       boolean docked = ImGui.isWindowDocked();
/*    */       
/* 21 */       if (docked) {
/* 22 */         ImGuiHelper.inputFloat(AxiomI18n.get("axiom.editorui.window.distort_selection.noise_radius") + "##NoiseRadius", noiseRadius);
/*    */         
/* 24 */         ImGui.sliderFloat(AxiomI18n.get("axiom.editorui.window.distort_selection.distance") + "##Distance", stddev, 1.0F, 10.0F);
/*    */       } else {
/*    */         
/* 27 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.distort_selection.noise_radius"));
/* 28 */         ImGuiHelper.inputFloat("##NoiseRadius", noiseRadius);
/*    */         
/* 30 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.distort_selection.distance"));
/* 31 */         ImGui.sliderFloat("##Distance", stddev, 1.0F, 10.0F);
/*    */       } 
/*    */       
/* 34 */       if (!docked) {
/* 35 */         if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/* 36 */           EditorWindowType.DISTORT_SELECTION.setOpen(false);
/*    */         }
/* 38 */         ImGui.sameLine();
/*    */       } 
/*    */       
/* 41 */       int i = Selection.getSelectionBuffer().isEmpty() | ((noiseRadius[0] <= 0.0F) ? 1 : 0);
/*    */       
/* 43 */       if (i != 0) ImGui.beginDisabled(); 
/* 44 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.distort_selection.do_distort") + "###DistortButton")) {
/* 45 */         DistortSelection.distort(noiseRadius[0], stddev[0]);
/*    */       }
/* 47 */       if (i != 0) ImGui.endDisabled(); 
/*    */     } 
/* 49 */     EditorWindowType.DISTORT_SELECTION.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\selection\DistortSelectionWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */