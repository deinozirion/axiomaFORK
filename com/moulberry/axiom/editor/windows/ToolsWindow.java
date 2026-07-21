/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.editor.ButtonSpacingSpec;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybind;
/*     */ import com.moulberry.axiom.editor.tutorial.TutorialManager;
/*     */ import com.moulberry.axiom.editor.tutorial.TutorialStage;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import imgui.ImFont;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiViewport;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ToolsWindow
/*     */ {
/*     */   public static void render(ImFont icons) {
/*  23 */     boolean showTutorial = (TutorialManager.getCurrentStage() == TutorialStage.TOOLS_WINDOW);
/*  24 */     if (!EditorWindowType.TOOLS.isOpen() && !showTutorial)
/*     */       return; 
/*  26 */     ImGuiViewport viewport = ImGui.getMainViewport();
/*  27 */     ImGui.setNextWindowSize(200.0F, viewport.getSizeY() / 3.0F, 4);
/*  28 */     ImGui.setNextWindowPos(viewport.getPosX() + 20.0F, viewport.getPosY() + viewport.getSizeY() / 9.0F, 4);
/*     */     
/*  30 */     if (EditorWindowType.TOOLS.begin("###Tools", true)) {
/*  31 */       float available = ImGui.getWindowSizeX();
/*  32 */       float toolButtonSizeX = (32.0F + ImGui.getStyle().getFramePaddingX() * 2.0F) * EditorUI.getUiScale();
/*  33 */       float toolButtonSizeY = (32.0F + ImGui.getStyle().getFramePaddingY() * 2.0F) * EditorUI.getUiScale();
/*     */       
/*  35 */       ButtonSpacingSpec spec = ButtonSpacingSpec.calculate(available, toolButtonSizeX, ToolManager.getTools().size(), 8.0F, true);
/*     */ 
/*     */       
/*  38 */       boolean removeBackground = (spec.buttonsPerRow() == 1 && spec.spacingX() <= 1.0F);
/*     */       
/*  40 */       int buttonsInRow = 0;
/*  41 */       float currentX = spec.spacingX();
/*  42 */       float currentY = ImGui.getCursorPosY() - ImGui.getStyle().getWindowPaddingY() + spec.spacingY();
/*     */       
/*  44 */       int buttonHoveredCol = ImGui.getColorU32(22);
/*  45 */       int buttonActiveCol = ImGui.getColorU32(23);
/*     */       
/*  47 */       ImGui.pushFont(icons);
/*  48 */       if (removeBackground) {
/*  49 */         ImGuiHelper.pushStyleColor(21, 0);
/*  50 */         ImGuiHelper.pushStyleColor(22, 0);
/*  51 */         ImGuiHelper.pushStyleColor(23, 0);
/*     */       } 
/*     */       
/*  54 */       int activeTool = ToolManager.isToolActive() ? ToolManager.getCurrentToolIndex() : -1;
/*     */       
/*  56 */       for (int i = 0; i < ToolManager.getTools().size(); i++) {
/*  57 */         ImGui.setCursorPos(currentX, currentY);
/*     */         
/*  59 */         if (!removeBackground && i == activeTool) {
/*  60 */           ImGuiHelper.pushStyleColor(21, buttonActiveCol);
/*     */         }
/*     */         
/*  63 */         Tool tool = ToolManager.getTools().get(i);
/*  64 */         char icon = tool.iconChar();
/*     */         
/*  66 */         boolean disabled = !AxiomClient.hasPermissions(tool.requiredPermissions());
/*     */         
/*  68 */         ImGui.pushID(i);
/*  69 */         if (disabled) ImGui.beginDisabled(); 
/*  70 */         if (ImGui.button(String.valueOf(icon), toolButtonSizeX, toolButtonSizeY)) {
/*  71 */           if (i == activeTool) {
/*  72 */             ToolManager.setToolSelected(false);
/*     */           } else {
/*  74 */             ToolManager.setCurrentToolIndex(i);
/*  75 */             ToolManager.setToolSelected(true);
/*     */           } 
/*     */         }
/*  78 */         if (disabled) {
/*  79 */           ImGui.endDisabled();
/*  80 */           ImGui.popFont();
/*  81 */           ImGuiHelper.tooltip("Server hasn't given you permission to use this tool", 512);
/*  82 */           ImGui.pushFont(icons);
/*     */         } 
/*  84 */         ImGui.popID();
/*     */         
/*  86 */         if (!removeBackground && i == activeTool) {
/*  87 */           ImGuiHelper.popStyleColor();
/*     */         }
/*     */         
/*  90 */         if (removeBackground && (i == activeTool || ImGui.isItemHovered())) {
/*  91 */           ImGui.setCursorPos(currentX + ImGui.getStyle().getFramePaddingX(), currentY + ImGui.getStyle().getFramePaddingY());
/*  92 */           ImGui.textColored((i == activeTool || ImGui.isItemActive()) ? buttonActiveCol : buttonHoveredCol, String.valueOf(icon));
/*     */         } 
/*     */         
/*  95 */         if (ImGui.isItemHovered()) {
/*  96 */           ImGui.popFont();
/*     */           
/*  98 */           String text = tool.name();
/*     */           
/* 100 */           Keybind keybind = (Keybind)ToolManager.keybindMap.get(tool);
/* 101 */           if (keybind != null && keybind.getKey() != 0) {
/* 102 */             text = text + " (" + text + ")";
/*     */           }
/*     */           
/* 105 */           ImGui.beginTooltip();
/* 106 */           ImGui.text(text);
/* 107 */           ImGui.endTooltip();
/*     */           
/* 109 */           ImGui.pushFont(icons);
/*     */         } 
/*     */         
/* 112 */         if (buttonsInRow + 1 >= spec.buttonsPerRow()) {
/* 113 */           currentX = spec.spacingX();
/* 114 */           currentY += toolButtonSizeY + spec.spacingY();
/* 115 */           buttonsInRow = 0;
/*     */         } else {
/* 117 */           currentX += toolButtonSizeX + spec.spacingX();
/* 118 */           buttonsInRow++;
/*     */         } 
/*     */       } 
/* 121 */       if (removeBackground) {
/* 122 */         ImGuiHelper.popStyleColor(3);
/*     */       }
/* 124 */       ImGui.popFont();
/*     */       
/* 126 */       if (showTutorial) {
/* 127 */         TutorialStage.TOOLS_WINDOW.render(ImGui.getWindowPos(), ImGui.getWindowSize());
/*     */       }
/* 129 */     } else if (showTutorial) {
/* 130 */       TutorialManager.nextTutorialStage();
/*     */     } 
/* 132 */     EditorWindowType.TOOLS.end();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\ToolsWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */