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
/*    */ final class BellFilter
/*    */   implements ResampleFilter
/*    */ {
/*    */   public float getSamplingRadius() {
/* 15 */     return 1.5F;
/*    */   }
/*    */ 
/*    */   
/*    */   public final float apply(float value) {
/* 20 */     if (value < 0.0F)
/*    */     {
/* 22 */       value = -value;
/*    */     }
/* 24 */     if (value < 0.5F)
/*    */     {
/* 26 */       return 0.75F - value * value;
/*    */     }
/*    */     
/* 29 */     if (value < 1.5F) {
/*    */       
/* 31 */       value -= 1.5F;
/* 32 */       return 0.5F * value * value;
/*    */     } 
/*    */ 
/*    */     
/* 36 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 41 */     return "Bell";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\BellFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */