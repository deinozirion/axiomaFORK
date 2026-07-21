/*     */ package com.moulberry.axiom.editor.clipboard_installation;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.blueprint.Blueprint;
/*     */ import com.moulberry.axiom.blueprint.BlueprintIo;
/*     */ import com.moulberry.axiom.clipboard.Clipboard;
/*     */ import com.moulberry.axiom.utils.AsyncFileDialogs;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import imgui.ImGui;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.IOException;
/*     */ import java.net.URL;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ public class ClipboardInstallBlueprintTask
/*     */   implements ClipboardInstallationTask
/*     */ {
/*     */   private final String name;
/*     */   private final String downloadUrl;
/*     */   private final String confirmationMessage;
/*     */   private boolean started = false;
/*     */   private boolean finished = false;
/*  27 */   private float progress = 0.0F;
/*  28 */   private Exception exception = null;
/*     */   
/*     */   public ClipboardInstallBlueprintTask(String name, String downloadUrl) {
/*  31 */     this.name = name;
/*  32 */     this.downloadUrl = downloadUrl;
/*  33 */     this.confirmationMessage = "Do you want to download and install the blueprint '" + this.name + "' from " + this.downloadUrl;
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderConfirmationPopup() {
/*  38 */     ImGui.textWrapped(this.confirmationMessage);
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  43 */     if (this.started) {
/*     */       return;
/*     */     }
/*  46 */     this.started = true;
/*     */     
/*  48 */     (new Thread(() -> {
/*     */           try {
/*     */             byte[] blueprintBytes = ClipboardInstallationTask.downloadWithProgress(new URL(this.downloadUrl), ());
/*     */ 
/*     */             
/*     */             Blueprint blueprint = BlueprintIo.readBlueprint(new ByteArrayInputStream(blueprintBytes));
/*     */ 
/*     */             
/*     */             Clipboard.INSTANCE.setClipboard(blueprint);
/*     */ 
/*     */             
/*     */             this.progress = 0.95F;
/*     */ 
/*     */             
/*     */             Path blueprintDir = Axiom.getInstance().getBlueprintDirectory();
/*     */ 
/*     */             
/*     */             String separator = blueprintDir.getFileSystem().getSeparator();
/*     */ 
/*     */             
/*     */             String blueprintNameString = this.name.trim();
/*     */ 
/*     */             
/*     */             if (blueprintNameString.isEmpty()) {
/*     */               snakeName = "unnamed.bp";
/*     */             } else {
/*     */               snakeName = blueprintNameString.toLowerCase(Locale.ROOT).replace(' ', '_').replace(separator, "_") + ".bp";
/*     */             } 
/*     */ 
/*     */             
/*     */             String snakeName = StringUtils.sanitizePath(snakeName);
/*     */ 
/*     */             
/*     */             AsyncFileDialogs.saveFileDialog(blueprintDir.toString(), snakeName, "Blueprint Files", new String[] { "bp" }).thenAccept(()).get();
/*     */             
/*     */             this.finished = true;
/*  84 */           } catch (Exception e) {
/*     */             Axiom.LOGGER.error("Error while installing blueprint", e);
/*     */             this.exception = e;
/*     */           } 
/*  88 */         })).start();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float progress() {
/*  94 */     return this.progress;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFinished() {
/*  99 */     return this.finished;
/*     */   }
/*     */ 
/*     */   
/*     */   public Exception getException() {
/* 104 */     return this.exception;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 109 */     if (o == null || getClass() != o.getClass()) return false;
/*     */     
/* 111 */     ClipboardInstallBlueprintTask that = (ClipboardInstallBlueprintTask)o;
/* 112 */     return (Objects.equals(this.name, that.name) && Objects.equals(this.downloadUrl, that.downloadUrl));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 117 */     int result = Objects.hashCode(this.name);
/* 118 */     result = 31 * result + Objects.hashCode(this.downloadUrl);
/* 119 */     return result;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\clipboard_installation\ClipboardInstallBlueprintTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */