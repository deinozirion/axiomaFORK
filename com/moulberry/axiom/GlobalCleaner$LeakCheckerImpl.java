/*    */ package com.moulberry.axiom;
/*    */ 
/*    */ import net.minecraft.class_128;
/*    */ import net.minecraft.class_310;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class LeakCheckerImpl
/*    */   implements Runnable, GlobalCleaner.LeakChecker
/*    */ {
/*    */   private boolean active = true;
/*    */   private final String trace;
/*    */   
/*    */   public LeakCheckerImpl(String trace) {
/* 35 */     this.trace = trace;
/*    */   }
/*    */ 
/*    */   
/*    */   public void run() {
/* 40 */     if (this.active) {
/* 41 */       class_310.method_1551().method_1494(new class_128(this.trace, new Error("LeakChecker was triggered!")));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void disarm() {
/* 47 */     this.active = false;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\GlobalCleaner$LeakCheckerImpl.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */