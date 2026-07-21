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
/*    */ public class DilateFilter
/*    */   extends BinaryFilter
/*    */ {
/* 27 */   public int threshold = 2;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setThreshold(int threshold) {
/* 37 */     this.threshold = threshold;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getThreshold() {
/* 45 */     return this.threshold;
/*    */   }
/*    */   
/*    */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 49 */     int[] outPixels = new int[width * height];
/*    */     
/* 51 */     for (int i = 0; i < this.iterations; i++) {
/* 52 */       int index = 0;
/*    */       
/* 54 */       if (i > 0) {
/* 55 */         int[] t = inPixels;
/* 56 */         inPixels = outPixels;
/* 57 */         outPixels = t;
/*    */       } 
/* 59 */       for (int y = 0; y < height; y++) {
/* 60 */         for (int x = 0; x < width; x++) {
/* 61 */           int pixel = inPixels[y * width + x];
/* 62 */           if (!this.blackFunction.isBlack(pixel)) {
/* 63 */             int neighbours = 0;
/*    */             
/* 65 */             for (int dy = -1; dy <= 1; dy++) {
/* 66 */               int iy = y + dy;
/*    */               
/* 68 */               if (0 <= iy && iy < height) {
/* 69 */                 int ioffset = iy * width;
/* 70 */                 for (int dx = -1; dx <= 1; dx++) {
/* 71 */                   int ix = x + dx;
/* 72 */                   if ((dy != 0 || dx != 0) && 0 <= ix && ix < width) {
/* 73 */                     int rgb = inPixels[ioffset + ix];
/* 74 */                     if (this.blackFunction.isBlack(rgb)) {
/* 75 */                       neighbours++;
/*    */                     }
/*    */                   } 
/*    */                 } 
/*    */               } 
/*    */             } 
/* 81 */             if (neighbours >= this.threshold)
/* 82 */               if (this.colormap != null) {
/* 83 */                 pixel = this.colormap.getColor(i / this.iterations);
/*    */               } else {
/* 85 */                 pixel = this.newColor;
/*    */               }  
/*    */           } 
/* 88 */           outPixels[index++] = pixel;
/*    */         } 
/*    */       } 
/*    */     } 
/* 92 */     return outPixels;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 96 */     return "Binary/Dilate...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\DilateFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */