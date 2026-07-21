/*     */ package com.moulberry.axiom.editor.windows;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.BlockList;
/*     */ import com.moulberry.axiom.editor.ButtonSpacingSpec;
/*     */ import com.moulberry.axiom.editor.DragDropPayloads;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.palette.ActiveBlockHistory;
/*     */ import com.moulberry.axiom.editor.palette.CustomBlockStateOrTombstone;
/*     */ import com.moulberry.axiom.editor.palette.EditorPalette;
/*     */ import com.moulberry.axiom.editor.palette.EditorPaletteTombstone;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import imgui.type.ImBoolean;
/*     */ import imgui.type.ImString;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ public class PaletteWindow {
/*  26 */   private static final ImString editorPaletteNameBuffer = new ImString(32);
/*     */   
/*     */   private static final int EDITOR_PALETTE_POPUP_HEADER = -1;
/*     */   private static final int EDITOR_PALETTE_POPUP_BODY = -2;
/*  30 */   private static int editorPalettePopupType = -1;
/*  31 */   private static int editorPaletteInsertCategoryOffset = 0;
/*     */   
/*  33 */   private static final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*     */   
/*  35 */   public static int lastDockId = Integer.MIN_VALUE;
/*     */   
/*     */   public static void render(ActiveBlockHistory activeBlockHistory, BlockList blockList) {
/*  38 */     if (!EditorWindowType.PALETTE.isOpen())
/*     */       return; 
/*  40 */     int buttonSize = (int)(32.0F * EditorUI.getUiScale());
/*     */     
/*  42 */     if (EditorWindowType.PALETTE.begin("###Palette", true)) {
/*  43 */       if (!Axiom.configuration.internal.dockedInventoryWithPalette) {
/*  44 */         lastDockId = ImGui.getWindowDockID();
/*     */       }
/*  46 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.editorui.window.palette.recently_used"));
/*     */       
/*  48 */       List<CustomBlockState> blockStates = activeBlockHistory.getRecentlyUsed();
/*  49 */       ButtonSpacingSpec spec = ButtonSpacingSpec.calculate(ImGui.getContentRegionAvailX(), buttonSize, blockStates.size(), 8.0F, false);
/*     */       
/*  51 */       int id = 0;
/*  52 */       CustomBlockState toSetActive = null;
/*  53 */       float currentX = ImGui.getCursorPosX();
/*  54 */       float currentY = ImGui.getCursorPosY();
/*  55 */       for (CustomBlockState blockState : blockStates) {
/*  56 */         ImGui.setCursorPos(currentX, currentY);
/*  57 */         if (ImGuiHelper.blockStateButton(blockState, id, buttonSize)) {
/*  58 */           toSetActive = blockState;
/*     */         }
/*     */         
/*  61 */         if (ImGui.isItemHovered()) ImGui.setMouseCursor(7);
/*     */ 
/*     */         
/*  64 */         ImGuiHelper.blockStateDragDropSource(blockState);
/*     */         
/*  66 */         id++;
/*  67 */         if (id == spec.buttonsPerRow()) {
/*     */           break;
/*     */         }
/*  70 */         currentX += buttonSize + spec.spacingX();
/*     */       } 
/*     */       
/*  73 */       if (toSetActive != null) activeBlockHistory.setActive(toSetActive);
/*     */       
/*  75 */       if (Axiom.configuration.internal.rootEditorPalette == null) {
/*  76 */         Axiom.configuration.internal.rootEditorPalette = new EditorPalette("");
/*     */       } else {
/*  78 */         Axiom.configuration.internal.rootEditorPalette.reloadIfNeeded();
/*     */       } 
/*     */       
/*  81 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.editorui.window.palette.custom"));
/*  82 */       renderCustomChild(activeBlockHistory, blockList);
/*     */     } 
/*  84 */     EditorWindowType.PALETTE.end();
/*     */   }
/*     */   
/*     */   private static void renderCustomChild(ActiveBlockHistory activeBlockHistory, BlockList blockList) {
/*  88 */     ImGui.setCursorScreenPos(ImGui.getCursorScreenPosX(), ImGui.getCursorScreenPosY() - 4.0F);
/*  89 */     if (ImGui.beginChild("Custom")) {
/*  90 */       ImGui.setCursorScreenPos(ImGui.getCursorScreenPosX(), ImGui.getCursorScreenPosY() + 4.0F);
/*     */       
/*  92 */       List<EditorPalette> categories = Axiom.configuration.internal.rootEditorPalette.getSubcategories();
/*  93 */       if (!categories.isEmpty()) {
/*  94 */         ImBoolean lightBackground = new ImBoolean(true);
/*  95 */         for (EditorPalette child : categories) {
/*  96 */           renderEditorPalette(child, lightBackground, activeBlockHistory, blockList);
/*     */         }
/*     */       } else {
/*  99 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.palette.custom_empty"));
/*     */       } 
/*     */       
/* 102 */       ImVec2 cursorPos = ImGui.getCursorScreenPos();
/* 103 */       ImGui.setCursorScreenPos(ImGui.getWindowPosX(), cursorPos.y);
/* 104 */       ImGui.dummy(ImGui.getWindowSizeX(), ImGui.getContentRegionAvailY());
/* 105 */       if (ImGui.beginDragDropTarget()) {
/* 106 */         EditorPalette droppedPalette = (EditorPalette)ImGui.acceptDragDropPayload(EditorPalette.class, 3072);
/* 107 */         if (droppedPalette != null) {
/* 108 */           ImGui.getWindowDrawList().addRect(ImGui.getWindowPosX(), cursorPos.y, 
/* 109 */               ImGui.getWindowPosX() + ImGui.getWindowSizeX(), cursorPos.y + 1.0F, ImGui.getColorU32(50));
/*     */           
/* 111 */           if (ImGui.isMouseReleased(0)) {
/* 112 */             droppedPalette.remove();
/* 113 */             Axiom.configuration.internal.rootEditorPalette.addSubcategory(droppedPalette, EditorPalette.OFFSET_AS_LAST_CHILD);
/*     */           } 
/*     */         } 
/* 116 */         ImGui.endDragDropTarget();
/*     */       } 
/* 118 */       ImGui.setCursorScreenPos(cursorPos.x, cursorPos.y);
/*     */       
/* 120 */       if (!ImGui.isPopupOpen("", 384) && 
/* 121 */         ImGui.isWindowHovered() && ImGui.isMouseClicked(1)) {
/* 122 */         ImGui.openPopup("EditorPaletteEditRoot");
/*     */       }
/*     */       
/* 125 */       String addNewCategory = AxiomI18n.get("axiom.editorui.window.palette.add_new_category");
/*     */       
/* 127 */       boolean openAddCategory = false;
/* 128 */       if (ImGuiHelper.beginPopup("EditorPaletteEditRoot")) {
/* 129 */         if (ImGui.button(addNewCategory)) {
/* 130 */           openAddCategory = true;
/* 131 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 133 */         ImGui.endPopup();
/*     */       } 
/* 135 */       if (openAddCategory) ImGui.openPopup("###EditorPaletteRootAddCategory");
/*     */       
/* 137 */       float width = (256.0F - ImGui.getStyle().getItemSpacingX()) / 2.0F;
/* 138 */       ImVec2 center = ImGui.getMainViewport().getCenter();
/*     */       
/* 140 */       ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 141 */       if (ImGuiHelper.beginPopupModalCloseable(addNewCategory + "###EditorPaletteRootAddCategory", 64)) {
/* 142 */         String error = AxiomI18n.get("axiom.widget.error");
/*     */         
/* 144 */         ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 145 */         if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameHashtag", 64)) {
/* 146 */           ImGui.textColored(-16776961, AxiomI18n.get("axiom.editorui.window.palette.invalid_name_contains_hash"));
/* 147 */           if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 148 */             openAddCategory = true;
/* 149 */             ImGui.closeCurrentPopup();
/*     */           } 
/* 151 */           ImGuiHelper.endPopupModalCloseable();
/*     */         } 
/*     */         
/* 154 */         ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 155 */         if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameDuplicate", 64)) {
/* 156 */           String message = AxiomI18n.get("axiom.editorui.window.palette.invalid_name_duplicate", new Object[] {
/* 157 */                 ImGuiHelper.getString(editorPaletteNameBuffer) });
/* 158 */           ImGui.textColored(-16776961, message);
/* 159 */           if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 160 */             openAddCategory = true;
/* 161 */             ImGui.closeCurrentPopup();
/*     */           } 
/* 163 */           ImGuiHelper.endPopupModalCloseable();
/*     */         } 
/*     */         
/* 166 */         ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 167 */         if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameBlank", 64)) {
/* 168 */           ImGui.textColored(-16776961, AxiomI18n.get("axiom.editorui.window.palette.invalid_name_blank"));
/* 169 */           if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 170 */             openAddCategory = true;
/* 171 */             ImGui.closeCurrentPopup();
/*     */           } 
/* 173 */           ImGuiHelper.endPopupModalCloseable();
/*     */         } 
/*     */         
/* 176 */         if (openAddCategory) ImGui.setKeyboardFocusHere(); 
/* 177 */         ImGui.inputText("###Name", editorPaletteNameBuffer, openAddCategory ? 16 : 0);
/* 178 */         if (ImGui.button(AxiomI18n.get("axiom.widget.confirm"), width, 0.0F) || EditorUI.getIO().getNavInputs(2) != 0.0F) {
/* 179 */           String name = ImGuiHelper.getString(editorPaletteNameBuffer);
/*     */ 
/*     */           
/* 182 */           if (name.isBlank())
/* 183 */           { ImGui.openPopup("###InvalidNameBlank"); }
/* 184 */           else if (name.contains("#"))
/* 185 */           { ImGui.openPopup("###InvalidNameHashtag"); }
/* 186 */           else { EditorPalette subcategory; if ((subcategory = Axiom.configuration.internal.rootEditorPalette.createSubcategory(name)) != null) {
/* 187 */               subcategory.addBlock((CustomBlockState)class_2246.field_10340.method_9564());
/* 188 */               ImGui.closeCurrentPopup();
/*     */             } else {
/* 190 */               ImGui.openPopup("###InvalidNameDuplicate");
/*     */             }  }
/*     */         
/*     */         } 
/* 194 */         ImGui.sameLine();
/* 195 */         if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"), width, 0.0F)) ImGui.closeCurrentPopup();
/*     */         
/* 197 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/*     */     } 
/* 200 */     ImGui.endChild();
/*     */   }
/*     */   
/*     */   private static void renderEditorPalette(EditorPalette palette, ImBoolean lightBackground, ActiveBlockHistory activeBlockHistory, BlockList blockList) {
/* 204 */     palette.reloadIfNeeded();
/*     */     
/* 206 */     float itemSpacingY = ImGui.getStyle().getItemSpacingY();
/*     */     
/* 208 */     ImGui.pushID(palette.getName());
/*     */     
/* 210 */     boolean isWindowHovered = ImGui.isWindowHovered();
/* 211 */     float x = ImGui.getCursorScreenPosX();
/* 212 */     float y = ImGui.getCursorScreenPosY();
/* 213 */     boolean isPopupOpen = ImGui.isPopupOpen("EditorPaletteEdit");
/*     */     
/* 215 */     List<CustomBlockStateOrTombstone> blocks = palette.getBlocks();
/*     */     
/* 217 */     int buttonSize = (int)(32.0F * EditorUI.getUiScale());
/*     */     
/* 219 */     ButtonSpacingSpec spec = ButtonSpacingSpec.calculate(ImGui.getContentRegionAvailX() - ImGui.getStyle().getIndentSpacing(), buttonSize, blocks
/* 220 */         .size(), 8.0F, false);
/*     */     
/* 222 */     lightBackground.set(!lightBackground.get());
/*     */     
/* 224 */     ImGui.getStateStorage().setInt(ImGui.getID(palette.getName()), palette.isOpen() ? 1 : 0);
/* 225 */     boolean treeNodeOpened = ImGui.treeNodeEx(palette.getName(), 0x1000 | (
/* 226 */         isPopupOpen ? 1 : 0));
/* 227 */     palette.setOpen(treeNodeOpened);
/*     */     
/* 229 */     float yBelowTreeNode = ImGui.getCursorScreenPosY() - itemSpacingY;
/*     */     
/* 231 */     boolean treeNodePopupOpen = ImGui.isItemClicked(1);
/* 232 */     int clickedBlockPopupOpen = -1;
/*     */     
/* 234 */     float maxY = ImGui.getCursorScreenPosY();
/* 235 */     if (treeNodeOpened && blocks.size() > 0) {
/* 236 */       maxY += itemSpacingY;
/* 237 */       maxY += (float)Math.ceil((blocks.size() / spec.buttonsPerRow())) * (buttonSize + spec.spacingY());
/* 238 */       maxY -= spec.spacingY();
/*     */     } 
/*     */     
/* 241 */     if (ImGui.beginDragDropSource()) {
/* 242 */       ImGui.setDragDropPayload(palette);
/* 243 */       ImGui.text(palette.getName());
/* 244 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/* 247 */     if (ImGui.beginDragDropTarget()) {
/* 248 */       DragDropPayloads.PaletteBlock data = (DragDropPayloads.PaletteBlock)ImGui.acceptDragDropPayload(DragDropPayloads.PaletteBlock.class, 3072);
/* 249 */       if (data != null) {
/* 250 */         ImVec2 min = ImGui.getItemRectMin();
/* 251 */         ImVec2 max = ImGui.getItemRectMax();
/*     */         
/* 253 */         ImGui.getForegroundDrawList().addRect(min.x - 3.5F, min.y - 3.5F, max.x + 3.5F, max.y + 3.5F, ImGui.getColorU32(50), 0.0F, 0, 2.0F);
/*     */         
/* 255 */         if (ImGui.isMouseReleased(0)) {
/* 256 */           data.paletteFrom().removeBlock(data.indexFrom());
/* 257 */           palette.addBlock(data.state());
/*     */         } 
/*     */       } else {
/* 260 */         EditorPalette droppedPalette = (EditorPalette)ImGui.acceptDragDropPayload(EditorPalette.class, 3072);
/* 261 */         if (droppedPalette != null) {
/* 262 */           ImVec2 min = ImGui.getItemRectMin();
/* 263 */           ImVec2 max = ImGui.getItemRectMax();
/*     */           
/* 265 */           ImGui.getForegroundDrawList().addRect(min.x - 3.5F, min.y - 3.5F, max.x + 3.5F, max.y + 3.5F, ImGui.getColorU32(50), 0.0F, 0, 2.0F);
/*     */           
/* 267 */           if (ImGui.isMouseReleased(0) && droppedPalette != palette && !droppedPalette.isParentOf(palette)) {
/* 268 */             droppedPalette.remove();
/* 269 */             palette.addSubcategory(droppedPalette);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 274 */       ImGui.endDragDropTarget();
/*     */     } 
/*     */     
/* 277 */     if (treeNodeOpened) {
/* 278 */       int backgroundColour; boolean includeHeader = true;
/*     */       
/* 280 */       if (isPopupOpen) {
/* 281 */         includeHeader = false;
/* 282 */         backgroundColour = ImGui.getColorU32(24);
/* 283 */       } else if (lightBackground.get()) {
/* 284 */         backgroundColour = ImGui.getColorU32(48);
/*     */       } else {
/* 286 */         backgroundColour = ImGui.getColorU32(47);
/*     */       } 
/* 288 */       if ((backgroundColour & 0xFF000000) != 0) {
/* 289 */         ImGui.getWindowDrawList().addRectFilled(
/* 290 */             ImGui.getWindowPosX(), includeHeader ? y : (ImGui.getCursorScreenPosY() - itemSpacingY), 
/* 291 */             ImGui.getWindowPosX() + ImGui.getWindowSizeX(), maxY, backgroundColour);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 296 */       int buttonIndexInRow = 0;
/* 297 */       float startX = ImGui.getCursorScreenPosX();
/* 298 */       float currentX = startX;
/* 299 */       float currentY = ImGui.getCursorScreenPosY();
/*     */       
/* 301 */       CustomBlockState blockToAdd = null;
/* 302 */       int removeBlockIndex = -1;
/* 303 */       int addBlockIndex = -1;
/*     */       
/* 305 */       int id = 0;
/* 306 */       class_2680 tombstoneBlock = class_2246.field_10499.method_9564();
/* 307 */       for (CustomBlockStateOrTombstone blockStateOrTombstone : blocks) {
/* 308 */         ImGui.setCursorScreenPos(currentX, currentY);
/*     */         
/* 310 */         if (blockStateOrTombstone instanceof EditorPaletteTombstone) { EditorPaletteTombstone tombstone = (EditorPaletteTombstone)blockStateOrTombstone;
/* 311 */           ImGuiHelper.blockStateButton((CustomBlockState)tombstoneBlock, id, buttonSize);
/*     */           
/* 313 */           if (ImGui.isItemClicked(1)) {
/* 314 */             clickedBlockPopupOpen = id;
/*     */           }
/*     */           
/* 317 */           if (ImGui.isItemHovered()) {
/* 318 */             ImGui.beginTooltip();
/* 319 */             ImGui.pushTextWrapPos(ImGui.getFontSize() * 35.0F);
/*     */             
/* 321 */             ImGui.text(AxiomI18n.get("axiom.editorui.window.palette.unknown_custom_block"));
/* 322 */             ImGui.text(tombstone.key());
/*     */             
/* 324 */             ImGui.popTextWrapPos();
/* 325 */             ImGui.endTooltip();
/*     */           }  }
/* 327 */         else if (blockStateOrTombstone instanceof CustomBlockState) { int addOffset; CustomBlockState blockState = (CustomBlockState)blockStateOrTombstone;
/* 328 */           if (ImGuiHelper.blockStateButton(blockState, id, buttonSize)) {
/* 329 */             activeBlockHistory.setActive(blockState);
/*     */           }
/*     */           
/* 332 */           if (ImGui.isItemClicked(1)) {
/* 333 */             clickedBlockPopupOpen = id;
/*     */           }
/*     */           
/* 336 */           if (ImGui.isItemHovered()) {
/* 337 */             ImGui.beginTooltip();
/* 338 */             ImGui.pushTextWrapPos(ImGui.getFontSize() * 35.0F);
/*     */             
/* 340 */             ImGui.text(AxiomI18n.get(blockState.getCustomBlock().axiom$translationKey()));
/* 341 */             ImGui.text(ServerCustomBlocks.serialize(blockState));
/*     */             
/* 343 */             ImGui.popTextWrapPos();
/* 344 */             ImGui.endTooltip();
/*     */           } 
/*     */ 
/*     */           
/* 348 */           if (ImGui.beginDragDropSource()) {
/* 349 */             ImGui.setDragDropPayload(new DragDropPayloads.PaletteBlock(blockState, palette, id));
/*     */             
/* 351 */             ImGuiHelper.drawBlockState(ImGui.getForegroundDrawList(), blockState, ImGui.getCursorScreenPosX(), 
/* 352 */                 ImGui.getCursorScreenPosY(), buttonSize);
/* 353 */             ImGui.dummy(buttonSize, buttonSize);
/*     */             
/* 355 */             ImGui.endDragDropSource();
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 360 */           Object dragDropResult = editorPaletteDragDrop(spec, currentX, currentY, (id == blocks.size() - 1));
/* 361 */           if (dragDropResult == null && buttonIndexInRow == 0) {
/* 362 */             dragDropResult = editorPaletteDragDrop(spec, currentX - buttonSize - spec.spacingX(), currentY, false);
/* 363 */             addOffset = 0;
/*     */           } else {
/* 365 */             addOffset = 1;
/*     */           } 
/* 367 */           if (dragDropResult instanceof DragDropPayloads.PaletteBlock) { DragDropPayloads.PaletteBlock paletteBlock = (DragDropPayloads.PaletteBlock)dragDropResult;
/* 368 */             if (paletteBlock.paletteFrom() == palette) {
/* 369 */               removeBlockIndex = paletteBlock.indexFrom();
/*     */             } else {
/* 371 */               paletteBlock.paletteFrom().removeBlock(paletteBlock.indexFrom());
/*     */             } 
/* 373 */             blockToAdd = paletteBlock.state();
/* 374 */             addBlockIndex = id + addOffset; }
/* 375 */           else if (dragDropResult instanceof CustomBlockState) { CustomBlockState dragBlockState = (CustomBlockState)dragDropResult;
/* 376 */             blockToAdd = dragBlockState;
/* 377 */             addBlockIndex = id + addOffset; }
/*     */            }
/*     */ 
/*     */ 
/*     */         
/* 382 */         if (buttonIndexInRow + 1 >= spec.buttonsPerRow()) {
/* 383 */           currentX = startX;
/* 384 */           currentY += buttonSize + spec.spacingY();
/* 385 */           buttonIndexInRow = 0;
/*     */         } else {
/* 387 */           currentX += buttonSize + spec.spacingX();
/* 388 */           buttonIndexInRow++;
/*     */         } 
/*     */         
/* 391 */         id++;
/*     */       } 
/*     */       
/* 394 */       if (removeBlockIndex >= 0) palette.removeBlock(removeBlockIndex); 
/* 395 */       if (blockToAdd != null && addBlockIndex >= 0) {
/* 396 */         if (removeBlockIndex >= 0 && removeBlockIndex < addBlockIndex) {
/* 397 */           palette.addBlock(addBlockIndex - 1, blockToAdd);
/*     */         } else {
/* 399 */           palette.addBlock(addBlockIndex, blockToAdd);
/*     */         } 
/*     */       }
/*     */       
/* 403 */       for (EditorPalette child : palette.getSubcategories()) {
/* 404 */         renderEditorPalette(child, lightBackground, activeBlockHistory, blockList);
/*     */       }
/*     */       
/* 407 */       if (!blocks.isEmpty() || palette.getSubcategoryCount() > 0) {
/* 408 */         ImGui.getWindowDrawList().addLine(x + 
/* 409 */             ImGui.getFontSize() / 2.0F + ImGui.getStyle().getFramePaddingX(), y + ImGui.getTextLineHeight(), x + 
/* 410 */             ImGui.getFontSize() / 2.0F + ImGui.getStyle().getFramePaddingX(), ImGui.getCursorScreenPosY(), ImGui.getColorU32(1));
/*     */       }
/*     */       
/* 413 */       ImGui.treePop();
/* 414 */     } else if (lightBackground.get()) {
/* 415 */       ImGui.getWindowDrawList().addRectFilled(
/* 416 */           ImGui.getWindowPosX(), y, 
/* 417 */           ImGui.getWindowPosX() + ImGui.getWindowSizeX(), maxY, 
/* 418 */           ImGui.getColorU32(48));
/*     */     } 
/*     */ 
/*     */     
/* 422 */     ImVec2 cursorPos = ImGui.getCursorScreenPos();
/* 423 */     ImGui.setCursorScreenPos(ImGui.getWindowPosX(), yBelowTreeNode);
/* 424 */     ImGui.dummy(ImGui.getWindowSizeX(), maxY - 4.0F - yBelowTreeNode);
/* 425 */     if (ImGui.beginDragDropTarget()) {
/* 426 */       EditorPalette droppedPalette = (EditorPalette)ImGui.acceptDragDropPayload(EditorPalette.class, 3072);
/* 427 */       if (droppedPalette != null) {
/* 428 */         float highlightX = x;
/* 429 */         if (palette.getSubcategoryCount() > 0) {
/* 430 */           highlightX += ImGui.getStyle().getIndentSpacing();
/*     */         }
/* 432 */         ImGui.getWindowDrawList().addRect(highlightX, maxY - 1.0F, x + 
/* 433 */             ImGui.getContentRegionAvailX(), maxY, ImGui.getColorU32(50));
/*     */         
/* 435 */         if (ImGui.isMouseReleased(0) && droppedPalette != palette && !droppedPalette.isParentOf(palette)) {
/* 436 */           if (palette.getSubcategoryCount() == 0) {
/* 437 */             droppedPalette.remove();
/* 438 */             palette.addSubcategory(droppedPalette, EditorPalette.OFFSET_NEXT);
/*     */           } else {
/* 440 */             droppedPalette.remove();
/* 441 */             palette.addSubcategory(droppedPalette, EditorPalette.OFFSET_AS_FIRST_CHILD);
/*     */           } 
/*     */         }
/*     */       } 
/* 445 */       ImGui.endDragDropTarget();
/*     */     } 
/* 447 */     ImGui.setCursorScreenPos(ImGui.getWindowPosX(), y - 4.0F);
/* 448 */     ImGui.dummy(ImGui.getWindowSizeX(), 4.0F);
/* 449 */     if (ImGui.beginDragDropTarget()) {
/* 450 */       EditorPalette droppedPalette = (EditorPalette)ImGui.acceptDragDropPayload(EditorPalette.class, 3072);
/* 451 */       if (droppedPalette != null) {
/* 452 */         ImGui.getWindowDrawList().addRect(x, y + 1.0F, x + 
/* 453 */             ImGui.getContentRegionAvailX(), y + 2.0F, ImGui.getColorU32(50));
/*     */         
/* 455 */         if (ImGui.isMouseReleased(0) && droppedPalette != palette && !droppedPalette.isParentOf(palette)) {
/* 456 */           droppedPalette.remove();
/* 457 */           palette.addSubcategory(droppedPalette, EditorPalette.OFFSET_PREVIOUS);
/*     */         } 
/*     */       } 
/* 460 */       ImGui.endDragDropTarget();
/*     */     } 
/* 462 */     ImGui.setCursorScreenPos(cursorPos.x, cursorPos.y);
/*     */     
/* 464 */     if (treeNodePopupOpen) {
/* 465 */       editorPalettePopupType = -1;
/* 466 */       ImGui.openPopup("EditorPaletteEdit");
/* 467 */     } else if (clickedBlockPopupOpen >= 0) {
/* 468 */       editorPalettePopupType = clickedBlockPopupOpen;
/* 469 */       ImGui.openPopup("EditorPaletteEdit");
/* 470 */     } else if (isWindowHovered && ImGui.isMouseClicked(1) && ImGui.getMousePosY() > y && ImGui.getMousePosY() < maxY) {
/* 471 */       editorPalettePopupType = -2;
/* 472 */       ImGui.openPopup("EditorPaletteEdit");
/*     */     } 
/*     */     
/* 475 */     String quoted = "'" + palette.getName() + "'";
/*     */     
/* 477 */     float width = (256.0F - ImGui.getStyle().getItemSpacingX()) / 2.0F;
/* 478 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/* 479 */     boolean firstOpen = renderEditPopup(palette, blockList, quoted);
/*     */     
/* 481 */     renderRenameModal(palette, quoted, width, firstOpen, center);
/* 482 */     renderConfirmDeleteModal(palette, quoted, width, center);
/* 483 */     renderAddBlockModal(palette, blockList, quoted, center);
/* 484 */     renderAddCategoryModal(palette, width, firstOpen, center);
/*     */     
/* 486 */     ImGui.popID();
/*     */   }
/*     */   
/*     */   private static boolean renderEditPopup(EditorPalette palette, BlockList blockList, String quoted) {
/* 490 */     int operation = -1;
/*     */     
/* 492 */     if (ImGuiHelper.beginPopup("EditorPaletteEdit")) {
/* 493 */       if (editorPalettePopupType == -1) {
/* 494 */         ImGui.text(palette.getName());
/* 495 */         ImGui.separator();
/* 496 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.add_new_block"))) operation = 0; 
/* 497 */         if (ImGui.beginMenu(AxiomI18n.get("axiom.editorui.window.palette.add_new_category"))) {
/* 498 */           if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.before", new Object[] { quoted }))) operation = 1; 
/* 499 */           if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.child_of", new Object[] { quoted }))) operation = 2; 
/* 500 */           if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.after", new Object[] { quoted }))) operation = 3; 
/* 501 */           ImGui.endMenu();
/*     */         } 
/* 503 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.rename", new Object[] { quoted }))) operation = 4; 
/* 504 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.delete", new Object[] { quoted }))) operation = 5; 
/* 505 */       } else if (editorPalettePopupType == -2) {
/* 506 */         ImGui.text(palette.getName());
/* 507 */         ImGui.separator();
/* 508 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.add_new_block"))) operation = 0; 
/* 509 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.add_new_category"))) operation = 2; 
/*     */       } else {
/* 511 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.add_new_block"))) operation = 0; 
/* 512 */         if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.window.palette.remove_block"))) palette.removeBlock(editorPalettePopupType);
/*     */       
/*     */       } 
/*     */       
/* 516 */       ImGui.endPopup();
/*     */     } 
/*     */     
/* 519 */     switch (operation) {
/*     */       case 0:
/* 521 */         blockList.search("");
/* 522 */         selectBlockWidget.open(); break;
/*     */       case 1: case 2:
/*     */       case 3:
/* 525 */         editorPaletteInsertCategoryOffset = EditorPalette.OFFSET_AS_LAST_CHILD;
/* 526 */         if (operation == 1) editorPaletteInsertCategoryOffset = EditorPalette.OFFSET_PREVIOUS; 
/* 527 */         if (operation == 3) editorPaletteInsertCategoryOffset = EditorPalette.OFFSET_NEXT;
/*     */         
/* 529 */         editorPaletteNameBuffer.set("");
/* 530 */         ImGui.openPopup("###EditorPaletteAddCategory");
/*     */         break;
/*     */       case 4:
/* 533 */         editorPaletteNameBuffer.set(palette.getName());
/* 534 */         ImGui.openPopup("###EditorPaletteRename");
/*     */         break;
/*     */       case 5:
/* 537 */         ImGui.openPopup("###EditorPaletteDeleteConfirm");
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 542 */     return (operation >= 0);
/*     */   }
/*     */   
/*     */   private static void renderRenameModal(EditorPalette palette, String quoted, float width, boolean firstOpen, ImVec2 center) {
/* 546 */     ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 547 */     String rename = AxiomI18n.get("axiom.editorui.window.palette.rename", new Object[] { quoted });
/* 548 */     if (ImGuiHelper.beginPopupModalCloseable(rename + "###EditorPaletteRename", 320)) {
/* 549 */       String error = AxiomI18n.get("axiom.widget.error");
/*     */       
/* 551 */       ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 552 */       if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameHashtag", 64)) {
/* 553 */         ImGui.textColored(-16776961, AxiomI18n.get("axiom.editorui.window.palette.invalid_name_contains_hash"));
/* 554 */         if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 555 */           firstOpen = true;
/* 556 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 558 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/*     */       
/* 561 */       ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 562 */       if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameDuplicate", 64)) {
/* 563 */         String message = AxiomI18n.get("axiom.editorui.window.palette.invalid_name_duplicate", new Object[] {
/* 564 */               ImGuiHelper.getString(editorPaletteNameBuffer) });
/* 565 */         ImGui.textColored(-16776961, message);
/* 566 */         if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 567 */           firstOpen = true;
/* 568 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 570 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/*     */       
/* 573 */       ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 574 */       if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameBlank", 64)) {
/* 575 */         ImGui.textColored(-16776961, AxiomI18n.get("axiom.editorui.window.palette.invalid_name_blank"));
/* 576 */         if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 577 */           firstOpen = true;
/* 578 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 580 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/*     */       
/* 583 */       if (firstOpen) ImGui.setKeyboardFocusHere(); 
/* 584 */       ImGui.inputText("###Name", editorPaletteNameBuffer, firstOpen ? 16 : 0);
/* 585 */       if (ImGui.button(AxiomI18n.get("axiom.widget.confirm"), width, 0.0F) || EditorUI.getIO().getNavInputs(2) != 0.0F) {
/* 586 */         String value = ImGuiHelper.getString(editorPaletteNameBuffer).trim();
/* 587 */         if (value.equals(palette.getName())) {
/* 588 */           ImGui.closeCurrentPopup();
/* 589 */         } else if (value.isBlank()) {
/* 590 */           ImGui.openPopup("###InvalidNameBlank");
/* 591 */         } else if (value.contains("#")) {
/* 592 */           ImGui.openPopup("###InvalidNameHashtag");
/* 593 */         } else if (palette.rename(value)) {
/* 594 */           ImGui.closeCurrentPopup();
/*     */         } else {
/* 596 */           ImGui.openPopup("###InvalidNameDuplicate");
/*     */         } 
/*     */       } 
/*     */       
/* 600 */       ImGui.sameLine();
/* 601 */       if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"), width, 0.0F)) ImGui.closeCurrentPopup();
/*     */       
/* 603 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void renderConfirmDeleteModal(EditorPalette palette, String quoted, float width, ImVec2 center) {
/* 608 */     ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 609 */     String delete = AxiomI18n.get("axiom.editorui.window.palette.delete", new Object[] { quoted });
/* 610 */     if (ImGuiHelper.beginPopupModalCloseable(delete + "###EditorPaletteDeleteConfirm", 64)) {
/* 611 */       ImGui.text(AxiomI18n.get("axiom.editorui.window.palette.are_you_sure_delete", new Object[] { palette.getName() }));
/* 612 */       if (palette.getSubcategoryCount() > 0) {
/* 613 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.palette.this_will_delete_children", new Object[] { Integer.valueOf(palette.getSubcategoryCount()) }));
/*     */       }
/* 615 */       ImGui.text(AxiomI18n.get("axiom.editorui.window.palette.cannot_be_undone"));
/*     */       
/* 617 */       if (ImGui.button(AxiomI18n.get("axiom.widget.confirm"), width, 0.0F)) {
/* 618 */         palette.remove();
/* 619 */         ImGui.closeCurrentPopup();
/*     */       } 
/*     */       
/* 622 */       ImGui.sameLine();
/* 623 */       if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"), width, 0.0F)) ImGui.closeCurrentPopup();
/*     */       
/* 625 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void renderAddBlockModal(EditorPalette palette, BlockList blockList, String quoted, ImVec2 center) {
/* 630 */     ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 631 */     selectBlockWidget.render(AxiomI18n.get("axiom.editorui.window.palette.add_block_to", new Object[] { quoted }), blockList);
/* 632 */     CustomBlockState state = selectBlockWidget.getResultState();
/* 633 */     if (state == null)
/*     */       return; 
/* 635 */     if (editorPalettePopupType >= 0) {
/* 636 */       palette.addBlock(editorPalettePopupType + 1, state);
/*     */     } else {
/* 638 */       palette.addBlock(state);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void renderAddCategoryModal(EditorPalette palette, float width, boolean firstOpen, ImVec2 center) {
/* 643 */     String addNewCategory = AxiomI18n.get("axiom.editorui.window.palette.add_new_category");
/* 644 */     ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 645 */     if (ImGuiHelper.beginPopupModalCloseable(addNewCategory + "###EditorPaletteAddCategory", 64)) {
/* 646 */       String error = AxiomI18n.get("axiom.widget.error");
/*     */       
/* 648 */       ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 649 */       if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameHashtag", 64)) {
/* 650 */         ImGui.textColored(-16776961, AxiomI18n.get("axiom.editorui.window.palette.invalid_name_contains_hash"));
/* 651 */         if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 652 */           firstOpen = true;
/* 653 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 655 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/*     */       
/* 658 */       ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 659 */       if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameDuplicate", 64)) {
/* 660 */         String message = AxiomI18n.get("axiom.editorui.window.palette.invalid_name_duplicate", new Object[] {
/* 661 */               ImGuiHelper.getString(editorPaletteNameBuffer) });
/* 662 */         ImGui.textColored(-16776961, message);
/* 663 */         if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 664 */           firstOpen = true;
/* 665 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 667 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/*     */       
/* 670 */       ImGui.setNextWindowPos(center.x, center.y, 8, 0.5F, 0.5F);
/* 671 */       if (ImGuiHelper.beginPopupModalCloseable(error + "###InvalidNameBlank", 64)) {
/* 672 */         ImGui.textColored(-16776961, AxiomI18n.get("axiom.editorui.window.palette.invalid_name_blank"));
/* 673 */         if (ImGui.button(AxiomI18n.get("axiom.widget.ok"))) {
/* 674 */           firstOpen = true;
/* 675 */           ImGui.closeCurrentPopup();
/*     */         } 
/* 677 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/*     */       
/* 680 */       if (firstOpen) ImGui.setKeyboardFocusHere(); 
/* 681 */       ImGui.inputText("###Name", editorPaletteNameBuffer, firstOpen ? 16 : 0);
/* 682 */       if (ImGui.button(AxiomI18n.get("axiom.widget.confirm"), width, 0.0F) || EditorUI.getIO().getNavInputs(2) != 0.0F) {
/* 683 */         String name = ImGuiHelper.getString(editorPaletteNameBuffer);
/*     */ 
/*     */         
/* 686 */         if (name.isBlank())
/* 687 */         { ImGui.openPopup("###InvalidNameBlank"); }
/* 688 */         else if (name.contains("#"))
/* 689 */         { ImGui.openPopup("###InvalidNameHashtag"); }
/* 690 */         else { EditorPalette subcategory; if ((subcategory = palette.createSubcategory(name, editorPaletteInsertCategoryOffset)) != null) {
/* 691 */             subcategory.addBlock((CustomBlockState)class_2246.field_10340.method_9564());
/* 692 */             ImGui.closeCurrentPopup();
/*     */           } else {
/* 694 */             ImGui.openPopup("###InvalidNameDuplicate");
/*     */           }  }
/*     */       
/*     */       } 
/* 698 */       ImGui.sameLine();
/* 699 */       if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"), width, 0.0F)) ImGui.closeCurrentPopup();
/*     */       
/* 701 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Object editorPaletteDragDrop(ButtonSpacingSpec spec, float currentX, float currentY, boolean extend) {
/* 706 */     Object returnValue = null;
/*     */     
/* 708 */     int buttonSize = (int)(32.0F * EditorUI.getUiScale());
/*     */     
/* 710 */     ImVec2 cursorPos = ImGui.getCursorScreenPos();
/* 711 */     ImGui.setCursorScreenPos(currentX + 16.0F, currentY - spec.spacingY() / 2.0F);
/* 712 */     ImGui.dummy(extend ? ImGui.getContentRegionAvailX() : (buttonSize + spec.spacingX()), buttonSize + spec.spacingY());
/* 713 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7);
/*     */     
/* 715 */     if (ImGui.beginDragDropTarget()) {
/* 716 */       DragDropPayloads.PaletteBlock data = (DragDropPayloads.PaletteBlock)ImGui.acceptDragDropPayload(DragDropPayloads.PaletteBlock.class, 3072);
/* 717 */       if (data != null) {
/* 718 */         ImGui.getWindowDrawList().addRect(currentX + buttonSize + spec.spacingX() / 2.0F, currentY - 2.0F, currentX + buttonSize + 1.0F + spec
/* 719 */             .spacingX() / 2.0F, currentY + buttonSize + 3.0F, ImGui.getColorU32(50));
/* 720 */         if (ImGui.isMouseReleased(0)) {
/* 721 */           returnValue = data;
/*     */         }
/*     */       } else {
/* 724 */         returnValue = ImGuiHelper.blockStateDragDropTargetInner(() -> ImGui.getWindowDrawList().addRect(currentX + buttonSize + spec.spacingX() / 2.0F, currentY - 2.0F, currentX + buttonSize + 1.0F + spec.spacingX() / 2.0F, currentY + buttonSize + 3.0F, ImGui.getColorU32(50)));
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 729 */       ImGui.endDragDropTarget();
/*     */     } 
/*     */     
/* 732 */     ImGui.setCursorScreenPos(cursorPos.x, cursorPos.y);
/* 733 */     return returnValue;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\PaletteWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */