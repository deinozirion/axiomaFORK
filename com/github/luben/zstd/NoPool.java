/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class NoPool
/*    */   implements BufferPool
/*    */ {
/*  9 */   public static final BufferPool INSTANCE = new NoPool();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ByteBuffer get(int paramInt) {
/* 16 */     return ByteBuffer.allocate(paramInt);
/*    */   }
/*    */   
/*    */   public void release(ByteBuffer paramByteBuffer) {}
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\NoPool.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */