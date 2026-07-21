/*     */ package com.github.luben.zstd;
/*     */ 
/*     */ import com.github.luben.zstd.util.Native;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ public class ZstdDecompressCtx
/*     */   extends AutoCloseBase
/*     */ {
/*     */   static {
/*  12 */     Native.load();
/*     */   }
/*     */   
/*  15 */   private long nativePtr = 0L;
/*  16 */   private ZstdDictDecompress decompression_dict = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdDecompressCtx() {
/*  27 */     this.nativePtr = init();
/*  28 */     if (0L == this.nativePtr) {
/*  29 */       throw new IllegalStateException("ZSTD_createDeCompressCtx failed");
/*     */     }
/*  31 */     storeFence();
/*     */   }
/*     */   
/*     */   void doClose() {
/*  35 */     if (this.nativePtr != 0L) {
/*  36 */       free(this.nativePtr);
/*  37 */       this.nativePtr = 0L;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdDecompressCtx setMagicless(boolean paramBoolean) {
/*  46 */     ensureOpen();
/*  47 */     acquireSharedLock();
/*  48 */     Zstd.setDecompressionMagicless(this.nativePtr, paramBoolean);
/*  49 */     releaseSharedLock();
/*  50 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdDecompressCtx loadDict(ZstdDictDecompress paramZstdDictDecompress) {
/*  59 */     ensureOpen();
/*  60 */     acquireSharedLock();
/*  61 */     paramZstdDictDecompress.acquireSharedLock();
/*     */     try {
/*  63 */       long l = loadDDictFast0(this.nativePtr, paramZstdDictDecompress);
/*  64 */       if (Zstd.isError(l)) {
/*  65 */         throw new ZstdException(l);
/*     */       }
/*     */       
/*  68 */       this.decompression_dict = paramZstdDictDecompress;
/*     */     } finally {
/*  70 */       paramZstdDictDecompress.releaseSharedLock();
/*  71 */       releaseSharedLock();
/*     */     } 
/*  73 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdDecompressCtx loadDict(byte[] paramArrayOfbyte) {
/*  83 */     ensureOpen();
/*  84 */     acquireSharedLock();
/*     */     try {
/*  86 */       long l = loadDDict0(this.nativePtr, paramArrayOfbyte);
/*  87 */       if (Zstd.isError(l)) {
/*  88 */         throw new ZstdException(l);
/*     */       }
/*  90 */       this.decompression_dict = null;
/*     */     } finally {
/*  92 */       releaseSharedLock();
/*     */     } 
/*  94 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/* 103 */     ensureOpen();
/* 104 */     reset0(this.nativePtr);
/*     */   }
/*     */ 
/*     */   
/*     */   private void ensureOpen() {
/* 109 */     if (this.nativePtr == 0L) {
/* 110 */       throw new IllegalStateException("Decompression context is closed");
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
/*     */   public boolean decompressDirectByteBufferStream(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2) {
/* 123 */     ensureOpen();
/* 124 */     long l = decompressDirectByteBufferStream0(this.nativePtr, paramByteBuffer1, paramByteBuffer1.position(), paramByteBuffer1.limit(), paramByteBuffer2, paramByteBuffer2.position(), paramByteBuffer2.limit());
/* 125 */     if ((l & 0x80000000L) != 0L) {
/* 126 */       long l1 = l & 0xFFL;
/* 127 */       throw new ZstdException(l1, Zstd.getErrorName(l1));
/*     */     } 
/* 129 */     paramByteBuffer2.position((int)(l & 0x7FFFFFFFL));
/* 130 */     paramByteBuffer1.position((int)(l >>> 32L) & Integer.MAX_VALUE);
/* 131 */     return (l >>> 63L == 1L);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int decompressDirectByteBuffer(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4) {
/* 159 */     ensureOpen();
/* 160 */     if (!paramByteBuffer2.isDirect()) {
/* 161 */       throw new IllegalArgumentException("srcBuff must be a direct buffer");
/*     */     }
/* 163 */     if (!paramByteBuffer1.isDirect()) {
/* 164 */       throw new IllegalArgumentException("dstBuff must be a direct buffer");
/*     */     }
/*     */     
/* 167 */     acquireSharedLock();
/*     */     
/*     */     try {
/* 170 */       long l = decompressDirectByteBuffer0(this.nativePtr, paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4);
/* 171 */       if (Zstd.isError(l)) {
/* 172 */         throw new ZstdException(l);
/*     */       }
/* 174 */       if (l > 2147483647L) {
/* 175 */         throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
/*     */       }
/* 177 */       return (int)l;
/*     */     } finally {
/* 179 */       releaseSharedLock();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int decompressByteArray(byte[] paramArrayOfbyte1, int paramInt1, int paramInt2, byte[] paramArrayOfbyte2, int paramInt3, int paramInt4) {
/* 199 */     ensureOpen();
/* 200 */     acquireSharedLock();
/*     */     
/*     */     try {
/* 203 */       long l = decompressByteArray0(this.nativePtr, paramArrayOfbyte1, paramInt1, paramInt2, paramArrayOfbyte2, paramInt3, paramInt4);
/* 204 */       if (Zstd.isError(l)) {
/* 205 */         throw new ZstdException(l);
/*     */       }
/* 207 */       if (l > 2147483647L) {
/* 208 */         throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
/*     */       }
/* 210 */       return (int)l;
/*     */     } finally {
/* 212 */       releaseSharedLock();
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
/*     */   public int decompress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2) throws ZstdException {
/* 241 */     int i = decompressDirectByteBuffer(paramByteBuffer1, paramByteBuffer1
/* 242 */         .position(), paramByteBuffer1
/* 243 */         .limit() - paramByteBuffer1.position(), paramByteBuffer2, paramByteBuffer2
/*     */         
/* 245 */         .position(), paramByteBuffer2
/* 246 */         .limit() - paramByteBuffer2.position());
/* 247 */     paramByteBuffer2.position(paramByteBuffer2.limit());
/* 248 */     paramByteBuffer1.position(paramByteBuffer1.position() + i);
/* 249 */     return i;
/*     */   }
/*     */   
/*     */   public ByteBuffer decompress(ByteBuffer paramByteBuffer, int paramInt) throws ZstdException {
/* 253 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(paramInt);
/* 254 */     int i = decompressDirectByteBuffer(byteBuffer, 0, paramInt, paramByteBuffer, paramByteBuffer.position(), paramByteBuffer.limit() - paramByteBuffer.position());
/* 255 */     paramByteBuffer.position(paramByteBuffer.limit());
/*     */ 
/*     */     
/* 258 */     return byteBuffer;
/*     */   }
/*     */   
/*     */   public int decompress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
/* 262 */     return decompressByteArray(paramArrayOfbyte1, 0, paramArrayOfbyte1.length, paramArrayOfbyte2, 0, paramArrayOfbyte2.length);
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
/*     */   public byte[] decompress(byte[] paramArrayOfbyte, int paramInt) throws ZstdException {
/* 275 */     if (paramInt < 0) {
/* 276 */       throw new ZstdException(Zstd.errGeneric(), "Original size should not be negative");
/*     */     }
/* 278 */     byte[] arrayOfByte = new byte[paramInt];
/* 279 */     int i = decompress(arrayOfByte, paramArrayOfbyte);
/* 280 */     if (i != paramInt) {
/* 281 */       return Arrays.copyOfRange(arrayOfByte, 0, i);
/*     */     }
/* 283 */     return arrayOfByte;
/*     */   }
/*     */   
/*     */   private static native long init();
/*     */   
/*     */   private static native void free(long paramLong);
/*     */   
/*     */   private static native long loadDDictFast0(long paramLong, ZstdDictDecompress paramZstdDictDecompress);
/*     */   
/*     */   private static native long loadDDict0(long paramLong, byte[] paramArrayOfbyte);
/*     */   
/*     */   private static native void reset0(long paramLong);
/*     */   
/*     */   private static native long decompressDirectByteBufferStream0(long paramLong, ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native long decompressDirectByteBuffer0(long paramLong, ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native long decompressByteArray0(long paramLong, byte[] paramArrayOfbyte1, int paramInt1, int paramInt2, byte[] paramArrayOfbyte2, int paramInt3, int paramInt4);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdDecompressCtx.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */