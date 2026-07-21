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
/*     */ public class SphereFilter
/*     */   extends TransformFilter
/*     */ {
/*     */   static final long serialVersionUID = -8148404526162968279L;
/*  27 */   private float a = 0.0F;
/*  28 */   private float b = 0.0F;
/*  29 */   private float a2 = 0.0F;
/*  30 */   private float b2 = 0.0F;
/*  31 */   private float centreX = 0.5F;
/*  32 */   private float centreY = 0.5F;
/*  33 */   private float refractionIndex = 1.5F;
/*     */   
/*     */   private float icentreX;
/*     */   private float icentreY;
/*     */   
/*     */   public SphereFilter() {
/*  39 */     setEdgeAction(1);
/*  40 */     setRadius(100.0F);
/*     */   }
/*     */   
/*     */   public void setRefractionIndex(float refractionIndex) {
/*  44 */     this.refractionIndex = refractionIndex;
/*     */   }
/*     */   
/*     */   public float getRefractionIndex() {
/*  48 */     return this.refractionIndex;
/*     */   }
/*     */   
/*     */   public void setRadius(float r) {
/*  52 */     this.a = r;
/*  53 */     this.b = r;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/*  57 */     return this.a;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  61 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  65 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  69 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  73 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/*  77 */     this.centreX = (float)centre.getX();
/*  78 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/*  82 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  86 */     int width = src.getWidth();
/*  87 */     int height = src.getHeight();
/*  88 */     this.icentreX = width * this.centreX;
/*  89 */     this.icentreY = height * this.centreY;
/*  90 */     if (this.a == 0.0F)
/*  91 */       this.a = (width / 2); 
/*  92 */     if (this.b == 0.0F)
/*  93 */       this.b = (height / 2); 
/*  94 */     this.a2 = this.a * this.a;
/*  95 */     this.b2 = this.b * this.b;
/*  96 */     return super.filter(src, dst);
/*     */   }
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 100 */     float dx = x - this.icentreX;
/* 101 */     float dy = y - this.icentreY;
/* 102 */     float x2 = dx * dx;
/* 103 */     float y2 = dy * dy;
/* 104 */     if (y2 >= this.b2 - this.b2 * x2 / this.a2) {
/* 105 */       out[0] = x;
/* 106 */       out[1] = y;
/*     */     } else {
/* 108 */       float rRefraction = 1.0F / this.refractionIndex;
/*     */       
/* 110 */       float z = (float)Math.sqrt(((1.0F - x2 / this.a2 - y2 / this.b2) * this.a * this.b));
/* 111 */       float z2 = z * z;
/*     */       
/* 113 */       float xAngle = (float)Math.acos(dx / Math.sqrt((x2 + z2)));
/* 114 */       float angle1 = 1.5707964F - xAngle;
/* 115 */       float angle2 = (float)Math.asin(Math.sin(angle1) * rRefraction);
/* 116 */       angle2 = 1.5707964F - xAngle - angle2;
/* 117 */       out[0] = x - (float)Math.tan(angle2) * z;
/*     */       
/* 119 */       float yAngle = (float)Math.acos(dy / Math.sqrt((y2 + z2)));
/* 120 */       angle1 = 1.5707964F - yAngle;
/* 121 */       angle2 = (float)Math.asin(Math.sin(angle1) * rRefraction);
/* 122 */       angle2 = 1.5707964F - yAngle - angle2;
/* 123 */       out[1] = y - (float)Math.tan(angle2) * z;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 128 */     return "Distort/Sphere...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SphereFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */