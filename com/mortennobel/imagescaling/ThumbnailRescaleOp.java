/*     */ package com.mortennobel.imagescaling;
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
/*     */ public class ThumbnailRescaleOp
/*     */   extends AdvancedResizeOp
/*     */ {
/*     */   public enum Sampling
/*     */   {
/*  21 */     S_1SAMPLE((String)new float[][] { { 0.5F, 0.5F } }),
/*  22 */     S_2X2_RGSS((String)new float[][] { { 0.6F, 0.2F }, { 0.2F, 0.4F }, { 0.8F, 0.6F }, { 0.4F, 0.8F
/*     */ 
/*     */         
/*     */         }
/*     */       
/*     */       }),
/*  28 */     S_8ROCKS((String)new float[][] { { 0.0F, 0.33333334F }, { 0.33333334F, 0.16666667F }, { 0.6666667F, 0.0F }, { 0.8333333F, 0.33333334F }, { 1.0F, 0.6666667F }, { 0.6666667F, 0.8333333F }, { 0.33333334F, 1.0F }, { 0.16666667F, 0.6666667F } });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     final float[][] points;
/*     */ 
/*     */ 
/*     */     
/*     */     final int rightshift;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Sampling(float[][] points) {
/*  43 */       this.points = points;
/*  44 */       this.rightshift = Integer.numberOfTrailingZeros(points.length);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  50 */   private Sampling sampling = Sampling.S_8ROCKS;
/*     */   
/*     */   public ThumbnailRescaleOp(int destWidth, int destHeight) {
/*  53 */     this(DimensionConstrain.createAbsolutionDimension(destWidth, destHeight));
/*     */   }
/*     */   
/*     */   public ThumbnailRescaleOp(DimensionConstrain dimensionConstrain) {
/*  57 */     super(dimensionConstrain);
/*     */   }
/*     */   protected BufferedImage doFilter(BufferedImage src, BufferedImage dest, int dstWidth, int dstHeight) {
/*     */     BufferedImage out;
/*  61 */     int numberOfChannels = ImageUtils.nrChannels(src);
/*     */     
/*  63 */     if (dest != null && dstWidth == dest.getWidth() && dstHeight == dest.getHeight()) {
/*  64 */       out = dest;
/*     */     } else {
/*     */       
/*  67 */       out = new BufferedImage(dstWidth, dstHeight, (numberOfChannels == 4) ? 2 : 1);
/*     */     } 
/*     */     
/*  70 */     float scaleX = src.getWidth() / dstWidth;
/*  71 */     float scaleY = src.getHeight() / dstHeight;
/*     */     
/*  73 */     float[][] scaledSampling = new float[this.sampling.points.length][2];
/*  74 */     for (int i = 0; i < this.sampling.points.length; i++) {
/*  75 */       float[] point = this.sampling.points[i];
/*  76 */       float ROUNDING_ERROR_MARGIN = 1.0E-4F;
/*  77 */       scaledSampling[i][0] = point[0] * scaleX + 1.0E-4F;
/*  78 */       scaledSampling[i][1] = point[1] * scaleY + 1.0E-4F;
/*     */     } 
/*  80 */     int maxSrcX = src.getWidth() - 1;
/*  81 */     int maxSrcY = src.getHeight() - 1;
/*  82 */     float srcY = 0.0F;
/*  83 */     for (int dstY = 0; dstY < dstHeight; dstY++, srcY += scaleY) {
/*  84 */       float srcX = 0.0F;
/*  85 */       for (int dstX = 0; dstX < dstWidth; dstX++, srcX += scaleX) {
/*  86 */         int r = 0, g = 0, b = 0, a = 0;
/*  87 */         for (float[] point : scaledSampling) {
/*  88 */           int x = (int)(srcX + point[0]);
/*  89 */           int y = (int)(srcY + point[1]);
/*  90 */           x = Math.max(0, Math.min(x, maxSrcX));
/*  91 */           y = Math.max(0, Math.min(y, maxSrcY));
/*     */           
/*  93 */           int j = src.getRGB(x, y);
/*  94 */           b += j & 0xFF;
/*  95 */           j >>>= 8;
/*  96 */           g += j & 0xFF;
/*  97 */           j >>>= 8;
/*  98 */           r += j & 0xFF;
/*  99 */           j >>>= 8;
/* 100 */           a += j & 0xFF;
/*     */         } 
/* 102 */         r >>= this.sampling.rightshift;
/* 103 */         g >>= this.sampling.rightshift;
/* 104 */         b >>= this.sampling.rightshift;
/* 105 */         a >>= this.sampling.rightshift;
/*     */         
/* 107 */         int rgb = (a << 24) + (r << 16) + (g << 8) + b;
/* 108 */         out.setRGB(dstX, dstY, rgb);
/*     */       } 
/*     */     } 
/* 111 */     return out;
/*     */   }
/*     */   
/*     */   public void setSampling(Sampling sampling) {
/* 115 */     this.sampling = sampling;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\ThumbnailRescaleOp.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */