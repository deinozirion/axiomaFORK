/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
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
/*     */ public class DiffusionFilter
/*     */   extends WholeImageFilter
/*     */ {
/*  27 */   protected static final int[] diffusionMatrix = new int[] { 0, 0, 0, 0, 0, 7, 3, 5, 1 };
/*     */ 
/*     */ 
/*     */   
/*     */   private int[] matrix;
/*     */ 
/*     */   
/*  34 */   private int sum = 16;
/*     */   private boolean serpentine = true;
/*     */   private boolean colorDither = true;
/*  37 */   public int levels = 6;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DiffusionFilter() {
/*  43 */     setMatrix(diffusionMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSerpentine(boolean serpentine) {
/*  51 */     this.serpentine = serpentine;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getSerpentine() {
/*  59 */     return this.serpentine;
/*     */   }
/*     */   
/*     */   public void setColorDither(boolean colorDither) {
/*  63 */     this.colorDither = colorDither;
/*     */   }
/*     */   
/*     */   public boolean getColorDither() {
/*  67 */     return this.colorDither;
/*     */   }
/*     */   
/*     */   public void setMatrix(int[] matrix) {
/*  71 */     this.matrix = matrix;
/*  72 */     this.sum = 0;
/*  73 */     for (int i = 0; i < matrix.length; i++)
/*  74 */       this.sum += matrix[i]; 
/*     */   }
/*     */   
/*     */   public int[] getMatrix() {
/*  78 */     return this.matrix;
/*     */   }
/*     */   
/*     */   public void setLevels(int levels) {
/*  82 */     this.levels = levels;
/*     */   }
/*     */   
/*     */   public int getLevels() {
/*  86 */     return this.levels;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*  90 */     int[] outPixels = new int[width * height];
/*     */     
/*  92 */     int index = 0;
/*  93 */     int[] map = new int[this.levels];
/*  94 */     for (int i = 0; i < this.levels; i++) {
/*  95 */       int v = 255 * i / (this.levels - 1);
/*  96 */       map[i] = v;
/*     */     } 
/*  98 */     int[] div = new int[256];
/*  99 */     for (int j = 0; j < 256; j++) {
/* 100 */       div[j] = this.levels * j / 256;
/*     */     }
/* 102 */     for (int y = 0; y < height; y++) {
/* 103 */       int direction; boolean reverse = (this.serpentine && (y & 0x1) == 1);
/*     */       
/* 105 */       if (reverse) {
/* 106 */         index = y * width + width - 1;
/* 107 */         direction = -1;
/*     */       } else {
/* 109 */         index = y * width;
/* 110 */         direction = 1;
/*     */       } 
/* 112 */       for (int x = 0; x < width; x++) {
/* 113 */         int rgb1 = inPixels[index];
/*     */         
/* 115 */         int r1 = rgb1 >> 16 & 0xFF;
/* 116 */         int g1 = rgb1 >> 8 & 0xFF;
/* 117 */         int b1 = rgb1 & 0xFF;
/*     */         
/* 119 */         if (!this.colorDither) {
/* 120 */           r1 = g1 = b1 = (r1 + g1 + b1) / 3;
/*     */         }
/* 122 */         int r2 = map[div[r1]];
/* 123 */         int g2 = map[div[g1]];
/* 124 */         int b2 = map[div[b1]];
/*     */         
/* 126 */         outPixels[index] = 0xFF000000 | r2 << 16 | g2 << 8 | b2;
/*     */         
/* 128 */         int er = r1 - r2;
/* 129 */         int eg = g1 - g2;
/* 130 */         int eb = b1 - b2;
/*     */         
/* 132 */         for (int k = -1; k <= 1; k++) {
/* 133 */           int iy = k + y;
/* 134 */           if (0 <= iy && iy < height) {
/* 135 */             for (int m = -1; m <= 1; m++) {
/* 136 */               int jx = m + x;
/* 137 */               if (0 <= jx && jx < width) {
/*     */                 int w;
/* 139 */                 if (reverse) {
/* 140 */                   w = this.matrix[(k + 1) * 3 - m + 1];
/*     */                 } else {
/* 142 */                   w = this.matrix[(k + 1) * 3 + m + 1];
/* 143 */                 }  if (w != 0) {
/* 144 */                   int n = reverse ? (index - m) : (index + m);
/* 145 */                   rgb1 = inPixels[n];
/* 146 */                   r1 = rgb1 >> 16 & 0xFF;
/* 147 */                   g1 = rgb1 >> 8 & 0xFF;
/* 148 */                   b1 = rgb1 & 0xFF;
/* 149 */                   r1 += er * w / this.sum;
/* 150 */                   g1 += eg * w / this.sum;
/* 151 */                   b1 += eb * w / this.sum;
/* 152 */                   inPixels[n] = PixelUtils.clamp(r1) << 16 | PixelUtils.clamp(g1) << 8 | PixelUtils.clamp(b1);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/* 158 */         index += direction;
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 166 */     return "Colors/Diffusion Dither...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\DiffusionFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */