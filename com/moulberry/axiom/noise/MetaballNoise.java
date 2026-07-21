/*     */ package com.moulberry.axiom.noise;
/*     */ 
/*     */ public class MetaballNoise
/*     */   implements NoiseInterface {
/*     */   private final int seed;
/*     */   private final float jitter;
/*     */   private final float range;
/*     */   
/*     */   public MetaballNoise(long seed, float jitter, float range) {
/*  10 */     this.seed = Long.hashCode(seed);
/*  11 */     this.jitter = jitter;
/*  12 */     this.range = range;
/*     */   }
/*     */   
/*     */   public float evaluate(double x, double y) {
/*  16 */     if (this.range == 0.0F) return 1.0F;
/*     */     
/*  18 */     double floorX = Math.floor(x);
/*  19 */     double floorY = Math.floor(y);
/*  20 */     int cellX = (int)floorX;
/*  21 */     int cellY = (int)floorY;
/*  22 */     float fracX = (float)(x - floorX);
/*  23 */     float fracY = (float)(y - floorY);
/*     */     
/*  25 */     float value = 1.0F;
/*  26 */     float rangeReciprocal = 1.0F / this.range;
/*     */     
/*  28 */     int rangeI = (int)Math.ceil(this.range);
/*     */     
/*  30 */     int xPrimed = (cellX - rangeI) * 501125321;
/*  31 */     int yPrimedBase = (cellY - rangeI) * 1136930381;
/*     */     
/*  33 */     for (int xo = -rangeI; xo <= rangeI; xo++) {
/*  34 */       int yPrimed = yPrimedBase;
/*     */       
/*  36 */       for (int yo = -rangeI; yo <= rangeI; yo++) {
/*  37 */         int hash = NoiseHelper.hash(this.seed, xPrimed, yPrimed);
/*  38 */         int idx = hash & 0x1FE;
/*     */         
/*  40 */         double rx = NoiseHelper.RAND_VECS_2D[idx];
/*  41 */         double ry = NoiseHelper.RAND_VECS_2D[idx | 0x1];
/*     */         
/*  43 */         rx += 0.3141592653589793D * xPrimed;
/*  44 */         ry += 0.2718281828459045D * yPrimed;
/*  45 */         rx -= Math.floor(rx);
/*  46 */         ry -= Math.floor(ry);
/*     */         
/*  48 */         rx = (rx - 0.5D) * this.jitter + 0.5D;
/*  49 */         ry = (ry - 0.5D) * this.jitter + 0.5D;
/*     */         
/*  51 */         float offsetX = xo + (float)rx - fracX;
/*  52 */         float offsetY = yo + (float)ry - fracY;
/*     */         
/*  54 */         float distance = (float)Math.sqrt((offsetX * offsetX + offsetY * offsetY));
/*  55 */         value = Math.min(value, value * distance * rangeReciprocal);
/*     */         
/*  57 */         yPrimed += 1136930381;
/*     */       } 
/*     */       
/*  60 */       xPrimed += 501125321;
/*     */     } 
/*     */     
/*  63 */     return value;
/*     */   }
/*     */   
/*     */   public float evaluate(double x, double y, double z) {
/*  67 */     if (this.range == 0.0F) return 1.0F;
/*     */     
/*  69 */     double floorX = Math.floor(x);
/*  70 */     double floorY = Math.floor(y);
/*  71 */     double floorZ = Math.floor(z);
/*  72 */     int cellX = (int)floorX;
/*  73 */     int cellY = (int)floorY;
/*  74 */     int cellZ = (int)floorZ;
/*  75 */     float fracX = (float)(x - floorX);
/*  76 */     float fracY = (float)(y - floorY);
/*  77 */     float fracZ = (float)(z - floorZ);
/*     */     
/*  79 */     float value = 1.0F;
/*  80 */     float rangeReciprocal = 1.0F / this.range;
/*     */     
/*  82 */     int rangeI = (int)Math.ceil(this.range);
/*     */     
/*  84 */     int xPrimed = (cellX - rangeI) * 501125321;
/*  85 */     int yPrimedBase = (cellY - rangeI) * 1136930381;
/*  86 */     int zPrimedBase = (cellZ - rangeI) * 1720413743;
/*     */     
/*  88 */     for (int xo = -rangeI; xo <= rangeI; xo++) {
/*  89 */       int yPrimed = yPrimedBase;
/*     */       
/*  91 */       for (int yo = -rangeI; yo <= rangeI; yo++) {
/*  92 */         int zPrimed = zPrimedBase;
/*     */         
/*  94 */         for (int zo = -rangeI; zo <= rangeI; zo++) {
/*  95 */           int hash = NoiseHelper.hash(this.seed, xPrimed, yPrimed, zPrimed);
/*  96 */           int idx = hash & 0x3FC;
/*     */           
/*  98 */           double rx = NoiseHelper.RAND_VECS_3D[idx];
/*  99 */           double ry = NoiseHelper.RAND_VECS_3D[idx | 0x1];
/* 100 */           double rz = NoiseHelper.RAND_VECS_3D[idx | 0x2];
/*     */           
/* 102 */           rx += 0.3141592653589793D * xPrimed;
/* 103 */           ry += 0.2718281828459045D * yPrimed;
/* 104 */           rz += 0.4142135623730951D * zPrimed;
/* 105 */           rx -= Math.floor(rx);
/* 106 */           ry -= Math.floor(ry);
/* 107 */           rz -= Math.floor(rz);
/*     */           
/* 109 */           rx = (rx - 0.5D) * this.jitter + 0.5D;
/* 110 */           ry = (ry - 0.5D) * this.jitter + 0.5D;
/* 111 */           rz = (rz - 0.5D) * this.jitter + 0.5D;
/*     */           
/* 113 */           float offsetX = xo + (float)rx - fracX;
/* 114 */           float offsetY = yo + (float)ry - fracY;
/* 115 */           float offsetZ = zo + (float)rz - fracZ;
/*     */           
/* 117 */           float distance = (float)Math.sqrt((offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ));
/* 118 */           value = Math.min(value, value * distance * rangeReciprocal);
/*     */           
/* 120 */           zPrimed += 1720413743;
/*     */         } 
/*     */         
/* 123 */         yPrimed += 1136930381;
/*     */       } 
/*     */       
/* 126 */       xPrimed += 501125321;
/*     */     } 
/*     */     
/* 129 */     return value;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\MetaballNoise.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */