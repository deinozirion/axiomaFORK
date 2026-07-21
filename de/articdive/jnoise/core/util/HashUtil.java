/*    */ package de.articdive.jnoise.core.util;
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
/*    */ public final class HashUtil
/*    */ {
/*    */   public static final int X_PRIME = 1619;
/*    */   public static final int Y_PRIME = 31337;
/*    */   public static final int Z_PRIME = 6971;
/*    */   public static final int W_PRIME = 1013;
/*    */   
/*    */   public static int hash1D(long seed, long x) {
/* 38 */     long hash = seed ^ 1619L * x;
/*    */     
/* 40 */     return (int)finalizeHash(hash);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int hash2D(long seed, long x, long y) {
/* 52 */     long hash = seed ^ 1619L * x;
/* 53 */     hash ^= 31337L * y;
/*    */     
/* 55 */     return (int)finalizeHash(hash);
/*    */   }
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
/*    */   public static int hash3D(long seed, long x, long y, long z) {
/* 68 */     long hash = seed ^ 1619L * x;
/* 69 */     hash ^= 31337L * y;
/* 70 */     hash ^= 6971L * z;
/*    */     
/* 72 */     return (int)finalizeHash(hash);
/*    */   }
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
/*    */   public static int hash4D(long seed, long x, long y, long z, long w) {
/* 86 */     long hash = seed ^ 1619L * x;
/* 87 */     hash ^= 31337L * y;
/* 88 */     hash ^= 6971L * z;
/* 89 */     hash ^= 1013L * w;
/*    */     
/* 91 */     return (int)finalizeHash(hash);
/*    */   }
/*    */   
/*    */   private static long finalizeHash(long hash) {
/* 95 */     hash = hash * hash * hash * 60493L;
/* 96 */     return hash >> 13L ^ hash;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\cor\\util\HashUtil.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */