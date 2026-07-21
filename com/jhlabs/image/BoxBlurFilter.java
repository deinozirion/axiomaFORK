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
/*     */ 
/*     */ 
/*     */ public class BoxBlurFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*     */   private int hRadius;
/*     */   private int vRadius;
/*  31 */   private int iterations = 1;
/*     */ 
/*     */   
/*     */   public BoxBlurFilter() {}
/*     */   
/*     */   public BoxBlurFilter(int hRadius, int vRadius, int iterations) {
/*  37 */     this.hRadius = hRadius;
/*  38 */     this.vRadius = vRadius;
/*  39 */     this.iterations = iterations;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  43 */     int width = src.getWidth();
/*  44 */     int height = src.getHeight();
/*     */     
/*  46 */     if (dst == null) {
/*  47 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/*  49 */     int[] inPixels = new int[width * height];
/*  50 */     int[] outPixels = new int[width * height];
/*  51 */     getRGB(src, 0, 0, width, height, inPixels);
/*     */     
/*  53 */     for (int i = 0; i < this.iterations; i++) {
/*  54 */       blur(inPixels, outPixels, width, height, this.hRadius);
/*  55 */       blur(outPixels, inPixels, height, width, this.vRadius);
/*     */     } 
/*     */     
/*  58 */     setRGB(dst, 0, 0, width, height, inPixels);
/*  59 */     return dst;
/*     */   }
/*     */   
/*     */   public static void blur(int[] in, int[] out, int width, int height, int radius) {
/*  63 */     int widthMinus1 = width - 1;
/*  64 */     int tableSize = 2 * radius + 1;
/*  65 */     int[] divide = new int[256 * tableSize];
/*     */     
/*  67 */     for (int i = 0; i < 256 * tableSize; i++) {
/*  68 */       divide[i] = i / tableSize;
/*     */     }
/*  70 */     int inIndex = 0;
/*     */     
/*  72 */     for (int y = 0; y < height; y++) {
/*  73 */       int outIndex = y;
/*  74 */       int ta = 0, tr = 0, tg = 0, tb = 0;
/*     */       
/*  76 */       for (int j = -radius; j <= radius; j++) {
/*  77 */         int rgb = in[inIndex + ImageMath.clamp(j, 0, width - 1)];
/*  78 */         ta += rgb >> 24 & 0xFF;
/*  79 */         tr += rgb >> 16 & 0xFF;
/*  80 */         tg += rgb >> 8 & 0xFF;
/*  81 */         tb += rgb & 0xFF;
/*     */       } 
/*     */       
/*  84 */       for (int x = 0; x < width; x++) {
/*  85 */         out[outIndex] = divide[ta] << 24 | divide[tr] << 16 | divide[tg] << 8 | divide[tb];
/*     */         
/*  87 */         int i1 = x + radius + 1;
/*  88 */         if (i1 > widthMinus1)
/*  89 */           i1 = widthMinus1; 
/*  90 */         int i2 = x - radius;
/*  91 */         if (i2 < 0)
/*  92 */           i2 = 0; 
/*  93 */         int rgb1 = in[inIndex + i1];
/*  94 */         int rgb2 = in[inIndex + i2];
/*     */         
/*  96 */         ta += (rgb1 >> 24 & 0xFF) - (rgb2 >> 24 & 0xFF);
/*  97 */         tr += (rgb1 & 0xFF0000) - (rgb2 & 0xFF0000) >> 16;
/*  98 */         tg += (rgb1 & 0xFF00) - (rgb2 & 0xFF00) >> 8;
/*  99 */         tb += (rgb1 & 0xFF) - (rgb2 & 0xFF);
/* 100 */         outIndex += height;
/*     */       } 
/* 102 */       inIndex += width;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setHRadius(int hRadius) {
/* 107 */     this.hRadius = hRadius;
/*     */   }
/*     */   
/*     */   public int getHRadius() {
/* 111 */     return this.hRadius;
/*     */   }
/*     */   
/*     */   public void setVRadius(int vRadius) {
/* 115 */     this.vRadius = vRadius;
/*     */   }
/*     */   
/*     */   public int getVRadius() {
/* 119 */     return this.vRadius;
/*     */   }
/*     */   
/*     */   public void setRadius(int radius) {
/* 123 */     this.hRadius = this.vRadius = radius;
/*     */   }
/*     */   
/*     */   public int getRadius() {
/* 127 */     return this.hRadius;
/*     */   }
/*     */   
/*     */   public void setIterations(int iterations) {
/* 131 */     this.iterations = iterations;
/*     */   }
/*     */   
/*     */   public int getIterations() {
/* 135 */     return this.iterations;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 139 */     return "Blur/Box Blur...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\BoxBlurFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */