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
/*    */ 
/*    */ class ProcessorImpl<V>
/*    */   extends AbstractProcessor<V, RegistrationImpl<V>>
/*    */   implements Processor.Iso<V>
/*    */ {
/*    */   ProcessorImpl(Executor exec) {
/* 28 */     super(exec);
/*    */   }
/*    */ 
/*    */   
/*    */   public void submit(V value) {
/* 33 */     if (this.subscriberCount.get() >= 0) {
/* 34 */       boolean handled = false;
/* 35 */       for (Iterator<RegistrationImpl<V>> it = this.registrations.iterator(); it.hasNext(); ) {
/* 36 */         RegistrationImpl<V> reg = it.next();
/*    */         try {
/* 38 */           handled = true;
/* 39 */           reg.submit(value);
/* 40 */         } catch (Exception t) {
/* 41 */           it.remove();
/* 42 */           this.subscriberCount.getAndDecrement();
/* 43 */           reg.subscriber.onError(t);
/*    */         } 
/*    */       } 
/* 46 */       if (!handled) {
/* 47 */         Subscriber<V> fallback = this.fallbackHandler;
/* 48 */         if (fallback != null) {
/* 49 */           fallback.submit(value);
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected RegistrationImpl<V> createRegistration(Subscriber<? super V> sub) {
/* 57 */     return new RegistrationImpl<>(this, sub);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\ProcessorImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */