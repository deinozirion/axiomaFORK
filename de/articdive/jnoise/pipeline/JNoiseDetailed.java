/*     */ package de.articdive.jnoise.pipeline;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.modifiers.NoiseModifier;
/*     */ import de.articdive.jnoise.core.api.noisegen.NoiseResult;
/*     */ import de.articdive.jnoise.core.api.pipeline.ExplicitNoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.transformers.DetailedTransformer;
/*     */ import de.articdive.jnoise.core.api.transformers.SimpleTransformer;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector2D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector3D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector4D;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JNoiseDetailed<NR extends NoiseResult>
/*     */   extends JNoise
/*     */   implements ExplicitNoiseSource<NR>
/*     */ {
/*     */   private final ExplicitNoiseSource<NR> source;
/*     */   
/*     */   protected JNoiseDetailed(@NotNull SimpleTransformer[] simpleTransformers, @NotNull DetailedTransformer[] detailedTransformers, @NotNull ExplicitNoiseSource<NR> source, @NotNull NoiseModifier[] modifiers) {
/*  27 */     super(simpleTransformers, detailedTransformers, (NoiseSource)source, modifiers);
/*  28 */     this.source = source;
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public NR evaluateNoiseResult(double x) {
/*  34 */     for (SimpleTransformer simpleTransformer : this.simpleTransformers) {
/*  35 */       x = simpleTransformer.transformX(x);
/*     */     }
/*  37 */     for (DetailedTransformer detailedTransformer : this.detailedTransformers) {
/*  38 */       x = detailedTransformer.transform(x);
/*     */     }
/*  40 */     NoiseResult noiseResult = this.source.evaluateNoiseResult(x);
/*  41 */     for (NoiseModifier modifier : this.modifiers) {
/*  42 */       noiseResult.setValue(modifier.apply(noiseResult.getValue()));
/*     */     }
/*  44 */     return (NR)noiseResult;
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public NR evaluateNoiseResult(double x, double y) {
/*  50 */     for (SimpleTransformer simpleTransformer : this.simpleTransformers) {
/*  51 */       x = simpleTransformer.transformX(x);
/*  52 */       y = simpleTransformer.transformY(y);
/*     */     } 
/*  54 */     for (DetailedTransformer detailedTransformer : this.detailedTransformers) {
/*  55 */       Vector2D vector2D = detailedTransformer.transform(x, y);
/*  56 */       x = vector2D.x();
/*  57 */       y = vector2D.y();
/*     */     } 
/*  59 */     NoiseResult noiseResult = this.source.evaluateNoiseResult(x, y);
/*  60 */     for (NoiseModifier modifier : this.modifiers) {
/*  61 */       noiseResult.setValue(modifier.apply(noiseResult.getValue()));
/*     */     }
/*  63 */     return (NR)noiseResult;
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public NR evaluateNoiseResult(double x, double y, double z) {
/*  69 */     for (SimpleTransformer simpleTransformer : this.simpleTransformers) {
/*  70 */       x = simpleTransformer.transformX(x);
/*  71 */       y = simpleTransformer.transformY(y);
/*  72 */       z = simpleTransformer.transformZ(z);
/*     */     } 
/*  74 */     for (DetailedTransformer detailedTransformer : this.detailedTransformers) {
/*  75 */       Vector3D vector3D = detailedTransformer.transform(x, y, z);
/*  76 */       x = vector3D.x();
/*  77 */       y = vector3D.y();
/*  78 */       z = vector3D.z();
/*     */     } 
/*  80 */     NoiseResult noiseResult = this.source.evaluateNoiseResult(x, y, z);
/*  81 */     for (NoiseModifier modifier : this.modifiers) {
/*  82 */       noiseResult.setValue(modifier.apply(noiseResult.getValue()));
/*     */     }
/*  84 */     return (NR)noiseResult;
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public NR evaluateNoiseResult(double x, double y, double z, double w) {
/*  90 */     for (SimpleTransformer simpleTransformer : this.simpleTransformers) {
/*  91 */       x = simpleTransformer.transformX(x);
/*  92 */       y = simpleTransformer.transformY(y);
/*  93 */       z = simpleTransformer.transformZ(z);
/*  94 */       w = simpleTransformer.transformW(w);
/*     */     } 
/*  96 */     for (DetailedTransformer detailedTransformer : this.detailedTransformers) {
/*  97 */       Vector4D vector4D = detailedTransformer.transform(x, y, z, w);
/*  98 */       x = vector4D.x();
/*  99 */       y = vector4D.y();
/* 100 */       z = vector4D.z();
/* 101 */       w = vector4D.w();
/*     */     } 
/* 103 */     NoiseResult noiseResult = this.source.evaluateNoiseResult(x, y, z, w);
/* 104 */     for (NoiseModifier modifier : this.modifiers) {
/* 105 */       noiseResult.setValue(modifier.apply(noiseResult.getValue()));
/*     */     }
/* 107 */     return (NR)noiseResult;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\pipeline\JNoiseDetailed.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */