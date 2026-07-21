/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Noise;
/*     */ import java.awt.geom.Point2D;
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
/*     */ public class FlareFilter
/*     */   extends PointFilter
/*     */ {
/*  29 */   private int rays = 50;
/*     */   private float radius;
/*  31 */   private float baseAmount = 1.0F;
/*  32 */   private float ringAmount = 0.2F;
/*  33 */   private float rayAmount = 0.1F;
/*  34 */   private int color = -1;
/*     */   private int width;
/*  36 */   private float centreX = 0.5F, centreY = 0.5F; private int height;
/*  37 */   private float ringWidth = 1.6F;
/*     */   
/*  39 */   private float linear = 0.03F;
/*  40 */   private float gauss = 0.006F;
/*  41 */   private float mix = 0.5F;
/*  42 */   private float falloff = 6.0F;
/*     */   private float sigma;
/*     */   private float icentreX;
/*     */   private float icentreY;
/*     */   
/*     */   public FlareFilter() {
/*  48 */     setRadius(50.0F);
/*     */   }
/*     */   
/*     */   public void setColor(int color) {
/*  52 */     this.color = color;
/*     */   }
/*     */   
/*     */   public int getColor() {
/*  56 */     return this.color;
/*     */   }
/*     */   
/*     */   public void setRingWidth(float ringWidth) {
/*  60 */     this.ringWidth = ringWidth;
/*     */   }
/*     */   
/*     */   public float getRingWidth() {
/*  64 */     return this.ringWidth;
/*     */   }
/*     */   
/*     */   public void setBaseAmount(float baseAmount) {
/*  68 */     this.baseAmount = baseAmount;
/*     */   }
/*     */   
/*     */   public float getBaseAmount() {
/*  72 */     return this.baseAmount;
/*     */   }
/*     */   
/*     */   public void setRingAmount(float ringAmount) {
/*  76 */     this.ringAmount = ringAmount;
/*     */   }
/*     */   
/*     */   public float getRingAmount() {
/*  80 */     return this.ringAmount;
/*     */   }
/*     */   
/*     */   public void setRayAmount(float rayAmount) {
/*  84 */     this.rayAmount = rayAmount;
/*     */   }
/*     */   
/*     */   public float getRayAmount() {
/*  88 */     return this.rayAmount;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/*  92 */     this.centreX = (float)centre.getX();
/*  93 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/*  97 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public void setRadius(float radius) {
/* 101 */     this.radius = radius;
/* 102 */     this.sigma = radius / 3.0F;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/* 106 */     return this.radius;
/*     */   }
/*     */   
/*     */   public void setDimensions(int width, int height) {
/* 110 */     this.width = width;
/* 111 */     this.height = height;
/* 112 */     this.icentreX = this.centreX * width;
/* 113 */     this.icentreY = this.centreY * height;
/* 114 */     super.setDimensions(width, height);
/*     */   }
/*     */   
/*     */   public int filterRGB(int x, int y, int rgb) {
/* 118 */     float ring, dx = x - this.icentreX;
/* 119 */     float dy = y - this.icentreY;
/* 120 */     float distance = (float)Math.sqrt((dx * dx + dy * dy));
/* 121 */     float a = (float)Math.exp((-distance * distance * this.gauss)) * this.mix + (float)Math.exp((-distance * this.linear)) * (1.0F - this.mix);
/*     */ 
/*     */     
/* 124 */     a *= this.baseAmount;
/*     */     
/* 126 */     if (distance > this.radius + this.ringWidth) {
/* 127 */       a = ImageMath.lerp((distance - this.radius + this.ringWidth) / this.falloff, a, 0.0F);
/*     */     }
/* 129 */     if (distance < this.radius - this.ringWidth || distance > this.radius + this.ringWidth) {
/* 130 */       ring = 0.0F;
/*     */     } else {
/* 132 */       ring = Math.abs(distance - this.radius) / this.ringWidth;
/* 133 */       ring = 1.0F - ring * ring * (3.0F - 2.0F * ring);
/* 134 */       ring *= this.ringAmount;
/*     */     } 
/*     */     
/* 137 */     a += ring;
/*     */     
/* 139 */     float angle = (float)Math.atan2(dx, dy) + 3.1415927F;
/* 140 */     angle = (ImageMath.mod(angle / 3.1415927F * 17.0F + 1.0F + Noise.noise1(angle * 10.0F), 1.0F) - 0.5F) * 2.0F;
/* 141 */     angle = Math.abs(angle);
/* 142 */     angle = (float)Math.pow(angle, 5.0D);
/*     */     
/* 144 */     float b = this.rayAmount * angle / (1.0F + distance * 0.1F);
/* 145 */     a += b;
/*     */     
/* 147 */     a = ImageMath.clamp(a, 0.0F, 1.0F);
/* 148 */     return ImageMath.mixColors(a, rgb, this.color);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 152 */     return "Stylize/Flare...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\FlareFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */