/*     */ package de.articdive.jnoise.generators.noisegen.opensimplex;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import de.articdive.jnoise.generators.noise_parameters.simplex_variants.Simplex2DVariant;
/*     */ import de.articdive.jnoise.generators.noise_parameters.simplex_variants.Simplex3DVariant;
/*     */ import de.articdive.jnoise.generators.noise_parameters.simplex_variants.Simplex4DVariant;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SuperSimplexNoiseBuilder
/*     */   implements NoiseSourceBuilder
/*     */ {
/*  99 */   private long seed = 1729L;
/* 100 */   private Simplex2DVariant variant2D = Simplex2DVariant.CLASSIC;
/* 101 */   private Simplex3DVariant variant3D = Simplex3DVariant.CLASSIC;
/* 102 */   private Simplex4DVariant variant4D = Simplex4DVariant.CLASSIC;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public SuperSimplexNoiseBuilder setSeed(long seed) {
/* 116 */     this.seed = seed;
/* 117 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public SuperSimplexNoiseBuilder setVariant2D(Simplex2DVariant variant2D) {
/* 128 */     if (variant2D == null) {
/* 129 */       throw new IllegalArgumentException("Simplex 2D Variant cannot be null.");
/*     */     }
/* 131 */     this.variant2D = variant2D;
/* 132 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public SuperSimplexNoiseBuilder setVariant3D(Simplex3DVariant variant3D) {
/* 143 */     if (variant3D == null) {
/* 144 */       throw new IllegalArgumentException("Simplex 3D Variant cannot be null.");
/*     */     }
/* 146 */     this.variant3D = variant3D;
/* 147 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public SuperSimplexNoiseBuilder setVariant4D(Simplex4DVariant variant4D) {
/* 158 */     if (variant4D == null) {
/* 159 */       throw new IllegalArgumentException("Simplex 4D Variant cannot be null.");
/*     */     }
/* 161 */     this.variant4D = variant4D;
/* 162 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public SuperSimplexNoiseGenerator build() {
/* 168 */     return new SuperSimplexNoiseGenerator(this.seed, this.variant2D, this.variant3D, this.variant4D);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\opensimplex\SuperSimplexNoiseGenerator$SuperSimplexNoiseBuilder.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */