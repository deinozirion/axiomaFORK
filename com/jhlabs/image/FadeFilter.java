/*     */ package com.jhlabs.image;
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
/*     */ public class FadeFilter
/*     */   extends PointFilter
/*     */ {
/*     */   private int width;
/*     */   private int height;
/*  26 */   private float angle = 0.0F;
/*  27 */   private float fadeStart = 1.0F;
/*  28 */   private float fadeWidth = 10.0F;
/*     */   private int sides;
/*     */   private boolean invert;
/*  31 */   private float m00 = 1.0F;
/*  32 */   private float m01 = 0.0F;
/*  33 */   private float m10 = 0.0F;
/*  34 */   private float m11 = 1.0F;
/*     */   
/*     */   public void setAngle(float angle) {
/*  37 */     this.angle = angle;
/*  38 */     float cos = (float)Math.cos(angle);
/*  39 */     float sin = (float)Math.sin(angle);
/*  40 */     this.m00 = cos;
/*  41 */     this.m01 = sin;
/*  42 */     this.m10 = -sin;
/*  43 */     this.m11 = cos;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  47 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setSides(int sides) {
/*  51 */     this.sides = sides;
/*     */   }
/*     */   
/*     */   public int getSides() {
/*  55 */     return this.sides;
/*     */   }
/*     */   
/*     */   public void setFadeStart(float fadeStart) {
/*  59 */     this.fadeStart = fadeStart;
/*     */   }
/*     */   
/*     */   public float getFadeStart() {
/*  63 */     return this.fadeStart;
/*     */   }
/*     */   
/*     */   public void setFadeWidth(float fadeWidth) {
/*  67 */     this.fadeWidth = fadeWidth;
/*     */   }
/*     */   
/*     */   public float getFadeWidth() {
/*  71 */     return this.fadeWidth;
/*     */   }
/*     */   
/*     */   public void setInvert(boolean invert) {
/*  75 */     this.invert = invert;
/*     */   }
/*     */   
/*     */   public boolean getInvert() {
/*  79 */     return this.invert;
/*     */   }
/*     */   
/*     */   public void setDimensions(int width, int height) {
/*  83 */     this.width = width;
/*  84 */     this.height = height;
/*  85 */     super.setDimensions(width, height);
/*     */   }
/*     */   
/*     */   public int filterRGB(int x, int y, int rgb) {
/*  89 */     float nx = this.m00 * x + this.m01 * y;
/*  90 */     float ny = this.m10 * x + this.m11 * y;
/*  91 */     if (this.sides == 2) {
/*  92 */       nx = (float)Math.sqrt((nx * nx + ny * ny));
/*  93 */     } else if (this.sides == 3) {
/*  94 */       nx = ImageMath.mod(nx, 16.0F);
/*  95 */     } else if (this.sides == 4) {
/*  96 */       nx = symmetry(nx, 16.0F);
/*  97 */     }  int alpha = (int)(ImageMath.smoothStep(this.fadeStart, this.fadeStart + this.fadeWidth, nx) * 255.0F);
/*  98 */     if (this.invert)
/*  99 */       alpha = 255 - alpha; 
/* 100 */     return alpha << 24 | rgb & 0xFFFFFF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float symmetry(float x, float b) {
/* 111 */     x = ImageMath.mod(x, 2.0F * b);
/* 112 */     if (x > b)
/* 113 */       return 2.0F * b - x; 
/* 114 */     return x;
/*     */   }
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
/*     */   public String toString() {
/* 129 */     return "Fade...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\FadeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */