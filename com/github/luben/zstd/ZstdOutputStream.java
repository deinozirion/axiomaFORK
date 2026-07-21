/*     */ package com.github.luben.zstd;
/*     */ 
/*     */ import java.io.FilterOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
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
/*     */ public class ZstdOutputStream
/*     */   extends FilterOutputStream
/*     */ {
/*     */   private ZstdOutputStreamNoFinalizer inner;
/*     */   
/*     */   @Deprecated
/*     */   public ZstdOutputStream(OutputStream paramOutputStream, int paramInt, boolean paramBoolean1, boolean paramBoolean2) throws IOException {
/*  23 */     super(paramOutputStream);
/*  24 */     this.inner = new ZstdOutputStreamNoFinalizer(paramOutputStream, paramInt);
/*  25 */     this.inner.setCloseFrameOnFlush(paramBoolean1);
/*  26 */     this.inner.setChecksum(paramBoolean2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public ZstdOutputStream(OutputStream paramOutputStream, int paramInt, boolean paramBoolean) throws IOException {
/*  35 */     super(paramOutputStream);
/*  36 */     this.inner = new ZstdOutputStreamNoFinalizer(paramOutputStream, paramInt);
/*  37 */     this.inner.setCloseFrameOnFlush(paramBoolean);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStream(OutputStream paramOutputStream, int paramInt) throws IOException {
/*  46 */     this(paramOutputStream, NoPool.INSTANCE);
/*  47 */     this.inner.setLevel(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStream(OutputStream paramOutputStream) throws IOException {
/*  55 */     this(paramOutputStream, NoPool.INSTANCE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStream(OutputStream paramOutputStream, BufferPool paramBufferPool, int paramInt) throws IOException {
/*  64 */     this(paramOutputStream, paramBufferPool);
/*  65 */     this.inner.setLevel(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStream(OutputStream paramOutputStream, BufferPool paramBufferPool) throws IOException {
/*  74 */     super(paramOutputStream);
/*  75 */     this.inner = new ZstdOutputStreamNoFinalizer(paramOutputStream, paramBufferPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void setFinalize(boolean paramBoolean) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void finalize() throws Throwable {
/*  94 */     close();
/*     */   }
/*     */   
/*     */   public static long recommendedCOutSize() {
/*  98 */     return ZstdOutputStreamNoFinalizer.recommendedCOutSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStream setChecksum(boolean paramBoolean) throws IOException {
/* 107 */     this.inner.setChecksum(paramBoolean);
/* 108 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStream setLevel(int paramInt) throws IOException {
/* 117 */     this.inner.setLevel(paramInt);
/* 118 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStream setLong(int paramInt) throws IOException {
/* 127 */     this.inner.setLong(paramInt);
/* 128 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ZstdOutputStream setWorkers(int paramInt) throws IOException {
/* 137 */     this.inner.setWorkers(paramInt);
/* 138 */     return this;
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
/*     */   public ZstdOutputStream setCloseFrameOnFlush(boolean paramBoolean) {
/* 151 */     this.inner.setCloseFrameOnFlush(paramBoolean);
/* 152 */     return this;
/*     */   }
/*     */   
/*     */   public ZstdOutputStream setDict(byte[] paramArrayOfbyte) throws IOException {
/* 156 */     this.inner.setDict(paramArrayOfbyte);
/* 157 */     return this;
/*     */   }
/*     */   
/*     */   public ZstdOutputStream setDict(ZstdDictCompress paramZstdDictCompress) throws IOException {
/* 161 */     this.inner.setDict(paramZstdDictCompress);
/* 162 */     return this;
/*     */   }
/*     */   
/*     */   public void write(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) throws IOException {
/* 166 */     this.inner.write(paramArrayOfbyte, paramInt1, paramInt2);
/*     */   }
/*     */   
/*     */   public void write(int paramInt) throws IOException {
/* 170 */     this.inner.write(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void flush() throws IOException {
/* 177 */     this.inner.flush();
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/* 181 */     this.inner.close();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\ZstdOutputStream.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */