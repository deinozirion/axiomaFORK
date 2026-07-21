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
/*     */ public class OilFilter
/*     */   extends WholeImageFilter
/*     */ {
/*     */   static final long serialVersionUID = 1722613531684653826L;
/*  26 */   private int range = 3;
/*  27 */   private int levels = 256;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRange(int range) {
/*  33 */     this.range = range;
/*     */   }
/*     */   
/*     */   public int getRange() {
/*  37 */     return this.range;
/*     */   }
/*     */   
/*     */   public void setLevels(int levels) {
/*  41 */     this.levels = levels;
/*     */   }
/*     */   
/*     */   public int getLevels() {
/*  45 */     return this.levels;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*  49 */     int index = 0;
/*  50 */     int[] rHistogram = new int[this.levels];
/*  51 */     int[] gHistogram = new int[this.levels];
/*  52 */     int[] bHistogram = new int[this.levels];
/*  53 */     int[] rTotal = new int[this.levels];
/*  54 */     int[] gTotal = new int[this.levels];
/*  55 */     int[] bTotal = new int[this.levels];
/*  56 */     int[] outPixels = new int[width * height];
/*     */     
/*  58 */     for (int y = 0; y < height; y++) {
/*  59 */       for (int x = 0; x < width; x++) {
/*  60 */         for (int i = 0; i < this.levels; i++) {
/*  61 */           bTotal[i] = 0; gTotal[i] = 0; rTotal[i] = 0; bHistogram[i] = 0; gHistogram[i] = 0; rHistogram[i] = 0;
/*     */         } 
/*  63 */         for (int row = -this.range; row <= this.range; row++) {
/*  64 */           int iy = y + row;
/*     */           
/*  66 */           if (0 <= iy && iy < height) {
/*  67 */             int ioffset = iy * width;
/*  68 */             for (int col = -this.range; col <= this.range; col++) {
/*  69 */               int ix = x + col;
/*  70 */               if (0 <= ix && ix < width) {
/*  71 */                 int rgb = inPixels[ioffset + ix];
/*  72 */                 int k = rgb >> 16 & 0xFF;
/*  73 */                 int m = rgb >> 8 & 0xFF;
/*  74 */                 int n = rgb & 0xFF;
/*  75 */                 int ri = k * this.levels / 256;
/*  76 */                 int gi = m * this.levels / 256;
/*  77 */                 int bi = n * this.levels / 256;
/*  78 */                 rTotal[ri] = rTotal[ri] + k;
/*  79 */                 gTotal[gi] = gTotal[gi] + m;
/*  80 */                 bTotal[bi] = bTotal[bi] + n;
/*  81 */                 rHistogram[ri] = rHistogram[ri] + 1;
/*  82 */                 gHistogram[gi] = gHistogram[gi] + 1;
/*  83 */                 bHistogram[bi] = bHistogram[bi] + 1;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/*  89 */         int r = 0, g = 0, b = 0;
/*  90 */         for (int j = 1; j < this.levels; j++) {
/*  91 */           if (rHistogram[j] > rHistogram[r])
/*  92 */             r = j; 
/*  93 */           if (gHistogram[j] > gHistogram[g])
/*  94 */             g = j; 
/*  95 */           if (bHistogram[j] > bHistogram[b])
/*  96 */             b = j; 
/*     */         } 
/*  98 */         r = rTotal[r] / rHistogram[r];
/*  99 */         g = gTotal[g] / gHistogram[g];
/* 100 */         b = bTotal[b] / bHistogram[b];
/* 101 */         outPixels[index++] = 0xFF000000 | r << 16 | g << 8 | b;
/*     */       } 
/*     */     } 
/* 104 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 108 */     return "Stylize/Oil...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\OilFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */