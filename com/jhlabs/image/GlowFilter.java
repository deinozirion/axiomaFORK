/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.image.BufferedImage;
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
/*    */ public class GlowFilter
/*    */   extends GaussianFilter
/*    */ {
/*    */   static final long serialVersionUID = 5377089073023183684L;
/* 29 */   private float amount = 0.5F;
/*    */   
/*    */   public GlowFilter() {
/* 32 */     this.radius = 2.0F;
/*    */   }
/*    */   
/*    */   public void setAmount(float amount) {
/* 36 */     this.amount = amount;
/*    */   }
/*    */   
/*    */   public float getAmount() {
/* 40 */     return this.amount;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 44 */     int width = src.getWidth();
/* 45 */     int height = src.getHeight();
/*    */     
/* 47 */     if (dst == null) {
/* 48 */       dst = createCompatibleDestImage(src, null);
/*    */     }
/* 50 */     int[] inPixels = new int[width * height];
/* 51 */     int[] outPixels = new int[width * height];
/* 52 */     src.getRGB(0, 0, width, height, inPixels, 0, width);
/*    */     
/* 54 */     if (this.radius > 0.0F) {
/* 55 */       GaussianFilter.convolveAndTranspose(this.kernel, inPixels, outPixels, width, height, this.alpha, ConvolveFilter.CLAMP_EDGES);
/* 56 */       GaussianFilter.convolveAndTranspose(this.kernel, outPixels, inPixels, height, width, this.alpha, ConvolveFilter.CLAMP_EDGES);
/*    */     } 
/*    */     
/* 59 */     src.getRGB(0, 0, width, height, outPixels, 0, width);
/*    */     
/* 61 */     float a = 4.0F * this.amount;
/*    */     
/* 63 */     int index = 0;
/* 64 */     for (int y = 0; y < height; y++) {
/* 65 */       for (int x = 0; x < width; x++) {
/* 66 */         int rgb1 = outPixels[index];
/* 67 */         int r1 = rgb1 >> 16 & 0xFF;
/* 68 */         int g1 = rgb1 >> 8 & 0xFF;
/* 69 */         int b1 = rgb1 & 0xFF;
/*    */         
/* 71 */         int rgb2 = inPixels[index];
/* 72 */         int r2 = rgb2 >> 16 & 0xFF;
/* 73 */         int g2 = rgb2 >> 8 & 0xFF;
/* 74 */         int b2 = rgb2 & 0xFF;
/*    */         
/* 76 */         r1 = PixelUtils.clamp((int)(r1 + a * r2));
/* 77 */         g1 = PixelUtils.clamp((int)(g1 + a * g2));
/* 78 */         b1 = PixelUtils.clamp((int)(b1 + a * b2));
/*    */         
/* 80 */         inPixels[index] = rgb1 & 0xFF000000 | r1 << 16 | g1 << 8 | b1;
/* 81 */         index++;
/*    */       } 
/*    */     } 
/*    */     
/* 85 */     dst.setRGB(0, 0, width, height, inPixels, 0, width);
/* 86 */     return dst;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 90 */     return "Blur/Glow...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\GlowFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */