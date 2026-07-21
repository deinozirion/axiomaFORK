/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import java.lang.ref.SoftReference;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayDeque;
/*    */ import java.util.Deque;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RecyclingBufferPool
/*    */   implements BufferPool
/*    */ {
/* 15 */   public static final BufferPool INSTANCE = new RecyclingBufferPool();
/*    */   
/* 17 */   private static final int buffSize = Math.max(Math.max(
/* 18 */         (int)ZstdOutputStreamNoFinalizer.recommendedCOutSize(), 
/* 19 */         (int)ZstdInputStreamNoFinalizer.recommendedDInSize()), 
/* 20 */       (int)ZstdInputStreamNoFinalizer.recommendedDOutSize());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 26 */   private final Deque<SoftReference<ByteBuffer>> pool = new ArrayDeque<SoftReference<ByteBuffer>>();
/*    */ 
/*    */ 
/*    */   
/*    */   public ByteBuffer get(int paramInt) {
/* 31 */     if (paramInt > buffSize) {
/* 32 */       throw new RuntimeException("Unsupported buffer size: " + paramInt + ". Supported buffer sizes: " + buffSize + " or smaller.");
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     while (true) {
/* 38 */       SoftReference<ByteBuffer> softReference = null;
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 43 */       if (!this.pool.isEmpty()) {
/* 44 */         synchronized (this.pool) {
/* 45 */           softReference = this.pool.pollFirst();
/*    */         } 
/*    */       }
/*    */       
/* 49 */       if (softReference == null) {
/* 50 */         return ByteBuffer.allocate(buffSize);
/*    */       }
/* 52 */       ByteBuffer byteBuffer = softReference.get();
/* 53 */       if (byteBuffer != null) {
/* 54 */         return byteBuffer;
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void release(ByteBuffer paramByteBuffer) {
/* 61 */     if (paramByteBuffer.capacity() >= buffSize) {
/* 62 */       paramByteBuffer.clear();
/* 63 */       synchronized (this.pool) {
/* 64 */         this.pool.addLast(new SoftReference<ByteBuffer>(paramByteBuffer));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\RecyclingBufferPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */