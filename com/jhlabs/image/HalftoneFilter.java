/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.image.BufferedImage;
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
/*     */ public class HalftoneFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  27 */   private float density = 0.0F;
/*  28 */   private float softness = 0.0F;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean invert;
/*     */ 
/*     */   
/*     */   private BufferedImage mask;
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDensity(float density) {
/*  40 */     this.density = density;
/*     */   }
/*     */   
/*     */   public float getDensity() {
/*  44 */     return this.density;
/*     */   }
/*     */   
/*     */   public void setSoftness(float softness) {
/*  48 */     this.softness = softness;
/*     */   }
/*     */   
/*     */   public float getSoftness() {
/*  52 */     return this.softness;
/*     */   }
/*     */   
/*     */   public void setMask(BufferedImage mask) {
/*  56 */     this.mask = mask;
/*     */   }
/*     */   
/*     */   public BufferedImage getMask() {
/*  60 */     return this.mask;
/*     */   }
/*     */   
/*     */   public void setInvert(boolean invert) {
/*  64 */     this.invert = invert;
/*     */   }
/*     */   
/*     */   public boolean getInvert() {
/*  68 */     return this.invert;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  72 */     int width = src.getWidth();
/*  73 */     int height = src.getHeight();
/*     */     
/*  75 */     if (dst == null)
/*  76 */       dst = createCompatibleDestImage(src, null); 
/*  77 */     if (this.mask == null) {
/*  78 */       return dst;
/*     */     }
/*  80 */     int maskWidth = this.mask.getWidth();
/*  81 */     int maskHeight = this.mask.getHeight();
/*     */     
/*  83 */     float d = this.density * (1.0F + this.softness);
/*  84 */     float lower = 255.0F * (d - this.softness);
/*  85 */     float upper = 255.0F * d;
/*  86 */     float s = 255.0F * this.softness;
/*     */     
/*  88 */     int[] inPixels = new int[width];
/*  89 */     int[] maskPixels = new int[maskWidth];
/*     */     
/*  91 */     for (int y = 0; y < height; y++) {
/*  92 */       getRGB(src, 0, y, width, 1, inPixels);
/*  93 */       getRGB(this.mask, 0, y % maskHeight, maskWidth, 1, maskPixels);
/*     */       
/*  95 */       for (int x = 0; x < width; x++) {
/*  96 */         int maskRGB = maskPixels[x % maskWidth];
/*  97 */         int inRGB = inPixels[x];
/*  98 */         int v = PixelUtils.brightness(maskRGB);
/*  99 */         int iv = PixelUtils.brightness(inRGB);
/* 100 */         float f = ImageMath.smoothStep(iv - s, iv + s, v);
/* 101 */         int a = (int)(255.0F * f);
/*     */         
/* 103 */         if (this.invert) {
/* 104 */           a = 255 - a;
/*     */         }
/* 106 */         inPixels[x] = inRGB & 0xFF000000 | a << 16 | a << 8 | a;
/*     */       } 
/*     */       
/* 109 */       setRGB(dst, 0, y, width, 1, inPixels);
/*     */     } 
/*     */     
/* 112 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 116 */     return "Stylize/Halftone...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\HalftoneFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */