/*     */ package org.spongepowered.configurate.reactive;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import java.util.function.Consumer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class AbstractProcessor<V, R extends AbstractProcessor.Registration<V>>
/*     */   implements Processor.Iso<V>
/*     */ {
/*     */   private static final int CLOSED_VALUE = -1073741824;
/*  37 */   final AtomicInteger subscriberCount = new AtomicInteger();
/*     */   volatile Subscriber<V> fallbackHandler;
/*  39 */   protected final Set<R> registrations = ConcurrentHashMap.newKeySet();
/*     */   protected final Executor executor;
/*     */   
/*     */   protected AbstractProcessor(Executor executor) {
/*  43 */     this.executor = executor;
/*     */   }
/*     */ 
/*     */   
/*     */   public Executor executor() {
/*  48 */     return this.executor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Disposable subscribe(Subscriber<? super V> subscriber) {
/*  55 */     if (this.subscriberCount.get() < 0 || this.subscriberCount.incrementAndGet() <= 0) {
/*  56 */       subscriber.onError(new IllegalStateException("Processor " + this + " is already closed!"));
/*     */       
/*  58 */       this.subscriberCount.set(-1073741824);
/*  59 */       return NoOpDisposable.INSTANCE;
/*     */     } 
/*  61 */     R reg = createRegistration(subscriber);
/*  62 */     this.registrations.add(reg);
/*  63 */     return (Disposable)reg;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasSubscribers() {
/*  68 */     return (this.subscriberCount.get() > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onError(Throwable thrown) {
/*  73 */     super.onError(thrown);
/*  74 */     onClose();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClose() {
/*  79 */     this.executor.execute(() -> {
/*     */           this.subscriberCount.set(-1073741824);
/*     */           for (Registration<V> reg : this.registrations) {
/*     */             try {
/*     */               reg.onClose();
/*  84 */             } catch (Exception exception) {}
/*     */           } 
/*     */           this.registrations.clear();
/*     */         });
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
/*     */   protected void forEachOrRemove(Consumer<R> processor) {
/*  99 */     for (Iterator<R> it = this.registrations.iterator(); it.hasNext(); ) {
/* 100 */       Registration registration = (Registration)it.next();
/*     */       try {
/* 102 */         processor.accept((R)registration);
/* 103 */       } catch (Exception t) {
/* 104 */         it.remove();
/* 105 */         this.subscriberCount.getAndDecrement();
/*     */         try {
/* 107 */           registration.onError(t);
/* 108 */         } catch (Exception t2) {
/* 109 */           super.onError(t2);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void fallbackHandler(Subscriber<V> subscriber) {
/* 117 */     this.fallbackHandler = subscriber;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean closeIfUnsubscribed() {
/* 122 */     this.executor.execute(() -> {
/*     */           if (this.subscriberCount.compareAndSet(0, -1073741824)) {
/*     */             for (Registration<V> reg : this.registrations) {
/*     */               reg.onClose();
/*     */             }
/*     */             this.registrations.clear();
/*     */           } 
/*     */         });
/* 130 */     return (this.subscriberCount.get() <= 0);
/*     */   }
/*     */   
/*     */   protected abstract R createRegistration(Subscriber<? super V> paramSubscriber);
/*     */   
/*     */   protected static interface Registration<V> extends Disposable {
/*     */     void submit(V param1V);
/*     */     
/*     */     void onClose();
/*     */     
/*     */     void onError(Throwable param1Throwable);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\AbstractProcessor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */