/*     */ package com.github.benmanes.caffeine.cache.stats;
/*     */ 
/*     */ import com.github.benmanes.caffeine.cache.RemovalCause;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.LongAdder;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ConcurrentStatsCounter
/*     */   implements StatsCounter
/*     */ {
/*  43 */   private final LongAdder hitCount = new LongAdder();
/*  44 */   private final LongAdder missCount = new LongAdder();
/*  45 */   private final LongAdder loadSuccessCount = new LongAdder();
/*  46 */   private final LongAdder loadFailureCount = new LongAdder();
/*  47 */   private final LongAdder totalLoadTime = new LongAdder();
/*  48 */   private final LongAdder evictionCount = new LongAdder();
/*  49 */   private final LongAdder evictionWeight = new LongAdder();
/*     */ 
/*     */ 
/*     */   
/*     */   public void recordHits(int count) {
/*  54 */     this.hitCount.add(count);
/*     */   }
/*     */ 
/*     */   
/*     */   public void recordMisses(int count) {
/*  59 */     this.missCount.add(count);
/*     */   }
/*     */ 
/*     */   
/*     */   public void recordLoadSuccess(long loadTime) {
/*  64 */     this.loadSuccessCount.increment();
/*  65 */     this.totalLoadTime.add(loadTime);
/*     */   }
/*     */ 
/*     */   
/*     */   public void recordLoadFailure(long loadTime) {
/*  70 */     this.loadFailureCount.increment();
/*  71 */     this.totalLoadTime.add(loadTime);
/*     */   }
/*     */ 
/*     */   
/*     */   public void recordEviction(int weight, RemovalCause cause) {
/*  76 */     Objects.requireNonNull(cause);
/*  77 */     this.evictionCount.increment();
/*  78 */     this.evictionWeight.add(weight);
/*     */   }
/*     */ 
/*     */   
/*     */   public CacheStats snapshot() {
/*  83 */     return CacheStats.of(
/*  84 */         negativeToMaxValue(this.hitCount.sum()), 
/*  85 */         negativeToMaxValue(this.missCount.sum()), 
/*  86 */         negativeToMaxValue(this.loadSuccessCount.sum()), 
/*  87 */         negativeToMaxValue(this.loadFailureCount.sum()), 
/*  88 */         negativeToMaxValue(this.totalLoadTime.sum()), 
/*  89 */         negativeToMaxValue(this.evictionCount.sum()), 
/*  90 */         negativeToMaxValue(this.evictionWeight.sum()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static long negativeToMaxValue(long value) {
/*  95 */     return (value >= 0L) ? value : Long.MAX_VALUE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void incrementBy(StatsCounter other) {
/* 104 */     CacheStats otherStats = other.snapshot();
/* 105 */     this.hitCount.add(otherStats.hitCount());
/* 106 */     this.missCount.add(otherStats.missCount());
/* 107 */     this.loadSuccessCount.add(otherStats.loadSuccessCount());
/* 108 */     this.loadFailureCount.add(otherStats.loadFailureCount());
/* 109 */     this.totalLoadTime.add(otherStats.totalLoadTime());
/* 110 */     this.evictionCount.add(otherStats.evictionCount());
/* 111 */     this.evictionWeight.add(otherStats.evictionWeight());
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 116 */     return snapshot().toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\stats\ConcurrentStatsCounter.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */