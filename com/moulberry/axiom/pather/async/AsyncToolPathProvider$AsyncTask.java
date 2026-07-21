/*    */ package com.moulberry.axiom.pather.async;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*    */ import java.util.concurrent.ArrayBlockingQueue;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import java.util.concurrent.atomic.AtomicBoolean;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class AsyncTask
/*    */   extends Record
/*    */   implements Runnable
/*    */ {
/*    */   private final ArrayBlockingQueue<long[]> in;
/*    */   private final AtomicBoolean stopTask;
/*    */   private final AtomicBoolean stopTaskWhenInputEmpty;
/*    */   private final AtomicBoolean stoppedTask;
/*    */   private final AsyncToolPather pather;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #47	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #47	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #47	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/pather/async/AsyncToolPathProvider$AsyncTask;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public AsyncTask(ArrayBlockingQueue<long[]> in, AtomicBoolean stopTask, AtomicBoolean stopTaskWhenInputEmpty, AtomicBoolean stoppedTask, AsyncToolPather pather) {
/* 47 */     this.in = in; this.stopTask = stopTask; this.stopTaskWhenInputEmpty = stopTaskWhenInputEmpty; this.stoppedTask = stoppedTask; this.pather = pather; } public ArrayBlockingQueue<long[]> in() { return this.in; } public AtomicBoolean stopTask() { return this.stopTask; } public AtomicBoolean stopTaskWhenInputEmpty() { return this.stopTaskWhenInputEmpty; } public AtomicBoolean stoppedTask() { return this.stoppedTask; } public AsyncToolPather pather() { return this.pather; }
/*    */   
/*    */   public void run() {
/*    */     try {
/* 51 */       while (!this.stopTask.get()) {
/* 52 */         long[] firstPosition = this.in.poll(10L, TimeUnit.MILLISECONDS);
/* 53 */         if (firstPosition != null) {
/* 54 */           if (firstPosition.length != 1) throw new FaultyImplementationError(); 
/* 55 */           this.pather.acceptInitial(firstPosition[0]); break;
/*    */         } 
/* 57 */         if (this.stopTaskWhenInputEmpty.get()) {
/*    */           return;
/*    */         }
/*    */       } 
/*    */       
/* 62 */       while (!this.stopTask.get()) {
/* 63 */         long[] polled = this.in.poll(10L, TimeUnit.MILLISECONDS);
/* 64 */         if (polled != null) {
/* 65 */           this.pather.accept(polled); continue;
/* 66 */         }  if (this.stopTaskWhenInputEmpty.get()) {
/*    */           return;
/*    */         }
/*    */       } 
/* 70 */     } catch (Throwable t) {
/* 71 */       Axiom.LOGGER.error("Error inside AsyncToolPathProvider#AsyncTask", t);
/*    */     } finally {
/* 73 */       this.stopTask.set(true);
/* 74 */       this.stoppedTask.set(true);
/* 75 */       this.stopTaskWhenInputEmpty.set(true);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\pather\async\AsyncToolPathProvider$AsyncTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */