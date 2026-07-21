/*    */ package de.articdive.jnoise.modifiers.inverter;
/*    */ 
/*    */ import de.articdive.jnoise.core.api.modifiers.NoiseModifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class InvertModifier
/*    */   implements NoiseModifier
/*    */ {
/*    */   public double apply(double result) {
/* 13 */     return -result;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\modifiers\inverter\InvertModifier.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */