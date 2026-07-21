/*    */ package com.moulberry.axiom.noise;
/*    */ 
/*    */ public class FBMNoise
/*    */   implements NoiseInterface {
/*    */   private final NoiseInterface[] delegateNoise;
/*    */   private final float lacunarity;
/*    */   private final float gain;
/*    */   private final float startAmplitude;
/*    */   
/*    */   public FBMNoise(float lacunarity, float gain, NoiseInterface... delegateNoise) {
/* 11 */     this.delegateNoise = delegateNoise;
/* 12 */     this.lacunarity = lacunarity;
/* 13 */     this.gain = gain;
/*    */     
/* 15 */     float bounds = 0.0F;
/* 16 */     float amplitude = 1.0F;
/* 17 */     for (int i = 0; i < this.delegateNoise.length; i++) {
/* 18 */       bounds += amplitude;
/* 19 */       amplitude *= this.gain;
/*    */     } 
/* 21 */     this.startAmplitude = 1.0F / bounds;
/*    */   }
/*    */ 
/*    */   
/*    */   public float evaluate(double x, double y) {
/* 26 */     float amplitude = this.startAmplitude;
/* 27 */     float result = 0.0F;
/* 28 */     for (NoiseInterface noise : this.delegateNoise) {
/* 29 */       result += amplitude * noise.evaluate(x, y);
/*    */       
/* 31 */       amplitude *= this.gain;
/* 32 */       x *= this.lacunarity;
/* 33 */       y *= this.lacunarity;
/*    */     } 
/* 35 */     return result;
/*    */   }
/*    */ 
/*    */   
/*    */   public float evaluate(double x, double y, double z) {
/* 40 */     float amplitude = this.startAmplitude;
/* 41 */     float result = 0.0F;
/* 42 */     for (NoiseInterface noise : this.delegateNoise) {
/* 43 */       result += amplitude * noise.evaluate(x, y, z);
/*    */       
/* 45 */       amplitude *= this.gain;
/* 46 */       x *= this.lacunarity;
/* 47 */       y *= this.lacunarity;
/* 48 */       z *= this.lacunarity;
/*    */     } 
/* 50 */     return result;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\FBMNoise.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */