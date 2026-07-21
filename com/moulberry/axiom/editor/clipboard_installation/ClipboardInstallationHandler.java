/*    */ package com.moulberry.axiom.editor.clipboard_installation;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.windows.ClipboardInstallationWindow;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.class_310;
/*    */ 
/*    */ 
/*    */ public class ClipboardInstallationHandler
/*    */ {
/* 11 */   private static String lastClipboard = null;
/*    */   
/*    */   public static void tick() {
/* 14 */     if (!EditorUI.isActive()) {
/*    */       return;
/*    */     }
/*    */     
/* 18 */     String clipboard = (class_310.method_1551()).field_1774.method_1460();
/*    */     
/* 20 */     if (Objects.equals(lastClipboard, clipboard)) {
/*    */       return;
/*    */     }
/* 23 */     lastClipboard = clipboard;
/*    */     
/* 25 */     String[] split = clipboard.split("~");
/* 26 */     if (split.length < 2) {
/*    */       return;
/*    */     }
/*    */     
/* 30 */     if (!split[0].equals("AxiomInstall")) {
/*    */       return;
/*    */     }
/*    */     
/* 34 */     (class_310.method_1551()).field_1774.method_1455("AxiomInstallDone");
/*    */     
/* 36 */     switch (split[1]) {
/*    */       
/*    */       case "DownloadBlueprint":
/* 39 */         if (split.length >= 4) {
/* 40 */           String name = split[2];
/* 41 */           String downloadUrl = split[3];
/*    */           
/* 43 */           ClipboardInstallationWindow.addTask(new ClipboardInstallBlueprintTask(name, downloadUrl));
/*    */         } 
/*    */         break;
/*    */       
/*    */       case "SetTheme":
/* 48 */         if (split.length >= 4) {
/* 49 */           String name = split[2];
/* 50 */           String theme = split[3];
/*    */           
/* 52 */           ClipboardInstallationWindow.addTask(new ClipboardInstallThemeTask(name, theme));
/*    */         } 
/*    */         break;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\clipboard_installation\ClipboardInstallationHandler.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */