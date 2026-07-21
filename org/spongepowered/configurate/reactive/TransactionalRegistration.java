/*     */ package org.spongepowered.configurate.reactive;
/*     */ 
/*     */ import com.google.errorprone.annotations.concurrent.LockMethod;
/*     */ import com.google.errorprone.annotations.concurrent.UnlockMethod;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import java.util.concurrent.locks.Lock;
/*     */ import java.util.concurrent.locks.ReentrantLock;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ interface TransactionalRegistration<V>
/*     */   extends AbstractProcessor.Registration<V>
/*     */ {
/*     */   TransactionalProcessorImpl<V> holder();
/*     */   
/*     */   default void dispose() {
/*  37 */     if ((holder()).registrations.remove(this)) {
/*  38 */       (holder()).subscriberCount.getAndDecrement();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   default void submit(V value) {
/*     */     try {
/*  45 */       beginTransaction(value);
/*  46 */       commit();
/*  47 */     } catch (TransactionFailedException ex) {
/*  48 */       rollback();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void beginTransaction(V paramV) throws TransactionFailedException;
/*     */ 
/*     */   
/*     */   void commit();
/*     */ 
/*     */   
/*     */   void rollback();
/*     */ 
/*     */   
/*     */   public static class Wrapped<V>
/*     */     implements TransactionalRegistration<V>
/*     */   {
/*  66 */     private final AtomicReference<V> active = new AtomicReference<>();
/*     */     private final TransactionalProcessorImpl<V> holder;
/*     */     private final Subscriber<? super V> sub;
/*     */     
/*     */     Wrapped(TransactionalProcessorImpl<V> holder, Subscriber<? super V> sub) {
/*  71 */       this.holder = holder;
/*  72 */       this.sub = sub;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public TransactionalProcessorImpl<V> holder() {
/*  78 */       return this.holder;
/*     */     }
/*     */ 
/*     */     
/*     */     public void beginTransaction(V value) {
/*  83 */       this.active.set(value);
/*     */     }
/*     */ 
/*     */     
/*     */     public void commit() {
/*  88 */       V active = this.active.getAndSet(null);
/*  89 */       if (active != null) {
/*  90 */         this.sub.submit(active);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void rollback() {
/*  96 */       this.active.set(null);
/*     */     }
/*     */ 
/*     */     
/*     */     public void onClose() {
/* 101 */       this.sub.onClose();
/*     */     }
/*     */ 
/*     */     
/*     */     public void onError(Throwable e) {
/* 106 */       this.sub.onError(e);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Fully<V>
/*     */     implements TransactionalRegistration<V>
/*     */   {
/*     */     private final TransactionalProcessorImpl<V> holder;
/*     */ 
/*     */     
/*     */     private final TransactionalSubscriber<? super V> sub;
/*     */ 
/*     */     
/* 121 */     private final Lock lock = new ReentrantLock();
/*     */     
/*     */     Fully(TransactionalProcessorImpl<V> holder, TransactionalSubscriber<? super V> sub) {
/* 124 */       this.holder = holder;
/* 125 */       this.sub = sub;
/*     */     }
/*     */ 
/*     */     
/*     */     public TransactionalProcessorImpl<V> holder() {
/* 130 */       return this.holder;
/*     */     }
/*     */ 
/*     */     
/*     */     @LockMethod({"lock"})
/*     */     public void beginTransaction(V value) throws TransactionFailedException {
/* 136 */       this.lock.lock();
/* 137 */       this.sub.beginTransaction(value);
/*     */     }
/*     */ 
/*     */     
/*     */     @UnlockMethod({"lock"})
/*     */     public void commit() {
/*     */       try {
/* 144 */         this.sub.commit();
/*     */       } finally {
/*     */         try {
/* 147 */           this.lock.unlock();
/* 148 */         } catch (IllegalMonitorStateException illegalMonitorStateException) {}
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @UnlockMethod({"lock"})
/*     */     public void rollback() {
/*     */       try {
/* 158 */         this.sub.rollback();
/*     */       } finally {
/*     */         try {
/* 161 */           this.lock.unlock();
/* 162 */         } catch (IllegalMonitorStateException illegalMonitorStateException) {}
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void onClose() {
/* 170 */       this.sub.onClose();
/*     */     }
/*     */ 
/*     */     
/*     */     public void onError(Throwable e) {
/* 175 */       this.sub.onError(e);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\TransactionalRegistration.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */