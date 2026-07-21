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
/*    */ public class RidgedFBM
/*    */   implements Function2D
/*    */ {
/*    */   public float evaluate(float x, float y) {
/* 22 */     return 1.0F - Math.abs(Noise.noise2(x, y));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\RidgedFBM.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */