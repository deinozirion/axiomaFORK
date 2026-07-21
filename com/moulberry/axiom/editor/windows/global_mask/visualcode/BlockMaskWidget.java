/*    */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*    */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import com.moulberry.axiom.utils.BooleanWrapper;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2246;
/*    */ 
/*    */ public class BlockMaskWidget
/*    */   extends MaskWidget
/*    */ {
/*    */   private final BlockConditionWidget blockConditionWidget;
/*    */   
/*    */   public BlockMaskWidget() {
/* 19 */     this.blockConditionWidget = new BlockConditionWidget(class_2246.field_10340);
/*    */   }
/*    */   
/*    */   public BlockMaskWidget(CustomBlock customBlock) {
/* 23 */     this.blockConditionWidget = new BlockConditionWidget(customBlock);
/*    */   }
/*    */   
/*    */   public BlockMaskWidget(BlockConditionWidget.BlockConditionState state) {
/* 27 */     this.blockConditionWidget = new BlockConditionWidget(class_2246.field_10340);
/* 28 */     this.blockConditionWidget.revertState(state);
/*    */   }
/*    */ 
/*    */   
/*    */   public MaskWidget copy() {
/* 33 */     return new BlockMaskWidget(this.blockConditionWidget.createState());
/*    */   }
/*    */ 
/*    */   
/*    */   public void doRender(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/* 38 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_block") + " =", 0.0F, (int)(52.0F * EditorUI.getUiScale()));
/* 39 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 40 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/* 41 */       ToolMaskWindow.setDragDroppingWidget(this);
/* 42 */       ImGui.endDragDropSource();
/*    */     } 
/*    */     
/* 45 */     ImGui.sameLine();
/* 46 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/* 47 */     boolean changed = this.blockConditionWidget.renderBlockSwitcher(EditorUI.getBlockList(), "From", allowDragDropTarget);
/*    */     
/* 49 */     if (this.blockConditionWidget.hasEditableProperties()) {
/* 50 */       ImGui.sameLine();
/* 51 */       ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*    */       
/* 53 */       if (ImGui.button(" * ", 0.0F, (int)(52.0F * EditorUI.getUiScale()))) {
/* 54 */         ImGui.openPopup("##Properties");
/*    */       }
/*    */       
/* 57 */       if (ImGui.beginPopup("##Properties")) {
/* 58 */         ImGui.textDisabled(AxiomI18n.get("axiom.widget.block_properties"));
/* 59 */         changed |= this.blockConditionWidget.renderPropertySettings("From", false).changed();
/* 60 */         ImGui.endPopup();
/*    */       } 
/*    */     } 
/*    */     
/* 64 */     if (changed) {
/* 65 */       ToolMaskWindow.markDirty(this);
/*    */     }
/*    */   }
/*    */   
/*    */   public BlockCondition createCondition() {
/* 70 */     return this.blockConditionWidget.createCondition();
/*    */   }
/*    */   
/*    */   public BlockConditionWidget.BlockConditionState createState() {
/* 74 */     return this.blockConditionWidget.createState();
/*    */   }
/*    */   
/*    */   public void revertState(BlockConditionWidget.BlockConditionState state) {
/* 78 */     this.blockConditionWidget.revertState(state);
/* 79 */     ToolMaskWindow.markDirty(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\BlockMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */