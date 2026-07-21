/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.util.AbstractCollection;
/*     */ import java.util.Collection;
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
/*     */ abstract class AbstractLinkedDeque<E>
/*     */   extends AbstractCollection<E>
/*     */   implements LinkedDeque<E>
/*     */ {
/*     */   E first;
/*     */   E last;
/*     */   int modCount;
/*     */   
/*     */   void linkFirst(E e) {
/*  67 */     E f = this.first;
/*  68 */     this.first = e;
/*     */     
/*  70 */     if (f == null) {
/*  71 */       this.last = e;
/*     */     } else {
/*  73 */       setPrevious(f, e);
/*  74 */       setNext(e, f);
/*     */     } 
/*  76 */     this.modCount++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void linkLast(E e) {
/*  85 */     E l = this.last;
/*  86 */     this.last = e;
/*     */     
/*  88 */     if (l == null) {
/*  89 */       this.first = e;
/*     */     } else {
/*  91 */       setNext(l, e);
/*  92 */       setPrevious(e, l);
/*     */     } 
/*  94 */     this.modCount++;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   E unlinkFirst() {
/* 100 */     E f = this.first;
/* 101 */     E next = getNext(f);
/* 102 */     setNext(f, null);
/*     */     
/* 104 */     this.first = next;
/* 105 */     if (next == null) {
/* 106 */       this.last = null;
/*     */     } else {
/* 108 */       setPrevious(next, null);
/*     */     } 
/* 110 */     this.modCount++;
/* 111 */     return f;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   E unlinkLast() {
/* 117 */     E l = this.last;
/* 118 */     E prev = getPrevious(l);
/* 119 */     setPrevious(l, null);
/* 120 */     this.last = prev;
/* 121 */     if (prev == null) {
/* 122 */       this.first = null;
/*     */     } else {
/* 124 */       setNext(prev, null);
/*     */     } 
/* 126 */     this.modCount++;
/* 127 */     return l;
/*     */   }
/*     */ 
/*     */   
/*     */   void unlink(E e) {
/* 132 */     E prev = getPrevious(e);
/* 133 */     E next = getNext(e);
/*     */     
/* 135 */     if (prev == null) {
/* 136 */       this.first = next;
/*     */     } else {
/* 138 */       setNext(prev, next);
/* 139 */       setPrevious(e, null);
/*     */     } 
/*     */     
/* 142 */     if (next == null) {
/* 143 */       this.last = prev;
/*     */     } else {
/* 145 */       setPrevious(next, prev);
/* 146 */       setNext(e, null);
/*     */     } 
/* 148 */     this.modCount++;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 153 */     return (this.first == null);
/*     */   }
/*     */   
/*     */   void checkNotEmpty() {
/* 157 */     if (isEmpty()) {
/* 158 */       throw new NoSuchElementException();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/* 169 */     int size = 0;
/* 170 */     for (E e = this.first; e != null; e = getNext(e)) {
/* 171 */       size++;
/*     */     }
/* 173 */     return size;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 179 */     E e = this.first;
/* 180 */     while (e != null) {
/* 181 */       E next = getNext(e);
/* 182 */       setPrevious(e, null);
/* 183 */       setNext(e, null);
/* 184 */       e = next;
/*     */     } 
/* 186 */     this.first = this.last = null;
/* 187 */     this.modCount++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFirst(E e) {
/* 195 */     return (e != null && e == this.first);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLast(E e) {
/* 200 */     return (e != null && e == this.last);
/*     */   }
/*     */ 
/*     */   
/*     */   public void moveToFront(E e) {
/* 205 */     if (e != this.first) {
/* 206 */       unlink(e);
/* 207 */       linkFirst(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void moveToBack(E e) {
/* 213 */     if (e != this.last) {
/* 214 */       unlink(e);
/* 215 */       linkLast(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public E peek() {
/* 221 */     return peekFirst();
/*     */   }
/*     */ 
/*     */   
/*     */   public E peekFirst() {
/* 226 */     return this.first;
/*     */   }
/*     */ 
/*     */   
/*     */   public E peekLast() {
/* 231 */     return this.last;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public E getFirst() {
/* 237 */     checkNotEmpty();
/* 238 */     return peekFirst();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public E getLast() {
/* 244 */     checkNotEmpty();
/* 245 */     return peekLast();
/*     */   }
/*     */ 
/*     */   
/*     */   public E element() {
/* 250 */     return getFirst();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean offer(E e) {
/* 255 */     return offerLast(e);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean offerFirst(E e) {
/* 260 */     if (contains(e)) {
/* 261 */       return false;
/*     */     }
/* 263 */     linkFirst(e);
/* 264 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean offerLast(E e) {
/* 269 */     if (contains(e)) {
/* 270 */       return false;
/*     */     }
/* 272 */     linkLast(e);
/* 273 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean add(E e) {
/* 278 */     return offerLast(e);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addFirst(E e) {
/* 283 */     if (!offerFirst(e)) {
/* 284 */       throw new IllegalArgumentException();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addLast(E e) {
/* 290 */     if (!offerLast(e)) {
/* 291 */       throw new IllegalArgumentException();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public E poll() {
/* 297 */     return pollFirst();
/*     */   }
/*     */ 
/*     */   
/*     */   public E pollFirst() {
/* 302 */     return isEmpty() ? null : unlinkFirst();
/*     */   }
/*     */ 
/*     */   
/*     */   public E pollLast() {
/* 307 */     return isEmpty() ? null : unlinkLast();
/*     */   }
/*     */ 
/*     */   
/*     */   public E remove() {
/* 312 */     return removeFirst();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public E removeFirst() {
/* 318 */     checkNotEmpty();
/* 319 */     return pollFirst();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeFirstOccurrence(Object o) {
/* 327 */     return remove(o);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public E removeLast() {
/* 333 */     checkNotEmpty();
/* 334 */     return pollLast();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeLastOccurrence(Object o) {
/* 339 */     return remove(o);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeAll(Collection<?> c) {
/* 344 */     boolean modified = false;
/* 345 */     for (Object o : c) {
/* 346 */       modified |= remove(o);
/*     */     }
/* 348 */     return modified;
/*     */   }
/*     */ 
/*     */   
/*     */   public void push(E e) {
/* 353 */     addFirst(e);
/*     */   }
/*     */ 
/*     */   
/*     */   public E pop() {
/* 358 */     return removeFirst();
/*     */   }
/*     */ 
/*     */   
/*     */   public LinkedDeque.PeekingIterator<E> iterator() {
/* 363 */     return new AbstractLinkedIterator(this.first)
/*     */       {
/*     */         E computeNext() {
/* 366 */           return AbstractLinkedDeque.this.getNext(this.cursor);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public LinkedDeque.PeekingIterator<E> descendingIterator() {
/* 373 */     return new AbstractLinkedIterator(this.last)
/*     */       {
/*     */         E computeNext() {
/* 376 */           return AbstractLinkedDeque.this.getPrevious(this.cursor);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public abstract boolean contains(Object paramObject);
/*     */   
/*     */   public abstract boolean remove(Object paramObject);
/*     */   
/*     */   abstract class AbstractLinkedIterator
/*     */     implements LinkedDeque.PeekingIterator<E>
/*     */   {
/*     */     E previous;
/*     */     E cursor;
/*     */     int expectedModCount;
/*     */     
/*     */     AbstractLinkedIterator(E start) {
/* 393 */       this.expectedModCount = AbstractLinkedDeque.this.modCount;
/* 394 */       this.cursor = start;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean hasNext() {
/* 399 */       checkForComodification();
/* 400 */       return (this.cursor != null);
/*     */     }
/*     */ 
/*     */     
/*     */     public E peek() {
/* 405 */       return this.cursor;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public E next() {
/* 411 */       if (!hasNext()) {
/* 412 */         throw new NoSuchElementException();
/*     */       }
/* 414 */       this.previous = this.cursor;
/* 415 */       this.cursor = computeNext();
/* 416 */       return this.previous;
/*     */     }
/*     */ 
/*     */     
/*     */     abstract E computeNext();
/*     */ 
/*     */     
/*     */     public void remove() {
/* 424 */       if (this.previous == null) {
/* 425 */         throw new IllegalStateException();
/*     */       }
/* 427 */       checkForComodification();
/*     */       
/* 429 */       AbstractLinkedDeque.this.remove(this.previous);
/* 430 */       this.expectedModCount = AbstractLinkedDeque.this.modCount;
/* 431 */       this.previous = null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void checkForComodification() {
/* 439 */       if (AbstractLinkedDeque.this.modCount != this.expectedModCount)
/* 440 */         throw new ConcurrentModificationException(); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\AbstractLinkedDeque.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */