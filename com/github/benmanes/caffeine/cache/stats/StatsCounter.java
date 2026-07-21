/*     */ package com.github.benmanes.caffeine.cache.stats;
/*     */ 
/*     */ import com.github.benmanes.caffeine.cache.RemovalCause;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface StatsCounter
/*     */ {
/*     */   void recordHits(int paramInt);
/*     */   
/*     */   void recordMisses(int paramInt);
/*     */   
/*     */   void recordLoadSuccess(long paramLong);
/*     */   
/*     */   void recordLoadFailure(long paramLong);
/*     */   
/*     */   void recordEviction(int paramInt, RemovalCause paramRemovalCause);
/*     */   
/*     */   CacheStats snapshot();
/*     */   
/*     */   static StatsCounter disabledStatsCounter() {
/* 101 */     return DisabledStatsCounter.INSTANCE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static StatsCounter guardedStatsCounter(StatsCounter statsCounter) {
/* 112 */     return (statsCounter instanceof GuardedStatsCounter) ? 
/* 113 */       statsCounter : 
/* 114 */       new GuardedStatsCounter(statsCounter);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\stats\StatsCounter.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */