/*      */ package com.github.luben.zstd;
/*      */ 
/*      */ import com.github.luben.zstd.util.Native;
/*      */ import java.nio.ByteBuffer;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Zstd
/*      */ {
/*      */   static {
/*   13 */     Native.load();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, int paramInt, boolean paramBoolean) {
/*   30 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*   32 */       zstdCompressCtx.setLevel(paramInt);
/*   33 */       zstdCompressCtx.setChecksum(paramBoolean);
/*   34 */       return zstdCompressCtx.compress(paramArrayOfbyte1, paramArrayOfbyte2);
/*      */     } finally {
/*   36 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, int paramInt) {
/*   54 */     return compress(paramArrayOfbyte1, paramArrayOfbyte2, paramInt, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressByteArray(byte[] paramArrayOfbyte1, int paramInt1, int paramInt2, byte[] paramArrayOfbyte2, int paramInt3, int paramInt4, int paramInt5, boolean paramBoolean) {
/*   76 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*   78 */       zstdCompressCtx.setLevel(paramInt5);
/*   79 */       zstdCompressCtx.setChecksum(paramBoolean);
/*   80 */       return zstdCompressCtx.compressByteArray(paramArrayOfbyte1, paramInt1, paramInt2, paramArrayOfbyte2, paramInt3, paramInt4);
/*      */     } finally {
/*   82 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressByteArray(byte[] paramArrayOfbyte1, int paramInt1, int paramInt2, byte[] paramArrayOfbyte2, int paramInt3, int paramInt4, int paramInt5) {
/*  104 */     return compressByteArray(paramArrayOfbyte1, paramInt1, paramInt2, paramArrayOfbyte2, paramInt3, paramInt4, paramInt5, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressDirectByteBuffer(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4, int paramInt5, boolean paramBoolean) {
/*  126 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  128 */       zstdCompressCtx.setLevel(paramInt5);
/*  129 */       zstdCompressCtx.setChecksum(paramBoolean);
/*  130 */       return zstdCompressCtx.compressDirectByteBuffer(paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4);
/*      */     } finally {
/*  132 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressDirectByteBuffer(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4, int paramInt5) {
/*  154 */     return compressDirectByteBuffer(paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4, paramInt5, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressUnsafe(long paramLong1, long paramLong2, long paramLong3, long paramLong4, int paramInt) {
/*  192 */     return compressUnsafe(paramLong1, paramLong2, paramLong3, paramLong4, paramInt, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressUsingDict(byte[] paramArrayOfbyte1, int paramInt1, byte[] paramArrayOfbyte2, int paramInt2, int paramInt3, byte[] paramArrayOfbyte3, int paramInt4) {
/*  213 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  215 */       zstdCompressCtx.setLevel(paramInt4);
/*  216 */       zstdCompressCtx.loadDict(paramArrayOfbyte3);
/*  217 */       return zstdCompressCtx.compressByteArray(paramArrayOfbyte1, paramInt1, paramArrayOfbyte1.length - paramInt1, paramArrayOfbyte2, paramInt2, paramInt3);
/*      */     } finally {
/*  219 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressUsingDict(byte[] paramArrayOfbyte1, int paramInt1, byte[] paramArrayOfbyte2, int paramInt2, byte[] paramArrayOfbyte3, int paramInt3) {
/*  240 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  242 */       zstdCompressCtx.setLevel(paramInt3);
/*  243 */       zstdCompressCtx.loadDict(paramArrayOfbyte3);
/*  244 */       return zstdCompressCtx.compressByteArray(paramArrayOfbyte1, paramInt1, paramArrayOfbyte1.length - paramInt1, paramArrayOfbyte2, paramInt2, paramArrayOfbyte2.length - paramInt2);
/*      */     } finally {
/*  246 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressDirectByteBufferUsingDict(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4, byte[] paramArrayOfbyte, int paramInt5) {
/*  269 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  271 */       zstdCompressCtx.setLevel(paramInt5);
/*  272 */       zstdCompressCtx.loadDict(paramArrayOfbyte);
/*  273 */       return zstdCompressCtx.compressDirectByteBuffer(paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4);
/*      */     } finally {
/*  275 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressFastDict(byte[] paramArrayOfbyte1, int paramInt1, byte[] paramArrayOfbyte2, int paramInt2, int paramInt3, ZstdDictCompress paramZstdDictCompress) {
/*  296 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  298 */       zstdCompressCtx.loadDict(paramZstdDictCompress);
/*  299 */       zstdCompressCtx.setLevel(paramZstdDictCompress.level());
/*  300 */       return zstdCompressCtx.compressByteArray(paramArrayOfbyte1, paramInt1, paramArrayOfbyte1.length - paramInt1, paramArrayOfbyte2, paramInt2, paramInt3);
/*      */     } finally {
/*  302 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressFastDict(byte[] paramArrayOfbyte1, int paramInt1, byte[] paramArrayOfbyte2, int paramInt2, ZstdDictCompress paramZstdDictCompress) {
/*  322 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  324 */       zstdCompressCtx.loadDict(paramZstdDictCompress);
/*  325 */       zstdCompressCtx.setLevel(paramZstdDictCompress.level());
/*  326 */       return zstdCompressCtx.compressByteArray(paramArrayOfbyte1, paramInt1, paramArrayOfbyte1.length - paramInt1, paramArrayOfbyte2, paramInt2, paramArrayOfbyte2.length - paramInt2);
/*      */     } finally {
/*  328 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static long compress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, ZstdDictCompress paramZstdDictCompress) {
/*  333 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  335 */       zstdCompressCtx.loadDict(paramZstdDictCompress);
/*  336 */       zstdCompressCtx.setLevel(paramZstdDictCompress.level());
/*  337 */       return zstdCompressCtx.compress(paramArrayOfbyte1, paramArrayOfbyte2);
/*      */     } finally {
/*  339 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compressDirectByteBufferFastDict(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4, ZstdDictCompress paramZstdDictCompress) {
/*  361 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  363 */       zstdCompressCtx.loadDict(paramZstdDictCompress);
/*  364 */       zstdCompressCtx.setLevel(paramZstdDictCompress.level());
/*  365 */       return zstdCompressCtx.compressDirectByteBuffer(paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4);
/*      */     } finally {
/*  367 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
/*  383 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/*  385 */       return zstdDecompressCtx.decompress(paramArrayOfbyte1, paramArrayOfbyte2);
/*      */     } finally {
/*  387 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressByteArray(byte[] paramArrayOfbyte1, int paramInt1, int paramInt2, byte[] paramArrayOfbyte2, int paramInt3, int paramInt4) {
/*  407 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/*  409 */       return zstdDecompressCtx.decompressByteArray(paramArrayOfbyte1, paramInt1, paramInt2, paramArrayOfbyte2, paramInt3, paramInt4);
/*      */     } finally {
/*  411 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressDirectByteBuffer(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4) {
/*  432 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/*  434 */       return zstdDecompressCtx.decompressDirectByteBuffer(paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4);
/*      */     } finally {
/*  436 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressUsingDict(byte[] paramArrayOfbyte1, int paramInt1, byte[] paramArrayOfbyte2, int paramInt2, int paramInt3, byte[] paramArrayOfbyte3) {
/*  472 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/*  474 */       zstdDecompressCtx.loadDict(paramArrayOfbyte3);
/*  475 */       return zstdDecompressCtx.decompressByteArray(paramArrayOfbyte1, paramInt1, paramArrayOfbyte1.length - paramInt1, paramArrayOfbyte2, paramInt2, paramInt3);
/*      */     } finally {
/*  477 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressDirectByteBufferUsingDict(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4, byte[] paramArrayOfbyte) {
/*  498 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/*  500 */       zstdDecompressCtx.loadDict(paramArrayOfbyte);
/*  501 */       return zstdDecompressCtx.decompressDirectByteBuffer(paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4);
/*      */     } finally {
/*  503 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressFastDict(byte[] paramArrayOfbyte1, int paramInt1, byte[] paramArrayOfbyte2, int paramInt2, int paramInt3, ZstdDictDecompress paramZstdDictDecompress) {
/*  523 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/*  525 */       zstdDecompressCtx.loadDict(paramZstdDictDecompress);
/*  526 */       return zstdDecompressCtx.decompressByteArray(paramArrayOfbyte1, paramInt1, paramArrayOfbyte1.length - paramInt1, paramArrayOfbyte2, paramInt2, paramInt3);
/*      */     } finally {
/*  528 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressDirectByteBufferFastDict(ByteBuffer paramByteBuffer1, int paramInt1, int paramInt2, ByteBuffer paramByteBuffer2, int paramInt3, int paramInt4, ZstdDictDecompress paramZstdDictDecompress) {
/*  549 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/*  551 */       zstdDecompressCtx.loadDict(paramZstdDictDecompress);
/*  552 */       return zstdDecompressCtx.decompressDirectByteBuffer(paramByteBuffer1, paramInt1, paramInt2, paramByteBuffer2, paramInt3, paramInt4);
/*      */     } finally {
/*  554 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressedSize(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, boolean paramBoolean) {
/*  585 */     if (paramInt1 >= paramArrayOfbyte.length) {
/*  586 */       throw new ArrayIndexOutOfBoundsException(paramInt1);
/*      */     }
/*  588 */     if (paramInt1 + paramInt2 > paramArrayOfbyte.length) {
/*  589 */       throw new ArrayIndexOutOfBoundsException(paramInt1 + paramInt2);
/*      */     }
/*  591 */     return decompressedSize0(paramArrayOfbyte, paramInt1, paramInt2, paramBoolean);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressedSize(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
/*  606 */     return decompressedSize(paramArrayOfbyte, paramInt1, paramInt2, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressedSize(byte[] paramArrayOfbyte, int paramInt) {
/*  618 */     return decompressedSize(paramArrayOfbyte, paramInt, paramArrayOfbyte.length - paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressedSize(byte[] paramArrayOfbyte) {
/*  629 */     return decompressedSize(paramArrayOfbyte, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressedDirectByteBufferSize(ByteBuffer paramByteBuffer, int paramInt1, int paramInt2) {
/*  654 */     return decompressedDirectByteBufferSize(paramByteBuffer, paramInt1, paramInt2, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long trainFromBuffer(byte[][] paramArrayOfbyte, byte[] paramArrayOfbyte1, boolean paramBoolean) {
/*  712 */     if (paramArrayOfbyte.length <= 10) {
/*  713 */       throw new ZstdException(errGeneric(), "nb of samples too low");
/*      */     }
/*  715 */     return trainFromBuffer0(paramArrayOfbyte, paramArrayOfbyte1, paramBoolean);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long trainFromBufferDirect(ByteBuffer paramByteBuffer1, int[] paramArrayOfint, ByteBuffer paramByteBuffer2, boolean paramBoolean) {
/*  730 */     if (paramArrayOfint.length <= 10) {
/*  731 */       throw new ZstdException(errGeneric(), "nb of samples too low");
/*      */     }
/*  733 */     return trainFromBufferDirect0(paramByteBuffer1, paramArrayOfint, paramByteBuffer2, paramBoolean);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long getDictIdFromDictDirect(ByteBuffer paramByteBuffer) {
/*  770 */     int i = paramByteBuffer.limit() - paramByteBuffer.position();
/*  771 */     if (!paramByteBuffer.isDirect()) {
/*  772 */       throw new IllegalArgumentException("dict must be a direct buffer");
/*      */     }
/*  774 */     if (i < 0) {
/*  775 */       throw new IllegalArgumentException("dict cannot be empty.");
/*      */     }
/*  777 */     return getDictIdFromDictDirect(paramByteBuffer, paramByteBuffer.position(), i);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long trainFromBuffer(byte[][] paramArrayOfbyte, byte[] paramArrayOfbyte1) {
/*  792 */     return trainFromBuffer(paramArrayOfbyte, paramArrayOfbyte1, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long trainFromBufferDirect(ByteBuffer paramByteBuffer1, int[] paramArrayOfint, ByteBuffer paramByteBuffer2) {
/*  805 */     return trainFromBufferDirect(paramByteBuffer1, paramArrayOfint, paramByteBuffer2, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] compress(byte[] paramArrayOfbyte) {
/*  837 */     return compress(paramArrayOfbyte, defaultCompressionLevel());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] compress(byte[] paramArrayOfbyte, int paramInt) {
/*  848 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  850 */       zstdCompressCtx.setLevel(paramInt);
/*  851 */       return zstdCompressCtx.compress(paramArrayOfbyte);
/*      */     } finally {
/*  853 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int compress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2) {
/*  876 */     return compress(paramByteBuffer1, paramByteBuffer2, defaultCompressionLevel());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int compress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2, int paramInt, boolean paramBoolean) {
/*  898 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  900 */       zstdCompressCtx.setLevel(paramInt);
/*  901 */       zstdCompressCtx.setChecksum(paramBoolean);
/*  902 */       return zstdCompressCtx.compress(paramByteBuffer1, paramByteBuffer2);
/*      */     } finally {
/*  904 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int compress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2, int paramInt) {
/*  935 */     return compress(paramByteBuffer1, paramByteBuffer2, paramInt, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer compress(ByteBuffer paramByteBuffer, int paramInt) {
/*  950 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  952 */       zstdCompressCtx.setLevel(paramInt);
/*  953 */       return zstdCompressCtx.compress(paramByteBuffer);
/*      */     } finally {
/*  955 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] compress(byte[] paramArrayOfbyte, ZstdDictCompress paramZstdDictCompress) {
/*  967 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/*  969 */       zstdCompressCtx.loadDict(paramZstdDictCompress);
/*  970 */       zstdCompressCtx.setLevel(paramZstdDictCompress.level());
/*  971 */       return zstdCompressCtx.compress(paramArrayOfbyte);
/*      */     } finally {
/*  973 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public static long compressUsingDict(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3, int paramInt) {
/*  985 */     return compressUsingDict(paramArrayOfbyte1, 0, paramArrayOfbyte2, 0, paramArrayOfbyte2.length, paramArrayOfbyte3, paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] compressUsingDict(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, int paramInt) {
/*  998 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/* 1000 */       zstdCompressCtx.loadDict(paramArrayOfbyte2);
/* 1001 */       zstdCompressCtx.setLevel(paramInt);
/* 1002 */       return zstdCompressCtx.compress(paramArrayOfbyte1);
/*      */     } finally {
/* 1004 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long compress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3, int paramInt) {
/* 1023 */     return compressUsingDict(paramArrayOfbyte1, 0, paramArrayOfbyte2, 0, paramArrayOfbyte2.length, paramArrayOfbyte3, paramInt);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int compress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2, byte[] paramArrayOfbyte, int paramInt) {
/* 1040 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/* 1042 */       zstdCompressCtx.loadDict(paramArrayOfbyte);
/* 1043 */       zstdCompressCtx.setLevel(paramInt);
/* 1044 */       return zstdCompressCtx.compress(paramByteBuffer1, paramByteBuffer2);
/*      */     } finally {
/* 1046 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer compress(ByteBuffer paramByteBuffer, byte[] paramArrayOfbyte, int paramInt) {
/* 1063 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/* 1065 */       zstdCompressCtx.loadDict(paramArrayOfbyte);
/* 1066 */       zstdCompressCtx.setLevel(paramInt);
/* 1067 */       return zstdCompressCtx.compress(paramByteBuffer);
/*      */     } finally {
/* 1069 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int compress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2, ZstdDictCompress paramZstdDictCompress) {
/* 1086 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/* 1088 */       zstdCompressCtx.loadDict(paramZstdDictCompress);
/* 1089 */       zstdCompressCtx.setLevel(paramZstdDictCompress.level());
/* 1090 */       return zstdCompressCtx.compress(paramByteBuffer1, paramByteBuffer2);
/*      */     } finally {
/* 1092 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer compress(ByteBuffer paramByteBuffer, ZstdDictCompress paramZstdDictCompress) {
/* 1108 */     ZstdCompressCtx zstdCompressCtx = new ZstdCompressCtx();
/*      */     try {
/* 1110 */       zstdCompressCtx.loadDict(paramZstdDictCompress);
/* 1111 */       zstdCompressCtx.setLevel(paramZstdDictCompress.level());
/* 1112 */       return zstdCompressCtx.compress(paramByteBuffer);
/*      */     } finally {
/* 1114 */       zstdCompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] decompress(byte[] paramArrayOfbyte, int paramInt) {
/* 1128 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1130 */       return zstdDecompressCtx.decompress(paramArrayOfbyte, paramInt);
/*      */     } finally {
/* 1132 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int decompress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2) {
/* 1154 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1156 */       return zstdDecompressCtx.decompress(paramByteBuffer1, paramByteBuffer2);
/*      */     } finally {
/* 1158 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer decompress(ByteBuffer paramByteBuffer, int paramInt) {
/* 1177 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1179 */       return zstdDecompressCtx.decompress(paramByteBuffer, paramInt);
/*      */     } finally {
/* 1181 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] decompress(byte[] paramArrayOfbyte, ZstdDictDecompress paramZstdDictDecompress, int paramInt) {
/* 1194 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1196 */       zstdDecompressCtx.loadDict(paramZstdDictDecompress);
/* 1197 */       return zstdDecompressCtx.decompress(paramArrayOfbyte, paramInt);
/*      */     } finally {
/* 1199 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public static long decompressUsingDict(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3) {
/* 1211 */     return decompressUsingDict(paramArrayOfbyte1, 0, paramArrayOfbyte2, 0, paramArrayOfbyte2.length, paramArrayOfbyte3);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3) {
/* 1226 */     return decompressUsingDict(paramArrayOfbyte1, 0, paramArrayOfbyte2, 0, paramArrayOfbyte2.length, paramArrayOfbyte3);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] decompress(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, int paramInt) {
/* 1236 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1238 */       zstdDecompressCtx.loadDict(paramArrayOfbyte2);
/* 1239 */       return zstdDecompressCtx.decompress(paramArrayOfbyte1, paramInt);
/*      */     } finally {
/* 1241 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long decompressedSize(ByteBuffer paramByteBuffer) {
/* 1255 */     return decompressedDirectByteBufferSize(paramByteBuffer, paramByteBuffer.position(), paramByteBuffer.limit() - paramByteBuffer.position());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int decompress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2, byte[] paramArrayOfbyte) {
/* 1277 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1279 */       zstdDecompressCtx.loadDict(paramArrayOfbyte);
/* 1280 */       return zstdDecompressCtx.decompress(paramByteBuffer1, paramByteBuffer2);
/*      */     } finally {
/* 1282 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer decompress(ByteBuffer paramByteBuffer, byte[] paramArrayOfbyte, int paramInt) {
/* 1302 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1304 */       zstdDecompressCtx.loadDict(paramArrayOfbyte);
/* 1305 */       return zstdDecompressCtx.decompress(paramByteBuffer, paramInt);
/*      */     } finally {
/* 1307 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int decompress(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2, ZstdDictDecompress paramZstdDictDecompress) {
/* 1330 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1332 */       zstdDecompressCtx.loadDict(paramZstdDictDecompress);
/* 1333 */       return zstdDecompressCtx.decompress(paramByteBuffer1, paramByteBuffer2);
/*      */     } finally {
/* 1335 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer decompress(ByteBuffer paramByteBuffer, ZstdDictDecompress paramZstdDictDecompress, int paramInt) {
/* 1355 */     ZstdDecompressCtx zstdDecompressCtx = new ZstdDecompressCtx();
/*      */     try {
/* 1357 */       zstdDecompressCtx.loadDict(paramZstdDictDecompress);
/* 1358 */       return zstdDecompressCtx.decompress(paramByteBuffer, paramInt);
/*      */     } finally {
/* 1360 */       zstdDecompressCtx.close();
/*      */     } 
/*      */   }
/*      */   
/*      */   static final byte[] extractArray(ByteBuffer paramByteBuffer) {
/* 1365 */     if (!paramByteBuffer.hasArray() || paramByteBuffer.arrayOffset() != 0) {
/* 1366 */       throw new IllegalArgumentException("provided ByteBuffer lacks array or has non-zero arrayOffset");
/*      */     }
/* 1368 */     return paramByteBuffer.array();
/*      */   }
/*      */   
/*      */   public static native long compressUnsafe(long paramLong1, long paramLong2, long paramLong3, long paramLong4, int paramInt, boolean paramBoolean);
/*      */   
/*      */   public static native long decompressUnsafe(long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*      */   
/*      */   public static native int loadDictDecompress(long paramLong, byte[] paramArrayOfbyte, int paramInt);
/*      */   
/*      */   public static native int loadFastDictDecompress(long paramLong, ZstdDictDecompress paramZstdDictDecompress);
/*      */   
/*      */   public static native int loadDictCompress(long paramLong, byte[] paramArrayOfbyte, int paramInt);
/*      */   
/*      */   public static native int loadFastDictCompress(long paramLong, ZstdDictCompress paramZstdDictCompress);
/*      */   
/*      */   public static native int setCompressionChecksums(long paramLong, boolean paramBoolean);
/*      */   
/*      */   public static native int setCompressionMagicless(long paramLong, boolean paramBoolean);
/*      */   
/*      */   public static native int setCompressionLevel(long paramLong, int paramInt);
/*      */   
/*      */   public static native int setCompressionLong(long paramLong, int paramInt);
/*      */   
/*      */   public static native int setCompressionWorkers(long paramLong, int paramInt);
/*      */   
/*      */   public static native int setDecompressionLongMax(long paramLong, int paramInt);
/*      */   
/*      */   public static native int setDecompressionMagicless(long paramLong, boolean paramBoolean);
/*      */   
/*      */   public static native int setRefMultipleDDicts(long paramLong, boolean paramBoolean);
/*      */   
/*      */   private static native long decompressedSize0(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, boolean paramBoolean);
/*      */   
/*      */   public static native long decompressedDirectByteBufferSize(ByteBuffer paramByteBuffer, int paramInt1, int paramInt2, boolean paramBoolean);
/*      */   
/*      */   public static native long compressBound(long paramLong);
/*      */   
/*      */   public static native boolean isError(long paramLong);
/*      */   
/*      */   public static native String getErrorName(long paramLong);
/*      */   
/*      */   public static native long getErrorCode(long paramLong);
/*      */   
/*      */   public static native long errNoError();
/*      */   
/*      */   public static native long errGeneric();
/*      */   
/*      */   public static native long errPrefixUnknown();
/*      */   
/*      */   public static native long errVersionUnsupported();
/*      */   
/*      */   public static native long errFrameParameterUnsupported();
/*      */   
/*      */   public static native long errFrameParameterWindowTooLarge();
/*      */   
/*      */   public static native long errCorruptionDetected();
/*      */   
/*      */   public static native long errChecksumWrong();
/*      */   
/*      */   public static native long errDictionaryCorrupted();
/*      */   
/*      */   public static native long errDictionaryWrong();
/*      */   
/*      */   public static native long errDictionaryCreationFailed();
/*      */   
/*      */   public static native long errParameterUnsupported();
/*      */   
/*      */   public static native long errParameterOutOfBound();
/*      */   
/*      */   public static native long errTableLogTooLarge();
/*      */   
/*      */   public static native long errMaxSymbolValueTooLarge();
/*      */   
/*      */   public static native long errMaxSymbolValueTooSmall();
/*      */   
/*      */   public static native long errStageWrong();
/*      */   
/*      */   public static native long errInitMissing();
/*      */   
/*      */   public static native long errMemoryAllocation();
/*      */   
/*      */   public static native long errWorkSpaceTooSmall();
/*      */   
/*      */   public static native long errDstSizeTooSmall();
/*      */   
/*      */   public static native long errSrcSizeWrong();
/*      */   
/*      */   public static native long errDstBufferNull();
/*      */   
/*      */   private static native long trainFromBuffer0(byte[][] paramArrayOfbyte, byte[] paramArrayOfbyte1, boolean paramBoolean);
/*      */   
/*      */   private static native long trainFromBufferDirect0(ByteBuffer paramByteBuffer1, int[] paramArrayOfint, ByteBuffer paramByteBuffer2, boolean paramBoolean);
/*      */   
/*      */   public static native long getDictIdFromFrame(byte[] paramArrayOfbyte);
/*      */   
/*      */   public static native long getDictIdFromFrameBuffer(ByteBuffer paramByteBuffer);
/*      */   
/*      */   public static native long getDictIdFromDict(byte[] paramArrayOfbyte);
/*      */   
/*      */   private static native long getDictIdFromDictDirect(ByteBuffer paramByteBuffer, int paramInt1, int paramInt2);
/*      */   
/*      */   public static native int magicNumber();
/*      */   
/*      */   public static native int windowLogMin();
/*      */   
/*      */   public static native int windowLogMax();
/*      */   
/*      */   public static native int chainLogMin();
/*      */   
/*      */   public static native int chainLogMax();
/*      */   
/*      */   public static native int hashLogMin();
/*      */   
/*      */   public static native int hashLogMax();
/*      */   
/*      */   public static native int searchLogMin();
/*      */   
/*      */   public static native int searchLogMax();
/*      */   
/*      */   public static native int searchLengthMin();
/*      */   
/*      */   public static native int searchLengthMax();
/*      */   
/*      */   public static native int blockSizeMax();
/*      */   
/*      */   public static native int defaultCompressionLevel();
/*      */   
/*      */   public static native int minCompressionLevel();
/*      */   
/*      */   public static native int maxCompressionLevel();
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\Zstd.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */