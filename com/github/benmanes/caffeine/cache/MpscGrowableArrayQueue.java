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
/*    */ class MpscGrowableArrayQueue<E>
/*    */   extends MpscChunkedArrayQueue<E>
/*    */ {
/*    */   MpscGrowableArrayQueue(int initialCapacity, int maxCapacity) {
/* 45 */     super(initialCapacity, maxCapacity);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getNextBufferSize(E[] buffer) {
/* 50 */     long maxSize = this.maxQueueCapacity / 2L;
/* 51 */     if (buffer.length > maxSize) {
/* 52 */       throw new IllegalStateException();
/*    */     }
/* 54 */     int newSize = 2 * (buffer.length - 1);
/* 55 */     return newSize + 1;
/*    */   }
/*    */ 
/*    */   
/*    */   protected long getCurrentBufferCapacity(long mask) {
/* 60 */     return (mask + 2L == this.maxQueueCapacity) ? this.maxQueueCapacity : mask;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\MpscGrowableArrayQueue.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */