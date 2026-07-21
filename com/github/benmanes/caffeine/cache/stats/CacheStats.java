/*     */ package com.github.benmanes.caffeine.cache.stats;
/*     */ 
/*     */ import com.google.errorprone.annotations.CheckReturnValue;
/*     */ import com.google.errorprone.annotations.Immutable;
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Immutable
/*     */ public final class CacheStats
/*     */ {
/*  66 */   private static final CacheStats EMPTY_STATS = of(0L, 0L, 0L, 0L, 0L, 0L, 0L);
/*     */   
/*     */   private final long hitCount;
/*     */   
/*     */   private final long missCount;
/*     */   
/*     */   private final long loadSuccessCount;
/*     */   
/*     */   private final long loadFailureCount;
/*     */   private final long totalLoadTime;
/*     */   private final long evictionCount;
/*     */   private final long evictionWeight;
/*     */   
/*     */   private CacheStats(long hitCount, long missCount, long loadSuccessCount, long loadFailureCount, long totalLoadTime, long evictionCount, long evictionWeight) {
/*  80 */     if (hitCount < 0L || missCount < 0L || loadSuccessCount < 0L || loadFailureCount < 0L || totalLoadTime < 0L || evictionCount < 0L || evictionWeight < 0L)
/*     */     {
/*  82 */       throw new IllegalArgumentException();
/*     */     }
/*  84 */     this.hitCount = hitCount;
/*  85 */     this.missCount = missCount;
/*  86 */     this.loadSuccessCount = loadSuccessCount;
/*  87 */     this.loadFailureCount = loadFailureCount;
/*  88 */     this.totalLoadTime = totalLoadTime;
/*  89 */     this.evictionCount = evictionCount;
/*  90 */     this.evictionWeight = evictionWeight;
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
/*     */   public static CacheStats of(long hitCount, long missCount, long loadSuccessCount, long loadFailureCount, long totalLoadTime, long evictionCount, long evictionWeight) {
/* 111 */     return new CacheStats(hitCount, missCount, loadSuccessCount, loadFailureCount, totalLoadTime, evictionCount, evictionWeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CacheStats empty() {
/* 121 */     return EMPTY_STATS;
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
/*     */   public long requestCount() {
/* 135 */     return saturatedAdd(this.hitCount, this.missCount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long hitCount() {
/* 144 */     return this.hitCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double hitRate() {
/* 155 */     long requestCount = requestCount();
/* 156 */     return (requestCount == 0L) ? 1.0D : (this.hitCount / requestCount);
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
/*     */   public long missCount() {
/* 169 */     return this.missCount;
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
/*     */   public double missRate() {
/* 184 */     long requestCount = requestCount();
/* 185 */     return (requestCount == 0L) ? 0.0D : (this.missCount / requestCount);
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
/*     */   public long loadCount() {
/* 200 */     return saturatedAdd(this.loadSuccessCount, this.loadFailureCount);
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
/*     */   public long loadSuccessCount() {
/* 213 */     return this.loadSuccessCount;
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
/*     */   public long loadFailureCount() {
/* 226 */     return this.loadFailureCount;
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
/*     */   public double loadFailureRate() {
/* 241 */     long totalLoadCount = saturatedAdd(this.loadSuccessCount, this.loadFailureCount);
/* 242 */     return (totalLoadCount == 0L) ? 0.0D : (this.loadFailureCount / totalLoadCount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long totalLoadTime() {
/* 253 */     return this.totalLoadTime;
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
/*     */   public double averageLoadPenalty() {
/* 267 */     long totalLoadCount = saturatedAdd(this.loadSuccessCount, this.loadFailureCount);
/* 268 */     return (totalLoadCount == 0L) ? 0.0D : (this.totalLoadTime / totalLoadCount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long evictionCount() {
/* 278 */     return this.evictionCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long evictionWeight() {
/* 288 */     return this.evictionWeight;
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
/*     */   @CheckReturnValue
/*     */   public CacheStats minus(CacheStats other) {
/* 301 */     return of(
/* 302 */         Math.max(0L, this.hitCount - other.hitCount), 
/* 303 */         Math.max(0L, this.missCount - other.missCount), 
/* 304 */         Math.max(0L, this.loadSuccessCount - other.loadSuccessCount), 
/* 305 */         Math.max(0L, this.loadFailureCount - other.loadFailureCount), 
/* 306 */         Math.max(0L, this.totalLoadTime - other.totalLoadTime), 
/* 307 */         Math.max(0L, this.evictionCount - other.evictionCount), 
/* 308 */         Math.max(0L, this.evictionWeight - other.evictionWeight));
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
/*     */   @CheckReturnValue
/*     */   public CacheStats plus(CacheStats other) {
/* 324 */     return of(
/* 325 */         saturatedAdd(this.hitCount, other.hitCount), 
/* 326 */         saturatedAdd(this.missCount, other.missCount), 
/* 327 */         saturatedAdd(this.loadSuccessCount, other.loadSuccessCount), 
/* 328 */         saturatedAdd(this.loadFailureCount, other.loadFailureCount), 
/* 329 */         saturatedAdd(this.totalLoadTime, other.totalLoadTime), 
/* 330 */         saturatedAdd(this.evictionCount, other.evictionCount), 
/* 331 */         saturatedAdd(this.evictionWeight, other.evictionWeight));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static long saturatedAdd(long a, long b) {
/* 340 */     long naiveSum = a + b;
/* 341 */     if (((((a ^ b) < 0L) ? 1 : 0) | (((a ^ naiveSum) >= 0L) ? 1 : 0)) != 0)
/*     */     {
/*     */       
/* 344 */       return naiveSum;
/*     */     }
/*     */     
/* 347 */     return Long.MAX_VALUE + (naiveSum >>> 63L ^ 0x1L);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 352 */     return Objects.hash(new Object[] { Long.valueOf(this.hitCount), Long.valueOf(this.missCount), Long.valueOf(this.loadSuccessCount), 
/* 353 */           Long.valueOf(this.loadFailureCount), Long.valueOf(this.totalLoadTime), Long.valueOf(this.evictionCount), Long.valueOf(this.evictionWeight) });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 358 */     if (o == this)
/* 359 */       return true; 
/* 360 */     if (!(o instanceof CacheStats)) {
/* 361 */       return false;
/*     */     }
/* 363 */     CacheStats other = (CacheStats)o;
/* 364 */     return (this.hitCount == other.hitCount && this.missCount == other.missCount && this.loadSuccessCount == other.loadSuccessCount && this.loadFailureCount == other.loadFailureCount && this.totalLoadTime == other.totalLoadTime && this.evictionCount == other.evictionCount && this.evictionWeight == other.evictionWeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 375 */     return getClass().getSimpleName() + "{hitCount=" + getClass().getSimpleName() + ", missCount=" + this.hitCount + ", loadSuccessCount=" + this.missCount + ", loadFailureCount=" + this.loadSuccessCount + ", totalLoadTime=" + this.loadFailureCount + ", evictionCount=" + this.totalLoadTime + ", evictionWeight=" + this.evictionCount + "}";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\stats\CacheStats.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */