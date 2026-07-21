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
/*    */ public class LookupFilter
/*    */   extends PointFilter
/*    */ {
/* 27 */   private Colormap colormap = new Gradient();
/*    */   
/*    */   public LookupFilter() {
/* 30 */     this.canFilterIndexColorModel = true;
/*    */   }
/*    */   
/*    */   public LookupFilter(Colormap colormap) {
/* 34 */     this.canFilterIndexColorModel = true;
/* 35 */     this.colormap = colormap;
/*    */   }
/*    */   
/*    */   public void setColormap(Colormap colormap) {
/* 39 */     this.colormap = colormap;
/*    */   }
/*    */   
/*    */   public Colormap getColormap() {
/* 43 */     return this.colormap;
/*    */   }
/*    */ 
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 48 */     int r = rgb >> 16 & 0xFF;
/* 49 */     int g = rgb >> 8 & 0xFF;
/* 50 */     int b = rgb & 0xFF;
/* 51 */     rgb = (r + g + b) / 3;
/* 52 */     return this.colormap.getColor(rgb / 255.0F);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 56 */     return "Colors/Lookup...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\LookupFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */