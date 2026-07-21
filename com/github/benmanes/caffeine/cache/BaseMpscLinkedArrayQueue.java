/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.invoke.MethodHandles;
/*     */ import java.lang.invoke.VarHandle;
/*     */ import java.util.Iterator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class BaseMpscLinkedArrayQueue<E>
/*     */   extends BaseMpscLinkedArrayQueueColdProducerFields<E>
/*     */ {
/*     */   static final VarHandle REF_ARRAY;
/*     */   static final VarHandle P_INDEX;
/*     */   static final VarHandle C_INDEX;
/*     */   static final VarHandle P_LIMIT;
/* 207 */   private static final Object JUMP = new Object();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   BaseMpscLinkedArrayQueue(int initialCapacity) {
/* 214 */     if (initialCapacity < 2) {
/* 215 */       throw new IllegalArgumentException("Initial capacity must be 2 or more");
/*     */     }
/*     */     
/* 218 */     int p2capacity = Caffeine.ceilingPowerOfTwo(initialCapacity);
/*     */     
/* 220 */     long mask = p2capacity - 1L << 1L;
/*     */     
/* 222 */     E[] buffer = allocate(p2capacity + 1);
/* 223 */     this.producerBuffer = buffer;
/* 224 */     this.producerMask = mask;
/* 225 */     this.consumerBuffer = buffer;
/* 226 */     this.consumerMask = mask;
/* 227 */     soProducerLimit(this, mask);
/*     */   }
/*     */ 
/*     */   
/*     */   public final Iterator<E> iterator() {
/* 232 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 237 */     return getClass().getName() + "@" + getClass().getName();
/*     */   }
/*     */   public boolean offer(E e) {
/*     */     long mask;
/*     */     E[] buffer;
/*     */     long pIndex;
/* 243 */     if (null == e) {
/* 244 */       throw new NullPointerException();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     while (true) {
/* 252 */       long producerLimit = lvProducerLimit();
/* 253 */       pIndex = lvProducerIndex(this);
/*     */       
/* 255 */       if ((pIndex & 0x1L) == 1L) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 261 */       mask = this.producerMask;
/* 262 */       buffer = this.producerBuffer;
/*     */ 
/*     */ 
/*     */       
/* 266 */       if (producerLimit <= pIndex) {
/* 267 */         int result = offerSlowPath(mask, pIndex, producerLimit);
/* 268 */         switch (result) {
/*     */           case 1:
/*     */             continue;
/*     */ 
/*     */           
/*     */           case 2:
/* 274 */             return false;
/*     */           case 3:
/* 276 */             resize(mask, buffer, pIndex, e);
/* 277 */             return true;
/*     */         } 
/*     */       
/*     */       } 
/* 281 */       if (casProducerIndex(this, pIndex, pIndex + 2L)) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 286 */     long offset = modifiedCalcElementOffset(pIndex, mask);
/* 287 */     soElement(buffer, offset, e);
/* 288 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int offerSlowPath(long mask, long pIndex, long producerLimit) {
/* 296 */     long cIndex = lvConsumerIndex(this);
/* 297 */     long bufferCapacity = getCurrentBufferCapacity(mask);
/* 298 */     int result = 0;
/* 299 */     if (cIndex + bufferCapacity > pIndex) {
/* 300 */       if (!casProducerLimit(this, producerLimit, cIndex + bufferCapacity)) {
/* 301 */         result = 1;
/*     */       
/*     */       }
/*     */     }
/* 305 */     else if (availableInQueue(pIndex, cIndex) <= 0L) {
/* 306 */       result = 2;
/*     */     
/*     */     }
/* 309 */     else if (casProducerIndex(this, pIndex, pIndex + 1L)) {
/* 310 */       result = 3;
/*     */     } else {
/* 312 */       result = 1;
/*     */     } 
/* 314 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract long availableInQueue(long paramLong1, long paramLong2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public E poll() {
/* 330 */     E[] buffer = this.consumerBuffer;
/* 331 */     long index = this.consumerIndex;
/* 332 */     long mask = this.consumerMask;
/*     */     
/* 334 */     long offset = modifiedCalcElementOffset(index, mask);
/* 335 */     Object e = lvElement(buffer, offset);
/* 336 */     if (e == null) {
/* 337 */       if (index != lvProducerIndex(this)) {
/*     */ 
/*     */         
/*     */         do {
/*     */           
/* 342 */           e = lvElement(buffer, offset);
/* 343 */         } while (e == null);
/*     */       } else {
/* 345 */         return null;
/*     */       } 
/*     */     }
/* 348 */     if (e == JUMP) {
/* 349 */       E[] nextBuffer = getNextBuffer(buffer, mask);
/* 350 */       return newBufferPoll(nextBuffer, index);
/*     */     } 
/* 352 */     soElement(buffer, offset, (E)null);
/* 353 */     soConsumerIndex(this, index + 2L);
/* 354 */     return (E)e;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public E peek() {
/* 365 */     E[] buffer = this.consumerBuffer;
/* 366 */     long index = this.consumerIndex;
/* 367 */     long mask = this.consumerMask;
/*     */     
/* 369 */     long offset = modifiedCalcElementOffset(index, mask);
/* 370 */     Object e = lvElement(buffer, offset);
/* 371 */     if (e == null && index != lvProducerIndex(this))
/*     */     {
/*     */ 
/*     */       
/* 375 */       while ((e = lvElement(buffer, offset)) == null);
/*     */     }
/*     */ 
/*     */     
/* 379 */     if (e == JUMP) {
/* 380 */       return newBufferPeek(getNextBuffer(buffer, mask), index);
/*     */     }
/* 382 */     return (E)e;
/*     */   }
/*     */ 
/*     */   
/*     */   private E[] getNextBuffer(E[] buffer, long mask) {
/* 387 */     long nextArrayOffset = nextArrayOffset(mask);
/* 388 */     E[] nextBuffer = (E[])lvElement((Object[][])buffer, nextArrayOffset);
/* 389 */     soElement(buffer, nextArrayOffset, (E)null);
/* 390 */     return nextBuffer;
/*     */   }
/*     */   
/*     */   private long nextArrayOffset(long mask) {
/* 394 */     return modifiedCalcElementOffset(mask + 2L, Long.MAX_VALUE);
/*     */   }
/*     */   
/*     */   private E newBufferPoll(E[] nextBuffer, long index) {
/* 398 */     long offsetInNew = newBufferAndOffset(nextBuffer, index);
/* 399 */     E n = lvElement(nextBuffer, offsetInNew);
/* 400 */     if (n == null) {
/* 401 */       throw new IllegalStateException("new buffer must have at least one element");
/*     */     }
/* 403 */     soElement(nextBuffer, offsetInNew, (E)null);
/* 404 */     soConsumerIndex(this, index + 2L);
/* 405 */     return n;
/*     */   }
/*     */   
/*     */   private E newBufferPeek(E[] nextBuffer, long index) {
/* 409 */     long offsetInNew = newBufferAndOffset(nextBuffer, index);
/* 410 */     E n = lvElement(nextBuffer, offsetInNew);
/* 411 */     if (null == n) {
/* 412 */       throw new IllegalStateException("new buffer must have at least one element");
/*     */     }
/* 414 */     return n;
/*     */   }
/*     */   
/*     */   private long newBufferAndOffset(E[] nextBuffer, long index) {
/* 418 */     this.consumerBuffer = nextBuffer;
/* 419 */     this.consumerMask = nextBuffer.length - 2L << 1L;
/* 420 */     long offsetInNew = modifiedCalcElementOffset(index, this.consumerMask);
/* 421 */     return offsetInNew;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int size() {
/* 434 */     long after = lvConsumerIndex(this);
/*     */     
/*     */     while (true) {
/* 437 */       long before = after;
/* 438 */       long currentProducerIndex = lvProducerIndex(this);
/* 439 */       after = lvConsumerIndex(this);
/* 440 */       if (before == after) {
/* 441 */         long size = currentProducerIndex - after >> 1L;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 447 */         if (size > 2147483647L) {
/* 448 */           return Integer.MAX_VALUE;
/*     */         }
/* 450 */         return (int)size;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isEmpty() {
/* 460 */     return (lvConsumerIndex(this) == lvProducerIndex(this));
/*     */   }
/*     */   
/*     */   private long lvProducerLimit() {
/* 464 */     return this.producerLimit;
/*     */   }
/*     */   
/*     */   public long currentProducerIndex() {
/* 468 */     return lvProducerIndex(this) / 2L;
/*     */   }
/*     */   
/*     */   public long currentConsumerIndex() {
/* 472 */     return lvConsumerIndex(this) / 2L;
/*     */   }
/*     */   
/*     */   public abstract int capacity();
/*     */   
/*     */   public boolean relaxedOffer(E e) {
/* 478 */     return offer(e);
/*     */   }
/*     */ 
/*     */   
/*     */   public E relaxedPoll() {
/* 483 */     E[] buffer = this.consumerBuffer;
/* 484 */     long index = this.consumerIndex;
/* 485 */     long mask = this.consumerMask;
/*     */     
/* 487 */     long offset = modifiedCalcElementOffset(index, mask);
/* 488 */     Object e = lvElement(buffer, offset);
/* 489 */     if (e == null) {
/* 490 */       return null;
/*     */     }
/* 492 */     if (e == JUMP) {
/* 493 */       E[] nextBuffer = getNextBuffer(buffer, mask);
/* 494 */       return newBufferPoll(nextBuffer, index);
/*     */     } 
/* 496 */     soElement(buffer, offset, (E)null);
/* 497 */     soConsumerIndex(this, index + 2L);
/* 498 */     return (E)e;
/*     */   }
/*     */ 
/*     */   
/*     */   public E relaxedPeek() {
/* 503 */     E[] buffer = this.consumerBuffer;
/* 504 */     long index = this.consumerIndex;
/* 505 */     long mask = this.consumerMask;
/*     */     
/* 507 */     long offset = modifiedCalcElementOffset(index, mask);
/* 508 */     Object e = lvElement(buffer, offset);
/* 509 */     if (e == JUMP) {
/* 510 */       return newBufferPeek(getNextBuffer(buffer, mask), index);
/*     */     }
/* 512 */     return (E)e;
/*     */   }
/*     */   
/*     */   private void resize(long oldMask, E[] oldBuffer, long pIndex, E e) {
/* 516 */     int newBufferLength = getNextBufferSize(oldBuffer);
/* 517 */     E[] newBuffer = allocate(newBufferLength);
/*     */     
/* 519 */     this.producerBuffer = newBuffer;
/* 520 */     int newMask = newBufferLength - 2 << 1;
/* 521 */     this.producerMask = newMask;
/*     */     
/* 523 */     long offsetInOld = modifiedCalcElementOffset(pIndex, oldMask);
/* 524 */     long offsetInNew = modifiedCalcElementOffset(pIndex, newMask);
/*     */     
/* 526 */     soElement(newBuffer, offsetInNew, e);
/* 527 */     soElement(oldBuffer, nextArrayOffset(oldMask), (E)newBuffer);
/*     */ 
/*     */     
/* 530 */     long cIndex = lvConsumerIndex(this);
/* 531 */     long availableInQueue = availableInQueue(pIndex, cIndex);
/* 532 */     if (availableInQueue <= 0L) {
/* 533 */       throw new IllegalStateException();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 538 */     soProducerLimit(this, pIndex + Math.min(newMask, availableInQueue));
/*     */ 
/*     */     
/* 541 */     soProducerIndex(this, pIndex + 2L);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 546 */     soElement(oldBuffer, offsetInOld, (E)JUMP);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <E> E[] allocate(int capacity) {
/* 551 */     return (E[])new Object[capacity];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract int getNextBufferSize(E[] paramArrayOfE);
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract long getCurrentBufferCapacity(long paramLong);
/*     */ 
/*     */ 
/*     */   
/*     */   static long lvProducerIndex(BaseMpscLinkedArrayQueue<?> self) {
/* 565 */     return P_INDEX.getVolatile(self);
/*     */   }
/*     */   static long lvConsumerIndex(BaseMpscLinkedArrayQueue<?> self) {
/* 568 */     return C_INDEX.getVolatile(self);
/*     */   }
/*     */   static void soProducerIndex(BaseMpscLinkedArrayQueue<?> self, long v) {
/* 571 */     P_INDEX.setRelease(self, v);
/*     */   }
/*     */   static boolean casProducerIndex(BaseMpscLinkedArrayQueue<?> self, long expect, long newValue) {
/* 574 */     return P_INDEX.compareAndSet(self, expect, newValue);
/*     */   }
/*     */   static void soConsumerIndex(BaseMpscLinkedArrayQueue<?> self, long v) {
/* 577 */     C_INDEX.setRelease(self, v);
/*     */   }
/*     */   static boolean casProducerLimit(BaseMpscLinkedArrayQueue<?> self, long expect, long newValue) {
/* 580 */     return P_LIMIT.compareAndSet(self, expect, newValue);
/*     */   }
/*     */   static void soProducerLimit(BaseMpscLinkedArrayQueue<?> self, long v) {
/* 583 */     P_LIMIT.setRelease(self, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <E> void soElement(E[] buffer, long offset, E e) {
/* 607 */     REF_ARRAY.setRelease((Object[])buffer, (int)offset, e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <E> E lvElement(E[] buffer, long offset) {
/* 618 */     return (E)REF_ARRAY.getVolatile((Object[])buffer, (int)offset);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static long modifiedCalcElementOffset(long index, long mask) {
/* 627 */     return (index & mask) >> 1L;
/*     */   }
/*     */   
/*     */   static {
/*     */     try {
/* 632 */       MethodHandles.Lookup pIndexLookup = MethodHandles.privateLookupIn(BaseMpscLinkedArrayQueueProducerFields.class, 
/* 633 */           MethodHandles.lookup());
/* 634 */       MethodHandles.Lookup cIndexLookup = MethodHandles.privateLookupIn(BaseMpscLinkedArrayQueueConsumerFields.class, 
/* 635 */           MethodHandles.lookup());
/* 636 */       MethodHandles.Lookup pLimitLookup = MethodHandles.privateLookupIn(BaseMpscLinkedArrayQueueColdProducerFields.class, 
/* 637 */           MethodHandles.lookup());
/*     */       
/* 639 */       P_INDEX = pIndexLookup.findVarHandle(BaseMpscLinkedArrayQueueProducerFields.class, "producerIndex", long.class);
/*     */       
/* 641 */       C_INDEX = cIndexLookup.findVarHandle(BaseMpscLinkedArrayQueueConsumerFields.class, "consumerIndex", long.class);
/*     */       
/* 643 */       P_LIMIT = pLimitLookup.findVarHandle(BaseMpscLinkedArrayQueueColdProducerFields.class, "producerLimit", long.class);
/*     */       
/* 645 */       REF_ARRAY = MethodHandles.arrayElementVarHandle(Object[].class);
/* 646 */     } catch (ReflectiveOperationException e) {
/* 647 */       throw new ExceptionInInitializerError(e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\BaseMpscLinkedArrayQueue.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */