/*    */ package org.spongepowered.configurate.reference;
/*    */ 
/*    */ import java.util.concurrent.ThreadFactory;
/*    */ import java.util.concurrent.atomic.AtomicInteger;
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
/*    */ class PrefixedNameThreadFactory
/*    */   implements ThreadFactory
/*    */ {
/*    */   private final String name;
/*    */   private final boolean daemon;
/* 32 */   private final AtomicInteger counter = new AtomicInteger();
/*    */   
/*    */   PrefixedNameThreadFactory(String prefix, boolean daemon) {
/* 35 */     this.name = prefix.endsWith("-") ? prefix : (prefix + "-");
/* 36 */     this.daemon = daemon;
/*    */   }
/*    */ 
/*    */   
/*    */   public Thread newThread(Runnable runnable) {
/* 41 */     Thread ret = new Thread(runnable, this.name + this.counter.getAndIncrement());
/* 42 */     ret.setDaemon(this.daemon);
/* 43 */     return ret;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reference\PrefixedNameThreadFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */