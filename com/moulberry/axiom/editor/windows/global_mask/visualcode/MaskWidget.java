/*    */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*    */ 
/*    */ import com.moulberry.axiom.utils.BooleanWrapper;
/*    */ import imgui.ImGui;
/*    */ import java.util.concurrent.ThreadLocalRandom;
/*    */ 
/*    */ 
/*    */ public abstract class MaskWidget
/*    */ {
/*    */   private MaskWidgetWithChildren parent;
/*    */   private boolean dragging = false;
/* 12 */   protected final int randomId = ThreadLocalRandom.current().nextInt();
/*    */ 
/*    */   
/*    */   public abstract MaskWidget copy();
/*    */   
/*    */   public void render(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/* 18 */     ImGui.pushID(this.randomId);
/* 19 */     doRender(allowDragDropSource, allowDragDropTarget);
/* 20 */     ImGui.popID();
/*    */   }
/*    */   protected abstract void doRender(boolean paramBoolean, BooleanWrapper paramBooleanWrapper);
/*    */   public MaskWidgetWithChildren parent() {
/* 24 */     return this.parent;
/*    */   }
/*    */   
/*    */   public void parent(MaskWidgetWithChildren parent) {
/* 28 */     this.parent = parent;
/*    */   }
/*    */   
/*    */   public boolean isDragging() {
/* 32 */     return this.dragging;
/*    */   }
/*    */   
/*    */   public void setDragging(boolean dragging) {
/* 36 */     this.dragging = dragging;
/*    */   }
/*    */   
/*    */   public static int makeSlightlyLighter(int argb) {
/* 40 */     int alpha = argb >> 24 & 0xFF;
/* 41 */     int red = argb >> 16 & 0xFF;
/* 42 */     int green = argb >> 8 & 0xFF;
/* 43 */     int blue = argb & 0xFF;
/*    */     
/* 45 */     alpha = Math.min(255, alpha * 7 / 6);
/* 46 */     red = Math.min(255, red * 7 / 6);
/* 47 */     green = Math.min(255, green * 7 / 6);
/* 48 */     blue = Math.min(255, blue * 7 / 6);
/*    */     
/* 50 */     return alpha << 24 | red << 8 | green << 16 | blue;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\MaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */