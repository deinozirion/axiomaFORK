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
/*    */ public class LifeFilter
/*    */   extends BinaryFilter
/*    */ {
/*    */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 28 */     int index = 0;
/* 29 */     int[] outPixels = new int[width * height];
/*    */     
/* 31 */     for (int y = 0; y < height; y++) {
/* 32 */       for (int x = 0; x < width; x++) {
/* 33 */         int r = 0, g = 0, b = 0;
/* 34 */         int pixel = inPixels[y * width + x];
/* 35 */         int a = pixel & 0xFF000000;
/* 36 */         int neighbours = 0;
/*    */         
/* 38 */         for (int row = -1; row <= 1; row++) {
/* 39 */           int iy = y + row;
/*    */           
/* 41 */           if (0 <= iy && iy < height) {
/* 42 */             int ioffset = iy * width;
/* 43 */             for (int col = -1; col <= 1; col++) {
/* 44 */               int ix = x + col;
/* 45 */               if ((row != 0 || col != 0) && 0 <= ix && ix < width) {
/* 46 */                 int rgb = inPixels[ioffset + ix];
/* 47 */                 if (this.blackFunction.isBlack(rgb)) {
/* 48 */                   neighbours++;
/*    */                 }
/*    */               } 
/*    */             } 
/*    */           } 
/*    */         } 
/* 54 */         if (this.blackFunction.isBlack(pixel)) {
/* 55 */           outPixels[index++] = (neighbours == 2 || neighbours == 3) ? pixel : -1;
/*    */         } else {
/* 57 */           outPixels[index++] = (neighbours == 3) ? -16777216 : pixel;
/*    */         } 
/*    */       } 
/*    */     } 
/* 61 */     return outPixels;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 65 */     return "Binary/Life";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\LifeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */