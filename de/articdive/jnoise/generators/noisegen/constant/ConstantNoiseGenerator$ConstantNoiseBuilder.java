/*    */ package de.articdive.jnoise.generators.noisegen.constant;
/*    */ 
/*    */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*    */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*    */ import org.jetbrains.annotations.NotNull;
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
/*    */ public final class ConstantNoiseBuilder
/*    */   implements NoiseSourceBuilder
/*    */ {
/* 45 */   private double constant = 0.0D;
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
/*    */   @NotNull
/*    */   public ConstantNoiseBuilder setConstant(double constant) {
/* 59 */     this.constant = constant;
/* 60 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public ConstantNoiseGenerator build() {
/* 66 */     return new ConstantNoiseGenerator(this.constant);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\constant\ConstantNoiseGenerator$ConstantNoiseBuilder.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */