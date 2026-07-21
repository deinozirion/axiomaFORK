/*    */ package com.moulberry.axiom.editor.windows;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.tutorial.Tutorial;
/*    */ import com.moulberry.axiom.editor.tutorial.TutorialManager;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.tools.Tool;
/*    */ import com.moulberry.axiom.tools.ToolManager;
/*    */ import imgui.ImGui;
/*    */ import imgui.ImGuiViewport;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ToolOptionsWindow
/*    */ {
/*    */   public static void render() {
/* 17 */     boolean showTutorial = (TutorialManager.getCurrentStageLinkedWindow() == EditorWindowType.TOOL_OPTIONS);
/* 18 */     if (!EditorWindowType.TOOL_OPTIONS.isOpen() && !showTutorial)
/*    */       return; 
/* 20 */     ImGuiViewport viewport = ImGui.getMainViewport();
/* 21 */     ImGui.setNextWindowSize(200.0F, viewport.getSizeY() / 3.0F, 4);
/* 22 */     ImGui.setNextWindowPos(viewport.getPosX() + 20.0F, viewport.getPosY() + viewport.getSizeY() * 5.0F / 9.0F, 4);
/*    */     
/* 24 */     if (EditorWindowType.TOOL_OPTIONS.begin("###Tool Options", true)) {
/* 25 */       ImGui.setScrollX(0.0F);
/*    */       
/* 27 */       if (ToolManager.isToolActive()) {
/* 28 */         Tool tool = ToolManager.getCurrentTool();
/* 29 */         Tutorial tutorial = tool.getTutorial();
/* 30 */         if (tutorial != null) tutorial.initiateIfNotCompleted();
/*    */         
/* 32 */         ImGui.pushID(ToolManager.getCurrentToolIndex());
/* 33 */         tool.displayImguiOptions();
/* 34 */         ImGui.popID();
/*    */       } else {
/* 36 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.tool_options.no_active_tool"));
/*    */       } 
/*    */       
/* 39 */       if (showTutorial) {
/* 40 */         TutorialManager.getCurrentStage().render(ImGui.getWindowPos(), ImGui.getWindowSize());
/*    */       }
/* 42 */     } else if (showTutorial) {
/* 43 */       TutorialManager.nextTutorialStage();
/*    */     } 
/* 45 */     EditorWindowType.TOOL_OPTIONS.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\ToolOptionsWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */