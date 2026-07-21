/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ public class ColourUtils
/*     */ {
/*     */   public static String formatHex(int value) {
/*   6 */     if ((value & 0xFF000000) == 0) {
/*   7 */       return String.format("%06x", new Object[] { Integer.valueOf(value) });
/*     */     }
/*   9 */     return String.format("%08x", new Object[] { Integer.valueOf(value) });
/*     */   }
/*     */ 
/*     */   
/*     */   public static int argbToAbgr(int argb) {
/*  14 */     int red = argb >> 16 & 0xFF;
/*  15 */     int blue = argb & 0xFF;
/*  16 */     return argb & 0xFF00FF00 | blue << 16 | red;
/*     */   }
/*     */   
/*     */   public static int abgrToArgb(int abgr) {
/*  20 */     int blue = abgr >> 16 & 0xFF;
/*  21 */     int red = abgr & 0xFF;
/*  22 */     return abgr & 0xFF00FF00 | red << 16 | blue;
/*     */   }
/*     */   
/*     */   public static int blendARGB(int srcColour, int dstColour) {
/*  26 */     float srcA = (srcColour >> 24 & 0xFF) / 255.0F;
/*  27 */     float srcR = (srcColour >> 16 & 0xFF) / 255.0F;
/*  28 */     float srcG = (srcColour >> 8 & 0xFF) / 255.0F;
/*  29 */     float srcB = (srcColour & 0xFF) / 255.0F;
/*  30 */     float dstA = (dstColour >> 24 & 0xFF) / 255.0F;
/*  31 */     float dstR = (dstColour >> 16 & 0xFF) / 255.0F;
/*  32 */     float dstG = (dstColour >> 8 & 0xFF) / 255.0F;
/*  33 */     float dstB = (dstColour & 0xFF) / 255.0F;
/*     */     
/*  35 */     float resultAlpha = 1.0F - (1.0F - dstA) * (1.0F - srcA);
/*  36 */     if (resultAlpha < 1.0E-6D) return (int)(resultAlpha * 255.0F) << 24; 
/*  37 */     float resultRed = dstR * dstA / resultAlpha + srcR * srcA * (1.0F - dstA) / resultAlpha;
/*  38 */     float resultGreen = dstG * dstA / resultAlpha + srcG * srcA * (1.0F - dstA) / resultAlpha;
/*  39 */     float resultBlue = dstB * dstA / resultAlpha + srcB * srcA * (1.0F - dstA) / resultAlpha;
/*     */     
/*  41 */     return (int)(resultAlpha * 255.0F) << 24 | (int)(resultRed * 255.0F) << 16 | (int)(resultGreen * 255.0F) << 8 | (int)(resultBlue * 255.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void HSBtoRGB(float hue, float saturation, float brightness, float[] rgb) {
/*  46 */     float r = 0.0F;
/*  47 */     float g = 0.0F;
/*  48 */     float b = 0.0F;
/*  49 */     if (saturation == 0.0F) {
/*  50 */       r = g = b = brightness * 255.0F;
/*     */     } else {
/*  52 */       float h = (hue - (float)Math.floor(hue)) * 6.0F;
/*  53 */       float f = h - (float)Math.floor(h);
/*  54 */       float p = brightness * (1.0F - saturation);
/*  55 */       float q = brightness * (1.0F - saturation * f);
/*  56 */       float t = brightness * (1.0F - saturation * (1.0F - f));
/*  57 */       switch ((int)h) {
/*     */         case 0:
/*  59 */           r = brightness * 255.0F;
/*  60 */           g = t * 255.0F;
/*  61 */           b = p * 255.0F;
/*     */           break;
/*     */         case 1:
/*  64 */           r = q * 255.0F;
/*  65 */           g = brightness * 255.0F;
/*  66 */           b = p * 255.0F;
/*     */           break;
/*     */         case 2:
/*  69 */           r = p * 255.0F;
/*  70 */           g = brightness * 255.0F;
/*  71 */           b = t * 255.0F;
/*     */           break;
/*     */         case 3:
/*  74 */           r = p * 255.0F;
/*  75 */           g = q * 255.0F;
/*  76 */           b = brightness * 255.0F;
/*     */           break;
/*     */         case 4:
/*  79 */           r = t * 255.0F;
/*  80 */           g = p * 255.0F;
/*  81 */           b = brightness * 255.0F;
/*     */           break;
/*     */         case 5:
/*  84 */           r = brightness * 255.0F;
/*  85 */           g = p * 255.0F;
/*  86 */           b = q * 255.0F;
/*     */           break;
/*     */       } 
/*     */     } 
/*  90 */     rgb[0] = r;
/*  91 */     rgb[1] = g;
/*  92 */     rgb[2] = b;
/*     */   }
/*     */   
/*     */   public static void RGBtoHSB(float r, float g, float b, float[] hsbvals) {
/*  96 */     float saturation, hue, cmax = Math.max(r, g);
/*  97 */     if (b > cmax) {
/*  98 */       cmax = b;
/*     */     }
/*     */     
/* 101 */     float cmin = Math.min(r, g);
/* 102 */     if (b < cmin) {
/* 103 */       cmin = b;
/*     */     }
/*     */     
/* 106 */     float brightness = cmax / 255.0F;
/*     */     
/* 108 */     if (cmax != 0.0F) {
/* 109 */       saturation = (cmax - cmin) / cmax;
/*     */     } else {
/* 111 */       saturation = 0.0F;
/*     */     } 
/*     */ 
/*     */     
/* 115 */     if (saturation == 0.0F) {
/* 116 */       hue = 0.0F;
/*     */     } else {
/* 118 */       float redc = (cmax - r) / (cmax - cmin);
/* 119 */       float greenc = (cmax - g) / (cmax - cmin);
/* 120 */       float bluec = (cmax - b) / (cmax - cmin);
/* 121 */       if (r == cmax) {
/* 122 */         hue = bluec - greenc;
/* 123 */       } else if (g == cmax) {
/* 124 */         hue = 2.0F + redc - bluec;
/*     */       } else {
/* 126 */         hue = 4.0F + greenc - redc;
/*     */       } 
/*     */       
/* 129 */       hue /= 6.0F;
/* 130 */       if (hue < 0.0F) {
/* 131 */         hue++;
/*     */       }
/*     */     } 
/*     */     
/* 135 */     hsbvals[0] = hue;
/* 136 */     hsbvals[1] = saturation;
/* 137 */     hsbvals[2] = brightness;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\ColourUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */