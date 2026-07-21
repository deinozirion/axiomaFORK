/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigResolveOptions;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.IdentityHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Set;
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
/*     */ final class ResolveContext
/*     */ {
/*     */   private final ResolveMemos memos;
/*     */   private final ConfigResolveOptions options;
/*     */   private final Path restrictToChild;
/*     */   private final List<AbstractConfigValue> resolveStack;
/*     */   private final Set<AbstractConfigValue> cycleMarkers;
/*     */   
/*     */   ResolveContext(ResolveMemos memos, ConfigResolveOptions options, Path restrictToChild, List<AbstractConfigValue> resolveStack, Set<AbstractConfigValue> cycleMarkers) {
/*  32 */     this.memos = memos;
/*  33 */     this.options = options;
/*  34 */     this.restrictToChild = restrictToChild;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  39 */     this.resolveStack = resolveStack;
/*  40 */     this.cycleMarkers = cycleMarkers;
/*     */   }
/*     */   
/*     */   private static Set<AbstractConfigValue> newCycleMarkers() {
/*  44 */     return Collections.newSetFromMap(new IdentityHashMap<>());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveContext(ConfigResolveOptions options, Path restrictToChild) {
/*  50 */     this(new ResolveMemos(), options, restrictToChild, new ArrayList<>(), newCycleMarkers());
/*  51 */     if (ConfigImpl.traceSubstitutionsEnabled())
/*  52 */       ConfigImpl.trace(depth(), "ResolveContext restrict to child " + restrictToChild); 
/*     */   }
/*     */   
/*     */   ResolveContext addCycleMarker(AbstractConfigValue value) {
/*  56 */     if (ConfigImpl.traceSubstitutionsEnabled())
/*  57 */       ConfigImpl.trace(depth(), "++ Cycle marker " + value + "@" + System.identityHashCode(value)); 
/*  58 */     if (this.cycleMarkers.contains(value))
/*  59 */       throw new ConfigException.BugOrBroken("Added cycle marker twice " + value); 
/*  60 */     Set<AbstractConfigValue> copy = newCycleMarkers();
/*  61 */     copy.addAll(this.cycleMarkers);
/*  62 */     copy.add(value);
/*  63 */     return new ResolveContext(this.memos, this.options, this.restrictToChild, this.resolveStack, copy);
/*     */   }
/*     */   
/*     */   ResolveContext removeCycleMarker(AbstractConfigValue value) {
/*  67 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/*  68 */       ConfigImpl.trace(depth(), "-- Cycle marker " + value + "@" + System.identityHashCode(value));
/*     */     }
/*  70 */     Set<AbstractConfigValue> copy = newCycleMarkers();
/*  71 */     copy.addAll(this.cycleMarkers);
/*  72 */     copy.remove(value);
/*  73 */     return new ResolveContext(this.memos, this.options, this.restrictToChild, this.resolveStack, copy);
/*     */   }
/*     */   
/*     */   private ResolveContext memoize(MemoKey key, AbstractConfigValue value) {
/*  77 */     ResolveMemos changed = this.memos.put(key, value);
/*  78 */     return new ResolveContext(changed, this.options, this.restrictToChild, this.resolveStack, this.cycleMarkers);
/*     */   }
/*     */   
/*     */   ConfigResolveOptions options() {
/*  82 */     return this.options;
/*     */   }
/*     */   
/*     */   boolean isRestrictedToChild() {
/*  86 */     return (this.restrictToChild != null);
/*     */   }
/*     */   
/*     */   Path restrictToChild() {
/*  90 */     return this.restrictToChild;
/*     */   }
/*     */ 
/*     */   
/*     */   ResolveContext restrict(Path restrictTo) {
/*  95 */     if (restrictTo == this.restrictToChild) {
/*  96 */       return this;
/*     */     }
/*  98 */     return new ResolveContext(this.memos, this.options, restrictTo, this.resolveStack, this.cycleMarkers);
/*     */   }
/*     */   
/*     */   ResolveContext unrestricted() {
/* 102 */     return restrict(null);
/*     */   }
/*     */   
/*     */   String traceString() {
/* 106 */     String separator = ", ";
/* 107 */     StringBuilder sb = new StringBuilder();
/* 108 */     for (AbstractConfigValue value : this.resolveStack) {
/* 109 */       if (value instanceof ConfigReference) {
/* 110 */         sb.append(((ConfigReference)value).expression().toString());
/* 111 */         sb.append(separator);
/*     */       } 
/*     */     } 
/* 114 */     if (sb.length() > 0)
/* 115 */       sb.setLength(sb.length() - separator.length()); 
/* 116 */     return sb.toString();
/*     */   }
/*     */   
/*     */   private ResolveContext pushTrace(AbstractConfigValue value) {
/* 120 */     if (ConfigImpl.traceSubstitutionsEnabled())
/* 121 */       ConfigImpl.trace(depth(), "pushing trace " + value); 
/* 122 */     List<AbstractConfigValue> copy = new ArrayList<>(this.resolveStack);
/* 123 */     copy.add(value);
/* 124 */     return new ResolveContext(this.memos, this.options, this.restrictToChild, copy, this.cycleMarkers);
/*     */   }
/*     */   
/*     */   ResolveContext popTrace() {
/* 128 */     List<AbstractConfigValue> copy = new ArrayList<>(this.resolveStack);
/* 129 */     AbstractConfigValue old = copy.remove(this.resolveStack.size() - 1);
/* 130 */     if (ConfigImpl.traceSubstitutionsEnabled())
/* 131 */       ConfigImpl.trace(depth() - 1, "popped trace " + old); 
/* 132 */     return new ResolveContext(this.memos, this.options, this.restrictToChild, copy, this.cycleMarkers);
/*     */   }
/*     */   
/*     */   int depth() {
/* 136 */     if (this.resolveStack.size() > 30)
/* 137 */       throw new ConfigException.BugOrBroken("resolve getting too deep"); 
/* 138 */     return this.resolveStack.size();
/*     */   }
/*     */ 
/*     */   
/*     */   ResolveResult<? extends AbstractConfigValue> resolve(AbstractConfigValue original, ResolveSource source) throws AbstractConfigValue.NotPossibleToResolve {
/* 143 */     if (ConfigImpl.traceSubstitutionsEnabled())
/*     */     {
/* 145 */       ConfigImpl.trace(depth(), "resolving " + original + " restrictToChild=" + this.restrictToChild + " in " + source); } 
/* 146 */     return pushTrace(original).realResolve(original, source).popTrace();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ResolveResult<? extends AbstractConfigValue> realResolve(AbstractConfigValue original, ResolveSource source) throws AbstractConfigValue.NotPossibleToResolve {
/* 153 */     MemoKey fullKey = new MemoKey(original, null);
/* 154 */     MemoKey restrictedKey = null;
/*     */     
/* 156 */     AbstractConfigValue cached = this.memos.get(fullKey);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     if (cached == null && isRestrictedToChild()) {
/* 162 */       restrictedKey = new MemoKey(original, restrictToChild());
/* 163 */       cached = this.memos.get(restrictedKey);
/*     */     } 
/*     */     
/* 166 */     if (cached != null) {
/* 167 */       if (ConfigImpl.traceSubstitutionsEnabled())
/* 168 */         ConfigImpl.trace(depth(), "using cached resolution " + cached + " for " + original + " restrictToChild " + 
/* 169 */             restrictToChild()); 
/* 170 */       return ResolveResult.make(this, cached);
/*     */     } 
/* 172 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 173 */       ConfigImpl.trace(depth(), "not found in cache, resolving " + original + "@" + 
/* 174 */           System.identityHashCode(original));
/*     */     }
/* 176 */     if (this.cycleMarkers.contains(original)) {
/* 177 */       if (ConfigImpl.traceSubstitutionsEnabled())
/* 178 */         ConfigImpl.trace(depth(), "Cycle detected, can't resolve; " + original + "@" + 
/* 179 */             System.identityHashCode(original)); 
/* 180 */       throw new AbstractConfigValue.NotPossibleToResolve(this);
/*     */     } 
/*     */     
/* 183 */     ResolveResult<? extends AbstractConfigValue> result = original.resolveSubstitutions(this, source);
/* 184 */     V v = result.value;
/*     */     
/* 186 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 187 */       ConfigImpl.trace(depth(), "resolved to " + v + "@" + System.identityHashCode(v) + " from " + original + "@" + 
/* 188 */           System.identityHashCode(v));
/*     */     }
/* 190 */     ResolveContext withMemo = result.context;
/*     */     
/* 192 */     if (v == null || v.resolveStatus() == ResolveStatus.RESOLVED) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 197 */       if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 198 */         ConfigImpl.trace(depth(), "caching " + fullKey + " result " + v);
/*     */       }
/* 200 */       withMemo = withMemo.memoize(fullKey, (AbstractConfigValue)v);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 205 */     else if (isRestrictedToChild()) {
/* 206 */       if (restrictedKey == null) {
/* 207 */         throw new ConfigException.BugOrBroken("restrictedKey should not be null here");
/*     */       }
/*     */       
/* 210 */       if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 211 */         ConfigImpl.trace(depth(), "caching " + restrictedKey + " result " + v);
/*     */       }
/* 213 */       withMemo = withMemo.memoize(restrictedKey, (AbstractConfigValue)v);
/* 214 */     } else if (options().getAllowUnresolved()) {
/* 215 */       if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 216 */         ConfigImpl.trace(depth(), "caching " + fullKey + " result " + v);
/*     */       }
/* 218 */       withMemo = withMemo.memoize(fullKey, (AbstractConfigValue)v);
/*     */     } else {
/* 220 */       throw new ConfigException.BugOrBroken("resolveSubstitutions() did not give us a resolved object");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 225 */     return ResolveResult.make(withMemo, (AbstractConfigValue)v);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static AbstractConfigValue resolve(AbstractConfigValue value, AbstractConfigObject root, ConfigResolveOptions options) {
/* 231 */     ResolveSource source = new ResolveSource(root);
/* 232 */     ResolveContext context = new ResolveContext(options, null);
/*     */     
/*     */     try {
/* 235 */       return (AbstractConfigValue)(context.resolve(value, source)).value;
/* 236 */     } catch (NotPossibleToResolve e) {
/*     */       
/* 238 */       throw new ConfigException.BugOrBroken("NotPossibleToResolve was thrown from an outermost resolve", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ResolveContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */