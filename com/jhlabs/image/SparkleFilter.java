/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.io.Serializable;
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
/*     */ public class SparkleFilter
/*     */   extends PointFilter
/*     */   implements Serializable
/*     */ {
/*     */   static final long serialVersionUID = 1692413049411710802L;
/*  26 */   private int rays = 50;
/*  27 */   private int radius = 25;
/*  28 */   private int amount = 50;
/*  29 */   private int color = -1;
/*  30 */   private int randomness = 25;
/*     */   private int width;
/*     */   private int height;
/*  33 */   private long seed = 371L; private int centreX; private int centreY;
/*     */   private float[] rayLengths;
/*  35 */   private Random randomNumbers = new Random();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(int color) {
/*  41 */     this.color = color;
/*     */   }
/*     */   
/*     */   public int getColor() {
/*  45 */     return this.color;
/*     */   }
/*     */   
/*     */   public void setRandomness(int randomness) {
/*  49 */     this.randomness = randomness;
/*     */   }
/*     */   
/*     */   public int getRandomness() {
/*  53 */     return this.randomness;
/*     */   }
/*     */   
/*     */   public void setAmount(int amount) {
/*  57 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public int getAmount() {
/*  61 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setRays(int rays) {
/*  65 */     this.rays = rays;
/*     */   }
/*     */   
/*     */   public int getRays() {
/*  69 */     return this.rays;
/*     */   }
/*     */   
/*     */   public void setRadius(int radius) {
/*  73 */     this.radius = radius;
/*     */   }
/*     */   
/*     */   public int getRadius() {
/*  77 */     return this.radius;
/*     */   }
/*     */   
/*     */   public void setDimensions(int width, int height) {
/*  81 */     this.width = width;
/*  82 */     this.height = height;
/*  83 */     this.centreX = width / 2;
/*  84 */     this.centreY = height / 2;
/*  85 */     super.setDimensions(width, height);
/*  86 */     this.randomNumbers.setSeed(this.seed);
/*  87 */     this.rayLengths = new float[this.rays];
/*  88 */     for (int i = 0; i < this.rays; i++)
/*  89 */       this.rayLengths[i] = this.radius + this.randomness / 100.0F * this.radius * (float)this.randomNumbers.nextGaussian(); 
/*     */   }
/*     */   
/*     */   public int filterRGB(int x, int y, int rgb) {
/*  93 */     float dx = (x - this.centreX);
/*  94 */     float dy = (y - this.centreY);
/*  95 */     float distance = dx * dx + dy * dy;
/*  96 */     float angle = (float)Math.atan2(dy, dx);
/*  97 */     float d = (angle + 3.1415927F) / 6.2831855F * this.rays;
/*  98 */     int i = (int)d;
/*  99 */     float f = d - i;
/*     */     
/* 101 */     if (this.radius != 0) {
/* 102 */       float length = ImageMath.lerp(f, this.rayLengths[i % this.rays], this.rayLengths[(i + 1) % this.rays]);
/* 103 */       float g = length * length / (distance + 1.0E-4F);
/* 104 */       g = (float)Math.pow(g, (100 - this.amount) / 50.0D);
/* 105 */       f -= 0.5F;
/*     */       
/* 107 */       f = 1.0F - f * f;
/* 108 */       f *= g;
/*     */     } 
/* 110 */     f = ImageMath.clamp(f, 0.0F, 1.0F);
/* 111 */     return ImageMath.mixColors(f, rgb, this.color);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 115 */     return "Stylize/Sparkle...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SparkleFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */