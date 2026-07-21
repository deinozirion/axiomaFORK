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
/*    */ class HermiteFilter
/*    */   implements ResampleFilter
/*    */ {
/*    */   public float getSamplingRadius() {
/* 15 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public float apply(float value) {
/* 20 */     if (value < 0.0F)
/*    */     {
/* 22 */       value = -value;
/*    */     }
/* 24 */     if (value < 1.0F)
/*    */     {
/* 26 */       return (2.0F * value - 3.0F) * value * value + 1.0F;
/*    */     }
/*    */ 
/*    */     
/* 30 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 35 */     return "BSpline";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\HermiteFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */