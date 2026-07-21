/*   */ package de.articdive.jnoise.modules.combination;
/*   */ @FunctionalInterface
/*   */ public interface Combiner {
/*   */   public static final Combiner MULTIPLY;
/* 5 */   public static final Combiner ADD = Double::sum; double combine(double paramDouble1, double paramDouble2); static {
/* 6 */     MULTIPLY = ((a, b) -> a * b);
/* 7 */   } public static final Combiner MAX = Math::max;
/* 8 */   public static final Combiner MIN = Math::min;
/* 9 */   public static final Combiner POW = Math::pow;
/*   */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\modules\combination\Combiner.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */