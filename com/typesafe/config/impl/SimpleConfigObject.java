/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ import com.typesafe.config.ConfigException;
/*     */ import com.typesafe.config.ConfigObject;
/*     */ import com.typesafe.config.ConfigOrigin;
/*     */ import com.typesafe.config.ConfigRenderOptions;
/*     */ import com.typesafe.config.ConfigValue;
/*     */ import java.io.ObjectStreamException;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigInteger;
/*     */ import java.util.AbstractMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class SimpleConfigObject
/*     */   extends AbstractConfigObject
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 2L;
/*     */   private final Map<String, AbstractConfigValue> value;
/*     */   private final boolean resolved;
/*     */   private final boolean ignoresFallbacks;
/*     */   private static final String EMPTY_NAME = "empty config";
/*     */   
/*     */   SimpleConfigObject(ConfigOrigin origin, Map<String, AbstractConfigValue> value, ResolveStatus status, boolean ignoresFallbacks) {
/*  38 */     super(origin);
/*  39 */     if (value == null) {
/*  40 */       throw new ConfigException.BugOrBroken("creating config object with null map");
/*     */     }
/*  42 */     this.value = value;
/*  43 */     this.resolved = (status == ResolveStatus.RESOLVED);
/*  44 */     this.ignoresFallbacks = ignoresFallbacks;
/*     */ 
/*     */     
/*  47 */     if (status != ResolveStatus.fromValues(value.values())) {
/*  48 */       throw new ConfigException.BugOrBroken("Wrong resolved status on " + this);
/*     */     }
/*     */   }
/*     */   
/*     */   SimpleConfigObject(ConfigOrigin origin, Map<String, AbstractConfigValue> value) {
/*  53 */     this(origin, value, ResolveStatus.fromValues(value.values()), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigObject withOnlyKey(String key) {
/*  58 */     return withOnlyPath(Path.newKey(key));
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigObject withoutKey(String key) {
/*  63 */     return withoutPath(Path.newKey(key));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected SimpleConfigObject withOnlyPathOrNull(Path path) {
/*  73 */     String key = path.first();
/*  74 */     Path next = path.remainder();
/*  75 */     AbstractConfigValue v = this.value.get(key);
/*     */     
/*  77 */     if (next != null) {
/*  78 */       if (v != null && v instanceof AbstractConfigObject) {
/*  79 */         v = ((AbstractConfigObject)v).withOnlyPathOrNull(next);
/*     */       }
/*     */       else {
/*     */         
/*  83 */         v = null;
/*     */       } 
/*     */     }
/*     */     
/*  87 */     if (v == null) {
/*  88 */       return null;
/*     */     }
/*  90 */     return new SimpleConfigObject(origin(), Collections.singletonMap(key, v), v
/*  91 */         .resolveStatus(), this.ignoresFallbacks);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigObject withOnlyPath(Path path) {
/*  97 */     SimpleConfigObject o = withOnlyPathOrNull(path);
/*  98 */     if (o == null) {
/*  99 */       return new SimpleConfigObject(origin(), 
/* 100 */           Collections.emptyMap(), ResolveStatus.RESOLVED, this.ignoresFallbacks);
/*     */     }
/*     */     
/* 103 */     return o;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigObject withoutPath(Path path) {
/* 109 */     String key = path.first();
/* 110 */     Path next = path.remainder();
/* 111 */     AbstractConfigValue v = this.value.get(key);
/*     */     
/* 113 */     if (v != null && next != null && v instanceof AbstractConfigObject) {
/* 114 */       v = ((AbstractConfigObject)v).withoutPath(next);
/* 115 */       Map<String, AbstractConfigValue> updated = new HashMap<>(this.value);
/*     */       
/* 117 */       updated.put(key, v);
/* 118 */       return new SimpleConfigObject(origin(), updated, ResolveStatus.fromValues(updated
/* 119 */             .values()), this.ignoresFallbacks);
/* 120 */     }  if (next != null || v == null)
/*     */     {
/* 122 */       return this;
/*     */     }
/*     */     
/* 125 */     Map<String, AbstractConfigValue> smaller = new HashMap<>(this.value.size() - 1);
/* 126 */     for (Map.Entry<String, AbstractConfigValue> old : this.value.entrySet()) {
/* 127 */       if (!((String)old.getKey()).equals(key))
/* 128 */         smaller.put(old.getKey(), old.getValue()); 
/*     */     } 
/* 130 */     return new SimpleConfigObject(origin(), smaller, ResolveStatus.fromValues(smaller
/* 131 */           .values()), this.ignoresFallbacks);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigObject withValue(String key, ConfigValue v) {
/*     */     Map<String, AbstractConfigValue> newMap;
/* 137 */     if (v == null) {
/* 138 */       throw new ConfigException.BugOrBroken("Trying to store null ConfigValue in a ConfigObject");
/*     */     }
/*     */ 
/*     */     
/* 142 */     if (this.value.isEmpty()) {
/* 143 */       newMap = Collections.singletonMap(key, (AbstractConfigValue)v);
/*     */     } else {
/* 145 */       newMap = new HashMap<>(this.value);
/* 146 */       newMap.put(key, (AbstractConfigValue)v);
/*     */     } 
/*     */     
/* 149 */     return new SimpleConfigObject(origin(), newMap, ResolveStatus.fromValues(newMap.values()), this.ignoresFallbacks);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigObject withValue(Path path, ConfigValue v) {
/* 155 */     String key = path.first();
/* 156 */     Path next = path.remainder();
/*     */     
/* 158 */     if (next == null) {
/* 159 */       return withValue(key, v);
/*     */     }
/* 161 */     AbstractConfigValue child = this.value.get(key);
/* 162 */     if (child != null && child instanceof AbstractConfigObject)
/*     */     {
/* 164 */       return withValue(key, ((AbstractConfigObject)child).withValue(next, v));
/*     */     }
/*     */     
/* 167 */     SimpleConfig subtree = ((AbstractConfigValue)v).atPath(
/* 168 */         SimpleConfigOrigin.newSimple("withValue(" + next.render() + ")"), next);
/* 169 */     return withValue(key, subtree.root());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected AbstractConfigValue attemptPeekWithPartialResolve(String key) {
/* 176 */     return this.value.get(key);
/*     */   }
/*     */ 
/*     */   
/*     */   private SimpleConfigObject newCopy(ResolveStatus newStatus, ConfigOrigin newOrigin, boolean newIgnoresFallbacks) {
/* 181 */     return new SimpleConfigObject(newOrigin, this.value, newStatus, newIgnoresFallbacks);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SimpleConfigObject newCopy(ResolveStatus newStatus, ConfigOrigin newOrigin) {
/* 186 */     return newCopy(newStatus, newOrigin, this.ignoresFallbacks);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SimpleConfigObject withFallbacksIgnored() {
/* 191 */     if (this.ignoresFallbacks) {
/* 192 */       return this;
/*     */     }
/* 194 */     return newCopy(resolveStatus(), origin(), true);
/*     */   }
/*     */ 
/*     */   
/*     */   ResolveStatus resolveStatus() {
/* 199 */     return ResolveStatus.fromBoolean(this.resolved);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigObject replaceChild(AbstractConfigValue child, AbstractConfigValue replacement) {
/* 204 */     HashMap<String, AbstractConfigValue> newChildren = new HashMap<>(this.value);
/* 205 */     for (Map.Entry<String, AbstractConfigValue> old : newChildren.entrySet()) {
/* 206 */       if (old.getValue() == child) {
/* 207 */         if (replacement != null) {
/* 208 */           old.setValue(replacement);
/*     */         } else {
/* 210 */           newChildren.remove(old.getKey());
/*     */         } 
/* 212 */         return new SimpleConfigObject(origin(), newChildren, ResolveStatus.fromValues(newChildren.values()), this.ignoresFallbacks);
/*     */       } 
/*     */     } 
/*     */     
/* 216 */     throw new ConfigException.BugOrBroken("SimpleConfigObject.replaceChild did not find " + child + " in " + this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasDescendant(AbstractConfigValue descendant) {
/* 221 */     for (AbstractConfigValue child : this.value.values()) {
/* 222 */       if (child == descendant) {
/* 223 */         return true;
/*     */       }
/*     */     } 
/* 226 */     for (AbstractConfigValue child : this.value.values()) {
/* 227 */       if (child instanceof Container && ((Container)child).hasDescendant(descendant)) {
/* 228 */         return true;
/*     */       }
/*     */     } 
/* 231 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean ignoresFallbacks() {
/* 236 */     return this.ignoresFallbacks;
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Object> unwrapped() {
/* 241 */     Map<String, Object> m = new HashMap<>();
/* 242 */     for (Map.Entry<String, AbstractConfigValue> e : this.value.entrySet()) {
/* 243 */       m.put(e.getKey(), ((AbstractConfigValue)e.getValue()).unwrapped());
/*     */     }
/* 245 */     return m;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SimpleConfigObject mergedWithObject(AbstractConfigObject abstractFallback) {
/* 250 */     requireNotIgnoringFallbacks();
/*     */     
/* 252 */     if (!(abstractFallback instanceof SimpleConfigObject)) {
/* 253 */       throw new ConfigException.BugOrBroken("should not be reached (merging non-SimpleConfigObject)");
/*     */     }
/*     */ 
/*     */     
/* 257 */     SimpleConfigObject fallback = (SimpleConfigObject)abstractFallback;
/*     */     
/* 259 */     boolean changed = false;
/* 260 */     boolean allResolved = true;
/* 261 */     Map<String, AbstractConfigValue> merged = new HashMap<>();
/* 262 */     Set<String> allKeys = new HashSet<>();
/* 263 */     allKeys.addAll(keySet());
/* 264 */     allKeys.addAll(fallback.keySet());
/* 265 */     for (String key : allKeys) {
/* 266 */       AbstractConfigValue kept, first = this.value.get(key);
/* 267 */       AbstractConfigValue second = fallback.value.get(key);
/*     */       
/* 269 */       if (first == null) {
/* 270 */         kept = second;
/* 271 */       } else if (second == null) {
/* 272 */         kept = first;
/*     */       } else {
/* 274 */         kept = first.withFallback(second);
/*     */       } 
/* 276 */       merged.put(key, kept);
/*     */       
/* 278 */       if (first != kept) {
/* 279 */         changed = true;
/*     */       }
/* 281 */       if (kept.resolveStatus() == ResolveStatus.UNRESOLVED) {
/* 282 */         allResolved = false;
/*     */       }
/*     */     } 
/* 285 */     ResolveStatus newResolveStatus = ResolveStatus.fromBoolean(allResolved);
/* 286 */     boolean newIgnoresFallbacks = fallback.ignoresFallbacks();
/*     */     
/* 288 */     if (changed) {
/* 289 */       return new SimpleConfigObject(mergeOrigins(new AbstractConfigObject[] { this, fallback }, ), merged, newResolveStatus, newIgnoresFallbacks);
/*     */     }
/* 291 */     if (newResolveStatus != resolveStatus() || newIgnoresFallbacks != ignoresFallbacks()) {
/* 292 */       return newCopy(newResolveStatus, origin(), newIgnoresFallbacks);
/*     */     }
/* 294 */     return this;
/*     */   }
/*     */   
/*     */   private SimpleConfigObject modify(AbstractConfigValue.NoExceptionsModifier modifier) {
/*     */     try {
/* 299 */       return modifyMayThrow(modifier);
/* 300 */     } catch (RuntimeException e) {
/* 301 */       throw e;
/* 302 */     } catch (Exception e) {
/* 303 */       throw new ConfigException.BugOrBroken("unexpected checked exception", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private SimpleConfigObject modifyMayThrow(AbstractConfigValue.Modifier modifier) throws Exception {
/* 308 */     Map<String, AbstractConfigValue> changes = null;
/* 309 */     for (String k : keySet()) {
/* 310 */       AbstractConfigValue v = this.value.get(k);
/*     */ 
/*     */       
/* 313 */       AbstractConfigValue abstractConfigValue1 = modifier.modifyChildMayThrow(k, v);
/* 314 */       if (abstractConfigValue1 != v) {
/* 315 */         if (changes == null)
/* 316 */           changes = new HashMap<>(); 
/* 317 */         changes.put(k, abstractConfigValue1);
/*     */       } 
/*     */     } 
/* 320 */     if (changes == null) {
/* 321 */       return this;
/*     */     }
/* 323 */     Map<String, AbstractConfigValue> modified = new HashMap<>();
/* 324 */     boolean sawUnresolved = false;
/* 325 */     for (String k : keySet()) {
/* 326 */       if (changes.containsKey(k)) {
/* 327 */         AbstractConfigValue abstractConfigValue = changes.get(k);
/* 328 */         if (abstractConfigValue != null) {
/* 329 */           modified.put(k, abstractConfigValue);
/* 330 */           if (abstractConfigValue.resolveStatus() == ResolveStatus.UNRESOLVED) {
/* 331 */             sawUnresolved = true;
/*     */           }
/*     */         } 
/*     */         continue;
/*     */       } 
/* 336 */       AbstractConfigValue newValue = this.value.get(k);
/* 337 */       modified.put(k, newValue);
/* 338 */       if (newValue.resolveStatus() == ResolveStatus.UNRESOLVED) {
/* 339 */         sawUnresolved = true;
/*     */       }
/*     */     } 
/* 342 */     return new SimpleConfigObject(origin(), modified, sawUnresolved ? ResolveStatus.UNRESOLVED : ResolveStatus.RESOLVED, 
/*     */         
/* 344 */         ignoresFallbacks());
/*     */   }
/*     */   
/*     */   private static final class ResolveModifier
/*     */     implements AbstractConfigValue.Modifier
/*     */   {
/*     */     final Path originalRestrict;
/*     */     ResolveContext context;
/*     */     final ResolveSource source;
/*     */     
/*     */     ResolveModifier(ResolveContext context, ResolveSource source) {
/* 355 */       this.context = context;
/* 356 */       this.source = source;
/* 357 */       this.originalRestrict = context.restrictToChild();
/*     */     }
/*     */ 
/*     */     
/*     */     public AbstractConfigValue modifyChildMayThrow(String key, AbstractConfigValue v) throws AbstractConfigValue.NotPossibleToResolve {
/* 362 */       if (this.context.isRestrictedToChild()) {
/* 363 */         if (key.equals(this.context.restrictToChild().first())) {
/* 364 */           Path remainder = this.context.restrictToChild().remainder();
/* 365 */           if (remainder != null) {
/* 366 */             ResolveResult<? extends AbstractConfigValue> resolveResult = this.context.restrict(remainder).resolve(v, this.source);
/*     */             
/* 368 */             this.context = resolveResult.context.unrestricted().restrict(this.originalRestrict);
/* 369 */             return (AbstractConfigValue)resolveResult.value;
/*     */           } 
/*     */           
/* 372 */           return v;
/*     */         } 
/*     */ 
/*     */         
/* 376 */         return v;
/*     */       } 
/*     */ 
/*     */       
/* 380 */       ResolveResult<? extends AbstractConfigValue> result = this.context.unrestricted().resolve(v, this.source);
/* 381 */       this.context = result.context.unrestricted().restrict(this.originalRestrict);
/* 382 */       return (AbstractConfigValue)result.value;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ResolveResult<? extends AbstractConfigObject> resolveSubstitutions(ResolveContext context, ResolveSource source) throws AbstractConfigValue.NotPossibleToResolve {
/* 391 */     if (resolveStatus() == ResolveStatus.RESOLVED) {
/* 392 */       return ResolveResult.make(context, this);
/*     */     }
/* 394 */     ResolveSource sourceWithParent = source.pushParent(this);
/*     */     
/*     */     try {
/* 397 */       ResolveModifier modifier = new ResolveModifier(context, sourceWithParent);
/*     */       
/* 399 */       AbstractConfigValue value = modifyMayThrow(modifier);
/* 400 */       return ResolveResult.<AbstractConfigValue>make(modifier.context, value).asObjectResult();
/* 401 */     } catch (NotPossibleToResolve e) {
/* 402 */       throw e;
/* 403 */     } catch (RuntimeException e) {
/* 404 */       throw e;
/* 405 */     } catch (Exception e) {
/* 406 */       throw new ConfigException.BugOrBroken("unexpected checked exception", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   SimpleConfigObject relativized(final Path prefix) {
/* 412 */     return modify(new AbstractConfigValue.NoExceptionsModifier()
/*     */         {
/*     */           public AbstractConfigValue modifyChild(String key, AbstractConfigValue v)
/*     */           {
/* 416 */             return v.relativized(prefix);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   private static final class RenderComparator implements Comparator<String>, Serializable {
/*     */     private static final long serialVersionUID = 1L;
/*     */     
/*     */     private RenderComparator() {}
/*     */     
/*     */     private static boolean isAllDigits(String s) {
/* 427 */       int length = s.length();
/*     */ 
/*     */ 
/*     */       
/* 431 */       if (length == 0) {
/* 432 */         return false;
/*     */       }
/* 434 */       for (int i = 0; i < length; i++) {
/* 435 */         char c = s.charAt(i);
/*     */         
/* 437 */         if (!Character.isDigit(c))
/* 438 */           return false; 
/*     */       } 
/* 440 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int compare(String a, String b) {
/* 449 */       boolean aDigits = isAllDigits(a);
/* 450 */       boolean bDigits = isAllDigits(b);
/* 451 */       if (aDigits && bDigits)
/* 452 */         return (new BigInteger(a)).compareTo(new BigInteger(b)); 
/* 453 */       if (aDigits)
/* 454 */         return -1; 
/* 455 */       if (bDigits) {
/* 456 */         return 1;
/*     */       }
/* 458 */       return a.compareTo(b);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void render(StringBuilder sb, int indent, boolean atRoot, ConfigRenderOptions options) {
/* 465 */     if (isEmpty()) {
/* 466 */       sb.append("{}");
/*     */     } else {
/* 468 */       int innerIndent; boolean outerBraces = (options.getJson() || !atRoot);
/*     */ 
/*     */       
/* 471 */       if (outerBraces) {
/* 472 */         innerIndent = indent + 1;
/* 473 */         sb.append("{");
/*     */         
/* 475 */         if (options.getFormatted())
/* 476 */           sb.append('\n'); 
/*     */       } else {
/* 478 */         innerIndent = indent;
/*     */       } 
/*     */       
/* 481 */       int separatorCount = 0;
/* 482 */       String[] keys = keySet().<String>toArray(new String[size()]);
/* 483 */       Arrays.sort(keys, new RenderComparator());
/* 484 */       for (String k : keys) {
/*     */         
/* 486 */         AbstractConfigValue v = this.value.get(k);
/*     */         
/* 488 */         if (options.getOriginComments()) {
/* 489 */           String[] lines = v.origin().description().split("\n");
/* 490 */           for (String l : lines) {
/* 491 */             indent(sb, indent + 1, options);
/* 492 */             sb.append('#');
/* 493 */             if (!l.isEmpty())
/* 494 */               sb.append(' '); 
/* 495 */             sb.append(l);
/* 496 */             sb.append("\n");
/*     */           } 
/*     */         } 
/* 499 */         if (options.getComments()) {
/* 500 */           for (String comment : v.origin().comments()) {
/* 501 */             indent(sb, innerIndent, options);
/* 502 */             sb.append("#");
/* 503 */             if (!comment.startsWith(" "))
/* 504 */               sb.append(' '); 
/* 505 */             sb.append(comment);
/* 506 */             sb.append("\n");
/*     */           } 
/*     */         }
/* 509 */         indent(sb, innerIndent, options);
/* 510 */         v.render(sb, innerIndent, false, k, options);
/*     */         
/* 512 */         if (options.getFormatted()) {
/* 513 */           if (options.getJson()) {
/* 514 */             sb.append(",");
/* 515 */             separatorCount = 2;
/*     */           } else {
/* 517 */             separatorCount = 1;
/*     */           } 
/* 519 */           sb.append('\n');
/*     */         } else {
/* 521 */           sb.append(",");
/* 522 */           separatorCount = 1;
/*     */         } 
/*     */       } 
/*     */       
/* 526 */       sb.setLength(sb.length() - separatorCount);
/*     */       
/* 528 */       if (outerBraces) {
/* 529 */         if (options.getFormatted()) {
/* 530 */           sb.append('\n');
/* 531 */           if (outerBraces)
/* 532 */             indent(sb, indent, options); 
/*     */         } 
/* 534 */         sb.append("}");
/*     */       } 
/*     */     } 
/* 537 */     if (atRoot && options.getFormatted()) {
/* 538 */       sb.append('\n');
/*     */     }
/*     */   }
/*     */   
/*     */   public AbstractConfigValue get(Object key) {
/* 543 */     return this.value.get(key);
/*     */   }
/*     */   
/*     */   private static boolean mapEquals(Map<String, ConfigValue> a, Map<String, ConfigValue> b) {
/* 547 */     if (a == b) {
/* 548 */       return true;
/*     */     }
/* 550 */     Set<String> aKeys = a.keySet();
/* 551 */     Set<String> bKeys = b.keySet();
/*     */     
/* 553 */     if (!aKeys.equals(bKeys)) {
/* 554 */       return false;
/*     */     }
/* 556 */     for (String key : aKeys) {
/* 557 */       if (!((ConfigValue)a.get(key)).equals(b.get(key)))
/* 558 */         return false; 
/*     */     } 
/* 560 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int mapHash(Map<String, ConfigValue> m) {
/* 566 */     List<String> keys = new ArrayList<>();
/* 567 */     keys.addAll(m.keySet());
/* 568 */     Collections.sort(keys);
/*     */     
/* 570 */     int valuesHash = 0;
/* 571 */     for (String k : keys) {
/* 572 */       valuesHash += ((ConfigValue)m.get(k)).hashCode();
/*     */     }
/* 574 */     return 41 * (41 + keys.hashCode()) + valuesHash;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canEqual(Object other) {
/* 579 */     return other instanceof ConfigObject;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 586 */     if (other instanceof ConfigObject)
/*     */     {
/*     */       
/* 589 */       return (canEqual(other) && mapEquals((Map<String, ConfigValue>)this, (Map<String, ConfigValue>)other));
/*     */     }
/* 591 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 599 */     return mapHash((Map<String, ConfigValue>)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsKey(Object key) {
/* 604 */     return this.value.containsKey(key);
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<String> keySet() {
/* 609 */     return this.value.keySet();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsValue(Object v) {
/* 614 */     return this.value.containsValue(v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<Map.Entry<String, ConfigValue>> entrySet() {
/* 621 */     HashSet<Map.Entry<String, ConfigValue>> entries = new HashSet<>();
/* 622 */     for (Map.Entry<String, AbstractConfigValue> e : this.value.entrySet()) {
/* 623 */       entries.add(new AbstractMap.SimpleImmutableEntry<>(e
/* 624 */             .getKey(), e
/* 625 */             .getValue()));
/*     */     }
/* 627 */     return entries;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 632 */     return this.value.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 637 */     return this.value.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<ConfigValue> values() {
/* 642 */     return new HashSet<>(this.value.values());
/*     */   }
/*     */ 
/*     */   
/* 646 */   private static final SimpleConfigObject emptyInstance = empty(
/* 647 */       SimpleConfigOrigin.newSimple("empty config"));
/*     */   
/*     */   static final SimpleConfigObject empty() {
/* 650 */     return emptyInstance;
/*     */   }
/*     */   
/*     */   static final SimpleConfigObject empty(ConfigOrigin origin) {
/* 654 */     if (origin == null) {
/* 655 */       return empty();
/*     */     }
/* 657 */     return new SimpleConfigObject(origin, 
/* 658 */         Collections.emptyMap());
/*     */   }
/*     */   
/*     */   static final SimpleConfigObject emptyMissing(ConfigOrigin baseOrigin) {
/* 662 */     return new SimpleConfigObject(SimpleConfigOrigin.newSimple(baseOrigin
/* 663 */           .description() + " (not found)"), 
/* 664 */         Collections.emptyMap());
/*     */   }
/*     */ 
/*     */   
/*     */   private Object writeReplace() throws ObjectStreamException {
/* 669 */     return new SerializedConfigValue(this);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\SimpleConfigObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */