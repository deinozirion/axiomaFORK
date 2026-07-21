/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.io.Serializable;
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
/*    */ public class ThresholdFilter
/*    */   extends PointFilter
/*    */   implements Serializable
/*    */ {
/*    */   static final long serialVersionUID = -1899610620205446828L;
/*    */   private int lowerThreshold;
/*    */   private int lowerThreshold3;
/*    */   private int upperThreshold;
/*    */   private int upperThreshold3;
/* 29 */   private int white = 16777215;
/* 30 */   private int black = 0;
/*    */   
/*    */   public ThresholdFilter() {
/* 33 */     this(127);
/*    */   }
/*    */   
/*    */   public ThresholdFilter(int t) {
/* 37 */     setLowerThreshold(t);
/* 38 */     setUpperThreshold(t);
/*    */   }
/*    */   
/*    */   public void setLowerThreshold(int lowerThreshold) {
/* 42 */     this.lowerThreshold = lowerThreshold;
/* 43 */     this.lowerThreshold3 = lowerThreshold * 3;
/*    */   }
/*    */   
/*    */   public int getLowerThreshold() {
/* 47 */     return this.lowerThreshold;
/*    */   }
/*    */   
/*    */   public void setUpperThreshold(int upperThreshold) {
/* 51 */     this.upperThreshold = upperThreshold;
/* 52 */     this.upperThreshold3 = upperThreshold * 3;
/*    */   }
/*    */   
/*    */   public int getUpperThreshold() {
/* 56 */     return this.upperThreshold;
/*    */   }
/*    */   
/*    */   public void setWhite(int white) {
/* 60 */     this.white = white;
/*    */   }
/*    */   
/*    */   public int getWhite() {
/* 64 */     return this.white;
/*    */   }
/*    */   
/*    */   public void setBlack(int black) {
/* 68 */     this.black = black;
/*    */   }
/*    */   
/*    */   public int getBlack() {
/* 72 */     return this.black;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 76 */     int a = rgb & 0xFF000000;
/* 77 */     int r = rgb >> 16 & 0xFF;
/* 78 */     int g = rgb >> 8 & 0xFF;
/* 79 */     int b = rgb & 0xFF;
/* 80 */     int l = r + g + b;
/* 81 */     if (l < this.lowerThreshold3)
/* 82 */       return a | this.black; 
/* 83 */     if (l > this.upperThreshold3)
/* 84 */       return a | this.white; 
/* 85 */     return rgb;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 89 */     return "Stylize/Threshold...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ThresholdFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */