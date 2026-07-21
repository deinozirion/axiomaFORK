/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.util.Random;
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
/*    */ public class DissolveFilter
/*    */   extends PointFilter
/*    */ {
/* 27 */   private float density = 1.0F;
/* 28 */   private float softness = 0.0F;
/*    */ 
/*    */   
/*    */   private float minDensity;
/*    */ 
/*    */   
/*    */   private float maxDensity;
/*    */   
/*    */   private Random randomNumbers;
/*    */ 
/*    */   
/*    */   public void setDensity(float density) {
/* 40 */     this.density = density;
/*    */   }
/*    */   
/*    */   public float getDensity() {
/* 44 */     return this.density;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setSoftness(float softness) {
/* 52 */     this.softness = softness;
/*    */   }
/*    */   
/*    */   public float getSoftness() {
/* 56 */     return this.softness;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 60 */     float d = (1.0F - this.density) * (1.0F + this.softness);
/* 61 */     this.minDensity = d - this.softness;
/* 62 */     this.maxDensity = d;
/* 63 */     this.randomNumbers = new Random(0L);
/* 64 */     return super.filter(src, dst);
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 68 */     int a = rgb >> 24 & 0xFF;
/* 69 */     float v = this.randomNumbers.nextFloat();
/* 70 */     float f = ImageMath.smoothStep(this.minDensity, this.maxDensity, v);
/* 71 */     return (int)(a * f) << 24 | rgb & 0xFFFFFF;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 75 */     return "Stylize/Dissolve...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\DissolveFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */