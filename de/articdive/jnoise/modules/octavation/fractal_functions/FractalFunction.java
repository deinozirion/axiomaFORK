/*    */ package de.articdive.jnoise.modules.octavation.fractal_functions;
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface FractalFunction
/*    */ {
/*    */   public static final FractalFunction FBM;
/*    */   
/*    */   static {
/*  9 */     FBM = (a -> a);
/*    */     
/* 11 */     BILLOW = (a -> Math.abs(a) * 2.0D - 1.0D);
/*    */     
/* 13 */     RIDGED_MULTI = (a -> 1.0D - Math.abs(a));
/*    */   }
/*    */   
/*    */   public static final FractalFunction BILLOW;
/*    */   public static final FractalFunction RIDGED_MULTI;
/*    */   
/*    */   double fractalize(double paramDouble);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\modules\octavation\fractal_functions\FractalFunction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */