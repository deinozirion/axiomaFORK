/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.Kernel;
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
/*     */ public class SmartBlurFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  25 */   private int hRadius = 5;
/*  26 */   private int vRadius = 5;
/*  27 */   private int threshold = 10;
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  30 */     int width = src.getWidth();
/*  31 */     int height = src.getHeight();
/*     */     
/*  33 */     if (dst == null) {
/*  34 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/*  36 */     int[] inPixels = new int[width * height];
/*  37 */     int[] outPixels = new int[width * height];
/*  38 */     getRGB(src, 0, 0, width, height, inPixels);
/*     */     
/*  40 */     Kernel kernel = GaussianFilter.makeKernel(this.hRadius);
/*  41 */     thresholdBlur(kernel, inPixels, outPixels, width, height, true);
/*  42 */     thresholdBlur(kernel, outPixels, inPixels, height, width, true);
/*     */     
/*  44 */     setRGB(dst, 0, 0, width, height, inPixels);
/*  45 */     return dst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void thresholdBlur(Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, boolean alpha) {
/*  52 */     int index = 0;
/*  53 */     float[] matrix = kernel.getKernelData(null);
/*  54 */     int cols = kernel.getWidth();
/*  55 */     int cols2 = cols / 2;
/*     */     
/*  57 */     for (int y = 0; y < height; y++) {
/*  58 */       int ioffset = y * width;
/*  59 */       int outIndex = y;
/*  60 */       for (int x = 0; x < width; x++) {
/*  61 */         float r = 0.0F, g = 0.0F, b = 0.0F, a = 0.0F;
/*  62 */         int moffset = cols2;
/*     */         
/*  64 */         int rgb1 = inPixels[ioffset + x];
/*  65 */         int a1 = rgb1 >> 24 & 0xFF;
/*  66 */         int r1 = rgb1 >> 16 & 0xFF;
/*  67 */         int g1 = rgb1 >> 8 & 0xFF;
/*  68 */         int b1 = rgb1 & 0xFF;
/*  69 */         float af = 0.0F, rf = 0.0F, gf = 0.0F, bf = 0.0F;
/*  70 */         for (int col = -cols2; col <= cols2; col++) {
/*  71 */           float f = matrix[moffset + col];
/*     */           
/*  73 */           if (f != 0.0F) {
/*  74 */             int ix = x + col;
/*  75 */             if (0 > ix || ix >= width)
/*  76 */               ix = x; 
/*  77 */             int rgb2 = inPixels[ioffset + ix];
/*  78 */             int a2 = rgb2 >> 24 & 0xFF;
/*  79 */             int r2 = rgb2 >> 16 & 0xFF;
/*  80 */             int g2 = rgb2 >> 8 & 0xFF;
/*  81 */             int b2 = rgb2 & 0xFF;
/*     */ 
/*     */             
/*  84 */             int d = a1 - a2;
/*  85 */             if (d >= -this.threshold && d <= this.threshold) {
/*  86 */               a += f * a2;
/*  87 */               af += f;
/*     */             } 
/*  89 */             d = r1 - r2;
/*  90 */             if (d >= -this.threshold && d <= this.threshold) {
/*  91 */               r += f * r2;
/*  92 */               rf += f;
/*     */             } 
/*  94 */             d = g1 - g2;
/*  95 */             if (d >= -this.threshold && d <= this.threshold) {
/*  96 */               g += f * g2;
/*  97 */               gf += f;
/*     */             } 
/*  99 */             d = b1 - b2;
/* 100 */             if (d >= -this.threshold && d <= this.threshold) {
/* 101 */               b += f * b2;
/* 102 */               bf += f;
/*     */             } 
/*     */           } 
/*     */         } 
/* 106 */         a = (af == 0.0F) ? a1 : (a / af);
/* 107 */         r = (rf == 0.0F) ? r1 : (r / rf);
/* 108 */         g = (gf == 0.0F) ? g1 : (g / gf);
/* 109 */         b = (bf == 0.0F) ? b1 : (b / bf);
/* 110 */         int ia = alpha ? PixelUtils.clamp((int)(a + 0.5D)) : 255;
/* 111 */         int ir = PixelUtils.clamp((int)(r + 0.5D));
/* 112 */         int ig = PixelUtils.clamp((int)(g + 0.5D));
/* 113 */         int ib = PixelUtils.clamp((int)(b + 0.5D));
/* 114 */         outPixels[outIndex] = ia << 24 | ir << 16 | ig << 8 | ib;
/* 115 */         outIndex += height;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setHRadius(int hRadius) {
/* 121 */     this.hRadius = hRadius;
/*     */   }
/*     */   
/*     */   public int getHRadius() {
/* 125 */     return this.hRadius;
/*     */   }
/*     */   
/*     */   public void setVRadius(int vRadius) {
/* 129 */     this.vRadius = vRadius;
/*     */   }
/*     */   
/*     */   public int getVRadius() {
/* 133 */     return this.vRadius;
/*     */   }
/*     */   
/*     */   public void setRadius(int radius) {
/* 137 */     this.hRadius = this.vRadius = radius;
/*     */   }
/*     */   
/*     */   public int getRadius() {
/* 141 */     return this.hRadius;
/*     */   }
/*     */   
/*     */   public void setThreshold(int threshold) {
/* 145 */     this.threshold = threshold;
/*     */   }
/*     */   
/*     */   public int getThreshold() {
/* 149 */     return this.threshold;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 153 */     return "Blur/Smart Blur...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SmartBlurFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */