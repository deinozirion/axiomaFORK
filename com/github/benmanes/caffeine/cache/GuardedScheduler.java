/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.Future;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class GuardedScheduler
/*     */   implements Scheduler, Serializable
/*     */ {
/* 131 */   private static final System.Logger logger = System.getLogger(GuardedScheduler.class.getName());
/*     */   
/*     */   private static final long serialVersionUID = 1L;
/*     */   
/*     */   final Scheduler delegate;
/*     */   
/*     */   GuardedScheduler(Scheduler delegate) {
/* 138 */     this.delegate = Objects.<Scheduler>requireNonNull(delegate);
/*     */   }
/*     */ 
/*     */   
/*     */   public Future<?> schedule(Executor executor, Runnable command, long delay, TimeUnit unit) {
/*     */     try {
/* 144 */       Future<?> future = this.delegate.schedule(executor, command, delay, unit);
/* 145 */       return (future == null) ? DisabledFuture.INSTANCE : future;
/* 146 */     } catch (Throwable t) {
/* 147 */       logger.log(System.Logger.Level.WARNING, "Exception thrown by scheduler; discarded task", t);
/* 148 */       return DisabledFuture.INSTANCE;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\GuardedScheduler.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */