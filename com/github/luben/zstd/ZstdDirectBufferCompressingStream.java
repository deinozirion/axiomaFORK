/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import com.github.luben.zstd.util.Native;
/*    */ import java.io.Closeable;
/*    */ import java.io.Flushable;
/*    */ import java.io.IOException;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class ZstdDirectBufferCompressingStream implements Closeable, Flushable {
/*    */   ZstdDirectBufferCompressingStreamNoFinalizer inner;
/*    */   
/*    */   static {
/* 13 */     Native.load();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private boolean finalize;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected ByteBuffer flushBuffer(ByteBuffer paramByteBuffer) throws IOException {
/* 26 */     return paramByteBuffer;
/*    */   }
/*    */   
/*    */   public ZstdDirectBufferCompressingStream(ByteBuffer paramByteBuffer, int paramInt) throws IOException {
/* 30 */     this.inner = new ZstdDirectBufferCompressingStreamNoFinalizer(paramByteBuffer, paramInt)
/*    */       {
/*    */         protected ByteBuffer flushBuffer(ByteBuffer param1ByteBuffer) throws IOException {
/* 33 */           return ZstdDirectBufferCompressingStream.this.flushBuffer(param1ByteBuffer);
/*    */         }
/*    */       };
/*    */   }
/*    */   public static int recommendedOutputBufferSize() {
/* 38 */     return ZstdDirectBufferCompressingStreamNoFinalizer.recommendedOutputBufferSize();
/*    */   }
/*    */   public synchronized ZstdDirectBufferCompressingStream setDict(byte[] paramArrayOfbyte) throws IOException {
/* 41 */     this.inner.setDict(paramArrayOfbyte);
/* 42 */     return this;
/*    */   }
/*    */   
/*    */   public synchronized ZstdDirectBufferCompressingStream setDict(ZstdDictCompress paramZstdDictCompress) throws IOException {
/* 46 */     this.inner.setDict(paramZstdDictCompress);
/* 47 */     return this;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setFinalize(boolean paramBoolean) {
/* 58 */     this.finalize = paramBoolean;
/*    */   }
/*    */   
/*    */   public synchronized void compress(ByteBuffer paramByteBuffer) throws IOException {
/* 62 */     this.inner.compress(paramByteBuffer);
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void flush() throws IOException {
/* 67 */     this.inner.flush();
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void close() throws IOException {
/* 72 */     this.inner.close();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finalize() throws Throwable {
/* 77 */     if (this.finalize)
/* 78 */       close(); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdDirectBufferCompressingStream.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */