/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.composite.MiscComposite;
/*     */ import java.awt.AlphaComposite;
/*     */ import java.awt.Graphics2D;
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
/*     */ public class RaysFilter
/*     */   extends MotionBlurOp
/*     */ {
/*  26 */   private float opacity = 1.0F;
/*  27 */   private float threshold = 0.0F;
/*  28 */   private float strength = 0.5F;
/*     */   
/*     */   private boolean raysOnly = false;
/*     */   
/*     */   private Colormap colormap;
/*     */ 
/*     */   
/*     */   public void setOpacity(float opacity) {
/*  36 */     this.opacity = opacity;
/*     */   }
/*     */   
/*     */   public float getOpacity() {
/*  40 */     return this.opacity;
/*     */   }
/*     */   
/*     */   public void setThreshold(float threshold) {
/*  44 */     this.threshold = threshold;
/*     */   }
/*     */   
/*     */   public float getThreshold() {
/*  48 */     return this.threshold;
/*     */   }
/*     */   
/*     */   public void setStrength(float strength) {
/*  52 */     this.strength = strength;
/*     */   }
/*     */   
/*     */   public float getStrength() {
/*  56 */     return this.strength;
/*     */   }
/*     */   
/*     */   public void setRaysOnly(boolean raysOnly) {
/*  60 */     this.raysOnly = raysOnly;
/*     */   }
/*     */   
/*     */   public boolean getRaysOnly() {
/*  64 */     return this.raysOnly;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/*  68 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/*  72 */     return this.colormap;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  76 */     int width = src.getWidth();
/*  77 */     int height = src.getHeight();
/*  78 */     int[] pixels = new int[width];
/*  79 */     int[] srcPixels = new int[width];
/*     */     
/*  81 */     BufferedImage rays = new BufferedImage(width, height, 2);
/*     */     
/*  83 */     int threshold3 = (int)(this.threshold * 3.0F * 255.0F); int y;
/*  84 */     for (y = 0; y < height; y++) {
/*  85 */       getRGB(src, 0, y, width, 1, pixels);
/*  86 */       for (int x = 0; x < width; x++) {
/*  87 */         int rgb = pixels[x];
/*  88 */         int a = rgb & 0xFF000000;
/*  89 */         int r = rgb >> 16 & 0xFF;
/*  90 */         int i = rgb >> 8 & 0xFF;
/*  91 */         int b = rgb & 0xFF;
/*  92 */         int l = r + i + b;
/*  93 */         if (l < threshold3) {
/*  94 */           pixels[x] = -16777216;
/*     */         } else {
/*  96 */           l /= 3;
/*  97 */           pixels[x] = a | l << 16 | l << 8 | l;
/*     */         } 
/*     */       } 
/* 100 */       setRGB(rays, 0, y, width, 1, pixels);
/*     */     } 
/*     */     
/* 103 */     rays = super.filter(rays, null);
/*     */     
/* 105 */     for (y = 0; y < height; y++) {
/* 106 */       getRGB(rays, 0, y, width, 1, pixels);
/* 107 */       getRGB(src, 0, y, width, 1, srcPixels);
/* 108 */       for (int x = 0; x < width; x++) {
/* 109 */         int rgb = pixels[x];
/* 110 */         int a = rgb & 0xFF000000;
/* 111 */         int r = rgb >> 16 & 0xFF;
/* 112 */         int i = rgb >> 8 & 0xFF;
/* 113 */         int b = rgb & 0xFF;
/*     */         
/* 115 */         if (this.colormap != null) {
/* 116 */           int l = r + i + b;
/* 117 */           rgb = this.colormap.getColor(l * this.strength * 0.33333334F);
/*     */         } else {
/* 119 */           r = PixelUtils.clamp((int)(r * this.strength));
/* 120 */           i = PixelUtils.clamp((int)(i * this.strength));
/* 121 */           b = PixelUtils.clamp((int)(b * this.strength));
/* 122 */           rgb = a | r << 16 | i << 8 | b;
/*     */         } 
/*     */         
/* 125 */         pixels[x] = rgb;
/*     */       } 
/* 127 */       setRGB(rays, 0, y, width, 1, pixels);
/*     */     } 
/*     */     
/* 130 */     if (dst == null) {
/* 131 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/* 133 */     Graphics2D g = dst.createGraphics();
/* 134 */     if (!this.raysOnly) {
/* 135 */       g.setComposite(AlphaComposite.SrcOver);
/* 136 */       g.drawRenderedImage(src, null);
/*     */     } 
/* 138 */     g.setComposite(MiscComposite.getInstance(1, this.opacity));
/* 139 */     g.drawRenderedImage(rays, null);
/* 140 */     g.dispose();
/*     */     
/* 142 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 146 */     return "Stylize/Rays...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\RaysFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */