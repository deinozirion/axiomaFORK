/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.invoke.MethodHandles;
/*     */ import java.lang.invoke.VarHandle;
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
/*     */ final class BoundedBuffer<E>
/*     */   extends StripedBuffer<E>
/*     */ {
/*     */   static final int BUFFER_SIZE = 16;
/*     */   static final int MASK = 15;
/*     */   
/*     */   protected Buffer<E> create(E e) {
/*  54 */     return new RingBuffer<>(e);
/*     */   }
/*     */   
/*     */   static final class RingBuffer<E> extends BBHeader.ReadAndWriteCounterRef implements Buffer<E> {
/*  58 */     static final VarHandle BUFFER = MethodHandles.arrayElementVarHandle(Object[].class);
/*     */     
/*     */     final Object[] buffer;
/*     */     
/*     */     public RingBuffer(E e) {
/*  63 */       this.buffer = new Object[16];
/*  64 */       BUFFER.set(this.buffer, 0, e);
/*  65 */       WRITE.set(this, 1);
/*     */     }
/*     */ 
/*     */     
/*     */     public int offer(E e) {
/*  70 */       long head = this.readCounter;
/*  71 */       long tail = writeCounterOpaque();
/*  72 */       long size = tail - head;
/*  73 */       if (size >= 16L) {
/*  74 */         return 1;
/*     */       }
/*  76 */       if (casWriteCounter(tail, tail + 1L)) {
/*  77 */         int index = (int)(tail & 0xFL);
/*  78 */         BUFFER.setRelease(this.buffer, index, e);
/*  79 */         return 0;
/*     */       } 
/*  81 */       return -1;
/*     */     }
/*     */ 
/*     */     
/*     */     public void drainTo(Consumer<E> consumer) {
/*  86 */       long head = this.readCounter;
/*  87 */       long tail = writeCounterOpaque();
/*  88 */       long size = tail - head;
/*  89 */       if (size == 0L) {
/*     */         return;
/*     */       }
/*     */       do {
/*  93 */         int index = (int)(head & 0xFL);
/*  94 */         E e = (E)BUFFER.getAcquire(this.buffer, index);
/*  95 */         if (e == null) {
/*     */           break;
/*     */         }
/*     */         
/*  99 */         BUFFER.setRelease(this.buffer, index, null);
/* 100 */         consumer.accept(e);
/* 101 */         head++;
/* 102 */       } while (head != tail);
/* 103 */       setReadCounterOpaque(head);
/*     */     }
/*     */ 
/*     */     
/*     */     public long reads() {
/* 108 */       return this.readCounter;
/*     */     }
/*     */ 
/*     */     
/*     */     public long writes() {
/* 113 */       return this.writeCounter;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\BoundedBuffer.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */