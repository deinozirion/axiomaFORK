/*     */ package com.jhlabs.math;
/*     */ 
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Noise
/*     */   implements Function1D, Function2D, Function3D
/*     */ {
/*  26 */   private static Random randomGenerator = new Random(); private static final int B = 256;
/*     */   
/*     */   public float evaluate(float x) {
/*  29 */     return noise1(x);
/*     */   }
/*     */   private static final int BM = 255; private static final int N = 4096;
/*     */   public float evaluate(float x, float y) {
/*  33 */     return noise2(x, y);
/*     */   }
/*     */   
/*     */   public float evaluate(float x, float y, float z) {
/*  37 */     return noise3(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float turbulence2(float x, float y, float octaves) {
/*  48 */     float t = 0.0F;
/*     */     float f;
/*  50 */     for (f = 1.0F; f <= octaves; f *= 2.0F)
/*  51 */       t += Math.abs(noise2(f * x, f * y)) / f; 
/*  52 */     return t;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float turbulence3(float x, float y, float z, float octaves) {
/*  63 */     float t = 0.0F;
/*     */     float f;
/*  65 */     for (f = 1.0F; f <= octaves; f *= 2.0F)
/*  66 */       t += Math.abs(noise3(f * x, f * y, f * z)) / f; 
/*  67 */     return t;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  74 */   static int[] p = new int[514];
/*  75 */   static float[][] g3 = new float[514][3];
/*  76 */   static float[][] g2 = new float[514][2];
/*  77 */   static float[] g1 = new float[514];
/*     */   static boolean start = true;
/*     */   
/*     */   private static float sCurve(float t) {
/*  81 */     return t * t * (3.0F - 2.0F * t);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float noise1(float x) {
/*  93 */     if (start) {
/*  94 */       start = false;
/*  95 */       init();
/*     */     } 
/*     */     
/*  98 */     float t = x + 4096.0F;
/*  99 */     int bx0 = (int)t & 0xFF;
/* 100 */     int bx1 = bx0 + 1 & 0xFF;
/* 101 */     float rx0 = t - (int)t;
/* 102 */     float rx1 = rx0 - 1.0F;
/*     */     
/* 104 */     float sx = sCurve(rx0);
/*     */     
/* 106 */     float u = rx0 * g1[p[bx0]];
/* 107 */     float v = rx1 * g1[p[bx1]];
/* 108 */     return 2.3F * lerp(sx, u, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float noise2(float x, float y) {
/* 122 */     if (start) {
/* 123 */       start = false;
/* 124 */       init();
/*     */     } 
/*     */     
/* 127 */     float t = x + 4096.0F;
/* 128 */     int bx0 = (int)t & 0xFF;
/* 129 */     int bx1 = bx0 + 1 & 0xFF;
/* 130 */     float rx0 = t - (int)t;
/* 131 */     float rx1 = rx0 - 1.0F;
/*     */     
/* 133 */     t = y + 4096.0F;
/* 134 */     int by0 = (int)t & 0xFF;
/* 135 */     int by1 = by0 + 1 & 0xFF;
/* 136 */     float ry0 = t - (int)t;
/* 137 */     float ry1 = ry0 - 1.0F;
/*     */     
/* 139 */     int i = p[bx0];
/* 140 */     int j = p[bx1];
/*     */     
/* 142 */     int b00 = p[i + by0];
/* 143 */     int b10 = p[j + by0];
/* 144 */     int b01 = p[i + by1];
/* 145 */     int b11 = p[j + by1];
/*     */     
/* 147 */     float sx = sCurve(rx0);
/* 148 */     float sy = sCurve(ry0);
/*     */     
/* 150 */     float q[] = g2[b00], u = rx0 * q[0] + ry0 * q[1];
/* 151 */     q = g2[b10]; float v = rx1 * q[0] + ry0 * q[1];
/* 152 */     float a = lerp(sx, u, v);
/*     */     
/* 154 */     q = g2[b01]; u = rx0 * q[0] + ry1 * q[1];
/* 155 */     q = g2[b11]; v = rx1 * q[0] + ry1 * q[1];
/* 156 */     float b = lerp(sx, u, v);
/*     */     
/* 158 */     return 1.5F * lerp(sy, a, b);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float noise3(float x, float y, float z) {
/* 173 */     if (start) {
/* 174 */       start = false;
/* 175 */       init();
/*     */     } 
/*     */     
/* 178 */     float t = x + 4096.0F;
/* 179 */     int bx0 = (int)t & 0xFF;
/* 180 */     int bx1 = bx0 + 1 & 0xFF;
/* 181 */     float rx0 = t - (int)t;
/* 182 */     float rx1 = rx0 - 1.0F;
/*     */     
/* 184 */     t = y + 4096.0F;
/* 185 */     int by0 = (int)t & 0xFF;
/* 186 */     int by1 = by0 + 1 & 0xFF;
/* 187 */     float ry0 = t - (int)t;
/* 188 */     float ry1 = ry0 - 1.0F;
/*     */     
/* 190 */     t = z + 4096.0F;
/* 191 */     int bz0 = (int)t & 0xFF;
/* 192 */     int bz1 = bz0 + 1 & 0xFF;
/* 193 */     float rz0 = t - (int)t;
/* 194 */     float rz1 = rz0 - 1.0F;
/*     */     
/* 196 */     int i = p[bx0];
/* 197 */     int j = p[bx1];
/*     */     
/* 199 */     int b00 = p[i + by0];
/* 200 */     int b10 = p[j + by0];
/* 201 */     int b01 = p[i + by1];
/* 202 */     int b11 = p[j + by1];
/*     */     
/* 204 */     t = sCurve(rx0);
/* 205 */     float sy = sCurve(ry0);
/* 206 */     float sz = sCurve(rz0);
/*     */     
/* 208 */     float q[] = g3[b00 + bz0], u = rx0 * q[0] + ry0 * q[1] + rz0 * q[2];
/* 209 */     q = g3[b10 + bz0]; float v = rx1 * q[0] + ry0 * q[1] + rz0 * q[2];
/* 210 */     float a = lerp(t, u, v);
/*     */     
/* 212 */     q = g3[b01 + bz0]; u = rx0 * q[0] + ry1 * q[1] + rz0 * q[2];
/* 213 */     q = g3[b11 + bz0]; v = rx1 * q[0] + ry1 * q[1] + rz0 * q[2];
/* 214 */     float b = lerp(t, u, v);
/*     */     
/* 216 */     float c = lerp(sy, a, b);
/*     */     
/* 218 */     q = g3[b00 + bz1]; u = rx0 * q[0] + ry0 * q[1] + rz1 * q[2];
/* 219 */     q = g3[b10 + bz1]; v = rx1 * q[0] + ry0 * q[1] + rz1 * q[2];
/* 220 */     a = lerp(t, u, v);
/*     */     
/* 222 */     q = g3[b01 + bz1]; u = rx0 * q[0] + ry1 * q[1] + rz1 * q[2];
/* 223 */     q = g3[b11 + bz1]; v = rx1 * q[0] + ry1 * q[1] + rz1 * q[2];
/* 224 */     b = lerp(t, u, v);
/*     */     
/* 226 */     float d = lerp(sy, a, b);
/*     */     
/* 228 */     return 1.5F * lerp(sz, c, d);
/*     */   }
/*     */   
/*     */   public static float lerp(float t, float a, float b) {
/* 232 */     return a + t * (b - a);
/*     */   }
/*     */   
/*     */   private static void normalize2(float[] v) {
/* 236 */     float s = (float)Math.sqrt((v[0] * v[0] + v[1] * v[1]));
/* 237 */     v[0] = v[0] / s;
/* 238 */     v[1] = v[1] / s;
/*     */   }
/*     */   
/*     */   static void normalize3(float[] v) {
/* 242 */     float s = (float)Math.sqrt((v[0] * v[0] + v[1] * v[1] + v[2] * v[2]));
/* 243 */     v[0] = v[0] / s;
/* 244 */     v[1] = v[1] / s;
/* 245 */     v[2] = v[2] / s;
/*     */   }
/*     */   
/*     */   private static int random() {
/* 249 */     return randomGenerator.nextInt() & Integer.MAX_VALUE;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void init() {
/*     */     int i;
/* 255 */     for (i = 0; i < 256; i++) {
/* 256 */       p[i] = i;
/*     */       
/* 258 */       g1[i] = (random() % 512 - 256) / 256.0F;
/*     */       int j;
/* 260 */       for (j = 0; j < 2; j++)
/* 261 */         g2[i][j] = (random() % 512 - 256) / 256.0F; 
/* 262 */       normalize2(g2[i]);
/*     */       
/* 264 */       for (j = 0; j < 3; j++)
/* 265 */         g3[i][j] = (random() % 512 - 256) / 256.0F; 
/* 266 */       normalize3(g3[i]);
/*     */     } 
/*     */     
/* 269 */     for (i = 255; i >= 0; i--) {
/* 270 */       int k = p[i]; int j;
/* 271 */       p[i] = p[j = random() % 256];
/* 272 */       p[j] = k;
/*     */     } 
/*     */     
/* 275 */     for (i = 0; i < 258; i++) {
/* 276 */       p[256 + i] = p[i];
/* 277 */       g1[256 + i] = g1[i]; int j;
/* 278 */       for (j = 0; j < 2; j++)
/* 279 */         g2[256 + i][j] = g2[i][j]; 
/* 280 */       for (j = 0; j < 3; j++) {
/* 281 */         g3[256 + i][j] = g3[i][j];
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float[] findRange(Function1D f, float[] minmax) {
/* 291 */     if (minmax == null)
/* 292 */       minmax = new float[2]; 
/* 293 */     float min = 0.0F, max = 0.0F;
/*     */     float x;
/* 295 */     for (x = -100.0F; x < 100.0F; x = (float)(x + 1.27139D)) {
/* 296 */       float n = f.evaluate(x);
/* 297 */       min = Math.min(min, n);
/* 298 */       max = Math.max(max, n);
/*     */     } 
/* 300 */     minmax[0] = min;
/* 301 */     minmax[1] = max;
/* 302 */     return minmax;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float[] findRange(Function2D f, float[] minmax) {
/* 311 */     if (minmax == null)
/* 312 */       minmax = new float[2]; 
/* 313 */     float min = 0.0F, max = 0.0F;
/*     */     float y;
/* 315 */     for (y = -100.0F; y < 100.0F; y = (float)(y + 10.35173D)) {
/* 316 */       float x; for (x = -100.0F; x < 100.0F; x = (float)(x + 10.77139D)) {
/* 317 */         float n = f.evaluate(x, y);
/* 318 */         min = Math.min(min, n);
/* 319 */         max = Math.max(max, n);
/*     */       } 
/*     */     } 
/* 322 */     minmax[0] = min;
/* 323 */     minmax[1] = max;
/* 324 */     return minmax;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\Noise.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */