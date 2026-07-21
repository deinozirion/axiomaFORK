/*     */ package de.articdive.jnoise.generators.noisegen.opensimplex;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.noisegen.SeededNoiseGenerator;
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
/*     */ public final class SuperSimplexNoiseGenerator
/*     */   implements SeededNoiseGenerator
/*     */ {
/*     */   private final long seed;
/*     */   private final Simplex2DVariant variant2D;
/*     */   private final Simplex3DVariant variant3D;
/*     */   private final Simplex4DVariant variant4D;
/*     */   
/*     */   private SuperSimplexNoiseGenerator(long seed, @NotNull Simplex2DVariant variant2D, @NotNull Simplex3DVariant variant3D, @NotNull Simplex4DVariant variant4D) {
/*  28 */     this.seed = seed;
/*  29 */     this.variant2D = variant2D;
/*  30 */     this.variant3D = variant3D;
/*  31 */     this.variant4D = variant4D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, long seed) {
/*  36 */     return OpenSimplex2S.noise2(seed, x, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, long seed) {
/*  41 */     switch (this.variant2D) { default: throw new IncompatibleClassChangeError();case IMPROVE_XY_IMPROVE_ZW: case IMPROVE_XYZ_IMPROVE_XY: break; }  return 
/*     */       
/*  43 */       OpenSimplex2S.noise2(seed, x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, long seed) {
/*  49 */     switch (this.variant3D) { default: throw new IncompatibleClassChangeError();case IMPROVE_XY_IMPROVE_ZW: case IMPROVE_XYZ_IMPROVE_XY: case IMPROVE_XYZ_IMPROVE_XZ: break; }  return 
/*     */ 
/*     */       
/*  52 */       OpenSimplex2S.noise3_Fallback(seed, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w, long seed) {
/*  58 */     switch (this.variant4D) { default: throw new IncompatibleClassChangeError();case IMPROVE_XY_IMPROVE_ZW: case IMPROVE_XYZ_IMPROVE_XY: case IMPROVE_XYZ_IMPROVE_XZ: case IMRPOVE_XYZ: case CLASSIC: break; }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  63 */       OpenSimplex2S.noise4_Fallback(seed, x, y, z, w);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/*  69 */     return evaluateNoise(x, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/*  74 */     return evaluateNoise(x, y, this.seed);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/*  80 */     return evaluateNoise(x, y, z, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/*  85 */     return evaluateNoise(x, y, z, w, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getSeed() {
/*  90 */     return this.seed;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static SuperSimplexNoiseBuilder newBuilder() {
/*  95 */     return new SuperSimplexNoiseBuilder();
/*     */   }
/*     */   
/*     */   public static final class SuperSimplexNoiseBuilder implements NoiseSourceBuilder {
/*  99 */     private long seed = 1729L;
/* 100 */     private Simplex2DVariant variant2D = Simplex2DVariant.CLASSIC;
/* 101 */     private Simplex3DVariant variant3D = Simplex3DVariant.CLASSIC;
/* 102 */     private Simplex4DVariant variant4D = Simplex4DVariant.CLASSIC;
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
/*     */     @NotNull
/*     */     public SuperSimplexNoiseBuilder setSeed(long seed) {
/* 116 */       this.seed = seed;
/* 117 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SuperSimplexNoiseBuilder setVariant2D(Simplex2DVariant variant2D) {
/* 128 */       if (variant2D == null) {
/* 129 */         throw new IllegalArgumentException("Simplex 2D Variant cannot be null.");
/*     */       }
/* 131 */       this.variant2D = variant2D;
/* 132 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SuperSimplexNoiseBuilder setVariant3D(Simplex3DVariant variant3D) {
/* 143 */       if (variant3D == null) {
/* 144 */         throw new IllegalArgumentException("Simplex 3D Variant cannot be null.");
/*     */       }
/* 146 */       this.variant3D = variant3D;
/* 147 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SuperSimplexNoiseBuilder setVariant4D(Simplex4DVariant variant4D) {
/* 158 */       if (variant4D == null) {
/* 159 */         throw new IllegalArgumentException("Simplex 4D Variant cannot be null.");
/*     */       }
/* 161 */       this.variant4D = variant4D;
/* 162 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SuperSimplexNoiseGenerator build() {
/* 168 */       return new SuperSimplexNoiseGenerator(this.seed, this.variant2D, this.variant3D, this.variant4D);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\opensimplex\SuperSimplexNoiseGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */