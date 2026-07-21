/*    */ package com.moulberry.axiom.noise;
/*    */ 
/*    */ public class WhiteNoise
/*    */   implements NoiseInterface {
/*    */   private final int seed;
/*    */   
/*    */   public WhiteNoise(long seed) {
/*  8 */     this.seed = Long.hashCode(seed);
/*    */   }
/*    */   
/*    */   public float evaluate(double x, double y) {
/* 12 */     int cellX = (int)Math.floor(x);
/* 13 */     int cellY = (int)Math.floor(y);
/*    */     
/* 15 */     int hash = NoiseHelper.hash(this.seed, cellX * 501125321, cellY * 1136930381);
/* 16 */     double v = NoiseHelper.RAND_FLOATS[hash & 0xFF];
/*    */     
/* 18 */     v += 0.3141592653589793D * (cellX * 501125321);
/* 19 */     v += 0.2718281828459045D * (cellY * 1136930381);
/* 20 */     v -= Math.floor(v);
/*    */     
/* 22 */     return (float)v;
/*    */   }
/*    */   
/*    */   public float evaluate(double x, double y, double z) {
/* 26 */     int cellX = (int)Math.floor(x);
/* 27 */     int cellY = (int)Math.floor(y);
/* 28 */     int cellZ = (int)Math.floor(z);
/*    */     
/* 30 */     int hash = NoiseHelper.hash(this.seed, cellX * 501125321, cellY * 1136930381, cellZ * 1720413743);
/*    */     
/* 32 */     double v = NoiseHelper.RAND_FLOATS[hash & 0xFF];
/*    */     
/* 34 */     v += 0.3141592653589793D * (cellX * 501125321);
/* 35 */     v += 0.2718281828459045D * (cellY * 1136930381);
/* 36 */     v += 0.4142135623730951D * (cellZ * 1720413743);
/* 37 */     v -= Math.floor(v);
/*    */     
/* 39 */     return (float)v;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\WhiteNoise.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */