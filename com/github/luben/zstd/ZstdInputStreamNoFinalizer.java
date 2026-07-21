/*     */ package com.github.luben.zstd;
/*     */ 
/*     */ import com.github.luben.zstd.util.Native;
/*     */ import java.io.FilterInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ZstdInputStreamNoFinalizer
/*     */   extends FilterInputStream
/*     */ {
/*     */   private final long stream;
/*     */   
/*     */   static {
/*  23 */     Native.load();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  28 */   private long dstPos = 0L;
/*  29 */   private long srcPos = 0L;
/*  30 */   private long srcSize = 0L;
/*     */   private boolean needRead = true;
/*     */   private final BufferPool bufferPool;
/*     */   private final ByteBuffer srcByteBuffer;
/*     */   private final byte[] src;
/*  35 */   private static final int srcBuffSize = (int)recommendedDInSize();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isContinuous = false;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean frameFinished = true;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isClosed = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdInputStreamNoFinalizer(InputStream paramInputStream) throws IOException {
/*  54 */     this(paramInputStream, NoPool.INSTANCE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdInputStreamNoFinalizer(InputStream paramInputStream, BufferPool paramBufferPool) throws IOException {
/*  63 */     super(paramInputStream);
/*  64 */     this.bufferPool = paramBufferPool;
/*  65 */     this.srcByteBuffer = paramBufferPool.get(srcBuffSize);
/*  66 */     if (this.srcByteBuffer == null) {
/*  67 */       throw new ZstdIOException(Zstd.errMemoryAllocation(), "Cannot get ByteBuffer of size " + srcBuffSize + " from the BufferPool");
/*     */     }
/*  69 */     this.src = Zstd.extractArray(this.srcByteBuffer);
/*     */     
/*  71 */     synchronized (this) {
/*  72 */       this.stream = createDStream();
/*  73 */       initDStream(this.stream);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized ZstdInputStreamNoFinalizer setContinuous(boolean paramBoolean) {
/*  83 */     this.isContinuous = paramBoolean;
/*  84 */     return this;
/*     */   }
/*     */   
/*     */   public synchronized boolean getContinuous() {
/*  88 */     return this.isContinuous;
/*     */   }
/*     */   
/*     */   public synchronized ZstdInputStreamNoFinalizer setDict(byte[] paramArrayOfbyte) throws IOException {
/*  92 */     int i = Zstd.loadDictDecompress(this.stream, paramArrayOfbyte, paramArrayOfbyte.length);
/*  93 */     if (Zstd.isError(i)) {
/*  94 */       throw new ZstdIOException(i);
/*     */     }
/*  96 */     return this;
/*     */   }
/*     */   
/*     */   public synchronized ZstdInputStreamNoFinalizer setDict(ZstdDictDecompress paramZstdDictDecompress) throws IOException {
/* 100 */     paramZstdDictDecompress.acquireSharedLock();
/*     */     try {
/* 102 */       int i = Zstd.loadFastDictDecompress(this.stream, paramZstdDictDecompress);
/* 103 */       if (Zstd.isError(i)) {
/* 104 */         throw new ZstdIOException(i);
/*     */       }
/*     */     } finally {
/* 107 */       paramZstdDictDecompress.releaseSharedLock();
/*     */     } 
/* 109 */     return this;
/*     */   }
/*     */   
/*     */   public synchronized ZstdInputStreamNoFinalizer setLongMax(int paramInt) throws IOException {
/* 113 */     int i = Zstd.setDecompressionLongMax(this.stream, paramInt);
/* 114 */     if (Zstd.isError(i)) {
/* 115 */       throw new ZstdIOException(i);
/*     */     }
/* 117 */     return this;
/*     */   }
/*     */   
/*     */   public synchronized ZstdInputStreamNoFinalizer setRefMultipleDDicts(boolean paramBoolean) throws IOException {
/* 121 */     int i = Zstd.setRefMultipleDDicts(this.stream, paramBoolean);
/* 122 */     if (Zstd.isError(i)) {
/* 123 */       throw new ZstdIOException(i);
/*     */     }
/* 125 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized int read(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) throws IOException {
/* 130 */     if (paramInt1 < 0 || paramInt2 > paramArrayOfbyte.length - paramInt1) {
/* 131 */       throw new IndexOutOfBoundsException("Requested length " + paramInt2 + " from offset " + paramInt1 + " in buffer of size " + paramArrayOfbyte.length);
/*     */     }
/*     */     
/* 134 */     if (paramInt2 == 0) {
/* 135 */       return 0;
/*     */     }
/* 137 */     int i = 0;
/* 138 */     while (!i) {
/* 139 */       i = readInternal(paramArrayOfbyte, paramInt1, paramInt2);
/*     */     }
/* 141 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   int readInternal(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) throws IOException {
/* 147 */     if (this.isClosed) {
/* 148 */       throw new IOException("Stream closed");
/*     */     }
/*     */ 
/*     */     
/* 152 */     if (paramInt1 < 0 || paramInt2 > paramArrayOfbyte.length - paramInt1) {
/* 153 */       throw new IndexOutOfBoundsException("Requested length " + paramInt2 + " from offset " + paramInt1 + " in buffer of size " + paramArrayOfbyte.length);
/*     */     }
/*     */     
/* 156 */     int i = paramInt1 + paramInt2;
/* 157 */     this.dstPos = paramInt1;
/* 158 */     long l = -1L;
/*     */     
/* 160 */     while (this.dstPos < i && l < this.dstPos) {
/*     */ 
/*     */       
/* 163 */       if (this.needRead && (this.in.available() > 0 || this.dstPos == paramInt1)) {
/* 164 */         this.srcSize = this.in.read(this.src, 0, srcBuffSize);
/* 165 */         this.srcPos = 0L;
/* 166 */         if (this.srcSize < 0L) {
/* 167 */           this.srcSize = 0L;
/* 168 */           if (this.frameFinished)
/* 169 */             return -1; 
/* 170 */           if (this.isContinuous) {
/* 171 */             this.srcSize = (int)(this.dstPos - paramInt1);
/* 172 */             if (this.srcSize > 0L) {
/* 173 */               return (int)this.srcSize;
/*     */             }
/* 175 */             return -1;
/*     */           } 
/* 177 */           throw new ZstdIOException(Zstd.errCorruptionDetected(), "Truncated source");
/*     */         } 
/*     */         
/* 180 */         this.frameFinished = false;
/*     */       } 
/*     */       
/* 183 */       l = this.dstPos;
/* 184 */       int j = decompressStream(this.stream, paramArrayOfbyte, i, this.src, (int)this.srcSize);
/*     */       
/* 186 */       if (Zstd.isError(j)) {
/* 187 */         throw new ZstdIOException(j);
/*     */       }
/*     */ 
/*     */       
/* 191 */       if (j == 0) {
/* 192 */         this.frameFinished = true;
/*     */ 
/*     */         
/* 195 */         this.needRead = (this.srcPos == this.srcSize);
/* 196 */         return (int)(this.dstPos - paramInt1);
/*     */       } 
/*     */ 
/*     */       
/* 200 */       this.needRead = (this.dstPos < i);
/*     */     } 
/*     */     
/* 203 */     return (int)(this.dstPos - paramInt1);
/*     */   }
/*     */   
/*     */   public synchronized int read() throws IOException {
/* 207 */     byte[] arrayOfByte = new byte[1];
/* 208 */     int i = 0;
/* 209 */     while (!i) {
/* 210 */       i = readInternal(arrayOfByte, 0, 1);
/*     */     }
/* 212 */     if (i == 1) {
/* 213 */       return arrayOfByte[0] & 0xFF;
/*     */     }
/* 215 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized int available() throws IOException {
/* 220 */     if (this.isClosed) {
/* 221 */       throw new IOException("Stream closed");
/*     */     }
/* 223 */     if (!this.needRead) {
/* 224 */       return 1;
/*     */     }
/* 226 */     return this.in.available();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean markSupported() {
/* 232 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized long skip(long paramLong) throws IOException {
/* 237 */     if (this.isClosed) {
/* 238 */       throw new IOException("Stream closed");
/*     */     }
/* 240 */     if (paramLong <= 0L) {
/* 241 */       return 0L;
/*     */     }
/* 243 */     int i = (int)recommendedDOutSize();
/* 244 */     if (i > paramLong) {
/* 245 */       i = (int)paramLong;
/*     */     }
/* 247 */     ByteBuffer byteBuffer = this.bufferPool.get(i);
/* 248 */     long l = paramLong;
/*     */     try {
/* 250 */       byte[] arrayOfByte = Zstd.extractArray(byteBuffer);
/* 251 */       while (l > 0L) {
/* 252 */         int j = read(arrayOfByte, 0, (int)Math.min(i, l));
/* 253 */         if (j < 0) {
/*     */           break;
/*     */         }
/* 256 */         l -= j;
/*     */       } 
/*     */     } finally {
/* 259 */       this.bufferPool.release(byteBuffer);
/*     */     } 
/* 261 */     return paramLong - l;
/*     */   }
/*     */   
/*     */   public synchronized void close() throws IOException {
/* 265 */     if (this.isClosed) {
/*     */       return;
/*     */     }
/* 268 */     this.isClosed = true;
/* 269 */     this.bufferPool.release(this.srcByteBuffer);
/* 270 */     freeDStream(this.stream);
/* 271 */     this.in.close();
/*     */   }
/*     */   
/*     */   public static native long recommendedDInSize();
/*     */   
/*     */   public static native long recommendedDOutSize();
/*     */   
/*     */   private static native long createDStream();
/*     */   
/*     */   private static native int freeDStream(long paramLong);
/*     */   
/*     */   private native int initDStream(long paramLong);
/*     */   
/*     */   private native int decompressStream(long paramLong, byte[] paramArrayOfbyte1, int paramInt1, byte[] paramArrayOfbyte2, int paramInt2);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdInputStreamNoFinalizer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */