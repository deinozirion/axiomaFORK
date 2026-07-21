/*     */ package de.articdive.jnoise.generators.noisegen.perlin;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.noisegen.SeededNoiseGenerator;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import de.articdive.jnoise.core.util.HashUtil;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector1D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector2D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector3D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector4D;
/*     */ import de.articdive.jnoise.generators.noise_parameters.fade_functions.FadeFunction;
/*     */ import de.articdive.jnoise.generators.noise_parameters.interpolation.Interpolation;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class PerlinNoiseGenerator
/*     */   implements SeededNoiseGenerator
/*     */ {
/*  21 */   private static final Vector1D[] VECTOR_1D = new Vector1D[] { new Vector1D(1.0D), new Vector1D(-1.0D) };
/*     */ 
/*     */   
/*  24 */   private static final Vector2D[] VECTOR_2D = new Vector2D[] { new Vector2D(1.0D, 1.0D), new Vector2D(-1.0D, 1.0D), new Vector2D(1.0D, -1.0D), new Vector2D(-1.0D, -1.0D), new Vector2D(0.0D, 1.0D), new Vector2D(0.0D, -1.0D), new Vector2D(1.0D, 0.0D), new Vector2D(-1.0D, 0.0D) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  29 */   private static final Vector3D[] VECTOR_3D = new Vector3D[] { new Vector3D(1.0D, 1.0D, 1.0D), new Vector3D(-1.0D, 1.0D, 1.0D), new Vector3D(1.0D, -1.0D, 1.0D), new Vector3D(-1.0D, -1.0D, 1.0D), new Vector3D(1.0D, 1.0D, -1.0D), new Vector3D(-1.0D, 1.0D, -1.0D), new Vector3D(1.0D, -1.0D, -1.0D), new Vector3D(-1.0D, -1.0D, -1.0D), new Vector3D(0.0D, 1.0D, 1.0D), new Vector3D(0.0D, -1.0D, 1.0D), new Vector3D(0.0D, 1.0D, -1.0D), new Vector3D(0.0D, -1.0D, -1.0D), new Vector3D(1.0D, 0.0D, 1.0D), new Vector3D(-1.0D, 0.0D, 1.0D), new Vector3D(1.0D, 0.0D, -1.0D), new Vector3D(-1.0D, 0.0D, -1.0D), new Vector3D(1.0D, 1.0D, 0.0D), new Vector3D(-1.0D, 1.0D, 0.0D), new Vector3D(1.0D, -1.0D, 0.0D), new Vector3D(-1.0D, -1.0D, 0.0D) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  39 */   private static final Vector4D[] VECTOR_4D = new Vector4D[] { new Vector4D(1.0D, 1.0D, 1.0D, 1.0D), new Vector4D(1.0D, 1.0D, -1.0D, 1.0D), new Vector4D(1.0D, -1.0D, 1.0D, 1.0D), new Vector4D(1.0D, -1.0D, -1.0D, 1.0D), new Vector4D(-1.0D, 1.0D, 1.0D, 1.0D), new Vector4D(-1.0D, 1.0D, -1.0D, 1.0D), new Vector4D(-1.0D, -1.0D, 1.0D, 1.0D), new Vector4D(-1.0D, -1.0D, -1.0D, 1.0D), new Vector4D(1.0D, 1.0D, 1.0D, -1.0D), new Vector4D(1.0D, 1.0D, -1.0D, -1.0D), new Vector4D(1.0D, -1.0D, 1.0D, -1.0D), new Vector4D(1.0D, -1.0D, -1.0D, -1.0D), new Vector4D(-1.0D, 1.0D, 1.0D, -1.0D), new Vector4D(-1.0D, 1.0D, -1.0D, -1.0D), new Vector4D(-1.0D, -1.0D, 1.0D, -1.0D), new Vector4D(-1.0D, -1.0D, -1.0D, -1.0D), new Vector4D(0.0D, 1.0D, 1.0D, 1.0D), new Vector4D(0.0D, 1.0D, -1.0D, 1.0D), new Vector4D(0.0D, -1.0D, 1.0D, 1.0D), new Vector4D(0.0D, -1.0D, -1.0D, 1.0D), new Vector4D(0.0D, 1.0D, 1.0D, -1.0D), new Vector4D(0.0D, 1.0D, -1.0D, -1.0D), new Vector4D(0.0D, -1.0D, 1.0D, -1.0D), new Vector4D(0.0D, -1.0D, -1.0D, -1.0D), new Vector4D(1.0D, 0.0D, 1.0D, 1.0D), new Vector4D(1.0D, 0.0D, -1.0D, 1.0D), new Vector4D(-1.0D, 0.0D, 1.0D, 1.0D), new Vector4D(-1.0D, 0.0D, -1.0D, 1.0D), new Vector4D(1.0D, 0.0D, 1.0D, -1.0D), new Vector4D(1.0D, 0.0D, -1.0D, -1.0D), new Vector4D(-1.0D, 0.0D, 1.0D, -1.0D), new Vector4D(-1.0D, 0.0D, -1.0D, -1.0D), new Vector4D(1.0D, 1.0D, 0.0D, 1.0D), new Vector4D(1.0D, -1.0D, 0.0D, 1.0D), new Vector4D(-1.0D, 1.0D, 0.0D, 1.0D), new Vector4D(-1.0D, -1.0D, 0.0D, 1.0D), new Vector4D(1.0D, 1.0D, 0.0D, -1.0D), new Vector4D(1.0D, -1.0D, 0.0D, -1.0D), new Vector4D(-1.0D, 1.0D, 0.0D, -1.0D), new Vector4D(-1.0D, -1.0D, 0.0D, -1.0D), new Vector4D(1.0D, 1.0D, 1.0D, 0.0D), new Vector4D(1.0D, -1.0D, 1.0D, 0.0D), new Vector4D(-1.0D, 1.0D, 1.0D, 0.0D), new Vector4D(-1.0D, -1.0D, 1.0D, 0.0D), new Vector4D(1.0D, 1.0D, -1.0D, 0.0D), new Vector4D(1.0D, -1.0D, -1.0D, 0.0D), new Vector4D(-1.0D, 1.0D, -1.0D, 0.0D), new Vector4D(-1.0D, -1.0D, -1.0D, 0.0D) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final long seed;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Interpolation interpolation;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final FadeFunction fadeFunction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private PerlinNoiseGenerator(long seed, @NotNull Interpolation interpolation, @NotNull FadeFunction fadeFunction) {
/*  72 */     this.seed = seed;
/*  73 */     this.interpolation = interpolation;
/*  74 */     this.fadeFunction = fadeFunction;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, long seed) {
/*  80 */     long iX = (long)Math.floor(x);
/*     */ 
/*     */     
/*  83 */     x -= iX;
/*     */ 
/*     */     
/*  86 */     double[] fractals = { this.fadeFunction.fade(x) };
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  91 */     double[] dots = { (new Vector1D(x)).dot(VECTOR_1D[HashUtil.hash1D(seed, iX) & 0x1]), (new Vector1D(x - 1.0D)).dot(VECTOR_1D[HashUtil.hash1D(seed, iX + 1L) & 0x1]) };
/*     */ 
/*     */     
/*  94 */     return this.interpolation.lerp(fractals, dots);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, long seed) {
/* 100 */     long iX = (long)Math.floor(x);
/* 101 */     long iY = (long)Math.floor(y);
/*     */ 
/*     */     
/* 104 */     x -= iX;
/* 105 */     y -= iY;
/*     */ 
/*     */ 
/*     */     
/* 109 */     double[] fractals = { this.fadeFunction.fade(x), this.fadeFunction.fade(y) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     double[] dots = { (new Vector2D(x, y)).dot(VECTOR_2D[HashUtil.hash2D(seed, iX, iY) & 0x7]), (new Vector2D(x - 1.0D, y)).dot(VECTOR_2D[HashUtil.hash2D(seed, iX + 1L, iY) & 0x7]), (new Vector2D(x, y - 1.0D)).dot(VECTOR_2D[HashUtil.hash2D(seed, iX, iY + 1L) & 0x7]), (new Vector2D(x - 1.0D, y - 1.0D)).dot(VECTOR_2D[HashUtil.hash2D(seed, iX + 1L, iY + 1L) & 0x7]) };
/*     */ 
/*     */     
/* 119 */     return this.interpolation.lerp(fractals, dots);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, long seed) {
/* 125 */     long iX = (long)Math.floor(x);
/* 126 */     long iY = (long)Math.floor(y);
/* 127 */     long iZ = (long)Math.floor(z);
/*     */     
/* 129 */     x -= iX;
/* 130 */     y -= iY;
/* 131 */     z -= iZ;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 136 */     double[] fractals = { this.fadeFunction.fade(x), this.fadeFunction.fade(y), this.fadeFunction.fade(z) };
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
/* 155 */     double[] dots = { (new Vector3D(x, y, z)).dot(VECTOR_3D[HashUtil.hash3D(seed, iX, iY, iZ) & 0x13]), (new Vector3D(x - 1.0D, y, z)).dot(VECTOR_3D[HashUtil.hash3D(seed, iX + 1L, iY, iZ) & 0x13]), (new Vector3D(x, y - 1.0D, z)).dot(VECTOR_3D[HashUtil.hash3D(seed, iX, iY + 1L, iZ) & 0x13]), (new Vector3D(x - 1.0D, y - 1.0D, z)).dot(VECTOR_3D[HashUtil.hash3D(seed, iX + 1L, iY + 1L, iZ) & 0x13]), (new Vector3D(x, y, z - 1.0D)).dot(VECTOR_3D[HashUtil.hash3D(seed, iX, iY, iZ + 1L) & 0x13]), (new Vector3D(x - 1.0D, y, z - 1.0D)).dot(VECTOR_3D[HashUtil.hash3D(seed, iX + 1L, iY, iZ + 1L) & 0x13]), (new Vector3D(x, y - 1.0D, z - 1.0D)).dot(VECTOR_3D[HashUtil.hash3D(seed, iX, iY + 1L, iZ + 1L) & 0x13]), (new Vector3D(x - 1.0D, y - 1.0D, z - 1.0D)).dot(VECTOR_3D[HashUtil.hash3D(seed, iX + 1L, iY + 1L, iZ + 1L) & 0x13]) };
/*     */     
/* 157 */     return this.interpolation.lerp(fractals, dots);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w, long seed) {
/* 163 */     long iX = (long)Math.floor(x);
/* 164 */     long iY = (long)Math.floor(y);
/* 165 */     long iZ = (long)Math.floor(z);
/* 166 */     long iW = (long)Math.floor(w);
/*     */     
/* 168 */     x -= iX;
/* 169 */     y -= iY;
/* 170 */     z -= iZ;
/* 171 */     w -= iW;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 177 */     double[] fractals = { this.fadeFunction.fade(x), this.fadeFunction.fade(y), this.fadeFunction.fade(z), this.fadeFunction.fade(w) };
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
/* 212 */     double[] dots = { (new Vector4D(x, y, z, w)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX, iY, iZ, iW) & 0x2F]), (new Vector4D(x - 1.0D, y, z, w)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX + 1L, iY, iZ, iW) & 0x2F]), (new Vector4D(x, y - 1.0D, z, w)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX, iY + 1L, iZ, iW) & 0x2F]), (new Vector4D(x - 1.0D, y - 1.0D, z, w)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX + 1L, iY + 1L, iZ, iW) & 0x2F]), (new Vector4D(x, y, z - 1.0D, w)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX, iY, iZ + 1L, iW) & 0x2F]), (new Vector4D(x - 1.0D, y, z - 1.0D, w)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX + 1L, iY, iZ + 1L, iW) & 0x2F]), (new Vector4D(x, y - 1.0D, z - 1.0D, w)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX, iY + 1L, iZ + 1L, iW) & 0x2F]), (new Vector4D(x - 1.0D, y - 1.0D, z - 1.0D, w)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX + 1L, iY + 1L, iZ + 1L, iW) & 0x2F]), (new Vector4D(x, y, z, w - 1.0D)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX, iY, iZ, iW + 1L) & 0x2F]), (new Vector4D(x - 1.0D, y, z, w - 1.0D)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX + 1L, iY, iZ, iW + 1L) & 0x2F]), (new Vector4D(x, y - 1.0D, z, w - 1.0D)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX, iY + 1L, iZ, iW + 1L) & 0x2F]), (new Vector4D(x - 1.0D, y - 1.0D, z, w - 1.0D)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX + 1L, iY + 1L, iZ, iW + 1L) & 0x2F]), (new Vector4D(x, y, z - 1.0D, w - 1.0D)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX, iY, iZ + 1L, iW + 1L) & 0x2F]), (new Vector4D(x - 1.0D, y, z - 1.0D, w - 1.0D)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX + 1L, iY, iZ + 1L, iW + 1L) & 0x2F]), (new Vector4D(x, y - 1.0D, z - 1.0D, w - 1.0D)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX, iY + 1L, iZ + 1L, iW + 1L) & 0x2F]), (new Vector4D(x - 1.0D, y - 1.0D, z - 1.0D, w - 1.0D)).dot(VECTOR_4D[HashUtil.hash4D(seed, iX + 1L, iY + 1L, iZ + 1L, iW + 1L) & 0x2F]) };
/*     */     
/* 214 */     return this.interpolation.lerp(fractals, dots);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/* 219 */     return evaluateNoise(x, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/* 224 */     return evaluateNoise(x, y, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/* 229 */     return evaluateNoise(x, y, z, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/* 234 */     return evaluateNoise(x, y, z, w, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getSeed() {
/* 239 */     return this.seed;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static PerlinNoiseBuilder newBuilder() {
/* 244 */     return new PerlinNoiseBuilder();
/*     */   }
/*     */   
/*     */   public static final class PerlinNoiseBuilder implements NoiseSourceBuilder {
/* 248 */     private long seed = 1729L;
/* 249 */     private Interpolation interpolation = Interpolation.LINEAR;
/* 250 */     private FadeFunction fadeFunction = FadeFunction.IMPROVED_PERLIN_NOISE;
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
/*     */     public PerlinNoiseBuilder setSeed(long seed) {
/* 264 */       this.seed = seed;
/* 265 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public PerlinNoiseBuilder setInterpolation(Interpolation interpolation) {
/* 276 */       if (interpolation == null) {
/* 277 */         throw new IllegalArgumentException("Interpolation cannot be null.");
/*     */       }
/* 279 */       this.interpolation = interpolation;
/* 280 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public PerlinNoiseBuilder setFadeFunction(FadeFunction fadeFunction) {
/* 291 */       if (fadeFunction == null) {
/* 292 */         throw new IllegalArgumentException("Fade function cannot be null.");
/*     */       }
/* 294 */       this.fadeFunction = fadeFunction;
/* 295 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public PerlinNoiseGenerator build() {
/* 301 */       return new PerlinNoiseGenerator(this.seed, this.interpolation, this.fadeFunction);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\perlin\PerlinNoiseGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */