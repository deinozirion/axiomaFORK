/*     */ package org.spongepowered.configurate.reactive;
/*     */ 
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.ForkJoinPool;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Processor<I, O>
/*     */   extends Publisher<O>, Subscriber<I>
/*     */ {
/*     */   static <V> Iso<V> create() {
/*  52 */     return create(ForkJoinPool.commonPool());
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
/*     */   static <V> Iso<V> create(Executor executor) {
/*  65 */     return new ProcessorImpl<>(executor);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <V> TransactionalIso<V> createTransactional() {
/*  76 */     return createTransactional(ForkJoinPool.commonPool());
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
/*     */   static <V> TransactionalIso<V> createTransactional(Executor exec) {
/*  90 */     return new TransactionalProcessorImpl<>(exec);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <R> Processor<O, R> map(CheckedFunction<? super O, ? extends R, TransactionFailedException> mapper) {
/*  98 */     return new MappedProcessor<>(mapper, this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void inject(O paramO);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void fallbackHandler(Subscriber<O> paramSubscriber);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean closeIfUnsubscribed();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface TransactionalIso<V>
/*     */     extends Transactional<V, V>, Iso<V> {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface Transactional<I, O>
/*     */     extends Processor<I, O>, Publisher<O>, TransactionalSubscriber<I> {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface Iso<V>
/*     */     extends Processor<V, V>
/*     */   {
/*     */     default void inject(V element) {
/* 142 */       submit(element);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\Processor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */