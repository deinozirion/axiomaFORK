/*    */ package com.moulberry.axiom.editor.clipboard_installation;
/*    */ 
/*    */ import com.moulberry.axiom.editor.styles.StyleHelper;
/*    */ import com.moulberry.axiom.editor.styles.StyleManager;
/*    */ import imgui.ImGui;
/*    */ import java.util.Objects;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ClipboardInstallThemeTask
/*    */   implements ClipboardInstallationTask
/*    */ {
/*    */   private final String name;
/*    */   private final String value;
/*    */   private final String confirmationMessage;
/*    */   private boolean finished = false;
/*    */   
/*    */   public ClipboardInstallThemeTask(String name, String value) {
/* 30 */     this.name = name;
/* 31 */     this.value = value;
/* 32 */     this.confirmationMessage = "Do you want to install the theme '" + this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderConfirmationPopup() {
/* 37 */     ImGui.textWrapped(this.confirmationMessage);
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 42 */     if (this.finished) {
/*    */       return;
/*    */     }
/*    */     
/* 46 */     StyleHelper.Theme theme = StyleHelper.Theme.convertFromBase64(this.value);
/* 47 */     if (theme != null) {
/* 48 */       StyleManager.loadTheme(theme);
/*    */     }
/*    */     
/* 51 */     this.finished = true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float progress() {
/* 57 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFinished() {
/* 62 */     return this.finished;
/*    */   }
/*    */ 
/*    */   
/*    */   public Exception getException() {
/* 67 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 72 */     if (o == null || getClass() != o.getClass()) return false;
/*    */     
/* 74 */     ClipboardInstallThemeTask that = (ClipboardInstallThemeTask)o;
/* 75 */     return (Objects.equals(this.name, that.name) && Objects.equals(this.value, that.value));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 80 */     int result = Objects.hashCode(this.name);
/* 81 */     result = 31 * result + Objects.hashCode(this.value);
/* 82 */     return result;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\clipboard_installation\ClipboardInstallThemeTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */