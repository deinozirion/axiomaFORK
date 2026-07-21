/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybind;
/*     */ import com.moulberry.axiom.editor.keybinds.KeybindCategory;
/*     */ import com.moulberry.axiom.editor.keybinds.KeybindDefaults;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_310;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class KeybindsWindow
/*     */ {
/*     */   public static void render() {
/*  25 */     if (!EditorWindowType.KEYBINDS.isOpen())
/*  26 */       return;  String title = EditorWindowType.KEYBINDS.getName() + "###Keybinds";
/*     */     
/*  28 */     if (!ImGui.isPopupOpen("###Keybinds")) {
/*  29 */       ImGui.openPopup("###Keybinds");
/*     */     }
/*     */     
/*  32 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/*  33 */     ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/*  34 */     ImGui.setNextWindowSize(720.0F, 500.0F, 4);
/*  35 */     ImGui.setNextWindowSizeConstraints(510.0F, 350.0F, 5000.0F, 3000.0F);
/*  36 */     if (ImGuiHelper.beginPopupModalCloseable(title)) {
/*  37 */       renderInner();
/*  38 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/*     */     
/*  41 */     if (!ImGui.isPopupOpen("###Keybinds")) {
/*  42 */       EditorWindowType.KEYBINDS.setOpen(false);
/*     */     }
/*     */   }
/*     */   
/*  46 */   private static String backedUpKeybind = null;
/*     */   private static int backupKey;
/*     */   private static boolean backupShiftMod;
/*     */   private static boolean backupCtrlMod;
/*     */   private static boolean backupAltMod;
/*     */   private static boolean backupSuperMod;
/*     */   
/*     */   private static void renderInner() {
/*  54 */     float warningSymbolWidth = ImGuiHelper.calcTextWidth("⚠");
/*     */     
/*  56 */     if (ImGui.button(AxiomI18n.get("axiom.editorui.window.keybinds.load_default"))) {
/*  57 */       ImGui.openPopup("##DefaultSelector");
/*     */     }
/*  59 */     if (ImGui.beginPopup("##DefaultSelector")) {
/*  60 */       if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.keybinds.load_axiom_defaults"))) {
/*  61 */         KeybindDefaults.loadAxiom();
/*  62 */         ImGui.closeCurrentPopup();
/*     */       } 
/*  64 */       if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.keybinds.load_blender_defaults"))) {
/*  65 */         KeybindDefaults.loadBlender();
/*  66 */         ImGui.closeCurrentPopup();
/*     */       } 
/*  68 */       ImGui.endPopup();
/*     */     } 
/*     */     
/*  71 */     ImGui.separator();
/*     */     
/*  73 */     for (KeybindCategory category : Keybinds.categories) {
/*  74 */       String translated = AxiomI18n.get(category.name());
/*  75 */       if (ImGui.treeNode(translated + "##" + translated)) {
/*  76 */         if (category.name().equals("axiom.keybind_categories.movement")) {
/*  77 */           String useEnhancedFlightLabel = AxiomI18n.get("axiom.keybind_options.use_enhanced_flight");
/*     */           
/*  79 */           if (ImGui.checkbox(useEnhancedFlightLabel + "##UseEnhancedFlight", !Axiom.configuration.movement.syncIngameMovementWithEditorUI)) {
/*  80 */             Axiom.configuration.movement.syncIngameMovementWithEditorUI = !Axiom.configuration.movement.syncIngameMovementWithEditorUI;
/*     */           }
/*     */           
/*  83 */           String useVanillaMovementLabel = AxiomI18n.get("axiom.keybind_options.use_vanilla_movement");
/*  84 */           if (ImGui.checkbox(useVanillaMovementLabel + "##UseVanillaMovement", Keybinds.useVanillaMovement)) {
/*  85 */             Keybinds.useVanillaMovement = !Keybinds.useVanillaMovement;
/*     */           }
/*     */           
/*  88 */           if (Keybinds.useVanillaMovement) {
/*  89 */             ImGui.treePop();
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/*  94 */         for (Keybind keybind : category.keybinds()) {
/*  95 */           String descriptionRaw = keybind.getDescriptionRaw();
/*  96 */           String description = keybind.getDescription();
/*     */           
/*  98 */           if (ImGui.selectable(description + "##" + description, false, 1)) {
/*  99 */             ImGui.openPopup(descriptionRaw + "##EditKeybind");
/*     */           }
/* 101 */           ImGui.sameLine();
/*     */           
/* 103 */           String longKeyIdent = keybind.longKeyIdentifier();
/*     */           
/* 105 */           StringBuilder conflicts = null;
/* 106 */           if (keybind.getKey() != 0) {
/* 107 */             boolean isIngameKeybind = Keybinds.INGAME_KEYBINDS.contains(keybind);
/* 108 */             Set<Keybind> keybindsForKey = (Set<Keybind>)Keybinds.keybindsForKey.get(Integer.valueOf(keybind.getKey()));
/* 109 */             for (Keybind other : keybindsForKey) {
/* 110 */               if (other == keybind || 
/* 111 */                 keybind == Keybinds.USE_TOOL || other == Keybinds.USE_TOOL || (
/* 112 */                 keybind == Keybinds.QUICK_REPLACE && other == Keybinds.ROTATE_PLACEMENT) || (
/* 113 */                 keybind == Keybinds.ROTATE_PLACEMENT && other == Keybinds.QUICK_REPLACE) || (
/* 114 */                 keybind == Keybinds.QUICK_FILL && other == Keybinds.FLIP_PLACEMENT) || (
/* 115 */                 keybind == Keybinds.FLIP_PLACEMENT && other == Keybinds.QUICK_FILL) || (
/* 116 */                 keybind == Keybinds.EXTRUDE_POINT && other.getDescriptionRaw().equals("elevation")) || (
/* 117 */                 keybind.getDescriptionRaw().equals("elevation") && other == Keybinds.EXTRUDE_POINT) || 
/* 118 */                 isIngameKeybind != Keybinds.INGAME_KEYBINDS.contains(other))
/*     */                 continue; 
/* 120 */               if (keybind.hasSameMods(other)) {
/* 121 */                 if (conflicts == null) conflicts = new StringBuilder(AxiomI18n.get("axiom.editorui.window.keybinds.conflicts_with")); 
/* 122 */                 conflicts.append('\n').append(other.getDescription());
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           
/* 127 */           float availX = ImGui.getContentRegionAvailX();
/* 128 */           float width = ImGuiHelper.calcTextWidth(longKeyIdent) + ImGui.getStyle().getFramePaddingX() * 2.0F;
/* 129 */           if (conflicts != null) {
/* 130 */             width += warningSymbolWidth + ImGui.getStyle().getItemSpacingX();
/*     */           }
/* 132 */           ImGui.sameLine(0.0F, availX - width);
/*     */           
/* 134 */           if (conflicts != null) {
/* 135 */             ImGui.text("⚠");
/* 136 */             ImGuiHelper.tooltip(conflicts.toString());
/* 137 */             ImGui.sameLine();
/*     */           } 
/*     */           
/* 140 */           ImGui.smallButton(longKeyIdent);
/*     */ 
/*     */           
/* 143 */           if (descriptionRaw.equals("rotate_camera")) {
/* 144 */             String invertCameraRotateLabel = AxiomI18n.get("axiom.keybind_options.invert_camera_rotate");
/* 145 */             if (ImGui.checkbox(invertCameraRotateLabel + "##InvertCameraRotate", Axiom.configuration.internal.invertCameraRotate)) {
/* 146 */               Axiom.configuration.internal.invertCameraRotate = !Axiom.configuration.internal.invertCameraRotate;
/*     */             }
/* 148 */           } else if (descriptionRaw.equals("arcball_camera")) {
/* 149 */             String useCenterOfScreenForArcballLabel = "Use Viewport Center for Arcball";
/* 150 */             if (ImGui.checkbox(useCenterOfScreenForArcballLabel + "##UseCenterOfScreenForArcball", Axiom.configuration.internal.useCenterOfScreenForArcball)) {
/* 151 */               Axiom.configuration.internal.useCenterOfScreenForArcball = !Axiom.configuration.internal.useCenterOfScreenForArcball;
/*     */             }
/* 153 */           } else if (descriptionRaw.equals("pick_block")) {
/* 154 */             if (ImGui.checkbox("Pick Block Drag", Axiom.configuration.internal.pickBlockDrag)) {
/* 155 */               Axiom.configuration.internal.pickBlockDrag = !Axiom.configuration.internal.pickBlockDrag;
/*     */             }
/* 157 */           } else if (descriptionRaw.equals("cut") && 
/* 158 */             ImGui.checkbox("Cut: Copy to clipboard", Axiom.configuration.internal.cutAlsoCopiesToClipboard)) {
/* 159 */             Axiom.configuration.internal.cutAlsoCopiesToClipboard = !Axiom.configuration.internal.cutAlsoCopiesToClipboard;
/*     */           } 
/*     */ 
/*     */           
/* 163 */           if (ImGuiHelper.beginPopup(descriptionRaw + "##EditKeybind")) {
/* 164 */             ImGuiHelper.setEditingKeybind(keybind);
/* 165 */             if (backedUpKeybind == null || !backedUpKeybind.equals(keybind.getDescriptionRaw())) {
/* 166 */               backedUpKeybind = keybind.getDescriptionRaw();
/* 167 */               backupKey = keybind.getKey();
/* 168 */               backupShiftMod = keybind.isShiftMod();
/* 169 */               backupCtrlMod = keybind.isCtrlMod();
/* 170 */               backupAltMod = keybind.isAltMod();
/* 171 */               backupSuperMod = keybind.isSuperMod();
/*     */             } 
/*     */             
/* 174 */             ImGui.text(description);
/* 175 */             ImGui.button(longKeyIdent + "##KeybindPreview", -1.0F, 0.0F);
/* 176 */             if (ImGui.isItemHovered()) {
/* 177 */               for (int i = 0; i < 5; i++) {
/* 178 */                 if (ImGui.isMouseClicked(i)) {
/* 179 */                   long window = ImGui.getWindowViewport().getPlatformHandle();
/*     */                   
/* 181 */                   boolean shiftDown = (GLFW.glfwGetKey(window, 340) != 0 || GLFW.glfwGetKey(window, 344) != 0);
/*     */                   
/* 183 */                   boolean ctrlDown = (GLFW.glfwGetKey(window, 341) != 0 || GLFW.glfwGetKey(window, 345) != 0);
/*     */                   
/* 185 */                   boolean altDown = (GLFW.glfwGetKey(window, 342) != 0 || GLFW.glfwGetKey(window, 346) != 0);
/*     */                   
/* 187 */                   boolean superDown = (GLFW.glfwGetKey(window, 343) != 0 || GLFW.glfwGetKey(window, 347) != 0);
/*     */                   
/* 189 */                   keybind.set(-i - 1, shiftDown, 
/* 190 */                       class_310.field_1703 ? superDown : ctrlDown, altDown, 
/*     */                       
/* 192 */                       class_310.field_1703 ? ctrlDown : superDown);
/*     */                 } 
/*     */               } 
/*     */             }
/*     */             
/* 197 */             if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 198 */               backedUpKeybind = null;
/* 199 */               ImGui.closeCurrentPopup();
/*     */             } 
/* 201 */             ImGui.sameLine();
/* 202 */             if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/* 203 */               keybind.set(backupKey, backupShiftMod, backupCtrlMod, backupAltMod, backupSuperMod);
/* 204 */               backedUpKeybind = null;
/* 205 */               ImGui.closeCurrentPopup();
/*     */             } 
/* 207 */             ImGui.sameLine();
/* 208 */             if (ImGui.button(AxiomI18n.get("axiom.editorui.window.keybinds.unbind"))) {
/* 209 */               keybind.clear();
/* 210 */               backedUpKeybind = null;
/* 211 */               ImGui.closeCurrentPopup();
/*     */             } 
/* 213 */             ImGui.endPopup();
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 218 */         ImGui.treePop();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\KeybindsWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */