/*      */ package com.github.benmanes.caffeine.cache;
/*      */ 
/*      */ import com.github.benmanes.caffeine.cache.stats.StatsCounter;
/*      */ import java.io.InvalidObjectException;
/*      */ import java.io.ObjectInputStream;
/*      */ import java.io.Serializable;
/*      */ import java.lang.invoke.MethodHandles;
/*      */ import java.lang.invoke.VarHandle;
/*      */ import java.util.AbstractCollection;
/*      */ import java.util.AbstractSet;
/*      */ import java.util.Collection;
/*      */ import java.util.Collections;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.Spliterator;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.concurrent.ConcurrentHashMap;
/*      */ import java.util.concurrent.ConcurrentMap;
/*      */ import java.util.concurrent.Executor;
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
/*      */ final class UnboundedLocalCache<K, V>
/*      */   implements LocalCache<K, V>
/*      */ {
/*   63 */   static final System.Logger logger = System.getLogger(UnboundedLocalCache.class.getName());
/*      */   
/*      */   static final VarHandle REFRESHES;
/*      */   
/*      */   final RemovalListener<K, V> removalListener;
/*      */   final ConcurrentHashMap<K, V> data;
/*      */   final StatsCounter statsCounter;
/*      */   final boolean isRecordingStats;
/*      */   final Executor executor;
/*      */   final boolean isAsync;
/*      */   final Ticker ticker;
/*      */   Set<K> keySet;
/*      */   Collection<V> values;
/*      */   Set<Map.Entry<K, V>> entrySet;
/*      */   volatile ConcurrentMap<Object, CompletableFuture<?>> refreshes;
/*      */   
/*      */   UnboundedLocalCache(Caffeine<? super K, ? super V> builder, boolean isAsync) {
/*   80 */     this.data = new ConcurrentHashMap<>(builder.getInitialCapacity());
/*   81 */     this.statsCounter = builder.getStatsCounterSupplier().get();
/*   82 */     this.removalListener = builder.getRemovalListener(isAsync);
/*   83 */     this.isRecordingStats = builder.isRecordingStats();
/*   84 */     this.executor = builder.getExecutor();
/*   85 */     this.ticker = builder.getTicker();
/*   86 */     this.isAsync = isAsync;
/*      */   }
/*      */ 
/*      */   
/*      */   static {
/*      */     try {
/*   92 */       REFRESHES = MethodHandles.lookup().findVarHandle(UnboundedLocalCache.class, "refreshes", ConcurrentMap.class);
/*   93 */     } catch (ReflectiveOperationException e) {
/*   94 */       throw new ExceptionInInitializerError(e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isAsync() {
/*  100 */     return this.isAsync;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Expiry<K, V> expiry() {
/*  106 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Object referenceKey(K key) {
/*  111 */     return key;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public V getIfPresent(Object key, boolean recordStats) {
/*  118 */     V value = this.data.get(key);
/*      */     
/*  120 */     if (recordStats) {
/*  121 */       if (value == null) {
/*  122 */         this.statsCounter.recordMisses(1);
/*      */       } else {
/*  124 */         this.statsCounter.recordHits(1);
/*      */       } 
/*      */     }
/*  127 */     return value;
/*      */   }
/*      */ 
/*      */   
/*      */   public V getIfPresentQuietly(Object key) {
/*  132 */     return this.data.get(key);
/*      */   }
/*      */ 
/*      */   
/*      */   public long estimatedSize() {
/*  137 */     return this.data.mappingCount();
/*      */   }
/*      */ 
/*      */   
/*      */   public Map<K, V> getAllPresent(Iterable<? extends K> keys) {
/*  142 */     LinkedHashMap<Object, Object> result = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(keys));
/*  143 */     for (K key : keys) {
/*  144 */       result.put(key, null);
/*      */     }
/*      */     
/*  147 */     int uniqueKeys = result.size();
/*  148 */     for (Iterator<Map.Entry<Object, Object>> iter = result.entrySet().iterator(); iter.hasNext(); ) {
/*  149 */       Map.Entry<Object, Object> entry = iter.next();
/*  150 */       Object value = this.data.get(entry.getKey());
/*  151 */       if (value == null) {
/*  152 */         iter.remove(); continue;
/*      */       } 
/*  154 */       entry.setValue(value);
/*      */     } 
/*      */     
/*  157 */     this.statsCounter.recordHits(result.size());
/*  158 */     this.statsCounter.recordMisses(uniqueKeys - result.size());
/*      */ 
/*      */     
/*  161 */     LinkedHashMap<Object, Object> linkedHashMap1 = result;
/*  162 */     return Collections.unmodifiableMap((Map)linkedHashMap1);
/*      */   }
/*      */ 
/*      */   
/*      */   public void cleanUp() {}
/*      */ 
/*      */   
/*      */   public StatsCounter statsCounter() {
/*  170 */     return this.statsCounter;
/*      */   }
/*      */   
/*      */   private boolean hasRemovalListener() {
/*  174 */     return (this.removalListener != null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void notifyRemoval(K key, V value, RemovalCause cause) {
/*  180 */     if (!hasRemovalListener()) {
/*      */       return;
/*      */     }
/*  183 */     Runnable task = () -> {
/*      */         try {
/*      */           this.removalListener.onRemoval((K)key, (V)value, cause);
/*  186 */         } catch (Throwable t) {
/*      */           logger.log(System.Logger.Level.WARNING, "Exception thrown by removal listener", t);
/*      */         } 
/*      */       };
/*      */     try {
/*  191 */       this.executor.execute(task);
/*  192 */     } catch (Throwable t) {
/*  193 */       logger.log(System.Logger.Level.ERROR, "Exception thrown when submitting removal listener", t);
/*  194 */       task.run();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isRecordingStats() {
/*  200 */     return this.isRecordingStats;
/*      */   }
/*      */ 
/*      */   
/*      */   public Executor executor() {
/*  205 */     return this.executor;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ConcurrentMap<Object, CompletableFuture<?>> refreshes() {
/*  211 */     ConcurrentMap<Object, CompletableFuture<?>> pending = this.refreshes;
/*  212 */     if (pending == null) {
/*  213 */       pending = new ConcurrentHashMap<>();
/*  214 */       if (!REFRESHES.compareAndSet(this, null, pending)) {
/*  215 */         pending = this.refreshes;
/*      */       }
/*      */     } 
/*  218 */     return pending;
/*      */   }
/*      */ 
/*      */   
/*      */   void discardRefresh(Object keyReference) {
/*  223 */     ConcurrentMap<Object, CompletableFuture<?>> pending = this.refreshes;
/*  224 */     if (pending != null) {
/*  225 */       pending.remove(keyReference);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public Ticker statsTicker() {
/*  231 */     return this.ticker;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void forEach(BiConsumer<? super K, ? super V> action) {
/*  238 */     this.data.forEach(action);
/*      */   }
/*      */ 
/*      */   
/*      */   public void replaceAll(BiFunction<? super K, ? super V, ? extends V> function) {
/*  243 */     Objects.requireNonNull(function);
/*      */ 
/*      */ 
/*      */     
/*  247 */     K[] notificationKey = (K[])new Object[1];
/*      */     
/*  249 */     V[] notificationValue = (V[])new Object[1];
/*  250 */     this.data.replaceAll((key, value) -> {
/*      */           if (notificationKey[0] != null) {
/*      */             notifyRemoval((K)notificationKey[0], (V)notificationValue[0], RemovalCause.REPLACED);
/*      */             
/*      */             notificationValue[0] = null;
/*      */             
/*      */             notificationKey[0] = null;
/*      */           } 
/*      */           V newValue = Objects.requireNonNull(function.apply(key, value));
/*      */           if (newValue != value) {
/*      */             notificationKey[0] = key;
/*      */             notificationValue[0] = value;
/*      */           } 
/*      */           return (BiFunction)newValue;
/*      */         });
/*  265 */     if (notificationKey[0] != null) {
/*  266 */       notifyRemoval(notificationKey[0], notificationValue[0], RemovalCause.REPLACED);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction, boolean recordStats, boolean recordLoad) {
/*  273 */     Objects.requireNonNull(mappingFunction);
/*      */ 
/*      */     
/*  276 */     V value = this.data.get(key);
/*  277 */     if (value != null) {
/*  278 */       if (recordStats) {
/*  279 */         this.statsCounter.recordHits(1);
/*      */       }
/*  281 */       return value;
/*      */     } 
/*      */     
/*  284 */     boolean[] missed = new boolean[1];
/*  285 */     value = this.data.computeIfAbsent(key, k -> {
/*      */           missed[0] = true;
/*      */ 
/*      */           
/*      */           return recordStats ? statsAware(mappingFunction, recordLoad).apply(key) : mappingFunction.apply(key);
/*      */         });
/*      */     
/*  292 */     if (!missed[0] && recordStats) {
/*  293 */       this.statsCounter.recordHits(1);
/*      */     }
/*  295 */     return value;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
/*  301 */     Objects.requireNonNull(remappingFunction);
/*      */ 
/*      */     
/*  304 */     if (!this.data.containsKey(key)) {
/*  305 */       return null;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  310 */     V[] oldValue = (V[])new Object[1];
/*  311 */     boolean[] replaced = new boolean[1];
/*  312 */     V nv = this.data.computeIfPresent(key, (k, value) -> {
/*      */           BiFunction<? super K, ? super V, ? extends V> function = statsAware(remappingFunction, true, true);
/*      */           
/*      */           V newValue = function.apply((K)k, (V)value);
/*      */           
/*      */           replaced[0] = (newValue != null);
/*      */           
/*      */           if (newValue != value) {
/*      */             oldValue[0] = value;
/*      */           }
/*      */           discardRefresh(k);
/*      */           return (BiFunction)newValue;
/*      */         });
/*  325 */     if (replaced[0]) {
/*  326 */       notifyOnReplace(key, oldValue[0], nv);
/*  327 */     } else if (oldValue[0] != null) {
/*  328 */       notifyRemoval(key, oldValue[0], RemovalCause.EXPLICIT);
/*      */     } 
/*  330 */     return nv;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction, Expiry<? super K, ? super V> expiry, boolean recordLoad, boolean recordLoadFailure) {
/*  337 */     Objects.requireNonNull(remappingFunction);
/*  338 */     return remap(key, statsAware(remappingFunction, recordLoad, recordLoadFailure));
/*      */   }
/*      */ 
/*      */   
/*      */   public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
/*  343 */     Objects.requireNonNull(remappingFunction);
/*  344 */     Objects.requireNonNull(value);
/*      */     
/*  346 */     return remap(key, (k, oldValue) -> (oldValue == null) ? value : statsAware(remappingFunction).apply(oldValue, value));
/*      */   }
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
/*      */   V remap(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
/*  360 */     V[] oldValue = (V[])new Object[1];
/*  361 */     boolean[] replaced = new boolean[1];
/*  362 */     V nv = this.data.compute(key, (k, value) -> {
/*      */           V newValue = remappingFunction.apply(k, value);
/*      */           
/*      */           if (value == null && newValue == null) {
/*      */             return null;
/*      */           }
/*      */           
/*      */           replaced[0] = (newValue != null);
/*      */           if (value != null && newValue != value) {
/*      */             oldValue[0] = value;
/*      */           }
/*      */           discardRefresh(k);
/*      */           return (BiFunction)newValue;
/*      */         });
/*  376 */     if (replaced[0]) {
/*  377 */       notifyOnReplace(key, oldValue[0], nv);
/*  378 */     } else if (oldValue[0] != null) {
/*  379 */       notifyRemoval(key, oldValue[0], RemovalCause.EXPLICIT);
/*      */     } 
/*  381 */     return nv;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isEmpty() {
/*  388 */     return this.data.isEmpty();
/*      */   }
/*      */ 
/*      */   
/*      */   public int size() {
/*  393 */     return this.data.size();
/*      */   }
/*      */ 
/*      */   
/*      */   public void clear() {
/*  398 */     if (!hasRemovalListener() && (this.refreshes == null || this.refreshes.isEmpty())) {
/*  399 */       this.data.clear();
/*      */       return;
/*      */     } 
/*  402 */     for (K key : this.data.keySet()) {
/*  403 */       remove(key);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean containsKey(Object key) {
/*  409 */     return this.data.containsKey(key);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean containsValue(Object value) {
/*  414 */     return this.data.containsValue(value);
/*      */   }
/*      */ 
/*      */   
/*      */   public V get(Object key) {
/*  419 */     return getIfPresent(key, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public V put(K key, V value) {
/*  424 */     V oldValue = this.data.put(key, value);
/*  425 */     notifyOnReplace(key, oldValue, value);
/*  426 */     return oldValue;
/*      */   }
/*      */ 
/*      */   
/*      */   public V putIfAbsent(K key, V value) {
/*  431 */     return this.data.putIfAbsent(key, value);
/*      */   }
/*      */ 
/*      */   
/*      */   public void putAll(Map<? extends K, ? extends V> map) {
/*  436 */     if (hasRemovalListener()) {
/*  437 */       map.forEach(this::put);
/*      */     } else {
/*  439 */       this.data.putAll(map);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public V remove(Object key) {
/*  446 */     K castKey = (K)key;
/*      */     
/*  448 */     V[] oldValue = (V[])new Object[1];
/*  449 */     this.data.computeIfPresent(castKey, (k, v) -> {
/*      */           discardRefresh(k);
/*      */           
/*      */           oldValue[0] = v;
/*      */           return null;
/*      */         });
/*  455 */     if (oldValue[0] != null) {
/*  456 */       notifyRemoval(castKey, oldValue[0], RemovalCause.EXPLICIT);
/*      */     }
/*      */     
/*  459 */     return oldValue[0];
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean remove(Object key, Object value) {
/*  464 */     if (value == null) {
/*  465 */       Objects.requireNonNull(key);
/*  466 */       return false;
/*      */     } 
/*      */ 
/*      */     
/*  470 */     K castKey = (K)key;
/*      */     
/*  472 */     V[] oldValue = (V[])new Object[1];
/*      */     
/*  474 */     this.data.computeIfPresent(castKey, (k, v) -> {
/*      */           if (v.equals(value)) {
/*      */             discardRefresh(k);
/*      */             
/*      */             oldValue[0] = v;
/*      */             return null;
/*      */           } 
/*      */           return v;
/*      */         });
/*  483 */     if (oldValue[0] != null) {
/*  484 */       notifyRemoval(castKey, oldValue[0], RemovalCause.EXPLICIT);
/*  485 */       return true;
/*      */     } 
/*  487 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public V replace(K key, V value) {
/*  492 */     Objects.requireNonNull(value);
/*      */ 
/*      */     
/*  495 */     V[] oldValue = (V[])new Object[1];
/*  496 */     this.data.computeIfPresent(key, (k, v) -> {
/*      */           discardRefresh(k);
/*      */           
/*      */           oldValue[0] = v;
/*      */           return value;
/*      */         });
/*  502 */     if (oldValue[0] != null && oldValue[0] != value) {
/*  503 */       notifyRemoval(key, oldValue[0], RemovalCause.REPLACED);
/*      */     }
/*  505 */     return oldValue[0];
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean replace(K key, V oldValue, V newValue) {
/*  510 */     return replace(key, oldValue, newValue, true);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean replace(K key, V oldValue, V newValue, boolean shouldDiscardRefresh) {
/*  515 */     Objects.requireNonNull(oldValue);
/*  516 */     Objects.requireNonNull(newValue);
/*      */ 
/*      */     
/*  519 */     V[] prev = (V[])new Object[1];
/*  520 */     this.data.computeIfPresent(key, (k, v) -> {
/*      */           if (v.equals(oldValue)) {
/*      */             if (shouldDiscardRefresh) {
/*      */               discardRefresh(k);
/*      */             }
/*      */             
/*      */             prev[0] = v;
/*      */             return newValue;
/*      */           } 
/*      */           return v;
/*      */         });
/*  531 */     boolean replaced = (prev[0] != null);
/*  532 */     if (replaced && prev[0] != newValue) {
/*  533 */       notifyRemoval(key, prev[0], RemovalCause.REPLACED);
/*      */     }
/*  535 */     return replaced;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean equals(Object o) {
/*  540 */     return (o == this || this.data.equals(o));
/*      */   }
/*      */ 
/*      */   
/*      */   public int hashCode() {
/*  545 */     return this.data.hashCode();
/*      */   }
/*      */ 
/*      */   
/*      */   public String toString() {
/*  550 */     StringBuilder result = (new StringBuilder()).append('{');
/*  551 */     this.data.forEach((key, value) -> {
/*      */           if (result.length() != 1) {
/*      */             result.append(',').append(' ');
/*      */           }
/*      */           result.append((key == this) ? "(this Map)" : key);
/*      */           result.append('=');
/*      */           result.append((value == this) ? "(this Map)" : value);
/*      */         });
/*  559 */     return result.append('}').toString();
/*      */   }
/*      */ 
/*      */   
/*      */   public Set<K> keySet() {
/*  564 */     Set<K> ks = this.keySet;
/*  565 */     return (ks == null) ? (this.keySet = new KeySetView<>(this)) : ks;
/*      */   }
/*      */ 
/*      */   
/*      */   public Collection<V> values() {
/*  570 */     Collection<V> vs = this.values;
/*  571 */     return (vs == null) ? (this.values = new ValuesView<>(this)) : vs;
/*      */   }
/*      */ 
/*      */   
/*      */   public Set<Map.Entry<K, V>> entrySet() {
/*  576 */     Set<Map.Entry<K, V>> es = this.entrySet;
/*  577 */     return (es == null) ? (this.entrySet = new EntrySetView<>(this)) : es;
/*      */   }
/*      */   
/*      */   static final class KeySetView<K>
/*      */     extends AbstractSet<K> {
/*      */     final UnboundedLocalCache<K, ?> cache;
/*      */     
/*      */     KeySetView(UnboundedLocalCache<K, ?> cache) {
/*  585 */       this.cache = Objects.<UnboundedLocalCache<K, ?>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isEmpty() {
/*  590 */       return this.cache.isEmpty();
/*      */     }
/*      */ 
/*      */     
/*      */     public int size() {
/*  595 */       return this.cache.size();
/*      */     }
/*      */ 
/*      */     
/*      */     public void clear() {
/*  600 */       this.cache.clear();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(Object o) {
/*  605 */       return this.cache.containsKey(o);
/*      */     }
/*      */     
/*      */     public boolean removeAll(Collection<?> collection) {
/*      */       int i;
/*  610 */       Objects.requireNonNull(collection);
/*  611 */       boolean modified = false;
/*  612 */       if (collection instanceof Set && collection.size() > size()) {
/*  613 */         for (K key : this) {
/*  614 */           if (collection.contains(key)) {
/*  615 */             modified |= remove(key);
/*      */           }
/*      */         } 
/*      */       } else {
/*  619 */         for (Object o : collection) {
/*  620 */           i = modified | ((o != null && remove(o)) ? 1 : 0);
/*      */         }
/*      */       } 
/*  623 */       return i;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean remove(Object o) {
/*  628 */       return (this.cache.remove(o) != null);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean removeIf(Predicate<? super K> filter) {
/*  633 */       Objects.requireNonNull(filter);
/*  634 */       boolean modified = false;
/*  635 */       for (K key : this) {
/*  636 */         if (filter.test(key) && remove(key)) {
/*  637 */           modified = true;
/*      */         }
/*      */       } 
/*  640 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean retainAll(Collection<?> collection) {
/*  645 */       Objects.requireNonNull(collection);
/*  646 */       boolean modified = false;
/*  647 */       for (K key : this) {
/*  648 */         if (!collection.contains(key) && remove(key)) {
/*  649 */           modified = true;
/*      */         }
/*      */       } 
/*  652 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public void forEach(Consumer<? super K> action) {
/*  657 */       this.cache.data.keySet().forEach(action);
/*      */     }
/*      */ 
/*      */     
/*      */     public Iterator<K> iterator() {
/*  662 */       return new UnboundedLocalCache.KeyIterator<>(this.cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<K> spliterator() {
/*  667 */       return this.cache.data.keySet().spliterator();
/*      */     }
/*      */   }
/*      */   
/*      */   static final class KeyIterator<K>
/*      */     implements Iterator<K> {
/*      */     final UnboundedLocalCache<K, ?> cache;
/*      */     final Iterator<K> iterator;
/*      */     K current;
/*      */     
/*      */     KeyIterator(UnboundedLocalCache<K, ?> cache) {
/*  678 */       this.iterator = cache.data.keySet().iterator();
/*  679 */       this.cache = cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean hasNext() {
/*  684 */       return this.iterator.hasNext();
/*      */     }
/*      */ 
/*      */     
/*      */     public K next() {
/*  689 */       this.current = this.iterator.next();
/*  690 */       return this.current;
/*      */     }
/*      */ 
/*      */     
/*      */     public void remove() {
/*  695 */       if (this.current == null) {
/*  696 */         throw new IllegalStateException();
/*      */       }
/*  698 */       this.cache.remove(this.current);
/*  699 */       this.current = null;
/*      */     }
/*      */   }
/*      */   
/*      */   static final class ValuesView<K, V>
/*      */     extends AbstractCollection<V> {
/*      */     final UnboundedLocalCache<K, V> cache;
/*      */     
/*      */     ValuesView(UnboundedLocalCache<K, V> cache) {
/*  708 */       this.cache = Objects.<UnboundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isEmpty() {
/*  713 */       return this.cache.isEmpty();
/*      */     }
/*      */ 
/*      */     
/*      */     public int size() {
/*  718 */       return this.cache.size();
/*      */     }
/*      */ 
/*      */     
/*      */     public void clear() {
/*  723 */       this.cache.clear();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(Object o) {
/*  728 */       return this.cache.containsValue(o);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean removeAll(Collection<?> collection) {
/*  733 */       Objects.requireNonNull(collection);
/*  734 */       boolean modified = false;
/*  735 */       for (Map.Entry<K, V> entry : this.cache.data.entrySet()) {
/*  736 */         if (collection.contains(entry.getValue()) && this.cache
/*  737 */           .remove(entry.getKey(), entry.getValue())) {
/*  738 */           modified = true;
/*      */         }
/*      */       } 
/*  741 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean remove(Object o) {
/*  746 */       if (o == null) {
/*  747 */         return false;
/*      */       }
/*  749 */       for (Map.Entry<K, V> entry : this.cache.data.entrySet()) {
/*  750 */         if (o.equals(entry.getValue()) && this.cache.remove(entry.getKey(), entry.getValue())) {
/*  751 */           return true;
/*      */         }
/*      */       } 
/*  754 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean removeIf(Predicate<? super V> filter) {
/*  759 */       Objects.requireNonNull(filter);
/*  760 */       boolean removed = false;
/*  761 */       for (Map.Entry<K, V> entry : this.cache.data.entrySet()) {
/*  762 */         if (filter.test(entry.getValue())) {
/*  763 */           removed |= this.cache.remove(entry.getKey(), entry.getValue());
/*      */         }
/*      */       } 
/*  766 */       return removed;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean retainAll(Collection<?> collection) {
/*  771 */       Objects.requireNonNull(collection);
/*  772 */       boolean modified = false;
/*  773 */       for (Map.Entry<K, V> entry : this.cache.data.entrySet()) {
/*  774 */         if (!collection.contains(entry.getValue()) && this.cache
/*  775 */           .remove(entry.getKey(), entry.getValue())) {
/*  776 */           modified = true;
/*      */         }
/*      */       } 
/*  779 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public void forEach(Consumer<? super V> action) {
/*  784 */       this.cache.data.values().forEach(action);
/*      */     }
/*      */ 
/*      */     
/*      */     public Iterator<V> iterator() {
/*  789 */       return new UnboundedLocalCache.ValuesIterator<>(this.cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<V> spliterator() {
/*  794 */       return this.cache.data.values().spliterator();
/*      */     }
/*      */   }
/*      */   
/*      */   static final class ValuesIterator<K, V>
/*      */     implements Iterator<V> {
/*      */     final UnboundedLocalCache<K, V> cache;
/*      */     final Iterator<Map.Entry<K, V>> iterator;
/*      */     Map.Entry<K, V> entry;
/*      */     
/*      */     ValuesIterator(UnboundedLocalCache<K, V> cache) {
/*  805 */       this.iterator = cache.data.entrySet().iterator();
/*  806 */       this.cache = cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean hasNext() {
/*  811 */       return this.iterator.hasNext();
/*      */     }
/*      */ 
/*      */     
/*      */     public V next() {
/*  816 */       this.entry = this.iterator.next();
/*  817 */       return this.entry.getValue();
/*      */     }
/*      */ 
/*      */     
/*      */     public void remove() {
/*  822 */       if (this.entry == null) {
/*  823 */         throw new IllegalStateException();
/*      */       }
/*  825 */       this.cache.remove(this.entry.getKey());
/*  826 */       this.entry = null;
/*      */     }
/*      */   }
/*      */   
/*      */   static final class EntrySetView<K, V>
/*      */     extends AbstractSet<Map.Entry<K, V>> {
/*      */     final UnboundedLocalCache<K, V> cache;
/*      */     
/*      */     EntrySetView(UnboundedLocalCache<K, V> cache) {
/*  835 */       this.cache = Objects.<UnboundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isEmpty() {
/*  840 */       return this.cache.isEmpty();
/*      */     }
/*      */ 
/*      */     
/*      */     public int size() {
/*  845 */       return this.cache.size();
/*      */     }
/*      */ 
/*      */     
/*      */     public void clear() {
/*  850 */       this.cache.clear();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(Object o) {
/*  855 */       if (!(o instanceof Map.Entry)) {
/*  856 */         return false;
/*      */       }
/*  858 */       Map.Entry<?, ?> entry = (Map.Entry<?, ?>)o;
/*  859 */       Object key = entry.getKey();
/*  860 */       Object value = entry.getValue();
/*  861 */       if (key == null || value == null) {
/*  862 */         return false;
/*      */       }
/*  864 */       V cachedValue = this.cache.get(key);
/*  865 */       return (cachedValue != null && cachedValue.equals(value));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean removeAll(Collection<?> collection) {
/*  870 */       Objects.requireNonNull(collection);
/*  871 */       boolean modified = false;
/*  872 */       if (collection instanceof Set && collection.size() > size()) {
/*  873 */         for (Map.Entry<K, V> entry : this) {
/*  874 */           if (collection.contains(entry)) {
/*  875 */             modified |= remove(entry);
/*      */           }
/*      */         } 
/*      */       } else {
/*  879 */         for (Object o : collection) {
/*  880 */           modified |= remove(o);
/*      */         }
/*      */       } 
/*  883 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean remove(Object o) {
/*  888 */       if (!(o instanceof Map.Entry)) {
/*  889 */         return false;
/*      */       }
/*  891 */       Map.Entry<?, ?> entry = (Map.Entry<?, ?>)o;
/*  892 */       Object key = entry.getKey();
/*  893 */       return (key != null && this.cache.remove(key, entry.getValue()));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean removeIf(Predicate<? super Map.Entry<K, V>> filter) {
/*  898 */       Objects.requireNonNull(filter);
/*  899 */       boolean removed = false;
/*  900 */       for (Map.Entry<K, V> entry : this.cache.data.entrySet()) {
/*  901 */         if (filter.test(entry)) {
/*  902 */           removed |= this.cache.remove(entry.getKey(), entry.getValue());
/*      */         }
/*      */       } 
/*  905 */       return removed;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean retainAll(Collection<?> collection) {
/*  910 */       Objects.requireNonNull(collection);
/*  911 */       boolean modified = false;
/*  912 */       for (Map.Entry<K, V> entry : this) {
/*  913 */         if (!collection.contains(entry) && remove(entry)) {
/*  914 */           modified = true;
/*      */         }
/*      */       } 
/*  917 */       return modified;
/*      */     }
/*      */ 
/*      */     
/*      */     public Iterator<Map.Entry<K, V>> iterator() {
/*  922 */       return new UnboundedLocalCache.EntryIterator<>(this.cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public Spliterator<Map.Entry<K, V>> spliterator() {
/*  927 */       return new UnboundedLocalCache.EntrySpliterator<>(this.cache);
/*      */     }
/*      */   }
/*      */   
/*      */   static final class EntryIterator<K, V>
/*      */     implements Iterator<Map.Entry<K, V>> {
/*      */     final UnboundedLocalCache<K, V> cache;
/*      */     final Iterator<Map.Entry<K, V>> iterator;
/*      */     Map.Entry<K, V> entry;
/*      */     
/*      */     EntryIterator(UnboundedLocalCache<K, V> cache) {
/*  938 */       this.iterator = cache.data.entrySet().iterator();
/*  939 */       this.cache = cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean hasNext() {
/*  944 */       return this.iterator.hasNext();
/*      */     }
/*      */ 
/*      */     
/*      */     public Map.Entry<K, V> next() {
/*  949 */       this.entry = this.iterator.next();
/*  950 */       return new WriteThroughEntry<>(this.cache, this.entry.getKey(), this.entry.getValue());
/*      */     }
/*      */ 
/*      */     
/*      */     public void remove() {
/*  955 */       if (this.entry == null) {
/*  956 */         throw new IllegalStateException();
/*      */       }
/*  958 */       this.cache.remove(this.entry.getKey());
/*  959 */       this.entry = null;
/*      */     }
/*      */   }
/*      */   
/*      */   static final class EntrySpliterator<K, V>
/*      */     implements Spliterator<Map.Entry<K, V>> {
/*      */     final Spliterator<Map.Entry<K, V>> spliterator;
/*      */     final UnboundedLocalCache<K, V> cache;
/*      */     
/*      */     EntrySpliterator(UnboundedLocalCache<K, V> cache) {
/*  969 */       this(cache, cache.data.entrySet().spliterator());
/*      */     }
/*      */     
/*      */     EntrySpliterator(UnboundedLocalCache<K, V> cache, Spliterator<Map.Entry<K, V>> spliterator) {
/*  973 */       this.spliterator = Objects.<Spliterator<Map.Entry<K, V>>>requireNonNull(spliterator);
/*  974 */       this.cache = Objects.<UnboundedLocalCache<K, V>>requireNonNull(cache);
/*      */     }
/*      */ 
/*      */     
/*      */     public void forEachRemaining(Consumer<? super Map.Entry<K, V>> action) {
/*  979 */       Objects.requireNonNull(action);
/*  980 */       this.spliterator.forEachRemaining(entry -> {
/*      */             WriteThroughEntry<K, V> e = new WriteThroughEntry<>(this.cache, (K)entry.getKey(), (V)entry.getValue());
/*      */             action.accept(e);
/*      */           });
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean tryAdvance(Consumer<? super Map.Entry<K, V>> action) {
/*  988 */       Objects.requireNonNull(action);
/*  989 */       return this.spliterator.tryAdvance(entry -> {
/*      */             WriteThroughEntry<K, V> e = new WriteThroughEntry<>(this.cache, (K)entry.getKey(), (V)entry.getValue());
/*      */             action.accept(e);
/*      */           });
/*      */     }
/*      */ 
/*      */     
/*      */     public EntrySpliterator<K, V> trySplit() {
/*  997 */       Spliterator<Map.Entry<K, V>> split = this.spliterator.trySplit();
/*  998 */       return (split == null) ? null : new EntrySpliterator(this.cache, split);
/*      */     }
/*      */ 
/*      */     
/*      */     public long estimateSize() {
/* 1003 */       return this.spliterator.estimateSize();
/*      */     }
/*      */ 
/*      */     
/*      */     public int characteristics() {
/* 1008 */       return this.spliterator.characteristics();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static class UnboundedLocalManualCache<K, V>
/*      */     implements LocalManualCache<K, V>, Serializable
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     final UnboundedLocalCache<K, V> cache;
/*      */     Policy<K, V> policy;
/*      */     
/*      */     UnboundedLocalManualCache(Caffeine<K, V> builder) {
/* 1021 */       this.cache = new UnboundedLocalCache<>(builder, false);
/*      */     }
/*      */ 
/*      */     
/*      */     public UnboundedLocalCache<K, V> cache() {
/* 1026 */       return this.cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public Policy<K, V> policy() {
/* 1031 */       return (this.policy == null) ? (
/* 1032 */         this.policy = new UnboundedLocalCache.UnboundedPolicy<>(this.cache, Function.identity())) : 
/* 1033 */         this.policy;
/*      */     }
/*      */ 
/*      */     
/*      */     private void readObject(ObjectInputStream stream) throws InvalidObjectException {
/* 1038 */       throw new InvalidObjectException("Proxy required");
/*      */     }
/*      */     
/*      */     Object writeReplace() {
/* 1042 */       SerializationProxy<K, V> proxy = new SerializationProxy<>();
/* 1043 */       proxy.isRecordingStats = this.cache.isRecordingStats;
/* 1044 */       proxy.removalListener = this.cache.removalListener;
/* 1045 */       proxy.ticker = this.cache.ticker;
/* 1046 */       return proxy;
/*      */     }
/*      */   }
/*      */   
/*      */   static final class UnboundedPolicy<K, V>
/*      */     implements Policy<K, V> {
/*      */     final UnboundedLocalCache<K, V> cache;
/*      */     final Function<V, V> transformer;
/*      */     
/*      */     UnboundedPolicy(UnboundedLocalCache<K, V> cache, Function<V, V> transformer) {
/* 1056 */       this.transformer = transformer;
/* 1057 */       this.cache = cache;
/*      */     }
/*      */     public boolean isRecordingStats() {
/* 1060 */       return this.cache.isRecordingStats;
/*      */     }
/*      */     public V getIfPresentQuietly(K key) {
/* 1063 */       return this.transformer.apply(this.cache.data.get(key));
/*      */     }
/*      */     public Policy.CacheEntry<K, V> getEntryIfPresentQuietly(K key) {
/* 1066 */       V value = this.transformer.apply(this.cache.data.get(key));
/* 1067 */       return (value == null) ? null : SnapshotEntry.<K, V>forEntry(key, value);
/*      */     }
/*      */     public Map<K, CompletableFuture<V>> refreshes() {
/* 1070 */       ConcurrentMap<Object, CompletableFuture<?>> refreshes = this.cache.refreshes;
/* 1071 */       if (refreshes == null) {
/* 1072 */         return Map.of();
/*      */       }
/*      */       
/* 1075 */       ConcurrentMap<Object, CompletableFuture<?>> concurrentMap1 = refreshes;
/* 1076 */       return Map.copyOf(concurrentMap1);
/*      */     }
/*      */     public Optional<Policy.Eviction<K, V>> eviction() {
/* 1079 */       return Optional.empty();
/*      */     }
/*      */     public Optional<Policy.FixedExpiration<K, V>> expireAfterAccess() {
/* 1082 */       return Optional.empty();
/*      */     }
/*      */     public Optional<Policy.FixedExpiration<K, V>> expireAfterWrite() {
/* 1085 */       return Optional.empty();
/*      */     }
/*      */     public Optional<Policy.VarExpiration<K, V>> expireVariably() {
/* 1088 */       return Optional.empty();
/*      */     }
/*      */     public Optional<Policy.FixedRefresh<K, V>> refreshAfterWrite() {
/* 1091 */       return Optional.empty();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static final class UnboundedLocalLoadingCache<K, V>
/*      */     extends UnboundedLocalManualCache<K, V>
/*      */     implements LocalLoadingCache<K, V>
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     final Function<K, V> mappingFunction;
/*      */     final CacheLoader<? super K, V> cacheLoader;
/*      */     final Function<Set<? extends K>, Map<K, V>> bulkMappingFunction;
/*      */     
/*      */     UnboundedLocalLoadingCache(Caffeine<K, V> builder, CacheLoader<? super K, V> cacheLoader) {
/* 1106 */       super(builder);
/* 1107 */       this.cacheLoader = cacheLoader;
/* 1108 */       this.mappingFunction = LocalLoadingCache.newMappingFunction(cacheLoader);
/* 1109 */       this.bulkMappingFunction = LocalLoadingCache.newBulkMappingFunction(cacheLoader);
/*      */     }
/*      */ 
/*      */     
/*      */     public AsyncCacheLoader<? super K, V> cacheLoader() {
/* 1114 */       return this.cacheLoader;
/*      */     }
/*      */ 
/*      */     
/*      */     public Function<K, V> mappingFunction() {
/* 1119 */       return this.mappingFunction;
/*      */     }
/*      */ 
/*      */     
/*      */     public Function<Set<? extends K>, Map<K, V>> bulkMappingFunction() {
/* 1124 */       return this.bulkMappingFunction;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     Object writeReplace() {
/* 1130 */       SerializationProxy<K, V> proxy = (SerializationProxy<K, V>)super.writeReplace();
/* 1131 */       proxy.cacheLoader = this.cacheLoader;
/* 1132 */       return proxy;
/*      */     }
/*      */ 
/*      */     
/*      */     private void readObject(ObjectInputStream stream) throws InvalidObjectException {
/* 1137 */       throw new InvalidObjectException("Proxy required");
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static final class UnboundedLocalAsyncCache<K, V>
/*      */     implements LocalAsyncCache<K, V>, Serializable
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     
/*      */     final UnboundedLocalCache<K, CompletableFuture<V>> cache;
/*      */     
/*      */     ConcurrentMap<K, CompletableFuture<V>> mapView;
/*      */     LocalAsyncCache.CacheView<K, V> cacheView;
/*      */     Policy<K, V> policy;
/*      */     
/*      */     UnboundedLocalAsyncCache(Caffeine<K, V> builder) {
/* 1154 */       this.cache = new UnboundedLocalCache<>((Caffeine)builder, true);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public UnboundedLocalCache<K, CompletableFuture<V>> cache() {
/* 1160 */       return this.cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public ConcurrentMap<K, CompletableFuture<V>> asMap() {
/* 1165 */       return (this.mapView == null) ? (this.mapView = new LocalAsyncCache.AsyncAsMapView<>(this)) : this.mapView;
/*      */     }
/*      */ 
/*      */     
/*      */     public Cache<K, V> synchronous() {
/* 1170 */       return (this.cacheView == null) ? (this.cacheView = new LocalAsyncCache.CacheView<>(this)) : this.cacheView;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public Policy<K, V> policy() {
/* 1176 */       UnboundedLocalCache<K, CompletableFuture<V>> unboundedLocalCache = this.cache;
/* 1177 */       Function<CompletableFuture<V>, V> transformer = Async::getIfReady;
/*      */       
/* 1179 */       Function<CompletableFuture<V>, V> function1 = transformer;
/* 1180 */       return (this.policy == null) ? (
/* 1181 */         this.policy = new UnboundedLocalCache.UnboundedPolicy<>((UnboundedLocalCache)unboundedLocalCache, (Function)function1)) : 
/* 1182 */         this.policy;
/*      */     }
/*      */ 
/*      */     
/*      */     private void readObject(ObjectInputStream stream) throws InvalidObjectException {
/* 1187 */       throw new InvalidObjectException("Proxy required");
/*      */     }
/*      */     
/*      */     Object writeReplace() {
/* 1191 */       SerializationProxy<K, V> proxy = new SerializationProxy<>();
/* 1192 */       proxy.isRecordingStats = this.cache.isRecordingStats;
/* 1193 */       proxy.removalListener = this.cache.removalListener;
/* 1194 */       proxy.ticker = this.cache.ticker;
/* 1195 */       proxy.async = true;
/* 1196 */       return proxy;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static final class UnboundedLocalAsyncLoadingCache<K, V>
/*      */     extends LocalAsyncLoadingCache<K, V>
/*      */     implements Serializable
/*      */   {
/*      */     private static final long serialVersionUID = 1L;
/*      */     
/*      */     final UnboundedLocalCache<K, CompletableFuture<V>> cache;
/*      */     
/*      */     ConcurrentMap<K, CompletableFuture<V>> mapView;
/*      */     Policy<K, V> policy;
/*      */     
/*      */     UnboundedLocalAsyncLoadingCache(Caffeine<K, V> builder, AsyncCacheLoader<? super K, V> loader) {
/* 1213 */       super(loader);
/* 1214 */       this.cache = new UnboundedLocalCache<>((Caffeine)builder, true);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public LocalCache<K, CompletableFuture<V>> cache() {
/* 1220 */       return this.cache;
/*      */     }
/*      */ 
/*      */     
/*      */     public ConcurrentMap<K, CompletableFuture<V>> asMap() {
/* 1225 */       return (this.mapView == null) ? (this.mapView = new LocalAsyncCache.AsyncAsMapView<>(this)) : this.mapView;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public Policy<K, V> policy() {
/* 1231 */       UnboundedLocalCache<K, CompletableFuture<V>> unboundedLocalCache = this.cache;
/* 1232 */       Function<CompletableFuture<V>, V> transformer = Async::getIfReady;
/*      */       
/* 1234 */       Function<CompletableFuture<V>, V> function1 = transformer;
/* 1235 */       return (this.policy == null) ? (
/* 1236 */         this.policy = new UnboundedLocalCache.UnboundedPolicy<>((UnboundedLocalCache)unboundedLocalCache, (Function)function1)) : 
/* 1237 */         this.policy;
/*      */     }
/*      */ 
/*      */     
/*      */     private void readObject(ObjectInputStream stream) throws InvalidObjectException {
/* 1242 */       throw new InvalidObjectException("Proxy required");
/*      */     }
/*      */     
/*      */     Object writeReplace() {
/* 1246 */       SerializationProxy<K, V> proxy = new SerializationProxy<>();
/* 1247 */       proxy.isRecordingStats = this.cache.isRecordingStats();
/* 1248 */       proxy.removalListener = this.cache.removalListener;
/* 1249 */       proxy.cacheLoader = this.cacheLoader;
/* 1250 */       proxy.ticker = this.cache.ticker;
/* 1251 */       proxy.async = true;
/* 1252 */       return proxy;
/*      */     }
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\UnboundedLocalCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */