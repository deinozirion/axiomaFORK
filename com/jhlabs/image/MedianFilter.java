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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedianFilter
/*     */   extends WholeImageFilter
/*     */ {
/*     */   private int median(int[] array) {
/*     */     int i;
/*  33 */     for (i = 0; i < 4; i++) {
/*  34 */       int k = 0;
/*  35 */       int maxIndex = 0;
/*  36 */       for (int j = 0; j < 9; j++) {
/*  37 */         if (array[j] > k) {
/*  38 */           k = array[j];
/*  39 */           maxIndex = j;
/*     */         } 
/*     */       } 
/*  42 */       array[maxIndex] = 0;
/*     */     } 
/*  44 */     int max = 0;
/*  45 */     for (i = 0; i < 9; i++) {
/*  46 */       if (array[i] > max)
/*  47 */         max = array[i]; 
/*     */     } 
/*  49 */     return max;
/*     */   }
/*     */   
/*     */   private int rgbMedian(int[] r, int[] g, int[] b) {
/*  53 */     int index = 0, min = Integer.MAX_VALUE;
/*     */     
/*  55 */     for (int i = 0; i < 9; i++) {
/*  56 */       int sum = 0;
/*  57 */       for (int j = 0; j < 9; j++) {
/*  58 */         sum += Math.abs(r[i] - r[j]);
/*  59 */         sum += Math.abs(g[i] - g[j]);
/*  60 */         sum += Math.abs(b[i] - b[j]);
/*     */       } 
/*  62 */       if (sum < min) {
/*  63 */         min = sum;
/*  64 */         index = i;
/*     */       } 
/*     */     } 
/*  67 */     return index;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*  71 */     int index = 0;
/*  72 */     int[] argb = new int[9];
/*  73 */     int[] r = new int[9];
/*  74 */     int[] g = new int[9];
/*  75 */     int[] b = new int[9];
/*  76 */     int[] outPixels = new int[width * height];
/*     */     
/*  78 */     for (int y = 0; y < height; y++) {
/*  79 */       for (int x = 0; x < width; x++) {
/*  80 */         int k = 0;
/*  81 */         for (int dy = -1; dy <= 1; dy++) {
/*  82 */           int iy = y + dy;
/*  83 */           if (0 <= iy && iy < height) {
/*  84 */             int ioffset = iy * width;
/*  85 */             for (int dx = -1; dx <= 1; dx++) {
/*  86 */               int ix = x + dx;
/*  87 */               if (0 <= ix && ix < width) {
/*  88 */                 int rgb = inPixels[ioffset + ix];
/*  89 */                 argb[k] = rgb;
/*  90 */                 r[k] = rgb >> 16 & 0xFF;
/*  91 */                 g[k] = rgb >> 8 & 0xFF;
/*  92 */                 b[k] = rgb & 0xFF;
/*  93 */                 k++;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*  98 */         while (k < 9) {
/*  99 */           argb[k] = -16777216;
/* 100 */           b[k] = 0; g[k] = 0; r[k] = 0;
/* 101 */           k++;
/*     */         } 
/* 103 */         outPixels[index++] = argb[rgbMedian(r, g, b)];
/*     */       } 
/*     */     } 
/* 106 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 110 */     return "Blur/Median";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MedianFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */