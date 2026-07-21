/*    */ package org.spongepowered.configurate.util;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.function.Supplier;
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
/*    */ @FunctionalInterface
/*    */ public interface CheckedSupplier<V, E extends Throwable>
/*    */ {
/*    */   V get() throws E;
/*    */   
/*    */   static <V> CheckedSupplier<V, RuntimeException> from(Supplier<V> consumer) {
/* 50 */     Objects.requireNonNull(consumer); return consumer::get;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\CheckedSupplier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */