/*    */ package com.moulberry.axiom;
/*    */ 
/*    */ import java.lang.ref.Cleaner;
/*    */ import net.minecraft.class_128;
/*    */ import net.minecraft.class_310;
/*    */ 
/*    */ public class GlobalCleaner
/*    */ {
/*  9 */   public static final Cleaner INSTANCE = Cleaner.create();
/*    */   
/*    */   public static LeakChecker createLeakChecker(Object object, String name) {
/* 12 */     StackTraceElement[] trace = Thread.currentThread().getStackTrace();
/*    */     
/* 14 */     String callingClass = trace[3].getClassName();
/* 15 */     StringBuilder builder = new StringBuilder();
/* 16 */     builder.append(name).append(" [").append(callingClass).append("]\n");
/* 17 */     for (int i = 3; i < trace.length; i++) {
/* 18 */       builder.append("\tat ").append(trace[i]).append("\n");
/*    */     }
/*    */     
/* 21 */     LeakChecker leakChecker = new LeakCheckerImpl(builder.toString());
/* 22 */     INSTANCE.register(object, leakChecker);
/* 23 */     return leakChecker;
/*    */   }
/*    */ 
/*    */   
/*    */   private static class LeakCheckerImpl
/*    */     implements Runnable, LeakChecker
/*    */   {
/*    */     private boolean active = true;
/*    */     
/*    */     private final String trace;
/*    */     
/*    */     public LeakCheckerImpl(String trace) {
/* 35 */       this.trace = trace;
/*    */     }
/*    */ 
/*    */     
/*    */     public void run() {
/* 40 */       if (this.active) {
/* 41 */         class_310.method_1551().method_1494(new class_128(this.trace, new Error("LeakChecker was triggered!")));
/*    */       }
/*    */     }
/*    */ 
/*    */     
/*    */     public void disarm() {
/* 47 */       this.active = false;
/*    */     }
/*    */   }
/*    */   
/*    */   public static interface LeakChecker extends Runnable {
/*    */     void disarm();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\GlobalCleaner.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */