/*    */ package com.jhlabs.image;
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
/*    */ public class Spectrum
/*    */ {
/*    */   private static int adjust(float color, float factor, float gamma) {
/* 22 */     if (color == 0.0D)
/* 23 */       return 0; 
/* 24 */     return (int)Math.round(255.0D * Math.pow((color * factor), gamma));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int wavelengthToRGB(float wavelength) {
/* 31 */     float r, g, b, factor, gamma = 0.8F;
/*    */ 
/*    */     
/* 34 */     int w = (int)wavelength;
/* 35 */     if (w < 380) {
/* 36 */       r = 0.0F;
/* 37 */       g = 0.0F;
/* 38 */       b = 0.0F;
/* 39 */     } else if (w < 440) {
/* 40 */       r = -(wavelength - 440.0F) / 60.0F;
/* 41 */       g = 0.0F;
/* 42 */       b = 1.0F;
/* 43 */     } else if (w < 490) {
/* 44 */       r = 0.0F;
/* 45 */       g = (wavelength - 440.0F) / 50.0F;
/* 46 */       b = 1.0F;
/* 47 */     } else if (w < 510) {
/* 48 */       r = 0.0F;
/* 49 */       g = 1.0F;
/* 50 */       b = -(wavelength - 510.0F) / 20.0F;
/* 51 */     } else if (w < 580) {
/* 52 */       r = (wavelength - 510.0F) / 70.0F;
/* 53 */       g = 1.0F;
/* 54 */       b = 0.0F;
/* 55 */     } else if (w < 645) {
/* 56 */       r = 1.0F;
/* 57 */       g = -(wavelength - 645.0F) / 65.0F;
/* 58 */       b = 0.0F;
/* 59 */     } else if (w <= 780) {
/* 60 */       r = 1.0F;
/* 61 */       g = 0.0F;
/* 62 */       b = 0.0F;
/*    */     } else {
/* 64 */       r = 0.0F;
/* 65 */       g = 0.0F;
/* 66 */       b = 0.0F;
/*    */     } 
/*    */ 
/*    */     
/* 70 */     if (380 <= w && w <= 419) {
/* 71 */       factor = 0.3F + 0.7F * (wavelength - 380.0F) / 40.0F;
/* 72 */     } else if (420 <= w && w <= 700) {
/* 73 */       factor = 1.0F;
/* 74 */     } else if (701 <= w && w <= 780) {
/* 75 */       factor = 0.3F + 0.7F * (780.0F - wavelength) / 80.0F;
/*    */     } else {
/* 77 */       factor = 0.0F;
/*    */     } 
/* 79 */     int ir = adjust(r, factor, gamma);
/* 80 */     int ig = adjust(g, factor, gamma);
/* 81 */     int ib = adjust(b, factor, gamma);
/*    */     
/* 83 */     return 0xFF000000 | ir << 16 | ig << 8 | ib;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\Spectrum.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */