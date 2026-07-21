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
/*    */ public class MapColorsFilter
/*    */   extends PointFilter
/*    */ {
/*    */   private int oldColor;
/*    */   private int newColor;
/*    */   
/*    */   public MapColorsFilter() {
/* 31 */     this(-1, -16777216);
/*    */   }
/*    */   
/*    */   public MapColorsFilter(int oldColor, int newColor) {
/* 35 */     this.canFilterIndexColorModel = true;
/* 36 */     this.oldColor = oldColor;
/* 37 */     this.newColor = newColor;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 41 */     if (rgb == this.oldColor)
/* 42 */       return this.newColor; 
/* 43 */     return rgb;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MapColorsFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */