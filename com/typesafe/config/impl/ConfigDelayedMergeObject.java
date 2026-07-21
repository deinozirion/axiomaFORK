/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigMergeable;
/*     */ import com.typesafe.config.ConfigObject;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ConfigDelayedMergeObject
/*     */   extends AbstractConfigObject
/*     */   implements Unmergeable, ReplaceableMergeStack
/*     */ {
/*     */   private final List<AbstractConfigValue> stack;
/*     */   
/*     */   ConfigDelayedMergeObject(ConfigOrigin origin, List<AbstractConfigValue> stack) {
/*  27 */     super(origin);
/*  28 */     this.stack = stack;
/*     */     
/*  30 */     if (stack.isEmpty()) {
/*  31 */       throw new ConfigException.BugOrBroken("creating empty delayed merge object");
/*     */     }
/*  33 */     if (!(stack.get(0) instanceof AbstractConfigObject)) {
/*  34 */       throw new ConfigException.BugOrBroken("created a delayed merge object not guaranteed to be an object");
/*     */     }
/*     */     
/*  37 */     for (AbstractConfigValue v : stack) {
/*  38 */       if (v instanceof ConfigDelayedMerge || v instanceof ConfigDelayedMergeObject) {
/*  39 */         throw new ConfigException.BugOrBroken("placed nested DelayedMerge in a ConfigDelayedMergeObject, should have consolidated stack");
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected ConfigDelayedMergeObject newCopy(ResolveStatus status, ConfigOrigin origin) {
/*  46 */     if (status != resolveStatus()) {
/*  47 */       throw new ConfigException.BugOrBroken("attempt to create resolved ConfigDelayedMergeObject");
/*     */     }
/*  49 */     return new ConfigDelayedMergeObject(origin, this.stack);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveResult<? extends AbstractConfigObject> resolveSubstitutions(ResolveContext context, ResolveSource source) throws AbstractConfigValue.NotPossibleToResolve {
/*  55 */     ResolveResult<? extends AbstractConfigValue> merged = ConfigDelayedMerge.resolveSubstitutions(this, this.stack, context, source);
/*     */     
/*  57 */     return merged.asObjectResult();
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigValue makeReplacement(ResolveContext context, int skipping) {
/*  62 */     return ConfigDelayedMerge.makeReplacement(context, this.stack, skipping);
/*     */   }
/*     */ 
/*     */   
/*     */   ResolveStatus resolveStatus() {
/*  67 */     return ResolveStatus.UNRESOLVED;
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigValue replaceChild(AbstractConfigValue child, AbstractConfigValue replacement) {
/*  72 */     List<AbstractConfigValue> newStack = replaceChildInList(this.stack, child, replacement);
/*  73 */     if (newStack == null) {
/*  74 */       return null;
/*     */     }
/*  76 */     return new ConfigDelayedMergeObject(origin(), newStack);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasDescendant(AbstractConfigValue descendant) {
/*  81 */     return hasDescendantInList(this.stack, descendant);
/*     */   }
/*     */ 
/*     */   
/*     */   ConfigDelayedMergeObject relativized(Path prefix) {
/*  86 */     List<AbstractConfigValue> newStack = new ArrayList<>();
/*  87 */     for (AbstractConfigValue o : this.stack) {
/*  88 */       newStack.add(o.relativized(prefix));
/*     */     }
/*  90 */     return new ConfigDelayedMergeObject(origin(), newStack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean ignoresFallbacks() {
/*  95 */     return ConfigDelayedMerge.stackIgnoresFallbacks(this.stack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final ConfigDelayedMergeObject mergedWithTheUnmergeable(Unmergeable fallback) {
/* 100 */     requireNotIgnoringFallbacks();
/*     */     
/* 102 */     return (ConfigDelayedMergeObject)mergedWithTheUnmergeable(this.stack, fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final ConfigDelayedMergeObject mergedWithObject(AbstractConfigObject fallback) {
/* 107 */     return mergedWithNonObject(fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final ConfigDelayedMergeObject mergedWithNonObject(AbstractConfigValue fallback) {
/* 112 */     requireNotIgnoringFallbacks();
/*     */     
/* 114 */     return (ConfigDelayedMergeObject)mergedWithNonObject(this.stack, fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigDelayedMergeObject withFallback(ConfigMergeable mergeable) {
/* 119 */     return (ConfigDelayedMergeObject)super.withFallback(mergeable);
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigDelayedMergeObject withOnlyKey(String key) {
/* 124 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigDelayedMergeObject withoutKey(String key) {
/* 129 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   protected AbstractConfigObject withOnlyPathOrNull(Path path) {
/* 134 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   AbstractConfigObject withOnlyPath(Path path) {
/* 139 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   AbstractConfigObject withoutPath(Path path) {
/* 144 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigDelayedMergeObject withValue(String key, ConfigValue value) {
/* 149 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   ConfigDelayedMergeObject withValue(Path path, ConfigValue value) {
/* 154 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<AbstractConfigValue> unmergedValues() {
/* 159 */     return this.stack;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canEqual(Object other) {
/* 164 */     return other instanceof ConfigDelayedMergeObject;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 170 */     if (other instanceof ConfigDelayedMergeObject) {
/* 171 */       return (canEqual(other) && (this.stack == ((ConfigDelayedMergeObject)other).stack || this.stack
/*     */         
/* 173 */         .equals(((ConfigDelayedMergeObject)other).stack)));
/*     */     }
/* 175 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 182 */     return this.stack.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, String atKey, ConfigRenderOptions options) {
/* 187 */     ConfigDelayedMerge.render(this.stack, sb, indent, atRoot, atKey, options);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, ConfigRenderOptions options) {
/* 192 */     render(sb, indent, atRoot, (String)null, options);
/*     */   }
/*     */   
/*     */   private static ConfigException notResolved() {
/* 196 */     return (ConfigException)new ConfigException.NotResolved("need to Config#resolve() before using this object, see the API docs for Config#resolve()");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<String, Object> unwrapped() {
/* 202 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigValue get(Object key) {
/* 207 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsKey(Object key) {
/* 212 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsValue(Object value) {
/* 217 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<Map.Entry<String, ConfigValue>> entrySet() {
/* 222 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 227 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<String> keySet() {
/* 232 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 237 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<ConfigValue> values() {
/* 242 */     throw notResolved();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected AbstractConfigValue attemptPeekWithPartialResolve(String key) {
/* 259 */     for (AbstractConfigValue layer : this.stack) {
/* 260 */       if (layer instanceof AbstractConfigObject) {
/* 261 */         AbstractConfigObject objectLayer = (AbstractConfigObject)layer;
/* 262 */         AbstractConfigValue v = objectLayer.attemptPeekWithPartialResolve(key);
/* 263 */         if (v != null) {
/* 264 */           if (v.ignoresFallbacks())
/*     */           {
/*     */             
/* 267 */             return v;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */ 
/*     */         
/* 276 */         if (layer instanceof Unmergeable)
/*     */         {
/*     */ 
/*     */ 
/*     */           
/* 281 */           throw new ConfigException.BugOrBroken("should not be reached: unmergeable object returned null value");
/*     */         }
/*     */ 
/*     */         
/*     */         continue;
/*     */       } 
/*     */ 
/*     */       
/* 289 */       if (layer instanceof Unmergeable) {
/* 290 */         throw new ConfigException.NotResolved("Key '" + key + "' is not available at '" + 
/* 291 */             origin().description() + "' because value at '" + layer
/* 292 */             .origin().description() + "' has not been resolved and may turn out to contain or hide '" + key + "'. Be sure to Config#resolve() before using a config object.");
/*     */       }
/*     */ 
/*     */       
/* 296 */       if (layer.resolveStatus() == ResolveStatus.UNRESOLVED) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 301 */         if (!(layer instanceof com.typesafe.config.ConfigList)) {
/* 302 */           throw new ConfigException.BugOrBroken("Expecting a list here, not " + layer);
/*     */         }
/*     */         
/* 305 */         return null;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 312 */       if (!layer.ignoresFallbacks()) {
/* 313 */         throw new ConfigException.BugOrBroken("resolved non-object should ignore fallbacks");
/*     */       }
/*     */       
/* 316 */       return null;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 322 */     throw new ConfigException.BugOrBroken("Delayed merge stack does not contain any unmergeable values");
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigDelayedMergeObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */