/*    */ package org.spongepowered.configurate.reactive;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ import java.util.concurrent.Executor;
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
/*    */ class TransactionalProcessorImpl<V>
/*    */   extends AbstractProcessor<V, TransactionalRegistration<V>>
/*    */   implements Processor.TransactionalIso<V>
/*    */ {
/*    */   protected TransactionalProcessorImpl(Executor executor) {
/* 27 */     super(executor);
/*    */   }
/*    */ 
/*    */   
/*    */   public void submit(V item) {
/* 32 */     this.executor.execute(() -> super.submit((V)item));
/*    */   }
/*    */ 
/*    */   
/*    */   public void beginTransaction(V newValue) throws TransactionFailedException {
/* 37 */     if (this.subscriberCount.get() >= 0) {
/* 38 */       boolean handled = false;
/* 39 */       for (Iterator<TransactionalRegistration<V>> it = this.registrations.iterator(); it.hasNext(); ) {
/* 40 */         TransactionalRegistration<V> reg = it.next();
/*    */         try {
/* 42 */           handled = true;
/* 43 */           reg.beginTransaction(newValue);
/* 44 */         } catch (TransactionFailedException ex) {
/* 45 */           throw ex;
/* 46 */         } catch (Exception t) {
/* 47 */           it.remove();
/* 48 */           this.subscriberCount.getAndDecrement();
/* 49 */           reg.onError(t);
/*    */         } 
/*    */       } 
/* 52 */       if (!handled) {
/* 53 */         Subscriber<V> fallback = this.fallbackHandler;
/* 54 */         if (fallback != null) {
/* 55 */           fallback.submit(newValue);
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void commit() {
/* 63 */     forEachOrRemove(TransactionalRegistration::commit);
/*    */   }
/*    */ 
/*    */   
/*    */   public void rollback() {
/* 68 */     forEachOrRemove(TransactionalRegistration::rollback);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected TransactionalRegistration<V> createRegistration(Subscriber<? super V> sub) {
/* 74 */     if (sub instanceof TransactionalSubscriber) {
/* 75 */       return new TransactionalRegistration.Fully<>(this, (TransactionalSubscriber<? super V>)sub);
/*    */     }
/* 77 */     return new TransactionalRegistration.Wrapped<>(this, sub);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\TransactionalProcessorImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */