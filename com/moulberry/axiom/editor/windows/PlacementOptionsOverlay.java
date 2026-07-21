/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.clipboard.ModifySelection;
/*     */ import com.moulberry.axiom.clipboard.Placement;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.editor.windows.operations.QuickFillWindow;
/*     */ import com.moulberry.axiom.editor.windows.operations.QuickReplaceWindow;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.packets.SupportedProtocol;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import imgui.ImGui;
/*     */ import imgui.type.ImBoolean;
/*     */ import net.minecraft.class_2350;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlacementOptionsOverlay
/*     */ {
/*     */   public static void render(int x, int y) {
/*  28 */     if (ModifySelection.isModifyingSelection()) {
/*  29 */       renderModifySelection(x, y);
/*  30 */     } else if (Placement.INSTANCE.isPlacing()) {
/*  31 */       renderPlacement(x, y);
/*  32 */     } else if (!Selection.getSelectionBuffer().isEmpty()) {
/*  33 */       renderSelection(x, y);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void renderPlacement(int x, int y) {
/*  38 */     ImGui.setNextWindowPos((x - 10), (y + 10), 1, 1.0F, 0.0F);
/*     */     
/*  40 */     ImBoolean open = new ImBoolean(true);
/*     */     
/*  42 */     String title = AxiomI18n.get("axiom.editorui.window.clipboard.placement_options");
/*  43 */     if (ImGui.begin(title, open, 2101572)) {
/*     */       
/*  45 */       if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.clipboard.placement_options.keep_existing"), Placement.INSTANCE.keepExisting))
/*     */       {
/*  47 */         Placement.INSTANCE.keepExisting = !Placement.INSTANCE.keepExisting;
/*     */       }
/*  49 */       ImGui.sameLine();
/*  50 */       if (ImGui.checkbox("Merge Blocks", Placement.INSTANCE.prioritizeFullBlocks)) {
/*  51 */         Placement.INSTANCE.prioritizeFullBlocks = !Placement.INSTANCE.prioritizeFullBlocks;
/*     */       }
/*  53 */       if (Placement.INSTANCE.keepExisting) {
/*  54 */         ImGuiHelper.tooltip("Merges new blocks with existing blocks based on block shape:\nIf the new block completely overlaps the old block, the new block is used\nOtherwise, the old block is used\n(Inverts if Keep Existing is disabled)");
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/*  60 */         ImGuiHelper.tooltip("Merges new blocks with existing blocks based on block shape:\nIf the old block completely overlaps the new block, the old block is used\nOtherwise, the new block is used\n(Inverts if Keep Existing is enabled)");
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  67 */       if (!Placement.INSTANCE.containsAir) {
/*  68 */         ImGui.beginDisabled();
/*  69 */         ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.clipboard.placement_options.paste_air"), false);
/*  70 */         ImGui.endDisabled();
/*  71 */         ImGuiHelper.tooltip("Placement does not contain any Air blocks\nIf you wanted to copy air, tick \"Copy Air\" in the selection window", 512);
/*  72 */       } else if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.clipboard.placement_options.paste_air"), Placement.INSTANCE.pasteAir)) {
/*  73 */         Placement.INSTANCE.pasteAir = !Placement.INSTANCE.pasteAir;
/*     */       } 
/*  75 */       ImGui.sameLine();
/*  76 */       if (Placement.INSTANCE.entities == null || Placement.INSTANCE.entities.isEmpty()) {
/*  77 */         ImGui.beginDisabled();
/*  78 */         ImGui.checkbox("Paste Entities", false);
/*  79 */         ImGui.endDisabled();
/*  80 */         ImGuiHelper.tooltip("Placement does not contain any entities\nIf you wanted to copy entities, tick \"Copy Entities\" in the selection window", 512);
/*  81 */       } else if (ImGui.checkbox("Paste Entities", Placement.INSTANCE.pasteEntities)) {
/*  82 */         Placement.INSTANCE.pasteEntities = !Placement.INSTANCE.pasteEntities;
/*     */       } 
/*     */       
/*  85 */       if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.clipboard.unlock_rotation"), Placement.INSTANCE.unlockRotation)) {
/*  86 */         Placement.INSTANCE.unlockRotation = !Placement.INSTANCE.unlockRotation;
/*     */         
/*  88 */         if (Placement.INSTANCE.unlockRotation && Axiom.configuration.internal.showNon90DegreeRotationWarning) {
/*  89 */           ImGui.openPopup("###RotationWarning");
/*     */         }
/*     */       } 
/*     */       
/*  93 */       ImGuiHelper.tooltip("Allows for rotation by angles less than 90 degrees");
/*     */       
/*  95 */       if (ImGuiHelper.beginPopupModal(AxiomI18n.get("axiom.editorui.window.clipboard.warning_title") + "###RotationWarning", 68)) {
/*  96 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.clipboard.warning_1"));
/*  97 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.clipboard.warning_2"));
/*  98 */         if (ImGui.button(AxiomI18n.get("axiom.editorui.warning_confirmation"))) {
/*  99 */           Axiom.configuration.internal.showNon90DegreeRotationWarning = false;
/* 100 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 102 */         ImGui.endPopup();
/*     */       } 
/*     */       
/* 105 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.clipboard.placement_options.rotate_scale"))) {
/* 106 */         RotatePlacementWindow.reset();
/* 107 */         EditorWindowType.ROTATE_PLACEMENT.setOpen(true);
/*     */       } 
/*     */       
/* 110 */       ImGui.sameLine();
/*     */       
/* 112 */       if (ImGui.button("Flip...")) {
/* 113 */         ImGui.openPopup("##FlipOptions");
/*     */       }
/*     */       
/* 116 */       if (ImGui.beginPopup("##FlipOptions")) {
/* 117 */         if (ImGui.menuItem("Flip X")) {
/* 118 */           Placement.INSTANCE.flip(class_2350.class_2351.field_11048);
/* 119 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 121 */         if (ImGui.menuItem("Flip Y")) {
/* 122 */           Placement.INSTANCE.flip(class_2350.class_2351.field_11052);
/* 123 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 125 */         if (ImGui.menuItem("Flip Z")) {
/* 126 */           Placement.INSTANCE.flip(class_2350.class_2351.field_11051);
/* 127 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 129 */         ImGui.endPopup();
/*     */       } 
/*     */       
/* 132 */       if (ImGui.button("Snap to ground")) {
/* 133 */         Placement.INSTANCE.snapToGround();
/*     */       }
/*     */       
/* 136 */       ImGui.sameLine();
/*     */       
/* 138 */       if (ImGui.button("Paste (" + Keybinds.CONFIRM.longKeyIdentifier() + ")")) {
/* 139 */         Placement.INSTANCE.pastePlacement();
/*     */       }
/*     */       
/* 142 */       if (ImGui.button("Paste Copy")) {
/* 143 */         Placement.INSTANCE.pastePlacementWithoutStopping(false);
/*     */       }
/*     */       
/* 146 */       ImGui.sameLine();
/*     */       
/* 148 */       String pasteAndSelect = AxiomI18n.get("axiom.keybinds.paste_and_select");
/* 149 */       if (Keybinds.PASTE_AND_SELECT.getKey() != 0) {
/* 150 */         pasteAndSelect = pasteAndSelect + " (" + pasteAndSelect + ")";
/*     */       }
/* 152 */       if (ImGui.button(pasteAndSelect)) {
/* 153 */         Placement.INSTANCE.pastePlacement(true);
/*     */       }
/*     */     } 
/* 156 */     ImGui.end();
/*     */     
/* 158 */     if (!open.get()) {
/* 159 */       Placement.INSTANCE.stopPlacement();
/*     */     }
/*     */   }
/*     */   
/*     */   private static void renderSelection(int x, int y) {
/* 164 */     ImGui.setNextWindowPos((x - 10), (y + 10), 1, 1.0F, 0.0F);
/*     */     
/* 166 */     ImBoolean open = new ImBoolean(true);
/*     */     
/* 168 */     String title = "Selection Options";
/* 169 */     if (ImGui.begin(title, open, 2101572)) {
/*     */       
/* 171 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.clear_selection", new Object[] { Keybinds.CONFIRM.longKeyIdentifier() }))) {
/* 172 */         Selection.clearSelection();
/*     */       }
/*     */       
/* 175 */       if (ImGui.button("Move Selection")) {
/* 176 */         ModifySelection.start();
/*     */       }
/*     */       
/* 179 */       ImGui.separator();
/*     */       
/* 181 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.fill_selection", new Object[] { Keybinds.QUICK_FILL.shortKeyIdentifier() }))) {
/* 182 */         if (ToolManager.isToolActive()) {
/* 183 */           ToolManager.getCurrentTool().reset();
/*     */         }
/* 185 */         QuickFillWindow.openQuickFillWindow = true;
/*     */       } 
/* 187 */       ImGui.sameLine();
/* 188 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.replace_selection", new Object[] { Keybinds.QUICK_REPLACE.shortKeyIdentifier() }))) {
/* 189 */         if (ToolManager.isToolActive()) {
/* 190 */           ToolManager.getCurrentTool().reset();
/*     */         }
/* 192 */         QuickReplaceWindow.openQuickReplaceWindow = true;
/*     */       } 
/*     */       
/* 195 */       ImGui.separator();
/*     */       
/* 197 */       if (ImGui.checkbox("Copy Air", Selection.copyWithAir)) {
/* 198 */         Selection.copyWithAir = !Selection.copyWithAir;
/*     */       }
/*     */       
/* 201 */       ImGui.sameLine();
/*     */       
/* 203 */       if (!ClientEvents.serverSupportsProtocol(SupportedProtocol.REQUEST_ENTITY)) {
/* 204 */         ImGui.beginDisabled();
/* 205 */         ImGui.checkbox("Copy Entities", false);
/* 206 */         ImGui.endDisabled();
/* 207 */         ImGuiHelper.tooltip("Server doesn't support (or doesn't allow) requesting entity data", 512);
/*     */       } else {
/* 209 */         if (ImGui.checkbox("Copy Entities", Selection.copyWithEntities)) {
/* 210 */           Selection.copyWithEntities = !Selection.copyWithEntities;
/*     */         }
/* 212 */         ImGuiHelper.tooltip("*** Only includes entities within render distance ***");
/*     */       } 
/*     */       
/* 215 */       ImGui.separator();
/*     */       
/* 217 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.copy_selection", new Object[] { Keybinds.COPY.shortKeyIdentifier() }))) {
/* 218 */         if (ToolManager.isToolActive()) {
/* 219 */           ToolManager.getCurrentTool().reset();
/*     */         }
/* 221 */         Selection.callAction(UserAction.COPY, null);
/*     */       } 
/* 223 */       ImGui.sameLine();
/*     */       
/* 225 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.cut_selection", new Object[] { Keybinds.CUT.shortKeyIdentifier() }))) {
/* 226 */         if (ToolManager.isToolActive()) {
/* 227 */           ToolManager.getCurrentTool().reset();
/*     */         }
/* 229 */         Selection.callAction(UserAction.CUT, null);
/*     */       } 
/* 231 */       ImGui.sameLine();
/* 232 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.duplicate_selection", new Object[] { Keybinds.DUPLICATE.shortKeyIdentifier() }))) {
/* 233 */         if (ToolManager.isToolActive()) {
/* 234 */           ToolManager.getCurrentTool().reset();
/*     */         }
/* 236 */         Selection.callAction(UserAction.DUPLICATE, null);
/*     */       } 
/*     */       
/* 239 */       ImGui.separator();
/*     */       
/* 241 */       MainMenuBar.renderOperationsImgui(false);
/*     */     } 
/* 243 */     ImGui.end();
/*     */     
/* 245 */     if (!open.get()) {
/* 246 */       Selection.clearSelection();
/*     */     }
/*     */   }
/*     */   
/*     */   private static void renderModifySelection(int x, int y) {
/* 251 */     ImGui.setNextWindowPos((x - 10), (y + 10), 1, 1.0F, 0.0F);
/*     */     
/* 253 */     ImBoolean open = new ImBoolean(true);
/*     */     
/* 255 */     String title = "Move Selection";
/* 256 */     if (ImGui.begin(title, open, 2101572)) {
/*     */       
/* 258 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.confirm_selection", new Object[] { Keybinds.CONFIRM.longKeyIdentifier() }))) {
/* 259 */         ModifySelection.finish();
/*     */       }
/*     */       
/* 262 */       ImGui.sameLine();
/* 263 */       ImGui.dummy(25.0F, 0.0F);
/*     */       
/* 265 */       ImGui.separator();
/*     */       
/* 267 */       if (ImGui.button("Rotate Y")) {
/* 268 */         ModifySelection.rotateY();
/*     */       }
/*     */       
/* 271 */       ImGui.sameLine();
/*     */       
/* 273 */       if (ImGui.button("Flip...")) {
/* 274 */         ImGui.openPopup("##FlipOptions");
/*     */       }
/*     */       
/* 277 */       if (ImGui.beginPopup("##FlipOptions")) {
/* 278 */         if (ImGui.menuItem("Flip X")) {
/* 279 */           ModifySelection.flip(class_2350.class_2351.field_11048);
/* 280 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 282 */         if (ImGui.menuItem("Flip Y")) {
/* 283 */           ModifySelection.flip(class_2350.class_2351.field_11052);
/* 284 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 286 */         if (ImGui.menuItem("Flip Z")) {
/* 287 */           ModifySelection.flip(class_2350.class_2351.field_11051);
/* 288 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 290 */         ImGui.endPopup();
/*     */       } 
/*     */     } 
/* 293 */     ImGui.end();
/*     */     
/* 295 */     if (!open.get())
/* 296 */       ModifySelection.cancelAndClearSelection(); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\PlacementOptionsOverlay.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */