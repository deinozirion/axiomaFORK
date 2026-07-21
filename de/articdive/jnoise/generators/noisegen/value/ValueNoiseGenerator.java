/*     */ package de.articdive.jnoise.generators.noisegen.value;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.noisegen.SeededNoiseGenerator;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import de.articdive.jnoise.generators.noise_parameters.fade_functions.FadeFunction;
/*     */ import de.articdive.jnoise.generators.noise_parameters.interpolation.Interpolation;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ValueNoiseGenerator
/*     */   implements SeededNoiseGenerator
/*     */ {
/*     */   private final long seed;
/*     */   private final Interpolation interpolation;
/*     */   private final FadeFunction fadeFunction;
/*     */   
/*     */   private ValueNoiseGenerator(long seed, @NotNull Interpolation interpolation, @NotNull FadeFunction fadeFunction) {
/*  25 */     this.seed = seed;
/*  26 */     this.interpolation = interpolation;
/*  27 */     this.fadeFunction = fadeFunction;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, long seed) {
/*  32 */     long iX = (long)Math.floor(x);
/*     */     
/*  34 */     double[] fractals = { this.fadeFunction.fade(x - iX) };
/*     */ 
/*     */ 
/*     */     
/*  38 */     double[] vals = { evaluateCoord1D((int)iX, seed), evaluateCoord1D(((int)iX + 1), seed) };
/*     */     
/*  40 */     return this.interpolation.lerp(fractals, vals);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, long seed) {
/*  45 */     long iX = (long)Math.floor(x);
/*  46 */     long iY = (long)Math.floor(y);
/*     */ 
/*     */     
/*  49 */     double[] fractals = { this.fadeFunction.fade(x - iX), this.fadeFunction.fade(y - iY) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     double[] vals = { evaluateCoord2D((int)iX, (int)iY, seed), evaluateCoord2D(((int)iX + 1), (int)iY, seed), evaluateCoord2D((int)iX, ((int)iY + 1), seed), evaluateCoord2D(((int)iX + 1), ((int)iY + 1), seed) };
/*     */     
/*  57 */     return this.interpolation.lerp(fractals, vals);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, long seed) {
/*  62 */     long iX = (long)Math.floor(x);
/*  63 */     long iY = (long)Math.floor(y);
/*  64 */     long iZ = (long)Math.floor(z);
/*     */ 
/*     */ 
/*     */     
/*  68 */     double[] fractals = { this.fadeFunction.fade(x - iX), this.fadeFunction.fade(y - iY), this.fadeFunction.fade(z - iZ) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  78 */     double[] vals = { evaluateCoord3D(iX, iY, iZ, seed), evaluateCoord3D(iX + 1L, iY, iZ, seed), evaluateCoord3D(iX, iY + 1L, iZ, seed), evaluateCoord3D(iX + 1L, iY + 1L, iZ, seed), evaluateCoord3D(iX, iY, iZ + 1L, seed), evaluateCoord3D(iX + 1L, iY, iZ + 1L, seed), evaluateCoord3D(iX, iY + 1L, iZ + 1L, seed), evaluateCoord3D(iX + 1L, iY + 1L, iZ + 1L, seed) };
/*     */     
/*  80 */     return this.interpolation.lerp(fractals, vals);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w, long seed) {
/*  85 */     long iX = (long)Math.floor(x);
/*  86 */     long iY = (long)Math.floor(y);
/*  87 */     long iZ = (long)Math.floor(z);
/*  88 */     long iW = (long)Math.floor(w);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  93 */     double[] fractals = { this.fadeFunction.fade(x - iX), this.fadeFunction.fade(y - iY), this.fadeFunction.fade(z - iZ), this.fadeFunction.fade(w - iW) };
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
/* 114 */     double[] vals = { evaluateCoord4D(iX, iY, iZ, iW, seed), evaluateCoord4D(iX + 1L, iY, iZ, iW, seed), evaluateCoord4D(iX, iY + 1L, iZ, iW, seed), evaluateCoord4D(iX + 1L, iY + 1L, iZ, iW, seed), evaluateCoord4D(iX, iY, iZ + 1L, iW, seed), evaluateCoord4D(iX + 1L, iY, iZ + 1L, iW, seed), evaluateCoord4D(iX, iY + 1L, iZ + 1L, iW, seed), evaluateCoord4D(iX + 1L, iY + 1L, iZ + 1L, iW, seed), evaluateCoord4D(iX, iY, iZ, iW + 1L, seed), evaluateCoord4D(iX + 1L, iY, iZ, iW + 1L, seed), evaluateCoord4D(iX, iY + 1L, iZ, iW + 1L, seed), evaluateCoord4D(iX + 1L, iY + 1L, iZ, iW + 1L, seed), evaluateCoord4D(iX, iY, iZ + 1L, iW + 1L, seed), evaluateCoord4D(iX + 1L, iY, iZ + 1L, iW + 1L, seed), evaluateCoord4D(iX, iY + 1L, iZ + 1L, iW + 1L, seed), evaluateCoord4D(iX + 1L, iY + 1L, iZ + 1L, iW + 1L, seed) };
/*     */     
/* 116 */     return this.interpolation.lerp(fractals, vals);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/* 121 */     return evaluateNoise(x, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/* 126 */     return evaluateNoise(x, y, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/* 131 */     return evaluateNoise(x, y, z, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/* 136 */     return evaluateNoise(x, y, z, w, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getSeed() {
/* 141 */     return this.seed;
/*     */   }
/*     */   
/*     */   private static double evaluateCoord1D(long x, long seed) {
/* 145 */     int n = (int)(seed ^ 1619L * x);
/*     */     
/* 147 */     return (n * n * n * 60493) / 2.147483648E9D;
/*     */   }
/*     */   
/*     */   private static double evaluateCoord2D(long x, long y, long seed) {
/* 151 */     int n = (int)(seed ^ 1619L * x);
/* 152 */     n = (int)(n ^ 31337L * y);
/*     */     
/* 154 */     return (n * n * n * 60493) / 2.147483648E9D;
/*     */   }
/*     */   
/*     */   private static double evaluateCoord3D(long x, long y, long z, long seed) {
/* 158 */     int n = (int)(seed ^ 1619L * x);
/* 159 */     n = (int)(n ^ 31337L * y);
/* 160 */     n = (int)(n ^ 6971L * z);
/*     */     
/* 162 */     return (n * n * n * 60493) / 2.147483648E9D;
/*     */   }
/*     */   
/*     */   private static double evaluateCoord4D(long x, long y, long z, long w, long seed) {
/* 166 */     int n = (int)(seed ^ 1619L * x);
/* 167 */     n = (int)(n ^ 31337L * y);
/* 168 */     n = (int)(n ^ 6971L * z);
/* 169 */     n = (int)(n ^ 1013L * w);
/*     */     
/* 171 */     return (n * n * n * 60493) / 2.147483648E9D;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static ValueNoiseBuilder newBuilder() {
/* 176 */     return new ValueNoiseBuilder();
/*     */   }
/*     */   
/*     */   public static final class ValueNoiseBuilder implements NoiseSourceBuilder {
/* 180 */     private long seed = 1729L;
/* 181 */     private Interpolation interpolation = Interpolation.LINEAR;
/* 182 */     private FadeFunction fadeFunction = FadeFunction.IMPROVED_PERLIN_NOISE;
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
/*     */     public ValueNoiseBuilder setSeed(long seed) {
/* 196 */       this.seed = seed;
/* 197 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public ValueNoiseBuilder setInterpolation(Interpolation interpolation) {
/* 208 */       if (interpolation == null) {
/* 209 */         throw new IllegalArgumentException("Interpolation cannot be null.");
/*     */       }
/* 211 */       this.interpolation = interpolation;
/* 212 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public ValueNoiseBuilder setFadeFunction(FadeFunction fadeFunction) {
/* 223 */       if (fadeFunction == null) {
/* 224 */         throw new IllegalArgumentException("Fade function cannot be null.");
/*     */       }
/* 226 */       this.fadeFunction = fadeFunction;
/* 227 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public ValueNoiseGenerator build() {
/* 233 */       return new ValueNoiseGenerator(this.seed, this.interpolation, this.fadeFunction);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\value\ValueNoiseGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */