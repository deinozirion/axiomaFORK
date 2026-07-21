/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.Future;
/*     */ import java.util.concurrent.ScheduledExecutorService;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ExecutorServiceScheduler
/*     */   implements Scheduler, Serializable
/*     */ {
/* 100 */   private static final System.Logger logger = System.getLogger(ExecutorServiceScheduler.class.getName());
/*     */   
/*     */   private static final long serialVersionUID = 1L;
/*     */   
/*     */   final ScheduledExecutorService scheduledExecutorService;
/*     */   
/*     */   ExecutorServiceScheduler(ScheduledExecutorService scheduledExecutorService) {
/* 107 */     this.scheduledExecutorService = Objects.<ScheduledExecutorService>requireNonNull(scheduledExecutorService);
/*     */   }
/*     */ 
/*     */   
/*     */   public Future<?> schedule(Executor executor, Runnable command, long delay, TimeUnit unit) {
/* 112 */     Objects.requireNonNull(executor);
/* 113 */     Objects.requireNonNull(command);
/* 114 */     Objects.requireNonNull(unit);
/*     */     
/* 116 */     if (this.scheduledExecutorService.isShutdown()) {
/* 117 */       return DisabledFuture.INSTANCE;
/*     */     }
/* 119 */     return this.scheduledExecutorService.schedule(() -> {
/*     */           try {
/*     */             executor.execute(command);
/* 122 */           } catch (Throwable t) {
/*     */             logger.log(System.Logger.Level.WARNING, "Exception thrown when submitting scheduled task", t);
/*     */             throw t;
/*     */           } 
/*     */         }delay, unit);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\ExecutorServiceScheduler.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */