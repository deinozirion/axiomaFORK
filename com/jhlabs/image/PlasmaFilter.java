/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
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
/*     */ 
/*     */ public class PlasmaFilter
/*     */   extends WholeImageFilter
/*     */   implements Serializable
/*     */ {
/*     */   static final long serialVersionUID = 6491871753122667752L;
/*  28 */   public float turbulence = 1.0F;
/*  29 */   private float scaling = 0.0F;
/*  30 */   private Colormap colormap = new LinearColormap();
/*     */   private Random randomGenerator;
/*  32 */   private long seed = 567L;
/*     */   private boolean useColormap = false;
/*     */   private boolean useImageColors = false;
/*     */   
/*     */   public PlasmaFilter() {
/*  37 */     this.randomGenerator = new Random();
/*     */   }
/*     */   
/*     */   public void setTurbulence(float turbulence) {
/*  41 */     this.turbulence = turbulence;
/*     */   }
/*     */   
/*     */   public float getTurbulence() {
/*  45 */     return this.turbulence;
/*     */   }
/*     */   
/*     */   public void setScaling(float scaling) {
/*  49 */     this.scaling = scaling;
/*     */   }
/*     */   
/*     */   public float getScaling() {
/*  53 */     return this.scaling;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/*  57 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/*  61 */     return this.colormap;
/*     */   }
/*     */   
/*     */   public void setUseColormap(boolean useColormap) {
/*  65 */     this.useColormap = useColormap;
/*     */   }
/*     */   
/*     */   public boolean getUseColormap() {
/*  69 */     return this.useColormap;
/*     */   }
/*     */   
/*     */   public void setUseImageColors(boolean useImageColors) {
/*  73 */     this.useImageColors = useImageColors;
/*     */   }
/*     */   
/*     */   public boolean getUseImageColors() {
/*  77 */     return this.useImageColors;
/*     */   }
/*     */   
/*     */   public void setSeed(int seed) {
/*  81 */     this.seed = seed;
/*     */   }
/*     */   
/*     */   public int getSeed() {
/*  85 */     return (int)this.seed;
/*     */   }
/*     */   
/*     */   public void randomize() {
/*  89 */     this.seed = (new Date()).getTime();
/*     */   }
/*     */   
/*     */   private int randomRGB(int[] inPixels, int x, int y) {
/*  93 */     if (this.useImageColors) {
/*  94 */       return inPixels[y * this.originalSpace.width + x];
/*     */     }
/*  96 */     int r = (int)(255.0F * this.randomGenerator.nextFloat());
/*  97 */     int g = (int)(255.0F * this.randomGenerator.nextFloat());
/*  98 */     int b = (int)(255.0F * this.randomGenerator.nextFloat());
/*  99 */     return 0xFF000000 | r << 16 | g << 8 | b;
/*     */   }
/*     */ 
/*     */   
/*     */   private int displace(int rgb, float amount) {
/* 104 */     int r = rgb >> 16 & 0xFF;
/* 105 */     int g = rgb >> 8 & 0xFF;
/* 106 */     int b = rgb & 0xFF;
/* 107 */     r = PixelUtils.clamp(r + (int)(amount * (this.randomGenerator.nextFloat() - 0.5D)));
/* 108 */     g = PixelUtils.clamp(g + (int)(amount * (this.randomGenerator.nextFloat() - 0.5D)));
/* 109 */     b = PixelUtils.clamp(b + (int)(amount * (this.randomGenerator.nextFloat() - 0.5D)));
/* 110 */     return 0xFF000000 | r << 16 | g << 8 | b;
/*     */   }
/*     */   
/*     */   private int average(int rgb1, int rgb2) {
/* 114 */     return PixelUtils.combinePixels(rgb1, rgb2, 13);
/*     */   }
/*     */   
/*     */   private int getPixel(int x, int y, int[] pixels, int stride) {
/* 118 */     return pixels[y * stride + x];
/*     */   }
/*     */   
/*     */   private void putPixel(int x, int y, int rgb, int[] pixels, int stride) {
/* 122 */     pixels[y * stride + x] = rgb;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean doPixel(int x1, int y1, int x2, int y2, int[] pixels, int stride, int depth, int scale) {
/* 128 */     if (depth == 0) {
/*     */ 
/*     */       
/* 131 */       int tl = getPixel(x1, y1, pixels, stride);
/* 132 */       int bl = getPixel(x1, y2, pixels, stride);
/* 133 */       int tr = getPixel(x2, y1, pixels, stride);
/* 134 */       int br = getPixel(x2, y2, pixels, stride);
/*     */       
/* 136 */       float amount = 256.0F / 2.0F * scale * this.turbulence;
/*     */       
/* 138 */       int i = (x1 + x2) / 2;
/* 139 */       int j = (y1 + y2) / 2;
/*     */       
/* 141 */       if (i == x1 && i == x2 && j == y1 && j == y2) {
/* 142 */         return true;
/*     */       }
/* 144 */       if (i != x1 || i != x2) {
/* 145 */         int ml = average(tl, bl);
/* 146 */         ml = displace(ml, amount);
/* 147 */         putPixel(x1, j, ml, pixels, stride);
/*     */         
/* 149 */         if (x1 != x2) {
/* 150 */           int mr = average(tr, br);
/* 151 */           mr = displace(mr, amount);
/* 152 */           putPixel(x2, j, mr, pixels, stride);
/*     */         } 
/*     */       } 
/*     */       
/* 156 */       if (j != y1 || j != y2) {
/* 157 */         if (x1 != i || j != y2) {
/* 158 */           int mb = average(bl, br);
/* 159 */           mb = displace(mb, amount);
/* 160 */           putPixel(i, y2, mb, pixels, stride);
/*     */         } 
/*     */         
/* 163 */         if (y1 != y2) {
/* 164 */           int mt = average(tl, tr);
/* 165 */           mt = displace(mt, amount);
/* 166 */           putPixel(i, y1, mt, pixels, stride);
/*     */         } 
/*     */       } 
/*     */       
/* 170 */       if (y1 != y2 || x1 != x2) {
/* 171 */         int mm = average(tl, br);
/* 172 */         int t = average(bl, tr);
/* 173 */         mm = average(mm, t);
/* 174 */         mm = displace(mm, amount);
/* 175 */         putPixel(i, j, mm, pixels, stride);
/*     */       } 
/*     */       
/* 178 */       if (x2 - x1 < 3 && y2 - y1 < 3)
/* 179 */         return false; 
/* 180 */       return true;
/*     */     } 
/*     */     
/* 183 */     int mx = (x1 + x2) / 2;
/* 184 */     int my = (y1 + y2) / 2;
/*     */     
/* 186 */     doPixel(x1, y1, mx, my, pixels, stride, depth - 1, scale + 1);
/* 187 */     doPixel(x1, my, mx, y2, pixels, stride, depth - 1, scale + 1);
/* 188 */     doPixel(mx, y1, x2, my, pixels, stride, depth - 1, scale + 1);
/* 189 */     return doPixel(mx, my, x2, y2, pixels, stride, depth - 1, scale + 1);
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 193 */     int[] outPixels = new int[width * height];
/*     */     
/* 195 */     this.randomGenerator.setSeed(this.seed);
/*     */     
/* 197 */     int w1 = width - 1;
/* 198 */     int h1 = height - 1;
/* 199 */     putPixel(0, 0, randomRGB(inPixels, 0, 0), outPixels, width);
/* 200 */     putPixel(w1, 0, randomRGB(inPixels, w1, 0), outPixels, width);
/* 201 */     putPixel(0, h1, randomRGB(inPixels, 0, h1), outPixels, width);
/* 202 */     putPixel(w1, h1, randomRGB(inPixels, w1, h1), outPixels, width);
/* 203 */     putPixel(w1 / 2, h1 / 2, randomRGB(inPixels, w1 / 2, h1 / 2), outPixels, width);
/* 204 */     putPixel(0, h1 / 2, randomRGB(inPixels, 0, h1 / 2), outPixels, width);
/* 205 */     putPixel(w1, h1 / 2, randomRGB(inPixels, w1, h1 / 2), outPixels, width);
/* 206 */     putPixel(w1 / 2, 0, randomRGB(inPixels, w1 / 2, 0), outPixels, width);
/* 207 */     putPixel(w1 / 2, h1, randomRGB(inPixels, w1 / 2, h1), outPixels, width);
/*     */     
/* 209 */     int depth = 1;
/* 210 */     while (doPixel(0, 0, width - 1, height - 1, outPixels, width, depth, 0)) {
/* 211 */       depth++;
/*     */     }
/* 213 */     if (this.useColormap && this.colormap != null) {
/* 214 */       int index = 0;
/* 215 */       for (int y = 0; y < height; y++) {
/* 216 */         for (int x = 0; x < width; x++) {
/* 217 */           outPixels[index] = this.colormap.getColor((outPixels[index] & 0xFF) / 255.0F);
/* 218 */           index++;
/*     */         } 
/*     */       } 
/*     */     } 
/* 222 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 226 */     return "Texture/Plasma...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\PlasmaFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */