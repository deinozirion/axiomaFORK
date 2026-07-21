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
/*    */ final class TriangleFilter
/*    */   implements ResampleFilter
/*    */ {
/*    */   public float getSamplingRadius() {
/* 15 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public final float apply(float value) {
/* 20 */     if (value < 0.0F)
/*    */     {
/* 22 */       value = -value;
/*    */     }
/* 24 */     if (value < 1.0F)
/*    */     {
/* 26 */       return 1.0F - value;
/*    */     }
/*    */ 
/*    */     
/* 30 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 35 */     return "Triangle";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\TriangleFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */