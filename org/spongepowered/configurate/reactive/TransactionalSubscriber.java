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
/*    */ public interface TransactionalSubscriber<V>
/*    */   extends Subscriber<V>
/*    */ {
/*    */   default void submit(V item) {
/*    */     try {
/* 38 */       beginTransaction(item);
/* 39 */       commit();
/* 40 */     } catch (TransactionFailedException ex) {
/* 41 */       rollback();
/* 42 */     } catch (Exception ex) {
/* 43 */       rollback();
/* 44 */       throw ex;
/*    */     } 
/*    */   }
/*    */   
/*    */   void beginTransaction(V paramV) throws TransactionFailedException;
/*    */   
/*    */   void commit();
/*    */   
/*    */   void rollback();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\TransactionalSubscriber.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */