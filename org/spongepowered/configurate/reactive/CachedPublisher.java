/*     */ package org.spongepowered.configurate.reactive;
/*     */ 
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.Executor;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class CachedPublisher<V>
/*     */   implements Publisher.Cached<V>, AutoCloseable
/*     */ {
/*     */   private final Publisher<V> parent;
/*  38 */   private final Set<Subscriber<? super V>> subscribers = ConcurrentHashMap.newKeySet();
/*     */   private volatile V value;
/*     */   private final Disposable closer;
/*     */   
/*     */   CachedPublisher(Publisher<V> parent, V initialValue) {
/*  43 */     this.parent = parent;
/*  44 */     if (initialValue != null) {
/*  45 */       this.value = initialValue;
/*     */     }
/*  47 */     this.closer = this.parent.subscribe(next -> this.value = (V)next);
/*     */   }
/*     */ 
/*     */   
/*     */   public Disposable subscribe(Subscriber<? super V> subscriber) {
/*  52 */     Disposable disp = this.parent.subscribe(subscriber);
/*  53 */     if (disp != NoOpDisposable.INSTANCE) {
/*  54 */       this.subscribers.add(subscriber);
/*  55 */       V value = this.value;
/*  56 */       if (value != null) {
/*  57 */         subscriber.submit(value);
/*     */       }
/*  59 */       return () -> {
/*     */           this.subscribers.remove(subscriber);
/*     */           disp.dispose();
/*     */         };
/*     */     } 
/*  64 */     return disp;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasSubscribers() {
/*  70 */     return !this.subscribers.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public Publisher.Cached<V> cache() {
/*  75 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Publisher.Cached<V> cache(V initialValue) {
/*  80 */     if (this.value == null && initialValue != null) {
/*  81 */       this.value = initialValue;
/*     */     }
/*  83 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Executor executor() {
/*  88 */     return this.parent.executor();
/*     */   }
/*     */ 
/*     */   
/*     */   public V get() {
/*  93 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void submit(V value) {
/*  98 */     this.value = value;
/*  99 */     this.subscribers.forEach(it -> it.submit(value));
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 104 */     this.closer.dispose();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\CachedPublisher.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */