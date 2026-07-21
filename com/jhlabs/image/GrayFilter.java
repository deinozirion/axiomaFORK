/*    */ package com.jhlabs.image;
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
/*    */ public class GrayFilter
/*    */   extends PointFilter
/*    */ {
/*    */   public GrayFilter() {
/* 28 */     this.canFilterIndexColorModel = true;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 32 */     int a = rgb & 0xFF000000;
/* 33 */     int r = rgb >> 16 & 0xFF;
/* 34 */     int g = rgb >> 8 & 0xFF;
/* 35 */     int b = rgb & 0xFF;
/* 36 */     r = (r + 255) / 2;
/* 37 */     g = (g + 255) / 2;
/* 38 */     b = (b + 255) / 2;
/* 39 */     return a | r << 16 | g << 8 | b;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 43 */     return "Colors/Gray Out";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\GrayFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */