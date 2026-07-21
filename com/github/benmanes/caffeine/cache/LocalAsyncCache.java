/*      */ package com.github.benmanes.caffeine.cache;
/*      */ 
/*      */ import com.github.benmanes.caffeine.cache.stats.CacheStats;
/*      */ import java.io.Serializable;
/*      */ import java.util.AbstractCollection;
/*      */ import java.util.AbstractSet;
/*      */ import java.util.Collection;
/*      */ import java.util.Collections;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.Map;
/*      */ import java.util.NoSuchElementException;
/*      */ import java.util.Objects;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.concurrent.CompletionException;
/*      */ import java.util.concurrent.ConcurrentMap;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.concurrent.atomic.AtomicBoolean;
/*      */ import java.util.function.BiConsumer;
/*      */ import java.util.function.BiFunction;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.Predicate;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ interface LocalAsyncCache<K, V>
/*      */   extends AsyncCache<K, V>
/*      */ {
/*   60 */   public static final System.Logger logger = System.getLogger(LocalAsyncCache.class.getName());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default CompletableFuture<V> getIfPresent(K key) {
/*   70 */     return cache().getIfPresent(key, true);
/*      */   }
/*      */ 
/*      */   
/*      */   default CompletableFuture<V> get(K key, Function<? super K, ? extends V> mappingFunction) {
/*   75 */     Objects.requireNonNull(mappingFunction);
/*   76 */     return get(key, (k1, executor) -> CompletableFuture.supplyAsync((), executor));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default CompletableFuture<V> get(K key, BiFunction<? super K, ? super Executor, ? extends CompletableFuture<? extends V>> mappingFunction) {
/*   83 */     return get(key, mappingFunction, true);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   default CompletableFuture<V> get(K key, BiFunction<? super K, ? super Executor, ? extends CompletableFuture<? extends V>> mappingFunction, boolean recordStats) {
/*   89 */     long startTime = cache().statsTicker().read();
/*      */     
/*   91 */     CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/*   92 */     CompletableFuture<V> future = cache().computeIfAbsent(key, k -> { CompletableFuture<V> castedResult = mappingFunction.apply(key, cache().executor()); result[0] = castedResult; return Objects.<CompletableFuture>requireNonNull(castedResult); }recordStats, false);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*   98 */     if (arrayOfCompletableFuture[0] != null) {
/*   99 */       handleCompletion(key, arrayOfCompletableFuture[0], startTime, false);
/*      */     }
/*  101 */     return future;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   default CompletableFuture<Map<K, V>> getAll(Iterable<? extends K> keys, Function<? super Set<? extends K>, ? extends Map<? extends K, ? extends V>> mappingFunction) {
/*  107 */     Objects.requireNonNull(mappingFunction);
/*  108 */     return getAll(keys, (keysToLoad, executor) -> CompletableFuture.supplyAsync((), executor));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default CompletableFuture<Map<K, V>> getAll(Iterable<? extends K> keys, BiFunction<? super Set<? extends K>, ? super Executor, ? extends CompletableFuture<? extends Map<? extends K, ? extends V>>> mappingFunction) {
/*  117 */     Objects.requireNonNull(mappingFunction);
/*  118 */     Objects.requireNonNull(keys);
/*      */     
/*  120 */     int initialCapacity = Caffeine.calculateHashMapCapacity(keys);
/*  121 */     LinkedHashMap<K, CompletableFuture<V>> futures = new LinkedHashMap<>(initialCapacity);
/*  122 */     HashMap<K, CompletableFuture<V>> proxies = new HashMap<>(initialCapacity);
/*  123 */     for (K key : keys) {
/*  124 */       if (futures.containsKey(key)) {
/*      */         continue;
/*      */       }
/*  127 */       CompletableFuture<V> future = cache().getIfPresent(key, false);
/*  128 */       if (future == null) {
/*  129 */         CompletableFuture<V> proxy = new CompletableFuture<>();
/*  130 */         future = cache().putIfAbsent(key, proxy);
/*  131 */         if (future == null) {
/*  132 */           future = proxy;
/*  133 */           proxies.put(key, proxy);
/*      */         } 
/*      */       } 
/*  136 */       futures.put(key, future);
/*      */     } 
/*  138 */     cache().statsCounter().recordMisses(proxies.size());
/*  139 */     cache().statsCounter().recordHits(futures.size() - proxies.size());
/*  140 */     if (proxies.isEmpty()) {
/*  141 */       return composeResult(futures);
/*      */     }
/*      */     
/*  144 */     AsyncBulkCompleter<K, V> completer = new AsyncBulkCompleter<>(cache(), proxies);
/*      */     try {
/*  146 */       CompletableFuture<? extends Map<? extends K, ? extends V>> loader = mappingFunction.apply(
/*  147 */           Collections.unmodifiableSet(proxies.keySet()), cache().executor());
/*  148 */       loader.whenComplete(completer);
/*  149 */       return composeResult(futures);
/*  150 */     } catch (Throwable t) {
/*  151 */       completer.accept((Map<? extends K, ? extends V>)null, t);
/*  152 */       throw t;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static <K, V> CompletableFuture<Map<K, V>> composeResult(Map<K, CompletableFuture<V>> futures) {
/*  162 */     if (futures.isEmpty()) {
/*  163 */       return CompletableFuture.completedFuture(Map.of());
/*      */     }
/*      */     
/*  166 */     CompletableFuture[] arrayOfCompletableFuture = (CompletableFuture[])futures.values().toArray((Object[])new CompletableFuture[0]);
/*  167 */     return CompletableFuture.allOf((CompletableFuture<?>[])arrayOfCompletableFuture).thenApply(ignored -> {
/*      */           LinkedHashMap<K, V> result = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(futures.size()));
/*      */           futures.forEach(());
/*      */           return Collections.unmodifiableMap(result);
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default void put(K key, CompletableFuture<? extends V> valueFuture) {
/*  182 */     if (valueFuture.isCompletedExceptionally() || (valueFuture
/*  183 */       .isDone() && valueFuture.join() == null)) {
/*  184 */       cache().statsCounter().recordLoadFailure(0L);
/*  185 */       cache().remove(key);
/*      */       return;
/*      */     } 
/*  188 */     long startTime = cache().statsTicker().read();
/*      */ 
/*      */     
/*  191 */     CompletableFuture<? extends V> completableFuture = valueFuture;
/*  192 */     cache().put(key, completableFuture);
/*  193 */     handleCompletion(key, valueFuture, startTime, false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   default void handleCompletion(K key, CompletableFuture<? extends V> valueFuture, long startTime, boolean recordMiss) {
/*  199 */     AtomicBoolean completed = new AtomicBoolean();
/*  200 */     valueFuture.whenComplete((value, error) -> {
/*      */           if (!completed.compareAndSet(false, true)) {
/*      */             return;
/*      */           }
/*      */           long loadTime = cache().statsTicker().read() - startTime;
/*      */           if (value == null) {
/*      */             if (error != null && !(error instanceof java.util.concurrent.CancellationException) && !(error instanceof java.util.concurrent.TimeoutException)) {
/*      */               logger.log(System.Logger.Level.WARNING, "Exception thrown during asynchronous load", error);
/*      */             }
/*      */             cache().statsCounter().recordLoadFailure(loadTime);
/*      */             cache().remove(key, valueFuture);
/*      */           } else {
/*      */             CompletableFuture<V> castedFuture = valueFuture;
/*      */             cache().statsCounter().recordLoadSuccess(loadTime);
/*      */             cache().replace((K)key, castedFuture, castedFuture, false);
/*      */           } 
/*      */           if (recordMiss) {
/*      */             cache().statsCounter().recordMisses(1);
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */   
/*      */   LocalCache<K, CompletableFuture<V>> cache();
/*      */ 
/*      */   
/*      */   Policy<K, V> policy();
/*      */   
/*      */   public static final class AsyncBulkCompleter<K, V>
/*      */     implements BiConsumer<Map<? extends K, ? extends V>, Throwable>
/*      */   {
/*      */     private final LocalCache<K, CompletableFuture<V>> cache;
/*      */     private final Map<K, CompletableFuture<V>> proxies;
/*      */     private final long startTime;
/*      */     
/*      */     AsyncBulkCompleter(LocalCache<K, CompletableFuture<V>> cache, Map<K, CompletableFuture<V>> proxies) {
/*  236 */       this.startTime = cache.statsTicker().read();
/*  237 */       this.proxies = proxies;
/*  238 */       this.cache = cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public void accept(Map<? extends K, ? extends V> result, Throwable error) {
/*  243 */       long loadTime = this.cache.statsTicker().read() - this.startTime;
/*      */       
/*  245 */       if (result == null) {
/*  246 */         if (error == null) {
/*  247 */           error = new NullMapCompletionException();
/*      */         }
/*  249 */         for (Map.Entry<K, CompletableFuture<V>> entry : this.proxies.entrySet()) {
/*  250 */           this.cache.remove(entry.getKey(), entry.getValue());
/*  251 */           ((CompletableFuture)entry.getValue()).obtrudeException(error);
/*      */         } 
/*  253 */         this.cache.statsCounter().recordLoadFailure(loadTime);
/*  254 */         if (!(error instanceof java.util.concurrent.CancellationException) && !(error instanceof java.util.concurrent.TimeoutException)) {
/*  255 */           LocalAsyncCache.logger.log(System.Logger.Level.WARNING, "Exception thrown during asynchronous load", error);
/*      */         }
/*      */       } else {
/*  258 */         fillProxies(result);
/*  259 */         addNewEntries(result);
/*  260 */         this.cache.statsCounter().recordLoadSuccess(loadTime);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     private void fillProxies(Map<? extends K, ? extends V> result) {
/*  266 */       this.proxies.forEach((key, future) -> {
/*      */             V value = (V)result.get(key);
/*      */             future.obtrudeValue(value);
/*      */             if (value == null) {
/*      */               this.cache.remove(key, future);
/*      */             } else {
/*      */               this.cache.replace((K)key, future, future);
/*      */             } 
/*      */           });
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     private void addNewEntries(Map<? extends K, ? extends V> result) {
/*  280 */       result.forEach((key, value) -> {
/*      */             if (!this.proxies.containsKey(key))
/*      */               this.cache.put((K)key, CompletableFuture.completedFuture((V)value)); 
/*      */           });
/*      */     }
/*      */     
/*      */     static final class NullMapCompletionException extends CompletionException { private static final long serialVersionUID = 1L; }
/*      */   }
/*      */   
/*      */   static final class NullMapCompletionException extends CompletionException {
/*      */     private static final long serialVersionUID = 1L;
/*      */   }
/*      */   
/*      */   public static final class AsyncAsMapView<K, V> implements ConcurrentMap<K, CompletableFuture<V>> {
/*      */     final LocalAsyncCache<K, V> asyncCache;
/*      */     
/*      */     AsyncAsMapView(LocalAsyncCache<K, V> asyncCache) {
/*  297 */       this.asyncCache = Objects.<LocalAsyncCache<K, V>>requireNonNull(asyncCache);
/*      */     }
/*      */     public boolean isEmpty() {
/*  300 */       return this.asyncCache.cache().isEmpty();
/*      */     }
/*      */     public int size() {
/*  303 */       return this.asyncCache.cache().size();
/*      */     }
/*      */     public void clear() {
/*  306 */       this.asyncCache.cache().clear();
/*      */     }
/*      */     public boolean containsKey(Object key) {
/*  309 */       return this.asyncCache.cache().containsKey(key);
/*      */     }
/*      */     public boolean containsValue(Object value) {
/*  312 */       return this.asyncCache.cache().containsValue(value);
/*      */     }
/*      */     public CompletableFuture<V> get(Object key) {
/*  315 */       return (CompletableFuture<V>)this.asyncCache.cache().get(key);
/*      */     }
/*      */     public CompletableFuture<V> putIfAbsent(K key, CompletableFuture<V> value) {
/*  318 */       CompletableFuture<V> prior = this.asyncCache.cache().putIfAbsent(key, value);
/*  319 */       long startTime = this.asyncCache.cache().statsTicker().read();
/*  320 */       if (prior == null) {
/*  321 */         this.asyncCache.handleCompletion(key, value, startTime, false);
/*      */       }
/*  323 */       return prior;
/*      */     }
/*      */     public CompletableFuture<V> put(K key, CompletableFuture<V> value) {
/*  326 */       CompletableFuture<V> prior = this.asyncCache.cache().put(key, value);
/*  327 */       long startTime = this.asyncCache.cache().statsTicker().read();
/*  328 */       this.asyncCache.handleCompletion(key, value, startTime, false);
/*  329 */       return prior;
/*      */     }
/*      */     
/*      */     public void putAll(Map<? extends K, ? extends CompletableFuture<V>> map) {
/*  333 */       map.forEach(this::put);
/*      */     }
/*      */     public CompletableFuture<V> replace(K key, CompletableFuture<V> value) {
/*  336 */       CompletableFuture<V> prior = this.asyncCache.cache().replace(key, value);
/*  337 */       long startTime = this.asyncCache.cache().statsTicker().read();
/*  338 */       if (prior != null) {
/*  339 */         this.asyncCache.handleCompletion(key, value, startTime, false);
/*      */       }
/*  341 */       return prior;
/*      */     }
/*      */     
/*      */     public boolean replace(K key, CompletableFuture<V> oldValue, CompletableFuture<V> newValue) {
/*  345 */       boolean replaced = this.asyncCache.cache().replace(key, oldValue, newValue);
/*  346 */       long startTime = this.asyncCache.cache().statsTicker().read();
/*  347 */       if (replaced) {
/*  348 */         this.asyncCache.handleCompletion(key, newValue, startTime, false);
/*      */       }
/*  350 */       return replaced;
/*      */     }
/*      */     public CompletableFuture<V> remove(Object key) {
/*  353 */       return (CompletableFuture<V>)this.asyncCache.cache().remove(key);
/*      */     }
/*      */     public boolean remove(Object key, Object value) {
/*  356 */       return this.asyncCache.cache().remove(key, value);
/*      */     }
/*      */ 
/*      */     
/*      */     public CompletableFuture<V> computeIfAbsent(K key, Function<? super K, ? extends CompletableFuture<V>> mappingFunction) {
/*  361 */       Objects.requireNonNull(mappingFunction);
/*      */       
/*  363 */       CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/*  364 */       long startTime = this.asyncCache.cache().statsTicker().read();
/*  365 */       CompletableFuture<V> future = this.asyncCache.cache().computeIfAbsent(key, k -> { result[0] = mappingFunction.apply(k); return result[0]; }false, false);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  370 */       if (arrayOfCompletableFuture[0] == null) {
/*  371 */         if (future != null && this.asyncCache.cache().isRecordingStats()) {
/*  372 */           future.whenComplete((r, e) -> {
/*      */                 if (r != null || e == null) {
/*      */                   this.asyncCache.cache().statsCounter().recordHits(1);
/*      */                 }
/*      */               });
/*      */         }
/*      */       } else {
/*  379 */         this.asyncCache.handleCompletion(key, arrayOfCompletableFuture[0], startTime, true);
/*      */       } 
/*  381 */       return future;
/*      */     }
/*      */     
/*      */     public CompletableFuture<V> computeIfPresent(K key, BiFunction<? super K, ? super CompletableFuture<V>, ? extends CompletableFuture<V>> remappingFunction) {
/*  385 */       Objects.requireNonNull(remappingFunction);
/*      */ 
/*      */       
/*  388 */       CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/*  389 */       long startTime = this.asyncCache.cache().statsTicker().read();
/*  390 */       this.asyncCache.cache().compute(key, (k, oldValue) -> { result[0] = (oldValue == null) ? null : remappingFunction.apply(k, oldValue); return result[0]; }this.asyncCache
/*      */ 
/*      */           
/*  393 */           .cache().expiry(), false, false);
/*      */       
/*  395 */       if (arrayOfCompletableFuture[0] != null) {
/*  396 */         this.asyncCache.handleCompletion(key, arrayOfCompletableFuture[0], startTime, false);
/*      */       }
/*  398 */       return arrayOfCompletableFuture[0];
/*      */     }
/*      */     
/*      */     public CompletableFuture<V> compute(K key, BiFunction<? super K, ? super CompletableFuture<V>, ? extends CompletableFuture<V>> remappingFunction) {
/*  402 */       Objects.requireNonNull(remappingFunction);
/*      */ 
/*      */       
/*  405 */       CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/*  406 */       long startTime = this.asyncCache.cache().statsTicker().read();
/*  407 */       this.asyncCache.cache().compute(key, (k, oldValue) -> { result[0] = remappingFunction.apply(k, oldValue); return result[0]; }this.asyncCache
/*      */ 
/*      */           
/*  410 */           .cache().expiry(), false, false);
/*      */       
/*  412 */       if (arrayOfCompletableFuture[0] != null) {
/*  413 */         this.asyncCache.handleCompletion(key, arrayOfCompletableFuture[0], startTime, false);
/*      */       }
/*  415 */       return arrayOfCompletableFuture[0];
/*      */     }
/*      */ 
/*      */     
/*      */     public CompletableFuture<V> merge(K key, CompletableFuture<V> value, BiFunction<? super CompletableFuture<V>, ? super CompletableFuture<V>, ? extends CompletableFuture<V>> remappingFunction) {
/*  420 */       Objects.requireNonNull(value);
/*  421 */       Objects.requireNonNull(remappingFunction);
/*      */ 
/*      */       
/*  424 */       CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/*  425 */       long startTime = this.asyncCache.cache().statsTicker().read();
/*  426 */       this.asyncCache.cache().compute(key, (k, oldValue) -> { result[0] = (oldValue == null) ? value : remappingFunction.apply(oldValue, value); return result[0]; }this.asyncCache
/*      */ 
/*      */           
/*  429 */           .cache().expiry(), false, false);
/*      */       
/*  431 */       if (arrayOfCompletableFuture[0] != null) {
/*  432 */         this.asyncCache.handleCompletion(key, arrayOfCompletableFuture[0], startTime, false);
/*      */       }
/*  434 */       return arrayOfCompletableFuture[0];
/*      */     }
/*      */     public void forEach(BiConsumer<? super K, ? super CompletableFuture<V>> action) {
/*  437 */       this.asyncCache.cache().forEach(action);
/*      */     }
/*      */     public Set<K> keySet() {
/*  440 */       return this.asyncCache.cache().keySet();
/*      */     }
/*      */     public Collection<CompletableFuture<V>> values() {
/*  443 */       return this.asyncCache.cache().values();
/*      */     }
/*      */     public Set<Map.Entry<K, CompletableFuture<V>>> entrySet() {
/*  446 */       return this.asyncCache.cache().entrySet();
/*      */     }
/*      */     public boolean equals(Object o) {
/*  449 */       return this.asyncCache.cache().equals(o);
/*      */     }
/*      */     public int hashCode() {
/*  452 */       return this.asyncCache.cache().hashCode();
/*      */     }
/*      */     public String toString() {
/*  455 */       return this.asyncCache.cache().toString();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static final class CacheView<K, V>
/*      */     extends AbstractCacheView<K, V>
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     final LocalAsyncCache<K, V> asyncCache;
/*      */     
/*      */     CacheView(LocalAsyncCache<K, V> asyncCache) {
/*  467 */       this.asyncCache = Objects.<LocalAsyncCache<K, V>>requireNonNull(asyncCache);
/*      */     }
/*      */     LocalAsyncCache<K, V> asyncCache() {
/*  470 */       return this.asyncCache;
/*      */     }
/*      */   }
/*      */   
/*      */   public static abstract class AbstractCacheView<K, V>
/*      */     implements Cache<K, V>, Serializable
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     transient LocalAsyncCache.AsMapView<K, V> asMapView;
/*      */     
/*      */     abstract LocalAsyncCache<K, V> asyncCache();
/*      */     
/*      */     public V getIfPresent(K key) {
/*  483 */       CompletableFuture<V> future = asyncCache().cache().getIfPresent(key, true);
/*  484 */       return Async.getIfReady(future);
/*      */     }
/*      */ 
/*      */     
/*      */     public Map<K, V> getAllPresent(Iterable<? extends K> keys) {
/*  489 */       LinkedHashMap<Object, Object> result = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(keys));
/*  490 */       for (K key : keys) {
/*  491 */         result.put(key, null);
/*      */       }
/*      */       
/*  494 */       int uniqueKeys = result.size();
/*  495 */       for (Iterator<Map.Entry<Object, Object>> iter = result.entrySet().iterator(); iter.hasNext(); ) {
/*  496 */         Map.Entry<Object, Object> entry = iter.next();
/*      */         
/*  498 */         CompletableFuture<V> future = (CompletableFuture<V>)asyncCache().cache().get(entry.getKey());
/*  499 */         Object value = Async.getIfReady(future);
/*  500 */         if (value == null) {
/*  501 */           iter.remove(); continue;
/*      */         } 
/*  503 */         entry.setValue(value);
/*      */       } 
/*      */       
/*  506 */       asyncCache().cache().statsCounter().recordHits(result.size());
/*  507 */       asyncCache().cache().statsCounter().recordMisses(uniqueKeys - result.size());
/*      */ 
/*      */       
/*  510 */       LinkedHashMap<Object, Object> linkedHashMap1 = result;
/*  511 */       return Collections.unmodifiableMap((Map)linkedHashMap1);
/*      */     }
/*      */ 
/*      */     
/*      */     public V get(K key, Function<? super K, ? extends V> mappingFunction) {
/*  516 */       return resolve(asyncCache().get(key, mappingFunction));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public Map<K, V> getAll(Iterable<? extends K> keys, Function<? super Set<? extends K>, ? extends Map<? extends K, ? extends V>> mappingFunction) {
/*  522 */       return resolve(asyncCache().getAll(keys, mappingFunction));
/*      */     }
/*      */ 
/*      */     
/*      */     protected static <T> T resolve(CompletableFuture<T> future) {
/*      */       try {
/*  528 */         return future.join();
/*  529 */       } catch (NullMapCompletionException e) {
/*  530 */         throw new NullPointerException("null map");
/*  531 */       } catch (CompletionException e) {
/*  532 */         if (e.getCause() instanceof RuntimeException)
/*  533 */           throw (RuntimeException)e.getCause(); 
/*  534 */         if (e.getCause() instanceof Error) {
/*  535 */           throw (Error)e.getCause();
/*      */         }
/*  537 */         throw e;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public void put(K key, V value) {
/*  543 */       Objects.requireNonNull(value);
/*  544 */       asyncCache().cache().put(key, CompletableFuture.completedFuture(value));
/*      */     }
/*      */ 
/*      */     
/*      */     public void putAll(Map<? extends K, ? extends V> map) {
/*  549 */       map.forEach(this::put);
/*      */     }
/*      */ 
/*      */     
/*      */     public void invalidate(K key) {
/*  554 */       asyncCache().cache().remove(key);
/*      */     }
/*      */ 
/*      */     
/*      */     public void invalidateAll(Iterable<? extends K> keys) {
/*  559 */       asyncCache().cache().invalidateAll(keys);
/*      */     }
/*      */ 
/*      */     
/*      */     public void invalidateAll() {
/*  564 */       asyncCache().cache().clear();
/*      */     }
/*      */ 
/*      */     
/*      */     public long estimatedSize() {
/*  569 */       return asyncCache().cache().estimatedSize();
/*      */     }
/*      */ 
/*      */     
/*      */     public CacheStats stats() {
/*  574 */       return asyncCache().cache().statsCounter().snapshot();
/*      */     }
/*      */ 
/*      */     
/*      */     public void cleanUp() {
/*  579 */       asyncCache().cache().cleanUp();
/*      */     }
/*      */ 
/*      */     
/*      */     public Policy<K, V> policy() {
/*  584 */       return asyncCache().policy();
/*      */     }
/*      */ 
/*      */     
/*      */     public ConcurrentMap<K, V> asMap() {
/*  589 */       return (this.asMapView == null) ? (this.asMapView = new LocalAsyncCache.AsMapView<>(asyncCache().cache())) : this.asMapView;
/*      */     }
/*      */   }
/*      */   
/*      */   public static final class AsMapView<K, V>
/*      */     implements ConcurrentMap<K, V> {
/*      */     final LocalCache<K, CompletableFuture<V>> delegate;
/*      */     Collection<V> values;
/*      */     Set<Map.Entry<K, V>> entries;
/*      */     
/*      */     AsMapView(LocalCache<K, CompletableFuture<V>> delegate) {
/*  600 */       this.delegate = delegate;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isEmpty() {
/*  605 */       return this.delegate.isEmpty();
/*      */     }
/*      */ 
/*      */     
/*      */     public int size() {
/*  610 */       return this.delegate.size();
/*      */     }
/*      */ 
/*      */     
/*      */     public void clear() {
/*  615 */       this.delegate.clear();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean containsKey(Object key) {
/*  620 */       return this.delegate.containsKey(key);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean containsValue(Object value) {
/*  625 */       Objects.requireNonNull(value);
/*      */       
/*  627 */       for (CompletableFuture<V> valueFuture : this.delegate.values()) {
/*  628 */         if (value.equals(Async.getIfReady(valueFuture))) {
/*  629 */           return true;
/*      */         }
/*      */       } 
/*  632 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public V get(Object key) {
/*  637 */       return Async.getIfReady(this.delegate.get(key));
/*      */     }
/*      */ 
/*      */     
/*      */     public V putIfAbsent(K key, V value) {
/*  642 */       Objects.requireNonNull(value);
/*      */ 
/*      */       
/*  645 */       CompletableFuture<V> priorFuture = null;
/*      */ 
/*      */       
/*      */       while (true) {
/*  649 */         priorFuture = (priorFuture == null) ? this.delegate.get(key) : this.delegate.getIfPresentQuietly(key);
/*  650 */         if (priorFuture != null) {
/*  651 */           if (!priorFuture.isDone()) {
/*  652 */             Async.getWhenSuccessful(priorFuture);
/*      */             
/*      */             continue;
/*      */           } 
/*  656 */           V v = Async.getWhenSuccessful(priorFuture);
/*  657 */           if (v != null) {
/*  658 */             return v;
/*      */           }
/*      */         } 
/*      */         
/*  662 */         boolean[] added = { false };
/*  663 */         CompletableFuture<V> computed = this.delegate.compute(key, (k, valueFuture) -> {
/*  664 */               added[0] = (valueFuture == null || (valueFuture.isDone() && Async.getIfReady(valueFuture) == null));
/*      */               
/*      */               return added[0] ? CompletableFuture.<Object>completedFuture(value) : valueFuture;
/*  667 */             }this.delegate.expiry(), false, false);
/*      */         
/*  669 */         if (added[0]) {
/*  670 */           return null;
/*      */         }
/*  672 */         V prior = Async.getWhenSuccessful(computed);
/*  673 */         if (prior != null) {
/*  674 */           return prior;
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void putAll(Map<? extends K, ? extends V> map) {
/*  682 */       map.forEach(this::put);
/*      */     }
/*      */ 
/*      */     
/*      */     public V put(K key, V value) {
/*  687 */       Objects.requireNonNull(value);
/*      */       
/*  689 */       CompletableFuture<V> oldValueFuture = this.delegate.put(key, CompletableFuture.completedFuture(value));
/*  690 */       return Async.getWhenSuccessful(oldValueFuture);
/*      */     }
/*      */ 
/*      */     
/*      */     public V remove(Object key) {
/*  695 */       CompletableFuture<V> oldValueFuture = this.delegate.remove(key);
/*  696 */       return Async.getWhenSuccessful(oldValueFuture);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean remove(Object key, Object value) {
/*  701 */       Objects.requireNonNull(key);
/*  702 */       if (value == null) {
/*  703 */         return false;
/*      */       }
/*      */ 
/*      */       
/*  707 */       K castedKey = (K)key;
/*  708 */       boolean[] done = { false };
/*  709 */       boolean[] removed = { false };
/*  710 */       CompletableFuture<V> future = null;
/*      */ 
/*      */       
/*      */       while (true) {
/*  714 */         future = (future == null) ? this.delegate.get(key) : this.delegate.getIfPresentQuietly(castedKey);
/*  715 */         if (future == null || future.isCompletedExceptionally()) {
/*  716 */           return false;
/*      */         }
/*      */         
/*  719 */         Async.getWhenSuccessful(future);
/*  720 */         this.delegate.compute(castedKey, (k, oldValueFuture) -> {
/*      */               if (oldValueFuture == null) {
/*      */                 done[0] = true;
/*      */                 return null;
/*      */               } 
/*      */               if (!oldValueFuture.isDone()) {
/*      */                 return oldValueFuture;
/*      */               }
/*      */               done[0] = true;
/*      */               V oldValue = Async.getIfReady(oldValueFuture);
/*      */               removed[0] = value.equals(oldValue);
/*  731 */               return (oldValue == null || removed[0]) ? null : oldValueFuture;
/*  732 */             }this.delegate.expiry(), false, true);
/*      */         
/*  734 */         if (done[0]) {
/*  735 */           return removed[0];
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public V replace(K key, V value) {
/*  742 */       Objects.requireNonNull(value);
/*      */ 
/*      */       
/*  745 */       V[] oldValue = (V[])new Object[1];
/*  746 */       boolean[] done = { false };
/*      */       while (true) {
/*  748 */         CompletableFuture<V> future = this.delegate.getIfPresentQuietly(key);
/*  749 */         if (future == null || future.isCompletedExceptionally()) {
/*  750 */           return null;
/*      */         }
/*      */         
/*  753 */         Async.getWhenSuccessful(future);
/*  754 */         this.delegate.compute(key, (k, oldValueFuture) -> { if (oldValueFuture == null) { done[0] = true; return null; }  if (!oldValueFuture.isDone()) return oldValueFuture;  done[0] = true; oldValue[0] = Async.getIfReady(oldValueFuture); return (oldValue[0] == null) ? null : CompletableFuture.<Object>completedFuture(value); }this.delegate
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  765 */             .expiry(), false, false);
/*      */         
/*  767 */         if (done[0]) {
/*  768 */           return oldValue[0];
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean replace(K key, V oldValue, V newValue) {
/*  775 */       Objects.requireNonNull(oldValue);
/*  776 */       Objects.requireNonNull(newValue);
/*      */       
/*  778 */       boolean[] done = { false };
/*  779 */       boolean[] replaced = { false };
/*      */       while (true) {
/*  781 */         CompletableFuture<V> future = this.delegate.getIfPresentQuietly(key);
/*  782 */         if (future == null || future.isCompletedExceptionally()) {
/*  783 */           return false;
/*      */         }
/*      */         
/*  786 */         Async.getWhenSuccessful(future);
/*  787 */         this.delegate.compute(key, (k, oldValueFuture) -> { if (oldValueFuture == null) { done[0] = true; return null; }  if (!oldValueFuture.isDone()) return oldValueFuture;  done[0] = true; replaced[0] = oldValue.equals(Async.getIfReady(oldValueFuture)); return replaced[0] ? CompletableFuture.<Object>completedFuture(newValue) : oldValueFuture; }this.delegate
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  798 */             .expiry(), false, false);
/*      */         
/*  800 */         if (done[0]) {
/*  801 */           return replaced[0];
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*      */     public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
/*      */       V result;
/*  808 */       Objects.requireNonNull(mappingFunction);
/*      */       
/*  810 */       CompletableFuture<V> priorFuture = null;
/*      */ 
/*      */       
/*      */       while (true)
/*  814 */       { priorFuture = (priorFuture == null) ? this.delegate.get(key) : this.delegate.getIfPresentQuietly(key);
/*  815 */         if (priorFuture != null) {
/*  816 */           if (!priorFuture.isDone()) {
/*  817 */             Async.getWhenSuccessful(priorFuture);
/*      */             
/*      */             continue;
/*      */           } 
/*  821 */           V prior = Async.getWhenSuccessful(priorFuture);
/*  822 */           if (prior != null) {
/*  823 */             this.delegate.statsCounter().recordHits(1);
/*  824 */             return prior;
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  829 */         CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/*  830 */         CompletableFuture<V> computed = this.delegate.compute(key, (k, valueFuture) -> { if (valueFuture != null && valueFuture.isDone() && Async.getIfReady(valueFuture) != null) return valueFuture;  V newValue = this.delegate.<Object, V>statsAware(mappingFunction, true).apply(key); if (newValue == null) return null;  future[0] = CompletableFuture.completedFuture(newValue); return future[0]; }this.delegate
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  842 */             .expiry(), false, false);
/*      */         
/*  844 */         result = Async.getWhenSuccessful(computed);
/*  845 */         if (computed == arrayOfCompletableFuture[0] || result != null)
/*  846 */           break;  }  return result;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
/*  854 */       Objects.requireNonNull(remappingFunction);
/*      */ 
/*      */       
/*  857 */       V[] newValue = (V[])new Object[1];
/*      */       while (true) {
/*  859 */         Async.getWhenSuccessful(this.delegate.getIfPresentQuietly(key));
/*      */         
/*  861 */         CompletableFuture<V> valueFuture = this.delegate.computeIfPresent(key, (k, oldValueFuture) -> {
/*      */               if (!oldValueFuture.isDone()) {
/*      */                 return oldValueFuture;
/*      */               }
/*      */               
/*      */               V oldValue = Async.getIfReady(oldValueFuture);
/*      */               
/*      */               if (oldValue == null) {
/*      */                 return null;
/*      */               }
/*      */               
/*      */               newValue[0] = remappingFunction.apply(key, oldValue);
/*      */               return (newValue[0] == null) ? null : CompletableFuture.<Object>completedFuture(newValue[0]);
/*      */             });
/*  875 */         if (newValue[0] != null)
/*  876 */           return newValue[0]; 
/*  877 */         if (valueFuture == null) {
/*  878 */           return null;
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
/*  887 */       Objects.requireNonNull(remappingFunction);
/*      */ 
/*      */       
/*  890 */       V[] newValue = (V[])new Object[1];
/*      */       while (true) {
/*  892 */         Async.getWhenSuccessful(this.delegate.getIfPresentQuietly(key));
/*      */         
/*  894 */         CompletableFuture<V> valueFuture = this.delegate.compute(key, (k, oldValueFuture) -> { if (oldValueFuture != null && !oldValueFuture.isDone()) return oldValueFuture;  V oldValue = Async.getIfReady(oldValueFuture); BiFunction<? super K, ? super V, ? extends V> function = this.delegate.statsAware(remappingFunction, true, true); newValue[0] = function.apply((K)key, oldValue); return (newValue[0] == null) ? null : CompletableFuture.<Object>completedFuture(newValue[0]); }this.delegate
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  904 */             .expiry(), false, false);
/*      */         
/*  906 */         if (newValue[0] != null)
/*  907 */           return newValue[0]; 
/*  908 */         if (valueFuture == null) {
/*  909 */           return null;
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
/*      */       CompletableFuture<V> mergedValueFuture;
/*  917 */       Objects.requireNonNull(value);
/*  918 */       Objects.requireNonNull(remappingFunction);
/*      */       
/*  920 */       CompletableFuture<V> newValueFuture = CompletableFuture.completedFuture(value);
/*  921 */       boolean[] merged = { false };
/*      */       do {
/*  923 */         Async.getWhenSuccessful(this.delegate.getIfPresentQuietly(key));
/*      */         
/*  925 */         mergedValueFuture = this.delegate.merge(key, newValueFuture, (oldValueFuture, valueFuture) -> {
/*      */               if (oldValueFuture != null && !oldValueFuture.isDone()) {
/*      */                 return oldValueFuture;
/*      */               }
/*      */ 
/*      */               
/*      */               merged[0] = true;
/*      */ 
/*      */               
/*      */               V oldValue = Async.getIfReady(oldValueFuture);
/*      */ 
/*      */               
/*      */               if (oldValue == null) {
/*      */                 return valueFuture;
/*      */               }
/*      */ 
/*      */               
/*      */               V mergedValue = remappingFunction.apply(oldValue, value);
/*      */ 
/*      */               
/*      */               return (mergedValue == null) ? null : ((mergedValue == oldValue) ? oldValueFuture : ((mergedValue == value) ? valueFuture : CompletableFuture.completedFuture(mergedValue)));
/*      */             });
/*  947 */       } while (!merged[0] && mergedValueFuture != newValueFuture);
/*  948 */       return Async.getWhenSuccessful(mergedValueFuture);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public Set<K> keySet() {
/*  955 */       return this.delegate.keySet();
/*      */     }
/*      */ 
/*      */     
/*      */     public Collection<V> values() {
/*  960 */       return (this.values == null) ? (this.values = new Values()) : this.values;
/*      */     }
/*      */ 
/*      */     
/*      */     public Set<Map.Entry<K, V>> entrySet() {
/*  965 */       return (this.entries == null) ? (this.entries = new EntrySet()) : this.entries;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean equals(Object o) {
/*  971 */       if (o == this)
/*  972 */         return true; 
/*  973 */       if (!(o instanceof Map)) {
/*  974 */         return false;
/*      */       }
/*      */       
/*  977 */       Map<?, ?> map = (Map<?, ?>)o;
/*  978 */       int expectedSize = size();
/*  979 */       if (map.size() != expectedSize) {
/*  980 */         return false;
/*      */       }
/*      */       
/*  983 */       int count = 0;
/*  984 */       for (EntryIterator iterator = new EntryIterator(); iterator.hasNext(); ) {
/*  985 */         Map.Entry<K, V> entry = iterator.next();
/*  986 */         Object value = map.get(entry.getKey());
/*  987 */         if (value == null || (value != entry.getValue() && !value.equals(entry.getValue()))) {
/*  988 */           return false;
/*      */         }
/*  990 */         count++;
/*      */       } 
/*  992 */       return (count == expectedSize);
/*      */     }
/*      */ 
/*      */     
/*      */     public int hashCode() {
/*  997 */       int hash = 0;
/*  998 */       for (EntryIterator iterator = new EntryIterator(); iterator.hasNext(); ) {
/*  999 */         Map.Entry<K, V> entry = iterator.next();
/* 1000 */         hash += entry.hashCode();
/*      */       } 
/* 1002 */       return hash;
/*      */     }
/*      */ 
/*      */     
/*      */     public String toString() {
/* 1007 */       StringBuilder result = (new StringBuilder()).append('{');
/* 1008 */       for (EntryIterator iterator = new EntryIterator(); iterator.hasNext(); ) {
/* 1009 */         Map.Entry<K, V> entry = iterator.next();
/* 1010 */         result.append((entry.getKey() == this) ? "(this Map)" : entry.getKey());
/* 1011 */         result.append('=');
/* 1012 */         result.append((entry.getValue() == this) ? "(this Map)" : entry.getValue());
/*      */         
/* 1014 */         if (iterator.hasNext()) {
/* 1015 */           result.append(',').append(' ');
/*      */         }
/*      */       } 
/* 1018 */       return result.append('}').toString();
/*      */     }
/*      */     
/*      */     private final class Values
/*      */       extends AbstractCollection<V>
/*      */     {
/*      */       public boolean isEmpty() {
/* 1025 */         return LocalAsyncCache.AsMapView.this.isEmpty();
/*      */       }
/*      */ 
/*      */       
/*      */       public int size() {
/* 1030 */         return LocalAsyncCache.AsMapView.this.size();
/*      */       }
/*      */ 
/*      */       
/*      */       public void clear() {
/* 1035 */         LocalAsyncCache.AsMapView.this.clear();
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean contains(Object o) {
/* 1040 */         return LocalAsyncCache.AsMapView.this.containsValue(o);
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean removeAll(Collection<?> collection) {
/* 1045 */         Objects.requireNonNull(collection);
/* 1046 */         boolean modified = false;
/* 1047 */         for (Map.Entry<K, CompletableFuture<V>> entry : (Iterable<Map.Entry<K, CompletableFuture<V>>>)LocalAsyncCache.AsMapView.this.delegate.entrySet()) {
/* 1048 */           V value = Async.getIfReady(entry.getValue());
/* 1049 */           if (value != null && collection.contains(value) && LocalAsyncCache.AsMapView.this
/* 1050 */             .remove(entry.getKey(), value)) {
/* 1051 */             modified = true;
/*      */           }
/*      */         } 
/* 1054 */         return modified;
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean remove(Object o) {
/* 1059 */         if (o == null) {
/* 1060 */           return false;
/*      */         }
/* 1062 */         for (Map.Entry<K, CompletableFuture<V>> entry : (Iterable<Map.Entry<K, CompletableFuture<V>>>)LocalAsyncCache.AsMapView.this.delegate.entrySet()) {
/* 1063 */           V value = Async.getIfReady(entry.getValue());
/* 1064 */           if (value != null && o.equals(value) && LocalAsyncCache.AsMapView.this.remove(entry.getKey(), value)) {
/* 1065 */             return true;
/*      */           }
/*      */         } 
/* 1068 */         return false;
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean removeIf(Predicate<? super V> filter) {
/* 1073 */         Objects.requireNonNull(filter);
/* 1074 */         return LocalAsyncCache.AsMapView.this.delegate.values().removeIf(future -> {
/*      */               V value = Async.getIfReady(future);
/* 1076 */               return (value != null && filter.test(value));
/*      */             });
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean retainAll(Collection<?> collection) {
/* 1082 */         Objects.requireNonNull(collection);
/* 1083 */         boolean modified = false;
/* 1084 */         for (Map.Entry<K, CompletableFuture<V>> entry : (Iterable<Map.Entry<K, CompletableFuture<V>>>)LocalAsyncCache.AsMapView.this.delegate.entrySet()) {
/* 1085 */           V value = Async.getIfReady(entry.getValue());
/* 1086 */           if (value != null && !collection.contains(value) && LocalAsyncCache.AsMapView.this
/* 1087 */             .remove(entry.getKey(), value)) {
/* 1088 */             modified = true;
/*      */           }
/*      */         } 
/* 1091 */         return modified;
/*      */       }
/*      */ 
/*      */       
/*      */       public void forEach(Consumer<? super V> action) {
/* 1096 */         Objects.requireNonNull(action);
/* 1097 */         LocalAsyncCache.AsMapView.this.delegate.values().forEach(future -> {
/*      */               V value = Async.getIfReady(future);
/*      */               if (value != null) {
/*      */                 action.accept(value);
/*      */               }
/*      */             });
/*      */       }
/*      */ 
/*      */       
/*      */       public Iterator<V> iterator() {
/* 1107 */         return new Iterator<V>() {
/* 1108 */             Iterator<Map.Entry<K, V>> iterator = LocalAsyncCache.AsMapView.this.entrySet().iterator();
/*      */ 
/*      */             
/*      */             public boolean hasNext() {
/* 1112 */               return this.iterator.hasNext();
/*      */             }
/*      */ 
/*      */             
/*      */             public V next() {
/* 1117 */               return (V)((Map.Entry)this.iterator.next()).getValue();
/*      */             }
/*      */ 
/*      */             
/*      */             public void remove() {
/* 1122 */               this.iterator.remove();
/*      */             }
/*      */           };
/*      */       }
/*      */     }
/*      */     
/*      */     private final class EntrySet
/*      */       extends AbstractSet<Map.Entry<K, V>>
/*      */     {
/*      */       public boolean isEmpty() {
/* 1132 */         return LocalAsyncCache.AsMapView.this.isEmpty();
/*      */       }
/*      */ 
/*      */       
/*      */       public int size() {
/* 1137 */         return LocalAsyncCache.AsMapView.this.size();
/*      */       }
/*      */ 
/*      */       
/*      */       public void clear() {
/* 1142 */         LocalAsyncCache.AsMapView.this.clear();
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean contains(Object o) {
/* 1147 */         if (!(o instanceof Map.Entry)) {
/* 1148 */           return false;
/*      */         }
/* 1150 */         Map.Entry<?, ?> entry = (Map.Entry<?, ?>)o;
/* 1151 */         Object key = entry.getKey();
/* 1152 */         Object value = entry.getValue();
/* 1153 */         if (key == null || value == null) {
/* 1154 */           return false;
/*      */         }
/* 1156 */         V cachedValue = (V)LocalAsyncCache.AsMapView.this.get(key);
/* 1157 */         return (cachedValue != null && cachedValue.equals(value));
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean removeAll(Collection<?> collection) {
/* 1162 */         Objects.requireNonNull(collection);
/* 1163 */         boolean modified = false;
/* 1164 */         if (collection instanceof Set && collection.size() > size()) {
/* 1165 */           for (Map.Entry<K, V> entry : (Iterable<Map.Entry<K, V>>)this) {
/* 1166 */             if (collection.contains(entry)) {
/* 1167 */               modified |= remove(entry);
/*      */             }
/*      */           } 
/*      */         } else {
/* 1171 */           for (Object o : collection) {
/* 1172 */             modified |= remove(o);
/*      */           }
/*      */         } 
/* 1175 */         return modified;
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean remove(Object obj) {
/* 1180 */         if (!(obj instanceof Map.Entry)) {
/* 1181 */           return false;
/*      */         }
/* 1183 */         Map.Entry<?, ?> entry = (Map.Entry<?, ?>)obj;
/* 1184 */         Object key = entry.getKey();
/* 1185 */         return (key != null && LocalAsyncCache.AsMapView.this.remove(key, entry.getValue()));
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean removeIf(Predicate<? super Map.Entry<K, V>> filter) {
/* 1190 */         Objects.requireNonNull(filter);
/* 1191 */         boolean modified = false;
/* 1192 */         for (Map.Entry<K, V> entry : (Iterable<Map.Entry<K, V>>)this) {
/* 1193 */           if (filter.test(entry)) {
/* 1194 */             modified |= LocalAsyncCache.AsMapView.this.remove(entry.getKey(), entry.getValue());
/*      */           }
/*      */         } 
/* 1197 */         return modified;
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean retainAll(Collection<?> collection) {
/* 1202 */         Objects.requireNonNull(collection);
/* 1203 */         boolean modified = false;
/* 1204 */         for (Map.Entry<K, V> entry : (Iterable<Map.Entry<K, V>>)this) {
/* 1205 */           if (!collection.contains(entry) && remove(entry)) {
/* 1206 */             modified = true;
/*      */           }
/*      */         } 
/* 1209 */         return modified;
/*      */       }
/*      */ 
/*      */       
/*      */       public Iterator<Map.Entry<K, V>> iterator() {
/* 1214 */         return new LocalAsyncCache.AsMapView.EntryIterator();
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private final class EntryIterator
/*      */       implements Iterator<Map.Entry<K, V>>
/*      */     {
/* 1224 */       Iterator<Map.Entry<K, CompletableFuture<V>>> iterator = LocalAsyncCache.AsMapView.this.delegate.entrySet().iterator();
/*      */       Map.Entry<K, V> cursor;
/*      */       K removalKey;
/*      */       
/*      */       public boolean hasNext() {
/* 1229 */         while (this.cursor == null && this.iterator.hasNext()) {
/* 1230 */           Map.Entry<K, CompletableFuture<V>> entry = this.iterator.next();
/* 1231 */           V value = Async.getIfReady(entry.getValue());
/* 1232 */           if (value != null) {
/* 1233 */             this.cursor = new WriteThroughEntry<>(LocalAsyncCache.AsMapView.this, entry.getKey(), value);
/*      */           }
/*      */         } 
/* 1236 */         return (this.cursor != null);
/*      */       }
/*      */ 
/*      */       
/*      */       public Map.Entry<K, V> next() {
/* 1241 */         if (!hasNext()) {
/* 1242 */           throw new NoSuchElementException();
/*      */         }
/*      */         
/* 1245 */         K key = this.cursor.getKey();
/* 1246 */         Map.Entry<K, V> entry = this.cursor;
/* 1247 */         this.removalKey = key;
/* 1248 */         this.cursor = null;
/* 1249 */         return entry;
/*      */       }
/*      */       
/*      */       public void remove()
/*      */       {
/* 1254 */         Caffeine.requireState((this.removalKey != null));
/* 1255 */         LocalAsyncCache.AsMapView.this.delegate.remove(this.removalKey);
/* 1256 */         this.removalKey = null; } } } private final class Values extends AbstractCollection<V> { public boolean isEmpty() { return this.this$0.isEmpty(); } public int size() { return this.this$0.size(); } public void clear() { this.this$0.clear(); } public boolean contains(Object o) { return this.this$0.containsValue(o); } public boolean removeAll(Collection<?> collection) { Objects.requireNonNull(collection); boolean modified = false; for (Map.Entry<K, CompletableFuture<V>> entry : (Iterable<Map.Entry<K, CompletableFuture<V>>>)this.this$0.delegate.entrySet()) { V value = Async.getIfReady(entry.getValue()); if (value != null && collection.contains(value) && this.this$0.remove(entry.getKey(), value)) modified = true;  }  return modified; } public boolean remove(Object o) { if (o == null) return false;  for (Map.Entry<K, CompletableFuture<V>> entry : (Iterable<Map.Entry<K, CompletableFuture<V>>>)this.this$0.delegate.entrySet()) { V value = Async.getIfReady(entry.getValue()); if (value != null && o.equals(value) && this.this$0.remove(entry.getKey(), value)) return true;  }  return false; } public boolean removeIf(Predicate<? super V> filter) { Objects.requireNonNull(filter); return this.this$0.delegate.values().removeIf(future -> { V value = Async.getIfReady(future); return (value != null && filter.test(value)); }); } public boolean retainAll(Collection<?> collection) { Objects.requireNonNull(collection); boolean modified = false; for (Map.Entry<K, CompletableFuture<V>> entry : (Iterable<Map.Entry<K, CompletableFuture<V>>>)this.this$0.delegate.entrySet()) { V value = Async.getIfReady(entry.getValue()); if (value != null && !collection.contains(value) && this.this$0.remove(entry.getKey(), value)) modified = true;  }  return modified; } public void forEach(Consumer<? super V> action) { Objects.requireNonNull(action); this.this$0.delegate.values().forEach(future -> { V value = Async.getIfReady(future); if (value != null) action.accept(value);  }); } public Iterator<V> iterator() { return new Iterator<V>() { Iterator<Map.Entry<K, V>> iterator = this.this$1.this$0.entrySet().iterator(); public boolean hasNext() { return this.iterator.hasNext(); } public V next() { return (V)((Map.Entry)this.iterator.next()).getValue(); } public void remove() { this.iterator.remove(); } }; } } class null implements Iterator<V> { Iterator<Map.Entry<K, V>> iterator; null() { this.iterator = this.this$1.this$0.entrySet().iterator(); } public boolean hasNext() { return this.iterator.hasNext(); } public V next() { return (V)((Map.Entry)this.iterator.next()).getValue(); } public void remove() { this.iterator.remove(); } } private final class EntrySet extends AbstractSet<Map.Entry<K, V>> { public boolean isEmpty() { return this.this$0.isEmpty(); } public int size() { return this.this$0.size(); } public void clear() { this.this$0.clear(); } public boolean contains(Object o) { if (!(o instanceof Map.Entry)) return false;  Map.Entry<?, ?> entry = (Map.Entry<?, ?>)o; Object key = entry.getKey(); Object value = entry.getValue(); if (key == null || value == null) return false;  V cachedValue = (V)this.this$0.get(key); return (cachedValue != null && cachedValue.equals(value)); } public boolean removeAll(Collection<?> collection) { Objects.requireNonNull(collection); boolean modified = false; if (collection instanceof Set && collection.size() > size()) { for (Map.Entry<K, V> entry : (Iterable<Map.Entry<K, V>>)this) { if (collection.contains(entry)) modified |= remove(entry);  }  } else { for (Object o : collection) modified |= remove(o);  }  return modified; } public boolean remove(Object obj) { if (!(obj instanceof Map.Entry)) return false;  Map.Entry<?, ?> entry = (Map.Entry<?, ?>)obj; Object key = entry.getKey(); return (key != null && this.this$0.remove(key, entry.getValue())); } public boolean removeIf(Predicate<? super Map.Entry<K, V>> filter) { Objects.requireNonNull(filter); boolean modified = false; for (Map.Entry<K, V> entry : (Iterable<Map.Entry<K, V>>)this) { if (filter.test(entry)) modified |= this.this$0.remove(entry.getKey(), entry.getValue());  }  return modified; } public boolean retainAll(Collection<?> collection) { Objects.requireNonNull(collection); boolean modified = false; for (Map.Entry<K, V> entry : (Iterable<Map.Entry<K, V>>)this) { if (!collection.contains(entry) && remove(entry)) modified = true;  }  return modified; } public Iterator<Map.Entry<K, V>> iterator() { return new LocalAsyncCache.AsMapView.EntryIterator(); } } private final class EntryIterator implements Iterator<Map.Entry<K, V>> { public void remove() { Caffeine.requireState((this.removalKey != null)); this.this$0.delegate.remove(this.removalKey); this.removalKey = null; }
/*      */ 
/*      */     
/*      */     Iterator<Map.Entry<K, CompletableFuture<V>>> iterator;
/*      */     Map.Entry<K, V> cursor;
/*      */     K removalKey;
/*      */     
/*      */     EntryIterator() {
/*      */       this.iterator = ((LocalAsyncCache.AsMapView)LocalAsyncCache.this).delegate.entrySet().iterator();
/*      */     }
/*      */     
/*      */     public boolean hasNext() {
/*      */       while (this.cursor == null && this.iterator.hasNext()) {
/*      */         Map.Entry<K, CompletableFuture<V>> entry = this.iterator.next();
/*      */         V value = Async.getIfReady(entry.getValue());
/*      */         if (value != null)
/*      */           this.cursor = new WriteThroughEntry<>(this.this$0, entry.getKey(), value); 
/*      */       } 
/*      */       return (this.cursor != null);
/*      */     }
/*      */     
/*      */     public Map.Entry<K, V> next() {
/*      */       if (!hasNext())
/*      */         throw new NoSuchElementException(); 
/*      */       K key = this.cursor.getKey();
/*      */       Map.Entry<K, V> entry = this.cursor;
/*      */       this.removalKey = key;
/*      */       this.cursor = null;
/*      */       return entry;
/*      */     } }
/*      */ 
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\LocalAsyncCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */