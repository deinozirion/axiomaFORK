/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionException;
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
/*     */ abstract class LocalAsyncLoadingCache<K, V>
/*     */   implements LocalAsyncCache<K, V>, AsyncLoadingCache<K, V>
/*     */ {
/*  46 */   static final System.Logger logger = System.getLogger(LocalAsyncLoadingCache.class.getName());
/*     */   
/*     */   final BiFunction<? super Set<? extends K>, ? super Executor, ? extends CompletableFuture<? extends Map<? extends K, ? extends V>>> bulkMappingFunction;
/*     */   
/*     */   final BiFunction<? super K, ? super Executor, ? extends CompletableFuture<? extends V>> mappingFunction;
/*     */   
/*     */   final AsyncCacheLoader<K, V> cacheLoader;
/*     */   
/*     */   LoadingCacheView<K, V> cacheView;
/*     */ 
/*     */   
/*     */   LocalAsyncLoadingCache(AsyncCacheLoader<? super K, V> cacheLoader) {
/*  58 */     this.bulkMappingFunction = newBulkMappingFunction(cacheLoader);
/*  59 */     this.cacheLoader = (AsyncCacheLoader)cacheLoader;
/*  60 */     this.mappingFunction = newMappingFunction(cacheLoader);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   BiFunction<? super K, ? super Executor, ? extends CompletableFuture<? extends V>> newMappingFunction(AsyncCacheLoader<? super K, V> cacheLoader) {
/*  66 */     return (key, executor) -> {
/*     */         try {
/*     */           return cacheLoader.asyncLoad(key, executor);
/*  69 */         } catch (RuntimeException e) {
/*     */           throw e;
/*  71 */         } catch (InterruptedException e) {
/*     */           Thread.currentThread().interrupt();
/*     */           throw new CompletionException(e);
/*  74 */         } catch (Exception e) {
/*     */           throw new CompletionException(e);
/*     */         } 
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   BiFunction<Set<? extends K>, Executor, CompletableFuture<Map<K, V>>> newBulkMappingFunction(AsyncCacheLoader<? super K, V> cacheLoader) {
/*  87 */     if (!canBulkLoad(cacheLoader)) {
/*  88 */       return null;
/*     */     }
/*  90 */     return (keysToLoad, executor) -> {
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/*     */           return cacheLoader.asyncLoadAll(keysToLoad, executor);
/*  96 */         } catch (RuntimeException e) {
/*     */           throw e;
/*  98 */         } catch (InterruptedException e) {
/*     */           Thread.currentThread().interrupt();
/*     */           throw new CompletionException(e);
/* 101 */         } catch (Exception e) {
/*     */           throw new CompletionException(e);
/*     */         } 
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   boolean canBulkLoad(AsyncCacheLoader<?, ?> loader) {
/*     */     try {
/* 110 */       Class<?> defaultLoaderClass = AsyncCacheLoader.class;
/* 111 */       if (loader instanceof CacheLoader) {
/* 112 */         defaultLoaderClass = CacheLoader.class;
/*     */         
/* 114 */         Method classLoadAll = loader.getClass().getMethod("loadAll", new Class[] { Set.class });
/* 115 */         Method defaultLoadAll = CacheLoader.class.getMethod("loadAll", new Class[] { Set.class });
/* 116 */         if (!classLoadAll.equals(defaultLoadAll)) {
/* 117 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 121 */       Method classAsyncLoadAll = loader.getClass().getMethod("asyncLoadAll", new Class[] { Set.class, Executor.class });
/*     */       
/* 123 */       Method defaultAsyncLoadAll = defaultLoaderClass.getMethod("asyncLoadAll", new Class[] { Set.class, Executor.class });
/*     */       
/* 125 */       return !classAsyncLoadAll.equals(defaultAsyncLoadAll);
/* 126 */     } catch (NoSuchMethodException|SecurityException e) {
/* 127 */       logger.log(System.Logger.Level.WARNING, "Cannot determine if CacheLoader can bulk load", e);
/* 128 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<V> get(K key) {
/* 134 */     return get(key, this.mappingFunction);
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<Map<K, V>> getAll(Iterable<? extends K> keys) {
/* 139 */     if (this.bulkMappingFunction != null) {
/* 140 */       return getAll(keys, this.bulkMappingFunction);
/*     */     }
/*     */     
/* 143 */     Function<K, CompletableFuture<V>> mappingFunction = this::get;
/* 144 */     LinkedHashMap<K, CompletableFuture<V>> result = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(keys));
/* 145 */     for (K key : keys) {
/* 146 */       CompletableFuture<V> future = result.computeIfAbsent(key, mappingFunction);
/* 147 */       Objects.requireNonNull(future);
/*     */     } 
/* 149 */     return LocalAsyncCache.composeResult(result);
/*     */   }
/*     */ 
/*     */   
/*     */   public LoadingCache<K, V> synchronous() {
/* 154 */     return (this.cacheView == null) ? (this.cacheView = new LoadingCacheView<>(this)) : this.cacheView;
/*     */   }
/*     */ 
/*     */   
/*     */   static final class LoadingCacheView<K, V>
/*     */     extends LocalAsyncCache.AbstractCacheView<K, V>
/*     */     implements LoadingCache<K, V>
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */     
/*     */     final LocalAsyncLoadingCache<K, V> asyncCache;
/*     */     
/*     */     LoadingCacheView(LocalAsyncLoadingCache<K, V> asyncCache) {
/* 167 */       this.asyncCache = Objects.<LocalAsyncLoadingCache<K, V>>requireNonNull(asyncCache);
/*     */     }
/*     */ 
/*     */     
/*     */     LocalAsyncLoadingCache<K, V> asyncCache() {
/* 172 */       return this.asyncCache;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public V get(K key) {
/* 178 */       return (V)resolve(this.asyncCache.get(key));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Map<K, V> getAll(Iterable<? extends K> keys) {
/* 184 */       return (Map<K, V>)resolve(this.asyncCache.getAll(keys));
/*     */     }
/*     */ 
/*     */     
/*     */     public CompletableFuture<V> refresh(K key) {
/* 189 */       Objects.requireNonNull(key);
/*     */       
/* 191 */       Object keyReference = this.asyncCache.cache().referenceKey(key);
/*     */       while (true) {
/* 193 */         CompletableFuture<V> future = tryOptimisticRefresh(key, keyReference);
/* 194 */         if (future == null) {
/* 195 */           future = tryComputeRefresh(key, keyReference);
/*     */         }
/* 197 */         if (future != null) {
/* 198 */           return future;
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public CompletableFuture<Map<K, V>> refreshAll(Iterable<? extends K> keys) {
/* 205 */       LinkedHashMap<K, CompletableFuture<V>> result = new LinkedHashMap<>(Caffeine.calculateHashMapCapacity(keys));
/* 206 */       for (K key : keys) {
/* 207 */         result.computeIfAbsent(key, this::refresh);
/*     */       }
/* 209 */       return LocalAsyncCache.composeResult(result);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private CompletableFuture<V> tryOptimisticRefresh(K key, Object keyReference) {
/* 218 */       CompletableFuture<V> lastRefresh = (CompletableFuture<V>)this.asyncCache.cache().refreshes().get(keyReference);
/* 219 */       if (lastRefresh != null) {
/* 220 */         if (Async.isReady(lastRefresh)) {
/* 221 */           this.asyncCache.cache().refreshes().remove(keyReference, lastRefresh);
/*     */         } else {
/* 223 */           return lastRefresh;
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 228 */       CompletableFuture<V> oldValueFuture = (CompletableFuture<V>)this.asyncCache.cache().getIfPresentQuietly(key);
/* 229 */       if (oldValueFuture == null || (oldValueFuture
/* 230 */         .isDone() && oldValueFuture.isCompletedExceptionally())) {
/* 231 */         if (oldValueFuture != null) {
/* 232 */           this.asyncCache.cache().remove(key, oldValueFuture);
/*     */         }
/* 234 */         CompletableFuture<V> future = this.asyncCache.get(key, this.asyncCache.mappingFunction, false);
/*     */ 
/*     */         
/* 237 */         CompletableFuture<V> prior = (CompletableFuture<V>)this.asyncCache.cache().refreshes().putIfAbsent(keyReference, future);
/* 238 */         CompletableFuture<V> result = (prior == null) ? future : prior;
/* 239 */         result.whenComplete((r, e) -> this.asyncCache.cache().refreshes().remove(keyReference, result));
/* 240 */         return result;
/* 241 */       }  if (!oldValueFuture.isDone())
/*     */       {
/* 243 */         return oldValueFuture;
/*     */       }
/*     */ 
/*     */       
/* 247 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private CompletableFuture<V> tryComputeRefresh(K key, Object keyReference) {
/* 253 */       long[] startTime = new long[1];
/* 254 */       boolean[] refreshed = new boolean[1];
/*     */       
/* 256 */       CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[1];
/* 257 */       CompletableFuture<?> future = this.asyncCache.cache().refreshes().computeIfAbsent(keyReference, k -> {
/*     */             oldValueFuture[0] = (CompletableFuture)this.asyncCache.cache().getIfPresentQuietly(key);
/*     */             
/*     */             V oldValue = Async.getIfReady(oldValueFuture[0]);
/*     */             
/*     */             if (oldValue == null) {
/*     */               return null;
/*     */             }
/*     */             refreshed[0] = true;
/*     */             startTime[0] = this.asyncCache.cache().statsTicker().read();
/*     */             try {
/*     */               CompletableFuture<? extends V> reloadFuture = this.asyncCache.cacheLoader.asyncReload((K)key, oldValue, this.asyncCache.cache().executor());
/*     */               return Objects.<CompletableFuture>requireNonNull(reloadFuture, "Null future");
/* 270 */             } catch (RuntimeException e) {
/*     */               throw e;
/* 272 */             } catch (InterruptedException e) {
/*     */               Thread.currentThread().interrupt();
/*     */               throw new CompletionException(e);
/* 275 */             } catch (Exception e) {
/*     */               throw new CompletionException(e);
/*     */             } 
/*     */           });
/*     */       
/* 280 */       if (future == null)
/*     */       {
/* 282 */         return null;
/*     */       }
/*     */ 
/*     */       
/* 286 */       CompletableFuture<V> castedFuture = (CompletableFuture)future;
/* 287 */       if (refreshed[0]) {
/* 288 */         castedFuture.whenComplete((newValue, error) -> {
/*     */               long loadTime = this.asyncCache.cache().statsTicker().read() - startTime[0];
/*     */ 
/*     */ 
/*     */               
/*     */               if (error != null) {
/*     */                 if (!(error instanceof java.util.concurrent.CancellationException) && !(error instanceof java.util.concurrent.TimeoutException)) {
/*     */                   LocalAsyncLoadingCache.logger.log(System.Logger.Level.WARNING, "Exception thrown during refresh", error);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 this.asyncCache.cache().refreshes().remove(keyReference, castedFuture);
/*     */ 
/*     */                 
/*     */                 this.asyncCache.cache().statsCounter().recordLoadFailure(loadTime);
/*     */ 
/*     */                 
/*     */                 return;
/*     */               } 
/*     */ 
/*     */               
/*     */               boolean[] discard = new boolean[1];
/*     */ 
/*     */               
/*     */               CompletableFuture<V> value = this.asyncCache.cache().compute(key, (), this.asyncCache.cache().expiry(), false, true);
/*     */ 
/*     */               
/*     */               if (discard[0] && newValue != null) {
/*     */                 RemovalCause cause = (value == null) ? RemovalCause.EXPLICIT : RemovalCause.REPLACED;
/*     */ 
/*     */                 
/*     */                 this.asyncCache.cache().notifyRemoval(key, castedFuture, cause);
/*     */               } 
/*     */ 
/*     */               
/*     */               if (newValue == null) {
/*     */                 this.asyncCache.cache().statsCounter().recordLoadFailure(loadTime);
/*     */               } else {
/*     */                 this.asyncCache.cache().statsCounter().recordLoadSuccess(loadTime);
/*     */               } 
/*     */             });
/*     */       }
/*     */ 
/*     */       
/* 332 */       return castedFuture;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\LocalAsyncLoadingCache.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */