/*    */ package de.articdive.jnoise.generators.noise_parameters.fade_functions;
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface FadeFunction {
/*    */   public static final FadeFunction NONE;
/*    */   public static final FadeFunction SMOOTHSTEP;
/*    */   public static final FadeFunction IMPROVED_PERLIN_NOISE;
/*    */   
/*    */   static {
/* 10 */     NONE = (t -> t);
/* 11 */     SMOOTHSTEP = (t -> t * t * (3.0D - 2.0D * t));
/* 12 */     IMPROVED_PERLIN_NOISE = (t -> t * t * t * (t * (t * 6.0D - 15.0D) + 10.0D));
/*    */   }
/*    */   
/*    */   double fade(double paramDouble);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noise_parameters\fade_functions\FadeFunction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */