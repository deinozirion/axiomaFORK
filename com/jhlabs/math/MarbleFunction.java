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
/*    */ public class MarbleFunction
/*    */   extends CompoundFunction2D
/*    */ {
/*    */   public MarbleFunction() {
/* 22 */     super(new TurbulenceFunction(new Noise(), 6.0F));
/*    */   }
/*    */   
/*    */   public MarbleFunction(Function2D basis) {
/* 26 */     super(basis);
/*    */   }
/*    */   
/*    */   public float evaluate(float x, float y) {
/* 30 */     return (float)Math.pow(0.5D * (Math.sin(8.0D * this.basis.evaluate(x, y)) + 1.0D), 0.77D);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\MarbleFunction.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */