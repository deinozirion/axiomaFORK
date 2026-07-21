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
/*    */ public class CrystallizeFilter
/*    */   extends CellularFilter
/*    */ {
/* 25 */   private float edgeThickness = 0.4F;
/*    */   private boolean fadeEdges = false;
/* 27 */   private int edgeColor = -16777216;
/*    */   
/*    */   public CrystallizeFilter() {
/* 30 */     setScale(16.0F);
/* 31 */     setRandomness(0.0F);
/*    */   }
/*    */   
/*    */   public void setEdgeThickness(float edgeThickness) {
/* 35 */     this.edgeThickness = edgeThickness;
/*    */   }
/*    */   
/*    */   public float getEdgeThickness() {
/* 39 */     return this.edgeThickness;
/*    */   }
/*    */   
/*    */   public void setFadeEdges(boolean fadeEdges) {
/* 43 */     this.fadeEdges = fadeEdges;
/*    */   }
/*    */   
/*    */   public boolean getFadeEdges() {
/* 47 */     return this.fadeEdges;
/*    */   }
/*    */   
/*    */   public void setEdgeColor(int edgeColor) {
/* 51 */     this.edgeColor = edgeColor;
/*    */   }
/*    */   
/*    */   public int getEdgeColor() {
/* 55 */     return this.edgeColor;
/*    */   }
/*    */   
/*    */   public int getPixel(int x, int y, int[] inPixels, int width, int height) {
/* 59 */     float nx = this.m00 * x + this.m01 * y;
/* 60 */     float ny = this.m10 * x + this.m11 * y;
/* 61 */     nx /= this.scale;
/* 62 */     ny /= this.scale * this.stretch;
/* 63 */     nx += 1000.0F;
/* 64 */     ny += 1000.0F;
/* 65 */     float f = evaluate(nx, ny);
/*    */     
/* 67 */     float f1 = (this.results[0]).distance;
/* 68 */     float f2 = (this.results[1]).distance;
/* 69 */     int srcx = ImageMath.clamp((int)(((this.results[0]).x - 1000.0F) * this.scale), 0, width - 1);
/* 70 */     int srcy = ImageMath.clamp((int)(((this.results[0]).y - 1000.0F) * this.scale), 0, height - 1);
/* 71 */     int v = inPixels[srcy * width + srcx];
/* 72 */     f = (f2 - f1) / this.edgeThickness;
/* 73 */     f = ImageMath.smoothStep(0.0F, this.edgeThickness, f);
/* 74 */     if (this.fadeEdges) {
/* 75 */       srcx = ImageMath.clamp((int)(((this.results[1]).x - 1000.0F) * this.scale), 0, width - 1);
/* 76 */       srcy = ImageMath.clamp((int)(((this.results[1]).y - 1000.0F) * this.scale), 0, height - 1);
/* 77 */       int v2 = inPixels[srcy * width + srcx];
/* 78 */       v2 = ImageMath.mixColors(0.5F, v2, v);
/* 79 */       v = ImageMath.mixColors(f, v2, v);
/*    */     } else {
/* 81 */       v = ImageMath.mixColors(f, this.edgeColor, v);
/* 82 */     }  return v;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 86 */     return "Stylize/Crystallize...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CrystallizeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */