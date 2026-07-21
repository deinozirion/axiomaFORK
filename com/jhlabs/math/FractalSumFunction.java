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
/*    */ public class FractalSumFunction
/*    */   extends CompoundFunction2D
/*    */ {
/* 21 */   private float octaves = 1.0F;
/*    */   
/*    */   public FractalSumFunction(Function2D basis) {
/* 24 */     super(basis);
/*    */   }
/*    */   
/*    */   public float evaluate(float x, float y) {
/* 28 */     float t = 0.0F;
/*    */     float f;
/* 30 */     for (f = 1.0F; f <= this.octaves; f *= 2.0F)
/* 31 */       t += this.basis.evaluate(f * x, f * y) / f; 
/* 32 */     return t;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\FractalSumFunction.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */