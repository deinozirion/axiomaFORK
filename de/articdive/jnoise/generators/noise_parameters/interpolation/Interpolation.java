/*    */ package de.articdive.jnoise.generators.noise_parameters.interpolation;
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
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface Interpolation
/*    */ {
/*    */   public static final Interpolation LINEAR;
/*    */   public static final Interpolation QUADRATIC;
/*    */   public static final Interpolation CUBIC;
/*    */   public static final Interpolation QUARTIC;
/*    */   public static final Interpolation COSINE;
/*    */   
/*    */   default double lerp(double[] positions, double[] values) {
/* 30 */     if (values.length != 1 << positions.length) {
/* 31 */       throw new IllegalArgumentException("The amount of values must be 2^(amount of fractals).");
/*    */     }
/* 33 */     for (int i = 0; i < positions.length; i++) {
/* 34 */       for (int j = 0; j < (1 << positions.length) - i; j += 2) {
/* 35 */         values[j / 2] = lerp(positions[i], values[j], values[j + 1]);
/*    */       }
/*    */     } 
/*    */     
/* 39 */     return values[0];
/*    */   }
/*    */   static {
/* 42 */     LINEAR = ((x, a, b) -> a + x * (b - a));
/* 43 */     QUADRATIC = ((x, a, b) -> a + (b - a) * x * x);
/* 44 */     CUBIC = ((x, a, b) -> a + (b - a) * x * x * x);
/* 45 */     QUARTIC = ((x, a, b) -> a + (b - a) * x * x * x * x);
/* 46 */     COSINE = ((x, a, b) -> a + (1.0D - Math.cos(x * Math.PI)) / 2.0D * (b - a));
/*    */   }
/*    */   
/*    */   double lerp(double paramDouble1, double paramDouble2, double paramDouble3);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noise_parameters\interpolation\Interpolation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */