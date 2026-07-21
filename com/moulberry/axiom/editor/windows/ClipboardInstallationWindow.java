/*    */ package com.moulberry.axiom.editor.windows;
/*    */ 
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.editor.clipboard_installation.ClipboardInstallationTask;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import imgui.ImGui;
/*    */ import imgui.ImVec2;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ClipboardInstallationWindow
/*    */ {
/* 16 */   private static List<ClipboardInstallationTask> tasks = new ArrayList<>();
/* 17 */   private static ClipboardInstallationTask runningTask = null;
/*    */   
/*    */   public static void render() {
/* 20 */     if (runningTask != null && runningTask.isFinished()) {
/* 21 */       tasks.remove(runningTask);
/* 22 */       runningTask = null;
/*    */     } 
/*    */     
/* 25 */     if (tasks.isEmpty() && runningTask == null) {
/*    */       return;
/*    */     }
/*    */     
/* 29 */     String title = AxiomI18n.get("axiom.editorui.window.clipboard_installation");
/*    */     
/* 31 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/* 32 */     ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/* 33 */     ImGui.setNextWindowSize(300.0F, 0.0F);
/* 34 */     if (!ImGui.isPopupOpen("###ClipboardInstallation")) {
/* 35 */       ImGui.openPopup("###ClipboardInstallation");
/*    */     }
/* 37 */     if (ImGuiHelper.beginPopupModal(title + "###ClipboardInstallation", 68)) {
/* 38 */       if (runningTask != null) {
/* 39 */         Exception exception = runningTask.getException();
/*    */         
/* 41 */         if (exception != null) {
/* 42 */           ImGui.text("Exception occurred: " + exception.getMessage());
/* 43 */           if (ImGui.button("Close")) {
/* 44 */             tasks.remove(runningTask);
/* 45 */             runningTask = null;
/* 46 */             ImGui.closeCurrentPopup();
/*    */           } 
/*    */         } else {
/* 49 */           int progressInt = Math.min(99, (int)(runningTask.progress() * 100.0F));
/* 50 */           ImGui.text("Progress: " + progressInt + "%");
/*    */         } 
/*    */       } else {
/* 53 */         ClipboardInstallationTask task = tasks.get(0);
/*    */         
/* 55 */         task.renderConfirmationPopup();
/*    */         
/* 57 */         if (ImGui.button("Cancel")) {
/* 58 */           tasks.remove(task);
/*    */         }
/* 60 */         ImGui.sameLine();
/* 61 */         if (ImGui.button("Install")) {
/* 62 */           runningTask = task;
/* 63 */           runningTask.start();
/*    */           
/* 65 */           if (runningTask.isFinished()) {
/* 66 */             tasks.remove(runningTask);
/* 67 */             runningTask = null;
/*    */           } 
/*    */         } 
/*    */       } 
/*    */       
/* 72 */       ImGui.endPopup();
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void addTask(ClipboardInstallationTask task) {
/* 77 */     if (!tasks.contains(task))
/* 78 */       tasks.add(task); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\ClipboardInstallationWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */