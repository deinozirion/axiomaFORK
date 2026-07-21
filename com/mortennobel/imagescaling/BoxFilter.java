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
/*    */ final class BoxFilter
/*    */   implements ResampleFilter
/*    */ {
/*    */   public float getSamplingRadius() {
/* 15 */     return 0.5F;
/*    */   }
/*    */ 
/*    */   
/*    */   public final float apply(float value) {
/* 20 */     if (value > -0.5F && value <= 0.5F)
/*    */     {
/* 22 */       return 1.0F;
/*    */     }
/*    */ 
/*    */     
/* 26 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 31 */     return "Box";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\BoxFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */