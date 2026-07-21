/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import com.github.benmanes.caffeine.cache.stats.StatsCounter;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.ConcurrentMap;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BiFunction;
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
/*     */ interface LocalCache<K, V>
/*     */   extends ConcurrentMap<K, V>
/*     */ {
/*     */   default V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
/*  93 */     return compute(key, remappingFunction, expiry(), true, true);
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
/*     */   default V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
/* 106 */     return computeIfAbsent(key, mappingFunction, true, true);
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
/*     */   default void invalidateAll(Iterable<?> keys) {
/* 118 */     for (Object key : keys) {
/* 119 */       remove(key);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default void notifyOnReplace(K key, V oldValue, V newValue) {
/* 129 */     if (oldValue == null || oldValue == newValue)
/*     */       return; 
/* 131 */     if (isAsync()) {
/* 132 */       CompletableFuture<?> oldFuture = (CompletableFuture)oldValue;
/* 133 */       CompletableFuture<?> newFuture = (CompletableFuture)newValue;
/* 134 */       newFuture.whenCompleteAsync((nv, e) -> {
/*     */ 
/*     */             
/*     */             if (e == null) {
/*     */               
/*     */               oldFuture.thenAcceptAsync((), executor());
/*     */             } else {
/*     */               
/*     */               notifyRemoval((K)key, (V)oldValue, RemovalCause.REPLACED);
/*     */             } 
/* 144 */           }executor());
/*     */     } else {
/* 146 */       notifyRemoval(key, oldValue, RemovalCause.REPLACED);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default <T, R> Function<? super T, ? extends R> statsAware(Function<? super T, ? extends R> mappingFunction, boolean recordLoad) {
/* 153 */     if (!isRecordingStats()) {
/* 154 */       return mappingFunction;
/*     */     }
/* 156 */     return key -> {
/*     */         R value;
/*     */         statsCounter().recordMisses(1);
/*     */         long startTime = statsTicker().read();
/*     */         try {
/*     */           value = mappingFunction.apply(key);
/* 162 */         } catch (RuntimeException|Error e) {
/*     */           statsCounter().recordLoadFailure(statsTicker().read() - startTime);
/*     */           throw e;
/*     */         } 
/*     */         long loadTime = statsTicker().read() - startTime;
/*     */         if (recordLoad) {
/*     */           if (value == null) {
/*     */             statsCounter().recordLoadFailure(loadTime);
/*     */           } else {
/*     */             statsCounter().recordLoadSuccess(loadTime);
/*     */           } 
/*     */         }
/*     */         return (Function)value;
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default <T, U, R> BiFunction<? super T, ? super U, ? extends R> statsAware(BiFunction<? super T, ? super U, ? extends R> remappingFunction) {
/* 181 */     return statsAware(remappingFunction, true, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <T, U, R> BiFunction<? super T, ? super U, ? extends R> statsAware(BiFunction<? super T, ? super U, ? extends R> remappingFunction, boolean recordLoad, boolean recordLoadFailure) {
/* 188 */     if (!isRecordingStats()) {
/* 189 */       return remappingFunction;
/*     */     }
/* 191 */     return (t, u) -> {
/*     */         R result;
/*     */         long startTime = statsTicker().read();
/*     */         try {
/*     */           result = remappingFunction.apply(t, u);
/* 196 */         } catch (RuntimeException|Error e) {
/*     */           if (recordLoadFailure)
/*     */             statsCounter().recordLoadFailure(statsTicker().read() - startTime); 
/*     */           throw e;
/*     */         } 
/*     */         long loadTime = statsTicker().read() - startTime;
/*     */         if (recordLoad)
/*     */           if (result == null) {
/*     */             statsCounter().recordLoadFailure(loadTime);
/*     */           } else {
/*     */             statsCounter().recordLoadSuccess(loadTime);
/*     */           }  
/*     */         return (BiFunction)result;
/*     */       };
/*     */   }
/*     */   
/*     */   boolean isAsync();
/*     */   
/*     */   boolean isRecordingStats();
/*     */   
/*     */   StatsCounter statsCounter();
/*     */   
/*     */   void notifyRemoval(K paramK, V paramV, RemovalCause paramRemovalCause);
/*     */   
/*     */   Executor executor();
/*     */   
/*     */   ConcurrentMap<Object, CompletableFuture<?>> refreshes();
/*     */   
/*     */   Expiry<K, V> expiry();
/*     */   
/*     */   Ticker statsTicker();
/*     */   
/*     */   long estimatedSize();
/*     */   
/*     */   Object referenceKey(K paramK);
/*     */   
/*     */   V getIfPresent(K paramK, boolean paramBoolean);
/*     */   
/*     */   V getIfPresentQuietly(Object paramObject);
/*     */   
/*     */   Map<K, V> getAllPresent(Iterable<? extends K> paramIterable);
/*     */   
/*     */   boolean replace(K paramK, V paramV1, V paramV2, boolean paramBoolean);
/*     */   
/*     */   V compute(K paramK, BiFunction<? super K, ? super V, ? extends V> paramBiFunction, Expiry<? super K, ? super V> paramExpiry, boolean paramBoolean1, boolean paramBoolean2);
/*     */   
/*     */   V computeIfAbsent(K paramK, Function<? super K, ? extends V> paramFunction, boolean paramBoolean1, boolean paramBoolean2);
/*     */   
/*     */   void cleanUp();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\LocalCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */