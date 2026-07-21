/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CancellationException;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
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
/*     */ final class Async
/*     */ {
/*     */   static final long ASYNC_EXPIRY = 6917529027641081854L;
/*     */   
/*     */   static boolean isReady(CompletableFuture<?> future) {
/*  43 */     return (future != null && future.isDone() && 
/*  44 */       !future.isCompletedExceptionally() && future
/*  45 */       .join() != null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <V> V getIfReady(CompletableFuture<V> future) {
/*  51 */     return isReady(future) ? future.join() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   static <V> V getWhenSuccessful(CompletableFuture<V> future) {
/*     */     try {
/*  57 */       return (future == null) ? null : future.join();
/*  58 */     } catch (CancellationException|java.util.concurrent.CompletionException e) {
/*  59 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   static final class AsyncRemovalListener<K, V>
/*     */     implements RemovalListener<K, CompletableFuture<V>>, Serializable
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */     
/*     */     final RemovalListener<K, V> delegate;
/*     */     
/*     */     final Executor executor;
/*     */ 
/*     */     
/*     */     AsyncRemovalListener(RemovalListener<K, V> delegate, Executor executor) {
/*  75 */       this.delegate = Objects.<RemovalListener<K, V>>requireNonNull(delegate);
/*  76 */       this.executor = Objects.<Executor>requireNonNull(executor);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void onRemoval(K key, CompletableFuture<V> future, RemovalCause cause) {
/*  83 */       if (future != null) {
/*  84 */         future.thenAcceptAsync(value -> { if (value != null) this.delegate.onRemoval((K)key, (V)value, cause);  }this.executor);
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Object writeReplace() {
/*  93 */       return this.delegate;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static final class AsyncEvictionListener<K, V>
/*     */     implements RemovalListener<K, CompletableFuture<V>>, Serializable
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */     
/*     */     final RemovalListener<K, V> delegate;
/*     */ 
/*     */     
/*     */     AsyncEvictionListener(RemovalListener<K, V> delegate) {
/* 108 */       this.delegate = Objects.<RemovalListener<K, V>>requireNonNull(delegate);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void onRemoval(K key, CompletableFuture<V> future, RemovalCause cause) {
/* 115 */       V value = Async.getIfReady(future);
/* 116 */       if (value != null) {
/* 117 */         this.delegate.onRemoval(key, value, cause);
/*     */       }
/*     */     }
/*     */     
/*     */     Object writeReplace() {
/* 122 */       return this.delegate;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static final class AsyncWeigher<K, V>
/*     */     implements Weigher<K, CompletableFuture<V>>, Serializable
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */     
/*     */     final Weigher<K, V> delegate;
/*     */ 
/*     */ 
/*     */     
/*     */     AsyncWeigher(Weigher<K, V> delegate) {
/* 139 */       this.delegate = Objects.<Weigher<K, V>>requireNonNull(delegate);
/*     */     }
/*     */ 
/*     */     
/*     */     public int weigh(K key, CompletableFuture<V> future) {
/* 144 */       return Async.isReady(future) ? this.delegate.weigh(key, future.join()) : 0;
/*     */     }
/*     */     
/*     */     Object writeReplace() {
/* 148 */       return this.delegate;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static final class AsyncExpiry<K, V>
/*     */     implements Expiry<K, CompletableFuture<V>>, Serializable
/*     */   {
/*     */     private static final long serialVersionUID = 1L;
/*     */ 
/*     */     
/*     */     final Expiry<? super K, ? super V> delegate;
/*     */ 
/*     */ 
/*     */     
/*     */     AsyncExpiry(Expiry<? super K, ? super V> delegate) {
/* 165 */       this.delegate = Objects.<Expiry<? super K, ? super V>>requireNonNull(delegate);
/*     */     }
/*     */ 
/*     */     
/*     */     public long expireAfterCreate(K key, CompletableFuture<V> future, long currentTime) {
/* 170 */       if (Async.isReady(future)) {
/* 171 */         long duration = this.delegate.expireAfterCreate(key, future.join(), currentTime);
/* 172 */         return Math.min(duration, 4611686018427387903L);
/*     */       } 
/* 174 */       return 6917529027641081854L;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public long expireAfterUpdate(K key, CompletableFuture<V> future, long currentTime, long currentDuration) {
/* 180 */       if (Async.isReady(future)) {
/*     */ 
/*     */         
/* 183 */         long duration = (currentDuration > 4611686018427387903L) ? this.delegate.expireAfterCreate(key, future.join(), currentTime) : this.delegate.expireAfterUpdate(key, future.join(), currentTime, currentDuration);
/* 184 */         return Math.min(duration, 4611686018427387903L);
/*     */       } 
/* 186 */       return 6917529027641081854L;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public long expireAfterRead(K key, CompletableFuture<V> future, long currentTime, long currentDuration) {
/* 192 */       if (Async.isReady(future)) {
/* 193 */         long duration = this.delegate.expireAfterRead(key, future.join(), currentTime, currentDuration);
/* 194 */         return Math.min(duration, 4611686018427387903L);
/*     */       } 
/* 196 */       return 6917529027641081854L;
/*     */     }
/*     */     
/*     */     Object writeReplace() {
/* 200 */       return this.delegate;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Async.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */