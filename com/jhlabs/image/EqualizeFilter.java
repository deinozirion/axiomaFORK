/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Rectangle;
/*    */ import java.io.Serializable;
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
/*    */ public class EqualizeFilter
/*    */   extends WholeImageFilter
/*    */   implements Serializable
/*    */ {
/*    */   protected int[][] lut;
/*    */   
/*    */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 33 */     Histogram histogram = new Histogram(inPixels, width, height, 0, width);
/*    */ 
/*    */ 
/*    */     
/* 37 */     if (histogram.getNumSamples() > 0) {
/* 38 */       float scale = 255.0F / histogram.getNumSamples();
/* 39 */       this.lut = new int[3][256];
/* 40 */       for (int j = 0; j < 3; j++) {
/* 41 */         this.lut[j][0] = histogram.getFrequency(j, 0); int k;
/* 42 */         for (k = 1; k < 256; k++)
/* 43 */           this.lut[j][k] = this.lut[j][k - 1] + histogram.getFrequency(j, k); 
/* 44 */         for (k = 0; k < 256; k++)
/* 45 */           this.lut[j][k] = Math.round(this.lut[j][k] * scale); 
/*    */       } 
/*    */     } else {
/* 48 */       this.lut = (int[][])null;
/*    */     } 
/* 50 */     int i = 0;
/* 51 */     for (int y = 0; y < height; y++) {
/* 52 */       for (int x = 0; x < width; x++) {
/* 53 */         inPixels[i] = filterRGB(x, y, inPixels[i]);
/* 54 */         i++;
/*    */       } 
/* 56 */     }  this.lut = (int[][])null;
/*    */     
/* 58 */     return inPixels;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 62 */     if (this.lut != null) {
/* 63 */       int a = rgb & 0xFF000000;
/* 64 */       int r = this.lut[0][rgb >> 16 & 0xFF];
/* 65 */       int g = this.lut[1][rgb >> 8 & 0xFF];
/* 66 */       int b = this.lut[2][rgb & 0xFF];
/*    */       
/* 68 */       return a | r << 16 | g << 8 | b;
/*    */     } 
/* 70 */     return rgb;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 74 */     return "Colors/Equalize";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\EqualizeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */