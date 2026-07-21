/*    */ package com.github.benmanes.caffeine.cache;
/*    */ 
/*    */ import java.util.function.Consumer;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ interface Buffer<E>
/*    */ {
/*    */   public static final int FULL = 1;
/*    */   public static final int FAILED = -1;
/*    */   public static final int SUCCESS = 0;
/*    */   
/*    */   static <E> Buffer<E> disabled() {
/* 40 */     return DisabledBuffer.INSTANCE;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   int offer(E paramE);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void drainTo(Consumer<E> paramConsumer);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default long size() {
/* 67 */     return writes() - reads();
/*    */   }
/*    */   
/*    */   long reads();
/*    */   
/*    */   long writes();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Buffer.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */