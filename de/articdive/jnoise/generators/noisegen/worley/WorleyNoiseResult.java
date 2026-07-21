/*    */ package de.articdive.jnoise.generators.noisegen.worley;
/*    */ 
/*    */ import de.articdive.jnoise.core.api.noisegen.NoiseResult;
/*    */ import de.articdive.jnoise.core.util.vectors.Vector;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WorleyNoiseResult<V extends Vector>
/*    */   implements NoiseResult
/*    */ {
/*    */   @Nullable
/*    */   private final V closestPoint;
/*    */   private final double unmodifiedValue;
/*    */   private double value;
/*    */   
/*    */   public WorleyNoiseResult(double value, @Nullable V closestPoint) {
/* 18 */     this.unmodifiedValue = value;
/* 19 */     this.value = value;
/* 20 */     this.closestPoint = closestPoint;
/*    */   }
/*    */ 
/*    */   
/*    */   public double getValue() {
/* 25 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setValue(double value) {
/* 30 */     this.value = value;
/*    */   }
/*    */   
/*    */   public double getUnmodifiedValue() {
/* 34 */     return this.unmodifiedValue;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public V getClosestPoint() {
/* 39 */     return this.closestPoint;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noisegen\worley\WorleyNoiseResult.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */