/*    */ package org.spongepowered.configurate.reactive;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.concurrent.atomic.AtomicBoolean;
/*    */ import org.spongepowered.configurate.util.CheckedSupplier;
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
/*    */ class ExecutePublisher<V>
/*    */   implements Publisher<V>
/*    */ {
/*    */   private final CompletableFuture<V> actor;
/*    */   private final Executor executor;
/*    */   
/*    */   ExecutePublisher(CheckedSupplier<V, ? extends Exception> action, Executor exec) {
/* 40 */     this.actor = new CompletableFuture<>();
/* 41 */     exec.execute(() -> {
/*    */           try {
/*    */             this.actor.complete((V)action.get());
/* 44 */           } catch (Exception ex) {
/*    */             this.actor.completeExceptionally(ex);
/*    */           } 
/*    */         });
/* 48 */     this.executor = exec;
/*    */   }
/*    */ 
/*    */   
/*    */   public Disposable subscribe(Subscriber<? super V> subscriber) {
/* 53 */     AtomicBoolean subscribed = new AtomicBoolean();
/* 54 */     this.actor.whenCompleteAsync((value, err) -> {
/*    */           if (subscribed.compareAndSet(true, false)) {
/*    */             if (err != null) {
/*    */               subscriber.onError(err);
/*    */             } else {
/*    */               try {
/*    */                 subscriber.submit(value);
/*    */                 subscriber.onClose();
/* 62 */               } catch (Exception t) {
/*    */                 subscriber.onError(t);
/*    */               } 
/*    */             } 
/*    */           }
/* 67 */         }this.executor).exceptionally(ex -> {
/*    */           throw new Error(ex);
/*    */         });
/* 70 */     return () -> subscribed.set(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasSubscribers() {
/* 75 */     return (!this.actor.isDone() && this.actor.getNumberOfDependents() > 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public Executor executor() {
/* 80 */     return this.executor;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\ExecutePublisher.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */