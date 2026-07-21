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
/*    */ 
/*    */ public class FillFilter
/*    */   extends PointFilter
/*    */ {
/*    */   private int fillColor;
/*    */   
/*    */   public FillFilter() {
/* 31 */     this(-16777216);
/*    */   }
/*    */   
/*    */   public FillFilter(int color) {
/* 35 */     this.fillColor = color;
/*    */   }
/*    */   
/*    */   public void setFillColor(int fillColor) {
/* 39 */     this.fillColor = fillColor;
/*    */   }
/*    */   
/*    */   public int getFillColor() {
/* 43 */     return this.fillColor;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 47 */     return this.fillColor;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\FillFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */