/*    */ package de.articdive.jnoise.generators.noisegen.constant;
/*    */ 
/*    */ import de.articdive.jnoise.core.api.noisegen.NoiseGenerator;
/*    */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*    */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ConstantNoiseGenerator
/*    */   implements NoiseGenerator
/*    */ {
/*    */   private final double constant;
/*    */   
/*    */   private ConstantNoiseGenerator(double constant) {
/* 16 */     this.constant = constant;
/*    */   }
/*    */ 
/*    */   
/*    */   public double evaluateNoise(double x) {
/* 21 */     return this.constant;
/*    */   }
/*    */ 
/*    */   
/*    */   public double evaluateNoise(double x, double y) {
/* 26 */     return this.constant;
/*    */   }
/*    */ 
/*    */   
/*    */   public double evaluateNoise(double x, double y, double z) {
/* 31 */     return this.constant;
/*    */   }
/*    */ 
/*    */   
/*    */   public double evaluateNoise(double x, double y, double z, double w) {
/* 36 */     return this.constant;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public static ConstantNoiseBuilder newBuilder() {
/* 41 */     return new ConstantNoiseBuilder();
/*    */   }
/*    */   
/*    */   public static final class ConstantNoiseBuilder implements NoiseSourceBuilder {
/* 45 */     private double constant = 0.0D;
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
/*    */     @NotNull
/*    */     public ConstantNoiseBuilder setConstant(double constant) {
/* 59 */       this.constant = constant;
/* 60 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     @NotNull
/*    */     public ConstantNoiseGenerator build() {
/* 66 */       return new ConstantNoiseGenerator(this.constant);
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\constant\ConstantNoiseGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */