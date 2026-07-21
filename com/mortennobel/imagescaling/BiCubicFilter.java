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
/*    */ class BiCubicFilter
/*    */   implements ResampleFilter
/*    */ {
/*    */   protected final float a;
/*    */   
/*    */   public BiCubicFilter() {
/* 18 */     this.a = -0.5F;
/*    */   }
/*    */   
/*    */   protected BiCubicFilter(float a) {
/* 22 */     this.a = a;
/*    */   }
/*    */   
/*    */   public final float apply(float value) {
/* 26 */     if (value == 0.0F)
/* 27 */       return 1.0F; 
/* 28 */     if (value < 0.0F)
/* 29 */       value = -value; 
/* 30 */     float vv = value * value;
/* 31 */     if (value < 1.0F) {
/* 32 */       return (this.a + 2.0F) * vv * value - (this.a + 3.0F) * vv + 1.0F;
/*    */     }
/* 34 */     if (value < 2.0F) {
/* 35 */       return this.a * vv * value - 5.0F * this.a * vv + 8.0F * this.a * value - 4.0F * this.a;
/*    */     }
/* 37 */     return 0.0F;
/*    */   }
/*    */   
/*    */   public float getSamplingRadius() {
/* 41 */     return 2.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 46 */     return "BiCubic";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\BiCubicFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */