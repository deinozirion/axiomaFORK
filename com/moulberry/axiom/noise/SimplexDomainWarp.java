/*     */ package com.moulberry.axiom.noise;
/*     */ 
/*     */ import org.joml.Vector3d;
/*     */ 
/*     */ public class SimplexDomainWarp
/*     */ {
/*     */   public static void SingleDomainWarpOpenSimplex2Gradient(int seed, float amplitudeX, float amplitudeY, float amplitudeZ, float frequency, Vector3d coord) {
/*   8 */     double x = coord.x;
/*   9 */     double y = coord.y;
/*  10 */     double z = coord.z;
/*     */     
/*  12 */     double xz = x + z;
/*  13 */     double s2 = xz * -0.211324865405187D;
/*  14 */     y *= 0.577350269189626D;
/*  15 */     x += s2 - y;
/*  16 */     z += s2 - y;
/*  17 */     y += xz * 0.577350269189626D;
/*     */     
/*  19 */     x *= frequency;
/*  20 */     y *= frequency;
/*  21 */     z *= frequency;
/*     */     
/*  23 */     int i = (int)Math.round(x);
/*  24 */     int j = (int)Math.round(y);
/*  25 */     int k = (int)Math.round(z);
/*  26 */     float x0 = (float)x - i;
/*  27 */     float y0 = (float)y - j;
/*  28 */     float z0 = (float)z - k;
/*     */     
/*  30 */     int xNSign = (int)(-x0 - 1.0F) | 0x1;
/*  31 */     int yNSign = (int)(-y0 - 1.0F) | 0x1;
/*  32 */     int zNSign = (int)(-z0 - 1.0F) | 0x1;
/*     */     
/*  34 */     float ax0 = xNSign * -x0;
/*  35 */     float ay0 = yNSign * -y0;
/*  36 */     float az0 = zNSign * -z0;
/*     */     
/*  38 */     i *= 501125321;
/*  39 */     j *= 1136930381;
/*  40 */     k *= 1720413743;
/*     */ 
/*     */     
/*  43 */     float vz = 0.0F, vy = vz, vx = vy;
/*     */     
/*  45 */     float a = 0.6F - x0 * x0 - y0 * y0 + z0 * z0;
/*  46 */     for (int l = 0;; l++) {
/*     */       
/*  48 */       if (a > 0.0F) {
/*     */         
/*  50 */         float aaaa = a * a * a * a;
/*     */         
/*  52 */         int hash = NoiseHelper.hash(seed, i, j, k);
/*  53 */         int index1 = hash & 0xFC;
/*  54 */         int index2 = hash >> 6 & 0x3FC;
/*  55 */         float xg = NoiseHelper.GRADIENTS_3D[index1];
/*  56 */         float yg = NoiseHelper.GRADIENTS_3D[index1 | 0x1];
/*  57 */         float zg = NoiseHelper.GRADIENTS_3D[index1 | 0x2];
/*  58 */         float value = x0 * xg + y0 * yg + z0 * zg;
/*  59 */         float xgo = NoiseHelper.RAND_VECS_3D[index2];
/*  60 */         float ygo = NoiseHelper.RAND_VECS_3D[index2 | 0x1];
/*  61 */         float zgo = NoiseHelper.RAND_VECS_3D[index2 | 0x2];
/*  62 */         float xo = value * xgo;
/*  63 */         float yo = value * ygo;
/*  64 */         float zo = value * zgo;
/*  65 */         vx += aaaa * xo;
/*  66 */         vy += aaaa * yo;
/*  67 */         vz += aaaa * zo;
/*     */       } 
/*     */       
/*  70 */       float b = a;
/*  71 */       int i1 = i;
/*  72 */       int j1 = j;
/*  73 */       int k1 = k;
/*  74 */       float x1 = x0;
/*  75 */       float y1 = y0;
/*  76 */       float z1 = z0;
/*     */       
/*  78 */       if (ax0 >= ay0 && ax0 >= az0) {
/*     */         
/*  80 */         x1 += xNSign;
/*  81 */         b = b + ax0 + ax0;
/*  82 */         i1 -= xNSign * 501125321;
/*     */       }
/*  84 */       else if (ay0 > ax0 && ay0 >= az0) {
/*     */         
/*  86 */         y1 += yNSign;
/*  87 */         b = b + ay0 + ay0;
/*  88 */         j1 -= yNSign * 1136930381;
/*     */       }
/*     */       else {
/*     */         
/*  92 */         z1 += zNSign;
/*  93 */         b = b + az0 + az0;
/*  94 */         k1 -= zNSign * 1720413743;
/*     */       } 
/*     */       
/*  97 */       if (b > 1.0F) {
/*     */         
/*  99 */         b--;
/* 100 */         float bbbb = b * b * b * b;
/*     */         
/* 102 */         int hash = NoiseHelper.hash(seed, i1, j1, k1);
/* 103 */         int index1 = hash & 0xFC;
/* 104 */         int index2 = hash >> 6 & 0x3FC;
/* 105 */         float xg = NoiseHelper.GRADIENTS_3D[index1];
/* 106 */         float yg = NoiseHelper.GRADIENTS_3D[index1 | 0x1];
/* 107 */         float zg = NoiseHelper.GRADIENTS_3D[index1 | 0x2];
/* 108 */         float value = x1 * xg + y1 * yg + z1 * zg;
/* 109 */         float xgo = NoiseHelper.RAND_VECS_3D[index2];
/* 110 */         float ygo = NoiseHelper.RAND_VECS_3D[index2 | 0x1];
/* 111 */         float zgo = NoiseHelper.RAND_VECS_3D[index2 | 0x2];
/* 112 */         float xo = value * xgo;
/* 113 */         float yo = value * ygo;
/* 114 */         float zo = value * zgo;
/* 115 */         vx += bbbb * xo;
/* 116 */         vy += bbbb * yo;
/* 117 */         vz += bbbb * zo;
/*     */       } 
/*     */       
/* 120 */       if (l == 1)
/*     */         break; 
/* 122 */       ax0 = 0.5F - ax0;
/* 123 */       ay0 = 0.5F - ay0;
/* 124 */       az0 = 0.5F - az0;
/*     */       
/* 126 */       x0 = xNSign * ax0;
/* 127 */       y0 = yNSign * ay0;
/* 128 */       z0 = zNSign * az0;
/*     */       
/* 130 */       a += 0.75F - ax0 - ay0 + az0;
/*     */       
/* 132 */       i += xNSign >> 1 & 0x1DDE90C9;
/* 133 */       j += yNSign >> 1 & 0x43C42E4D;
/* 134 */       k += zNSign >> 1 & 0x668B6E2F;
/*     */       
/* 136 */       xNSign = -xNSign;
/* 137 */       yNSign = -yNSign;
/* 138 */       zNSign = -zNSign;
/*     */       
/* 140 */       seed += 1293373;
/*     */     } 
/*     */     
/* 143 */     coord.x += (vx * amplitudeX);
/* 144 */     coord.y += (vy * amplitudeY);
/* 145 */     coord.z += (vz * amplitudeZ);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\noise\SimplexDomainWarp.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */