/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Image;
/*    */ import java.awt.image.ImageProducer;
/*    */ import java.awt.image.MemoryImageSource;
/*    */ import java.awt.image.PixelGrabber;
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
/*    */ public class ImageCombiningFilter
/*    */ {
/*    */   public int filterRGB(int x, int y, int rgb1, int rgb2) {
/* 25 */     int a1 = rgb1 >> 24 & 0xFF;
/* 26 */     int r1 = rgb1 >> 16 & 0xFF;
/* 27 */     int g1 = rgb1 >> 8 & 0xFF;
/* 28 */     int b1 = rgb1 & 0xFF;
/* 29 */     int a2 = rgb2 >> 24 & 0xFF;
/* 30 */     int r2 = rgb2 >> 16 & 0xFF;
/* 31 */     int g2 = rgb2 >> 8 & 0xFF;
/* 32 */     int b2 = rgb2 & 0xFF;
/* 33 */     int r = PixelUtils.clamp(r1 + r2);
/* 34 */     int g = PixelUtils.clamp(r1 + r2);
/* 35 */     int b = PixelUtils.clamp(r1 + r2);
/* 36 */     return a1 << 24 | r << 16 | g << 8 | b;
/*    */   }
/*    */   
/*    */   public ImageProducer filter(Image image1, Image image2, int x, int y, int w, int h) {
/* 40 */     int[] pixels1 = new int[w * h];
/* 41 */     int[] pixels2 = new int[w * h];
/* 42 */     int[] pixels3 = new int[w * h];
/* 43 */     PixelGrabber pg1 = new PixelGrabber(image1, x, y, w, h, pixels1, 0, w);
/* 44 */     PixelGrabber pg2 = new PixelGrabber(image2, x, y, w, h, pixels2, 0, w);
/*    */     try {
/* 46 */       pg1.grabPixels();
/* 47 */       pg2.grabPixels();
/* 48 */     } catch (InterruptedException e) {
/* 49 */       System.err.println("interrupted waiting for pixels!");
/* 50 */       return null;
/*    */     } 
/* 52 */     if ((pg1.status() & 0x80) != 0) {
/* 53 */       System.err.println("image fetch aborted or errored");
/* 54 */       return null;
/*    */     } 
/* 56 */     if ((pg2.status() & 0x80) != 0) {
/* 57 */       System.err.println("image fetch aborted or errored");
/* 58 */       return null;
/*    */     } 
/*    */     
/* 61 */     for (int j = 0; j < h; j++) {
/* 62 */       for (int i = 0; i < w; i++) {
/* 63 */         int k = j * w + i;
/* 64 */         pixels3[k] = filterRGB(x + i, y + j, pixels1[k], pixels2[k]);
/*    */       } 
/*    */     } 
/* 67 */     return new MemoryImageSource(w, h, pixels3, 0, w);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ImageCombiningFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */