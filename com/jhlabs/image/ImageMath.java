/*     */ package com.jhlabs.image;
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
/*     */ public class ImageMath
/*     */ {
/*     */   public static final float PI = 3.1415927F;
/*     */   public static final float HALF_PI = 1.5707964F;
/*     */   public static final float QUARTER_PI = 0.7853982F;
/*     */   public static final float TWO_PI = 6.2831855F;
/*     */   private static final float m00 = -0.5F;
/*     */   private static final float m01 = 1.5F;
/*     */   private static final float m02 = -1.5F;
/*     */   private static final float m03 = 0.5F;
/*     */   private static final float m10 = 1.0F;
/*     */   private static final float m11 = -2.5F;
/*     */   private static final float m12 = 2.0F;
/*     */   private static final float m13 = -0.5F;
/*     */   private static final float m20 = -0.5F;
/*     */   private static final float m21 = 0.0F;
/*     */   private static final float m22 = 0.5F;
/*     */   private static final float m23 = 0.0F;
/*     */   private static final float m30 = 0.0F;
/*     */   private static final float m31 = 1.0F;
/*     */   private static final float m32 = 0.0F;
/*     */   private static final float m33 = 0.0F;
/*     */   
/*     */   public static float bias(float a, float b) {
/*  38 */     return a / ((1.0F / b - 2.0F) * (1.0F - a) + 1.0F);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float gain(float a, float b) {
/*  60 */     float c = (1.0F / b - 2.0F) * (1.0F - 2.0F * a);
/*  61 */     if (a < 0.5D) {
/*  62 */       return a / (c + 1.0F);
/*     */     }
/*  64 */     return (c - a) / (c - 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float step(float a, float x) {
/*  74 */     return (x < a) ? 0.0F : 1.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float pulse(float a, float b, float x) {
/*  85 */     return (x < a || x >= b) ? 0.0F : 1.0F;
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
/*     */   public static float smoothPulse(float a1, float a2, float b1, float b2, float x) {
/*  98 */     if (x < a1 || x >= b2)
/*  99 */       return 0.0F; 
/* 100 */     if (x >= a2) {
/* 101 */       if (x < b1)
/* 102 */         return 1.0F; 
/* 103 */       x = (x - b1) / (b2 - b1);
/* 104 */       return 1.0F - x * x * (3.0F - 2.0F * x);
/*     */     } 
/* 106 */     x = (x - a1) / (a2 - a1);
/* 107 */     return x * x * (3.0F - 2.0F * x);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float smoothStep(float a, float b, float x) {
/* 118 */     if (x < a)
/* 119 */       return 0.0F; 
/* 120 */     if (x >= b)
/* 121 */       return 1.0F; 
/* 122 */     x = (x - a) / (b - a);
/* 123 */     return x * x * (3.0F - 2.0F * x);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float circleUp(float x) {
/* 132 */     x = 1.0F - x;
/* 133 */     return (float)Math.sqrt((1.0F - x * x));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float circleDown(float x) {
/* 142 */     return 1.0F - (float)Math.sqrt((1.0F - x * x));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float clamp(float x, float a, float b) {
/* 153 */     return (x < a) ? a : ((x > b) ? b : x);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int clamp(int x, int a, int b) {
/* 164 */     return (x < a) ? a : ((x > b) ? b : x);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double mod(double a, double b) {
/* 174 */     int n = (int)(a / b);
/*     */     
/* 176 */     a -= n * b;
/* 177 */     if (a < 0.0D)
/* 178 */       return a + b; 
/* 179 */     return a;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float mod(float a, float b) {
/* 189 */     int n = (int)(a / b);
/*     */     
/* 191 */     a -= n * b;
/* 192 */     if (a < 0.0F)
/* 193 */       return a + b; 
/* 194 */     return a;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int mod(int a, int b) {
/* 204 */     int n = a / b;
/*     */     
/* 206 */     a -= n * b;
/* 207 */     if (a < 0)
/* 208 */       return a + b; 
/* 209 */     return a;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float triangle(float x) {
/* 218 */     float r = mod(x, 1.0F);
/* 219 */     return 2.0F * ((r < 0.5D) ? r : (1.0F - r));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float lerp(float t, float a, float b) {
/* 230 */     return a + t * (b - a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int lerp(float t, int a, int b) {
/* 241 */     return (int)(a + t * (b - a));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int mixColors(float t, int rgb1, int rgb2) {
/* 252 */     int a1 = rgb1 >> 24 & 0xFF;
/* 253 */     int r1 = rgb1 >> 16 & 0xFF;
/* 254 */     int g1 = rgb1 >> 8 & 0xFF;
/* 255 */     int b1 = rgb1 & 0xFF;
/* 256 */     int a2 = rgb2 >> 24 & 0xFF;
/* 257 */     int r2 = rgb2 >> 16 & 0xFF;
/* 258 */     int g2 = rgb2 >> 8 & 0xFF;
/* 259 */     int b2 = rgb2 & 0xFF;
/* 260 */     a1 = lerp(t, a1, a2);
/* 261 */     r1 = lerp(t, r1, r2);
/* 262 */     g1 = lerp(t, g1, g2);
/* 263 */     b1 = lerp(t, b1, b2);
/* 264 */     return a1 << 24 | r1 << 16 | g1 << 8 | b1;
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
/*     */   public static int bilinearInterpolate(float x, float y, int nw, int ne, int sw, int se) {
/* 276 */     int a0 = nw >> 24 & 0xFF;
/* 277 */     int r0 = nw >> 16 & 0xFF;
/* 278 */     int g0 = nw >> 8 & 0xFF;
/* 279 */     int b0 = nw & 0xFF;
/* 280 */     int a1 = ne >> 24 & 0xFF;
/* 281 */     int r1 = ne >> 16 & 0xFF;
/* 282 */     int g1 = ne >> 8 & 0xFF;
/* 283 */     int b1 = ne & 0xFF;
/* 284 */     int a2 = sw >> 24 & 0xFF;
/* 285 */     int r2 = sw >> 16 & 0xFF;
/* 286 */     int g2 = sw >> 8 & 0xFF;
/* 287 */     int b2 = sw & 0xFF;
/* 288 */     int a3 = se >> 24 & 0xFF;
/* 289 */     int r3 = se >> 16 & 0xFF;
/* 290 */     int g3 = se >> 8 & 0xFF;
/* 291 */     int b3 = se & 0xFF;
/*     */     
/* 293 */     float cx = 1.0F - x;
/* 294 */     float cy = 1.0F - y;
/*     */     
/* 296 */     float m0 = cx * a0 + x * a1;
/* 297 */     float m1 = cx * a2 + x * a3;
/* 298 */     int a = (int)(cy * m0 + y * m1);
/*     */     
/* 300 */     m0 = cx * r0 + x * r1;
/* 301 */     m1 = cx * r2 + x * r3;
/* 302 */     int r = (int)(cy * m0 + y * m1);
/*     */     
/* 304 */     m0 = cx * g0 + x * g1;
/* 305 */     m1 = cx * g2 + x * g3;
/* 306 */     int g = (int)(cy * m0 + y * m1);
/*     */     
/* 308 */     m0 = cx * b0 + x * b1;
/* 309 */     m1 = cx * b2 + x * b3;
/* 310 */     int b = (int)(cy * m0 + y * m1);
/*     */     
/* 312 */     return a << 24 | r << 16 | g << 8 | b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int brightnessNTSC(int rgb) {
/* 321 */     int r = rgb >> 16 & 0xFF;
/* 322 */     int g = rgb >> 8 & 0xFF;
/* 323 */     int b = rgb & 0xFF;
/* 324 */     return (int)(r * 0.299F + g * 0.587F + b * 0.114F);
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
/*     */   public static float spline(float x, int numKnots, float[] knots) {
/* 354 */     int numSpans = numKnots - 3;
/*     */ 
/*     */ 
/*     */     
/* 358 */     if (numSpans < 1) {
/* 359 */       throw new IllegalArgumentException("Too few knots in spline");
/*     */     }
/* 361 */     x = clamp(x, 0.0F, 1.0F) * numSpans;
/* 362 */     int span = (int)x;
/* 363 */     if (span > numKnots - 4)
/* 364 */       span = numKnots - 4; 
/* 365 */     x -= span;
/*     */     
/* 367 */     float k0 = knots[span];
/* 368 */     float k1 = knots[span + 1];
/* 369 */     float k2 = knots[span + 2];
/* 370 */     float k3 = knots[span + 3];
/*     */     
/* 372 */     float c3 = -0.5F * k0 + 1.5F * k1 + -1.5F * k2 + 0.5F * k3;
/* 373 */     float c2 = 1.0F * k0 + -2.5F * k1 + 2.0F * k2 + -0.5F * k3;
/* 374 */     float c1 = -0.5F * k0 + 0.0F * k1 + 0.5F * k2 + 0.0F * k3;
/* 375 */     float c0 = 0.0F * k0 + 1.0F * k1 + 0.0F * k2 + 0.0F * k3;
/*     */     
/* 377 */     return ((c3 * x + c2) * x + c1) * x + c0;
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
/*     */   public static float spline(float x, int numKnots, int[] xknots, int[] yknots) {
/* 390 */     int numSpans = numKnots - 3;
/*     */ 
/*     */ 
/*     */     
/* 394 */     if (numSpans < 1)
/* 395 */       throw new IllegalArgumentException("Too few knots in spline"); 
/*     */     int span;
/* 397 */     for (span = 0; span < numSpans && 
/* 398 */       xknots[span + 1] <= x; span++);
/*     */     
/* 400 */     if (span > numKnots - 3)
/* 401 */       span = numKnots - 3; 
/* 402 */     float t = (x - xknots[span]) / (xknots[span + 1] - xknots[span]);
/* 403 */     span--;
/* 404 */     if (span < 0) {
/* 405 */       span = 0;
/* 406 */       t = 0.0F;
/*     */     } 
/*     */     
/* 409 */     float k0 = yknots[span];
/* 410 */     float k1 = yknots[span + 1];
/* 411 */     float k2 = yknots[span + 2];
/* 412 */     float k3 = yknots[span + 3];
/*     */     
/* 414 */     float c3 = -0.5F * k0 + 1.5F * k1 + -1.5F * k2 + 0.5F * k3;
/* 415 */     float c2 = 1.0F * k0 + -2.5F * k1 + 2.0F * k2 + -0.5F * k3;
/* 416 */     float c1 = -0.5F * k0 + 0.0F * k1 + 0.5F * k2 + 0.0F * k3;
/* 417 */     float c0 = 0.0F * k0 + 1.0F * k1 + 0.0F * k2 + 0.0F * k3;
/*     */     
/* 419 */     return ((c3 * t + c2) * t + c1) * t + c0;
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
/*     */   public static int colorSpline(float x, int numKnots, int[] knots) {
/* 431 */     int numSpans = numKnots - 3;
/*     */ 
/*     */ 
/*     */     
/* 435 */     if (numSpans < 1) {
/* 436 */       throw new IllegalArgumentException("Too few knots in spline");
/*     */     }
/* 438 */     x = clamp(x, 0.0F, 1.0F) * numSpans;
/* 439 */     int span = (int)x;
/* 440 */     if (span > numKnots - 4)
/* 441 */       span = numKnots - 4; 
/* 442 */     x -= span;
/*     */     
/* 444 */     int v = 0;
/* 445 */     for (int i = 0; i < 4; i++) {
/* 446 */       int shift = i * 8;
/*     */       
/* 448 */       float k0 = (knots[span] >> shift & 0xFF);
/* 449 */       float k1 = (knots[span + 1] >> shift & 0xFF);
/* 450 */       float k2 = (knots[span + 2] >> shift & 0xFF);
/* 451 */       float k3 = (knots[span + 3] >> shift & 0xFF);
/*     */       
/* 453 */       float c3 = -0.5F * k0 + 1.5F * k1 + -1.5F * k2 + 0.5F * k3;
/* 454 */       float c2 = 1.0F * k0 + -2.5F * k1 + 2.0F * k2 + -0.5F * k3;
/* 455 */       float c1 = -0.5F * k0 + 0.0F * k1 + 0.5F * k2 + 0.0F * k3;
/* 456 */       float c0 = 0.0F * k0 + 1.0F * k1 + 0.0F * k2 + 0.0F * k3;
/* 457 */       int n = (int)(((c3 * x + c2) * x + c1) * x + c0);
/* 458 */       if (n < 0) {
/* 459 */         n = 0;
/* 460 */       } else if (n > 255) {
/* 461 */         n = 255;
/* 462 */       }  v |= n << shift;
/*     */     } 
/*     */     
/* 465 */     return v;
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
/*     */   public static int colorSpline(int x, int numKnots, int[] xknots, int[] yknots) {
/* 478 */     int numSpans = numKnots - 3;
/*     */ 
/*     */ 
/*     */     
/* 482 */     if (numSpans < 1)
/* 483 */       throw new IllegalArgumentException("Too few knots in spline"); 
/*     */     int span;
/* 485 */     for (span = 0; span < numSpans && 
/* 486 */       xknots[span + 1] <= x; span++);
/*     */     
/* 488 */     if (span > numKnots - 3)
/* 489 */       span = numKnots - 3; 
/* 490 */     float t = (x - xknots[span]) / (xknots[span + 1] - xknots[span]);
/* 491 */     span--;
/* 492 */     if (span < 0) {
/* 493 */       span = 0;
/* 494 */       t = 0.0F;
/*     */     } 
/*     */     
/* 497 */     int v = 0;
/* 498 */     for (int i = 0; i < 4; i++) {
/* 499 */       int shift = i * 8;
/*     */       
/* 501 */       float k0 = (yknots[span] >> shift & 0xFF);
/* 502 */       float k1 = (yknots[span + 1] >> shift & 0xFF);
/* 503 */       float k2 = (yknots[span + 2] >> shift & 0xFF);
/* 504 */       float k3 = (yknots[span + 3] >> shift & 0xFF);
/*     */       
/* 506 */       float c3 = -0.5F * k0 + 1.5F * k1 + -1.5F * k2 + 0.5F * k3;
/* 507 */       float c2 = 1.0F * k0 + -2.5F * k1 + 2.0F * k2 + -0.5F * k3;
/* 508 */       float c1 = -0.5F * k0 + 0.0F * k1 + 0.5F * k2 + 0.0F * k3;
/* 509 */       float c0 = 0.0F * k0 + 1.0F * k1 + 0.0F * k2 + 0.0F * k3;
/* 510 */       int n = (int)(((c3 * t + c2) * t + c1) * t + c0);
/* 511 */       if (n < 0) {
/* 512 */         n = 0;
/* 513 */       } else if (n > 255) {
/* 514 */         n = 255;
/* 515 */       }  v |= n << shift;
/*     */     } 
/*     */     
/* 518 */     return v;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void resample(int[] source, int[] dest, int length, int offset, int stride, float[] out) {
/* 539 */     int srcIndex = offset;
/* 540 */     int destIndex = offset;
/* 541 */     int lastIndex = source.length;
/*     */ 
/*     */     
/* 544 */     float[] in = new float[length + 2];
/* 545 */     int i = 0;
/* 546 */     for (int j = 0; j < length; j++) {
/* 547 */       while (out[i + 1] < j)
/* 548 */         i++; 
/* 549 */       in[j] = i + (j - out[i]) / (out[i + 1] - out[i]);
/*     */     } 
/*     */     
/* 552 */     in[length] = length;
/* 553 */     in[length + 1] = length;
/*     */     
/* 555 */     float inSegment = 1.0F;
/* 556 */     float outSegment = in[1];
/* 557 */     float sizfac = outSegment;
/* 558 */     float bSum = 0.0F, gSum = bSum, rSum = gSum, aSum = rSum;
/* 559 */     int rgb = source[srcIndex];
/* 560 */     int a = rgb >> 24 & 0xFF;
/* 561 */     int r = rgb >> 16 & 0xFF;
/* 562 */     int g = rgb >> 8 & 0xFF;
/* 563 */     int b = rgb & 0xFF;
/* 564 */     srcIndex += stride;
/* 565 */     rgb = source[srcIndex];
/* 566 */     int nextA = rgb >> 24 & 0xFF;
/* 567 */     int nextR = rgb >> 16 & 0xFF;
/* 568 */     int nextG = rgb >> 8 & 0xFF;
/* 569 */     int nextB = rgb & 0xFF;
/* 570 */     srcIndex += stride;
/* 571 */     i = 1;
/*     */     
/* 573 */     while (i <= length) {
/* 574 */       float aIntensity = inSegment * a + (1.0F - inSegment) * nextA;
/* 575 */       float rIntensity = inSegment * r + (1.0F - inSegment) * nextR;
/* 576 */       float gIntensity = inSegment * g + (1.0F - inSegment) * nextG;
/* 577 */       float bIntensity = inSegment * b + (1.0F - inSegment) * nextB;
/* 578 */       if (inSegment < outSegment) {
/* 579 */         aSum += aIntensity * inSegment;
/* 580 */         rSum += rIntensity * inSegment;
/* 581 */         gSum += gIntensity * inSegment;
/* 582 */         bSum += bIntensity * inSegment;
/* 583 */         outSegment -= inSegment;
/* 584 */         inSegment = 1.0F;
/* 585 */         a = nextA;
/* 586 */         r = nextR;
/* 587 */         g = nextG;
/* 588 */         b = nextB;
/* 589 */         if (srcIndex < lastIndex)
/* 590 */           rgb = source[srcIndex]; 
/* 591 */         nextA = rgb >> 24 & 0xFF;
/* 592 */         nextR = rgb >> 16 & 0xFF;
/* 593 */         nextG = rgb >> 8 & 0xFF;
/* 594 */         nextB = rgb & 0xFF;
/* 595 */         srcIndex += stride; continue;
/*     */       } 
/* 597 */       aSum += aIntensity * outSegment;
/* 598 */       rSum += rIntensity * outSegment;
/* 599 */       gSum += gIntensity * outSegment;
/* 600 */       bSum += bIntensity * outSegment;
/* 601 */       dest[destIndex] = (int)Math.min(aSum / sizfac, 255.0F) << 24 | (int)Math.min(rSum / sizfac, 255.0F) << 16 | (int)Math.min(gSum / sizfac, 255.0F) << 8 | (int)Math.min(bSum / sizfac, 255.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 606 */       destIndex += stride;
/* 607 */       aSum = rSum = gSum = bSum = 0.0F;
/* 608 */       inSegment -= outSegment;
/* 609 */       outSegment = in[i + 1] - in[i];
/* 610 */       sizfac = outSegment;
/* 611 */       i++;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ImageMath.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */