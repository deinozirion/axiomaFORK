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
/*    */ public class MaximumFilter
/*    */   extends WholeImageFilter
/*    */ {
/*    */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 28 */     int index = 0;
/* 29 */     int[] outPixels = new int[width * height];
/*    */     
/* 31 */     for (int y = 0; y < height; y++) {
/* 32 */       for (int x = 0; x < width; x++) {
/* 33 */         int pixel = -16777216;
/* 34 */         for (int dy = -1; dy <= 1; dy++) {
/* 35 */           int iy = y + dy;
/*    */           
/* 37 */           if (0 <= iy && iy < height) {
/* 38 */             int ioffset = iy * width;
/* 39 */             for (int dx = -1; dx <= 1; dx++) {
/* 40 */               int ix = x + dx;
/* 41 */               if (0 <= ix && ix < width) {
/* 42 */                 pixel = PixelUtils.combinePixels(pixel, inPixels[ioffset + ix], 3);
/*    */               }
/*    */             } 
/*    */           } 
/*    */         } 
/* 47 */         outPixels[index++] = pixel;
/*    */       } 
/*    */     } 
/* 50 */     return outPixels;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 54 */     return "Blur/Maximum";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MaximumFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */