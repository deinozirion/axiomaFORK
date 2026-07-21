/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.geom.Point2D;
/*     */ import java.awt.image.BufferedImage;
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
/*     */ public class WaterFilter
/*     */   extends TransformFilter
/*     */ {
/*     */   static final long serialVersionUID = 8789236343162990941L;
/*  28 */   private float wavelength = 16.0F;
/*  29 */   private float amplitude = 10.0F;
/*  30 */   private float phase = 0.0F;
/*  31 */   private float centreX = 0.5F;
/*  32 */   private float centreY = 0.5F;
/*  33 */   private float radius = 50.0F;
/*     */   
/*  35 */   private float radius2 = 0.0F;
/*     */   private float icentreX;
/*     */   private float icentreY;
/*     */   
/*     */   public WaterFilter() {
/*  40 */     setEdgeAction(1);
/*     */   }
/*     */   
/*     */   public void setWavelength(float wavelength) {
/*  44 */     this.wavelength = wavelength;
/*     */   }
/*     */   
/*     */   public float getWavelength() {
/*  48 */     return this.wavelength;
/*     */   }
/*     */   
/*     */   public void setAmplitude(float amplitude) {
/*  52 */     this.amplitude = amplitude;
/*     */   }
/*     */   
/*     */   public float getAmplitude() {
/*  56 */     return this.amplitude;
/*     */   }
/*     */   
/*     */   public void setPhase(float phase) {
/*  60 */     this.phase = phase;
/*     */   }
/*     */   
/*     */   public float getPhase() {
/*  64 */     return this.phase;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  68 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  72 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  76 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  80 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/*  84 */     this.centreX = (float)centre.getX();
/*  85 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/*  89 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public void setRadius(float radius) {
/*  93 */     this.radius = radius;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/*  97 */     return this.radius;
/*     */   }
/*     */   
/*     */   private boolean inside(int v, int a, int b) {
/* 101 */     return (a <= v && v <= b);
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 105 */     this.icentreX = src.getWidth() * this.centreX;
/* 106 */     this.icentreY = src.getHeight() * this.centreY;
/* 107 */     if (this.radius == 0.0F)
/* 108 */       this.radius = Math.min(this.icentreX, this.icentreY); 
/* 109 */     this.radius2 = this.radius * this.radius;
/* 110 */     return super.filter(src, dst);
/*     */   }
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 114 */     float dx = x - this.icentreX;
/* 115 */     float dy = y - this.icentreY;
/* 116 */     float distance2 = dx * dx + dy * dy;
/* 117 */     if (distance2 > this.radius2) {
/* 118 */       out[0] = x;
/* 119 */       out[1] = y;
/*     */     } else {
/* 121 */       float distance = (float)Math.sqrt(distance2);
/* 122 */       float amount = this.amplitude * (float)Math.sin((distance / this.wavelength * 6.2831855F - this.phase));
/* 123 */       amount *= (this.radius - distance) / this.radius;
/* 124 */       if (distance != 0.0F)
/* 125 */         amount *= this.wavelength / distance; 
/* 126 */       out[0] = x + dx * amount;
/* 127 */       out[1] = y + dy * amount;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 132 */     return "Distort/Water Ripples...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\WaterFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */