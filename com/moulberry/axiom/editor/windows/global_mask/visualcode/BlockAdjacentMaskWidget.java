/*    */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*    */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import com.moulberry.axiom.utils.BooleanWrapper;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2246;
/*    */ 
/*    */ public class BlockAdjacentMaskWidget
/*    */   extends MaskWidget
/*    */ {
/* 15 */   private final BlockConditionWidget blockConditionWidget = new BlockConditionWidget(class_2246.field_10340);
/*    */ 
/*    */   
/*    */   public BlockAdjacentMaskWidget() {}
/*    */   
/*    */   public BlockAdjacentMaskWidget(BlockConditionWidget.BlockConditionState state) {
/* 21 */     this.blockConditionWidget.revertState(state);
/*    */   }
/*    */ 
/*    */   
/*    */   public MaskWidget copy() {
/* 26 */     return new BlockAdjacentMaskWidget(this.blockConditionWidget.createState());
/*    */   }
/*    */ 
/*    */   
/*    */   public void doRender(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/* 31 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_adjacent") + " =", 0.0F, (int)(52.0F * EditorUI.getUiScale()));
/* 32 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 33 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/* 34 */       ToolMaskWindow.setDragDroppingWidget(this);
/* 35 */       ImGui.endDragDropSource();
/*    */     } 
/*    */     
/* 38 */     ImGui.sameLine();
/* 39 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/* 40 */     boolean changed = this.blockConditionWidget.renderBlockSwitcher(EditorUI.getBlockList(), "From", allowDragDropTarget);
/*    */     
/* 42 */     if (this.blockConditionWidget.hasEditableProperties()) {
/* 43 */       ImGui.sameLine();
/* 44 */       ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*    */       
/* 46 */       if (ImGui.button(" * ", 0.0F, (int)(52.0F * EditorUI.getUiScale()))) {
/* 47 */         ImGui.openPopup("##Properties");
/*    */       }
/*    */       
/* 50 */       if (ImGui.beginPopup("##Properties")) {
/* 51 */         ImGui.textDisabled(AxiomI18n.get("axiom.widget.block_properties"));
/* 52 */         changed |= this.blockConditionWidget.renderPropertySettings("From", false).changed();
/* 53 */         ImGui.endPopup();
/*    */       } 
/*    */     } 
/*    */     
/* 57 */     if (changed) {
/* 58 */       ToolMaskWindow.markDirty(this);
/*    */     }
/*    */   }
/*    */   
/*    */   public BlockCondition createCondition() {
/* 63 */     return this.blockConditionWidget.createCondition();
/*    */   }
/*    */   
/*    */   public BlockConditionWidget.BlockConditionState createState() {
/* 67 */     return this.blockConditionWidget.createState();
/*    */   }
/*    */   
/*    */   public void revertState(BlockConditionWidget.BlockConditionState state) {
/* 71 */     this.blockConditionWidget.revertState(state);
/* 72 */     ToolMaskWindow.markDirty(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\BlockAdjacentMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */