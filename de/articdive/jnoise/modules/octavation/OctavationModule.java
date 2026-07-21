/*     */ package de.articdive.jnoise.modules.octavation;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.modules.NoiseModule;
/*     */ import de.articdive.jnoise.core.api.noisegen.SeededNoiseGenerator;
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
/*     */ public final class OctavationModule
/*     */   implements NoiseModule
/*     */ {
/*     */   private final NoiseSource noiseSource;
/*     */   private final int octaves;
/*     */   private final double persistence;
/*     */   private final double lacunarity;
/*     */   private final FractalFunction fractalFunction;
/*     */   private final boolean incrementSeed;
/*     */   private final double fractalBounding;
/*     */   
/*     */   private OctavationModule(@NotNull NoiseSource noiseSource, int octaves, double persistence, double lacunarity, @NotNull FractalFunction fractalFunction, boolean incrementSeed) {
/*  28 */     this.noiseSource = noiseSource;
/*  29 */     this.octaves = octaves;
/*  30 */     this.persistence = persistence;
/*  31 */     this.lacunarity = lacunarity;
/*  32 */     this.fractalFunction = fractalFunction;
/*  33 */     this.incrementSeed = incrementSeed;
/*  34 */     double fractalBounding = 0.0D;
/*  35 */     double amplitude = 1.0D;
/*  36 */     for (int i = 0; i < this.octaves; i++) {
/*  37 */       fractalBounding += amplitude;
/*     */     }
/*  39 */     this.fractalBounding = fractalBounding;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/*  44 */     double output, amplitude = this.persistence;
/*     */     
/*  46 */     if (this.incrementSeed) {
/*  47 */       SeededNoiseGenerator sng = (SeededNoiseGenerator)this.noiseSource;
/*  48 */       long seed = sng.getSeed();
/*  49 */       output = this.fractalFunction.fractalize(sng.evaluateNoise(x, seed)) * amplitude;
/*  50 */       for (int i = 1; i < this.octaves; i++) {
/*  51 */         output += this.fractalFunction.fractalize(sng.evaluateNoise(x *= this.lacunarity, ++seed)) * (amplitude *= this.persistence);
/*     */       }
/*     */     } else {
/*  54 */       output = this.fractalFunction.fractalize(this.noiseSource.evaluateNoise(x)) * amplitude;
/*  55 */       for (int i = 1; i < this.octaves; i++) {
/*  56 */         output += this.fractalFunction.fractalize(this.noiseSource.evaluateNoise(x *= this.lacunarity)) * (amplitude *= this.persistence);
/*     */       }
/*     */     } 
/*  59 */     return output / this.fractalBounding;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/*  64 */     double output, amplitude = this.persistence;
/*     */     
/*  66 */     if (this.incrementSeed) {
/*  67 */       SeededNoiseGenerator sng = (SeededNoiseGenerator)this.noiseSource;
/*  68 */       long seed = sng.getSeed();
/*  69 */       output = this.fractalFunction.fractalize(sng.evaluateNoise(x, y, seed)) * amplitude;
/*  70 */       for (int i = 1; i < this.octaves; i++) {
/*  71 */         output += this.fractalFunction.fractalize(sng.evaluateNoise(x *= this.lacunarity, y *= this.lacunarity, ++seed)) * (amplitude *= this.persistence);
/*     */       }
/*     */     } else {
/*  74 */       output = this.fractalFunction.fractalize(this.noiseSource.evaluateNoise(x, y)) * amplitude;
/*  75 */       for (int i = 1; i < this.octaves; i++) {
/*  76 */         output += this.fractalFunction.fractalize(this.noiseSource.evaluateNoise(x *= this.lacunarity, y *= this.lacunarity)) * (amplitude *= this.persistence);
/*     */       }
/*     */     } 
/*  79 */     return output / this.fractalBounding;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/*  84 */     double output, amplitude = this.persistence;
/*     */     
/*  86 */     if (this.incrementSeed) {
/*  87 */       SeededNoiseGenerator sng = (SeededNoiseGenerator)this.noiseSource;
/*  88 */       long seed = sng.getSeed();
/*  89 */       output = this.fractalFunction.fractalize(sng.evaluateNoise(x, y, z, seed)) * amplitude;
/*  90 */       for (int i = 1; i < this.octaves; i++) {
/*  91 */         output += this.fractalFunction.fractalize(sng.evaluateNoise(x *= this.lacunarity, y *= this.lacunarity, z *= this.lacunarity, ++seed)) * (amplitude *= this.persistence);
/*     */       }
/*     */     } else {
/*  94 */       output = this.fractalFunction.fractalize(this.noiseSource.evaluateNoise(x, y, z)) * amplitude;
/*  95 */       for (int i = 1; i < this.octaves; i++) {
/*  96 */         output += this.fractalFunction.fractalize(this.noiseSource.evaluateNoise(x *= this.lacunarity, y *= this.lacunarity, z *= this.lacunarity)) * (amplitude *= this.persistence);
/*     */       }
/*     */     } 
/*  99 */     return output / this.fractalBounding;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/* 104 */     double output, amplitude = this.persistence;
/*     */     
/* 106 */     if (this.incrementSeed) {
/* 107 */       SeededNoiseGenerator sng = (SeededNoiseGenerator)this.noiseSource;
/* 108 */       long seed = sng.getSeed();
/* 109 */       output = this.fractalFunction.fractalize(sng.evaluateNoise(x, y, z, w, seed)) * amplitude;
/* 110 */       for (int i = 1; i < this.octaves; i++) {
/* 111 */         output += this.fractalFunction.fractalize(sng.evaluateNoise(x *= this.lacunarity, y *= this.lacunarity, z *= this.lacunarity, w *= this.lacunarity, ++seed)) * (amplitude *= this.persistence);
/*     */       }
/*     */     } else {
/* 114 */       output = this.fractalFunction.fractalize(this.noiseSource.evaluateNoise(x, y, z, w)) * amplitude;
/* 115 */       for (int i = 1; i < this.octaves; i++) {
/* 116 */         output += this.fractalFunction.fractalize(this.noiseSource.evaluateNoise(x *= this.lacunarity, y *= this.lacunarity, z *= this.lacunarity, w *= this.lacunarity)) * (amplitude *= this.persistence);
/*     */       }
/*     */     } 
/* 119 */     return output / this.fractalBounding;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static OctavationModuleBuilder newBuilder() {
/* 124 */     return new OctavationModuleBuilder();
/*     */   }
/*     */   
/*     */   public static final class OctavationModuleBuilder implements NoiseSourceBuilder {
/*     */     private NoiseSource noiseSource;
/* 129 */     private int octaves = 1;
/* 130 */     private double persistence = 1.0D;
/* 131 */     private double lacunarity = 1.0D;
/* 132 */     private FractalFunction fractalFunction = FractalFunction.FBM;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean incrementSeed = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public OctavationModuleBuilder setNoiseSource(NoiseSource noiseSource) {
/* 146 */       if (noiseSource == null) {
/* 147 */         throw new IllegalArgumentException("Noise source cannot be null.");
/*     */       }
/* 149 */       this.noiseSource = noiseSource;
/* 150 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public OctavationModuleBuilder setNoiseSource(NoiseSourceBuilder noiseSourceBuilder) {
/* 161 */       if (noiseSourceBuilder == null) {
/* 162 */         throw new IllegalArgumentException("Noise source cannot be null.");
/*     */       }
/* 164 */       this.noiseSource = noiseSourceBuilder.build();
/* 165 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public OctavationModuleBuilder setOctaves(int octaves) {
/* 176 */       if (octaves <= 0) {
/* 177 */         throw new IllegalArgumentException("The amount of octaves must be a non-zero positive integer.");
/*     */       }
/* 179 */       this.octaves = octaves;
/* 180 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public OctavationModuleBuilder setPersistence(double persistence) {
/* 191 */       if (persistence <= 0.0D) {
/* 192 */         throw new IllegalArgumentException("Persistence must be a non-zero positive value.");
/*     */       }
/* 194 */       this.persistence = persistence;
/* 195 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public OctavationModuleBuilder setLacunarity(double lacunarity) {
/* 206 */       if (lacunarity <= 0.0D) {
/* 207 */         throw new IllegalArgumentException("Lacunarity must be a non-zero positive value.");
/*     */       }
/* 209 */       this.lacunarity = lacunarity;
/* 210 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public OctavationModuleBuilder setFractalFunction(FractalFunction fractalFunction) {
/* 221 */       if (fractalFunction == null) {
/* 222 */         throw new IllegalArgumentException("Fractal function cannot be null.");
/*     */       }
/* 224 */       this.fractalFunction = fractalFunction;
/* 225 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public OctavationModuleBuilder setIncrementSeed(boolean incrementSeed) {
/* 236 */       this.incrementSeed = incrementSeed;
/* 237 */       return this;
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public OctavationModule build() {
/* 242 */       if (this.noiseSource == null) {
/* 243 */         throw new IllegalArgumentException("Noise source has not been defined.");
/*     */       }
/* 245 */       if (this.incrementSeed && !(this.noiseSource instanceof SeededNoiseGenerator)) {
/* 246 */         throw new IllegalArgumentException("Noise source does not have a seed, hence incrementSeed cannot be true!");
/*     */       }
/* 248 */       return new OctavationModule(this.noiseSource, this.octaves, this.persistence, this.lacunarity, this.fractalFunction, this.incrementSeed);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\modules\octavation\OctavationModule.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */