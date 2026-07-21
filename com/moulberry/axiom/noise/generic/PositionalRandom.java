/*    */ package com.moulberry.axiom.noise.generic;
/*    */ 
/*    */ import net.minecraft.class_3532;
/*    */ 
/*    */ 
/*    */ public class PositionalRandom
/*    */ {
/*    */   private long seedLow;
/*    */   private long seedHigh;
/*    */   private final long originalSeedLow;
/*    */   private final long originalSeedHigh;
/*    */   
/*    */   public PositionalRandom(long seedLow, long seedHigh) {
/* 14 */     this.originalSeedLow = this.seedLow = -7046029254386353131L;
/* 15 */     this.originalSeedHigh = this.seedHigh = 7640891576956012809L;
/*    */     
/* 17 */     this.originalSeedLow = this.seedLow = seedLow;
/* 18 */     this.originalSeedHigh = this.seedHigh = seedHigh;
/*    */   }
/*    */ 
/*    */   
/*    */   public void at(int x, int y, int z) {
/* 23 */     this.seedLow = class_3532.method_15371(x, y, z) ^ this.originalSeedLow;
/* 24 */     this.seedHigh = this.originalSeedHigh;
/*    */   }
/*    */   
/*    */   public long nextLong() {
/* 28 */     long low = this.seedLow;
/* 29 */     long high = this.seedHigh;
/* 30 */     long value = Long.rotateLeft(low + high, 17) + low;
/* 31 */     this.seedLow = Long.rotateLeft(low, 49) ^ (high ^= low) ^ high << 21L;
/* 32 */     this.seedHigh = Long.rotateLeft(high, 28);
/* 33 */     return value;
/*    */   }
/*    */   
/*    */   public int nextInt() {
/* 37 */     return (int)next(32);
/*    */   }
/*    */   
/*    */   public int nextInt(int bound) {
/* 41 */     long value = (nextInt() % bound);
/* 42 */     if (value < 0L) value += bound; 
/* 43 */     return (int)value;
/*    */   }
/*    */   
/*    */   public float nextFloat() {
/* 47 */     return (float)next(24) / 1.6777216E7F;
/*    */   }
/*    */   
/*    */   public boolean nextBoolean() {
/* 51 */     return (nextLong() >= 0L);
/*    */   }
/*    */   
/*    */   private long next(int bits) {
/* 55 */     return nextLong() >>> 64 - bits;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\generic\PositionalRandom.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */