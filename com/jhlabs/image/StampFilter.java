/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.image.BufferedImage;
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
/*    */ public class StampFilter
/*    */   extends PointFilter
/*    */ {
/*    */   private float threshold;
/* 24 */   private float softness = 0.0F;
/* 25 */   protected float radius = 5.0F;
/*    */   private float lowerThreshold3;
/*    */   private float upperThreshold3;
/* 28 */   private int white = -1;
/* 29 */   private int black = -16777216;
/*    */   
/*    */   public StampFilter() {
/* 32 */     this(0.5F);
/*    */   }
/*    */   
/*    */   public StampFilter(float threshold) {
/* 36 */     setThreshold(threshold);
/*    */   }
/*    */   
/*    */   public void setRadius(float radius) {
/* 40 */     this.radius = radius;
/*    */   }
/*    */   
/*    */   public float getRadius() {
/* 44 */     return this.radius;
/*    */   }
/*    */   
/*    */   public void setThreshold(float threshold) {
/* 48 */     this.threshold = threshold;
/*    */   }
/*    */   
/*    */   public float getThreshold() {
/* 52 */     return this.threshold;
/*    */   }
/*    */   
/*    */   public void setSoftness(float softness) {
/* 56 */     this.softness = softness;
/*    */   }
/*    */   
/*    */   public float getSoftness() {
/* 60 */     return this.softness;
/*    */   }
/*    */   
/*    */   public void setWhite(int white) {
/* 64 */     this.white = white;
/*    */   }
/*    */   
/*    */   public int getWhite() {
/* 68 */     return this.white;
/*    */   }
/*    */   
/*    */   public void setBlack(int black) {
/* 72 */     this.black = black;
/*    */   }
/*    */   
/*    */   public int getBlack() {
/* 76 */     return this.black;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 80 */     dst = (new GaussianFilter((int)this.radius)).filter(src, null);
/* 81 */     this.lowerThreshold3 = 765.0F * (this.threshold - this.softness * 0.5F);
/* 82 */     this.upperThreshold3 = 765.0F * (this.threshold + this.softness * 0.5F);
/* 83 */     return super.filter(dst, dst);
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 87 */     int a = rgb & 0xFF000000;
/* 88 */     int r = rgb >> 16 & 0xFF;
/* 89 */     int g = rgb >> 8 & 0xFF;
/* 90 */     int b = rgb & 0xFF;
/* 91 */     int l = r + g + b;
/* 92 */     float f = ImageMath.smoothStep(this.lowerThreshold3, this.upperThreshold3, l);
/* 93 */     return ImageMath.mixColors(f, this.black, this.white);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 97 */     return "Stylize/Stamp...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\StampFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */