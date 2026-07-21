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
/*    */ public class ChannelMixFilter
/*    */   extends PointFilter
/*    */ {
/*    */   public int blueGreen;
/*    */   public int redBlue;
/*    */   public int greenRed;
/*    */   public int intoR;
/*    */   public int intoG;
/*    */   public int intoB;
/*    */   
/*    */   public ChannelMixFilter() {
/* 31 */     this.canFilterIndexColorModel = true;
/*    */   }
/*    */   
/*    */   public void setBlueGreen(int blueGreen) {
/* 35 */     this.blueGreen = blueGreen;
/*    */   }
/*    */   
/*    */   public int getBlueGreen() {
/* 39 */     return this.blueGreen;
/*    */   }
/*    */   
/*    */   public void setRedBlue(int redBlue) {
/* 43 */     this.redBlue = redBlue;
/*    */   }
/*    */   
/*    */   public int getRedBlue() {
/* 47 */     return this.redBlue;
/*    */   }
/*    */   
/*    */   public void setGreenRed(int greenRed) {
/* 51 */     this.greenRed = greenRed;
/*    */   }
/*    */   
/*    */   public int getGreenRed() {
/* 55 */     return this.greenRed;
/*    */   }
/*    */   
/*    */   public void setIntoR(int intoR) {
/* 59 */     this.intoR = intoR;
/*    */   }
/*    */   
/*    */   public int getIntoR() {
/* 63 */     return this.intoR;
/*    */   }
/*    */   
/*    */   public void setIntoG(int intoG) {
/* 67 */     this.intoG = intoG;
/*    */   }
/*    */   
/*    */   public int getIntoG() {
/* 71 */     return this.intoG;
/*    */   }
/*    */   
/*    */   public void setIntoB(int intoB) {
/* 75 */     this.intoB = intoB;
/*    */   }
/*    */   
/*    */   public int getIntoB() {
/* 79 */     return this.intoB;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 83 */     int a = rgb & 0xFF000000;
/* 84 */     int r = rgb >> 16 & 0xFF;
/* 85 */     int g = rgb >> 8 & 0xFF;
/* 86 */     int b = rgb & 0xFF;
/* 87 */     int nr = PixelUtils.clamp((this.intoR * (this.blueGreen * g + (255 - this.blueGreen) * b) / 255 + (255 - this.intoR) * r) / 255);
/* 88 */     int ng = PixelUtils.clamp((this.intoG * (this.redBlue * b + (255 - this.redBlue) * r) / 255 + (255 - this.intoG) * g) / 255);
/* 89 */     int nb = PixelUtils.clamp((this.intoB * (this.greenRed * r + (255 - this.greenRed) * g) / 255 + (255 - this.intoB) * b) / 255);
/* 90 */     return a | nr << 16 | ng << 8 | nb;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 94 */     return "Colors/Mix Channels...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ChannelMixFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */