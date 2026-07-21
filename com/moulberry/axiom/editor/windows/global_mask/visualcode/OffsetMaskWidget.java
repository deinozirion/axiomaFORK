/*    */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*    */ 
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import imgui.ImGui;
/*    */ 
/*    */ public class OffsetMaskWidget
/*    */   extends MaskWidgetWithChildren {
/* 10 */   private final int[] offsetX = new int[] { 0 };
/* 11 */   private final int[] offsetY = new int[] { 0 };
/* 12 */   private final int[] offsetZ = new int[] { 0 };
/*    */   
/*    */   public OffsetMaskWidget(int offsetX, int offsetY, int offsetZ) {
/* 15 */     super(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_offset"), 1);
/* 16 */     this.offsetX[0] = offsetX;
/* 17 */     this.offsetY[0] = offsetY;
/* 18 */     this.offsetZ[0] = offsetZ;
/*    */   }
/*    */ 
/*    */   
/*    */   public MaskWidget copy() {
/* 23 */     OffsetMaskWidget widget = new OffsetMaskWidget(this.offsetX[0], this.offsetY[0], this.offsetZ[0]);
/* 24 */     for (MaskWidget child : this.children) {
/* 25 */       widget.addChild(-1, child.copy());
/*    */     }
/* 27 */     return widget;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void renderExtra() {
/* 32 */     ImGui.sameLine();
/* 33 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*    */     
/* 35 */     ImGui.setNextItemWidth(30.0F);
/* 36 */     boolean changed = ImGuiHelper.inputInt("##OffsetX", this.offsetX);
/*    */     
/* 38 */     ImGui.sameLine();
/* 39 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*    */     
/* 41 */     ImGui.setNextItemWidth(30.0F);
/* 42 */     changed |= ImGuiHelper.inputInt("##OffsetY", this.offsetY);
/*    */     
/* 44 */     ImGui.sameLine();
/* 45 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*    */     
/* 47 */     ImGui.setNextItemWidth(30.0F);
/* 48 */     changed |= ImGuiHelper.inputInt("##OffsetZ", this.offsetZ);
/*    */     
/* 50 */     if (changed) {
/* 51 */       ToolMaskWindow.markDirty(this);
/*    */     }
/*    */   }
/*    */   
/*    */   public int getOffsetX() {
/* 56 */     return this.offsetX[0];
/*    */   }
/*    */   
/*    */   public int getOffsetY() {
/* 60 */     return this.offsetY[0];
/*    */   }
/*    */   
/*    */   public int getOffsetZ() {
/* 64 */     return this.offsetZ[0];
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\OffsetMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */