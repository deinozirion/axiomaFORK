/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.Config;
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigMergeable;
/*     */ import com.typesafe.config.ConfigObject;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ abstract class AbstractConfigObject
/*     */   extends AbstractConfigValue
/*     */   implements ConfigObject, Container
/*     */ {
/*     */   private final SimpleConfig config;
/*     */   
/*     */   protected AbstractConfigObject(ConfigOrigin origin) {
/*  24 */     super(origin);
/*  25 */     this.config = new SimpleConfig(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfig toConfig() {
/*  30 */     return this.config;
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigObject toFallbackValue() {
/*  35 */     return this;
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
/*     */   protected final AbstractConfigValue peekAssumingResolved(String key, Path originalPath) {
/*     */     try {
/*  66 */       return attemptPeekWithPartialResolve(key);
/*  67 */     } catch (com.typesafe.config.ConfigException.NotResolved e) {
/*  68 */       throw ConfigImpl.improveNotResolved(originalPath, e);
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
/*     */   protected AbstractConfigValue peekPath(Path path) {
/*  92 */     return peekPath(this, path);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static AbstractConfigValue peekPath(AbstractConfigObject self, Path path) {
/*     */     try {
/*  99 */       Path next = path.remainder();
/* 100 */       AbstractConfigValue v = self.attemptPeekWithPartialResolve(path.first());
/*     */       
/* 102 */       if (next == null) {
/* 103 */         return v;
/*     */       }
/* 105 */       if (v instanceof AbstractConfigObject) {
/* 106 */         return peekPath((AbstractConfigObject)v, next);
/*     */       }
/* 108 */       return null;
/*     */     
/*     */     }
/* 111 */     catch (com.typesafe.config.ConfigException.NotResolved e) {
/* 112 */       throw ConfigImpl.improveNotResolved(path, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigValueType valueType() {
/* 118 */     return ConfigValueType.OBJECT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected AbstractConfigObject newCopy(ConfigOrigin origin) {
/* 125 */     return newCopy(resolveStatus(), origin);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected AbstractConfigObject constructDelayedMerge(ConfigOrigin origin, List<AbstractConfigValue> stack) {
/* 131 */     return new ConfigDelayedMergeObject(origin, stack);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractConfigObject withFallback(ConfigMergeable mergeable) {
/* 139 */     return (AbstractConfigObject)super.withFallback(mergeable);
/*     */   }
/*     */ 
/*     */   
/*     */   static ConfigOrigin mergeOrigins(Collection<? extends AbstractConfigValue> stack) {
/* 144 */     if (stack.isEmpty()) {
/* 145 */       throw new ConfigException.BugOrBroken("can't merge origins on empty list");
/*     */     }
/* 147 */     List<ConfigOrigin> origins = new ArrayList<>();
/* 148 */     ConfigOrigin firstOrigin = null;
/* 149 */     int numMerged = 0;
/* 150 */     for (AbstractConfigValue v : stack) {
/* 151 */       if (firstOrigin == null) {
/* 152 */         firstOrigin = v.origin();
/*     */       }
/* 154 */       if (v instanceof AbstractConfigObject && ((AbstractConfigObject)v)
/* 155 */         .resolveStatus() == ResolveStatus.RESOLVED && ((ConfigObject)v)
/* 156 */         .isEmpty()) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/* 161 */       origins.add(v.origin());
/* 162 */       numMerged++;
/*     */     } 
/*     */ 
/*     */     
/* 166 */     if (numMerged == 0)
/*     */     {
/* 168 */       origins.add(firstOrigin);
/*     */     }
/*     */     
/* 171 */     return SimpleConfigOrigin.mergeOrigins(origins);
/*     */   }
/*     */   
/*     */   static ConfigOrigin mergeOrigins(AbstractConfigObject... stack) {
/* 175 */     return mergeOrigins(Arrays.asList((AbstractConfigValue[])stack));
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
/*     */   
/*     */   private static UnsupportedOperationException weAreImmutable(String method) {
/* 193 */     return new UnsupportedOperationException("ConfigObject is immutable, you can't call Map." + method);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 199 */     throw weAreImmutable("clear");
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigValue put(String arg0, ConfigValue arg1) {
/* 204 */     throw weAreImmutable("put");
/*     */   }
/*     */ 
/*     */   
/*     */   public void putAll(Map<? extends String, ? extends ConfigValue> arg0) {
/* 209 */     throw weAreImmutable("putAll");
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigValue remove(Object arg0) {
/* 214 */     throw weAreImmutable("remove");
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigObject withOrigin(ConfigOrigin origin) {
/* 219 */     return (AbstractConfigObject)super.withOrigin(origin);
/*     */   }
/*     */   
/*     */   public abstract AbstractConfigObject withOnlyKey(String paramString);
/*     */   
/*     */   public abstract AbstractConfigObject withoutKey(String paramString);
/*     */   
/*     */   public abstract AbstractConfigObject withValue(String paramString, ConfigValue paramConfigValue);
/*     */   
/*     */   protected abstract AbstractConfigObject withOnlyPathOrNull(Path paramPath);
/*     */   
/*     */   abstract AbstractConfigObject withOnlyPath(Path paramPath);
/*     */   
/*     */   abstract AbstractConfigObject withoutPath(Path paramPath);
/*     */   
/*     */   abstract AbstractConfigObject withValue(Path paramPath, ConfigValue paramConfigValue);
/*     */   
/*     */   abstract AbstractConfigValue attemptPeekWithPartialResolve(String paramString);
/*     */   
/*     */   protected abstract AbstractConfigObject newCopy(ResolveStatus paramResolveStatus, ConfigOrigin paramConfigOrigin);
/*     */   
/*     */   protected abstract AbstractConfigObject mergedWithObject(AbstractConfigObject paramAbstractConfigObject);
/*     */   
/*     */   abstract ResolveResult<? extends AbstractConfigObject> resolveSubstitutions(ResolveContext paramResolveContext, ResolveSource paramResolveSource) throws AbstractConfigValue.NotPossibleToResolve;
/*     */   
/*     */   abstract AbstractConfigObject relativized(Path paramPath);
/*     */   
/*     */   public abstract AbstractConfigValue get(Object paramObject);
/*     */   
/*     */   protected abstract void render(StringBuilder paramStringBuilder, int paramInt, boolean paramBoolean, ConfigRenderOptions paramConfigRenderOptions);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\AbstractConfigObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */