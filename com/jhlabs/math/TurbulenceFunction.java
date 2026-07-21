/*    */ package com.jhlabs.math;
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
/*    */ public class TurbulenceFunction
/*    */   extends CompoundFunction2D
/*    */ {
/*    */   private float octaves;
/*    */   
/*    */   public TurbulenceFunction(Function2D basis, float octaves) {
/* 24 */     super(basis);
/* 25 */     this.octaves = octaves;
/*    */   }
/*    */   
/*    */   public void setOctaves(float octaves) {
/* 29 */     this.octaves = octaves;
/*    */   }
/*    */   
/*    */   public float getOctaves() {
/* 33 */     return this.octaves;
/*    */   }
/*    */   
/*    */   public float evaluate(float x, float y) {
/* 37 */     float t = 0.0F;
/*    */     float f;
/* 39 */     for (f = 1.0F; f <= this.octaves; f *= 2.0F)
/* 40 */       t += Math.abs(this.basis.evaluate(f * x, f * y)) / f; 
/* 41 */     return t;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\TurbulenceFunction.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */