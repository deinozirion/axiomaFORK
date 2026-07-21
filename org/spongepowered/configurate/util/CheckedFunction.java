/*    */ package org.spongepowered.configurate.util;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface CheckedFunction<I, O, E extends Exception>
/*    */ {
/*    */   O apply(I paramI) throws E;
/*    */   
/*    */   static <I, O> CheckedFunction<I, O, RuntimeException> from(Function<I, O> func) {
/* 56 */     Objects.requireNonNull(Objects.<Function>requireNonNull(func, "func")); return (Function)Objects.<Function>requireNonNull(func, "func")::apply;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\CheckedFunction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */