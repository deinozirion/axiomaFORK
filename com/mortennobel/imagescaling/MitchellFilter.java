/*    */ package com.mortennobel.imagescaling;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class MitchellFilter
/*    */   implements ResampleFilter
/*    */ {
/*    */   private static final float B = 0.33333334F;
/*    */   private static final float C = 0.33333334F;
/*    */   
/*    */   public float getSamplingRadius() {
/* 18 */     return 2.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public final float apply(float value) {
/* 23 */     if (value < 0.0F)
/*    */     {
/* 25 */       value = -value;
/*    */     }
/* 27 */     float tt = value * value;
/* 28 */     if (value < 1.0F) {
/*    */       
/* 30 */       value = 7.0F * value * tt + -12.0F * tt + 5.3333335F;
/*    */ 
/*    */       
/* 33 */       return value / 6.0F;
/*    */     } 
/*    */     
/* 36 */     if (value < 2.0F) {
/*    */       
/* 38 */       value = -2.3333333F * value * tt + 12.0F * tt + -20.0F * value + 10.666667F;
/*    */ 
/*    */ 
/*    */       
/* 42 */       return value / 6.0F;
/*    */     } 
/*    */ 
/*    */     
/* 46 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 51 */     return "BSpline";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\MitchellFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */