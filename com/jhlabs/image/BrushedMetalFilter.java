/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.RenderingHints;
/*     */ import java.awt.geom.Point2D;
/*     */ import java.awt.geom.Rectangle2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.BufferedImageOp;
/*     */ import java.awt.image.ColorModel;
/*     */ import java.util.Random;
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
/*     */ public class BrushedMetalFilter
/*     */   implements BufferedImageOp
/*     */ {
/*  29 */   private int radius = 10;
/*  30 */   private float amount = 0.1F;
/*  31 */   private int color = -7829368;
/*  32 */   private float shine = 0.1F;
/*     */   
/*     */   private boolean monochrome = true;
/*     */   private Random randomNumbers;
/*     */   
/*     */   public BrushedMetalFilter() {}
/*     */   
/*     */   public BrushedMetalFilter(int color, int radius, float amount, boolean monochrome, float shine) {
/*  40 */     this.color = color;
/*  41 */     this.radius = radius;
/*  42 */     this.amount = amount;
/*  43 */     this.monochrome = monochrome;
/*  44 */     this.shine = shine;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  48 */     int width = src.getWidth();
/*  49 */     int height = src.getHeight();
/*     */     
/*  51 */     if (dst == null) {
/*  52 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/*  54 */     int[] inPixels = new int[width];
/*  55 */     int[] outPixels = new int[width];
/*     */     
/*  57 */     this.randomNumbers = new Random(0L);
/*  58 */     int a = this.color & 0xFF000000;
/*  59 */     int r = this.color >> 16 & 0xFF;
/*  60 */     int g = this.color >> 8 & 0xFF;
/*  61 */     int b = this.color & 0xFF;
/*  62 */     for (int y = 0; y < height; y++) {
/*  63 */       for (int x = 0; x < width; x++) {
/*  64 */         int tr = r;
/*  65 */         int tg = g;
/*  66 */         int tb = b;
/*  67 */         if (this.shine != 0.0F) {
/*  68 */           int f = (int)((255.0F * this.shine) * Math.sin(x / width * Math.PI));
/*  69 */           tr += f;
/*  70 */           tg += f;
/*  71 */           tb += f;
/*     */         } 
/*  73 */         if (this.monochrome) {
/*  74 */           int n = (int)(255.0F * (2.0F * this.randomNumbers.nextFloat() - 1.0F) * this.amount);
/*  75 */           inPixels[x] = a | clamp(tr + n) << 16 | clamp(tg + n) << 8 | clamp(tb + n);
/*     */         } else {
/*  77 */           inPixels[x] = a | random(tr) << 16 | random(tg) << 8 | random(tb);
/*     */         } 
/*     */       } 
/*     */       
/*  81 */       if (this.radius != 0) {
/*  82 */         blur(inPixels, outPixels, width, this.radius);
/*  83 */         setRGB(dst, 0, y, width, 1, outPixels);
/*     */       } else {
/*  85 */         setRGB(dst, 0, y, width, 1, inPixels);
/*     */       } 
/*  87 */     }  return dst;
/*     */   }
/*     */   
/*     */   private int random(int x) {
/*  91 */     x += (int)(255.0F * (2.0F * this.randomNumbers.nextFloat() - 1.0F) * this.amount);
/*  92 */     if (x < 0) {
/*  93 */       x = 0;
/*  94 */     } else if (x > 255) {
/*  95 */       x = 255;
/*  96 */     }  return x;
/*     */   }
/*     */   
/*     */   private static int clamp(int c) {
/* 100 */     if (c < 0)
/* 101 */       return 0; 
/* 102 */     if (c > 255)
/* 103 */       return 255; 
/* 104 */     return c;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int mod(int a, int b) {
/* 114 */     int n = a / b;
/*     */     
/* 116 */     a -= n * b;
/* 117 */     if (a < 0)
/* 118 */       return a + b; 
/* 119 */     return a;
/*     */   }
/*     */   
/*     */   public void blur(int[] in, int[] out, int width, int radius) {
/* 123 */     int widthMinus1 = width - 1;
/* 124 */     int r2 = 2 * radius + 1;
/* 125 */     int tr = 0, tg = 0, tb = 0;
/*     */     
/* 127 */     for (int i = -radius; i <= radius; i++) {
/* 128 */       int rgb = in[mod(i, width)];
/* 129 */       tr += rgb >> 16 & 0xFF;
/* 130 */       tg += rgb >> 8 & 0xFF;
/* 131 */       tb += rgb & 0xFF;
/*     */     } 
/*     */     
/* 134 */     for (int x = 0; x < width; x++) {
/* 135 */       out[x] = 0xFF000000 | tr / r2 << 16 | tg / r2 << 8 | tb / r2;
/*     */       
/* 137 */       int i1 = x + radius + 1;
/* 138 */       if (i1 > widthMinus1)
/* 139 */         i1 = mod(i1, width); 
/* 140 */       int i2 = x - radius;
/* 141 */       if (i2 < 0)
/* 142 */         i2 = mod(i2, width); 
/* 143 */       int rgb1 = in[i1];
/* 144 */       int rgb2 = in[i2];
/*     */       
/* 146 */       tr += (rgb1 & 0xFF0000) - (rgb2 & 0xFF0000) >> 16;
/* 147 */       tg += (rgb1 & 0xFF00) - (rgb2 & 0xFF00) >> 8;
/* 148 */       tb += (rgb1 & 0xFF) - (rgb2 & 0xFF);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setRadius(int radius) {
/* 153 */     this.radius = radius;
/*     */   }
/*     */   
/*     */   public int getRadius() {
/* 157 */     return this.radius;
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/* 161 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/* 165 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setColor(int color) {
/* 169 */     this.color = color;
/*     */   }
/*     */   
/*     */   public int getColor() {
/* 173 */     return this.color;
/*     */   }
/*     */   
/*     */   public void setMonochrome(boolean monochrome) {
/* 177 */     this.monochrome = monochrome;
/*     */   }
/*     */   
/*     */   public boolean getMonochrome() {
/* 181 */     return this.monochrome;
/*     */   }
/*     */   
/*     */   public void setShine(float shine) {
/* 185 */     this.shine = shine;
/*     */   }
/*     */   
/*     */   public float getShine() {
/* 189 */     return this.shine;
/*     */   }
/*     */   
/*     */   public BufferedImage createCompatibleDestImage(BufferedImage src, ColorModel dstCM) {
/* 193 */     if (dstCM == null)
/* 194 */       dstCM = src.getColorModel(); 
/* 195 */     return new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(src.getWidth(), src.getHeight()), dstCM.isAlphaPremultiplied(), null);
/*     */   }
/*     */   
/*     */   public Rectangle2D getBounds2D(BufferedImage src) {
/* 199 */     return new Rectangle(0, 0, src.getWidth(), src.getHeight());
/*     */   }
/*     */   
/*     */   public Point2D getPoint2D(Point2D srcPt, Point2D dstPt) {
/* 203 */     if (dstPt == null)
/* 204 */       dstPt = new Point2D.Double(); 
/* 205 */     dstPt.setLocation(srcPt.getX(), srcPt.getY());
/* 206 */     return dstPt;
/*     */   }
/*     */   
/*     */   public RenderingHints getRenderingHints() {
/* 210 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRGB(BufferedImage image, int x, int y, int width, int height, int[] pixels) {
/* 218 */     int type = image.getType();
/* 219 */     if (type == 2 || type == 1) {
/* 220 */       image.getRaster().setDataElements(x, y, width, height, pixels);
/*     */     } else {
/* 222 */       image.setRGB(x, y, width, height, pixels, 0, width);
/*     */     } 
/*     */   }
/*     */   public String toString() {
/* 226 */     return "Texture/Brushed Metal...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\BrushedMetalFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */