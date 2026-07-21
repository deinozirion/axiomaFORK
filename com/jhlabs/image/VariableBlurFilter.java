/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.RenderingHints;
/*     */ import java.awt.geom.Point2D;
/*     */ import java.awt.geom.Rectangle2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ColorModel;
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
/*     */ public class VariableBlurFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  25 */   private int hRadius = 1;
/*  26 */   private int vRadius = 1;
/*  27 */   private int iterations = 1;
/*     */   private BufferedImage blurMask;
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  31 */     int width = src.getWidth();
/*  32 */     int height = src.getHeight();
/*     */     
/*  34 */     if (dst == null) {
/*  35 */       dst = new BufferedImage(width, height, 2);
/*     */     }
/*  37 */     int[] inPixels = new int[width * height];
/*  38 */     int[] outPixels = new int[width * height];
/*  39 */     getRGB(src, 0, 0, width, height, inPixels);
/*     */     
/*  41 */     for (int i = 0; i < this.iterations; i++) {
/*  42 */       blur(inPixels, outPixels, width, height, this.hRadius, 1);
/*  43 */       blur(outPixels, inPixels, height, width, this.vRadius, 2);
/*     */     } 
/*     */     
/*  46 */     setRGB(dst, 0, 0, width, height, inPixels);
/*  47 */     return dst;
/*     */   }
/*     */   
/*     */   public BufferedImage createCompatibleDestImage(BufferedImage src, ColorModel dstCM) {
/*  51 */     if (dstCM == null)
/*  52 */       dstCM = src.getColorModel(); 
/*  53 */     return new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(src.getWidth(), src.getHeight()), dstCM.isAlphaPremultiplied(), null);
/*     */   }
/*     */   
/*     */   public Rectangle2D getBounds2D(BufferedImage src) {
/*  57 */     return new Rectangle(0, 0, src.getWidth(), src.getHeight());
/*     */   }
/*     */   
/*     */   public Point2D getPoint2D(Point2D srcPt, Point2D dstPt) {
/*  61 */     if (dstPt == null)
/*  62 */       dstPt = new Point2D.Double(); 
/*  63 */     dstPt.setLocation(srcPt.getX(), srcPt.getY());
/*  64 */     return dstPt;
/*     */   }
/*     */   
/*     */   public RenderingHints getRenderingHints() {
/*  68 */     return null;
/*     */   }
/*     */   
/*     */   public void blur(int[] in, int[] out, int width, int height, int radius, int pass) {
/*  72 */     int widthMinus1 = width - 1;
/*  73 */     int[] r = new int[width];
/*  74 */     int[] g = new int[width];
/*  75 */     int[] b = new int[width];
/*  76 */     int[] a = new int[width];
/*  77 */     int[] mask = new int[width];
/*     */     
/*  79 */     int inIndex = 0;
/*     */     
/*  81 */     for (int y = 0; y < height; y++) {
/*  82 */       int outIndex = y;
/*     */       
/*  84 */       if (this.blurMask != null)
/*  85 */         if (pass == 1) {
/*  86 */           getRGB(this.blurMask, 0, y, width, 1, mask);
/*     */         } else {
/*  88 */           getRGB(this.blurMask, y, 0, 1, width, mask);
/*     */         }  
/*     */       int x;
/*  91 */       for (x = 0; x < width; x++) {
/*  92 */         int argb = in[inIndex + x];
/*  93 */         a[x] = argb >> 24 & 0xFF;
/*  94 */         r[x] = argb >> 16 & 0xFF;
/*  95 */         g[x] = argb >> 8 & 0xFF;
/*  96 */         b[x] = argb & 0xFF;
/*  97 */         if (x != 0) {
/*  98 */           a[x] = a[x] + a[x - 1];
/*  99 */           r[x] = r[x] + r[x - 1];
/* 100 */           g[x] = g[x] + g[x - 1];
/* 101 */           b[x] = b[x] + b[x - 1];
/*     */         } 
/*     */       } 
/*     */       
/* 105 */       for (x = 0; x < width; x++) {
/*     */         int ra;
/*     */         
/* 108 */         if (this.blurMask != null) {
/* 109 */           if (pass == 1) {
/* 110 */             ra = (int)(((mask[x] & 0xFF) * this.hRadius) / 255.0F);
/*     */           } else {
/* 112 */             ra = (int)(((mask[x] & 0xFF) * this.vRadius) / 255.0F);
/*     */           } 
/* 114 */         } else if (pass == 1) {
/* 115 */           ra = (int)(blurRadiusAt(x, y, width, height) * this.hRadius);
/*     */         } else {
/* 117 */           ra = (int)(blurRadiusAt(y, x, height, width) * this.vRadius);
/*     */         } 
/*     */         
/* 120 */         int divisor = 2 * ra + 1;
/* 121 */         int ta = 0, tr = 0, tg = 0, tb = 0;
/* 122 */         int i1 = x + ra;
/* 123 */         if (i1 > widthMinus1) {
/* 124 */           int f = i1 - widthMinus1;
/* 125 */           int l = widthMinus1;
/* 126 */           ta += (a[l] - a[l - 1]) * f;
/* 127 */           tr += (r[l] - r[l - 1]) * f;
/* 128 */           tg += (g[l] - g[l - 1]) * f;
/* 129 */           tb += (b[l] - b[l - 1]) * f;
/* 130 */           i1 = widthMinus1;
/*     */         } 
/* 132 */         int i2 = x - ra - 1;
/* 133 */         if (i2 < 0) {
/* 134 */           ta -= a[0] * i2;
/* 135 */           tr -= r[0] * i2;
/* 136 */           tg -= g[0] * i2;
/* 137 */           tb -= b[0] * i2;
/* 138 */           i2 = 0;
/*     */         } 
/*     */         
/* 141 */         ta += a[i1] - a[i2];
/* 142 */         tr += r[i1] - r[i2];
/* 143 */         tg += g[i1] - g[i2];
/* 144 */         tb += b[i1] - b[i2];
/*     */         
/* 146 */         out[outIndex] = ta / divisor << 24 | tr / divisor << 16 | tg / divisor << 8 | tb / divisor;
/*     */         
/* 148 */         outIndex += height;
/*     */       } 
/* 150 */       inIndex += width;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected float blurRadiusAt(int x, int y, int width, int height) {
/* 156 */     return x / width;
/*     */   }
/*     */   
/*     */   public void setHRadius(int hRadius) {
/* 160 */     this.hRadius = hRadius;
/*     */   }
/*     */   
/*     */   public int getHRadius() {
/* 164 */     return this.hRadius;
/*     */   }
/*     */   
/*     */   public void setVRadius(int vRadius) {
/* 168 */     this.vRadius = vRadius;
/*     */   }
/*     */   
/*     */   public int getVRadius() {
/* 172 */     return this.vRadius;
/*     */   }
/*     */   
/*     */   public void setRadius(int radius) {
/* 176 */     this.hRadius = this.vRadius = radius;
/*     */   }
/*     */   
/*     */   public int getRadius() {
/* 180 */     return this.hRadius;
/*     */   }
/*     */   
/*     */   public void setIterations(int iterations) {
/* 184 */     this.iterations = iterations;
/*     */   }
/*     */   
/*     */   public int getIterations() {
/* 188 */     return this.iterations;
/*     */   }
/*     */   
/*     */   public void setBlurMask(BufferedImage blurMask) {
/* 192 */     this.blurMask = blurMask;
/*     */   }
/*     */   
/*     */   public BufferedImage getBlurMask() {
/* 196 */     return this.blurMask;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 200 */     return "Blur/Variable Blur...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\VariableBlurFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */