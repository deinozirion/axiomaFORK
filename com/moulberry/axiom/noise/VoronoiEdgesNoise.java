/*     */ package com.moulberry.axiom.noise;
/*     */ 
/*     */ public class VoronoiEdgesNoise
/*     */   implements NoiseInterface {
/*     */   private final int seed;
/*     */   private final float jitter;
/*     */   
/*     */   public VoronoiEdgesNoise(long seed, float jitter) {
/*   9 */     this.seed = Long.hashCode(seed);
/*  10 */     this.jitter = jitter;
/*     */   }
/*     */   
/*     */   public float evaluate(double x, double y) {
/*  14 */     double floorX = Math.floor(x);
/*  15 */     double floorY = Math.floor(y);
/*  16 */     int cellX = (int)floorX;
/*  17 */     int cellY = (int)floorY;
/*  18 */     float fracX = (float)(x - floorX);
/*  19 */     float fracY = (float)(y - floorY);
/*     */     
/*  21 */     float closestSq = Float.MAX_VALUE;
/*  22 */     int closestCellOffsetX = 0;
/*  23 */     int closestCellOffsetY = 0;
/*  24 */     float closestOffsetX = 0.0F;
/*  25 */     float closestOffsetY = 0.0F;
/*     */     
/*  27 */     int xPrimed = (cellX - 1) * 501125321;
/*  28 */     int yPrimedBase = (cellY - 1) * 1136930381;
/*     */     
/*  30 */     for (int xo = -1; xo <= 1; xo++) {
/*  31 */       int yPrimed = yPrimedBase;
/*     */       
/*  33 */       for (int yo = -1; yo <= 1; yo++) {
/*  34 */         int hash = NoiseHelper.hash(this.seed, xPrimed, yPrimed);
/*  35 */         int idx = hash & 0x1FE;
/*     */         
/*  37 */         double rx = NoiseHelper.RAND_VECS_2D[idx];
/*  38 */         double ry = NoiseHelper.RAND_VECS_2D[idx | 0x1];
/*     */         
/*  40 */         rx += 0.3141592653589793D * xPrimed;
/*  41 */         ry += 0.2718281828459045D * yPrimed;
/*  42 */         rx -= Math.floor(rx);
/*  43 */         ry -= Math.floor(ry);
/*     */         
/*  45 */         rx = (rx - 0.5D) * this.jitter + 0.5D;
/*  46 */         ry = (ry - 0.5D) * this.jitter + 0.5D;
/*     */         
/*  48 */         float offsetX = xo + (float)rx - fracX;
/*  49 */         float offsetY = yo + (float)ry - fracY;
/*     */         
/*  51 */         float distanceSq = offsetX * offsetX + offsetY * offsetY;
/*  52 */         if (distanceSq < closestSq) {
/*  53 */           closestSq = distanceSq;
/*  54 */           closestCellOffsetX = xo;
/*  55 */           closestCellOffsetY = yo;
/*  56 */           closestOffsetX = offsetX;
/*  57 */           closestOffsetY = offsetY;
/*     */         } 
/*     */         
/*  60 */         yPrimed += 1136930381;
/*     */       } 
/*     */       
/*  63 */       xPrimed += 501125321;
/*     */     } 
/*     */     
/*  66 */     xPrimed = (cellX + closestCellOffsetX - 2) * 501125321;
/*  67 */     yPrimedBase = (cellY + closestCellOffsetY - 2) * 1136930381;
/*     */     
/*  69 */     float result = Float.MAX_VALUE;
/*     */     
/*  71 */     for (int i = -2; i <= 2; i++) {
/*  72 */       int yPrimed = yPrimedBase;
/*     */       
/*  74 */       for (int yo = -2; yo <= 2; yo++) {
/*  75 */         int hash = NoiseHelper.hash(this.seed, xPrimed, yPrimed);
/*  76 */         int idx = hash & 0x1FE;
/*     */         
/*  78 */         double rx = NoiseHelper.RAND_VECS_2D[idx];
/*  79 */         double ry = NoiseHelper.RAND_VECS_2D[idx | 0x1];
/*     */         
/*  81 */         rx += 0.3141592653589793D * xPrimed;
/*  82 */         ry += 0.2718281828459045D * yPrimed;
/*  83 */         rx -= Math.floor(rx);
/*  84 */         ry -= Math.floor(ry);
/*     */         
/*  86 */         rx = (rx - 0.5D) * this.jitter + 0.5D;
/*  87 */         ry = (ry - 0.5D) * this.jitter + 0.5D;
/*     */         
/*  89 */         float offsetX = (closestCellOffsetX + i) + (float)rx - fracX;
/*  90 */         float offsetY = (closestCellOffsetY + yo) + (float)ry - fracY;
/*     */         
/*  92 */         float dirDiffX = offsetX - closestOffsetX;
/*  93 */         float dirDiffY = offsetY - closestOffsetY;
/*  94 */         float directionScalar = 1.0F / (float)Math.sqrt((dirDiffX * dirDiffX + dirDiffY * dirDiffY));
/*     */         
/*  96 */         float xd = 0.5F * (closestOffsetX + offsetX) * dirDiffX * directionScalar;
/*  97 */         float zd = 0.5F * (closestOffsetY + offsetY) * dirDiffY * directionScalar;
/*     */         
/*  99 */         float d = xd + zd;
/* 100 */         if (d < result) {
/* 101 */           result = d;
/*     */         }
/*     */         
/* 104 */         yPrimed += 1136930381;
/*     */       } 
/*     */       
/* 107 */       xPrimed += 501125321;
/*     */     } 
/*     */     
/* 110 */     return Math.max(0.0F, Math.min(1.0F, result));
/*     */   }
/*     */   
/*     */   public float evaluate(double x, double y, double z) {
/* 114 */     return evaluateStatic(x, y, z, this.seed, this.jitter);
/*     */   }
/*     */   
/*     */   public static float evaluateStatic(double x, double y, double z, int seed, float jitter) {
/* 118 */     double floorX = Math.floor(x);
/* 119 */     double floorY = Math.floor(y);
/* 120 */     double floorZ = Math.floor(z);
/* 121 */     int cellX = (int)floorX;
/* 122 */     int cellY = (int)floorY;
/* 123 */     int cellZ = (int)floorZ;
/* 124 */     float fracX = (float)(x - floorX);
/* 125 */     float fracY = (float)(y - floorY);
/* 126 */     float fracZ = (float)(z - floorZ);
/*     */     
/* 128 */     float closestSq = Float.MAX_VALUE;
/* 129 */     int closestCellOffsetX = 0;
/* 130 */     int closestCellOffsetY = 0;
/* 131 */     int closestCellOffsetZ = 0;
/* 132 */     float closestOffsetX = 0.0F;
/* 133 */     float closestOffsetY = 0.0F;
/* 134 */     float closestOffsetZ = 0.0F;
/*     */     
/* 136 */     int xPrimed = (cellX - 1) * 501125321;
/* 137 */     int yPrimedBase = (cellY - 1) * 1136930381;
/* 138 */     int zPrimedBase = (cellZ - 1) * 1720413743;
/*     */     
/* 140 */     for (int xo = -1; xo <= 1; xo++) {
/* 141 */       int yPrimed = yPrimedBase;
/*     */       
/* 143 */       for (int yo = -1; yo <= 1; yo++) {
/* 144 */         int zPrimed = zPrimedBase;
/*     */         
/* 146 */         for (int zo = -1; zo <= 1; zo++) {
/* 147 */           int hash = NoiseHelper.hash(seed, xPrimed, yPrimed, zPrimed);
/* 148 */           int idx = hash & 0x3FC;
/*     */           
/* 150 */           double rx = NoiseHelper.RAND_VECS_3D[idx];
/* 151 */           double ry = NoiseHelper.RAND_VECS_3D[idx | 0x1];
/* 152 */           double rz = NoiseHelper.RAND_VECS_3D[idx | 0x2];
/*     */           
/* 154 */           rx += 0.3141592653589793D * xPrimed;
/* 155 */           ry += 0.2718281828459045D * yPrimed;
/* 156 */           rz += 0.4142135623730951D * zPrimed;
/* 157 */           rx -= Math.floor(rx);
/* 158 */           ry -= Math.floor(ry);
/* 159 */           rz -= Math.floor(rz);
/*     */           
/* 161 */           rx = (rx - 0.5D) * jitter + 0.5D;
/* 162 */           ry = (ry - 0.5D) * jitter + 0.5D;
/* 163 */           rz = (rz - 0.5D) * jitter + 0.5D;
/*     */           
/* 165 */           float offsetX = xo + (float)rx - fracX;
/* 166 */           float offsetY = yo + (float)ry - fracY;
/* 167 */           float offsetZ = zo + (float)rz - fracZ;
/*     */           
/* 169 */           float distanceSq = offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ;
/* 170 */           if (distanceSq < closestSq) {
/* 171 */             closestSq = distanceSq;
/* 172 */             closestCellOffsetX = xo;
/* 173 */             closestCellOffsetY = yo;
/* 174 */             closestCellOffsetZ = zo;
/* 175 */             closestOffsetX = offsetX;
/* 176 */             closestOffsetY = offsetY;
/* 177 */             closestOffsetZ = offsetZ;
/*     */           } 
/*     */           
/* 180 */           zPrimed += 1720413743;
/*     */         } 
/*     */         
/* 183 */         yPrimed += 1136930381;
/*     */       } 
/*     */       
/* 186 */       xPrimed += 501125321;
/*     */     } 
/*     */     
/* 189 */     xPrimed = (cellX + closestCellOffsetX - 2) * 501125321;
/* 190 */     yPrimedBase = (cellY + closestCellOffsetY - 2) * 1136930381;
/* 191 */     zPrimedBase = (cellZ + closestCellOffsetZ - 2) * 1720413743;
/*     */     
/* 193 */     float result = Float.MAX_VALUE;
/*     */     
/* 195 */     for (int i = -2; i <= 2; i++) {
/* 196 */       int yPrimed = yPrimedBase;
/*     */       
/* 198 */       for (int yo = -2; yo <= 2; yo++) {
/* 199 */         int zPrimed = zPrimedBase;
/*     */         
/* 201 */         for (int zo = -2; zo <= 2; zo++) {
/* 202 */           int hash = NoiseHelper.hash(seed, xPrimed, yPrimed, zPrimed);
/* 203 */           int idx = hash & 0x3FC;
/*     */           
/* 205 */           double rx = NoiseHelper.RAND_VECS_3D[idx];
/* 206 */           double ry = NoiseHelper.RAND_VECS_3D[idx | 0x1];
/* 207 */           double rz = NoiseHelper.RAND_VECS_3D[idx | 0x2];
/*     */           
/* 209 */           rx += 0.3141592653589793D * xPrimed;
/* 210 */           ry += 0.2718281828459045D * yPrimed;
/* 211 */           rz += 0.4142135623730951D * zPrimed;
/* 212 */           rx -= Math.floor(rx);
/* 213 */           ry -= Math.floor(ry);
/* 214 */           rz -= Math.floor(rz);
/*     */           
/* 216 */           rx = (rx - 0.5D) * jitter + 0.5D;
/* 217 */           ry = (ry - 0.5D) * jitter + 0.5D;
/* 218 */           rz = (rz - 0.5D) * jitter + 0.5D;
/*     */           
/* 220 */           float offsetX = (closestCellOffsetX + i) + (float)rx - fracX;
/* 221 */           float offsetY = (closestCellOffsetY + yo) + (float)ry - fracY;
/* 222 */           float offsetZ = (closestCellOffsetZ + zo) + (float)rz - fracZ;
/*     */           
/* 224 */           float dirDiffX = offsetX - closestOffsetX;
/* 225 */           float dirDiffY = offsetY - closestOffsetY;
/* 226 */           float dirDiffZ = offsetZ - closestOffsetZ;
/* 227 */           float directionScalar = 1.0F / (float)Math.sqrt((dirDiffX * dirDiffX + dirDiffY * dirDiffY + dirDiffZ * dirDiffZ));
/*     */           
/* 229 */           float xd = 0.5F * (closestOffsetX + offsetX) * dirDiffX * directionScalar;
/* 230 */           float yd = 0.5F * (closestOffsetY + offsetY) * dirDiffY * directionScalar;
/* 231 */           float zd = 0.5F * (closestOffsetZ + offsetZ) * dirDiffZ * directionScalar;
/*     */           
/* 233 */           float d = xd + yd + zd;
/* 234 */           if (d < result) {
/* 235 */             result = d;
/*     */           }
/*     */           
/* 238 */           zPrimed += 1720413743;
/*     */         } 
/*     */         
/* 241 */         yPrimed += 1136930381;
/*     */       } 
/*     */       
/* 244 */       xPrimed += 501125321;
/*     */     } 
/*     */     
/* 247 */     return Math.max(0.0F, Math.min(1.0F, result));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\VoronoiEdgesNoise.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */