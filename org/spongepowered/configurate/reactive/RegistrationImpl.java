/*    */ package org.spongepowered.configurate.reactive;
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
/*    */ class RegistrationImpl<V>
/*    */   implements AbstractProcessor.Registration<V>
/*    */ {
/*    */   final ProcessorImpl<V> holder;
/*    */   final Subscriber<? super V> subscriber;
/*    */   
/*    */   RegistrationImpl(ProcessorImpl<V> holder, Subscriber<? super V> subscriber) {
/* 30 */     this.holder = holder;
/* 31 */     this.subscriber = subscriber;
/*    */   }
/*    */ 
/*    */   
/*    */   public void dispose() {
/* 36 */     if (this.holder.registrations.remove(this)) {
/* 37 */       this.holder.subscriberCount.getAndDecrement();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void submit(V newValue) {
/* 43 */     this.subscriber.submit(newValue);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onClose() {
/* 48 */     this.subscriber.onClose();
/*    */   }
/*    */ 
/*    */   
/*    */   public void onError(Throwable e) {
/* 53 */     this.subscriber.onError(e);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\RegistrationImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */