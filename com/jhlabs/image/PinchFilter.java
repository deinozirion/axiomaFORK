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
/*     */ public class PinchFilter
/*     */   extends TransformFilter
/*     */ {
/*  25 */   private float angle = 0.0F;
/*  26 */   private float centreX = 0.5F;
/*  27 */   private float centreY = 0.5F;
/*  28 */   private float radius = 100.0F;
/*  29 */   private float amount = 0.5F;
/*     */   
/*  31 */   private float radius2 = 0.0F;
/*     */ 
/*     */   
/*     */   private float icentreX;
/*     */ 
/*     */   
/*     */   private float icentreY;
/*     */   
/*     */   private float width;
/*     */   
/*     */   private float height;
/*     */ 
/*     */   
/*     */   public void setAngle(float angle) {
/*  45 */     this.angle = angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAngle() {
/*  53 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  57 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  61 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  65 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  69 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/*  73 */     this.centreX = (float)centre.getX();
/*  74 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/*  78 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public void setRadius(float radius) {
/*  82 */     this.radius = radius;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/*  86 */     return this.radius;
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/*  90 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  94 */     return this.amount;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  98 */     this.width = src.getWidth();
/*  99 */     this.height = src.getHeight();
/* 100 */     this.icentreX = this.width * this.centreX;
/* 101 */     this.icentreY = this.height * this.centreY;
/* 102 */     if (this.radius == 0.0F)
/* 103 */       this.radius = Math.min(this.icentreX, this.icentreY); 
/* 104 */     this.radius2 = this.radius * this.radius;
/* 105 */     return super.filter(src, dst);
/*     */   }
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 109 */     float dx = x - this.icentreX;
/* 110 */     float dy = y - this.icentreY;
/* 111 */     float distance = dx * dx + dy * dy;
/*     */     
/* 113 */     if (distance > this.radius2 || distance == 0.0F) {
/* 114 */       out[0] = x;
/* 115 */       out[1] = y;
/*     */     } else {
/* 117 */       float d = (float)Math.sqrt((distance / this.radius2));
/* 118 */       float t = (float)Math.pow(Math.sin(1.5707963267948966D * d), -this.amount);
/*     */       
/* 120 */       dx *= t;
/* 121 */       dy *= t;
/*     */       
/* 123 */       float e = 1.0F - d;
/* 124 */       float a = this.angle * e * e;
/*     */       
/* 126 */       float s = (float)Math.sin(a);
/* 127 */       float c = (float)Math.cos(a);
/*     */       
/* 129 */       out[0] = this.icentreX + c * dx - s * dy;
/* 130 */       out[1] = this.icentreY + s * dx + c * dy;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 135 */     return "Distort/Pinch...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\PinchFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */