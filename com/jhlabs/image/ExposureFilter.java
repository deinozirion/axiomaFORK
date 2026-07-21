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
/*    */ public class ExposureFilter
/*    */   extends TransferFilter
/*    */ {
/* 24 */   private float exposure = 1.0F;
/*    */   
/*    */   protected float transferFunction(float f) {
/* 27 */     return 1.0F - (float)Math.exp((-f * this.exposure));
/*    */   }
/*    */   
/*    */   public void setExposure(float exposure) {
/* 31 */     this.exposure = exposure;
/* 32 */     this.initialized = false;
/*    */   }
/*    */   
/*    */   public float getExposure() {
/* 36 */     return this.exposure;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 40 */     return "Colors/Exposure...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ExposureFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */