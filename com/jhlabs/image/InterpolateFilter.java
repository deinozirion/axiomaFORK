/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.awt.image.WritableRaster;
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
/*    */ public class InterpolateFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private BufferedImage destination;
/*    */   private float interpolation;
/*    */   
/*    */   public void setDestination(BufferedImage destination) {
/* 32 */     this.destination = destination;
/*    */   }
/*    */   
/*    */   public BufferedImage getDestination() {
/* 36 */     return this.destination;
/*    */   }
/*    */   
/*    */   public void setInterpolation(float interpolation) {
/* 40 */     this.interpolation = interpolation;
/*    */   }
/*    */   
/*    */   public float getInterpolation() {
/* 44 */     return this.interpolation;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 48 */     int width = src.getWidth();
/* 49 */     int height = src.getHeight();
/* 50 */     int type = src.getType();
/* 51 */     WritableRaster srcRaster = src.getRaster();
/*    */     
/* 53 */     if (dst == null)
/* 54 */       dst = createCompatibleDestImage(src, null); 
/* 55 */     WritableRaster dstRaster = dst.getRaster();
/*    */     
/* 57 */     if (this.destination != null) {
/* 58 */       width = Math.min(width, this.destination.getWidth());
/* 59 */       height = Math.min(height, this.destination.getWidth());
/* 60 */       int[] pixels1 = null;
/* 61 */       int[] pixels2 = null;
/*    */       
/* 63 */       for (int y = 0; y < height; y++) {
/* 64 */         pixels1 = getRGB(src, 0, y, width, 1, pixels1);
/* 65 */         pixels2 = getRGB(this.destination, 0, y, width, 1, pixels2);
/* 66 */         for (int x = 0; x < width; x++) {
/* 67 */           int rgb1 = pixels1[x];
/* 68 */           int rgb2 = pixels2[x];
/* 69 */           int a1 = rgb1 >> 24 & 0xFF;
/* 70 */           int r1 = rgb1 >> 16 & 0xFF;
/* 71 */           int g1 = rgb1 >> 8 & 0xFF;
/* 72 */           int b1 = rgb1 & 0xFF;
/* 73 */           int a2 = rgb2 >> 24 & 0xFF;
/* 74 */           int r2 = rgb2 >> 16 & 0xFF;
/* 75 */           int g2 = rgb2 >> 8 & 0xFF;
/* 76 */           int b2 = rgb2 & 0xFF;
/* 77 */           r1 = PixelUtils.clamp(ImageMath.lerp(this.interpolation, r1, r2));
/* 78 */           g1 = PixelUtils.clamp(ImageMath.lerp(this.interpolation, g1, g2));
/* 79 */           b1 = PixelUtils.clamp(ImageMath.lerp(this.interpolation, b1, b2));
/* 80 */           pixels1[x] = a1 << 24 | r1 << 16 | g1 << 8 | b1;
/*    */         } 
/* 82 */         setRGB(dst, 0, y, width, 1, pixels1);
/*    */       } 
/*    */     } 
/*    */     
/* 86 */     return dst;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 90 */     return "Effects/Interpolate...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\InterpolateFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */