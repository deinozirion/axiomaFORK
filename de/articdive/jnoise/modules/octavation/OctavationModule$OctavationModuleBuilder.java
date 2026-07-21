/*     */ package de.articdive.jnoise.modules.octavation;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import de.articdive.jnoise.modules.octavation.fractal_functions.FractalFunction;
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
/*     */ public final class OctavationModuleBuilder
/*     */   implements NoiseSourceBuilder
/*     */ {
/*     */   private NoiseSource noiseSource;
/* 129 */   private int octaves = 1;
/* 130 */   private double persistence = 1.0D;
/* 131 */   private double lacunarity = 1.0D;
/* 132 */   private FractalFunction fractalFunction = FractalFunction.FBM;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean incrementSeed = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public OctavationModuleBuilder setNoiseSource(NoiseSource noiseSource) {
/* 146 */     if (noiseSource == null) {
/* 147 */       throw new IllegalArgumentException("Noise source cannot be null.");
/*     */     }
/* 149 */     this.noiseSource = noiseSource;
/* 150 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public OctavationModuleBuilder setNoiseSource(NoiseSourceBuilder noiseSourceBuilder) {
/* 161 */     if (noiseSourceBuilder == null) {
/* 162 */       throw new IllegalArgumentException("Noise source cannot be null.");
/*     */     }
/* 164 */     this.noiseSource = noiseSourceBuilder.build();
/* 165 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public OctavationModuleBuilder setOctaves(int octaves) {
/* 176 */     if (octaves <= 0) {
/* 177 */       throw new IllegalArgumentException("The amount of octaves must be a non-zero positive integer.");
/*     */     }
/* 179 */     this.octaves = octaves;
/* 180 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public OctavationModuleBuilder setPersistence(double persistence) {
/* 191 */     if (persistence <= 0.0D) {
/* 192 */       throw new IllegalArgumentException("Persistence must be a non-zero positive value.");
/*     */     }
/* 194 */     this.persistence = persistence;
/* 195 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public OctavationModuleBuilder setLacunarity(double lacunarity) {
/* 206 */     if (lacunarity <= 0.0D) {
/* 207 */       throw new IllegalArgumentException("Lacunarity must be a non-zero positive value.");
/*     */     }
/* 209 */     this.lacunarity = lacunarity;
/* 210 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public OctavationModuleBuilder setFractalFunction(FractalFunction fractalFunction) {
/* 221 */     if (fractalFunction == null) {
/* 222 */       throw new IllegalArgumentException("Fractal function cannot be null.");
/*     */     }
/* 224 */     this.fractalFunction = fractalFunction;
/* 225 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public OctavationModuleBuilder setIncrementSeed(boolean incrementSeed) {
/* 236 */     this.incrementSeed = incrementSeed;
/* 237 */     return this;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public OctavationModule build() {
/* 242 */     if (this.noiseSource == null) {
/* 243 */       throw new IllegalArgumentException("Noise source has not been defined.");
/*     */     }
/* 245 */     if (this.incrementSeed && !(this.noiseSource instanceof de.articdive.jnoise.core.api.noisegen.SeededNoiseGenerator)) {
/* 246 */       throw new IllegalArgumentException("Noise source does not have a seed, hence incrementSeed cannot be true!");
/*     */     }
/* 248 */     return new OctavationModule(this.noiseSource, this.octaves, this.persistence, this.lacunarity, this.fractalFunction, this.incrementSeed);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\modules\octavation\OctavationModule$OctavationModuleBuilder.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */