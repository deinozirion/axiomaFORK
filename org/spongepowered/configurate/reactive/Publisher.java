/*     */ package org.spongepowered.configurate.reactive;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.ForkJoinPool;
/*     */ import org.spongepowered.configurate.util.CheckedFunction;
/*     */ import org.spongepowered.configurate.util.CheckedSupplier;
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
/*     */ public interface Publisher<V>
/*     */ {
/*     */   static <V, E extends Exception> Publisher<V> execute(CheckedSupplier<V, E> action) {
/*  53 */     return execute(action, ForkJoinPool.commonPool());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <V, E extends Exception> Publisher<V> execute(CheckedSupplier<V, E> action, Executor executor) {
/*  71 */     return new ExecutePublisher<>((CheckedSupplier<V, ? extends Exception>)Objects.requireNonNull(action, "action"), Objects.<Executor>requireNonNull(executor, "executor"));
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
/*     */   
/*     */   Disposable subscribe(Subscriber<? super V> paramSubscriber);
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
/*     */   boolean hasSubscribers();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <R> Publisher<R> map(CheckedFunction<? super V, ? extends R, TransactionFailedException> mapper) {
/* 105 */     return new MappedProcessor<>(mapper, this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Cached<V> cache() {
/* 116 */     return cache(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Cached<V> cache(V initialValue) {
/* 127 */     return new CachedPublisher<>(this, initialValue);
/*     */   }
/*     */   
/*     */   Executor executor();
/*     */   
/*     */   public static interface Cached<V> extends Publisher<V> {
/*     */     V get();
/*     */     
/*     */     void submit(V param1V);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\Publisher.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */