/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.ref.ReferenceQueue;
/*     */ import java.util.ConcurrentModificationException;
/*     */ import java.util.Iterator;
/*     */ import java.util.NoSuchElementException;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class TimerWheel<K, V>
/*     */   implements Iterable<Node<K, V>>
/*     */ {
/*  50 */   static final int[] BUCKETS = new int[] { 64, 64, 32, 4, 1 };
/*  51 */   static final long[] SPANS = new long[] {
/*  52 */       Caffeine.ceilingPowerOfTwo(TimeUnit.SECONDS.toNanos(1L)), 
/*  53 */       Caffeine.ceilingPowerOfTwo(TimeUnit.MINUTES.toNanos(1L)), 
/*  54 */       Caffeine.ceilingPowerOfTwo(TimeUnit.HOURS.toNanos(1L)), 
/*  55 */       Caffeine.ceilingPowerOfTwo(TimeUnit.DAYS.toNanos(1L)), BUCKETS[3] * 
/*  56 */       Caffeine.ceilingPowerOfTwo(TimeUnit.DAYS.toNanos(1L)), BUCKETS[3] * 
/*  57 */       Caffeine.ceilingPowerOfTwo(TimeUnit.DAYS.toNanos(1L))
/*     */     };
/*  59 */   static final long[] SHIFT = new long[] {
/*  60 */       Long.numberOfTrailingZeros(SPANS[0]), 
/*  61 */       Long.numberOfTrailingZeros(SPANS[1]), 
/*  62 */       Long.numberOfTrailingZeros(SPANS[2]), 
/*  63 */       Long.numberOfTrailingZeros(SPANS[3]), 
/*  64 */       Long.numberOfTrailingZeros(SPANS[4])
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  73 */   final Node<K, V>[][] wheel = (Node<K, V>[][])new Node[BUCKETS.length][]; long nanos; TimerWheel() {
/*  74 */     for (int i = 0; i < this.wheel.length; i++) {
/*  75 */       this.wheel[i] = (Node<K, V>[])new Node[BUCKETS[i]];
/*  76 */       for (int j = 0; j < (this.wheel[i]).length; j++) {
/*  77 */         this.wheel[i][j] = new Sentinel<>();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void advance(BoundedLocalCache<K, V> cache, long currentTimeNanos) {
/*  89 */     long previousTimeNanos = this.nanos;
/*  90 */     this.nanos = currentTimeNanos;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     if (previousTimeNanos < 0L && currentTimeNanos > 0L) {
/*  96 */       previousTimeNanos += Long.MAX_VALUE;
/*  97 */       currentTimeNanos += Long.MAX_VALUE;
/*     */     } 
/*     */     
/*     */     try {
/* 101 */       for (int i = 0; i < SHIFT.length; i++) {
/* 102 */         long previousTicks = previousTimeNanos >>> (int)SHIFT[i];
/* 103 */         long currentTicks = currentTimeNanos >>> (int)SHIFT[i];
/* 104 */         long delta = currentTicks - previousTicks;
/* 105 */         if (delta <= 0L) {
/*     */           break;
/*     */         }
/* 108 */         expire(cache, i, previousTicks, delta);
/*     */       } 
/* 110 */     } catch (Throwable t) {
/* 111 */       this.nanos = previousTimeNanos;
/* 112 */       throw t;
/*     */     } 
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
/*     */   void expire(BoundedLocalCache<K, V> cache, int index, long previousTicks, long delta) {
/* 125 */     Node<K, V>[] timerWheel = this.wheel[index];
/* 126 */     int mask = timerWheel.length - 1;
/*     */ 
/*     */ 
/*     */     
/* 130 */     int steps = Math.min(1 + (int)delta, timerWheel.length);
/* 131 */     int start = (int)(previousTicks & mask);
/* 132 */     int end = start + steps;
/*     */     
/* 134 */     for (int i = start; i < end; i++) {
/* 135 */       Node<K, V> sentinel = timerWheel[i & mask];
/* 136 */       Node<K, V> prev = sentinel.getPreviousInVariableOrder();
/* 137 */       Node<K, V> node = sentinel.getNextInVariableOrder();
/* 138 */       sentinel.setPreviousInVariableOrder(sentinel);
/* 139 */       sentinel.setNextInVariableOrder(sentinel);
/*     */       
/* 141 */       while (node != sentinel) {
/* 142 */         Node<K, V> next = node.getNextInVariableOrder();
/* 143 */         node.setPreviousInVariableOrder(null);
/* 144 */         node.setNextInVariableOrder(null);
/*     */         
/*     */         try {
/* 147 */           if (node.getVariableTime() - this.nanos > 0L || 
/* 148 */             !cache.evictEntry(node, RemovalCause.EXPIRED, this.nanos)) {
/* 149 */             schedule(node);
/*     */           }
/* 151 */           node = next;
/* 152 */         } catch (Throwable t) {
/* 153 */           node.setPreviousInVariableOrder(sentinel.getPreviousInVariableOrder());
/* 154 */           node.setNextInVariableOrder(next);
/* 155 */           sentinel.getPreviousInVariableOrder().setNextInVariableOrder(node);
/* 156 */           sentinel.setPreviousInVariableOrder(prev);
/* 157 */           throw t;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void schedule(Node<K, V> node) {
/* 169 */     Node<K, V> sentinel = findBucket(node.getVariableTime());
/* 170 */     link(sentinel, node);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reschedule(Node<K, V> node) {
/* 179 */     if (node.getNextInVariableOrder() != null) {
/* 180 */       unlink(node);
/* 181 */       schedule(node);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deschedule(Node<K, V> node) {
/* 191 */     unlink(node);
/* 192 */     node.setNextInVariableOrder(null);
/* 193 */     node.setPreviousInVariableOrder(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Node<K, V> findBucket(long time) {
/* 203 */     long duration = time - this.nanos;
/* 204 */     int length = this.wheel.length - 1;
/* 205 */     for (int i = 0; i < length; i++) {
/* 206 */       if (duration < SPANS[i + 1]) {
/* 207 */         long ticks = time >>> (int)SHIFT[i];
/* 208 */         int index = (int)(ticks & ((this.wheel[i]).length - 1));
/* 209 */         return this.wheel[i][index];
/*     */       } 
/*     */     } 
/* 212 */     return this.wheel[length][0];
/*     */   }
/*     */ 
/*     */   
/*     */   void link(Node<K, V> sentinel, Node<K, V> node) {
/* 217 */     node.setPreviousInVariableOrder(sentinel.getPreviousInVariableOrder());
/* 218 */     node.setNextInVariableOrder(sentinel);
/*     */     
/* 220 */     sentinel.getPreviousInVariableOrder().setNextInVariableOrder(node);
/* 221 */     sentinel.setPreviousInVariableOrder(node);
/*     */   }
/*     */ 
/*     */   
/*     */   void unlink(Node<K, V> node) {
/* 226 */     Node<K, V> next = node.getNextInVariableOrder();
/* 227 */     if (next != null) {
/* 228 */       Node<K, V> prev = node.getPreviousInVariableOrder();
/* 229 */       next.setPreviousInVariableOrder(prev);
/* 230 */       prev.setNextInVariableOrder(next);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getExpirationDelay() {
/* 237 */     for (int i = 0; i < SHIFT.length; i++) {
/* 238 */       Node<K, V>[] timerWheel = this.wheel[i];
/* 239 */       long ticks = this.nanos >>> (int)SHIFT[i];
/*     */       
/* 241 */       long spanMask = SPANS[i] - 1L;
/* 242 */       int start = (int)(ticks & spanMask);
/* 243 */       int end = start + timerWheel.length;
/* 244 */       int mask = timerWheel.length - 1;
/* 245 */       for (int j = start; j < end; ) {
/* 246 */         Node<K, V> sentinel = timerWheel[j & mask];
/* 247 */         Node<K, V> next = sentinel.getNextInVariableOrder();
/* 248 */         if (next == sentinel) {
/*     */           j++; continue;
/*     */         } 
/* 251 */         long buckets = (j - start);
/* 252 */         long delay = (buckets << (int)SHIFT[i]) - (this.nanos & spanMask);
/* 253 */         delay = (delay > 0L) ? delay : SPANS[i];
/*     */         
/* 255 */         for (int k = i + 1; k < SHIFT.length; k++) {
/* 256 */           long nextDelay = peekAhead(k);
/* 257 */           delay = Math.min(delay, nextDelay);
/*     */         } 
/*     */         
/* 260 */         return delay;
/*     */       } 
/*     */     } 
/* 263 */     return Long.MAX_VALUE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   long peekAhead(int index) {
/* 272 */     long ticks = this.nanos >>> (int)SHIFT[index];
/* 273 */     Node<K, V>[] timerWheel = this.wheel[index];
/*     */     
/* 275 */     long spanMask = SPANS[index] - 1L;
/* 276 */     int mask = timerWheel.length - 1;
/* 277 */     int probe = (int)(ticks + 1L & mask);
/* 278 */     Node<K, V> sentinel = timerWheel[probe];
/* 279 */     Node<K, V> next = sentinel.getNextInVariableOrder();
/* 280 */     return (next == sentinel) ? Long.MAX_VALUE : (SPANS[index] - (this.nanos & spanMask));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator<Node<K, V>> iterator() {
/* 290 */     return new AscendingIterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator<Node<K, V>> descendingIterator() {
/* 299 */     return new DescendingIterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   abstract class Traverser
/*     */     implements Iterator<Node<K, V>>
/*     */   {
/* 310 */     final long expectedNanos = TimerWheel.this.nanos;
/*     */     Node<K, V> current;
/*     */     Node<K, V> next;
/*     */     
/*     */     public boolean hasNext() {
/* 315 */       if (TimerWheel.this.nanos != this.expectedNanos)
/* 316 */         throw new ConcurrentModificationException(); 
/* 317 */       if (this.next != null)
/* 318 */         return true; 
/* 319 */       if (isDone()) {
/* 320 */         return false;
/*     */       }
/* 322 */       this.next = computeNext();
/* 323 */       return (this.next != null);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Node<K, V> next() {
/* 329 */       if (!hasNext()) {
/* 330 */         throw new NoSuchElementException();
/*     */       }
/* 332 */       this.current = this.next;
/* 333 */       this.next = null;
/* 334 */       return this.current;
/*     */     }
/*     */     
/*     */     Node<K, V> computeNext() {
/* 338 */       Node<K, V> node = (this.current == null) ? sentinel() : this.current;
/*     */       while (true) {
/* 340 */         node = traverse(node);
/* 341 */         if (node != sentinel())
/* 342 */           return node; 
/* 343 */         if ((node = goToNextBucket()) != null)
/*     */           continue; 
/* 345 */         if ((node = goToNextWheel()) != null)
/*     */           continue;  break;
/*     */       } 
/* 348 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     abstract boolean isDone();
/*     */ 
/*     */     
/*     */     abstract Node<K, V> sentinel();
/*     */ 
/*     */     
/*     */     abstract Node<K, V> traverse(Node<K, V> param1Node);
/*     */ 
/*     */     
/*     */     abstract Node<K, V> goToNextBucket();
/*     */     
/*     */     abstract Node<K, V> goToNextWheel();
/*     */   }
/*     */   
/*     */   final class AscendingIterator
/*     */     extends Traverser
/*     */   {
/*     */     int wheelIndex;
/*     */     int steps;
/*     */     
/*     */     boolean isDone() {
/* 373 */       return (this.wheelIndex == TimerWheel.this.wheel.length);
/*     */     }
/*     */     Node<K, V> sentinel() {
/* 376 */       return TimerWheel.this.wheel[this.wheelIndex][bucketIndex()];
/*     */     }
/*     */     Node<K, V> traverse(Node<K, V> node) {
/* 379 */       return node.getNextInVariableOrder();
/*     */     }
/*     */     Node<K, V> goToNextBucket() {
/* 382 */       return (++this.steps < (TimerWheel.this.wheel[this.wheelIndex]).length) ? 
/* 383 */         TimerWheel.this.wheel[this.wheelIndex][bucketIndex()] : 
/* 384 */         null;
/*     */     }
/*     */     Node<K, V> goToNextWheel() {
/* 387 */       if (++this.wheelIndex == TimerWheel.this.wheel.length) {
/* 388 */         return null;
/*     */       }
/* 390 */       this.steps = 0;
/* 391 */       return TimerWheel.this.wheel[this.wheelIndex][bucketIndex()];
/*     */     }
/*     */     int bucketIndex() {
/* 394 */       int ticks = (int)(TimerWheel.this.nanos >>> (int)TimerWheel.SHIFT[this.wheelIndex]);
/* 395 */       int bucketMask = (TimerWheel.this.wheel[this.wheelIndex]).length - 1;
/* 396 */       int bucketOffset = (ticks & bucketMask) + 1;
/* 397 */       return bucketOffset + this.steps & bucketMask;
/*     */     }
/*     */   }
/*     */   
/*     */   final class DescendingIterator extends Traverser {
/*     */     int wheelIndex;
/*     */     int steps;
/*     */     
/*     */     DescendingIterator() {
/* 406 */       this.wheelIndex = TimerWheel.this.wheel.length - 1;
/*     */     }
/*     */     boolean isDone() {
/* 409 */       return (this.wheelIndex == -1);
/*     */     }
/*     */     Node<K, V> sentinel() {
/* 412 */       return TimerWheel.this.wheel[this.wheelIndex][bucketIndex()];
/*     */     }
/*     */     Node<K, V> goToNextBucket() {
/* 415 */       return (++this.steps < (TimerWheel.this.wheel[this.wheelIndex]).length) ? 
/* 416 */         TimerWheel.this.wheel[this.wheelIndex][bucketIndex()] : 
/* 417 */         null;
/*     */     }
/*     */     Node<K, V> goToNextWheel() {
/* 420 */       if (--this.wheelIndex < 0) {
/* 421 */         return null;
/*     */       }
/* 423 */       this.steps = 0;
/* 424 */       return TimerWheel.this.wheel[this.wheelIndex][bucketIndex()];
/*     */     }
/*     */     Node<K, V> traverse(Node<K, V> node) {
/* 427 */       return node.getPreviousInVariableOrder();
/*     */     }
/*     */     int bucketIndex() {
/* 430 */       int ticks = (int)(TimerWheel.this.nanos >>> (int)TimerWheel.SHIFT[this.wheelIndex]);
/* 431 */       int bucketMask = (TimerWheel.this.wheel[this.wheelIndex]).length - 1;
/* 432 */       int bucketOffset = ticks & bucketMask;
/* 433 */       return bucketOffset - this.steps & bucketMask;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static final class Sentinel<K, V>
/*     */     extends Node<K, V>
/*     */   {
/* 443 */     Node<K, V> prev = this.next = this;
/*     */     Node<K, V> next;
/*     */     
/*     */     public Node<K, V> getPreviousInVariableOrder() {
/* 447 */       return this.prev;
/*     */     }
/*     */     
/*     */     public void setPreviousInVariableOrder(Node<K, V> prev) {
/* 451 */       this.prev = prev;
/*     */     }
/*     */     public Node<K, V> getNextInVariableOrder() {
/* 454 */       return this.next;
/*     */     }
/*     */     
/*     */     public void setNextInVariableOrder(Node<K, V> next) {
/* 458 */       this.next = next;
/*     */     }
/*     */     
/* 461 */     public K getKey() { return null; }
/* 462 */     public Object getKeyReference() { throw new UnsupportedOperationException(); }
/* 463 */     public V getValue() { return null; } public Object getValueReference() {
/* 464 */       throw new UnsupportedOperationException();
/*     */     }
/* 466 */     public boolean containsValue(Object value) { return false; } public void setValue(V value, ReferenceQueue<V> referenceQueue) {} public boolean isAlive() {
/* 467 */       return false; }
/* 468 */     public boolean isRetired() { return false; } public boolean isDead() {
/* 469 */       return false;
/*     */     }
/*     */     
/*     */     public void retire() {}
/*     */     
/*     */     public void die() {}
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\TimerWheel.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */