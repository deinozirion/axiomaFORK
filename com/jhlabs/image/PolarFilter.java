/*     */ package com.jhlabs.image;
/*     */ 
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
/*     */ public class PolarFilter
/*     */   extends TransformFilter
/*     */ {
/*     */   public static final int RECT_TO_POLAR = 0;
/*     */   public static final int POLAR_TO_RECT = 1;
/*     */   public static final int INVERT_IN_CIRCLE = 2;
/*     */   private int type;
/*     */   private float width;
/*     */   private float height;
/*     */   private float centreX;
/*     */   private float centreY;
/*     */   private float radius;
/*     */   
/*     */   public PolarFilter() {
/*  34 */     this(0);
/*     */   }
/*     */   
/*     */   public PolarFilter(int type) {
/*  38 */     this.type = type;
/*  39 */     setEdgeAction(1);
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  43 */     this.width = src.getWidth();
/*  44 */     this.height = src.getHeight();
/*  45 */     this.centreX = this.width / 2.0F;
/*  46 */     this.centreY = this.height / 2.0F;
/*  47 */     this.radius = Math.max(this.centreY, this.centreX);
/*  48 */     return super.filter(src, dst);
/*     */   }
/*     */   
/*     */   public void setType(int type) {
/*  52 */     this.type = type;
/*     */   }
/*     */   
/*     */   public int getType() {
/*  56 */     return this.type;
/*     */   }
/*     */   
/*     */   private float sqr(float x) {
/*  60 */     return x * x;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/*  66 */     float theta, t, m, theta2, nx, ny, dx, dy, distance2, r = 0.0F;
/*     */     
/*  68 */     switch (this.type) {
/*     */       case 0:
/*  70 */         theta = 0.0F;
/*  71 */         if (x >= this.centreX) {
/*  72 */           if (y > this.centreY) {
/*  73 */             theta = 3.1415927F - (float)Math.atan(((x - this.centreX) / (y - this.centreY)));
/*  74 */             r = (float)Math.sqrt((sqr(x - this.centreX) + sqr(y - this.centreY)));
/*  75 */           } else if (y < this.centreY) {
/*  76 */             theta = (float)Math.atan(((x - this.centreX) / (this.centreY - y)));
/*  77 */             r = (float)Math.sqrt((sqr(x - this.centreX) + sqr(this.centreY - y)));
/*     */           } else {
/*  79 */             theta = 1.5707964F;
/*  80 */             r = x - this.centreX;
/*     */           } 
/*  82 */         } else if (x < this.centreX) {
/*  83 */           if (y < this.centreY) {
/*  84 */             theta = 6.2831855F - (float)Math.atan(((this.centreX - x) / (this.centreY - y)));
/*  85 */             r = (float)Math.sqrt((sqr(this.centreX - x) + sqr(this.centreY - y)));
/*  86 */           } else if (y > this.centreY) {
/*  87 */             theta = 3.1415927F + (float)Math.atan(((this.centreX - x) / (y - this.centreY)));
/*  88 */             r = (float)Math.sqrt((sqr(this.centreX - x) + sqr(y - this.centreY)));
/*     */           } else {
/*  90 */             theta = 4.712389F;
/*  91 */             r = this.centreX - x;
/*     */           } 
/*     */         } 
/*  94 */         if (x != this.centreX) {
/*  95 */           m = Math.abs((y - this.centreY) / (x - this.centreX));
/*     */         } else {
/*  97 */           m = 0.0F;
/*     */         } 
/*  99 */         if (m <= this.height / this.width) {
/* 100 */           if (x == this.centreX) {
/* 101 */             float xmax = 0.0F;
/* 102 */             float ymax = this.centreY;
/*     */           } else {
/* 104 */             float xmax = this.centreX;
/* 105 */             float ymax = m * xmax;
/*     */           } 
/*     */         } else {
/* 108 */           float ymax = this.centreY;
/* 109 */           float xmax = ymax / m;
/*     */         } 
/*     */         
/* 112 */         out[0] = this.width - 1.0F - (this.width - 1.0F) / 6.2831855F * theta;
/* 113 */         out[1] = this.height * r / this.radius;
/*     */         break;
/*     */       case 1:
/* 116 */         theta = x / this.width * 6.2831855F;
/*     */ 
/*     */         
/* 119 */         if (theta >= 4.712389F) {
/* 120 */           theta2 = 6.2831855F - theta;
/* 121 */         } else if (theta >= 3.1415927F) {
/* 122 */           theta2 = theta - 3.1415927F;
/* 123 */         } else if (theta >= 1.5707964F) {
/* 124 */           theta2 = 3.1415927F - theta;
/*     */         } else {
/* 126 */           theta2 = theta;
/*     */         } 
/* 128 */         t = (float)Math.tan(theta2);
/* 129 */         if (t != 0.0F) {
/* 130 */           m = 1.0F / t;
/*     */         } else {
/* 132 */           m = 0.0F;
/*     */         } 
/* 134 */         if (m <= this.height / this.width) {
/* 135 */           if (theta2 == 0.0F) {
/* 136 */             float f1 = 0.0F;
/* 137 */             float f2 = this.centreY;
/*     */           } else {
/* 139 */             float xmax = this.centreX;
/* 140 */             float ymax = m * xmax;
/*     */           } 
/*     */         } else {
/* 143 */           float ymax = this.centreY;
/* 144 */           float xmax = ymax / m;
/*     */         } 
/*     */         
/* 147 */         r = this.radius * y / this.height;
/*     */         
/* 149 */         nx = -r * (float)Math.sin(theta2);
/* 150 */         ny = r * (float)Math.cos(theta2);
/*     */         
/* 152 */         if (theta >= 4.712389F) {
/* 153 */           out[0] = this.centreX - nx;
/* 154 */           out[1] = this.centreY - ny; break;
/* 155 */         }  if (theta >= Math.PI) {
/* 156 */           out[0] = this.centreX - nx;
/* 157 */           out[1] = this.centreY + ny; break;
/* 158 */         }  if (theta >= 1.5707963267948966D) {
/* 159 */           out[0] = this.centreX + nx;
/* 160 */           out[1] = this.centreY + ny; break;
/*     */         } 
/* 162 */         out[0] = this.centreX + nx;
/* 163 */         out[1] = this.centreY - ny;
/*     */         break;
/*     */       
/*     */       case 2:
/* 167 */         dx = x - this.centreX;
/* 168 */         dy = y - this.centreY;
/* 169 */         distance2 = dx * dx + dy * dy;
/* 170 */         out[0] = this.centreX + this.centreX * this.centreX * dx / distance2;
/* 171 */         out[1] = this.centreY + this.centreY * this.centreY * dy / distance2;
/*     */         break;
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 177 */     return "Distort/Polar Coordinates...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\PolarFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */