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
/*    */ public class InvertAlphaFilter
/*    */   extends PointFilter
/*    */ {
/*    */   public InvertAlphaFilter() {
/* 28 */     this.canFilterIndexColorModel = true;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 32 */     return rgb ^ 0xFF000000;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 36 */     return "Alpha/Invert";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\InvertAlphaFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */