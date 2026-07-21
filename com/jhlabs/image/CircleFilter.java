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
/*     */ public class CircleFilter
/*     */   extends TransformFilter
/*     */ {
/*  25 */   private float radius = 10.0F;
/*  26 */   private float height = 20.0F;
/*  27 */   private float angle = 0.0F;
/*  28 */   private float spreadAngle = 3.1415927F;
/*  29 */   private float centreX = 0.5F;
/*  30 */   private float centreY = 0.5F;
/*     */   
/*     */   private float icentreX;
/*     */   private float icentreY;
/*     */   private float iWidth;
/*     */   private float iHeight;
/*     */   
/*     */   public CircleFilter() {
/*  38 */     setEdgeAction(0);
/*     */   }
/*     */   
/*     */   public void setHeight(float height) {
/*  42 */     this.height = height;
/*     */   }
/*     */   
/*     */   public float getHeight() {
/*  46 */     return this.height;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  50 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  54 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setSpreadAngle(float spreadAngle) {
/*  58 */     this.spreadAngle = spreadAngle;
/*     */   }
/*     */   
/*     */   public float getSpreadAngle() {
/*  62 */     return this.spreadAngle;
/*     */   }
/*     */   
/*     */   public void setRadius(float r) {
/*  66 */     this.radius = r;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/*  70 */     return this.radius;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  74 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  78 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  82 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  86 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/*  90 */     this.centreX = (float)centre.getX();
/*  91 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/*  95 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  99 */     this.iWidth = src.getWidth();
/* 100 */     this.iHeight = src.getHeight();
/* 101 */     this.icentreX = this.iWidth * this.centreX;
/* 102 */     this.icentreY = this.iHeight * this.centreY;
/* 103 */     this.iWidth--;
/* 104 */     return super.filter(src, dst);
/*     */   }
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 108 */     float dx = x - this.icentreX;
/* 109 */     float dy = y - this.icentreY;
/* 110 */     float theta = (float)Math.atan2(-dy, -dx) + this.angle;
/* 111 */     float r = (float)Math.sqrt((dx * dx + dy * dy));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     theta = ImageMath.mod(theta, 6.2831855F);
/*     */     
/* 120 */     out[0] = this.iWidth * theta / (this.spreadAngle + 1.0E-5F);
/* 121 */     out[1] = this.iHeight * (1.0F - (r - this.radius) / (this.height + 1.0E-5F));
/*     */   }
/*     */   
/*     */   public String toString() {
/* 125 */     return "Distort/Circle...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CircleFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */