/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigMergeable;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValueType;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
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
/*     */ final class ConfigDelayedMerge
/*     */   extends AbstractConfigValue
/*     */   implements Unmergeable, ReplaceableMergeStack
/*     */ {
/*     */   private final List<AbstractConfigValue> stack;
/*     */   
/*     */   ConfigDelayedMerge(ConfigOrigin origin, List<AbstractConfigValue> stack) {
/*  31 */     super(origin);
/*  32 */     this.stack = stack;
/*  33 */     if (stack.isEmpty()) {
/*  34 */       throw new ConfigException.BugOrBroken("creating empty delayed merge value");
/*     */     }
/*     */     
/*  37 */     for (AbstractConfigValue v : stack) {
/*  38 */       if (v instanceof ConfigDelayedMerge || v instanceof ConfigDelayedMergeObject) {
/*  39 */         throw new ConfigException.BugOrBroken("placed nested DelayedMerge in a ConfigDelayedMerge, should have consolidated stack");
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigValueType valueType() {
/*  46 */     throw new ConfigException.NotResolved("called valueType() on value with unresolved substitutions, need to Config#resolve() first, see API docs");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object unwrapped() {
/*  52 */     throw new ConfigException.NotResolved("called unwrapped() on value with unresolved substitutions, need to Config#resolve() first, see API docs");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveResult<? extends AbstractConfigValue> resolveSubstitutions(ResolveContext context, ResolveSource source) throws AbstractConfigValue.NotPossibleToResolve {
/*  59 */     return resolveSubstitutions(this, this.stack, context, source);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static ResolveResult<? extends AbstractConfigValue> resolveSubstitutions(ReplaceableMergeStack replaceable, List<AbstractConfigValue> stack, ResolveContext context, ResolveSource source) throws AbstractConfigValue.NotPossibleToResolve {
/*  66 */     if (ConfigImpl.traceSubstitutionsEnabled()) {
/*  67 */       ConfigImpl.trace(context.depth(), "delayed merge stack has " + stack.size() + " items:");
/*  68 */       int i = 0;
/*  69 */       for (AbstractConfigValue v : stack) {
/*  70 */         ConfigImpl.trace(context.depth() + 1, i + ": " + v);
/*  71 */         i++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     ResolveContext newContext = context;
/*  82 */     int count = 0;
/*  83 */     AbstractConfigValue abstractConfigValue = null;
/*  84 */     for (AbstractConfigValue end : stack) {
/*     */       ResolveSource sourceForEnd;
/*     */ 
/*     */ 
/*     */       
/*  89 */       if (end instanceof ReplaceableMergeStack)
/*  90 */         throw new ConfigException.BugOrBroken("A delayed merge should not contain another one: " + replaceable); 
/*  91 */       if (end instanceof Unmergeable) {
/*     */ 
/*     */         
/*  94 */         AbstractConfigValue remainder = replaceable.makeReplacement(context, count + 1);
/*     */         
/*  96 */         if (ConfigImpl.traceSubstitutionsEnabled()) {
/*  97 */           ConfigImpl.trace(newContext.depth(), "remainder portion: " + remainder);
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 105 */         if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 106 */           ConfigImpl.trace(newContext.depth(), "building sourceForEnd");
/*     */         }
/*     */ 
/*     */         
/* 110 */         sourceForEnd = source.replaceWithinCurrentParent((AbstractConfigValue)replaceable, remainder);
/*     */         
/* 112 */         if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 113 */           ConfigImpl.trace(newContext.depth(), "  sourceForEnd before reset parents but after replace: " + sourceForEnd);
/*     */         }
/*     */         
/* 116 */         sourceForEnd = sourceForEnd.resetParents();
/*     */       } else {
/* 118 */         if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 119 */           ConfigImpl.trace(newContext.depth(), "will resolve end against the original source with parent pushed");
/*     */         }
/*     */         
/* 122 */         sourceForEnd = source.pushParent(replaceable);
/*     */       } 
/*     */       
/* 125 */       if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 126 */         ConfigImpl.trace(newContext.depth(), "sourceForEnd      =" + sourceForEnd);
/*     */       }
/*     */       
/* 129 */       if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 130 */         ConfigImpl.trace(newContext.depth(), "Resolving highest-priority item in delayed merge " + end + " against " + sourceForEnd + " endWasRemoved=" + ((source != sourceForEnd) ? 1 : 0));
/*     */       }
/* 132 */       ResolveResult<? extends AbstractConfigValue> result = newContext.resolve(end, sourceForEnd);
/* 133 */       V v = result.value;
/* 134 */       newContext = result.context;
/*     */       
/* 136 */       if (v != null) {
/* 137 */         V v1; if (abstractConfigValue == null) {
/* 138 */           v1 = v;
/*     */         } else {
/* 140 */           if (ConfigImpl.traceSubstitutionsEnabled())
/* 141 */             ConfigImpl.trace(newContext.depth() + 1, "merging " + v1 + " with fallback " + v); 
/* 142 */           abstractConfigValue = v1.withFallback((ConfigMergeable)v);
/*     */         } 
/*     */       } 
/*     */       
/* 146 */       count++;
/*     */       
/* 148 */       if (ConfigImpl.traceSubstitutionsEnabled()) {
/* 149 */         ConfigImpl.trace(newContext.depth(), "stack merged, yielding: " + abstractConfigValue);
/*     */       }
/*     */     } 
/* 152 */     return ResolveResult.make(newContext, abstractConfigValue);
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigValue makeReplacement(ResolveContext context, int skipping) {
/* 157 */     return makeReplacement(context, this.stack, skipping);
/*     */   }
/*     */ 
/*     */   
/*     */   static AbstractConfigValue makeReplacement(ResolveContext context, List<AbstractConfigValue> stack, int skipping) {
/* 162 */     List<AbstractConfigValue> subStack = stack.subList(skipping, stack.size());
/*     */     
/* 164 */     if (subStack.isEmpty()) {
/* 165 */       if (ConfigImpl.traceSubstitutionsEnabled())
/* 166 */         ConfigImpl.trace(context.depth(), "Nothing else in the merge stack, replacing with null"); 
/* 167 */       return null;
/*     */     } 
/*     */     
/* 170 */     AbstractConfigValue merged = null;
/* 171 */     for (AbstractConfigValue v : subStack) {
/* 172 */       if (merged == null) {
/* 173 */         merged = v; continue;
/*     */       } 
/* 175 */       merged = merged.withFallback(v);
/*     */     } 
/* 177 */     return merged;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveStatus resolveStatus() {
/* 183 */     return ResolveStatus.UNRESOLVED;
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigValue replaceChild(AbstractConfigValue child, AbstractConfigValue replacement) {
/* 188 */     List<AbstractConfigValue> newStack = replaceChildInList(this.stack, child, replacement);
/* 189 */     if (newStack == null) {
/* 190 */       return null;
/*     */     }
/* 192 */     return new ConfigDelayedMerge(origin(), newStack);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasDescendant(AbstractConfigValue descendant) {
/* 197 */     return hasDescendantInList(this.stack, descendant);
/*     */   }
/*     */ 
/*     */   
/*     */   ConfigDelayedMerge relativized(Path prefix) {
/* 202 */     List<AbstractConfigValue> newStack = new ArrayList<>();
/* 203 */     for (AbstractConfigValue o : this.stack) {
/* 204 */       newStack.add(o.relativized(prefix));
/*     */     }
/* 206 */     return new ConfigDelayedMerge(origin(), newStack);
/*     */   }
/*     */ 
/*     */   
/*     */   static boolean stackIgnoresFallbacks(List<AbstractConfigValue> stack) {
/* 211 */     AbstractConfigValue last = stack.get(stack.size() - 1);
/* 212 */     return last.ignoresFallbacks();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean ignoresFallbacks() {
/* 217 */     return stackIgnoresFallbacks(this.stack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected AbstractConfigValue newCopy(ConfigOrigin newOrigin) {
/* 222 */     return new ConfigDelayedMerge(newOrigin, this.stack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final ConfigDelayedMerge mergedWithTheUnmergeable(Unmergeable fallback) {
/* 227 */     return (ConfigDelayedMerge)mergedWithTheUnmergeable(this.stack, fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final ConfigDelayedMerge mergedWithObject(AbstractConfigObject fallback) {
/* 232 */     return (ConfigDelayedMerge)mergedWithObject(this.stack, fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ConfigDelayedMerge mergedWithNonObject(AbstractConfigValue fallback) {
/* 237 */     return (ConfigDelayedMerge)mergedWithNonObject(this.stack, fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<AbstractConfigValue> unmergedValues() {
/* 242 */     return this.stack;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canEqual(Object other) {
/* 247 */     return other instanceof ConfigDelayedMerge;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 253 */     if (other instanceof ConfigDelayedMerge) {
/* 254 */       return (canEqual(other) && (this.stack == ((ConfigDelayedMerge)other).stack || this.stack
/*     */         
/* 256 */         .equals(((ConfigDelayedMerge)other).stack)));
/*     */     }
/* 258 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 265 */     return this.stack.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, String atKey, ConfigRenderOptions options) {
/* 270 */     render(this.stack, sb, indent, atRoot, atKey, options);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, ConfigRenderOptions options) {
/* 275 */     render(sb, indent, atRoot, (String)null, options);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static void render(List<AbstractConfigValue> stack, StringBuilder sb, int indent, boolean atRoot, String atKey, ConfigRenderOptions options) {
/* 281 */     boolean commentMerge = options.getComments();
/* 282 */     if (commentMerge) {
/* 283 */       sb.append("# unresolved merge of " + stack.size() + " values follows (\n");
/* 284 */       if (atKey == null) {
/* 285 */         indent(sb, indent, options);
/* 286 */         sb.append("# this unresolved merge will not be parseable because it's at the root of the object\n");
/* 287 */         indent(sb, indent, options);
/* 288 */         sb.append("# the HOCON format has no way to list multiple root objects in a single file\n");
/*     */       } 
/*     */     } 
/*     */     
/* 292 */     List<AbstractConfigValue> reversed = new ArrayList<>();
/* 293 */     reversed.addAll(stack);
/* 294 */     Collections.reverse(reversed);
/*     */     
/* 296 */     int i = 0;
/* 297 */     for (AbstractConfigValue v : reversed) {
/* 298 */       if (commentMerge) {
/* 299 */         indent(sb, indent, options);
/* 300 */         if (atKey != null) {
/* 301 */           sb.append("#     unmerged value " + i + " for key " + 
/* 302 */               ConfigImplUtil.renderJsonString(atKey) + " from ");
/*     */         } else {
/* 304 */           sb.append("#     unmerged value " + i + " from ");
/*     */         } 
/* 306 */         i++;
/* 307 */         sb.append(v.origin().description());
/* 308 */         sb.append("\n");
/*     */         
/* 310 */         for (String comment : v.origin().comments()) {
/* 311 */           indent(sb, indent, options);
/* 312 */           sb.append("# ");
/* 313 */           sb.append(comment);
/* 314 */           sb.append("\n");
/*     */         } 
/*     */       } 
/* 317 */       indent(sb, indent, options);
/*     */       
/* 319 */       if (atKey != null) {
/* 320 */         sb.append(ConfigImplUtil.renderJsonString(atKey));
/* 321 */         if (options.getFormatted()) {
/* 322 */           sb.append(" : ");
/*     */         } else {
/* 324 */           sb.append(":");
/*     */         } 
/* 326 */       }  v.render(sb, indent, atRoot, options);
/* 327 */       sb.append(",");
/* 328 */       if (options.getFormatted()) {
/* 329 */         sb.append('\n');
/*     */       }
/*     */     } 
/* 332 */     sb.setLength(sb.length() - 1);
/* 333 */     if (options.getFormatted()) {
/* 334 */       sb.setLength(sb.length() - 1);
/* 335 */       sb.append("\n");
/*     */     } 
/* 337 */     if (commentMerge) {
/* 338 */       indent(sb, indent, options);
/* 339 */       sb.append("# ) end of unresolved merge\n");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigDelayedMerge.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */