/*     */ package de.articdive.jnoise.generators.noisegen.white;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.noisegen.SeededNoiseGenerator;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class WhiteNoiseGenerator
/*     */   implements SeededNoiseGenerator
/*     */ {
/*     */   private final long seed;
/*     */   
/*     */   private WhiteNoiseGenerator(long seed) {
/*  21 */     this.seed = seed;
/*     */   }
/*     */   
/*     */   public double evaluateNoise(double x, long seed) {
/*  25 */     return evaluateCoord1D((long)Math.floor(x), seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, long seed) {
/*  30 */     return evaluateCoord2D((long)Math.floor(x), (long)Math.floor(y), seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, long seed) {
/*  35 */     return evaluateCoord3D((long)Math.floor(x), (long)Math.floor(y), (long)Math.floor(z), seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w, long seed) {
/*  40 */     return evaluateCoord4D((long)Math.floor(x), (long)Math.floor(y), (long)Math.floor(z), (long)Math.floor(w), seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/*  45 */     return evaluateNoise(x, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/*  50 */     return evaluateNoise(x, y, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/*  55 */     return evaluateNoise(x, y, z, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/*  60 */     return evaluateNoise(x, y, z, w, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getSeed() {
/*  65 */     return this.seed;
/*     */   }
/*     */   
/*     */   private static double evaluateCoord1D(long x, long seed) {
/*  69 */     int n = (int)(seed ^ 1619L * x);
/*     */     
/*  71 */     return (n * n * n * 60493) / 2.147483648E9D;
/*     */   }
/*     */   
/*     */   private static double evaluateCoord2D(long x, long y, long seed) {
/*  75 */     int n = (int)(seed ^ 1619L * x);
/*  76 */     n = (int)(n ^ 31337L * y);
/*     */     
/*  78 */     return (n * n * n * 60493) / 2.147483648E9D;
/*     */   }
/*     */   
/*     */   private static double evaluateCoord3D(long x, long y, long z, long seed) {
/*  82 */     int n = (int)(seed ^ 1619L * x);
/*  83 */     n = (int)(n ^ 31337L * y);
/*  84 */     n = (int)(n ^ 6971L * z);
/*     */     
/*  86 */     return (n * n * n * 60493) / 2.147483648E9D;
/*     */   }
/*     */   
/*     */   private static double evaluateCoord4D(long x, long y, long z, long w, long seed) {
/*  90 */     int n = (int)(seed ^ 1619L * x);
/*  91 */     n = (int)(n ^ 31337L * y);
/*  92 */     n = (int)(n ^ 6971L * z);
/*  93 */     n = (int)(n ^ 1013L * w);
/*     */     
/*  95 */     return (n * n * n * 60493) / 2.147483648E9D;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static WhiteNoiseBuilder newBuilder() {
/* 100 */     return new WhiteNoiseBuilder();
/*     */   }
/*     */   
/*     */   public static final class WhiteNoiseBuilder implements NoiseSourceBuilder {
/* 104 */     private long seed = 1729L;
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
/*     */     public WhiteNoiseBuilder setSeed(long seed) {
/* 118 */       this.seed = seed;
/* 119 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public WhiteNoiseGenerator build() {
/* 125 */       return new WhiteNoiseGenerator(this.seed);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\white\WhiteNoiseGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */