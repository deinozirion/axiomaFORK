/*     */ package com.moulberry.axiom.collections.list;
/*     */ 
/*     */ import java.util.ConcurrentModificationException;
/*     */ import java.util.Iterator;
/*     */ import java.util.NoSuchElementException;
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
/*     */ class null
/*     */   implements Iterator<E>
/*     */ {
/* 187 */   private E lastReturned = null;
/* 188 */   private E next = IntrusiveLinkedList.this.head;
/* 189 */   private int expectedModCount = IntrusiveLinkedList.this.modCount;
/*     */ 
/*     */   
/*     */   public boolean hasNext() {
/* 193 */     return (this.next != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public E next() {
/* 198 */     checkForComodification();
/* 199 */     if (!hasNext()) {
/* 200 */       throw new NoSuchElementException();
/*     */     }
/*     */     
/* 203 */     this.lastReturned = this.next;
/* 204 */     this.next = ((IntrusiveLinkedElement)this.next).next;
/* 205 */     return this.lastReturned;
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove() {
/* 210 */     checkForComodification();
/* 211 */     if (this.lastReturned == null) {
/* 212 */       throw new IllegalStateException();
/*     */     }
/*     */     
/* 215 */     IntrusiveLinkedList.this.remove(this.lastReturned);
/* 216 */     this.expectedModCount++;
/* 217 */     this.lastReturned = null;
/*     */   }
/*     */   
/*     */   private void checkForComodification() {
/* 221 */     if (IntrusiveLinkedList.this.modCount != this.expectedModCount)
/* 222 */       throw new ConcurrentModificationException(); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\list\IntrusiveLinkedList$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */