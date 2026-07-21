/*    */ package com.mortennobel.imagescaling;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class Lanczos3Filter
/*    */   implements ResampleFilter
/*    */ {
/*    */   private static final float PI_FLOAT = 3.1415927F;
/*    */   
/*    */   private float sincModified(float value) {
/* 14 */     return (float)Math.sin(value) / value;
/*    */   }
/*    */ 
/*    */   
/*    */   public final float apply(float value) {
/* 19 */     if (value == 0.0F) {
/* 20 */       return 1.0F;
/*    */     }
/* 22 */     if (value < 0.0F)
/*    */     {
/* 24 */       value = -value;
/*    */     }
/*    */     
/* 27 */     if (value < 3.0F) {
/*    */       
/* 29 */       value *= 3.1415927F;
/* 30 */       return sincModified(value) * sincModified(value / 3.0F);
/*    */     } 
/*    */ 
/*    */     
/* 34 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getSamplingRadius() {
/* 39 */     return 3.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 44 */     return "Lanczos3";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\Lanczos3Filter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */