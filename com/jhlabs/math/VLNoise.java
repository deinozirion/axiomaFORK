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
/*    */ public class VLNoise
/*    */   implements Function2D
/*    */ {
/* 21 */   private float distortion = 10.0F;
/*    */   
/*    */   public void setDistortion(float distortion) {
/* 24 */     this.distortion = distortion;
/*    */   }
/*    */   
/*    */   public float getDistortion() {
/* 28 */     return this.distortion;
/*    */   }
/*    */   
/*    */   public float evaluate(float x, float y) {
/* 32 */     float ox = Noise.noise2(x + 0.5F, y) * this.distortion;
/* 33 */     float oy = Noise.noise2(x, y + 0.5F) * this.distortion;
/* 34 */     return Noise.noise2(x + ox, y + oy);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\VLNoise.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */