/*    */ package org.spongepowered.configurate.util;
/*    */ 
/*    */ import java.util.Objects;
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
/*    */ public interface CheckedConsumer<V, E extends Throwable>
/*    */ {
/*    */   void accept(V paramV) throws E;
/*    */   
/*    */   static <V> CheckedConsumer<V, RuntimeException> from(Consumer<V> consumer) {
/* 50 */     Objects.requireNonNull(consumer); return consumer::accept;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\CheckedConsumer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */