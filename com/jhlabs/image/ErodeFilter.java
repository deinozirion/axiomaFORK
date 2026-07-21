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
/*    */ public class ErodeFilter
/*    */   extends BinaryFilter
/*    */ {
/* 27 */   protected int threshold = 2;
/*    */   
/*    */   public ErodeFilter() {
/* 30 */     this.newColor = -1;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setThreshold(int threshold) {
/* 38 */     this.threshold = threshold;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getThreshold() {
/* 46 */     return this.threshold;
/*    */   }
/*    */   
/*    */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 50 */     int[] outPixels = new int[width * height];
/*    */     
/* 52 */     for (int i = 0; i < this.iterations; i++) {
/* 53 */       int index = 0;
/*    */       
/* 55 */       if (i > 0) {
/* 56 */         int[] t = inPixels;
/* 57 */         inPixels = outPixels;
/* 58 */         outPixels = t;
/*    */       } 
/* 60 */       for (int y = 0; y < height; y++) {
/* 61 */         for (int x = 0; x < width; x++) {
/* 62 */           int pixel = inPixels[y * width + x];
/* 63 */           if (this.blackFunction.isBlack(pixel)) {
/* 64 */             int neighbours = 0;
/*    */             
/* 66 */             for (int dy = -1; dy <= 1; dy++) {
/* 67 */               int iy = y + dy;
/*    */               
/* 69 */               if (0 <= iy && iy < height) {
/* 70 */                 int ioffset = iy * width;
/* 71 */                 for (int dx = -1; dx <= 1; dx++) {
/* 72 */                   int ix = x + dx;
/* 73 */                   if ((dy != 0 || dx != 0) && 0 <= ix && ix < width) {
/* 74 */                     int rgb = inPixels[ioffset + ix];
/* 75 */                     if (!this.blackFunction.isBlack(rgb)) {
/* 76 */                       neighbours++;
/*    */                     }
/*    */                   } 
/*    */                 } 
/*    */               } 
/*    */             } 
/* 82 */             if (neighbours >= this.threshold)
/* 83 */               if (this.colormap != null) {
/* 84 */                 pixel = this.colormap.getColor(i / this.iterations);
/*    */               } else {
/* 86 */                 pixel = this.newColor;
/*    */               }  
/*    */           } 
/* 89 */           outPixels[index++] = pixel;
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 94 */     return outPixels;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 98 */     return "Binary/Erode...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ErodeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */