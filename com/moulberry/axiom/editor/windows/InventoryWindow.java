/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.github.benmanes.caffeine.cache.Cache;
/*     */ import com.github.benmanes.caffeine.cache.Caffeine;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.BlockList;
/*     */ import com.moulberry.axiom.editor.ButtonSpacingSpec;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.palette.ActiveBlockHistory;
/*     */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import imgui.ImGui;
/*     */ import java.time.Duration;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InventoryWindow
/*     */ {
/*  31 */   private static final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*     */   
/*  33 */   private static final Cache<class_1799, CustomBlockState> itemStackCache = Caffeine.newBuilder().expireAfterAccess(Duration.ofMinutes(1L)).build();
/*     */   
/*     */   public static void render(ActiveBlockHistory activeBlockHistory, BlockList blockList) {
/*  36 */     if (!EditorWindowType.INVENTORY.isOpen())
/*     */       return; 
/*  38 */     int buttonSize = (int)(28.0F * EditorUI.getUiScale());
/*     */     
/*  40 */     class_746 player = (class_310.method_1551()).field_1724;
/*  41 */     if (player == null) {
/*     */       return;
/*     */     }
/*     */     
/*  45 */     if (!Axiom.configuration.internal.dockedInventoryWithPalette && EditorWindowType.PALETTE.isOpen()) {
/*  46 */       Axiom.configuration.internal.dockedInventoryWithPalette = true;
/*     */       
/*  48 */       if (PaletteWindow.lastDockId != Integer.MIN_VALUE) {
/*  49 */         ImGui.setNextWindowDockID(PaletteWindow.lastDockId);
/*     */       }
/*     */     } 
/*     */     
/*  53 */     if (EditorWindowType.INVENTORY.begin("###Inventory", true)) {
/*  54 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.editorui.window.inventory.hotbar"));
/*     */       
/*  56 */       float availX = (float)Math.floor(ImGui.getContentRegionAvailX());
/*  57 */       availX = Math.max(availX, (buttonSize * 4));
/*     */       
/*  59 */       ButtonSpacingSpec spec = ButtonSpacingSpec.calculate(availX, buttonSize, 9, 6.0F, false);
/*     */       
/*  61 */       CustomBlockState toSetActive = null;
/*  62 */       float currentX = ImGui.getCursorPosX();
/*  63 */       float originalPositionX = currentX;
/*  64 */       float currentY = ImGui.getCursorPosY();
/*  65 */       int rowCount = 0;
/*  66 */       for (int id = 0; id < 36; id++) {
/*  67 */         class_1799 inventoryItem; if (id == 9) {
/*  68 */           ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.editorui.window.inventory.inventory"));
/*  69 */           currentX = ImGui.getCursorPosX();
/*  70 */           originalPositionX = currentX;
/*  71 */           currentY = ImGui.getCursorPosY();
/*     */           
/*  73 */           rowCount = 0;
/*     */         } 
/*     */ 
/*     */         
/*  77 */         if (EditorUI.inventoryOverrides.containsKey(id)) {
/*  78 */           inventoryItem = (class_1799)EditorUI.inventoryOverrides.get(id);
/*     */         } else {
/*  80 */           inventoryItem = player.method_31548().method_5438(id);
/*     */         } 
/*     */         
/*  83 */         CustomBlockState customBlockState = (CustomBlockState)itemStackCache.get(inventoryItem, InventoryWindow::getCustomBlockStateForItemStack);
/*     */         
/*  85 */         ImGui.setCursorPos(currentX, currentY);
/*  86 */         if (ImGuiHelper.blockStateButton(customBlockState, id, buttonSize)) {
/*  87 */           toSetActive = customBlockState;
/*     */         }
/*  89 */         if (ImGui.isItemClicked(1)) {
/*  90 */           selectBlockWidget.open(id);
/*     */         }
/*  92 */         selectBlockWidget.render(AxiomI18n.get("axiom.widget.select_block"), blockList, id);
/*  93 */         CustomBlockState result = selectBlockWidget.getResultState();
/*  94 */         if (result != null) {
/*  95 */           EditorUI.inventoryOverrides.put(id, result.getCustomBlock().axiom$asItemStack());
/*     */         }
/*     */         
/*  98 */         if (ImGui.isItemHovered()) ImGui.setMouseCursor(7);
/*     */ 
/*     */         
/* 101 */         ImGuiHelper.blockStateDragDropSource(customBlockState);
/*     */         
/* 103 */         rowCount++;
/* 104 */         if (rowCount == spec.buttonsPerRow()) {
/* 105 */           currentX = originalPositionX;
/* 106 */           currentY += buttonSize + spec.spacingY();
/* 107 */           rowCount = 0;
/*     */         } else {
/* 109 */           currentX += buttonSize + spec.spacingX();
/*     */         } 
/*     */       } 
/*     */       
/* 113 */       if (toSetActive != null) {
/* 114 */         activeBlockHistory.setActive(toSetActive);
/*     */       }
/*     */     } 
/* 117 */     EditorWindowType.INVENTORY.end();
/*     */   }
/*     */   
/*     */   private static CustomBlockState getCustomBlockStateForItemStack(class_1799 inventoryItem) {
/* 121 */     CustomBlock customBlock = ServerCustomBlocks.getFromItemStack(inventoryItem);
/* 122 */     CustomBlockState customBlockState = customBlock.axiom$defaultCustomState();
/*     */     
/* 124 */     class_2680 vanillaState = customBlockState.getVanillaState();
/* 125 */     class_2680 updatedVanillaState = ItemStackDataHelper.updateBlockStateFromTag(vanillaState, inventoryItem);
/* 126 */     if (vanillaState != updatedVanillaState) {
/* 127 */       return (CustomBlockState)updatedVanillaState;
/*     */     }
/* 129 */     return customBlockState;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\InventoryWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */