/*     */ package com.github.luben.zstd;
/*     */ 
/*     */ import com.github.luben.zstd.util.Native;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ public class ZstdCompressCtx
/*     */   extends AutoCloseBase
/*     */ {
/*     */   static {
/*  12 */     Native.load();
/*     */   }
/*     */   
/*  15 */   private long nativePtr = 0L;
/*     */   
/*  17 */   private ZstdDictCompress compression_dict = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx() {
/*  28 */     this.nativePtr = init();
/*  29 */     if (0L == this.nativePtr) {
/*  30 */       throw new IllegalStateException("ZSTD_createCompressCtx failed");
/*     */     }
/*  32 */     storeFence();
/*     */   }
/*     */   
/*     */   void doClose() {
/*  36 */     if (this.nativePtr != 0L) {
/*  37 */       free(this.nativePtr);
/*  38 */       this.nativePtr = 0L;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void ensureOpen() {
/*  43 */     if (this.nativePtr == 0L) {
/*  44 */       throw new IllegalStateException("Compression context is closed");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx setLevel(int paramInt) {
/*  53 */     ensureOpen();
/*  54 */     acquireSharedLock();
/*  55 */     setLevel0(this.nativePtr, paramInt);
/*  56 */     releaseSharedLock();
/*  57 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx setMagicless(boolean paramBoolean) {
/*  67 */     ensureOpen();
/*  68 */     acquireSharedLock();
/*  69 */     Zstd.setCompressionMagicless(this.nativePtr, paramBoolean);
/*  70 */     releaseSharedLock();
/*  71 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx setChecksum(boolean paramBoolean) {
/*  79 */     ensureOpen();
/*  80 */     acquireSharedLock();
/*  81 */     setChecksum0(this.nativePtr, paramBoolean);
/*  82 */     releaseSharedLock();
/*  83 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx setWorkers(int paramInt) {
/*  89 */     ensureOpen();
/*  90 */     acquireSharedLock();
/*  91 */     Zstd.setCompressionWorkers(this.nativePtr, paramInt);
/*  92 */     releaseSharedLock();
/*  93 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx setContentSize(boolean paramBoolean) {
/* 101 */     ensureOpen();
/* 102 */     acquireSharedLock();
/* 103 */     setContentSize0(this.nativePtr, paramBoolean);
/* 104 */     releaseSharedLock();
/* 105 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx setDictID(boolean paramBoolean) {
/* 114 */     ensureOpen();
/* 115 */     acquireSharedLock();
/* 116 */     setDictID0(this.nativePtr, paramBoolean);
/* 117 */     releaseSharedLock();
/* 118 */     return this;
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
/*     */   public ZstdCompressCtx setLong(int paramInt) {
/* 132 */     ensureOpen();
/* 133 */     acquireSharedLock();
/* 134 */     Zstd.setCompressionLong(this.nativePtr, paramInt);
/* 135 */     releaseSharedLock();
/* 136 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx loadDict(ZstdDictCompress paramZstdDictCompress) {
/* 145 */     ensureOpen();
/* 146 */     acquireSharedLock();
/* 147 */     paramZstdDictCompress.acquireSharedLock();
/*     */     try {
/* 149 */       long l = loadCDictFast0(this.nativePtr, paramZstdDictCompress);
/* 150 */       if (Zstd.isError(l)) {
/* 151 */         throw new ZstdException(l);
/*     */       }
/*     */       
/* 154 */       this.compression_dict = paramZstdDictCompress;
/*     */     } finally {
/* 156 */       paramZstdDictCompress.releaseSharedLock();
/* 157 */       releaseSharedLock();
/*     */     } 
/* 159 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdCompressCtx loadDict(byte[] paramArrayOfbyte) {
/* 169 */     ensureOpen();
/* 170 */     acquireSharedLock();
/*     */     try {
/* 172 */       long l = loadCDict0(this.nativePtr, paramArrayOfbyte);
/* 173 */       if (Zstd.isError(l)) {
/* 174 */         throw new ZstdException(l);
/*     */       }
/* 176 */       this.compression_dict = null;
/*     */     } finally {
/* 178 */       releaseSharedLock();
/*     */     } 
/* 180 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdFrameProgression getFrameProgression() {
/* 189 */     ensureOpen();
/* 190 */     return getFrameProgression0(this.nativePtr);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/* 199 */     ensureOpen();
/* 200 */     long l = reset0(this.nativePtr);
/* 201 */     if (Zstd.isError(l)) {
/* 202 */       throw new ZstdException(l);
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
/*     */   public void setPledgedSrcSize(long paramLong) {
/* 216 */     ensureOpen();
/* 217 */     long l = setPledgedSrcSize0(this.nativePtr, paramLong);
/* 218 */     if (Zstd.isError(l)) {
/* 219 */       throw new ZstdException(l);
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
/*     */   public boolean compressDirectByteBufferStream(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2, EndDirective paramEndDirective) {
/* 234 */     ensureOpen();
/* 235 */     long l = compressDirectByteBufferStream0(this.nativePtr, paramByteBuffer1, paramByteBuffer1.position(), paramByteBuffer1.limit(), paramByteBuffer2, paramByteBuffer2.position(), paramByteBuffer2.limit(), paramEndDirective.value());
/* 236 */     if ((l & 0x80000000L) != 0L) {
/* 237 */       long l1 = l & 0xFFL;
/* 238 */       throw new ZstdException(l1, Zstd.getErrorName(l1));
/*     */     } 
/* 240 */     paramByteBuffer2.position((int)(l & 0x7FFFFFFFL));
/* 241 */     paramByteBuffer1.position((int)(l >>> 32L) & Integer.MAX_VALUE);
/* 242 */     return (l >>> 63L == 1L);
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
/*     */   
/*     */   public int compressDirectByteBuffer(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4) {
/* 271 */     ensureOpen();
/* 272 */     if (!paramByteBuffer2.isDirect()) {
/* 273 */       throw new IllegalArgumentException("srcBuff must be a direct buffer");
/*     */     }
/* 275 */     if (!paramByteBuffer1.isDirect()) {
/* 276 */       throw new IllegalArgumentException("dstBuff must be a direct buffer");
/*     */     }
/*     */     
/* 279 */     acquireSharedLock();
/*     */     
/*     */     try {
/* 282 */       long l = compressDirectByteBuffer0(this.nativePtr, paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4);
/* 283 */       if (Zstd.isError(l)) {
/* 284 */         throw new ZstdException(l);
/*     */       }
/* 286 */       if (l > 2147483647L) {
/* 287 */         throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
/*     */       }
/* 289 */       return (int)l;
/*     */     } finally {
/* 291 */       releaseSharedLock();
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
/*     */   public int compressByteArray(byte[] paramArrayOfbyte1, int paramInt1, int paramInt2, byte[] paramArrayOfbyte2, int paramInt3, int paramInt4) {
/* 313 */     ensureOpen();
/* 314 */     acquireSharedLock();
/*     */     
/*     */     try {
/* 317 */       long l = compressByteArray0(this.nativePtr, paramArrayOfbyte1, paramInt1, paramInt2, paramArrayOfbyte2, paramInt3, paramInt4);
/* 318 */       if (Zstd.isError(l)) {
/* 319 */         throw new ZstdException(l);
/*     */       }
/* 321 */       if (l > 2147483647L) {
/* 322 */         throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
/*     */       }
/* 324 */       return (int)l;
/*     */     } finally {
/* 326 */       releaseSharedLock();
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
/*     */   public int compress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2) {
/* 353 */     int i = compressDirectByteBuffer(paramByteBuffer1, paramByteBuffer1
/* 354 */         .position(), paramByteBuffer1
/* 355 */         .limit() - paramByteBuffer1.position(), paramByteBuffer2, paramByteBuffer2
/*     */         
/* 357 */         .position(), paramByteBuffer2
/* 358 */         .limit() - paramByteBuffer2.position());
/*     */     
/* 360 */     paramByteBuffer2.position(paramByteBuffer2.limit());
/* 361 */     paramByteBuffer1.position(paramByteBuffer1.position() + i);
/* 362 */     return i;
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
/*     */   public ByteBuffer compress(ByteBuffer paramByteBuffer) throws ZstdException {
/* 377 */     long l = Zstd.compressBound((paramByteBuffer.limit() - paramByteBuffer.position()));
/* 378 */     if (l > 2147483647L) {
/* 379 */       throw new ZstdException(Zstd.errGeneric(), "Max output size is greater than MAX_INT");
/*     */     }
/* 381 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect((int)l);
/* 382 */     int i = compressDirectByteBuffer(byteBuffer, 0, (int)l, paramByteBuffer, paramByteBuffer
/*     */ 
/*     */ 
/*     */         
/* 386 */         .position(), paramByteBuffer
/* 387 */         .limit() - paramByteBuffer.position());
/*     */     
/* 389 */     paramByteBuffer.position(paramByteBuffer.limit());
/*     */     
/* 391 */     byteBuffer.limit(i);
/*     */ 
/*     */ 
/*     */     
/* 395 */     return byteBuffer;
/*     */   }
/*     */   
/*     */   public int compress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
/* 399 */     return compressByteArray(paramArrayOfbyte1, 0, paramArrayOfbyte1.length, paramArrayOfbyte2, 0, paramArrayOfbyte2.length);
/*     */   }
/*     */   
/*     */   public byte[] compress(byte[] paramArrayOfbyte) {
/* 403 */     long l = Zstd.compressBound(paramArrayOfbyte.length);
/* 404 */     if (l > 2147483647L) {
/* 405 */       throw new ZstdException(Zstd.errGeneric(), "Max output size is greater than MAX_INT");
/*     */     }
/* 407 */     byte[] arrayOfByte = new byte[(int)l];
/* 408 */     int i = compressByteArray(arrayOfByte, 0, arrayOfByte.length, paramArrayOfbyte, 0, paramArrayOfbyte.length);
/* 409 */     return Arrays.copyOfRange(arrayOfByte, 0, i);
/*     */   }
/*     */   
/*     */   private static native long init();
/*     */   
/*     */   private static native void free(long paramLong);
/*     */   
/*     */   private static native void setLevel0(long paramLong, int paramInt);
/*     */   
/*     */   private static native void setChecksum0(long paramLong, boolean paramBoolean);
/*     */   
/*     */   private static native void setContentSize0(long paramLong, boolean paramBoolean);
/*     */   
/*     */   private static native void setDictID0(long paramLong, boolean paramBoolean);
/*     */   
/*     */   private native long loadCDictFast0(long paramLong, ZstdDictCompress paramZstdDictCompress);
/*     */   
/*     */   private native long loadCDict0(long paramLong, byte[] paramArrayOfbyte);
/*     */   
/*     */   private static native ZstdFrameProgression getFrameProgression0(long paramLong);
/*     */   
/*     */   private static native long reset0(long paramLong);
/*     */   
/*     */   private static native long setPledgedSrcSize0(long paramLong1, long paramLong2);
/*     */   
/*     */   private static native long compressDirectByteBufferStream0(long paramLong, ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4, int paramInt5);
/*     */   
/*     */   private static native long compressDirectByteBuffer0(long paramLong, ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native long compressByteArray0(long paramLong, byte[] paramArrayOfbyte1, int paramInt1, int paramInt2, byte[] paramArrayOfbyte2, int paramInt3, int paramInt4);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdCompressCtx.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */