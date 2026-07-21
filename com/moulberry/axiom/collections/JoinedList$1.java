/*    */ package com.moulberry.axiom.collections;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ import java.util.NoSuchElementException;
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
/*    */ class null
/*    */   implements Iterator<E>
/*    */ {
/* 37 */   private final Iterator<E> firstIterator = JoinedList.this.first.iterator();
/* 38 */   private final Iterator<E> secondIterator = JoinedList.this.second.iterator();
/*    */   
/*    */   private boolean iteratingFirst = true;
/*    */   
/*    */   public boolean hasNext() {
/* 43 */     if (this.iteratingFirst) {
/* 44 */       boolean hasNext = this.firstIterator.hasNext();
/* 45 */       if (hasNext) return true; 
/* 46 */       this.iteratingFirst = false;
/*    */     } 
/* 48 */     return this.secondIterator.hasNext();
/*    */   }
/*    */ 
/*    */   
/*    */   public E next() {
/* 53 */     if (!hasNext()) throw new NoSuchElementException(); 
/* 54 */     if (this.iteratingFirst) {
/* 55 */       return this.firstIterator.next();
/*    */     }
/* 57 */     return this.secondIterator.next();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void remove() {
/* 63 */     if (!hasNext()) throw new NoSuchElementException(); 
/* 64 */     if (this.iteratingFirst) {
/* 65 */       this.firstIterator.remove();
/*    */     } else {
/* 67 */       this.secondIterator.remove();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\JoinedList$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */