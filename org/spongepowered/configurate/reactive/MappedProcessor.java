/*     */ package org.spongepowered.configurate.reactive;
/*     */ 
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import org.spongepowered.configurate.util.CheckedFunction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class MappedProcessor<I, O>
/*     */   implements Processor.Transactional<I, O>
/*     */ {
/*     */   private final Processor.TransactionalIso<O> processor;
/*  28 */   private final AtomicReference<Disposable> disposable = new AtomicReference<>();
/*     */   private final CheckedFunction<? super I, ? extends O, TransactionFailedException> mapper;
/*     */   private final Publisher<I> parent;
/*     */   
/*     */   MappedProcessor(CheckedFunction<? super I, ? extends O, TransactionFailedException> mapper, Publisher<I> parent) {
/*  33 */     this.processor = (parent == null) ? Processor.<O>createTransactional() : Processor.<O>createTransactional(parent.executor());
/*  34 */     this.mapper = mapper;
/*  35 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   public Disposable subscribe(Subscriber<? super O> subscriber) {
/*  40 */     Disposable ret = this.processor.subscribe(subscriber);
/*  41 */     if (ret != NoOpDisposable.INSTANCE) {
/*  42 */       Disposable ours = this.disposable.updateAndGet(it -> 
/*  43 */           (it == null && this.parent != null) ? this.parent.subscribe(this) : it);
/*  44 */       if (ours == NoOpDisposable.INSTANCE) {
/*  45 */         this.processor.onClose();
/*  46 */         return NoOpDisposable.INSTANCE;
/*     */       } 
/*  48 */       return () -> {
/*     */           ret.dispose();
/*     */           if (!hasSubscribers()) {
/*     */             Disposable disposable = this.disposable.getAndSet(null);
/*     */             disposable.dispose();
/*     */           } 
/*     */         };
/*     */     } 
/*  56 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasSubscribers() {
/*  61 */     return this.processor.hasSubscribers();
/*     */   }
/*     */ 
/*     */   
/*     */   public Executor executor() {
/*  66 */     return this.processor.executor();
/*     */   }
/*     */ 
/*     */   
/*     */   public void beginTransaction(I newValue) throws TransactionFailedException {
/*  71 */     this.processor.beginTransaction((O)this.mapper.apply(newValue));
/*     */   }
/*     */ 
/*     */   
/*     */   public void commit() {
/*  76 */     this.processor.commit();
/*     */   }
/*     */ 
/*     */   
/*     */   public void rollback() {
/*  81 */     this.processor.rollback();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onError(Throwable thrown) {
/*  86 */     this.processor.onError(thrown);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClose() {
/*  91 */     Disposable disposable = this.disposable.getAndSet(null);
/*  92 */     if (disposable != null) {
/*  93 */       disposable.dispose();
/*     */     }
/*  95 */     this.processor.onClose();
/*     */   }
/*     */ 
/*     */   
/*     */   public void inject(O element) {
/* 100 */     this.processor.submit(element);
/*     */   }
/*     */ 
/*     */   
/*     */   public void fallbackHandler(Subscriber<O> subscriber) {
/* 105 */     this.processor.fallbackHandler(subscriber);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean closeIfUnsubscribed() {
/* 110 */     if (this.processor.closeIfUnsubscribed()) {
/* 111 */       Disposable disposable = this.disposable.getAndSet(null);
/* 112 */       if (disposable != null) {
/* 113 */         disposable.dispose();
/*     */       }
/* 115 */       return true;
/*     */     } 
/* 117 */     return false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\MappedProcessor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */