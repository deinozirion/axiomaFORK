/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Rectangle;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReduceNoiseFilter
/*    */   extends WholeImageFilter
/*    */ {
/*    */   private int smooth(int[] v) {
/* 32 */     int minindex = 0, maxindex = 0, min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
/*    */     
/* 34 */     for (int i = 0; i < 9; i++) {
/* 35 */       if (i != 4) {
/* 36 */         if (v[i] < min) {
/* 37 */           min = v[i];
/* 38 */           minindex = i;
/*    */         } 
/* 40 */         if (v[i] > max) {
/* 41 */           max = v[i];
/* 42 */           maxindex = i;
/*    */         } 
/*    */       } 
/*    */     } 
/* 46 */     if (v[4] < min)
/* 47 */       return v[minindex]; 
/* 48 */     if (v[4] > max)
/* 49 */       return v[maxindex]; 
/* 50 */     return v[4];
/*    */   }
/*    */   
/*    */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 54 */     int index = 0;
/* 55 */     int[] r = new int[9];
/* 56 */     int[] g = new int[9];
/* 57 */     int[] b = new int[9];
/* 58 */     int[] outPixels = new int[width * height];
/*    */     
/* 60 */     for (int y = 0; y < height; y++) {
/* 61 */       for (int x = 0; x < width; x++) {
/* 62 */         int k = 0;
/* 63 */         for (int dy = -1; dy <= 1; dy++) {
/* 64 */           int iy = y + dy;
/* 65 */           if (0 <= iy && iy < height) {
/* 66 */             int ioffset = iy * width;
/* 67 */             for (int dx = -1; dx <= 1; dx++) {
/* 68 */               int ix = x + dx;
/* 69 */               if (0 <= ix && ix < width) {
/* 70 */                 int rgb = inPixels[ioffset + ix];
/* 71 */                 r[k] = rgb >> 16 & 0xFF;
/* 72 */                 g[k] = rgb >> 8 & 0xFF;
/* 73 */                 b[k] = rgb & 0xFF;
/* 74 */                 k++;
/*    */               } 
/*    */             } 
/*    */           } 
/*    */         } 
/* 79 */         while (k < 9) {
/* 80 */           b[k] = 0; g[k] = 0; r[k] = 0;
/* 81 */           k++;
/*    */         } 
/* 83 */         outPixels[index] = inPixels[index] & 0xFF000000 | smooth(r) << 16 | smooth(g) << 8 | smooth(b);
/* 84 */         index++;
/*    */       } 
/*    */     } 
/* 87 */     return outPixels;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 91 */     return "Blur/Smooth";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ReduceNoiseFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */