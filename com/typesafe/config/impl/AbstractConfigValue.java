/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.Config;
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigMergeable;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ abstract class AbstractConfigValue
/*     */   implements ConfigValue, MergeableValue
/*     */ {
/*     */   private final SimpleConfigOrigin origin;
/*     */   
/*     */   AbstractConfigValue(ConfigOrigin origin) {
/*  31 */     this.origin = (SimpleConfigOrigin)origin;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigOrigin origin() {
/*  36 */     return this.origin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static class NotPossibleToResolve
/*     */     extends Exception
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private final String traceString;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     NotPossibleToResolve(ResolveContext context) {
/*  57 */       super("was not possible to resolve");
/*  58 */       this.traceString = context.traceString();
/*     */     }
/*     */     
/*     */     String traceString() {
/*  62 */       return this.traceString;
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
/*     */   ResolveResult<? extends AbstractConfigValue> resolveSubstitutions(ResolveContext context, ResolveSource source) throws NotPossibleToResolve {
/*  77 */     return ResolveResult.make(context, this);
/*     */   }
/*     */   
/*     */   ResolveStatus resolveStatus() {
/*  81 */     return ResolveStatus.RESOLVED;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static List<AbstractConfigValue> replaceChildInList(List<AbstractConfigValue> list, AbstractConfigValue child, AbstractConfigValue replacement) {
/*  86 */     int i = 0;
/*  87 */     while (i < list.size() && list.get(i) != child)
/*  88 */       i++; 
/*  89 */     if (i == list.size())
/*  90 */       throw new ConfigException.BugOrBroken("tried to replace " + child + " which is not in " + list); 
/*  91 */     List<AbstractConfigValue> newStack = new ArrayList<>(list);
/*  92 */     if (replacement != null) {
/*  93 */       newStack.set(i, replacement);
/*     */     } else {
/*  95 */       newStack.remove(i);
/*     */     } 
/*  97 */     if (newStack.isEmpty()) {
/*  98 */       return null;
/*     */     }
/* 100 */     return newStack;
/*     */   }
/*     */   
/*     */   protected static boolean hasDescendantInList(List<AbstractConfigValue> list, AbstractConfigValue descendant) {
/* 104 */     for (AbstractConfigValue v : list) {
/* 105 */       if (v == descendant) {
/* 106 */         return true;
/*     */       }
/*     */     } 
/* 109 */     for (AbstractConfigValue v : list) {
/* 110 */       if (v instanceof Container && ((Container)v).hasDescendant(descendant))
/* 111 */         return true; 
/*     */     } 
/* 113 */     return false;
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
/*     */   AbstractConfigValue relativized(Path prefix) {
/* 129 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static interface Modifier
/*     */   {
/*     */     AbstractConfigValue modifyChildMayThrow(String param1String, AbstractConfigValue param1AbstractConfigValue) throws Exception;
/*     */   }
/*     */   
/*     */   protected abstract class NoExceptionsModifier
/*     */     implements Modifier
/*     */   {
/*     */     public final AbstractConfigValue modifyChildMayThrow(String keyOrNull, AbstractConfigValue v) throws Exception {
/*     */       try {
/* 143 */         return modifyChild(keyOrNull, v);
/* 144 */       } catch (RuntimeException e) {
/* 145 */         throw e;
/* 146 */       } catch (Exception e) {
/* 147 */         throw new ConfigException.BugOrBroken("Unexpected exception", e);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     abstract AbstractConfigValue modifyChild(String param1String, AbstractConfigValue param1AbstractConfigValue);
/*     */   }
/*     */   
/*     */   public AbstractConfigValue toFallbackValue() {
/* 156 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean ignoresFallbacks() {
/* 167 */     return (resolveStatus() == ResolveStatus.RESOLVED);
/*     */   }
/*     */   
/*     */   protected AbstractConfigValue withFallbacksIgnored() {
/* 171 */     if (ignoresFallbacks()) {
/* 172 */       return this;
/*     */     }
/* 174 */     throw new ConfigException.BugOrBroken("value class doesn't implement forced fallback-ignoring " + this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void requireNotIgnoringFallbacks() {
/* 181 */     if (ignoresFallbacks()) {
/* 182 */       throw new ConfigException.BugOrBroken("method should not have been called with ignoresFallbacks=true " + 
/*     */           
/* 184 */           getClass().getSimpleName());
/*     */     }
/*     */   }
/*     */   
/*     */   protected AbstractConfigValue constructDelayedMerge(ConfigOrigin origin, List<AbstractConfigValue> stack) {
/* 189 */     return new ConfigDelayedMerge(origin, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final AbstractConfigValue mergedWithTheUnmergeable(Collection<AbstractConfigValue> stack, Unmergeable fallback) {
/* 194 */     requireNotIgnoringFallbacks();
/*     */ 
/*     */ 
/*     */     
/* 198 */     List<AbstractConfigValue> newStack = new ArrayList<>();
/* 199 */     newStack.addAll(stack);
/* 200 */     newStack.addAll(fallback.unmergedValues());
/* 201 */     return constructDelayedMerge(AbstractConfigObject.mergeOrigins(newStack), newStack);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final AbstractConfigValue delayMerge(Collection<AbstractConfigValue> stack, AbstractConfigValue fallback) {
/* 210 */     List<AbstractConfigValue> newStack = new ArrayList<>();
/* 211 */     newStack.addAll(stack);
/* 212 */     newStack.add(fallback);
/* 213 */     return constructDelayedMerge(AbstractConfigObject.mergeOrigins(newStack), newStack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final AbstractConfigValue mergedWithObject(Collection<AbstractConfigValue> stack, AbstractConfigObject fallback) {
/* 218 */     requireNotIgnoringFallbacks();
/*     */     
/* 220 */     if (this instanceof AbstractConfigObject) {
/* 221 */       throw new ConfigException.BugOrBroken("Objects must reimplement mergedWithObject");
/*     */     }
/* 223 */     return mergedWithNonObject(stack, fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final AbstractConfigValue mergedWithNonObject(Collection<AbstractConfigValue> stack, AbstractConfigValue fallback) {
/* 228 */     requireNotIgnoringFallbacks();
/*     */     
/* 230 */     if (resolveStatus() == ResolveStatus.RESOLVED)
/*     */     {
/*     */ 
/*     */       
/* 234 */       return withFallbacksIgnored();
/*     */     }
/*     */ 
/*     */     
/* 238 */     return delayMerge(stack, fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   protected AbstractConfigValue mergedWithTheUnmergeable(Unmergeable fallback) {
/* 243 */     requireNotIgnoringFallbacks();
/*     */     
/* 245 */     return mergedWithTheUnmergeable(Collections.singletonList(this), fallback);
/*     */   }
/*     */   
/*     */   protected AbstractConfigValue mergedWithObject(AbstractConfigObject fallback) {
/* 249 */     requireNotIgnoringFallbacks();
/*     */     
/* 251 */     return mergedWithObject(Collections.singletonList(this), fallback);
/*     */   }
/*     */   
/*     */   protected AbstractConfigValue mergedWithNonObject(AbstractConfigValue fallback) {
/* 255 */     requireNotIgnoringFallbacks();
/*     */     
/* 257 */     return mergedWithNonObject(Collections.singletonList(this), fallback);
/*     */   }
/*     */ 
/*     */   
/*     */   public AbstractConfigValue withOrigin(ConfigOrigin origin) {
/* 262 */     if (this.origin == origin) {
/* 263 */       return this;
/*     */     }
/* 265 */     return newCopy(origin);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractConfigValue withFallback(ConfigMergeable mergeable) {
/* 271 */     if (ignoresFallbacks()) {
/* 272 */       return this;
/*     */     }
/* 274 */     ConfigValue other = ((MergeableValue)mergeable).toFallbackValue();
/*     */     
/* 276 */     if (other instanceof Unmergeable)
/* 277 */       return mergedWithTheUnmergeable((Unmergeable)other); 
/* 278 */     if (other instanceof AbstractConfigObject) {
/* 279 */       return mergedWithObject((AbstractConfigObject)other);
/*     */     }
/* 281 */     return mergedWithNonObject((AbstractConfigValue)other);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canEqual(Object other) {
/* 287 */     return other instanceof ConfigValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 293 */     if (other instanceof ConfigValue) {
/* 294 */       return (canEqual(other) && 
/* 295 */         valueType() == ((ConfigValue)other)
/* 296 */         .valueType() && 
/* 297 */         ConfigImplUtil.equalsHandlingNull(unwrapped(), ((ConfigValue)other)
/* 298 */           .unwrapped()));
/*     */     }
/* 300 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 307 */     Object o = unwrapped();
/* 308 */     if (o == null) {
/* 309 */       return 0;
/*     */     }
/* 311 */     return o.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 316 */     StringBuilder sb = new StringBuilder();
/* 317 */     render(sb, 0, true, (String)null, ConfigRenderOptions.concise());
/* 318 */     return getClass().getSimpleName() + "(" + sb.toString() + ")";
/*     */   }
/*     */   
/*     */   protected static void indent(StringBuilder sb, int indent, ConfigRenderOptions options) {
/* 322 */     if (options.getFormatted()) {
/* 323 */       int remaining = indent;
/* 324 */       while (remaining > 0) {
/* 325 */         sb.append("    ");
/* 326 */         remaining--;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, String atKey, ConfigRenderOptions options) {
/* 332 */     if (atKey != null) {
/*     */       String renderedKey;
/* 334 */       if (options.getJson()) {
/* 335 */         renderedKey = ConfigImplUtil.renderJsonString(atKey);
/*     */       } else {
/* 337 */         renderedKey = ConfigImplUtil.renderStringUnquotedIfPossible(atKey);
/*     */       } 
/* 339 */       sb.append(renderedKey);
/*     */       
/* 341 */       if (options.getJson()) {
/* 342 */         if (options.getFormatted()) {
/* 343 */           sb.append(" : ");
/*     */         } else {
/* 345 */           sb.append(":");
/*     */         }
/*     */       
/* 348 */       } else if (this instanceof com.typesafe.config.ConfigObject) {
/* 349 */         if (options.getFormatted())
/* 350 */           sb.append(' '); 
/*     */       } else {
/* 352 */         sb.append("=");
/*     */       } 
/*     */     } 
/*     */     
/* 356 */     render(sb, indent, atRoot, options);
/*     */   }
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, ConfigRenderOptions options) {
/* 360 */     Object u = unwrapped();
/* 361 */     sb.append(u.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public final String render() {
/* 366 */     return render(ConfigRenderOptions.defaults());
/*     */   }
/*     */ 
/*     */   
/*     */   public final String render(ConfigRenderOptions options) {
/* 371 */     StringBuilder sb = new StringBuilder();
/* 372 */     render(sb, 0, true, (String)null, options);
/* 373 */     return sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   String transformToString() {
/* 382 */     return null;
/*     */   }
/*     */   
/*     */   SimpleConfig atKey(ConfigOrigin origin, String key) {
/* 386 */     Map<String, AbstractConfigValue> m = Collections.singletonMap(key, this);
/* 387 */     return (new SimpleConfigObject(origin, m)).toConfig();
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfig atKey(String key) {
/* 392 */     return atKey(SimpleConfigOrigin.newSimple("atKey(" + key + ")"), key);
/*     */   }
/*     */   
/*     */   SimpleConfig atPath(ConfigOrigin origin, Path path) {
/* 396 */     Path parent = path.parent();
/* 397 */     SimpleConfig result = atKey(origin, path.last());
/* 398 */     while (parent != null) {
/* 399 */       String key = parent.last();
/* 400 */       result = result.atKey(origin, key);
/* 401 */       parent = parent.parent();
/*     */     } 
/* 403 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfig atPath(String pathExpression) {
/* 408 */     SimpleConfigOrigin origin = SimpleConfigOrigin.newSimple("atPath(" + pathExpression + ")");
/* 409 */     return atPath(origin, Path.newPath(pathExpression));
/*     */   }
/*     */   
/*     */   protected abstract AbstractConfigValue newCopy(ConfigOrigin paramConfigOrigin);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\AbstractConfigValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */