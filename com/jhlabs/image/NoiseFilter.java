/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NoiseFilter
/*     */   extends PointFilter
/*     */ {
/*     */   public static final int GAUSSIAN = 0;
/*     */   public static final int UNIFORM = 1;
/*  30 */   private int amount = 25;
/*  31 */   private int distribution = 1;
/*     */   private boolean monochrome = false;
/*  33 */   private float density = 1.0F;
/*  34 */   private Random randomNumbers = new Random();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAmount(int amount) {
/*  40 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public int getAmount() {
/*  44 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setDistribution(int distribution) {
/*  48 */     this.distribution = distribution;
/*     */   }
/*     */   
/*     */   public int getDistribution() {
/*  52 */     return this.distribution;
/*     */   }
/*     */   
/*     */   public void setMonochrome(boolean monochrome) {
/*  56 */     this.monochrome = monochrome;
/*     */   }
/*     */   
/*     */   public boolean getMonochrome() {
/*  60 */     return this.monochrome;
/*     */   }
/*     */   
/*     */   public void setDensity(float density) {
/*  64 */     this.density = density;
/*     */   }
/*     */   
/*     */   public float getDensity() {
/*  68 */     return this.density;
/*     */   }
/*     */   
/*     */   private int random(int x) {
/*  72 */     x += (int)(((this.distribution == 0) ? this.randomNumbers.nextGaussian() : (2.0F * this.randomNumbers.nextFloat() - 1.0F)) * this.amount);
/*  73 */     if (x < 0) {
/*  74 */       x = 0;
/*  75 */     } else if (x > 255) {
/*  76 */       x = 255;
/*  77 */     }  return x;
/*     */   }
/*     */   
/*     */   public int filterRGB(int x, int y, int rgb) {
/*  81 */     if (this.randomNumbers.nextFloat() <= this.density) {
/*  82 */       int a = rgb & 0xFF000000;
/*  83 */       int r = rgb >> 16 & 0xFF;
/*  84 */       int g = rgb >> 8 & 0xFF;
/*  85 */       int b = rgb & 0xFF;
/*  86 */       if (this.monochrome) {
/*  87 */         int n = (int)(((this.distribution == 0) ? this.randomNumbers.nextGaussian() : (2.0F * this.randomNumbers.nextFloat() - 1.0F)) * this.amount);
/*  88 */         r = PixelUtils.clamp(r + n);
/*  89 */         g = PixelUtils.clamp(g + n);
/*  90 */         b = PixelUtils.clamp(b + n);
/*     */       } else {
/*  92 */         r = random(r);
/*  93 */         g = random(g);
/*  94 */         b = random(b);
/*     */       } 
/*  96 */       return a | r << 16 | g << 8 | b;
/*     */     } 
/*  98 */     return rgb;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 102 */     return "Stylize/Add Noise...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\NoiseFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */