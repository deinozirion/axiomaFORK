/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.invoke.MethodHandles;
/*     */ import java.lang.invoke.VarHandle;
/*     */ import java.util.Arrays;
/*     */ import java.util.function.Consumer;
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
/*     */ 
/*     */ abstract class StripedBuffer<E>
/*     */   implements Buffer<E>
/*     */ {
/*     */   static final VarHandle TABLE_BUSY;
/*  90 */   static final int NCPU = Runtime.getRuntime().availableProcessors();
/*     */ 
/*     */   
/*  93 */   static final int MAXIMUM_TABLE_SIZE = 4 * Caffeine.ceilingPowerOfTwo(NCPU);
/*     */ 
/*     */   
/*     */   static final int ATTEMPTS = 3;
/*     */ 
/*     */   
/*     */   volatile Buffer<E>[] table;
/*     */ 
/*     */   
/*     */   volatile int tableBusy;
/*     */ 
/*     */   
/*     */   final boolean casTableBusy() {
/* 106 */     return TABLE_BUSY.compareAndSet(this, 0, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract Buffer<E> create(E paramE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int offer(E e) {
/* 120 */     long z = mix64(Thread.currentThread().getId());
/* 121 */     int increment = (int)(z >>> 32L) | 0x1;
/* 122 */     int h = (int)z;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 127 */     boolean uncontended = true;
/* 128 */     Buffer<E>[] buffers = this.table; int mask; Buffer<E> buffer;
/* 129 */     if (buffers != null && (mask = buffers.length - 1) >= 0 && (buffer = buffers[h & mask]) != null) {
/*     */       int result;
/*     */       
/* 132 */       if (uncontended = ((result = buffer.offer(e)) != -1))
/*     */       {
/*     */         
/* 135 */         return result;
/*     */       }
/*     */     } 
/*     */     return expandOrRetry(e, h, increment, uncontended);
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
/*     */   final int expandOrRetry(E e, int h, int increment, boolean wasUncontended) {
/* 150 */     int result = -1;
/* 151 */     boolean collide = false;
/* 152 */     int attempt = 0; while (true) { if (attempt < 3)
/*     */       { Buffer<E>[] buffers;
/*     */         
/*     */         int n;
/* 156 */         if ((buffers = this.table) != null && (n = buffers.length) > 0)
/* 157 */         { Buffer<E> buffer; if ((buffer = buffers[n - 1 & h]) == null)
/* 158 */           { if (this.tableBusy == 0 && casTableBusy())
/* 159 */             { boolean created = false; try {
/*     */                 Buffer<E>[] rs;
/*     */                 int mask;
/*     */                 int j;
/* 163 */                 if ((rs = this.table) != null && (mask = rs.length) > 0 && rs[j = mask - 1 & h] == null) {
/*     */                   
/* 165 */                   rs[j] = create(e);
/* 166 */                   created = true;
/*     */                 } 
/*     */               } finally {
/* 169 */                 this.tableBusy = 0;
/*     */               } 
/* 171 */               if (created) {
/* 172 */                 result = 0;
/*     */                 
/*     */                 break;
/*     */               }  }
/*     */             else
/* 177 */             { collide = false;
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
/* 197 */               h += increment; }  continue; }  if (!wasUncontended) { wasUncontended = true; } else { if ((result = buffer.offer(e)) != -1) break;  if (n >= MAXIMUM_TABLE_SIZE || this.table != buffers) { collide = false; } else if (!collide) { collide = true; } else if (this.tableBusy == 0 && casTableBusy()) { try { if (this.table == buffers)
/* 198 */                   this.table = Arrays.<Buffer<E>>copyOf(buffers, n << 1);  } finally { this.tableBusy = 0; }  collide = false; continue; }  }  } else { if (this.tableBusy == 0 && this.table == buffers && casTableBusy()) {
/* 199 */             boolean init = false;
/*     */             try {
/* 201 */               if (this.table == buffers) {
/*     */                 
/* 203 */                 Buffer[] arrayOfBuffer = new Buffer[1];
/* 204 */                 arrayOfBuffer[0] = create(e);
/* 205 */                 this.table = (Buffer<E>[])arrayOfBuffer;
/* 206 */                 init = true;
/*     */               } 
/*     */             } finally {
/* 209 */               this.tableBusy = 0;
/*     */             } 
/* 211 */             if (init)
/* 212 */             { result = 0; break; } 
/*     */           }  continue; }
/*     */          }
/*     */       else { break; }
/*     */        h += increment; attempt++; }
/* 217 */      return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public void drainTo(Consumer<E> consumer) {
/* 222 */     Buffer<E>[] buffers = this.table;
/* 223 */     if (buffers == null) {
/*     */       return;
/*     */     }
/* 226 */     for (Buffer<E> buffer : buffers) {
/* 227 */       if (buffer != null) {
/* 228 */         buffer.drainTo(consumer);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public long reads() {
/* 235 */     Buffer<E>[] buffers = this.table;
/* 236 */     if (buffers == null) {
/* 237 */       return 0L;
/*     */     }
/* 239 */     long reads = 0L;
/* 240 */     for (Buffer<E> buffer : buffers) {
/* 241 */       if (buffer != null) {
/* 242 */         reads += buffer.reads();
/*     */       }
/*     */     } 
/* 245 */     return reads;
/*     */   }
/*     */ 
/*     */   
/*     */   public long writes() {
/* 250 */     Buffer<E>[] buffers = this.table;
/* 251 */     if (buffers == null) {
/* 252 */       return 0L;
/*     */     }
/* 254 */     long writes = 0L;
/* 255 */     for (Buffer<E> buffer : buffers) {
/* 256 */       if (buffer != null) {
/* 257 */         writes += buffer.writes();
/*     */       }
/*     */     } 
/* 260 */     return writes;
/*     */   }
/*     */ 
/*     */   
/*     */   static long mix64(long z) {
/* 265 */     z = (z ^ z >>> 30L) * -4658895280553007687L;
/* 266 */     z = (z ^ z >>> 27L) * -7723592293110705685L;
/* 267 */     return z ^ z >>> 31L;
/*     */   }
/*     */ 
/*     */   
/*     */   static {
/*     */     try {
/* 273 */       TABLE_BUSY = MethodHandles.lookup().findVarHandle(StripedBuffer.class, "tableBusy", int.class);
/* 274 */     } catch (ReflectiveOperationException e) {
/* 275 */       throw new ExceptionInInitializerError(e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\StripedBuffer.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */