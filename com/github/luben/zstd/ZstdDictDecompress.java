/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import com.github.luben.zstd.util.Native;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class ZstdDictDecompress
/*    */   extends SharedDictBase {
/*    */   static {
/*  9 */     Native.load();
/*    */   }
/*    */   
/* 12 */   private long nativePtr = 0L;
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
/*    */   public ZstdDictDecompress(byte[] paramArrayOfbyte) {
/* 26 */     this(paramArrayOfbyte, 0, paramArrayOfbyte.length);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ZstdDictDecompress(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
/* 38 */     init(paramArrayOfbyte, paramInt1, paramInt2);
/*    */     
/* 40 */     if (this.nativePtr == 0L) {
/* 41 */       throw new IllegalStateException("ZSTD_createDDict failed");
/*    */     }
/*    */ 
/*    */     
/* 45 */     storeFence();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ZstdDictDecompress(ByteBuffer paramByteBuffer) {
/* 56 */     int i = paramByteBuffer.limit() - paramByteBuffer.position();
/* 57 */     if (!paramByteBuffer.isDirect()) {
/* 58 */       throw new IllegalArgumentException("dict must be a direct buffer");
/*    */     }
/* 60 */     if (i < 0) {
/* 61 */       throw new IllegalArgumentException("dict cannot be empty.");
/*    */     }
/* 63 */     initDirect(paramByteBuffer, paramByteBuffer.position(), i);
/*    */     
/* 65 */     if (this.nativePtr == 0L) {
/* 66 */       throw new IllegalStateException("ZSTD_createDDict failed");
/*    */     }
/*    */ 
/*    */     
/* 70 */     storeFence();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void doClose() {
/* 76 */     if (this.nativePtr != 0L) {
/* 77 */       free();
/* 78 */       this.nativePtr = 0L;
/*    */     } 
/*    */   }
/*    */   
/*    */   private native void init(byte[] paramArrayOfbyte, int paramInt1, int paramInt2);
/*    */   
/*    */   private native void initDirect(ByteBuffer paramByteBuffer, int paramInt1, int paramInt2);
/*    */   
/*    */   private native void free();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdDictDecompress.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */