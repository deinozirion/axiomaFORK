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
/*     */ 
/*     */ public class KaleidoscopeFilter
/*     */   extends TransformFilter
/*     */ {
/*  28 */   private float angle = 0.0F;
/*  29 */   private float angle2 = 0.0F;
/*  30 */   private float centreX = 0.5F;
/*  31 */   private float centreY = 0.5F;
/*  32 */   private int sides = 3;
/*  33 */   private float radius = 0.0F;
/*     */ 
/*     */   
/*     */   private float icentreX;
/*     */   
/*     */   private float icentreY;
/*     */ 
/*     */   
/*     */   public KaleidoscopeFilter() {
/*  42 */     setEdgeAction(1);
/*     */   }
/*     */   
/*     */   public void setSides(int sides) {
/*  46 */     this.sides = sides;
/*     */   }
/*     */   
/*     */   public int getSides() {
/*  50 */     return this.sides;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  54 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  58 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setAngle2(float angle2) {
/*  62 */     this.angle2 = angle2;
/*     */   }
/*     */   
/*     */   public float getAngle2() {
/*  66 */     return this.angle2;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  70 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  74 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  78 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  82 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/*  86 */     this.centreX = (float)centre.getX();
/*  87 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/*  91 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public void setRadius(float radius) {
/*  95 */     this.radius = radius;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/*  99 */     return this.radius;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 103 */     this.icentreX = src.getWidth() * this.centreX;
/* 104 */     this.icentreY = src.getHeight() * this.centreY;
/* 105 */     return super.filter(src, dst);
/*     */   }
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 109 */     double dx = (x - this.icentreX);
/* 110 */     double dy = (y - this.icentreY);
/* 111 */     double r = Math.sqrt(dx * dx + dy * dy);
/* 112 */     double theta = Math.atan2(dy, dx) - this.angle - this.angle2;
/* 113 */     theta = ImageMath.triangle((float)(theta / Math.PI * this.sides * 0.5D));
/* 114 */     if (this.radius != 0.0F) {
/* 115 */       double c = Math.cos(theta);
/* 116 */       double radiusc = this.radius / c;
/* 117 */       r = radiusc * ImageMath.triangle((float)(r / radiusc));
/*     */     } 
/* 119 */     theta += this.angle;
/*     */     
/* 121 */     out[0] = (float)(this.icentreX + r * Math.cos(theta));
/* 122 */     out[1] = (float)(this.icentreY + r * Math.sin(theta));
/*     */   }
/*     */   
/*     */   public String toString() {
/* 126 */     return "Distort/Kaleidoscope...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\KaleidoscopeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */