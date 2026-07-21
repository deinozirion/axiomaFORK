/*    */ package com.jhlabs.math;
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
/*    */ public class CompositeFunction1D
/*    */   implements Function1D
/*    */ {
/*    */   private Function1D f1;
/*    */   private Function1D f2;
/*    */   
/*    */   public CompositeFunction1D(Function1D f1, Function1D f2) {
/* 24 */     this.f1 = f1;
/* 25 */     this.f2 = f2;
/*    */   }
/*    */   
/*    */   public float evaluate(float v) {
/* 29 */     return this.f1.evaluate(this.f2.evaluate(v));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\CompositeFunction1D.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */