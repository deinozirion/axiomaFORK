/*    */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*    */ 
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*    */ import com.moulberry.axiom.utils.BooleanWrapper;
/*    */ import imgui.ImGui;
/*    */ import java.util.Locale;
/*    */ import net.minecraft.class_2350;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CoordMaskWidget
/*    */   extends MaskWidget
/*    */ {
/* 16 */   private static final String[] COMPARISON_TYPES = new String[] { "=", "!=", "<", ">", "<=", ">=" };
/* 17 */   private class_2350.class_2351 axis = class_2350.class_2351.field_11052;
/* 18 */   private final int[] comparisonType = new int[] { 0 };
/* 19 */   private final int[] value = new int[] { 62 };
/*    */   
/*    */   public CoordMaskWidget(class_2350.class_2351 axis, int yLevel, int comparison) {
/* 22 */     this.axis = axis;
/* 23 */     this.value[0] = yLevel;
/* 24 */     this.comparisonType[0] = comparison;
/*    */   }
/*    */ 
/*    */   
/*    */   public CoordMaskWidget() {}
/*    */ 
/*    */   
/*    */   public MaskWidget copy() {
/* 32 */     return new CoordMaskWidget(this.axis, this.value[0], this.comparisonType[0]);
/*    */   }
/*    */ 
/*    */   
/*    */   public void doRender(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/* 37 */     ImGui.button(this.axis.method_10174().toUpperCase(Locale.ROOT), 0.0F, ImGui.getFrameHeight());
/* 38 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/* 39 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/* 40 */       ToolMaskWindow.setDragDroppingWidget(this);
/* 41 */       ImGui.endDragDropSource();
/*    */     } 
/*    */     
/* 44 */     ImGui.sameLine();
/* 45 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/* 46 */     ImGui.setNextItemWidth(ImGuiHelper.calcTextWidth(COMPARISON_TYPES[this.comparisonType[0]]) + 
/* 47 */         ImGui.getStyle().getFramePaddingX() * 2.0F);
/*    */     
/* 49 */     ImGuiHelper.pushStyleColor(7, MaskWidget.makeSlightlyLighter(ImGui.getColorU32(7)));
/* 50 */     ImGuiHelper.pushStyleColor(9, MaskWidget.makeSlightlyLighter(ImGui.getColorU32(9)));
/* 51 */     ImGuiHelper.pushStyleColor(8, MaskWidget.makeSlightlyLighter(ImGui.getColorU32(8)));
/* 52 */     if (ImGuiHelper.combo("###ComparisonCombo", this.comparisonType, COMPARISON_TYPES, 32)) {
/* 53 */       ToolMaskWindow.markDirty(this);
/*    */     }
/* 55 */     ImGuiHelper.popStyleColor(3);
/*    */     
/* 57 */     ImGui.sameLine();
/* 58 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/* 59 */     ImGui.setNextItemWidth(64.0F);
/* 60 */     if (ImGuiHelper.inputInt("##Input", this.value)) {
/* 61 */       ToolMaskWindow.markDirty(this);
/*    */     }
/*    */   }
/*    */   
/*    */   public class_2350.class_2351 getAxis() {
/* 66 */     return this.axis;
/*    */   }
/*    */   
/*    */   public int getComparisonType() {
/* 70 */     return this.comparisonType[0];
/*    */   }
/*    */   
/*    */   public int getYValue() {
/* 74 */     return this.value[0];
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\CoordMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */