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
/*     */ public class GlintFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  26 */   private float threshold = 1.0F;
/*  27 */   private int length = 5;
/*  28 */   private float blur = 0.0F;
/*  29 */   private float amount = 0.1F;
/*     */   private boolean glintOnly = false;
/*  31 */   private Colormap colormap = new LinearColormap(-1, -16777216);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setThreshold(float threshold) {
/*  37 */     this.threshold = threshold;
/*     */   }
/*     */   
/*     */   public float getThreshold() {
/*  41 */     return this.threshold;
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/*  45 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  49 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setLength(int length) {
/*  53 */     this.length = length;
/*     */   }
/*     */   
/*     */   public int getLength() {
/*  57 */     return this.length;
/*     */   }
/*     */   
/*     */   public void setBlur(float blur) {
/*  61 */     this.blur = blur;
/*     */   }
/*     */   
/*     */   public float getBlur() {
/*  65 */     return this.blur;
/*     */   }
/*     */   
/*     */   public void setGlintOnly(boolean glintOnly) {
/*  69 */     this.glintOnly = glintOnly;
/*     */   }
/*     */   
/*     */   public boolean getGlintOnly() {
/*  73 */     return this.glintOnly;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/*  77 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/*  81 */     return this.colormap;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  85 */     int dstPixels[], width = src.getWidth();
/*  86 */     int height = src.getHeight();
/*  87 */     int[] pixels = new int[width];
/*  88 */     int length2 = (int)(this.length / 1.414F);
/*  89 */     int[] colors = new int[this.length + 1];
/*  90 */     int[] colors2 = new int[length2 + 1];
/*     */     
/*  92 */     if (this.colormap != null) {
/*  93 */       int j; for (j = 0; j <= this.length; j++) {
/*  94 */         int argb = this.colormap.getColor(j / this.length);
/*  95 */         int r = argb >> 16 & 0xFF;
/*  96 */         int g = argb >> 8 & 0xFF;
/*  97 */         int b = argb & 0xFF;
/*  98 */         argb = argb & 0xFF000000 | (int)(this.amount * r) << 16 | (int)(this.amount * g) << 8 | (int)(this.amount * b);
/*  99 */         colors[j] = argb;
/*     */       } 
/* 101 */       for (j = 0; j <= length2; j++) {
/* 102 */         int argb = this.colormap.getColor(j / length2);
/* 103 */         int r = argb >> 16 & 0xFF;
/* 104 */         int g = argb >> 8 & 0xFF;
/* 105 */         int b = argb & 0xFF;
/* 106 */         argb = argb & 0xFF000000 | (int)(this.amount * r) << 16 | (int)(this.amount * g) << 8 | (int)(this.amount * b);
/* 107 */         colors2[j] = argb;
/*     */       } 
/*     */     } 
/*     */     
/* 111 */     BufferedImage mask = new BufferedImage(width, height, 2);
/*     */     
/* 113 */     int threshold3 = (int)(this.threshold * 3.0F * 255.0F);
/* 114 */     for (int y = 0; y < height; y++) {
/* 115 */       getRGB(src, 0, y, width, 1, pixels);
/* 116 */       for (int x = 0; x < width; x++) {
/* 117 */         int rgb = pixels[x];
/* 118 */         int a = rgb & 0xFF000000;
/* 119 */         int r = rgb >> 16 & 0xFF;
/* 120 */         int g = rgb >> 8 & 0xFF;
/* 121 */         int b = rgb & 0xFF;
/* 122 */         int l = r + g + b;
/* 123 */         if (l < threshold3) {
/* 124 */           pixels[x] = -16777216;
/*     */         } else {
/* 126 */           l /= 3;
/* 127 */           pixels[x] = a | l << 16 | l << 8 | l;
/*     */         } 
/*     */       } 
/* 130 */       setRGB(mask, 0, y, width, 1, pixels);
/*     */     } 
/*     */     
/* 133 */     if (this.blur != 0.0F) {
/* 134 */       mask = (new GaussianFilter(this.blur)).filter(mask, null);
/*     */     }
/* 136 */     if (dst == null) {
/* 137 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/* 139 */     if (this.glintOnly) {
/* 140 */       dstPixels = new int[width * height];
/*     */     } else {
/* 142 */       dstPixels = getRGB(src, 0, 0, width, height, null);
/*     */     } 
/* 144 */     for (int i = 0; i < height; i++) {
/* 145 */       int index = i * width;
/* 146 */       getRGB(mask, 0, i, width, 1, pixels);
/* 147 */       int ymin = Math.max(i - this.length, 0) - i;
/* 148 */       int ymax = Math.min(i + this.length, height - 1) - i;
/* 149 */       int ymin2 = Math.max(i - length2, 0) - i;
/* 150 */       int ymax2 = Math.min(i + length2, height - 1) - i;
/* 151 */       for (int x = 0; x < width; x++) {
/* 152 */         if ((pixels[x] & 0xFF) > this.threshold * 255.0F) {
/* 153 */           int xmin = Math.max(x - this.length, 0) - x;
/* 154 */           int xmax = Math.min(x + this.length, width - 1) - x;
/* 155 */           int xmin2 = Math.max(x - length2, 0) - x;
/* 156 */           int xmax2 = Math.min(x + length2, width - 1) - x;
/*     */           
/*     */           int m, k;
/* 159 */           for (m = 0, k = 0; m <= xmax; m++, k++)
/* 160 */             dstPixels[index + m] = PixelUtils.combinePixels(dstPixels[index + m], colors[k], 4); 
/* 161 */           for (m = -1, k = 1; m >= xmin; m--, k++)
/* 162 */             dstPixels[index + m] = PixelUtils.combinePixels(dstPixels[index + m], colors[k], 4); 
/*     */           int j, n;
/* 164 */           for (m = 1, j = index + width, n = 0; m <= ymax; m++, j += width, n++)
/* 165 */             dstPixels[j] = PixelUtils.combinePixels(dstPixels[j], colors[n], 4); 
/* 166 */           for (m = -1, j = index - width, n = 0; m >= ymin; m--, j -= width, n++) {
/* 167 */             dstPixels[j] = PixelUtils.combinePixels(dstPixels[j], colors[n], 4);
/*     */           }
/*     */           
/* 170 */           int xymin = Math.max(xmin2, ymin2);
/* 171 */           int xymax = Math.min(xmax2, ymax2);
/*     */           
/* 173 */           int count = Math.min(xmax2, ymax2); int i1, i2, i3;
/* 174 */           for (i1 = 1, i2 = index + width + 1, i3 = 0; i1 <= count; i1++, i2 += width + 1, i3++) {
/* 175 */             dstPixels[i2] = PixelUtils.combinePixels(dstPixels[i2], colors2[i3], 4);
/*     */           }
/* 177 */           count = Math.min(-xmin2, -ymin2);
/* 178 */           for (i1 = 1, i2 = index - width - 1, i3 = 0; i1 <= count; i1++, i2 -= width + 1, i3++) {
/* 179 */             dstPixels[i2] = PixelUtils.combinePixels(dstPixels[i2], colors2[i3], 4);
/*     */           }
/* 181 */           count = Math.min(xmax2, -ymin2);
/* 182 */           for (i1 = 1, i2 = index - width + 1, i3 = 0; i1 <= count; i1++, i2 += -width + 1, i3++) {
/* 183 */             dstPixels[i2] = PixelUtils.combinePixels(dstPixels[i2], colors2[i3], 4);
/*     */           }
/* 185 */           count = Math.min(-xmin2, ymax2);
/* 186 */           for (i1 = 1, i2 = index + width - 1, i3 = 0; i1 <= count; i1++, i2 += width - 1, i3++)
/* 187 */             dstPixels[i2] = PixelUtils.combinePixels(dstPixels[i2], colors2[i3], 4); 
/*     */         } 
/* 189 */         index++;
/*     */       } 
/*     */     } 
/* 192 */     setRGB(dst, 0, 0, width, height, dstPixels);
/*     */     
/* 194 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 198 */     return "Effects/Glint...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\GlintFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */