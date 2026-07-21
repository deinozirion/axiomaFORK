/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import com.github.benmanes.caffeine.cache.stats.CacheStats;
/*     */ import java.util.Collections;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ConcurrentMap;
/*     */ import java.util.function.Function;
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
/*     */ interface LocalManualCache<K, V>
/*     */   extends Cache<K, V>
/*     */ {
/*     */   LocalCache<K, V> cache();
/*     */   
/*     */   default long estimatedSize() {
/*  46 */     return cache().estimatedSize();
/*     */   }
/*     */ 
/*     */   
/*     */   default void cleanUp() {
/*  51 */     cache().cleanUp();
/*     */   }
/*     */ 
/*     */   
/*     */   default V getIfPresent(K key) {
/*  56 */     return cache().getIfPresent(key, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default V get(K key, Function<? super K, ? extends V> mappingFunction) {
/*  62 */     return cache().computeIfAbsent(key, mappingFunction);
/*     */   }
/*     */ 
/*     */   
/*     */   default Map<K, V> getAllPresent(Iterable<? extends K> keys) {
/*  67 */     return cache().getAllPresent(keys);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default Map<K, V> getAll(Iterable<? extends K> keys, Function<? super Set<? extends K>, ? extends Map<? extends K, ? extends V>> mappingFunction) {
/*  73 */     Objects.requireNonNull(mappingFunction);
/*     */     
/*  75 */     Map<K, V> found = cache().getAllPresent(keys);
/*  76 */     int initialCapacity = Caffeine.calculateHashMapCapacity(keys);
/*  77 */     LinkedHashMap<K, V> result = new LinkedHashMap<>(initialCapacity);
/*  78 */     LinkedHashSet<K> keysToLoad = new LinkedHashSet<>(initialCapacity);
/*  79 */     for (K key : keys) {
/*  80 */       V value = found.get(key);
/*  81 */       if (value == null) {
/*  82 */         keysToLoad.add(key);
/*     */       }
/*  84 */       result.put(key, value);
/*     */     } 
/*  86 */     if (keysToLoad.isEmpty()) {
/*  87 */       return found;
/*     */     }
/*     */     
/*  90 */     bulkLoad(keysToLoad, result, mappingFunction);
/*  91 */     return Collections.unmodifiableMap(result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default void bulkLoad(Set<K> keysToLoad, Map<K, V> result, Function<? super Set<? extends K>, ? extends Map<? extends K, ? extends V>> mappingFunction) {
/* 101 */     boolean success = false;
/* 102 */     long startTime = cache().statsTicker().read();
/*     */     try {
/* 104 */       Map<? extends K, ? extends V> loaded = mappingFunction.apply(Collections.unmodifiableSet(keysToLoad));
/* 105 */       Objects.requireNonNull(cache()); loaded.forEach(cache()::put);
/* 106 */       for (K key : keysToLoad) {
/* 107 */         V value = loaded.get(key);
/* 108 */         if (value == null) {
/* 109 */           result.remove(key); continue;
/*     */         } 
/* 111 */         result.put(key, value);
/*     */       } 
/*     */       
/* 114 */       success = !loaded.isEmpty();
/*     */     } finally {
/* 116 */       long loadTime = cache().statsTicker().read() - startTime;
/* 117 */       if (success) {
/* 118 */         cache().statsCounter().recordLoadSuccess(loadTime);
/*     */       } else {
/* 120 */         cache().statsCounter().recordLoadFailure(loadTime);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   default void put(K key, V value) {
/* 127 */     cache().put(key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   default void putAll(Map<? extends K, ? extends V> map) {
/* 132 */     cache().putAll(map);
/*     */   }
/*     */ 
/*     */   
/*     */   default void invalidate(K key) {
/* 137 */     cache().remove(key);
/*     */   }
/*     */ 
/*     */   
/*     */   default void invalidateAll(Iterable<? extends K> keys) {
/* 142 */     cache().invalidateAll(keys);
/*     */   }
/*     */ 
/*     */   
/*     */   default void invalidateAll() {
/* 147 */     cache().clear();
/*     */   }
/*     */ 
/*     */   
/*     */   default CacheStats stats() {
/* 152 */     return cache().statsCounter().snapshot();
/*     */   }
/*     */ 
/*     */   
/*     */   default ConcurrentMap<K, V> asMap() {
/* 157 */     return cache();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\LocalManualCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */