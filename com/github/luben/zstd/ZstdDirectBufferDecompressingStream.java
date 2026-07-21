/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import com.github.luben.zstd.util.Native;
/*    */ import java.io.Closeable;
/*    */ import java.io.IOException;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class ZstdDirectBufferDecompressingStream implements Closeable {
/*    */   private ZstdDirectBufferDecompressingStreamNoFinalizer inner;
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
/*    */   protected ByteBuffer refill(ByteBuffer paramByteBuffer) {
/* 21 */     return paramByteBuffer;
/*    */   }
/*    */ 
/*    */   
/*    */   private boolean finalize = true;
/*    */   
/*    */   public ZstdDirectBufferDecompressingStream(ByteBuffer paramByteBuffer) {
/* 28 */     this.inner = new ZstdDirectBufferDecompressingStreamNoFinalizer(paramByteBuffer)
/*    */       {
/*    */         protected ByteBuffer refill(ByteBuffer param1ByteBuffer) {
/* 31 */           return ZstdDirectBufferDecompressingStream.this.refill(param1ByteBuffer);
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
/* 44 */     this.finalize = paramBoolean;
/*    */   }
/*    */   
/*    */   public synchronized boolean hasRemaining() {
/* 48 */     return this.inner.hasRemaining();
/*    */   }
/*    */   
/*    */   public static int recommendedTargetBufferSize() {
/* 52 */     return ZstdDirectBufferDecompressingStreamNoFinalizer.recommendedTargetBufferSize();
/*    */   }
/*    */   
/*    */   public synchronized ZstdDirectBufferDecompressingStream setDict(byte[] paramArrayOfbyte) throws IOException {
/* 56 */     this.inner.setDict(paramArrayOfbyte);
/* 57 */     return this;
/*    */   }
/*    */   
/*    */   public synchronized ZstdDirectBufferDecompressingStream setDict(ZstdDictDecompress paramZstdDictDecompress) throws IOException {
/* 61 */     this.inner.setDict(paramZstdDictDecompress);
/* 62 */     return this;
/*    */   }
/*    */   
/*    */   public ZstdDirectBufferDecompressingStream setLongMax(int paramInt) throws IOException {
/* 66 */     this.inner.setLongMax(paramInt);
/* 67 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized int read(ByteBuffer paramByteBuffer) throws IOException {
/* 72 */     return this.inner.read(paramByteBuffer);
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void close() throws IOException {
/* 77 */     this.inner.close();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finalize() throws Throwable {
/* 82 */     if (this.finalize)
/* 83 */       close(); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdDirectBufferDecompressingStream.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */