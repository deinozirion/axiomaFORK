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
/*    */ 
/*    */ 
/*    */ 
/*    */ final class GuardedStatsCounter
/*    */   implements StatsCounter
/*    */ {
/* 33 */   static final System.Logger logger = System.getLogger(GuardedStatsCounter.class.getName());
/*    */   
/*    */   final StatsCounter delegate;
/*    */   
/*    */   GuardedStatsCounter(StatsCounter delegate) {
/* 38 */     this.delegate = Objects.<StatsCounter>requireNonNull(delegate);
/*    */   }
/*    */ 
/*    */   
/*    */   public void recordHits(int count) {
/*    */     try {
/* 44 */       this.delegate.recordHits(count);
/* 45 */     } catch (Throwable t) {
/* 46 */       logger.log(System.Logger.Level.WARNING, "Exception thrown by stats counter", t);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void recordMisses(int count) {
/*    */     try {
/* 53 */       this.delegate.recordMisses(count);
/* 54 */     } catch (Throwable t) {
/* 55 */       logger.log(System.Logger.Level.WARNING, "Exception thrown by stats counter", t);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void recordLoadSuccess(long loadTime) {
/*    */     try {
/* 62 */       this.delegate.recordLoadSuccess(loadTime);
/* 63 */     } catch (Throwable t) {
/* 64 */       logger.log(System.Logger.Level.WARNING, "Exception thrown by stats counter", t);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void recordLoadFailure(long loadTime) {
/*    */     try {
/* 71 */       this.delegate.recordLoadFailure(loadTime);
/* 72 */     } catch (Throwable t) {
/* 73 */       logger.log(System.Logger.Level.WARNING, "Exception thrown by stats counter", t);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void recordEviction(int weight, RemovalCause cause) {
/* 79 */     Objects.requireNonNull(cause);
/*    */     try {
/* 81 */       this.delegate.recordEviction(weight, cause);
/* 82 */     } catch (Throwable t) {
/* 83 */       logger.log(System.Logger.Level.WARNING, "Exception thrown by stats counter", t);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public CacheStats snapshot() {
/*    */     try {
/* 90 */       return this.delegate.snapshot();
/* 91 */     } catch (Throwable t) {
/* 92 */       logger.log(System.Logger.Level.WARNING, "Exception thrown by stats counter", t);
/* 93 */       return CacheStats.empty();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 99 */     return this.delegate.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\stats\GuardedStatsCounter.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */