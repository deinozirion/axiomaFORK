/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ import com.github.luben.zstd.util.Native;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class ZstdDictCompress
/*    */   extends SharedDictBase {
/*    */   static {
/*  9 */     Native.load();
/*    */   }
/*    */   
/* 12 */   private long nativePtr = 0L;
/* 13 */   private int level = Zstd.defaultCompressionLevel();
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
/*    */   public ZstdDictCompress(byte[] paramArrayOfbyte, int paramInt) {
/* 28 */     this(paramArrayOfbyte, 0, paramArrayOfbyte.length, paramInt);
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
/*    */   public ZstdDictCompress(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3) {
/* 40 */     this.level = paramInt3;
/* 41 */     if (paramArrayOfbyte.length - paramInt1 < 0) {
/* 42 */       throw new IllegalArgumentException("Dictionary buffer is to short");
/*    */     }
/*    */     
/* 45 */     init(paramArrayOfbyte, paramInt1, paramInt2, paramInt3);
/*    */     
/* 47 */     if (0L == this.nativePtr) {
/* 48 */       throw new IllegalStateException("ZSTD_createCDict failed");
/*    */     }
/*    */ 
/*    */     
/* 52 */     storeFence();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ZstdDictCompress(ByteBuffer paramByteBuffer, int paramInt) {
/* 62 */     this.level = paramInt;
/* 63 */     int i = paramByteBuffer.limit() - paramByteBuffer.position();
/* 64 */     if (!paramByteBuffer.isDirect()) {
/* 65 */       throw new IllegalArgumentException("dict must be a direct buffer");
/*    */     }
/* 67 */     if (i < 0) {
/* 68 */       throw new IllegalArgumentException("dict cannot be empty.");
/*    */     }
/* 70 */     initDirect(paramByteBuffer, paramByteBuffer.position(), i, paramInt);
/*    */     
/* 72 */     if (this.nativePtr == 0L) {
/* 73 */       throw new IllegalStateException("ZSTD_createCDict failed");
/*    */     }
/*    */ 
/*    */     
/* 77 */     storeFence();
/*    */   }
/*    */ 
/*    */   
/*    */   int level() {
/* 82 */     return this.level;
/*    */   }
/*    */ 
/*    */   
/*    */   void doClose() {
/* 87 */     if (this.nativePtr != 0L) {
/* 88 */       free();
/* 89 */       this.nativePtr = 0L;
/*    */     } 
/*    */   }
/*    */   
/*    */   private native void init(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, int paramInt3);
/*    */   
/*    */   private native void initDirect(ByteBuffer paramByteBuffer, int paramInt1, int paramInt2, int paramInt3);
/*    */   
/*    */   private native void free();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdDictCompress.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */