/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ConfigReference
/*     */   extends AbstractConfigValue
/*     */   implements Unmergeable
/*     */ {
/*     */   private final SubstitutionExpression expr;
/*     */   private final int prefixLength;
/*     */   
/*     */   ConfigReference(ConfigOrigin origin, SubstitutionExpression expr) {
/*  25 */     this(origin, expr, 0);
/*     */   }
/*     */   
/*     */   private ConfigReference(ConfigOrigin origin, SubstitutionExpression expr, int prefixLength) {
/*  29 */     super(origin);
/*  30 */     this.expr = expr;
/*  31 */     this.prefixLength = prefixLength;
/*     */   }
/*     */   
/*     */   private ConfigException.NotResolved notResolved() {
/*  35 */     return new ConfigException.NotResolved("need to Config#resolve(), see the API docs for Config#resolve(); substitution not resolved: " + this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigValueType valueType() {
/*  42 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   public Object unwrapped() {
/*  47 */     throw notResolved();
/*     */   }
/*     */ 
/*     */   
/*     */   protected ConfigReference newCopy(ConfigOrigin newOrigin) {
/*  52 */     return new ConfigReference(newOrigin, this.expr, this.prefixLength);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean ignoresFallbacks() {
/*  57 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<ConfigReference> unmergedValues() {
/*  62 */     return Collections.singleton(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveResult<? extends AbstractConfigValue> resolveSubstitutions(ResolveContext context, ResolveSource source) {
/*     */     AbstractConfigValue v;
/*  71 */     ResolveContext newContext = context.addCycleMarker(this);
/*     */     
/*     */     try {
/*  74 */       ResolveSource.ResultWithPath resultWithPath = source.lookupSubst(newContext, this.expr, this.prefixLength);
/*  75 */       newContext = resultWithPath.result.context;
/*     */       
/*  77 */       if (resultWithPath.result.value != null) {
/*  78 */         if (ConfigImpl.traceSubstitutionsEnabled()) {
/*  79 */           ConfigImpl.trace(newContext.depth(), "recursively resolving " + resultWithPath + " which was the resolution of " + this.expr + " against " + source);
/*     */         }
/*     */ 
/*     */         
/*  83 */         ResolveSource recursiveResolveSource = new ResolveSource((AbstractConfigObject)resultWithPath.pathFromRoot.last(), resultWithPath.pathFromRoot);
/*     */         
/*  85 */         if (ConfigImpl.traceSubstitutionsEnabled()) {
/*  86 */           ConfigImpl.trace(newContext.depth(), "will recursively resolve against " + recursiveResolveSource);
/*     */         }
/*  88 */         ResolveResult<? extends AbstractConfigValue> result = newContext.resolve((AbstractConfigValue)resultWithPath.result.value, recursiveResolveSource);
/*     */         
/*  90 */         V v1 = result.value;
/*  91 */         newContext = result.context;
/*     */       } else {
/*  93 */         ConfigValue fallback = context.options().getResolver().lookup(this.expr.path().render());
/*  94 */         v = (AbstractConfigValue)fallback;
/*     */       } 
/*  96 */     } catch (NotPossibleToResolve e) {
/*  97 */       if (ConfigImpl.traceSubstitutionsEnabled())
/*  98 */         ConfigImpl.trace(newContext.depth(), "not possible to resolve " + this.expr + ", cycle involved: " + e
/*  99 */             .traceString()); 
/* 100 */       if (this.expr.optional()) {
/* 101 */         v = null;
/*     */       } else {
/* 103 */         throw new ConfigException.UnresolvedSubstitution(origin(), this.expr + " was part of a cycle of substitutions involving " + e
/* 104 */             .traceString(), e);
/*     */       } 
/*     */     } 
/* 107 */     if (v == null && !this.expr.optional()) {
/* 108 */       if (newContext.options().getAllowUnresolved()) {
/* 109 */         return ResolveResult.make(newContext.removeCycleMarker(this), this);
/*     */       }
/* 111 */       throw new ConfigException.UnresolvedSubstitution(origin(), this.expr.toString());
/*     */     } 
/* 113 */     return ResolveResult.make(newContext.removeCycleMarker(this), v);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveStatus resolveStatus() {
/* 119 */     return ResolveStatus.UNRESOLVED;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ConfigReference relativized(Path prefix) {
/* 129 */     SubstitutionExpression newExpr = this.expr.changePath(this.expr.path().prepend(prefix));
/* 130 */     return new ConfigReference(origin(), newExpr, this.prefixLength + prefix.length());
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canEqual(Object other) {
/* 135 */     return other instanceof ConfigReference;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 141 */     if (other instanceof ConfigReference) {
/* 142 */       return (canEqual(other) && this.expr.equals(((ConfigReference)other).expr));
/*     */     }
/* 144 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 151 */     return this.expr.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, ConfigRenderOptions options) {
/* 156 */     sb.append(this.expr.toString());
/*     */   }
/*     */   
/*     */   SubstitutionExpression expression() {
/* 160 */     return this.expr;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigReference.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */