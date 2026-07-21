/*     */ package de.articdive.jnoise.generators.noisegen.worley;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.noisegen.NoiseResult;
/*     */ import de.articdive.jnoise.core.api.noisegen.SeededExplicitNoiseGenerator;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import de.articdive.jnoise.core.util.HashUtil;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector1D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector2D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector3D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector4D;
/*     */ import de.articdive.jnoise.generators.noise_parameters.distance_functions.DistanceFunction;
/*     */ import de.articdive.jnoise.generators.noise_parameters.distance_functions.DistanceFunctionType;
/*     */ import java.util.Random;
/*     */ import java.util.function.IntToLongFunction;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class WorleyNoiseGenerator
/*     */   implements SeededExplicitNoiseGenerator<WorleyNoiseResult<Vector>>
/*     */ {
/*     */   private final long seed;
/*     */   private final DistanceFunction distanceFunction;
/*     */   private final IntToLongFunction fpAmountFunction;
/*     */   
/*     */   private WorleyNoiseGenerator(long seed, DistanceFunction distanceFunction, IntToLongFunction fpAmountFunction) {
/*  32 */     this.seed = seed;
/*  33 */     this.distanceFunction = distanceFunction;
/*  34 */     this.fpAmountFunction = fpAmountFunction;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, long seed) {
/*  39 */     return evaluateNoiseResult(x, seed).getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, long seed) {
/*  44 */     return evaluateNoiseResult(x, y, seed).getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, long seed) {
/*  49 */     return evaluateNoiseResult(x, y, z, seed).getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w, long seed) {
/*  54 */     return evaluateNoiseResult(x, y, z, w, seed).getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/*  59 */     return evaluateNoiseResult(x, this.seed).getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/*  64 */     return evaluateNoiseResult(x, y, this.seed).getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/*  69 */     return evaluateNoiseResult(x, y, z, this.seed).getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/*  74 */     return evaluateNoiseResult(x, y, z, w, this.seed).getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public WorleyNoiseResult<Vector> evaluateNoiseResult(double x, long seed) {
/*  80 */     long iX = (long)Math.floor(x);
/*  81 */     double shortestDistance = Double.MAX_VALUE;
/*  82 */     Vector1D closestPoint = null;
/*     */     
/*  84 */     for (int xOffset = -1; xOffset <= 1; xOffset++) {
/*  85 */       long secX = iX + xOffset;
/*     */ 
/*     */       
/*  88 */       int hash = HashUtil.hash1D(seed, secX);
/*  89 */       Random fpRNG = new Random(hash);
/*     */ 
/*     */       
/*  92 */       for (int i = 0; i < Math.max(1L, Math.min(this.fpAmountFunction.applyAsLong(hash), 10L)); i++) {
/*  93 */         double pointX = fpRNG.nextDouble() + secX;
/*  94 */         double distance = this.distanceFunction.distance(x, pointX);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  99 */         if (distance < shortestDistance) {
/* 100 */           shortestDistance = distance;
/* 101 */           closestPoint = new Vector1D(pointX);
/*     */         } 
/*     */       } 
/*     */     } 
/* 105 */     return new WorleyNoiseResult(shortestDistance, closestPoint);
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public WorleyNoiseResult<Vector> evaluateNoiseResult(double x, double y, long seed) {
/* 111 */     long iX = (long)Math.floor(x);
/* 112 */     long iY = (long)Math.floor(y);
/* 113 */     double shortestDistance = Double.MAX_VALUE;
/* 114 */     Vector2D closestPoint = null;
/*     */     
/* 116 */     for (int xOffset = -1; xOffset <= 1; xOffset++) {
/* 117 */       long secX = iX + xOffset;
/*     */       
/* 119 */       for (int yOffset = -1; yOffset <= 1; yOffset++) {
/*     */         
/* 121 */         long secY = iY + yOffset;
/*     */         
/* 123 */         int hash = HashUtil.hash2D(seed, secX, secY);
/* 124 */         Random fpRNG = new Random(hash);
/*     */ 
/*     */         
/* 127 */         for (int i = 0; i < Math.max(1L, Math.min(this.fpAmountFunction.applyAsLong(hash), 10L)); i++) {
/* 128 */           double pointX = fpRNG.nextDouble() + secX;
/* 129 */           double pointY = fpRNG.nextDouble() + secY;
/* 130 */           double distance = this.distanceFunction.distance(x, y, pointX, pointY);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 137 */           if (distance < shortestDistance) {
/* 138 */             shortestDistance = distance;
/* 139 */             closestPoint = new Vector2D(pointX, pointY);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 144 */     return new WorleyNoiseResult(shortestDistance, closestPoint);
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public WorleyNoiseResult<Vector> evaluateNoiseResult(double x, double y, double z, long seed) {
/* 150 */     long iX = (long)Math.floor(x);
/* 151 */     long iY = (long)Math.floor(y);
/* 152 */     long iZ = (long)Math.floor(z);
/* 153 */     double shortestDistance = Double.MAX_VALUE;
/* 154 */     Vector3D closestPoint = null;
/*     */     
/* 156 */     for (int xOffset = -1; xOffset <= 1; xOffset++) {
/* 157 */       long secX = iX + xOffset;
/*     */       
/* 159 */       for (int yOffset = -1; yOffset <= 1; yOffset++) {
/* 160 */         long secY = iY + yOffset;
/*     */         
/* 162 */         for (int zOffset = -1; zOffset <= 1; zOffset++) {
/* 163 */           long secZ = iZ + zOffset;
/*     */           
/* 165 */           int hash = HashUtil.hash3D(seed, secX, secY, secZ);
/* 166 */           Random fpRNG = new Random(hash);
/*     */ 
/*     */           
/* 169 */           for (int i = 0; i < Math.max(1L, Math.min(this.fpAmountFunction.applyAsLong(hash), 10L)); i++) {
/* 170 */             double pointX = fpRNG.nextDouble() + secX;
/* 171 */             double pointY = fpRNG.nextDouble() + secY;
/* 172 */             double pointZ = fpRNG.nextDouble() + secZ;
/* 173 */             double distance = this.distanceFunction.distance(x, y, z, pointX, pointY, pointZ);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 182 */             if (distance < shortestDistance) {
/* 183 */               shortestDistance = distance;
/* 184 */               closestPoint = new Vector3D(pointX, pointY, pointZ);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 191 */     return new WorleyNoiseResult(shortestDistance, closestPoint);
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public WorleyNoiseResult<Vector> evaluateNoiseResult(double x, double y, double z, double w, long seed) {
/* 197 */     long iX = (long)Math.floor(x);
/* 198 */     long iY = (long)Math.floor(y);
/* 199 */     long iZ = (long)Math.floor(z);
/* 200 */     long iW = (long)Math.floor(w);
/* 201 */     double shortestDistance = Double.MAX_VALUE;
/* 202 */     Vector4D closestPoint = null;
/*     */     
/* 204 */     for (int xOffset = -1; xOffset <= 1; xOffset++) {
/* 205 */       long secX = iX + xOffset;
/*     */       
/* 207 */       for (int yOffset = -1; yOffset <= 1; yOffset++) {
/* 208 */         long secY = iY + yOffset;
/*     */         
/* 210 */         for (int zOffset = -1; zOffset <= 1; zOffset++) {
/* 211 */           long secZ = iZ + zOffset;
/*     */           
/* 213 */           for (int wOffset = -1; wOffset <= 1; wOffset++) {
/* 214 */             long secW = iW + wOffset;
/*     */             
/* 216 */             int hash = HashUtil.hash4D(seed, secX, secY, secZ, secW);
/* 217 */             Random fpRNG = new Random(hash);
/*     */ 
/*     */             
/* 220 */             for (int i = 0; i < Math.max(1L, Math.min(this.fpAmountFunction.applyAsLong(hash), 10L)); i++) {
/* 221 */               double pointX = fpRNG.nextDouble() + secX;
/* 222 */               double pointY = fpRNG.nextDouble() + secY;
/* 223 */               double pointZ = fpRNG.nextDouble() + secZ;
/* 224 */               double pointW = fpRNG.nextDouble() + secW;
/* 225 */               double distance = this.distanceFunction.distance(x, y, z, w, pointX, pointY, pointZ, pointW);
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
/* 236 */               if (distance < shortestDistance) {
/* 237 */                 shortestDistance = distance;
/* 238 */                 closestPoint = new Vector4D(pointX, pointY, pointZ, pointW);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 246 */     return new WorleyNoiseResult(shortestDistance, closestPoint);
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public WorleyNoiseResult<Vector> evaluateNoiseResult(double x) {
/* 252 */     return evaluateNoiseResult(x, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public WorleyNoiseResult<Vector> evaluateNoiseResult(double x, double y) {
/* 258 */     return evaluateNoiseResult(x, y, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public WorleyNoiseResult<Vector> evaluateNoiseResult(double x, double y, double z) {
/* 264 */     return evaluateNoiseResult(x, y, z, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public WorleyNoiseResult<Vector> evaluateNoiseResult(double x, double y, double z, double w) {
/* 270 */     return evaluateNoiseResult(x, y, z, w, this.seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getSeed() {
/* 275 */     return this.seed;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static WorleyNoiseBuilder newBuilder() {
/* 280 */     return new WorleyNoiseBuilder();
/*     */   }
/*     */   
/*     */   public static final class WorleyNoiseBuilder implements NoiseSourceBuilder {
/* 284 */     private long seed = 1729L;
/* 285 */     private DistanceFunction distanceFunction = (DistanceFunction)DistanceFunctionType.EUCLIDEAN_SQUARED;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private IntToLongFunction fpAmountFunction = i -> 1L;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public WorleyNoiseBuilder setSeed(long seed) {
/* 300 */       this.seed = seed;
/* 301 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public WorleyNoiseBuilder setDistanceFunction(DistanceFunction distanceFunction) {
/* 312 */       if (distanceFunction == null) {
/* 313 */         throw new IllegalArgumentException("Distance function cannot be null.");
/*     */       }
/* 315 */       this.distanceFunction = distanceFunction;
/* 316 */       return this;
/*     */     }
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
/*     */     public WorleyNoiseBuilder setFeaturePointAmountFunction(IntToLongFunction fpAmountFunction) {
/* 329 */       if (fpAmountFunction == null) {
/* 330 */         throw new IllegalArgumentException("Featurepoint amount function cannot be null.");
/*     */       }
/* 332 */       this.fpAmountFunction = fpAmountFunction;
/* 333 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public WorleyNoiseGenerator build() {
/* 339 */       return new WorleyNoiseGenerator(this.seed, this.distanceFunction, this.fpAmountFunction);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\worley\WorleyNoiseGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */