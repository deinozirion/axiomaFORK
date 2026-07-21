/*   */ package com.moulberry.axiom.funcinterfaces;
/*   */ 
/*   */ @FunctionalInterface
/*   */ public interface BiFloatPredicate {
/*   */   public static final BiFloatPredicate TRUE = (x, y) -> true;
/*   */   
/*   */   boolean test(float paramFloat1, float paramFloat2);
/*   */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\funcinterfaces\BiFloatPredicate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */