/*    */ package com.jhlabs.image;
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
/*    */ public class RescaleFilter
/*    */   extends TransferFilter
/*    */ {
/*    */   static final long serialVersionUID = -2724874183243154495L;
/* 26 */   private float scale = 1.0F;
/*    */   
/*    */   protected float transferFunction(float v) {
/* 29 */     return PixelUtils.clamp((int)(v * this.scale));
/*    */   }
/*    */   
/*    */   public void setScale(float scale) {
/* 33 */     this.scale = scale;
/* 34 */     this.initialized = false;
/*    */   }
/*    */   
/*    */   public float getScale() {
/* 38 */     return this.scale;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 42 */     return "Colors/Rescale...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\RescaleFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */