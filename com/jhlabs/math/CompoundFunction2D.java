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
/*    */ 
/*    */ public abstract class CompoundFunction2D
/*    */   implements Function2D
/*    */ {
/*    */   protected Function2D basis;
/*    */   
/*    */   public CompoundFunction2D(Function2D basis) {
/* 24 */     this.basis = basis;
/*    */   }
/*    */   
/*    */   public void setBasis(Function2D basis) {
/* 28 */     this.basis = basis;
/*    */   }
/*    */   
/*    */   public Function2D getBasis() {
/* 32 */     return this.basis;
/*    */   }
/*    */   
/*    */   public abstract float evaluate(float paramFloat1, float paramFloat2);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\CompoundFunction2D.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */