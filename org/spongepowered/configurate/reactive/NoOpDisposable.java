/*    */ package org.spongepowered.configurate.reactive;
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
/*    */ final class NoOpDisposable
/*    */   implements Disposable
/*    */ {
/* 26 */   static final NoOpDisposable INSTANCE = new NoOpDisposable();
/*    */   
/*    */   public void dispose() {}
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reactive\NoOpDisposable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */