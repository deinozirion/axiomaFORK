/*    */ package com.github.benmanes.caffeine.cache.stats;
/*    */ 
/*    */ import com.github.benmanes.caffeine.cache.RemovalCause;
/*    */ import java.util.Objects;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ enum DisabledStatsCounter
/*    */   implements StatsCounter
/*    */ {
/* 30 */   INSTANCE;
/*    */ 
/*    */   
/*    */   public void recordHits(int count) {}
/*    */ 
/*    */   
/*    */   public void recordMisses(int count) {}
/*    */ 
/*    */   
/*    */   public void recordLoadSuccess(long loadTime) {}
/*    */ 
/*    */   
/*    */   public void recordLoadFailure(long loadTime) {}
/*    */ 
/*    */   
/*    */   public void recordEviction(int weight, RemovalCause cause) {
/* 46 */     Objects.requireNonNull(cause);
/*    */   }
/*    */ 
/*    */   
/*    */   public CacheStats snapshot() {
/* 51 */     return CacheStats.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 56 */     return snapshot().toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\stats\DisabledStatsCounter.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */