/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import java.util.Deque;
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
/*     */ interface LinkedDeque<E>
/*     */   extends Deque<E>
/*     */ {
/*     */   boolean isFirst(E paramE);
/*     */   
/*     */   boolean isLast(E paramE);
/*     */   
/*     */   void moveToFront(E paramE);
/*     */   
/*     */   void moveToBack(E paramE);
/*     */   
/*     */   E getPrevious(E paramE);
/*     */   
/*     */   void setPrevious(E paramE1, E paramE2);
/*     */   
/*     */   E getNext(E paramE);
/*     */   
/*     */   void setNext(E paramE1, E paramE2);
/*     */   
/*     */   PeekingIterator<E> iterator();
/*     */   
/*     */   PeekingIterator<E> descendingIterator();
/*     */   
/*     */   public static interface PeekingIterator<E>
/*     */     extends Iterator<E>
/*     */   {
/*     */     E peek();
/*     */     
/*     */     static <E> PeekingIterator<E> concat(final PeekingIterator<E> first, final PeekingIterator<E> second) {
/* 112 */       return new PeekingIterator<E>() {
/*     */           public boolean hasNext() {
/* 114 */             return (first.hasNext() || second.hasNext());
/*     */           }
/*     */           public E next() {
/* 117 */             if (first.hasNext())
/* 118 */               return first.next(); 
/* 119 */             if (second.hasNext()) {
/* 120 */               return second.next();
/*     */             }
/* 122 */             throw new NoSuchElementException();
/*     */           }
/*     */           public E peek() {
/* 125 */             return first.hasNext() ? first.peek() : second.peek();
/*     */           }
/*     */         };
/*     */     }
/*     */ 
/*     */     
/*     */     static <E> PeekingIterator<E> comparing(final PeekingIterator<E> first, final PeekingIterator<E> second, final Comparator<E> comparator)
/*     */     {
/* 133 */       return new PeekingIterator<E>() {
/*     */           public boolean hasNext() {
/* 135 */             return (first.hasNext() || second.hasNext());
/*     */           }
/*     */           public E next() {
/* 138 */             if (!first.hasNext())
/* 139 */               return second.next(); 
/* 140 */             if (!second.hasNext()) {
/* 141 */               return first.next();
/*     */             }
/* 143 */             E o1 = first.peek();
/* 144 */             E o2 = second.peek();
/* 145 */             boolean greaterOrEqual = (comparator.compare(o1, o2) >= 0);
/* 146 */             return greaterOrEqual ? first.next() : second.next();
/*     */           }
/*     */           
/* 149 */           public E peek() { if (!first.hasNext())
/* 150 */               return second.peek(); 
/* 151 */             if (!second.hasNext()) {
/* 152 */               return first.peek();
/*     */             }
/* 154 */             E o1 = first.peek();
/* 155 */             E o2 = second.peek();
/* 156 */             boolean greaterOrEqual = (comparator.compare(o1, o2) >= 0);
/* 157 */             return greaterOrEqual ? first.peek() : second.peek(); } }; } } class null implements PeekingIterator<E> { public boolean hasNext() { return (first.hasNext() || second.hasNext()); } public E next() { if (first.hasNext()) return first.next();  if (second.hasNext()) return second.next();  throw new NoSuchElementException(); } public E peek() { return first.hasNext() ? first.peek() : second.peek(); } } class null implements PeekingIterator<E> { public E peek() { if (!first.hasNext()) return second.peek();  if (!second.hasNext()) return first.peek();  E o1 = first.peek(); E o2 = second.peek(); boolean greaterOrEqual = (comparator.compare(o1, o2) >= 0); return greaterOrEqual ? first.peek() : second.peek(); }
/*     */ 
/*     */     
/*     */     public boolean hasNext() {
/*     */       return (first.hasNext() || second.hasNext());
/*     */     }
/*     */     
/*     */     public E next() {
/*     */       if (!first.hasNext())
/*     */         return second.next(); 
/*     */       if (!second.hasNext())
/*     */         return first.next(); 
/*     */       E o1 = first.peek();
/*     */       E o2 = second.peek();
/*     */       boolean greaterOrEqual = (comparator.compare(o1, o2) >= 0);
/*     */       return greaterOrEqual ? first.next() : second.next();
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\LinkedDeque.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */