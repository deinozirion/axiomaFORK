/*     */ package de.articdive.jnoise.modules.selection;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.modules.NoiseModule;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SelectionModule
/*     */   implements NoiseModule
/*     */ {
/*     */   private final NoiseSource a;
/*     */   private final NoiseSource b;
/*     */   private final NoiseSource controlSource;
/*     */   private final double boundary;
/*     */   
/*     */   private SelectionModule(@NotNull NoiseSource a, @NotNull NoiseSource b, @NotNull NoiseSource controlSource, double boundary) {
/*  20 */     this.a = a;
/*  21 */     this.b = b;
/*  22 */     this.controlSource = controlSource;
/*  23 */     this.boundary = boundary;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/*  28 */     if (this.controlSource.evaluateNoise(x) >= this.boundary) {
/*  29 */       return this.a.evaluateNoise(x);
/*     */     }
/*  31 */     return this.b.evaluateNoise(x);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/*  37 */     if (this.controlSource.evaluateNoise(x, y) >= this.boundary) {
/*  38 */       return this.a.evaluateNoise(x, y);
/*     */     }
/*  40 */     return this.b.evaluateNoise(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/*  46 */     if (this.controlSource.evaluateNoise(x, y, z) >= this.boundary) {
/*  47 */       return this.a.evaluateNoise(x, y, z);
/*     */     }
/*  49 */     return this.b.evaluateNoise(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/*  55 */     if (this.controlSource.evaluateNoise(x, y, z, w) >= this.boundary) {
/*  56 */       return this.a.evaluateNoise(x, y, z, w);
/*     */     }
/*  58 */     return this.b.evaluateNoise(x, y, z, w);
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public static SelectionModuleBuilder newBuilder() {
/*  64 */     return new SelectionModuleBuilder();
/*     */   }
/*     */   
/*     */   public static final class SelectionModuleBuilder implements NoiseSourceBuilder {
/*     */     private NoiseSource a;
/*     */     private NoiseSource b;
/*     */     private NoiseSource controlSource;
/*  71 */     private double boundary = 0.0D;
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
/*     */     public SelectionModuleBuilder setA(NoiseSource noiseSource) {
/*  84 */       if (noiseSource == null) {
/*  85 */         throw new IllegalArgumentException("First noise source cannot be null.");
/*     */       }
/*  87 */       this.a = noiseSource;
/*  88 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SelectionModuleBuilder setA(NoiseSourceBuilder noiseSourceBuilder) {
/*  99 */       if (noiseSourceBuilder == null) {
/* 100 */         throw new IllegalArgumentException("First noise source cannot be null.");
/*     */       }
/* 102 */       this.a = noiseSourceBuilder.build();
/* 103 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SelectionModuleBuilder setB(NoiseSource noiseSource) {
/* 114 */       if (noiseSource == null) {
/* 115 */         throw new IllegalArgumentException("Second noise source cannot be null.");
/*     */       }
/* 117 */       this.b = noiseSource;
/* 118 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SelectionModuleBuilder setB(NoiseSourceBuilder noiseSourceBuilder) {
/* 129 */       if (noiseSourceBuilder == null) {
/* 130 */         throw new IllegalArgumentException("Second noise source cannot be null.");
/*     */       }
/* 132 */       this.b = noiseSourceBuilder.build();
/* 133 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SelectionModuleBuilder setControl(NoiseSource noiseSource) {
/* 144 */       if (noiseSource == null) {
/* 145 */         throw new IllegalArgumentException("Second noise source cannot be null.");
/*     */       }
/* 147 */       this.controlSource = noiseSource;
/* 148 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SelectionModuleBuilder setControl(NoiseSourceBuilder noiseSourceBuilder) {
/* 159 */       if (noiseSourceBuilder == null) {
/* 160 */         throw new IllegalArgumentException("Second noise source cannot be null.");
/*     */       }
/* 162 */       this.controlSource = noiseSourceBuilder.build();
/* 163 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SelectionModuleBuilder setBoundary(double boundary) {
/* 174 */       this.boundary = boundary;
/* 175 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public SelectionModule build() {
/* 181 */       if (this.a == null) {
/* 182 */         throw new IllegalArgumentException("First noise source cannot be null.");
/*     */       }
/* 184 */       if (this.b == null) {
/* 185 */         throw new IllegalArgumentException("Second noise source cannot be null.");
/*     */       }
/* 187 */       if (this.controlSource == null) {
/* 188 */         throw new IllegalArgumentException("Control noise source cannot be null.");
/*     */       }
/* 190 */       return new SelectionModule(this.a, this.b, this.controlSource, this.boundary);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\modules\selection\SelectionModule.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */