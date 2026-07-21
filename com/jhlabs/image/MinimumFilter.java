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
/*    */ public class MinimumFilter
/*    */   extends WholeImageFilter
/*    */ {
/*    */   static final long serialVersionUID = 1925266438370819998L;
/*    */   
/*    */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 30 */     int index = 0;
/* 31 */     int[] outPixels = new int[width * height];
/*    */     
/* 33 */     for (int y = 0; y < height; y++) {
/* 34 */       for (int x = 0; x < width; x++) {
/* 35 */         int pixel = -1;
/* 36 */         for (int dy = -1; dy <= 1; dy++) {
/* 37 */           int iy = y + dy;
/*    */           
/* 39 */           if (0 <= iy && iy < height) {
/* 40 */             int ioffset = iy * width;
/* 41 */             for (int dx = -1; dx <= 1; dx++) {
/* 42 */               int ix = x + dx;
/* 43 */               if (0 <= ix && ix < width) {
/* 44 */                 pixel = PixelUtils.combinePixels(pixel, inPixels[ioffset + ix], 2);
/*    */               }
/*    */             } 
/*    */           } 
/*    */         } 
/* 49 */         outPixels[index++] = pixel;
/*    */       } 
/*    */     } 
/* 52 */     return outPixels;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 56 */     return "Blur/Minimum";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MinimumFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */