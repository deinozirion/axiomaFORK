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
/*    */ 
/*    */ final class BSplineFilter
/*    */   implements ResampleFilter
/*    */ {
/*    */   public float getSamplingRadius() {
/* 16 */     return 2.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public final float apply(float value) {
/* 21 */     if (value < 0.0F)
/*    */     {
/* 23 */       value = -value;
/*    */     }
/* 25 */     if (value < 1.0F) {
/*    */       
/* 27 */       float tt = value * value;
/* 28 */       return 0.5F * tt * value - tt + 0.6666667F;
/*    */     } 
/*    */     
/* 31 */     if (value < 2.0F) {
/*    */       
/* 33 */       value = 2.0F - value;
/* 34 */       return 0.16666667F * value * value * value;
/*    */     } 
/*    */ 
/*    */     
/* 38 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 43 */     return "BSpline";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\BSplineFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */