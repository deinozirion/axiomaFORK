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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CheckFilter
/*     */   extends PointFilter
/*     */ {
/*  27 */   private int xScale = 8;
/*  28 */   private int yScale = 8;
/*  29 */   private int foreground = -1;
/*  30 */   private int background = -16777216;
/*  31 */   private int fuzziness = 0;
/*  32 */   private float angle = 0.0F;
/*     */   private int operation;
/*  34 */   private float m00 = 1.0F;
/*  35 */   private float m01 = 0.0F;
/*  36 */   private float m10 = 0.0F;
/*  37 */   private float m11 = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setForeground(int foreground) {
/*  43 */     this.foreground = foreground;
/*     */   }
/*     */   
/*     */   public int getForeground() {
/*  47 */     return this.foreground;
/*     */   }
/*     */   
/*     */   public void setBackground(int background) {
/*  51 */     this.background = background;
/*     */   }
/*     */   
/*     */   public int getBackground() {
/*  55 */     return this.background;
/*     */   }
/*     */   
/*     */   public void setXScale(int xScale) {
/*  59 */     this.xScale = xScale;
/*     */   }
/*     */   
/*     */   public int getXScale() {
/*  63 */     return this.xScale;
/*     */   }
/*     */   
/*     */   public void setYScale(int yScale) {
/*  67 */     this.yScale = yScale;
/*     */   }
/*     */   
/*     */   public int getYScale() {
/*  71 */     return this.yScale;
/*     */   }
/*     */   
/*     */   public void setFuzziness(int fuzziness) {
/*  75 */     this.fuzziness = fuzziness;
/*     */   }
/*     */   
/*     */   public int getFuzziness() {
/*  79 */     return this.fuzziness;
/*     */   }
/*     */   
/*     */   public void setOperation(int operation) {
/*  83 */     this.operation = operation;
/*     */   }
/*     */   
/*     */   public int getOperation() {
/*  87 */     return this.operation;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  91 */     this.angle = angle;
/*  92 */     float cos = (float)Math.cos(angle);
/*  93 */     float sin = (float)Math.sin(angle);
/*  94 */     this.m00 = cos;
/*  95 */     this.m01 = sin;
/*  96 */     this.m10 = -sin;
/*  97 */     this.m11 = cos;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/* 101 */     return this.angle;
/*     */   }
/*     */   
/*     */   public int filterRGB(int x, int y, int rgb) {
/* 105 */     float nx = (this.m00 * x + this.m01 * y) / this.xScale;
/* 106 */     float ny = (this.m10 * x + this.m11 * y) / this.yScale;
/* 107 */     float f = ((int)(nx + 100000.0F) % 2 != (int)(ny + 100000.0F) % 2) ? 1.0F : 0.0F;
/* 108 */     if (this.fuzziness != 0) {
/* 109 */       float fuzz = this.fuzziness / 100.0F;
/* 110 */       float fx = ImageMath.smoothPulse(0.0F, fuzz, 1.0F - fuzz, 1.0F, ImageMath.mod(nx, 1.0F));
/* 111 */       float fy = ImageMath.smoothPulse(0.0F, fuzz, 1.0F - fuzz, 1.0F, ImageMath.mod(ny, 1.0F));
/* 112 */       f *= fx * fy;
/*     */     } 
/* 114 */     return ImageMath.mixColors(f, this.foreground, this.background);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 118 */     return "Texture/Checkerboard...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CheckFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */