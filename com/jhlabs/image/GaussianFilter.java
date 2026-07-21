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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GaussianFilter
/*     */   extends ConvolveFilter
/*     */ {
/*     */   protected float radius;
/*     */   protected Kernel kernel;
/*     */   
/*     */   public GaussianFilter() {
/*  35 */     this(2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GaussianFilter(float radius) {
/*  43 */     setRadius(radius);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRadius(float radius) {
/*  51 */     this.radius = radius;
/*  52 */     this.kernel = makeKernel(radius);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRadius() {
/*  60 */     return this.radius;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  64 */     int width = src.getWidth();
/*  65 */     int height = src.getHeight();
/*     */     
/*  67 */     if (dst == null) {
/*  68 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/*  70 */     int[] inPixels = new int[width * height];
/*  71 */     int[] outPixels = new int[width * height];
/*  72 */     src.getRGB(0, 0, width, height, inPixels, 0, width);
/*     */     
/*  74 */     if (this.radius > 0.0F) {
/*  75 */       convolveAndTranspose(this.kernel, inPixels, outPixels, width, height, this.alpha, ConvolveFilter.CLAMP_EDGES);
/*  76 */       convolveAndTranspose(this.kernel, outPixels, inPixels, height, width, this.alpha, ConvolveFilter.CLAMP_EDGES);
/*     */     } 
/*     */     
/*  79 */     dst.setRGB(0, 0, width, height, inPixels, 0, width);
/*  80 */     return dst;
/*     */   }
/*     */   
/*     */   public static void convolveAndTranspose(Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, boolean alpha, int edgeAction) {
/*  84 */     float[] matrix = kernel.getKernelData(null);
/*  85 */     int cols = kernel.getWidth();
/*  86 */     int cols2 = cols / 2;
/*     */     
/*  88 */     for (int y = 0; y < height; y++) {
/*  89 */       int index = y;
/*  90 */       int ioffset = y * width;
/*  91 */       for (int x = 0; x < width; x++) {
/*  92 */         float r = 0.0F, g = 0.0F, b = 0.0F, a = 0.0F;
/*  93 */         int moffset = cols2;
/*  94 */         for (int col = -cols2; col <= cols2; col++) {
/*  95 */           float f = matrix[moffset + col];
/*     */           
/*  97 */           if (f != 0.0F) {
/*  98 */             int ix = x + col;
/*  99 */             if (ix < 0) {
/* 100 */               if (edgeAction == ConvolveFilter.CLAMP_EDGES)
/* 101 */               { ix = 0; }
/* 102 */               else if (edgeAction == ConvolveFilter.WRAP_EDGES)
/* 103 */               { ix = (x + width) % width; } 
/* 104 */             } else if (ix >= width) {
/* 105 */               if (edgeAction == ConvolveFilter.CLAMP_EDGES) {
/* 106 */                 ix = width - 1;
/* 107 */               } else if (edgeAction == ConvolveFilter.WRAP_EDGES) {
/* 108 */                 ix = (x + width) % width;
/*     */               } 
/* 110 */             }  int rgb = inPixels[ioffset + ix];
/* 111 */             a += f * (rgb >> 24 & 0xFF);
/* 112 */             r += f * (rgb >> 16 & 0xFF);
/* 113 */             g += f * (rgb >> 8 & 0xFF);
/* 114 */             b += f * (rgb & 0xFF);
/*     */           } 
/*     */         } 
/* 117 */         int ia = alpha ? PixelUtils.clamp((int)(a + 0.5D)) : 255;
/* 118 */         int ir = PixelUtils.clamp((int)(r + 0.5D));
/* 119 */         int ig = PixelUtils.clamp((int)(g + 0.5D));
/* 120 */         int ib = PixelUtils.clamp((int)(b + 0.5D));
/* 121 */         outPixels[index] = ia << 24 | ir << 16 | ig << 8 | ib;
/* 122 */         index += height;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Kernel makeKernel(float radius) {
/* 131 */     int r = (int)Math.ceil(radius);
/* 132 */     int rows = r * 2 + 1;
/* 133 */     float[] matrix = new float[rows];
/* 134 */     float sigma = radius / 3.0F;
/* 135 */     float sigma22 = 2.0F * sigma * sigma;
/* 136 */     float sigmaPi2 = 6.2831855F * sigma;
/* 137 */     float sqrtSigmaPi2 = (float)Math.sqrt(sigmaPi2);
/* 138 */     float radius2 = radius * radius;
/* 139 */     float total = 0.0F;
/* 140 */     int index = 0;
/* 141 */     for (int row = -r; row <= r; row++) {
/* 142 */       float distance = (row * row);
/* 143 */       if (distance > radius2) {
/* 144 */         matrix[index] = 0.0F;
/*     */       } else {
/* 146 */         matrix[index] = (float)Math.exp((-distance / sigma22)) / sqrtSigmaPi2;
/* 147 */       }  total += matrix[index];
/* 148 */       index++;
/*     */     } 
/* 150 */     for (int i = 0; i < rows; i++) {
/* 151 */       matrix[i] = matrix[i] / total;
/*     */     }
/* 153 */     return new Kernel(rows, 1, matrix);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 157 */     return "Blur/Gaussian Blur...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\GaussianFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */