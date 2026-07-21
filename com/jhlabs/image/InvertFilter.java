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
/*    */ public class InvertFilter
/*    */   extends PointFilter
/*    */ {
/*    */   public InvertFilter() {
/* 27 */     this.canFilterIndexColorModel = true;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 31 */     int a = rgb & 0xFF000000;
/* 32 */     return a | (rgb ^ 0xFFFFFFFF) & 0xFFFFFF;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 36 */     return "Colors/Invert";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\InvertFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */