/*     */ package com.github.luben.zstd;
/*     */ 
/*     */ import com.github.luben.zstd.util.Native;
/*     */ import java.io.FilterOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ZstdOutputStreamNoFinalizer
/*     */   extends FilterOutputStream
/*     */ {
/*     */   private final long stream;
/*     */   
/*     */   static {
/*  18 */     Native.load();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  24 */   private long srcPos = 0L;
/*  25 */   private long dstPos = 0L;
/*     */   private final BufferPool bufferPool;
/*     */   private final ByteBuffer dstByteBuffer;
/*     */   private final byte[] dst;
/*     */   private boolean isClosed = false;
/*  30 */   private static final int dstSize = (int)recommendedCOutSize();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean closeFrameOnFlush = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean frameClosed = true;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean frameStarted = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStreamNoFinalizer(OutputStream paramOutputStream, int paramInt) throws IOException {
/*  51 */     this(paramOutputStream, NoPool.INSTANCE);
/*  52 */     Zstd.setCompressionLevel(this.stream, paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStreamNoFinalizer(OutputStream paramOutputStream) throws IOException {
/*  60 */     this(paramOutputStream, NoPool.INSTANCE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStreamNoFinalizer(OutputStream paramOutputStream, BufferPool paramBufferPool, int paramInt) throws IOException {
/*  69 */     this(paramOutputStream, paramBufferPool);
/*  70 */     Zstd.setCompressionLevel(this.stream, paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStreamNoFinalizer(OutputStream paramOutputStream, BufferPool paramBufferPool) throws IOException {
/*  79 */     super(paramOutputStream);
/*     */     
/*  81 */     this.stream = createCStream();
/*  82 */     this.bufferPool = paramBufferPool;
/*  83 */     this.dstByteBuffer = paramBufferPool.get(dstSize);
/*  84 */     if (this.dstByteBuffer == null) {
/*  85 */       throw new ZstdIOException(Zstd.errMemoryAllocation(), "Cannot get ByteBuffer of size " + dstSize + " from the BufferPool");
/*     */     }
/*  87 */     this.dst = Zstd.extractArray(this.dstByteBuffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized ZstdOutputStreamNoFinalizer setChecksum(boolean paramBoolean) throws IOException {
/*  96 */     if (!this.frameClosed) {
/*  97 */       throw new IllegalStateException("Change of parameter on initialized stream");
/*     */     }
/*  99 */     int i = Zstd.setCompressionChecksums(this.stream, paramBoolean);
/* 100 */     if (Zstd.isError(i)) {
/* 101 */       throw new ZstdIOException(i);
/*     */     }
/* 103 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized ZstdOutputStreamNoFinalizer setLevel(int paramInt) throws IOException {
/* 112 */     if (!this.frameClosed) {
/* 113 */       throw new IllegalStateException("Change of parameter on initialized stream");
/*     */     }
/* 115 */     int i = Zstd.setCompressionLevel(this.stream, paramInt);
/* 116 */     if (Zstd.isError(i)) {
/* 117 */       throw new ZstdIOException(i);
/*     */     }
/* 119 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized ZstdOutputStreamNoFinalizer setLong(int paramInt) throws IOException {
/* 128 */     if (!this.frameClosed) {
/* 129 */       throw new IllegalStateException("Change of parameter on initialized stream");
/*     */     }
/* 131 */     int i = Zstd.setCompressionLong(this.stream, paramInt);
/* 132 */     if (Zstd.isError(i)) {
/* 133 */       throw new ZstdIOException(i);
/*     */     }
/* 135 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized ZstdOutputStreamNoFinalizer setWorkers(int paramInt) throws IOException {
/* 144 */     if (!this.frameClosed) {
/* 145 */       throw new IllegalStateException("Change of parameter on initialized stream");
/*     */     }
/* 147 */     int i = Zstd.setCompressionWorkers(this.stream, paramInt);
/* 148 */     if (Zstd.isError(i)) {
/* 149 */       throw new ZstdIOException(i);
/*     */     }
/* 151 */     return this;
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
/*     */   public synchronized ZstdOutputStreamNoFinalizer setCloseFrameOnFlush(boolean paramBoolean) {
/* 164 */     if (!this.frameClosed) {
/* 165 */       throw new IllegalStateException("Change of parameter on initialized stream");
/*     */     }
/* 167 */     this.closeFrameOnFlush = paramBoolean;
/* 168 */     return this;
/*     */   }
/*     */   
/*     */   public synchronized ZstdOutputStreamNoFinalizer setDict(byte[] paramArrayOfbyte) throws IOException {
/* 172 */     if (!this.frameClosed) {
/* 173 */       throw new IllegalStateException("Change of parameter on initialized stream");
/*     */     }
/* 175 */     int i = Zstd.loadDictCompress(this.stream, paramArrayOfbyte, paramArrayOfbyte.length);
/* 176 */     if (Zstd.isError(i)) {
/* 177 */       throw new ZstdIOException(i);
/*     */     }
/* 179 */     return this;
/*     */   }
/*     */   
/*     */   public synchronized ZstdOutputStreamNoFinalizer setDict(ZstdDictCompress paramZstdDictCompress) throws IOException {
/* 183 */     if (!this.frameClosed) {
/* 184 */       throw new IllegalStateException("Change of parameter on initialized stream");
/*     */     }
/* 186 */     int i = Zstd.loadFastDictCompress(this.stream, paramZstdDictCompress);
/* 187 */     if (Zstd.isError(i)) {
/* 188 */       throw new ZstdIOException(i);
/*     */     }
/* 190 */     return this;
/*     */   }
/*     */   
/*     */   public synchronized void write(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) throws IOException {
/* 194 */     if (this.isClosed) {
/* 195 */       throw new IOException("StreamClosed");
/*     */     }
/* 197 */     if (this.frameClosed) {
/* 198 */       int j = resetCStream(this.stream);
/* 199 */       if (Zstd.isError(j)) {
/* 200 */         throw new ZstdIOException(j);
/*     */       }
/* 202 */       this.frameClosed = false;
/* 203 */       this.frameStarted = true;
/*     */     } 
/* 205 */     int i = paramInt1 + paramInt2;
/* 206 */     this.srcPos = paramInt1;
/* 207 */     while (this.srcPos < i) {
/* 208 */       int j = compressStream(this.stream, this.dst, dstSize, paramArrayOfbyte, i);
/* 209 */       if (Zstd.isError(j)) {
/* 210 */         throw new ZstdIOException(j);
/*     */       }
/* 212 */       if (this.dstPos > 0L) {
/* 213 */         this.out.write(this.dst, 0, (int)this.dstPos);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void write(int paramInt) throws IOException {
/* 219 */     byte[] arrayOfByte = new byte[1];
/* 220 */     arrayOfByte[0] = (byte)paramInt;
/* 221 */     write(arrayOfByte, 0, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void flush() throws IOException {
/* 228 */     if (this.isClosed) {
/* 229 */       throw new IOException("StreamClosed");
/*     */     }
/* 231 */     if (!this.frameClosed) {
/* 232 */       if (this.closeFrameOnFlush)
/*     */       
/*     */       { while (true)
/*     */         
/* 236 */         { int i = endStream(this.stream, this.dst, dstSize);
/* 237 */           if (Zstd.isError(i)) {
/* 238 */             throw new ZstdIOException(i);
/*     */           }
/* 240 */           this.out.write(this.dst, 0, (int)this.dstPos);
/* 241 */           if (i <= 0) {
/* 242 */             this.frameClosed = true;
/*     */           } else {
/*     */             continue;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 254 */           this.out.flush(); }  } else { int i; do { i = flushStream(this.stream, this.dst, dstSize); if (Zstd.isError(i)) throw new ZstdIOException(i);  this.out.write(this.dst, 0, (int)this.dstPos); } while (i > 0); this.out.flush(); }
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   public synchronized void close() throws IOException {
/* 260 */     close(true);
/*     */   }
/*     */   
/*     */   public synchronized void closeWithoutClosingParentStream() throws IOException {
/* 264 */     close(false);
/*     */   }
/*     */ 
/*     */   
/*     */   private void close(boolean paramBoolean) throws IOException {
/* 269 */     if (this.isClosed) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 277 */       if (!this.frameStarted) {
/* 278 */         int i = resetCStream(this.stream);
/* 279 */         if (Zstd.isError(i)) {
/* 280 */           throw new ZstdIOException(i);
/*     */         }
/* 282 */         this.frameClosed = false;
/*     */       } 
/*     */       
/* 285 */       if (!this.frameClosed) {
/*     */         int i; do {
/* 287 */           i = endStream(this.stream, this.dst, dstSize);
/* 288 */           if (Zstd.isError(i)) {
/* 289 */             throw new ZstdIOException(i);
/*     */           }
/* 291 */           this.out.write(this.dst, 0, (int)this.dstPos);
/* 292 */         } while (i > 0);
/*     */       } 
/* 294 */       if (paramBoolean) {
/* 295 */         this.out.close();
/*     */       }
/*     */     } finally {
/*     */       
/* 299 */       this.isClosed = true;
/* 300 */       this.bufferPool.release(this.dstByteBuffer);
/* 301 */       freeCStream(this.stream);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static native long recommendedCOutSize();
/*     */   
/*     */   private static native long createCStream();
/*     */   
/*     */   private static native int freeCStream(long paramLong);
/*     */   
/*     */   private native int resetCStream(long paramLong);
/*     */   
/*     */   private native int compressStream(long paramLong, byte[] paramArrayOfbyte1, int paramInt1, byte[] paramArrayOfbyte2, int paramInt2);
/*     */   
/*     */   private native int flushStream(long paramLong, byte[] paramArrayOfbyte, int paramInt);
/*     */   
/*     */   private native int endStream(long paramLong, byte[] paramArrayOfbyte, int paramInt);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdOutputStreamNoFinalizer.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */