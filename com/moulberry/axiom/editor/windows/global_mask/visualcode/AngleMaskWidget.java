/*     */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*     */ 
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import imgui.ImGui;
/*     */ 
/*     */ 
/*     */ public class AngleMaskWidget
/*     */   extends MaskWidget
/*     */ {
/*  13 */   private final int[] value = new int[] { 0 };
/*  14 */   private final int[] range = new int[] { 20 };
/*     */   
/*     */   public AngleMaskWidget(int angle, int range) {
/*  17 */     this.value[0] = angle;
/*  18 */     this.range[0] = range;
/*     */   }
/*     */ 
/*     */   
/*     */   public AngleMaskWidget() {}
/*     */ 
/*     */   
/*     */   public MaskWidget copy() {
/*  26 */     return new AngleMaskWidget(this.value[0], this.range[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void doRender(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/*  31 */     int height = (int)ImGui.getFrameHeight() * 2;
/*     */     
/*  33 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_angle") + " =", 0.0F, height);
/*  34 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/*  35 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/*  36 */       ToolMaskWindow.setDragDroppingWidget(this);
/*  37 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/*  40 */     boolean changed = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     int buttonCol = ImGui.getColorU32(21);
/*     */ 
/*     */     
/*  58 */     ImGui.sameLine();
/*  59 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*  60 */     ImGui.beginGroup();
/*     */     
/*  62 */     ImGuiHelper.pushStyleColor(23, buttonCol);
/*  63 */     ImGuiHelper.pushStyleColor(22, buttonCol);
/*  64 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_angle"), 64.0F, height - ImGui.getFrameHeight());
/*  65 */     ImGuiHelper.tooltip(AxiomI18n.get("axiom.mask.angle.angle_tooltip"));
/*  66 */     ImGuiHelper.popStyleColor(2);
/*     */     
/*  68 */     ImGui.setNextItemWidth(64.0F);
/*  69 */     ImGui.setCursorPosY(ImGui.getCursorPosY() - ImGui.getStyle().getItemSpacingY());
/*  70 */     if (ImGuiHelper.inputInt("##Angle", this.value)) {
/*  71 */       changed = true;
/*     */     }
/*  73 */     ImGui.endGroup();
/*     */ 
/*     */     
/*  76 */     ImGui.sameLine();
/*  77 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*  78 */     ImGui.beginGroup();
/*     */     
/*  80 */     ImGuiHelper.pushStyleColor(23, buttonCol);
/*  81 */     ImGuiHelper.pushStyleColor(22, buttonCol);
/*  82 */     ImGui.button(AxiomI18n.get("axiom.mask.angle.range"), 64.0F, height - ImGui.getFrameHeight());
/*  83 */     ImGuiHelper.tooltip(AxiomI18n.get("axiom.mask.angle.range_tooltip"));
/*  84 */     ImGuiHelper.popStyleColor(2);
/*     */     
/*  86 */     ImGui.setNextItemWidth(64.0F);
/*  87 */     ImGui.setCursorPosY(ImGui.getCursorPosY() - ImGui.getStyle().getItemSpacingY());
/*  88 */     if (ImGuiHelper.inputInt("##RangeInput", this.range)) {
/*  89 */       changed = true;
/*     */     }
/*  91 */     ImGui.endGroup();
/*     */     
/*  93 */     if (changed) {
/*  94 */       ToolMaskWindow.markDirty(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public int getAngle() {
/*  99 */     return this.value[0];
/*     */   }
/*     */   
/*     */   public int getRange() {
/* 103 */     return this.range[0];
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\AngleMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */