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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TwirlFilter
/*     */   extends TransformFilter
/*     */ {
/*     */   static final long serialVersionUID = 1550445062822803342L;
/*  32 */   private float angle = 0.0F;
/*  33 */   private float centreX = 0.5F;
/*  34 */   private float centreY = 0.5F;
/*  35 */   private float radius = 100.0F;
/*     */   
/*  37 */   private float radius2 = 0.0F;
/*     */   
/*     */   private float icentreX;
/*     */   
/*     */   private float icentreY;
/*     */ 
/*     */   
/*     */   public TwirlFilter() {
/*  45 */     setEdgeAction(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAngle(float angle) {
/*  53 */     this.angle = angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAngle() {
/*  61 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  65 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  69 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  73 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  77 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/*  81 */     this.centreX = (float)centre.getX();
/*  82 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/*  86 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public void setRadius(float radius) {
/*  90 */     this.radius = radius;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/*  94 */     return this.radius;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  98 */     this.icentreX = src.getWidth() * this.centreX;
/*  99 */     this.icentreY = src.getHeight() * this.centreY;
/* 100 */     if (this.radius == 0.0F)
/* 101 */       this.radius = Math.min(this.icentreX, this.icentreY); 
/* 102 */     this.radius2 = this.radius * this.radius;
/* 103 */     return super.filter(src, dst);
/*     */   }
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 107 */     float dx = x - this.icentreX;
/* 108 */     float dy = y - this.icentreY;
/* 109 */     float distance = dx * dx + dy * dy;
/* 110 */     if (distance > this.radius2) {
/* 111 */       out[0] = x;
/* 112 */       out[1] = y;
/*     */     } else {
/* 114 */       distance = (float)Math.sqrt(distance);
/* 115 */       float a = (float)Math.atan2(dy, dx) + this.angle * (this.radius - distance) / this.radius;
/* 116 */       out[0] = this.icentreX + distance * (float)Math.cos(a);
/* 117 */       out[1] = this.icentreY + distance * (float)Math.sin(a);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 122 */     return "Distort/Twirl...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\TwirlFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */