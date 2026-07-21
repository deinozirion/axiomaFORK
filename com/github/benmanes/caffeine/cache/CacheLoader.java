/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import com.google.errorprone.annotations.CheckReturnValue;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionException;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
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
/*     */ @FunctionalInterface
/*     */ public interface CacheLoader<K, V>
/*     */   extends AsyncCacheLoader<K, V>
/*     */ {
/*     */   default Map<? extends K, ? extends V> loadAll(Set<? extends K> keys) throws Exception {
/*  89 */     throw new UnsupportedOperationException();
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
/*     */   default CompletableFuture<? extends V> asyncLoad(K key, Executor executor) throws Exception {
/* 101 */     Objects.requireNonNull(key);
/* 102 */     Objects.requireNonNull(executor);
/* 103 */     return CompletableFuture.supplyAsync(() -> {
/*     */           try {
/*     */             return (Supplier)load((K)key);
/* 106 */           } catch (RuntimeException e) {
/*     */             throw e;
/* 108 */           } catch (Exception e) {
/*     */             throw new CompletionException(e);
/*     */           } 
/*     */         }executor);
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
/*     */   default CompletableFuture<? extends Map<? extends K, ? extends V>> asyncLoadAll(Set<? extends K> keys, Executor executor) throws Exception {
/* 137 */     Objects.requireNonNull(keys);
/* 138 */     Objects.requireNonNull(executor);
/* 139 */     return CompletableFuture.supplyAsync(() -> {
/*     */           try {
/*     */             return loadAll(keys);
/* 142 */           } catch (RuntimeException e) {
/*     */             throw e;
/* 144 */           } catch (Exception e) {
/*     */             throw new CompletionException(e);
/*     */           } 
/*     */         }executor);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default V reload(K key, V oldValue) throws Exception {
/* 171 */     return load(key);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default CompletableFuture<? extends V> asyncReload(K key, V oldValue, Executor executor) throws Exception {
/* 194 */     Objects.requireNonNull(key);
/* 195 */     Objects.requireNonNull(executor);
/* 196 */     return CompletableFuture.supplyAsync(() -> {
/*     */           try {
/*     */             return (Supplier)reload((K)key, (V)oldValue);
/* 199 */           } catch (RuntimeException e) {
/*     */             throw e;
/* 201 */           } catch (Exception e) {
/*     */             throw new CompletionException(e);
/*     */           } 
/*     */         }executor);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @CheckReturnValue
/*     */   static <K, V> CacheLoader<K, V> bulk(final Function<? super Set<? extends K>, ? extends Map<? extends K, ? extends V>> mappingFunction) {
/* 228 */     Objects.requireNonNull(mappingFunction);
/* 229 */     return new CacheLoader<K, V>() {
/*     */         public V load(K key) {
/* 231 */           return loadAll(Set.of(key)).get(key);
/*     */         }
/*     */         public Map<? extends K, ? extends V> loadAll(Set<? extends K> keys) {
/* 234 */           return mappingFunction.apply(keys);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   V load(K paramK) throws Exception;
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\CacheLoader.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */