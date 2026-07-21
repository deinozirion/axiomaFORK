/*    */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*    */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import com.moulberry.axiom.utils.BooleanWrapper;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2246;
/*    */ 
/*    */ 
/*    */ public class BlockNearMaskWidget
/*    */   extends MaskWidget
/*    */ {
/* 17 */   private final BlockConditionWidget blockConditionWidget = new BlockConditionWidget(class_2246.field_10340);
/* 18 */   private final int[] radius = new int[] { 1 };
/*    */ 
/*    */   
/*    */   public BlockNearMaskWidget() {}
/*    */   
/*    */   public BlockNearMaskWidget(BlockConditionWidget.BlockConditionState state, int radius) {
/* 24 */     this.blockConditionWidget.revertState(state);
/* 25 */     this.radius[0] = radius;
/*    */   }
/*    */ 
/*    */   
/*    */   public MaskWidget copy() {
/* 30 */     return new BlockNearMaskWidget(this.blockConditionWidget.createState(), this.radius[0]);
/*    */   }
/*    */ 
/*    */   
/*    */   public void doRender(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/* 35 */     int height = (int)(52.0F * EditorUI.getUiScale());
/*    */     
/* 37 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_near") + " =", 0.0F, height);
/* 38 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 39 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/* 40 */       ToolMaskWindow.setDragDroppingWidget(this);
/* 41 */       ImGui.endDragDropSource();
/*    */     } 
/*    */     
/* 44 */     ImGui.sameLine();
/* 45 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/* 46 */     boolean changed = this.blockConditionWidget.renderBlockSwitcher(EditorUI.getBlockList(), "From", allowDragDropTarget);
/*    */     
/* 48 */     if (this.blockConditionWidget.hasEditableProperties()) {
/* 49 */       ImGui.sameLine();
/* 50 */       ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*    */       
/* 52 */       if (ImGui.button(" * ", 0.0F, (int)(52.0F * EditorUI.getUiScale()))) {
/* 53 */         ImGui.openPopup("##Properties");
/*    */       }
/*    */       
/* 56 */       if (ImGui.beginPopup("##Properties")) {
/* 57 */         ImGui.textDisabled(AxiomI18n.get("axiom.widget.block_properties"));
/* 58 */         changed |= this.blockConditionWidget.renderPropertySettings("From", false).changed();
/* 59 */         ImGui.endPopup();
/*    */       } 
/*    */     } 
/*    */     
/* 63 */     ImGui.sameLine();
/* 64 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/* 65 */     ImGui.beginGroup();
/*    */     
/* 67 */     int buttonCol = ImGui.getColorU32(21);
/* 68 */     ImGuiHelper.pushStyleColor(23, buttonCol);
/* 69 */     ImGuiHelper.pushStyleColor(22, buttonCol);
/* 70 */     ImGui.button(AxiomI18n.get("axiom.mask.near.radius"), 64.0F, height - ImGui.getFrameHeight());
/* 71 */     ImGuiHelper.popStyleColor(2);
/*    */     
/* 73 */     ImGui.setNextItemWidth(64.0F);
/* 74 */     ImGui.setCursorPosY(ImGui.getCursorPosY() - ImGui.getStyle().getItemSpacingY());
/* 75 */     if (ImGuiHelper.inputInt("##RadiusInput", this.radius)) {
/* 76 */       changed = true;
/*    */     }
/* 78 */     ImGui.endGroup();
/*    */     
/* 80 */     if (changed) {
/* 81 */       ToolMaskWindow.markDirty(this);
/*    */     }
/*    */   }
/*    */   
/*    */   public int getRadius() {
/* 86 */     return this.radius[0];
/*    */   }
/*    */   
/*    */   public BlockCondition createCondition() {
/* 90 */     return this.blockConditionWidget.createCondition();
/*    */   }
/*    */   
/*    */   public BlockConditionWidget.BlockConditionState createState() {
/* 94 */     return this.blockConditionWidget.createState();
/*    */   }
/*    */   
/*    */   public void revertState(BlockConditionWidget.BlockConditionState state) {
/* 98 */     this.blockConditionWidget.revertState(state);
/* 99 */     ToolMaskWindow.markDirty(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\BlockNearMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */