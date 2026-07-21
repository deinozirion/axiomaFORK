/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Color;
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
/*    */ public class HSBAdjustFilter
/*    */   extends PointFilter
/*    */ {
/*    */   public float hFactor;
/*    */   public float sFactor;
/*    */   public float bFactor;
/* 25 */   private float[] hsb = new float[3];
/*    */   
/*    */   public HSBAdjustFilter() {
/* 28 */     this(0.0F, 0.0F, 0.0F);
/*    */   }
/*    */   
/*    */   public HSBAdjustFilter(float r, float g, float b) {
/* 32 */     this.hFactor = r;
/* 33 */     this.sFactor = g;
/* 34 */     this.bFactor = b;
/* 35 */     this.canFilterIndexColorModel = true;
/*    */   }
/*    */   
/*    */   public void setHFactor(float hFactor) {
/* 39 */     this.hFactor = hFactor;
/*    */   }
/*    */   
/*    */   public float getHFactor() {
/* 43 */     return this.hFactor;
/*    */   }
/*    */   
/*    */   public void setSFactor(float sFactor) {
/* 47 */     this.sFactor = sFactor;
/*    */   }
/*    */   
/*    */   public float getSFactor() {
/* 51 */     return this.sFactor;
/*    */   }
/*    */   
/*    */   public void setBFactor(float bFactor) {
/* 55 */     this.bFactor = bFactor;
/*    */   }
/*    */   
/*    */   public float getBFactor() {
/* 59 */     return this.bFactor;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 63 */     int a = rgb & 0xFF000000;
/* 64 */     int r = rgb >> 16 & 0xFF;
/* 65 */     int g = rgb >> 8 & 0xFF;
/* 66 */     int b = rgb & 0xFF;
/* 67 */     Color.RGBtoHSB(r, g, b, this.hsb);
/* 68 */     this.hsb[0] = this.hsb[0] + this.hFactor;
/* 69 */     while (this.hsb[0] < 0.0F)
/* 70 */       this.hsb[0] = (float)(this.hsb[0] + 6.283185307179586D); 
/* 71 */     this.hsb[1] = this.hsb[1] + this.sFactor;
/* 72 */     if (this.hsb[1] < 0.0F) {
/* 73 */       this.hsb[1] = 0.0F;
/* 74 */     } else if (this.hsb[1] > 1.0D) {
/* 75 */       this.hsb[1] = 1.0F;
/* 76 */     }  this.hsb[2] = this.hsb[2] + this.bFactor;
/* 77 */     if (this.hsb[2] < 0.0F) {
/* 78 */       this.hsb[2] = 0.0F;
/* 79 */     } else if (this.hsb[2] > 1.0D) {
/* 80 */       this.hsb[2] = 1.0F;
/* 81 */     }  rgb = Color.HSBtoRGB(this.hsb[0], this.hsb[1], this.hsb[2]);
/* 82 */     return a | rgb & 0xFFFFFF;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 86 */     return "Colors/Adjust HSB...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\HSBAdjustFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */