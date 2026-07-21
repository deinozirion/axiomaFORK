/*    */ package de.articdive.jnoise.modifiers.clamp;
/*    */ 
/*    */ import de.articdive.jnoise.core.api.modifiers.NoiseModifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ClampModifier
/*    */   implements NoiseModifier
/*    */ {
/*    */   private final double lower;
/*    */   private final double upper;
/*    */   
/*    */   public ClampModifier(double lower, double upper) {
/* 20 */     this.lower = lower;
/* 21 */     this.upper = upper;
/*    */   }
/*    */ 
/*    */   
/*    */   public double apply(double result) {
/* 26 */     return Math.max(this.lower, Math.min(this.upper, result));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\modifiers\clamp\ClampModifier.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */