/*    */ package com.github.benmanes.caffeine.cache;
/*    */ 
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.concurrent.Future;
/*    */ import java.util.concurrent.ScheduledExecutorService;
/*    */ import java.util.concurrent.TimeUnit;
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
/*    */ @FunctionalInterface
/*    */ public interface Scheduler
/*    */ {
/*    */   Future<?> schedule(Executor paramExecutor, Runnable paramRunnable, long paramLong, TimeUnit paramTimeUnit);
/*    */   
/*    */   static Scheduler disabledScheduler() {
/* 54 */     return DisabledScheduler.INSTANCE;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static Scheduler systemScheduler() {
/* 64 */     return SystemScheduler.INSTANCE;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static Scheduler forScheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
/* 74 */     return new ExecutorServiceScheduler(scheduledExecutorService);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static Scheduler guardedScheduler(Scheduler scheduler) {
/* 85 */     return (scheduler instanceof GuardedScheduler) ? scheduler : new GuardedScheduler(scheduler);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Scheduler.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */