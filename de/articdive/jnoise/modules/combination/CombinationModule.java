/*     */ package de.articdive.jnoise.modules.combination;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.modules.NoiseModule;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CombinationModule
/*     */   implements NoiseModule
/*     */ {
/*     */   private final NoiseSource a;
/*     */   private final NoiseSource b;
/*     */   private final Combiner combiner;
/*     */   
/*     */   private CombinationModule(@NotNull NoiseSource a, @NotNull NoiseSource b, @NotNull Combiner combiner) {
/*  18 */     this.a = a;
/*  19 */     this.b = b;
/*  20 */     this.combiner = combiner;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/*  25 */     return this.combiner.combine(this.a.evaluateNoise(x), this.b.evaluateNoise(x));
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/*  30 */     return this.combiner.combine(this.a.evaluateNoise(x, y), this.b.evaluateNoise(x, y));
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/*  35 */     return this.combiner.combine(this.a.evaluateNoise(x, y, z), this.b.evaluateNoise(x, y, z));
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/*  40 */     return this.combiner.combine(this.a.evaluateNoise(x, y, z, w), this.b.evaluateNoise(x, y, z, w));
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static CombinationModuleBuilder newBuilder() {
/*  45 */     return new CombinationModuleBuilder();
/*     */   }
/*     */   
/*     */   public static final class CombinationModuleBuilder implements NoiseSourceBuilder {
/*     */     private NoiseSource a;
/*     */     private NoiseSource b;
/*  51 */     private Combiner combiner = Combiner.ADD;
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
/*     */     public CombinationModuleBuilder setA(NoiseSource noiseSource) {
/*  64 */       if (noiseSource == null) {
/*  65 */         throw new IllegalArgumentException("First noise source cannot be null.");
/*     */       }
/*  67 */       this.a = noiseSource;
/*  68 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public CombinationModuleBuilder setA(NoiseSourceBuilder noiseSourceBuilder) {
/*  79 */       if (noiseSourceBuilder == null) {
/*  80 */         throw new IllegalArgumentException("First noise source cannot be null.");
/*     */       }
/*  82 */       this.a = noiseSourceBuilder.build();
/*  83 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public CombinationModuleBuilder setB(NoiseSource noiseSource) {
/*  94 */       if (noiseSource == null) {
/*  95 */         throw new IllegalArgumentException("Second noise source cannot be null.");
/*     */       }
/*  97 */       this.b = noiseSource;
/*  98 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public CombinationModuleBuilder setB(NoiseSourceBuilder noiseSourceBuilder) {
/* 109 */       if (noiseSourceBuilder == null) {
/* 110 */         throw new IllegalArgumentException("Second noise source cannot be null.");
/*     */       }
/* 112 */       this.b = noiseSourceBuilder.build();
/* 113 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public CombinationModuleBuilder setCombiner(Combiner combiner) {
/* 124 */       if (combiner == null) {
/* 125 */         throw new IllegalArgumentException("Combiner cannot be null.");
/*     */       }
/* 127 */       this.combiner = combiner;
/* 128 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public CombinationModule build() {
/* 134 */       if (this.a == null) {
/* 135 */         throw new IllegalArgumentException("First noise source cannot be null.");
/*     */       }
/* 137 */       if (this.b == null) {
/* 138 */         throw new IllegalArgumentException("Second noise source cannot be null.");
/*     */       }
/* 140 */       return new CombinationModule(this.a, this.b, this.combiner);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\modules\combination\CombinationModule.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */