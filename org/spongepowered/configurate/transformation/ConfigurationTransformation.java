/*     */ package org.spongepowered.configurate.transformation;
/*     */ 
/*     */ import java.util.NavigableMap;
/*     */ import java.util.Objects;
/*     */ import java.util.TreeMap;
/*     */ import java.util.function.Consumer;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.NodePath;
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
/*     */ @FunctionalInterface
/*     */ public interface ConfigurationTransformation
/*     */ {
/*  44 */   public static final Object WILDCARD_OBJECT = new Object();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static ConfigurationTransformation empty() {
/*  55 */     return node -> {
/*     */       
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Builder builder() {
/*  65 */     return new Builder();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static VersionedBuilder versionedBuilder() {
/*  75 */     return new VersionedBuilder();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static ConfigurationTransformation chain(ConfigurationTransformation... transformations) {
/*  86 */     if (((ConfigurationTransformation[])Objects.requireNonNull((T)transformations, "transformations")).length == 0) {
/*  87 */       throw new IllegalArgumentException("Cannot chain an empty array of transformations!");
/*     */     }
/*     */     
/*  90 */     if (transformations.length == 1) {
/*  91 */       return transformations[0];
/*     */     }
/*  93 */     return new ChainedConfigurationTransformation(transformations);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void apply(ConfigurationNode paramConfigurationNode) throws ConfigurateException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Builder
/*     */   {
/* 111 */     private MoveStrategy strategy = MoveStrategy.OVERWRITE;
/*     */     private final NavigableMap<NodePath, TransformAction> actions;
/*     */     
/*     */     Builder() {
/* 115 */       this.actions = new TreeMap<>(NodePathComparator.INSTANCE);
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
/*     */     public Builder addAction(NodePath path, TransformAction action) {
/* 127 */       this.actions.put(Objects.<NodePath>requireNonNull(path, "path"), Objects.<TransformAction>requireNonNull(action, "action"));
/* 128 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public MoveStrategy moveStrategy() {
/* 138 */       return this.strategy;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder moveStrategy(MoveStrategy strategy) {
/* 149 */       this.strategy = Objects.<MoveStrategy>requireNonNull(strategy, "strategy");
/* 150 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ConfigurationTransformation build() {
/* 160 */       if (this.actions.isEmpty()) {
/* 161 */         throw new IllegalArgumentException("At least one action must be specified to build a transformation");
/*     */       }
/* 163 */       return new SingleConfigurationTransformation(this.actions, this.strategy);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class VersionedBuilder
/*     */   {
/* 173 */     private NodePath versionKey = NodePath.path(new Object[] { "version" });
/* 174 */     private final NavigableMap<Integer, ConfigurationTransformation> versions = new TreeMap<>();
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
/*     */     public VersionedBuilder versionKey(Object... versionKey) {
/* 186 */       this.versionKey = NodePath.of(versionKey);
/* 187 */       return this;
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
/*     */ 
/*     */ 
/*     */     
/*     */     public VersionedBuilder addVersion(int version, ConfigurationTransformation transformation) {
/* 202 */       if (version < 0) {
/* 203 */         throw new IllegalArgumentException("Version must be at least 0");
/*     */       }
/* 205 */       if (this.versions.putIfAbsent(Integer.valueOf(version), Objects.<ConfigurationTransformation>requireNonNull(transformation, "transformation")) != null) {
/* 206 */         throw new IllegalArgumentException("Version '" + version + "' has been specified multiple times.");
/*     */       }
/* 208 */       return this;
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public VersionedBuilder addVersion(int version, ConfigurationTransformation... transformations) {
/* 224 */       return addVersion(version, ConfigurationTransformation.chain(transformations));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public VersionedBuilder makeVersion(int version, Consumer<? super ConfigurationTransformation.Builder> maker) {
/* 241 */       ConfigurationTransformation.Builder builder = ConfigurationTransformation.builder();
/* 242 */       maker.accept(builder);
/* 243 */       return addVersion(version, builder.build());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ConfigurationTransformation.Versioned build() {
/* 253 */       if (this.versions.isEmpty()) {
/* 254 */         throw new IllegalArgumentException("At least one version must be specified to build a transformation");
/*     */       }
/* 256 */       return new VersionedTransformation(this.versionKey, this.versions);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface Versioned
/*     */     extends ConfigurationTransformation
/*     */   {
/*     */     public static final int VERSION_UNKNOWN = -1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     NodePath versionKey();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int latestVersion();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default int version(ConfigurationNode node) {
/* 299 */       return node.node((Iterable)versionKey()).getInt(-1);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\transformation\ConfigurationTransformation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */