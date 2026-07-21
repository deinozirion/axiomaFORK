/*     */ package de.articdive.jnoise.pipeline;
/*     */ 
/*     */ import de.articdive.jnoise.core.api.modifiers.NoiseModifier;
/*     */ import de.articdive.jnoise.core.api.noisegen.ExplicitNoiseGenerator;
/*     */ import de.articdive.jnoise.core.api.noisegen.NoiseResult;
/*     */ import de.articdive.jnoise.core.api.pipeline.ExplicitNoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSource;
/*     */ import de.articdive.jnoise.core.api.pipeline.NoiseSourceBuilder;
/*     */ import de.articdive.jnoise.core.api.transformers.DetailedTransformer;
/*     */ import de.articdive.jnoise.core.api.transformers.SimpleTransformer;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector2D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector3D;
/*     */ import de.articdive.jnoise.core.util.vectors.Vector4D;
/*     */ import de.articdive.jnoise.generators.noise_parameters.distance_functions.DistanceFunction;
/*     */ import de.articdive.jnoise.generators.noise_parameters.fade_functions.FadeFunction;
/*     */ import de.articdive.jnoise.generators.noise_parameters.interpolation.Interpolation;
/*     */ import de.articdive.jnoise.generators.noise_parameters.simplex_variants.Simplex2DVariant;
/*     */ import de.articdive.jnoise.generators.noise_parameters.simplex_variants.Simplex3DVariant;
/*     */ import de.articdive.jnoise.generators.noise_parameters.simplex_variants.Simplex4DVariant;
/*     */ import de.articdive.jnoise.generators.noisegen.constant.ConstantNoiseGenerator;
/*     */ import de.articdive.jnoise.generators.noisegen.opensimplex.FastSimplexNoiseGenerator;
/*     */ import de.articdive.jnoise.generators.noisegen.opensimplex.SuperSimplexNoiseGenerator;
/*     */ import de.articdive.jnoise.generators.noisegen.perlin.PerlinNoiseGenerator;
/*     */ import de.articdive.jnoise.generators.noisegen.value.ValueNoiseGenerator;
/*     */ import de.articdive.jnoise.generators.noisegen.white.WhiteNoiseGenerator;
/*     */ import de.articdive.jnoise.generators.noisegen.worley.WorleyNoiseGenerator;
/*     */ import de.articdive.jnoise.generators.noisegen.worley.WorleyNoiseResult;
/*     */ import de.articdive.jnoise.modifiers.absolute_value.AbsoluteValueModifier;
/*     */ import de.articdive.jnoise.modifiers.clamp.ClampModifier;
/*     */ import de.articdive.jnoise.modifiers.inverter.InvertModifier;
/*     */ import de.articdive.jnoise.modules.combination.CombinationModule;
/*     */ import de.articdive.jnoise.modules.combination.Combiner;
/*     */ import de.articdive.jnoise.modules.octavation.OctavationModule;
/*     */ import de.articdive.jnoise.modules.octavation.fractal_functions.FractalFunction;
/*     */ import de.articdive.jnoise.transformers.scale.ScaleTransformer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.function.IntToLongFunction;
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
/*     */ public class JNoise
/*     */   implements NoiseSource
/*     */ {
/*     */   protected final SimpleTransformer[] simpleTransformers;
/*     */   protected final DetailedTransformer[] detailedTransformers;
/*     */   protected final NoiseModifier[] modifiers;
/*     */   private final NoiseSource source;
/*     */   
/*     */   protected JNoise(@NotNull SimpleTransformer[] simpleTransformers, @NotNull DetailedTransformer[] detailedTransformers, @NotNull NoiseSource source, @NotNull NoiseModifier[] modifiers) {
/*  61 */     this.simpleTransformers = simpleTransformers;
/*  62 */     this.detailedTransformers = detailedTransformers;
/*  63 */     this.source = source;
/*  64 */     this.modifiers = modifiers;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x) {
/*  69 */     for (SimpleTransformer simpleTransformer : this.simpleTransformers) {
/*  70 */       x = simpleTransformer.transformX(x);
/*     */     }
/*  72 */     for (DetailedTransformer detailedTransformer : this.detailedTransformers) {
/*  73 */       x = detailedTransformer.transform(x);
/*     */     }
/*  75 */     double output = this.source.evaluateNoise(x);
/*  76 */     for (NoiseModifier modifier : this.modifiers) {
/*  77 */       output = modifier.apply(output);
/*     */     }
/*  79 */     return output;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y) {
/*  84 */     for (SimpleTransformer simpleTransformer : this.simpleTransformers) {
/*  85 */       x = simpleTransformer.transformX(x);
/*  86 */       y = simpleTransformer.transformY(y);
/*     */     } 
/*  88 */     for (DetailedTransformer detailedTransformer : this.detailedTransformers) {
/*  89 */       Vector2D vector2D = detailedTransformer.transform(x, y);
/*  90 */       x = vector2D.x();
/*  91 */       y = vector2D.y();
/*     */     } 
/*  93 */     double output = this.source.evaluateNoise(x, y);
/*  94 */     for (NoiseModifier modifier : this.modifiers) {
/*  95 */       output = modifier.apply(output);
/*     */     }
/*  97 */     return output;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z) {
/* 102 */     for (SimpleTransformer simpleTransformer : this.simpleTransformers) {
/* 103 */       x = simpleTransformer.transformX(x);
/* 104 */       y = simpleTransformer.transformY(y);
/* 105 */       z = simpleTransformer.transformZ(z);
/*     */     } 
/* 107 */     for (DetailedTransformer detailedTransformer : this.detailedTransformers) {
/* 108 */       Vector3D vector3D = detailedTransformer.transform(x, y, z);
/* 109 */       x = vector3D.x();
/* 110 */       y = vector3D.y();
/* 111 */       z = vector3D.z();
/*     */     } 
/* 113 */     double output = this.source.evaluateNoise(x, y, z);
/* 114 */     for (NoiseModifier modifier : this.modifiers) {
/* 115 */       output = modifier.apply(output);
/*     */     }
/* 117 */     return output;
/*     */   }
/*     */ 
/*     */   
/*     */   public double evaluateNoise(double x, double y, double z, double w) {
/* 122 */     for (SimpleTransformer simpleTransformer : this.simpleTransformers) {
/* 123 */       x = simpleTransformer.transformX(x);
/* 124 */       y = simpleTransformer.transformY(y);
/* 125 */       z = simpleTransformer.transformZ(z);
/* 126 */       w = simpleTransformer.transformW(w);
/*     */     } 
/* 128 */     for (DetailedTransformer detailedTransformer : this.detailedTransformers) {
/* 129 */       Vector4D vector4D = detailedTransformer.transform(x, y, z, w);
/* 130 */       x = vector4D.x();
/* 131 */       y = vector4D.y();
/* 132 */       z = vector4D.z();
/* 133 */       w = vector4D.w();
/*     */     } 
/* 135 */     double output = this.source.evaluateNoise(x, y, z, w);
/* 136 */     for (NoiseModifier modifier : this.modifiers) {
/* 137 */       output = modifier.apply(output);
/*     */     }
/* 139 */     return output;
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public static JNoiseBuilder<NoiseResult> newBuilder() {
/* 145 */     return new JNoiseBuilder<>();
/*     */   }
/*     */   
/*     */   public static final class JNoiseBuilder<T extends NoiseResult>
/*     */     implements NoiseSourceBuilder {
/* 150 */     private final List<SimpleTransformer> simpleTransformers = new ArrayList<>();
/* 151 */     private final List<DetailedTransformer> detailedTransformers = new ArrayList<>();
/* 152 */     private final List<NoiseModifier> modifiers = new LinkedList<>();
/*     */ 
/*     */ 
/*     */     
/*     */     private NoiseSource source;
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<T> addSimpleTransformer(@NotNull SimpleTransformer transformer) {
/* 162 */       this.simpleTransformers.add(transformer);
/* 163 */       return this;
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<T> scale(double factor) {
/* 168 */       this.simpleTransformers.add(new ScaleTransformer(factor));
/* 169 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<T> addDetailedTransformer(@NotNull DetailedTransformer transformer) {
/* 175 */       this.detailedTransformers.add(transformer);
/* 176 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> setNoiseSource(@NotNull NoiseSource source) {
/* 182 */       this.source = source;
/* 183 */       return this;
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> setNoiseSource(@NotNull NoiseSourceBuilder sourceBuilder) {
/* 188 */       this.source = sourceBuilder.build();
/* 189 */       return this;
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public <K extends NoiseResult> JNoiseBuilder<K> setNoiseSource(@NotNull ExplicitNoiseGenerator<K> noiseGenerator) {
/* 194 */       this.source = (NoiseSource)noiseGenerator;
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
/*     */     public JNoiseBuilder<?> octavation(@NotNull NoiseSource a, int octaves, double persistence, double lacunarity, @NotNull FractalFunction fractalFunction, boolean incrementSeed) {
/* 206 */       return setNoiseSource((NoiseSource)OctavationModule.newBuilder()
/* 207 */           .setNoiseSource(a)
/* 208 */           .setOctaves(octaves)
/* 209 */           .setPersistence(persistence)
/* 210 */           .setLacunarity(lacunarity)
/* 211 */           .setFractalFunction(fractalFunction)
/* 212 */           .setIncrementSeed(incrementSeed)
/* 213 */           .build());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> octavation(@NotNull OctavationModule.OctavationModuleBuilder builder) {
/* 219 */       return setNoiseSource((NoiseSourceBuilder)builder);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> octavation(@NotNull OctavationModule module) {
/* 224 */       return setNoiseSource((NoiseSource)module);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> octavate(int octaves, double persistence, double lacunarity, @NotNull FractalFunction fractalFunction, boolean incrementSeed) {
/* 234 */       if (this.source == null) {
/* 235 */         throw new IllegalArgumentException("Cannot octavate an empty noise source.");
/*     */       }
/* 237 */       return setNoiseSource((NoiseSource)OctavationModule.newBuilder()
/* 238 */           .setNoiseSource(this.source)
/* 239 */           .setOctaves(octaves)
/* 240 */           .setPersistence(persistence)
/* 241 */           .setLacunarity(lacunarity)
/* 242 */           .setFractalFunction(fractalFunction)
/* 243 */           .setIncrementSeed(incrementSeed)
/* 244 */           .build());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> combination(@NotNull NoiseSource a, @NotNull NoiseSource b, @NotNull Combiner combiner) {
/* 250 */       return setNoiseSource((NoiseSource)CombinationModule.newBuilder()
/* 251 */           .setA(a)
/* 252 */           .setB(b)
/* 253 */           .setCombiner(combiner)
/* 254 */           .build());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> combination(@NotNull CombinationModule.CombinationModuleBuilder builder) {
/* 260 */       return setNoiseSource((NoiseSourceBuilder)builder);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> combination(@NotNull CombinationModule module) {
/* 265 */       return setNoiseSource((NoiseSource)module);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> combine(@NotNull NoiseSource b, @NotNull Combiner combiner) {
/* 270 */       if (this.source == null) {
/* 271 */         throw new IllegalArgumentException("Cannot combine to an empty noise source.");
/*     */       }
/* 273 */       return setNoiseSource((NoiseSource)CombinationModule.newBuilder()
/* 274 */           .setA(this.source)
/* 275 */           .setB(b)
/* 276 */           .setCombiner(combiner)
/* 277 */           .build());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> perlin(long seed, @NotNull Interpolation interpolation, @NotNull FadeFunction fadeFunction) {
/* 283 */       return setNoiseSource(
/* 284 */           (NoiseSource)PerlinNoiseGenerator.newBuilder().setSeed(seed).setInterpolation(interpolation).setFadeFunction(fadeFunction).build());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> perlin(@NotNull PerlinNoiseGenerator.PerlinNoiseBuilder builder) {
/* 290 */       return setNoiseSource((NoiseSourceBuilder)builder);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> perlin(@NotNull PerlinNoiseGenerator generator) {
/* 295 */       return setNoiseSource((NoiseSource)generator);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> fastSimplex(long seed, @NotNull Simplex2DVariant variant2D, @NotNull Simplex3DVariant variant3D, @NotNull Simplex4DVariant variant4D) {
/* 305 */       return setNoiseSource(
/* 306 */           (NoiseSource)FastSimplexNoiseGenerator.newBuilder().setSeed(seed)
/* 307 */           .setVariant2D(variant2D)
/* 308 */           .setVariant3D(variant3D)
/* 309 */           .setVariant4D(variant4D)
/* 310 */           .build());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> fastSimplex(@NotNull FastSimplexNoiseGenerator.FastSimplexNoiseBuilder builder) {
/* 316 */       return setNoiseSource((NoiseSourceBuilder)builder);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> fastSimplex(@NotNull FastSimplexNoiseGenerator generator) {
/* 321 */       return setNoiseSource((NoiseSource)generator);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> superSimplex(long seed, @NotNull Simplex2DVariant variant2D, @NotNull Simplex3DVariant variant3D, @NotNull Simplex4DVariant variant4D) {
/* 331 */       return setNoiseSource((NoiseSource)SuperSimplexNoiseGenerator.newBuilder().setSeed(seed)
/* 332 */           .setVariant2D(variant2D)
/* 333 */           .setVariant3D(variant3D)
/* 334 */           .setVariant4D(variant4D)
/* 335 */           .build());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> superSimplex(@NotNull SuperSimplexNoiseGenerator.SuperSimplexNoiseBuilder builder) {
/* 341 */       return setNoiseSource((NoiseSourceBuilder)builder);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> superSimplex(@NotNull SuperSimplexNoiseGenerator generator) {
/* 346 */       return setNoiseSource((NoiseSource)generator);
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> value(long seed, @NotNull Interpolation interpolation, @NotNull FadeFunction fadeFunction) {
/* 352 */       return setNoiseSource(
/* 353 */           (NoiseSource)ValueNoiseGenerator.newBuilder().setSeed(seed).setInterpolation(interpolation).setFadeFunction(fadeFunction).build());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> value(@NotNull ValueNoiseGenerator.ValueNoiseBuilder builder) {
/* 359 */       return setNoiseSource((NoiseSourceBuilder)builder);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> value(@NotNull ValueNoiseGenerator generator) {
/* 364 */       return setNoiseSource((NoiseSource)generator);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> white(long seed) {
/* 369 */       return setNoiseSource((NoiseSource)WhiteNoiseGenerator.newBuilder().setSeed(seed).build());
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> white(@NotNull WhiteNoiseGenerator.WhiteNoiseBuilder builder) {
/* 374 */       return setNoiseSource((NoiseSourceBuilder)builder);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> white(@NotNull WhiteNoiseGenerator generator) {
/* 379 */       return setNoiseSource((NoiseSource)generator);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<WorleyNoiseResult<Vector>> worley(long seed, @NotNull DistanceFunction distanceFunction, @NotNull IntToLongFunction fpFunction) {
/* 384 */       this.source = (NoiseSource)WorleyNoiseGenerator.newBuilder().setSeed(seed).setDistanceFunction(distanceFunction).setFeaturePointAmountFunction(fpFunction).build();
/* 385 */       return (JNoiseBuilder)this;
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<WorleyNoiseResult<Vector>> worley(@NotNull WorleyNoiseGenerator.WorleyNoiseBuilder builder) {
/* 390 */       this.source = (NoiseSource)builder.build();
/* 391 */       return (JNoiseBuilder)this;
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<WorleyNoiseResult<Vector>> worley(@NotNull WorleyNoiseGenerator generator) {
/* 396 */       this.source = (NoiseSource)generator;
/* 397 */       return (JNoiseBuilder)this;
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> constant(double constant) {
/* 402 */       return setNoiseSource((NoiseSource)ConstantNoiseGenerator.newBuilder().setConstant(constant).build());
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> constant(@NotNull ConstantNoiseGenerator.ConstantNoiseBuilder builder) {
/* 407 */       return setNoiseSource((NoiseSourceBuilder)builder);
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<?> constant(@NotNull ConstantNoiseGenerator generator) {
/* 412 */       return setNoiseSource((NoiseSource)generator);
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<T> addModifier(@NotNull NoiseModifier noiseModifier) {
/* 418 */       this.modifiers.add(noiseModifier);
/* 419 */       return this;
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<T> abs() {
/* 424 */       return addModifier((NoiseModifier)new AbsoluteValueModifier());
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<T> clamp(double a, double b) {
/* 429 */       return addModifier((NoiseModifier)new ClampModifier(a, b));
/*     */     }
/*     */     
/*     */     @NotNull
/*     */     public JNoiseBuilder<T> invert() {
/* 434 */       return addModifier((NoiseModifier)new InvertModifier());
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoise build() {
/* 440 */       if (this.source == null) {
/* 441 */         throw new IllegalArgumentException("Source must be defined.");
/*     */       }
/* 443 */       return new JNoise(this.simpleTransformers
/* 444 */           .<SimpleTransformer>toArray(new SimpleTransformer[0]), this.detailedTransformers
/* 445 */           .<DetailedTransformer>toArray(new DetailedTransformer[0]), this.source, this.modifiers
/*     */           
/* 447 */           .<NoiseModifier>toArray(new NoiseModifier[0]));
/*     */     }
/*     */ 
/*     */     
/*     */     @NotNull
/*     */     public JNoiseDetailed<T> buildDetailed() {
/* 453 */       if (this.source == null) {
/* 454 */         throw new IllegalArgumentException("Source must be defined.");
/*     */       }
/* 456 */       if (!(this.source instanceof ExplicitNoiseSource)) {
/* 457 */         throw new IllegalArgumentException("To use explicit NoiseResults the generator must be explicit.");
/*     */       }
/* 459 */       return new JNoiseDetailed<>(this.simpleTransformers
/* 460 */           .<SimpleTransformer>toArray(new SimpleTransformer[0]), this.detailedTransformers
/* 461 */           .<DetailedTransformer>toArray(new DetailedTransformer[0]), (ExplicitNoiseSource<T>)this.source, this.modifiers
/*     */           
/* 463 */           .<NoiseModifier>toArray(new NoiseModifier[0]));
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\pipeline\JNoise.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */