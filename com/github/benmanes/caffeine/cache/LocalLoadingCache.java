/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionException;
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
/*     */ interface LocalLoadingCache<K, V>
/*     */   extends LocalManualCache<K, V>, LoadingCache<K, V>
/*     */ {
/*  44 */   public static final System.Logger logger = System.getLogger(LocalLoadingCache.class.getName());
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
/*     */   default V get(K key) {
/*  58 */     return cache().computeIfAbsent(key, mappingFunction());
/*     */   }
/*     */ 
/*     */   
/*     */   default Map<K, V> getAll(Iterable<? extends K> keys) {
/*  63 */     Function<Set<? extends K>, Map<K, V>> mappingFunction = bulkMappingFunction();
/*  64 */     return (mappingFunction == null) ? 
/*  65 */       loadSequentially(keys) : 
/*  66 */       getAll(keys, mappingFunction);
/*     */   }
/*     */ 
/*     */   
/*     */   default Map<K, V> loadSequentially(Iterable<? extends K> keys) {
/*  71 */     LinkedHashMap<K, V> result = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(keys));
/*  72 */     for (K key : keys) {
/*  73 */       result.put(key, null);
/*     */     }
/*     */     
/*  76 */     int count = 0;
/*     */     try {
/*  78 */       for (Iterator<Map.Entry<K, V>> iter = result.entrySet().iterator(); iter.hasNext(); ) {
/*  79 */         Map.Entry<K, V> entry = iter.next();
/*  80 */         count++;
/*     */         
/*  82 */         V value = get(entry.getKey());
/*  83 */         if (value == null) {
/*  84 */           iter.remove(); continue;
/*     */         } 
/*  86 */         entry.setValue(value);
/*     */       }
/*     */     
/*  89 */     } catch (Throwable t) {
/*  90 */       cache().statsCounter().recordMisses(result.size() - count);
/*  91 */       throw t;
/*     */     } 
/*  93 */     return Collections.unmodifiableMap(result);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default CompletableFuture<V> refresh(K key) {
/*  99 */     Objects.requireNonNull(key);
/*     */     
/* 101 */     long[] startTime = new long[1];
/*     */     
/* 103 */     V[] oldValue = (V[])new Object[1];
/*     */     
/* 105 */     CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/* 106 */     Object keyReference = cache().referenceKey(key);
/*     */     
/* 108 */     CompletableFuture<?> future = cache().refreshes().compute(keyReference, (k, existing) -> {
/*     */           if (existing != null && !Async.isReady(existing)) {
/*     */             return existing;
/*     */           }
/*     */           
/*     */           try {
/*     */             startTime[0] = cache().statsTicker().read();
/*     */             
/*     */             oldValue[0] = cache().getIfPresentQuietly(key);
/*     */             
/*     */             CompletableFuture<? extends V> refreshFuture = (oldValue[0] == null) ? cacheLoader().asyncLoad((K)key, cache().executor()) : cacheLoader().asyncReload((K)key, (V)oldValue[0], cache().executor());
/*     */             reloading[0] = Objects.<CompletableFuture>requireNonNull(refreshFuture, "Null future");
/*     */             return refreshFuture;
/* 121 */           } catch (RuntimeException e) {
/*     */             throw e;
/* 123 */           } catch (InterruptedException e) {
/*     */             Thread.currentThread().interrupt();
/*     */             throw new CompletionException(e);
/* 126 */           } catch (Exception e) {
/*     */             throw new CompletionException(e);
/*     */           } 
/*     */         });
/*     */     
/* 131 */     if (arrayOfCompletableFuture[0] != null) {
/* 132 */       arrayOfCompletableFuture[0].whenComplete((newValue, error) -> {
/*     */             long loadTime = cache().statsTicker().read() - startTime[0];
/*     */ 
/*     */             
/*     */             if (error != null) {
/*     */               if (!(error instanceof java.util.concurrent.CancellationException) && !(error instanceof java.util.concurrent.TimeoutException)) {
/*     */                 logger.log(System.Logger.Level.WARNING, "Exception thrown during refresh", error);
/*     */               }
/*     */               
/*     */               cache().refreshes().remove(keyReference, reloading[0]);
/*     */               
/*     */               cache().statsCounter().recordLoadFailure(loadTime);
/*     */               
/*     */               return;
/*     */             } 
/*     */             
/*     */             boolean[] discard = new boolean[1];
/*     */             
/*     */             V value = cache().compute((K)key, (), cache().expiry(), false, true);
/*     */             
/*     */             if (discard[0] && newValue != null) {
/*     */               RemovalCause cause = (value == null) ? RemovalCause.EXPLICIT : RemovalCause.REPLACED;
/*     */               
/*     */               cache().notifyRemoval((K)key, (V)newValue, cause);
/*     */             } 
/*     */             
/*     */             if (newValue == null) {
/*     */               cache().statsCounter().recordLoadFailure(loadTime);
/*     */             } else {
/*     */               cache().statsCounter().recordLoadSuccess(loadTime);
/*     */             } 
/*     */           });
/*     */     }
/*     */     
/* 166 */     CompletableFuture<V> castedFuture = (CompletableFuture)future;
/* 167 */     return castedFuture;
/*     */   }
/*     */ 
/*     */   
/*     */   default CompletableFuture<Map<K, V>> refreshAll(Iterable<? extends K> keys) {
/* 172 */     LinkedHashMap<K, CompletableFuture<V>> result = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(keys));
/* 173 */     for (K key : keys) {
/* 174 */       result.computeIfAbsent(key, this::refresh);
/*     */     }
/* 176 */     return LocalAsyncCache.composeResult(result);
/*     */   }
/*     */ 
/*     */   
/*     */   static <K, V> Function<K, V> newMappingFunction(CacheLoader<? super K, V> cacheLoader) {
/* 181 */     return key -> {
/*     */         try {
/*     */           return cacheLoader.load(key);
/* 184 */         } catch (RuntimeException e) {
/*     */           throw e;
/* 186 */         } catch (InterruptedException e) {
/*     */           Thread.currentThread().interrupt();
/*     */           throw new CompletionException(e);
/* 189 */         } catch (Exception e) {
/*     */           throw new CompletionException(e);
/*     */         } 
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <K, V> Function<Set<? extends K>, Map<K, V>> newBulkMappingFunction(CacheLoader<? super K, V> cacheLoader) {
/* 198 */     if (!hasLoadAll(cacheLoader)) {
/* 199 */       return null;
/*     */     }
/* 201 */     return keysToLoad -> {
/*     */ 
/*     */         
/*     */         try {
/*     */           return cacheLoader.loadAll(keysToLoad);
/* 206 */         } catch (RuntimeException e) {
/*     */           throw e;
/* 208 */         } catch (InterruptedException e) {
/*     */           Thread.currentThread().interrupt();
/*     */           throw new CompletionException(e);
/* 211 */         } catch (Exception e) {
/*     */           throw new CompletionException(e);
/*     */         } 
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   static boolean hasLoadAll(CacheLoader<?, ?> loader) {
/*     */     try {
/* 220 */       Method classLoadAll = loader.getClass().getMethod("loadAll", new Class[] { Set.class });
/* 221 */       Method defaultLoadAll = CacheLoader.class.getMethod("loadAll", new Class[] { Set.class });
/* 222 */       return !classLoadAll.equals(defaultLoadAll);
/* 223 */     } catch (NoSuchMethodException|SecurityException e) {
/* 224 */       logger.log(System.Logger.Level.WARNING, "Cannot determine if CacheLoader can bulk load", e);
/* 225 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   AsyncCacheLoader<? super K, V> cacheLoader();
/*     */   
/*     */   Function<K, V> mappingFunction();
/*     */   
/*     */   Function<Set<? extends K>, Map<K, V>> bulkMappingFunction();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\LocalLoadingCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */