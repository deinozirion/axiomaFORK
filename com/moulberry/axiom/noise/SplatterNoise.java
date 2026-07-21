/*    */ package com.moulberry.axiom.noise;
/*    */ 
/*    */ public class SplatterNoise
/*    */   implements NoiseInterface {
/*    */   private final SimplexNoise simplexNoise;
/*    */   private final WhiteNoise whiteNoise;
/*    */   private final float scaleX;
/*    */   private final float scaleY;
/*    */   private final float scaleZ;
/*    */   
/*    */   public SplatterNoise(long seed, float scaleX, float scaleY, float scaleZ) {
/* 12 */     this.simplexNoise = new SimplexNoise(seed);
/* 13 */     this.whiteNoise = new WhiteNoise(seed + 10L);
/* 14 */     this.scaleX = scaleX;
/* 15 */     this.scaleY = scaleY;
/* 16 */     this.scaleZ = scaleZ;
/*    */   }
/*    */ 
/*    */   
/*    */   public float evaluate(double x, double y) {
/* 21 */     float simplex = this.simplexNoise.evaluate(x, y);
/* 22 */     float white = this.whiteNoise.evaluate(x * this.scaleX, y * this.scaleY) * 0.4F + 0.3F;
/*    */     
/* 24 */     if (white < 0.5D) {
/* 25 */       white *= 2.0F;
/* 26 */       return simplex * white;
/*    */     } 
/* 28 */     white = (white - 0.5F) * 2.0F;
/* 29 */     return simplex * (1.0F - white) + white;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float evaluate(double x, double y, double z) {
/* 35 */     float simplex = this.simplexNoise.evaluate(x, y, z);
/* 36 */     float white = this.whiteNoise.evaluate(x * this.scaleX, y * this.scaleY, z * this.scaleZ) * 0.4F + 0.3F;
/*    */     
/* 38 */     if (white < 0.5D) {
/* 39 */       white *= 2.0F;
/* 40 */       return simplex * white;
/*    */     } 
/* 42 */     white = (white - 0.5F) * 2.0F;
/* 43 */     return simplex * (1.0F - white) + white;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\SplatterNoise.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */