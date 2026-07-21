/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class SerializationProxy<K, V>
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   boolean async;
/*     */   boolean weakKeys;
/*     */   boolean weakValues;
/*     */   boolean softValues;
/*     */   boolean isRecordingStats;
/*     */   long refreshAfterWriteNanos;
/*     */   long expiresAfterWriteNanos;
/*     */   long expiresAfterAccessNanos;
/*  44 */   long maximumSize = -1L;
/*  45 */   long maximumWeight = -1L;
/*     */   
/*     */   Ticker ticker;
/*     */   
/*     */   Expiry<?, ?> expiry;
/*     */   Weigher<?, ?> weigher;
/*     */   AsyncCacheLoader<?, ?> cacheLoader;
/*     */   RemovalListener<?, ?> removalListener;
/*     */   RemovalListener<?, ?> evictionListener;
/*     */   
/*     */   Caffeine<Object, Object> recreateCaffeine() {
/*  56 */     Caffeine<Object, Object> builder = Caffeine.newBuilder();
/*  57 */     if (this.ticker != null) {
/*  58 */       builder.ticker(this.ticker);
/*     */     }
/*  60 */     if (this.isRecordingStats) {
/*  61 */       builder.recordStats();
/*     */     }
/*  63 */     if (this.maximumSize != -1L) {
/*  64 */       builder.maximumSize(this.maximumSize);
/*     */     }
/*  66 */     if (this.weigher != null) {
/*     */       
/*  68 */       Weigher<?, ?> weigher = this.weigher;
/*  69 */       builder.maximumWeight(this.maximumWeight);
/*  70 */       builder.weigher(weigher);
/*     */     } 
/*  72 */     if (this.expiry != null) {
/*  73 */       builder.expireAfter(this.expiry);
/*     */     }
/*  75 */     if (this.expiresAfterWriteNanos > 0L) {
/*  76 */       builder.expireAfterWrite(this.expiresAfterWriteNanos, TimeUnit.NANOSECONDS);
/*     */     }
/*  78 */     if (this.expiresAfterAccessNanos > 0L) {
/*  79 */       builder.expireAfterAccess(this.expiresAfterAccessNanos, TimeUnit.NANOSECONDS);
/*     */     }
/*  81 */     if (this.refreshAfterWriteNanos > 0L) {
/*  82 */       builder.refreshAfterWrite(this.refreshAfterWriteNanos, TimeUnit.NANOSECONDS);
/*     */     }
/*  84 */     if (this.weakKeys) {
/*  85 */       builder.weakKeys();
/*     */     }
/*  87 */     if (this.weakValues) {
/*  88 */       builder.weakValues();
/*     */     }
/*  90 */     if (this.softValues) {
/*  91 */       builder.softValues();
/*     */     }
/*  93 */     if (this.removalListener != null) {
/*  94 */       builder.removalListener(this.removalListener);
/*     */     }
/*  96 */     if (this.evictionListener != null) {
/*  97 */       builder.evictionListener(this.evictionListener);
/*     */     }
/*  99 */     return builder;
/*     */   }
/*     */   
/*     */   Object readResolve() {
/* 103 */     Caffeine<Object, Object> builder = recreateCaffeine();
/* 104 */     if (this.async) {
/* 105 */       if (this.cacheLoader == null) {
/* 106 */         return builder.buildAsync();
/*     */       }
/*     */       
/* 109 */       AsyncCacheLoader<?, ?> asyncCacheLoader = this.cacheLoader;
/* 110 */       return builder.buildAsync(asyncCacheLoader);
/*     */     } 
/*     */     
/* 113 */     if (this.cacheLoader == null) {
/* 114 */       return builder.build();
/*     */     }
/*     */     
/* 117 */     CacheLoader<K, V> loader = (CacheLoader)this.cacheLoader;
/* 118 */     return builder.build(loader);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SerializationProxy.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */