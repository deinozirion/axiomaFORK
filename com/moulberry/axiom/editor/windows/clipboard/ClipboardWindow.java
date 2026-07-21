/*     */ package com.moulberry.axiom.editor.windows.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Clipboard;
/*     */ import com.moulberry.axiom.clipboard.ClipboardObject;
/*     */ import com.moulberry.axiom.clipboard.Placement;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.editor.tutorial.TutorialManager;
/*     */ import com.moulberry.axiom.editor.tutorial.TutorialStage;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiViewport;
/*     */ import java.text.NumberFormat;
/*     */ import net.minecraft.class_2350;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ClipboardWindow
/*     */ {
/*     */   public static void render() {
/*  24 */     boolean openBlueprintBrowser = false;
/*  25 */     boolean openCtxMenu = false;
/*     */     
/*  27 */     boolean showTutorial = (TutorialManager.getCurrentStage() == TutorialStage.CLIPBOARD);
/*     */     
/*  29 */     if (!EditorWindowType.CLIPBOARD.isOpen() && !showTutorial)
/*     */       return; 
/*  31 */     ImGuiViewport viewport = ImGui.getMainViewport();
/*  32 */     ImGui.setNextWindowSize(200.0F, viewport.getSizeY() / 3.0F, 4);
/*  33 */     ImGui.setNextWindowPos(viewport.getPosX() + 20.0F, viewport.getPosY() + viewport.getSizeY() / 9.0F, 4);
/*     */     
/*  35 */     if (EditorWindowType.CLIPBOARD.begin("###Clipboard", true)) {
/*  36 */       ClipboardObject clipboard = Clipboard.INSTANCE.getClipboard();
/*     */       
/*  38 */       int buttonSize = (int)(64.0F * EditorUI.getUiScale());
/*     */       
/*  40 */       if (clipboard == null) {
/*  41 */         openBlueprintBrowser = ImGui.button(AxiomI18n.get("axiom.editorui.window.clipboard.empty"), buttonSize, buttonSize);
/*  42 */         openCtxMenu = ImGui.isItemClicked(1);
/*  43 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.clipboard.copy_hint", new Object[] { Keybinds.COPY
/*  44 */                 .shortKeyIdentifier() }));
/*     */       } else {
/*  46 */         int thumbnailTextureId = clipboard.thumbnailTextureId();
/*  47 */         int imageSize = (int)(96.0F * EditorUI.getUiScale());
/*  48 */         if (thumbnailTextureId == -1) {
/*  49 */           openBlueprintBrowser = ImGui.button("##TooBig", imageSize, imageSize);
/*     */         } else {
/*  51 */           openBlueprintBrowser = ImGui.imageButton(clipboard.thumbnailTextureId(), imageSize, imageSize, 0.0F, 1.0F, 1.0F, 0.0F, 2);
/*     */         } 
/*  53 */         openCtxMenu = ImGui.isItemClicked(1);
/*  54 */         ImGui.sameLine();
/*     */         
/*  56 */         ImGui.beginGroup();
/*  57 */         ImGui.text(clipboard.name().isBlank() ? AxiomI18n.get("axiom.editorui.window.blueprint_browser.unnamed_blueprint") : 
/*  58 */             clipboard.name());
/*     */         
/*  60 */         int blockCount = clipboard.blockRegion().count();
/*  61 */         int blockEntityCount = clipboard.blockEntities().size();
/*  62 */         int entityCount = clipboard.entities().size();
/*     */         
/*  64 */         if (blockCount == 1) {
/*  65 */           ImGui.text(AxiomI18n.get("axiom.editorui.window.clipboard.single_block"));
/*     */         } else {
/*  67 */           ImGui.text(AxiomI18n.get("axiom.editorui.window.clipboard.n_blocks", new Object[] { NumberFormat.getNumberInstance().format(blockCount) }));
/*     */         } 
/*  69 */         if (blockEntityCount == 1) {
/*  70 */           ImGui.text(AxiomI18n.get("axiom.editorui.window.clipboard.single_block_entity"));
/*  71 */         } else if (blockEntityCount > 1) {
/*  72 */           ImGui.text(AxiomI18n.get("axiom.editorui.window.clipboard.n_block_entities", new Object[] { NumberFormat.getNumberInstance().format(blockEntityCount) }));
/*     */         } 
/*  74 */         boolean pastingEntities = Placement.INSTANCE.pasteEntities;
/*  75 */         String extra = "";
/*  76 */         if (!pastingEntities) {
/*  77 */           ImGui.beginDisabled();
/*  78 */           extra = " (disabled)";
/*     */         } 
/*  80 */         if (entityCount == 1) {
/*  81 */           ImGui.text(AxiomI18n.get("axiom.editorui.window.clipboard.single_entity") + AxiomI18n.get("axiom.editorui.window.clipboard.single_entity"));
/*  82 */         } else if (entityCount > 1) {
/*  83 */           ImGui.text(AxiomI18n.get("axiom.editorui.window.clipboard.n_entities", new Object[] { NumberFormat.getNumberInstance().format(entityCount) }) + AxiomI18n.get("axiom.editorui.window.clipboard.n_entities", new Object[] { NumberFormat.getNumberInstance().format(entityCount) }));
/*     */         } 
/*  85 */         if (!pastingEntities) ImGui.endDisabled(); 
/*  86 */         ImGui.endGroup();
/*     */       } 
/*     */       
/*  89 */       if (!Placement.INSTANCE.isPlacing() && clipboard != null) {
/*  90 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.clipboard.paste_hint", new Object[] { Keybinds.PASTE
/*  91 */                 .shortKeyIdentifier() }));
/*     */       }
/*     */       
/*  94 */       if (showTutorial) {
/*  95 */         TutorialStage.CLIPBOARD.render(ImGui.getWindowPos(), ImGui.getWindowSize());
/*     */       }
/*  97 */     } else if (showTutorial) {
/*  98 */       TutorialManager.nextTutorialStage();
/*     */     } 
/* 100 */     EditorWindowType.CLIPBOARD.end();
/*     */     
/* 102 */     if (openBlueprintBrowser) {
/* 103 */       BlueprintBrowserWindow.open(null, false);
/*     */     }
/* 105 */     if (openCtxMenu) {
/* 106 */       ImGui.openPopup("###ClipboardCtxMenu");
/*     */     }
/*     */     
/* 109 */     if (ImGuiHelper.beginPopup("###ClipboardCtxMenu")) {
/* 110 */       if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.clipboard.clear"))) {
/* 111 */         Clipboard.INSTANCE.clearClipboard();
/*     */       }
/* 113 */       if (ImGui.menuItem("Rotate Clockwise (X)")) {
/* 114 */         Clipboard.INSTANCE.rotate(class_2350.class_2351.field_11048, -1);
/*     */       }
/* 116 */       if (ImGui.menuItem("Rotate Clockwise (Y)")) {
/* 117 */         Clipboard.INSTANCE.rotate(class_2350.class_2351.field_11052, -1);
/*     */       }
/* 119 */       if (ImGui.menuItem("Rotate Clockwise (Z)")) {
/* 120 */         Clipboard.INSTANCE.rotate(class_2350.class_2351.field_11051, -1);
/*     */       }
/* 122 */       if (ImGui.menuItem("Flip (X)")) {
/* 123 */         Clipboard.INSTANCE.flip(class_2350.class_2351.field_11048);
/*     */       }
/* 125 */       if (ImGui.menuItem("Flip (Y)")) {
/* 126 */         Clipboard.INSTANCE.flip(class_2350.class_2351.field_11052);
/*     */       }
/* 128 */       if (ImGui.menuItem("Flip (Z)")) {
/* 129 */         Clipboard.INSTANCE.flip(class_2350.class_2351.field_11051);
/*     */       }
/* 131 */       ImGui.endPopup();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\clipboard\ClipboardWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */