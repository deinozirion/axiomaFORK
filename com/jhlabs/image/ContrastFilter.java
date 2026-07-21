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
/*    */ public class ContrastFilter
/*    */   extends TransferFilter
/*    */ {
/* 24 */   private float brightness = 1.0F;
/* 25 */   private float contrast = 1.0F;
/*    */   
/*    */   protected float transferFunction(float f) {
/* 28 */     f *= this.brightness;
/* 29 */     f = (f - 0.5F) * this.contrast + 0.5F;
/* 30 */     return f;
/*    */   }
/*    */   
/*    */   public void setBrightness(float brightness) {
/* 34 */     this.brightness = brightness;
/* 35 */     this.initialized = false;
/*    */   }
/*    */   
/*    */   public float getBrightness() {
/* 39 */     return this.brightness;
/*    */   }
/*    */   
/*    */   public void setContrast(float contrast) {
/* 43 */     this.contrast = contrast;
/* 44 */     this.initialized = false;
/*    */   }
/*    */   
/*    */   public float getContrast() {
/* 48 */     return this.contrast;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 52 */     return "Colors/Contrast...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ContrastFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */