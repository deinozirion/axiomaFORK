/*     */ package com.moulberry.axiom.noise;
/*     */ 
/*     */ public class SimplexNoise
/*     */   implements NoiseInterface
/*     */ {
/*     */   private static final float SQRT3 = 1.7320508F;
/*     */   private static final float F2 = 0.3660254F;
/*     */   private static final float G2 = 0.21132487F;
/*     */   private final int seed;
/*     */   
/*     */   public SimplexNoise(long seed) {
/*  12 */     this.seed = Long.hashCode(seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public float evaluate(double x, double y) {
/*  17 */     double s = (x + y) * 0.3660253882408142D;
/*  18 */     x += s;
/*  19 */     y += s;
/*     */     
/*  21 */     double floorX = Math.floor(x);
/*  22 */     double floorY = Math.floor(y);
/*  23 */     int cellX = (int)floorX;
/*  24 */     int cellY = (int)floorY;
/*  25 */     float fracX = (float)(x - floorX);
/*  26 */     float fracY = (float)(y - floorY);
/*     */     
/*  28 */     cellX *= 501125321;
/*  29 */     cellY *= 1136930381;
/*  30 */     int cellXPlusOne = cellX + 501125321;
/*  31 */     int cellYPlusOne = cellY + 1136930381;
/*     */     
/*  33 */     float t = (fracX + fracY) * 0.21132487F;
/*  34 */     float x0 = fracX - t;
/*  35 */     float y0 = fracY - t;
/*     */     
/*  37 */     float a0 = 0.6666667F - x0 * x0 - y0 * y0;
/*  38 */     float value = a0 * a0 * a0 * a0 * NoiseHelper.gradCoord(this.seed, cellX, cellY, x0, y0);
/*     */     
/*  40 */     float a1 = 3.1547005F * t + -0.6666666F + a0;
/*  41 */     float x1 = x0 - 0.57735026F;
/*  42 */     float y1 = y0 - 0.57735026F;
/*  43 */     value += a1 * a1 * a1 * a1 * NoiseHelper.gradCoord(this.seed, cellXPlusOne, cellYPlusOne, x1, y1);
/*     */ 
/*     */     
/*  46 */     float xmyi = fracX - fracY;
/*  47 */     if (t > 0.21132487F) {
/*  48 */       if (fracX + xmyi > 1.0F) {
/*  49 */         float x2 = x0 + -1.3660254F;
/*  50 */         float y2 = y0 + -0.3660254F;
/*  51 */         float a2 = 0.6666667F - x2 * x2 - y2 * y2;
/*  52 */         if (a2 > 0.0F) {
/*  53 */           value += a2 * a2 * a2 * a2 * NoiseHelper.gradCoord(this.seed, cellX + 1002250642, cellY + 1136930381, x2, y2);
/*     */         }
/*     */       } else {
/*  56 */         float x2 = x0 + 0.21132487F;
/*  57 */         float y2 = y0 + -0.7886751F;
/*  58 */         float a2 = 0.6666667F - x2 * x2 - y2 * y2;
/*  59 */         if (a2 > 0.0F) {
/*  60 */           value += a2 * a2 * a2 * a2 * NoiseHelper.gradCoord(this.seed, cellX, cellY + 1136930381, x2, y2);
/*     */         }
/*     */       } 
/*     */       
/*  64 */       if (fracY - xmyi > 1.0F) {
/*  65 */         float x3 = x0 + -0.3660254F;
/*  66 */         float y3 = y0 + -1.3660254F;
/*  67 */         float a3 = 0.6666667F - x3 * x3 - y3 * y3;
/*  68 */         if (a3 > 0.0F) {
/*  69 */           value += a3 * a3 * a3 * a3 * NoiseHelper.gradCoord(this.seed, cellX + 501125321, cellY + -2021106534, x3, y3);
/*     */         }
/*     */       } else {
/*  72 */         float x3 = x0 + -0.7886751F;
/*  73 */         float y3 = y0 + 0.21132487F;
/*  74 */         float a3 = 0.6666667F - x3 * x3 - y3 * y3;
/*  75 */         if (a3 > 0.0F) {
/*  76 */           value += a3 * a3 * a3 * a3 * NoiseHelper.gradCoord(this.seed, cellX + 501125321, cellY, x3, y3);
/*     */         }
/*     */       } 
/*     */     } else {
/*  80 */       if (fracX + xmyi < 0.0F) {
/*  81 */         float x2 = x0 + 0.7886751F;
/*  82 */         float y2 = y0 - 0.21132487F;
/*  83 */         float a2 = 0.6666667F - x2 * x2 - y2 * y2;
/*  84 */         if (a2 > 0.0F) {
/*  85 */           value += a2 * a2 * a2 * a2 * NoiseHelper.gradCoord(this.seed, cellX - 501125321, cellY, x2, y2);
/*     */         }
/*     */       } else {
/*  88 */         float x2 = x0 + -0.7886751F;
/*  89 */         float y2 = y0 + 0.21132487F;
/*  90 */         float a2 = 0.6666667F - x2 * x2 - y2 * y2;
/*  91 */         if (a2 > 0.0F) {
/*  92 */           value += a2 * a2 * a2 * a2 * NoiseHelper.gradCoord(this.seed, cellX + 501125321, cellY, x2, y2);
/*     */         }
/*     */       } 
/*     */       
/*  96 */       if (fracY < xmyi) {
/*  97 */         float x2 = x0 - 0.21132487F;
/*  98 */         float y2 = y0 - -0.7886751F;
/*  99 */         float a2 = 0.6666667F - x2 * x2 - y2 * y2;
/* 100 */         if (a2 > 0.0F) {
/* 101 */           value += a2 * a2 * a2 * a2 * NoiseHelper.gradCoord(this.seed, cellX, cellY - 1136930381, x2, y2);
/*     */         }
/*     */       } else {
/* 104 */         float x2 = x0 + 0.21132487F;
/* 105 */         float y2 = y0 + -0.7886751F;
/* 106 */         float a2 = 0.6666667F - x2 * x2 - y2 * y2;
/* 107 */         if (a2 > 0.0F) {
/* 108 */           value += a2 * a2 * a2 * a2 * NoiseHelper.gradCoord(this.seed, cellX, cellY + 1136930381, x2, y2);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 113 */     return value * 9.120981F + 0.5F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float evaluate(double x, double y, double z) {
/* 118 */     return evaluateStatic(x, y, z, this.seed);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float evaluateStatic(double x, double y, double z, int seed) {
/* 125 */     double xz = x + z;
/* 126 */     double s2 = xz * -0.211324865405187D;
/* 127 */     y *= 0.577350269189626D;
/* 128 */     x += s2 - y;
/* 129 */     z += s2 - y;
/* 130 */     y += xz * 0.577350269189626D;
/*     */     
/* 132 */     double floorX = Math.floor(x);
/* 133 */     double floorY = Math.floor(y);
/* 134 */     double floorZ = Math.floor(z);
/* 135 */     int cellX = (int)floorX;
/* 136 */     int cellY = (int)floorY;
/* 137 */     int cellZ = (int)floorZ;
/* 138 */     float fracX = (float)(x - floorX);
/* 139 */     float fracY = (float)(y - floorY);
/* 140 */     float fracZ = (float)(z - floorZ);
/*     */     
/* 142 */     cellX *= 501125321;
/* 143 */     cellY *= 1136930381;
/* 144 */     cellZ *= 1720413743;
/* 145 */     int seed2 = seed + 1293373;
/*     */     
/* 147 */     int xNMask = (int)(-0.5F - fracX);
/* 148 */     int yNMask = (int)(-0.5F - fracY);
/* 149 */     int zNMask = (int)(-0.5F - fracZ);
/*     */     
/* 151 */     float x0 = fracX + xNMask;
/* 152 */     float y0 = fracY + yNMask;
/* 153 */     float z0 = fracZ + zNMask;
/* 154 */     float a0 = 0.75F - x0 * x0 - y0 * y0 - z0 * z0;
/* 155 */     float value = a0 * a0 * a0 * a0 * NoiseHelper.gradCoord(seed, cellX + (xNMask & 0x1DDE90C9), cellY + (yNMask & 0x43C42E4D), cellZ + (zNMask & 0x668B6E2F), x0, y0, z0);
/*     */     
/* 157 */     float x1 = fracX - 0.5F;
/* 158 */     float y1 = fracY - 0.5F;
/* 159 */     float z1 = fracZ - 0.5F;
/* 160 */     float a1 = 0.75F - x1 * x1 - y1 * y1 - z1 * z1;
/* 161 */     value += a1 * a1 * a1 * a1 * NoiseHelper.gradCoord(seed2, cellX + 501125321, cellY + 1136930381, cellZ + 1720413743, x1, y1, z1);
/*     */     
/* 163 */     float xAFlipMask0 = ((xNMask | 0x1) << 1) * x1;
/* 164 */     float yAFlipMask0 = ((yNMask | 0x1) << 1) * y1;
/* 165 */     float zAFlipMask0 = ((zNMask | 0x1) << 1) * z1;
/* 166 */     float xAFlipMask1 = (-2 - (xNMask << 2)) * x1 - 1.0F;
/* 167 */     float yAFlipMask1 = (-2 - (yNMask << 2)) * y1 - 1.0F;
/* 168 */     float zAFlipMask1 = (-2 - (zNMask << 2)) * z1 - 1.0F;
/*     */     
/* 170 */     boolean skip5 = false;
/* 171 */     float a2 = xAFlipMask0 + a0;
/* 172 */     if (a2 > 0.0F) {
/* 173 */       float x2 = x0 - (xNMask | 0x1);
/* 174 */       float y2 = y0;
/* 175 */       float z2 = z0;
/* 176 */       value += a2 * a2 * a2 * a2 * NoiseHelper.gradCoord(seed, cellX + ((xNMask ^ 0xFFFFFFFF) & 0x1DDE90C9), cellY + (yNMask & 0x43C42E4D), cellZ + (zNMask & 0x668B6E2F), x2, y2, z2);
/*     */     } else {
/* 178 */       float a3 = yAFlipMask0 + zAFlipMask0 + a0;
/* 179 */       if (a3 > 0.0F) {
/* 180 */         float x3 = x0;
/* 181 */         float y3 = y0 - (yNMask | 0x1);
/* 182 */         float z3 = z0 - (zNMask | 0x1);
/* 183 */         value += a3 * a3 * a3 * a3 * NoiseHelper.gradCoord(seed, cellX + (xNMask & 0x1DDE90C9), cellY + ((yNMask ^ 0xFFFFFFFF) & 0x43C42E4D), cellZ + ((zNMask ^ 0xFFFFFFFF) & 0x668B6E2F), x3, y3, z3);
/*     */       } 
/*     */       
/* 186 */       float a4 = xAFlipMask1 + a1;
/* 187 */       if (a4 > 0.0F) {
/* 188 */         float x4 = (xNMask | 0x1) + x1;
/* 189 */         float y4 = y1;
/* 190 */         float z4 = z1;
/* 191 */         value += a4 * a4 * a4 * a4 * NoiseHelper.gradCoord(seed2, cellX + (xNMask & 0x3BBD2192), cellY + 1136930381, cellZ + 1720413743, x4, y4, z4);
/* 192 */         skip5 = true;
/*     */       } 
/*     */     } 
/*     */     
/* 196 */     boolean skip9 = false;
/* 197 */     float a6 = yAFlipMask0 + a0;
/* 198 */     if (a6 > 0.0F) {
/* 199 */       float x6 = x0;
/* 200 */       float y6 = y0 - (yNMask | 0x1);
/* 201 */       float z6 = z0;
/* 202 */       value += a6 * a6 * a6 * a6 * NoiseHelper.gradCoord(seed, cellX + (xNMask & 0x1DDE90C9), cellY + ((yNMask ^ 0xFFFFFFFF) & 0x43C42E4D), cellZ + (zNMask & 0x668B6E2F), x6, y6, z6);
/*     */     } else {
/* 204 */       float a7 = xAFlipMask0 + zAFlipMask0 + a0;
/* 205 */       if (a7 > 0.0F) {
/* 206 */         float x7 = x0 - (xNMask | 0x1);
/* 207 */         float y7 = y0;
/* 208 */         float z7 = z0 - (zNMask | 0x1);
/* 209 */         value += a7 * a7 * a7 * a7 * NoiseHelper.gradCoord(seed, cellX + ((xNMask ^ 0xFFFFFFFF) & 0x1DDE90C9), cellY + (yNMask & 0x43C42E4D), cellZ + ((zNMask ^ 0xFFFFFFFF) & 0x668B6E2F), x7, y7, z7);
/*     */       } 
/*     */       
/* 212 */       float a8 = yAFlipMask1 + a1;
/* 213 */       if (a8 > 0.0F) {
/* 214 */         float x8 = x1;
/* 215 */         float y8 = (yNMask | 0x1) + y1;
/* 216 */         float z8 = z1;
/* 217 */         value += a8 * a8 * a8 * a8 * NoiseHelper.gradCoord(seed2, cellX + 501125321, cellY + (yNMask & 0x87885C9A), cellZ + 1720413743, x8, y8, z8);
/* 218 */         skip9 = true;
/*     */       } 
/*     */     } 
/*     */     
/* 222 */     boolean skipD = false;
/* 223 */     float aA = zAFlipMask0 + a0;
/* 224 */     if (aA > 0.0F) {
/* 225 */       float xA = x0;
/* 226 */       float yA = y0;
/* 227 */       float zA = z0 - (zNMask | 0x1);
/* 228 */       value += aA * aA * aA * aA * NoiseHelper.gradCoord(seed, cellX + (xNMask & 0x1DDE90C9), cellY + (yNMask & 0x43C42E4D), cellZ + ((zNMask ^ 0xFFFFFFFF) & 0x668B6E2F), xA, yA, zA);
/*     */     } else {
/* 230 */       float aB = xAFlipMask0 + yAFlipMask0 + a0;
/* 231 */       if (aB > 0.0F) {
/* 232 */         float xB = x0 - (xNMask | 0x1);
/* 233 */         float yB = y0 - (yNMask | 0x1);
/* 234 */         float zB = z0;
/* 235 */         value += aB * aB * aB * aB * NoiseHelper.gradCoord(seed, cellX + ((xNMask ^ 0xFFFFFFFF) & 0x1DDE90C9), cellY + ((yNMask ^ 0xFFFFFFFF) & 0x43C42E4D), cellZ + (zNMask & 0x668B6E2F), xB, yB, zB);
/*     */       } 
/*     */       
/* 238 */       float aC = zAFlipMask1 + a1;
/* 239 */       if (aC > 0.0F) {
/* 240 */         float xC = x1;
/* 241 */         float yC = y1;
/* 242 */         float zC = (zNMask | 0x1) + z1;
/* 243 */         value += aC * aC * aC * aC * NoiseHelper.gradCoord(seed2, cellX + 501125321, cellY + 1136930381, cellZ + (zNMask & 0xCD16DC5E), xC, yC, zC);
/* 244 */         skipD = true;
/*     */       } 
/*     */     } 
/*     */     
/* 248 */     if (!skip5) {
/* 249 */       float a5 = yAFlipMask1 + zAFlipMask1 + a1;
/* 250 */       if (a5 > 0.0F) {
/* 251 */         float x5 = x1;
/* 252 */         float y5 = (yNMask | 0x1) + y1;
/* 253 */         float z5 = (zNMask | 0x1) + z1;
/* 254 */         value += a5 * a5 * a5 * a5 * NoiseHelper.gradCoord(seed2, cellX + 501125321, cellY + (yNMask & 0x87885C9A), cellZ + (zNMask & 0xCD16DC5E), x5, y5, z5);
/*     */       } 
/*     */     } 
/*     */     
/* 258 */     if (!skip9) {
/* 259 */       float a9 = xAFlipMask1 + zAFlipMask1 + a1;
/* 260 */       if (a9 > 0.0F) {
/* 261 */         float x9 = (xNMask | 0x1) + x1;
/* 262 */         float y9 = y1;
/* 263 */         float z9 = (zNMask | 0x1) + z1;
/* 264 */         value += a9 * a9 * a9 * a9 * NoiseHelper.gradCoord(seed2, cellX + (xNMask & 0x3BBD2192), cellY + 1136930381, cellZ + (zNMask & 0xCD16DC5E), x9, y9, z9);
/*     */       } 
/*     */     } 
/*     */     
/* 268 */     if (!skipD) {
/* 269 */       float aD = xAFlipMask1 + yAFlipMask1 + a1;
/* 270 */       if (aD > 0.0F) {
/* 271 */         float xD = (xNMask | 0x1) + x1;
/* 272 */         float yD = (yNMask | 0x1) + y1;
/* 273 */         float zD = z1;
/* 274 */         value += aD * aD * aD * aD * NoiseHelper.gradCoord(seed2, cellX + (xNMask & 0x3BBD2192), cellY + (yNMask & 0x87885C9A), cellZ + 1720413743, xD, yD, zD);
/*     */       } 
/*     */     } 
/*     */     
/* 278 */     return value * 4.523013F + 0.5F;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\SimplexNoise.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */