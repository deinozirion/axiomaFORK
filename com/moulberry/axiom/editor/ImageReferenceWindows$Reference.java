/*    */ package com.moulberry.axiom.editor;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_1043;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class Reference
/*    */ {
/* 27 */   private final UUID uuid = UUID.randomUUID();
/*    */   private final class_1043 texture;
/*    */   private float lastWidth;
/*    */   private boolean showInGameUI;
/*    */   private boolean borderless;
/* 32 */   private float[] opacity = new float[] { 1.0F };
/*    */   
/*    */   private boolean hasCalculatedCorner = false;
/*    */   private float cornerX;
/*    */   private float cornerY;
/*    */   private float pivotX;
/*    */   private float pivotY;
/*    */   
/*    */   private Reference(class_1043 texture, float lastWidth, boolean showInGameUI, boolean borderless) {
/* 41 */     this.texture = texture;
/* 42 */     this.lastWidth = lastWidth;
/* 43 */     this.showInGameUI = showInGameUI;
/* 44 */     this.borderless = borderless;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\ImageReferenceWindows$Reference.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */