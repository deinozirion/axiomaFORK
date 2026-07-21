/*    */ package com.github.benmanes.caffeine.cache;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.concurrent.Future;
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
/*    */ final class Pacer
/*    */ {
/* 35 */   static final long TOLERANCE = Caffeine.ceilingPowerOfTwo(TimeUnit.SECONDS.toNanos(1L));
/*    */   
/*    */   final Scheduler scheduler;
/*    */   
/*    */   long nextFireTime;
/*    */   Future<?> future;
/*    */   
/*    */   Pacer(Scheduler scheduler) {
/* 43 */     this.scheduler = Objects.<Scheduler>requireNonNull(scheduler);
/*    */   }
/*    */ 
/*    */   
/*    */   public void schedule(Executor executor, Runnable command, long now, long delay) {
/* 48 */     long scheduleAt = now + delay;
/*    */     
/* 50 */     if (this.future == null) {
/*    */       
/* 52 */       if (this.nextFireTime != 0L) {
/*    */         return;
/*    */       }
/* 55 */     } else if (this.nextFireTime - now > 0L) {
/*    */       
/* 57 */       if (maySkip(scheduleAt)) {
/*    */         return;
/*    */       }
/* 60 */       this.future.cancel(false);
/*    */     } 
/* 62 */     long actualDelay = calculateSchedule(now, delay, scheduleAt);
/* 63 */     this.future = this.scheduler.schedule(executor, command, actualDelay, TimeUnit.NANOSECONDS);
/*    */   }
/*    */ 
/*    */   
/*    */   public void cancel() {
/* 68 */     if (this.future != null) {
/* 69 */       this.future.cancel(false);
/* 70 */       this.nextFireTime = 0L;
/* 71 */       this.future = null;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   boolean maySkip(long scheduleAt) {
/* 79 */     long delta = scheduleAt - this.nextFireTime;
/* 80 */     return (delta >= 0L || -delta <= TOLERANCE);
/*    */   }
/*    */ 
/*    */   
/*    */   long calculateSchedule(long now, long delay, long scheduleAt) {
/* 85 */     if (delay <= TOLERANCE) {
/*    */       
/* 87 */       this.nextFireTime = now + TOLERANCE;
/* 88 */       return TOLERANCE;
/*    */     } 
/* 90 */     this.nextFireTime = scheduleAt;
/* 91 */     return delay;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Pacer.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */