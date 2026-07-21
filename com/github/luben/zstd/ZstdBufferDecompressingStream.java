/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import com.github.luben.zstd.util.Native;
/*    */ import java.io.Closeable;
/*    */ import java.io.IOException;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class ZstdBufferDecompressingStream implements Closeable {
/*    */   private final ZstdBufferDecompressingStreamNoFinalizer inner;
/*    */   
/*    */   static {
/* 12 */     Native.load();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected ByteBuffer refill(ByteBuffer paramByteBuffer) {
/* 22 */     return paramByteBuffer;
/*    */   }
/*    */ 
/*    */   
/*    */   private boolean finalize = true;
/*    */   
/*    */   public ZstdBufferDecompressingStream(ByteBuffer paramByteBuffer) {
/* 29 */     this.inner = new ZstdBufferDecompressingStreamNoFinalizer(paramByteBuffer)
/*    */       {
/*    */         protected ByteBuffer refill(ByteBuffer param1ByteBuffer) {
/* 32 */           return ZstdBufferDecompressingStream.this.refill(param1ByteBuffer);
/*    */         }
/*    */       };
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
/* 45 */     this.finalize = paramBoolean;
/*    */   }
/*    */   
/*    */   public synchronized boolean hasRemaining() {
/* 49 */     return this.inner.hasRemaining();
/*    */   }
/*    */   
/*    */   public static int recommendedTargetBufferSize() {
/* 53 */     return ZstdBufferDecompressingStreamNoFinalizer.recommendedTargetBufferSize();
/*    */   }
/*    */   
/*    */   public synchronized ZstdBufferDecompressingStream setDict(byte[] paramArrayOfbyte) throws IOException {
/* 57 */     this.inner.setDict(paramArrayOfbyte);
/* 58 */     return this;
/*    */   }
/*    */   
/*    */   public synchronized ZstdBufferDecompressingStream setDict(ZstdDictDecompress paramZstdDictDecompress) throws IOException {
/* 62 */     this.inner.setDict(paramZstdDictDecompress);
/* 63 */     return this;
/*    */   }
/*    */   
/*    */   public ZstdBufferDecompressingStream setLongMax(int paramInt) throws IOException {
/* 67 */     this.inner.setLongMax(paramInt);
/* 68 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized int read(ByteBuffer paramByteBuffer) throws IOException {
/* 73 */     return this.inner.read(paramByteBuffer);
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void close() throws IOException {
/* 78 */     this.inner.close();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finalize() throws Throwable {
/* 83 */     if (this.finalize)
/* 84 */       close(); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdBufferDecompressingStream.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */