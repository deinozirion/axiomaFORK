/*    */ package com.github.benmanes.caffeine.cache;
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
/*    */ final class WriteOrderDeque<E extends WriteOrderDeque.WriteOrder<E>>
/*    */   extends AbstractLinkedDeque<E>
/*    */ {
/*    */   public boolean contains(Object o) {
/* 34 */     return (o instanceof WriteOrder && contains((WriteOrder)o));
/*    */   }
/*    */ 
/*    */   
/*    */   boolean contains(WriteOrder<?> e) {
/* 39 */     return (e.getPreviousInWriteOrder() != null || e
/* 40 */       .getNextInWriteOrder() != null || e == this.first);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean remove(Object o) {
/* 47 */     return (o instanceof WriteOrder && remove((E)o));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean remove(E e) {
/* 52 */     if (contains((WriteOrder<?>)e)) {
/* 53 */       unlink(e);
/* 54 */       return true;
/*    */     } 
/* 56 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public E getPrevious(E e) {
/* 61 */     return e.getPreviousInWriteOrder();
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPrevious(E e, E prev) {
/* 66 */     e.setPreviousInWriteOrder(prev);
/*    */   }
/*    */ 
/*    */   
/*    */   public E getNext(E e) {
/* 71 */     return e.getNextInWriteOrder();
/*    */   }
/*    */ 
/*    */   
/*    */   public void setNext(E e, E next) {
/* 76 */     e.setNextInWriteOrder(next);
/*    */   }
/*    */   
/*    */   static interface WriteOrder<T extends WriteOrder<T>> {
/*    */     T getPreviousInWriteOrder();
/*    */     
/*    */     void setPreviousInWriteOrder(T param1T);
/*    */     
/*    */     T getNextInWriteOrder();
/*    */     
/*    */     void setNextInWriteOrder(T param1T);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\WriteOrderDeque.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */