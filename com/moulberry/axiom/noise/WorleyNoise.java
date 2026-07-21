/*     */ package com.moulberry.axiom.noise;
/*     */ 
/*     */ public class WorleyNoise
/*     */   implements NoiseInterface {
/*     */   private final int seed;
/*     */   private final float jitter;
/*     */   private final float firstFactor;
/*     */   private final float secondFactor;
/*     */   private final float thirdFactor;
/*     */   
/*     */   public WorleyNoise(long seed, float jitter, float firstFactor, float secondFactor, float thirdFactor) {
/*  12 */     this.seed = Long.hashCode(seed);
/*  13 */     this.jitter = jitter;
/*  14 */     this.firstFactor = firstFactor;
/*  15 */     this.secondFactor = secondFactor;
/*  16 */     this.thirdFactor = thirdFactor;
/*     */   }
/*     */   
/*     */   public float evaluate(double x, double y) {
/*  20 */     double floorX = Math.floor(x);
/*  21 */     double floorY = Math.floor(y);
/*  22 */     int cellX = (int)floorX;
/*  23 */     int cellY = (int)floorY;
/*  24 */     float fracX = (float)(x - floorX);
/*  25 */     float fracY = (float)(y - floorY);
/*     */     
/*  27 */     int xPrimed = (cellX - 2) * 501125321;
/*  28 */     int yPrimedBase = (cellY - 2) * 1136930381;
/*     */     
/*  30 */     float closestSq = Float.MAX_VALUE;
/*  31 */     float secondClosestSq = Float.MAX_VALUE;
/*  32 */     float thirdClosestSq = Float.MAX_VALUE;
/*     */     
/*  34 */     for (int xo = -2; xo <= 2; xo++) {
/*  35 */       int yPrimed = yPrimedBase;
/*     */       
/*  37 */       for (int yo = -2; yo <= 2; yo++) {
/*  38 */         int hash = NoiseHelper.hash(this.seed, xPrimed, yPrimed);
/*  39 */         int idx = hash & 0x1FE;
/*     */         
/*  41 */         double rx = NoiseHelper.RAND_VECS_2D[idx];
/*  42 */         double ry = NoiseHelper.RAND_VECS_2D[idx | 0x1];
/*     */         
/*  44 */         rx += 0.3141592653589793D * xPrimed;
/*  45 */         ry += 0.2718281828459045D * yPrimed;
/*  46 */         rx -= Math.floor(rx);
/*  47 */         ry -= Math.floor(ry);
/*     */         
/*  49 */         rx = (rx - 0.5D) * this.jitter + 0.5D;
/*  50 */         ry = (ry - 0.5D) * this.jitter + 0.5D;
/*     */         
/*  52 */         float offsetX = xo + (float)rx - fracX;
/*  53 */         float offsetY = yo + (float)ry - fracY;
/*     */         
/*  55 */         float distanceSq = offsetX * offsetX + offsetY * offsetY;
/*  56 */         distanceSq *= distanceSq;
/*  57 */         if (distanceSq < closestSq) {
/*  58 */           thirdClosestSq = secondClosestSq;
/*  59 */           secondClosestSq = closestSq;
/*  60 */           closestSq = distanceSq;
/*  61 */         } else if (distanceSq < secondClosestSq) {
/*  62 */           thirdClosestSq = secondClosestSq;
/*  63 */           secondClosestSq = distanceSq;
/*  64 */         } else if (distanceSq < thirdClosestSq) {
/*  65 */           thirdClosestSq = distanceSq;
/*     */         } 
/*     */         
/*  68 */         yPrimed += 1136930381;
/*     */       } 
/*     */       
/*  71 */       xPrimed += 501125321;
/*     */     } 
/*     */     
/*  74 */     float closest = (float)Math.sqrt(closestSq);
/*  75 */     float secondClosest = (float)Math.sqrt(secondClosestSq);
/*  76 */     float thirdClosest = (float)Math.sqrt(thirdClosestSq);
/*     */     
/*  78 */     float result = thirdClosest * this.thirdFactor + secondClosest * this.secondFactor + closest * this.firstFactor;
/*  79 */     return Math.max(0.0F, Math.min(1.0F, result));
/*     */   }
/*     */   
/*     */   public float evaluate(double x, double y, double z) {
/*  83 */     double floorX = Math.floor(x);
/*  84 */     double floorY = Math.floor(y);
/*  85 */     double floorZ = Math.floor(z);
/*  86 */     int cellX = (int)floorX;
/*  87 */     int cellY = (int)floorY;
/*  88 */     int cellZ = (int)floorZ;
/*  89 */     float fracX = (float)(x - floorX);
/*  90 */     float fracY = (float)(y - floorY);
/*  91 */     float fracZ = (float)(z - floorZ);
/*     */     
/*  93 */     float closestSq = Float.MAX_VALUE;
/*  94 */     float secondClosestSq = Float.MAX_VALUE;
/*  95 */     float thirdClosestSq = Float.MAX_VALUE;
/*     */     
/*  97 */     int xPrimed = (cellX - 2) * 501125321;
/*  98 */     int yPrimedBase = (cellY - 2) * 1136930381;
/*  99 */     int zPrimedBase = (cellZ - 2) * 1720413743;
/*     */     
/* 101 */     for (int xo = -2; xo <= 2; xo++) {
/* 102 */       int yPrimed = yPrimedBase;
/*     */       
/* 104 */       for (int yo = -2; yo <= 2; yo++) {
/* 105 */         int zPrimed = zPrimedBase;
/*     */         
/* 107 */         for (int zo = -2; zo <= 2; zo++) {
/* 108 */           int hash = NoiseHelper.hash(this.seed, xPrimed, yPrimed, zPrimed);
/* 109 */           int idx = hash & 0x3FC;
/*     */           
/* 111 */           double rx = NoiseHelper.RAND_VECS_3D[idx];
/* 112 */           double ry = NoiseHelper.RAND_VECS_3D[idx | 0x1];
/* 113 */           double rz = NoiseHelper.RAND_VECS_3D[idx | 0x2];
/*     */           
/* 115 */           rx += 0.3141592653589793D * xPrimed;
/* 116 */           ry += 0.2718281828459045D * yPrimed;
/* 117 */           rz += 0.4142135623730951D * zPrimed;
/* 118 */           rx -= Math.floor(rx);
/* 119 */           ry -= Math.floor(ry);
/* 120 */           rz -= Math.floor(rz);
/*     */           
/* 122 */           rx = (rx - 0.5D) * this.jitter + 0.5D;
/* 123 */           ry = (ry - 0.5D) * this.jitter + 0.5D;
/* 124 */           rz = (rz - 0.5D) * this.jitter + 0.5D;
/*     */           
/* 126 */           float offsetX = xo + (float)rx - fracX;
/* 127 */           float offsetY = yo + (float)ry - fracY;
/* 128 */           float offsetZ = zo + (float)rz - fracZ;
/*     */           
/* 130 */           float distanceSq = offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ;
/* 131 */           if (distanceSq < closestSq) {
/* 132 */             thirdClosestSq = secondClosestSq;
/* 133 */             secondClosestSq = closestSq;
/* 134 */             closestSq = distanceSq;
/* 135 */           } else if (distanceSq < secondClosestSq) {
/* 136 */             thirdClosestSq = secondClosestSq;
/* 137 */             secondClosestSq = distanceSq;
/* 138 */           } else if (distanceSq < thirdClosestSq) {
/* 139 */             thirdClosestSq = distanceSq;
/*     */           } 
/*     */           
/* 142 */           zPrimed += 1720413743;
/*     */         } 
/*     */         
/* 145 */         yPrimed += 1136930381;
/*     */       } 
/*     */       
/* 148 */       xPrimed += 501125321;
/*     */     } 
/*     */     
/* 151 */     float closest = (float)Math.sqrt(closestSq);
/* 152 */     float secondClosest = (float)Math.sqrt(secondClosestSq);
/* 153 */     float thirdClosest = (float)Math.sqrt(thirdClosestSq);
/*     */     
/* 155 */     float result = thirdClosest * this.thirdFactor + secondClosest * this.secondFactor + closest * this.firstFactor;
/* 156 */     return Math.max(0.0F, Math.min(1.0F, result));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\WorleyNoise.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */