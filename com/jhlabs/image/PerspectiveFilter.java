/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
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
/*     */ public class PerspectiveFilter
/*     */   extends TransformFilter
/*     */ {
/*     */   private float x0;
/*     */   private float y0;
/*     */   private float x1;
/*     */   private float y1;
/*     */   private float x2;
/*     */   private float y2;
/*     */   private float x3;
/*     */   private float y3;
/*     */   private float dx1;
/*     */   private float dy1;
/*     */   private float dx2;
/*     */   
/*     */   public PerspectiveFilter() {
/*  30 */     this(0.0F, 0.0F, 100.0F, 0.0F, 100.0F, 100.0F, 0.0F, 100.0F);
/*     */   }
/*     */   private float dy2; private float dx3; private float dy3; private float A; private float B; private float C; private float D; private float E; private float F; private float G; private float H; private float I;
/*     */   public PerspectiveFilter(float x0, float y0, float x1, float y1, float x2, float y2, float x3, float y3) {
/*  34 */     setCorners(x0, y0, x1, y1, x2, y2, x3, y3);
/*     */   }
/*     */   public void setCorners(float x0, float y0, float x1, float y1, float x2, float y2, float x3, float y3) {
/*     */     float a11, a12, a13, a21, a22, a23, a31, a32;
/*  38 */     this.x0 = x0;
/*  39 */     this.y0 = y0;
/*  40 */     this.x1 = x1;
/*  41 */     this.y1 = y1;
/*  42 */     this.x2 = x2;
/*  43 */     this.y2 = y2;
/*  44 */     this.x3 = x3;
/*  45 */     this.y3 = y3;
/*     */     
/*  47 */     this.dx1 = x1 - x2;
/*  48 */     this.dy1 = y1 - y2;
/*  49 */     this.dx2 = x3 - x2;
/*  50 */     this.dy2 = y3 - y2;
/*  51 */     this.dx3 = x0 - x1 + x2 - x3;
/*  52 */     this.dy3 = y0 - y1 + y2 - y3;
/*     */ 
/*     */ 
/*     */     
/*  56 */     if (this.dx3 == 0.0F && this.dy3 == 0.0F) {
/*  57 */       a11 = x1 - x0;
/*  58 */       a21 = x2 - x1;
/*  59 */       a31 = x0;
/*  60 */       a12 = y1 - y0;
/*  61 */       a22 = y2 - y1;
/*  62 */       a32 = y0;
/*  63 */       a13 = a23 = 0.0F;
/*     */     } else {
/*  65 */       a13 = (this.dx3 * this.dy2 - this.dx2 * this.dy3) / (this.dx1 * this.dy2 - this.dy1 * this.dx2);
/*  66 */       a23 = (this.dx1 * this.dy3 - this.dy1 * this.dx3) / (this.dx1 * this.dy2 - this.dy1 * this.dx2);
/*  67 */       a11 = x1 - x0 + a13 * x1;
/*  68 */       a21 = x3 - x0 + a23 * x3;
/*  69 */       a31 = x0;
/*  70 */       a12 = y1 - y0 + a13 * y1;
/*  71 */       a22 = y3 - y0 + a23 * y3;
/*  72 */       a32 = y0;
/*     */     } 
/*     */     
/*  75 */     this.A = a22 - a32 * a23;
/*  76 */     this.B = a31 * a23 - a21;
/*  77 */     this.C = a21 * a32 - a31 * a22;
/*  78 */     this.D = a32 * a13 - a12;
/*  79 */     this.E = a11 - a31 * a13;
/*  80 */     this.F = a31 * a12 - a11 * a32;
/*  81 */     this.G = a12 * a23 - a22 * a13;
/*  82 */     this.H = a21 * a13 - a11 * a23;
/*  83 */     this.I = a11 * a22 - a21 * a12;
/*     */   }
/*     */   
/*     */   protected void transformSpace(Rectangle rect) {
/*  87 */     rect.x = (int)Math.min(Math.min(this.x0, this.x1), Math.min(this.x2, this.x3));
/*  88 */     rect.y = (int)Math.min(Math.min(this.y0, this.y1), Math.min(this.y2, this.y3));
/*  89 */     rect.width = (int)Math.max(Math.max(this.x0, this.x1), Math.max(this.x2, this.x3)) - rect.x;
/*  90 */     rect.height = (int)Math.max(Math.max(this.y0, this.y1), Math.max(this.y2, this.y3)) - rect.y;
/*     */   }
/*     */   
/*     */   public float getOriginX() {
/*  94 */     return this.x0 - (int)Math.min(Math.min(this.x0, this.x1), Math.min(this.x2, this.x3));
/*     */   }
/*     */   
/*     */   public float getOriginY() {
/*  98 */     return this.y0 - (int)Math.min(Math.min(this.y0, this.y1), Math.min(this.y2, this.y3));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 144 */     out[0] = this.originalSpace.width * (this.A * x + this.B * y + this.C) / (this.G * x + this.H * y + this.I);
/* 145 */     out[1] = this.originalSpace.height * (this.D * x + this.E * y + this.F) / (this.G * x + this.H * y + this.I);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 149 */     return "Distort/Perspective...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\PerspectiveFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */