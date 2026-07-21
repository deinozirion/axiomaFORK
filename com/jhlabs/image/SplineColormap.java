/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.io.Serializable;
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
/*     */ public class SplineColormap
/*     */   extends ArrayColormap
/*     */   implements Serializable
/*     */ {
/*  30 */   public int numKnots = 4;
/*  31 */   public int[] xKnots = new int[] { 0, 0, 255, 255 };
/*     */ 
/*     */   
/*  34 */   public int[] yKnots = new int[] { -16777216, -16777216, -1, -1 };
/*     */ 
/*     */ 
/*     */   
/*     */   public SplineColormap() {
/*  39 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public SplineColormap(int[] xKnots, int[] yKnots) {
/*  43 */     this.xKnots = xKnots;
/*  44 */     this.yKnots = yKnots;
/*  45 */     this.numKnots = xKnots.length;
/*  46 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public int getKnot(int n) {
/*  50 */     return this.yKnots[n];
/*     */   }
/*     */   
/*     */   public void setKnot(int n, int color) {
/*  54 */     this.yKnots[n] = color;
/*  55 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void addKnot(int x, int color) {
/*  59 */     int[] nx = new int[this.numKnots + 1];
/*  60 */     int[] ny = new int[this.numKnots + 1];
/*  61 */     System.arraycopy(this.xKnots, 0, nx, 0, this.numKnots);
/*  62 */     System.arraycopy(this.yKnots, 0, ny, 0, this.numKnots);
/*  63 */     this.xKnots = nx;
/*  64 */     this.yKnots = ny;
/*  65 */     this.xKnots[this.numKnots] = x;
/*  66 */     this.yKnots[this.numKnots] = color;
/*  67 */     this.numKnots++;
/*  68 */     sortKnots();
/*  69 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void removeKnot(int n) {
/*  73 */     if (this.numKnots <= 4)
/*     */       return; 
/*  75 */     if (n < this.numKnots - 1) {
/*  76 */       System.arraycopy(this.xKnots, n + 1, this.xKnots, n, this.numKnots - n - 1);
/*  77 */       System.arraycopy(this.yKnots, n + 1, this.yKnots, n, this.numKnots - n - 1);
/*     */     } 
/*  79 */     this.numKnots--;
/*  80 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void setKnotPosition(int n, int x) {
/*  84 */     this.xKnots[n] = PixelUtils.clamp(x);
/*  85 */     sortKnots();
/*  86 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   private void rebuildGradient() {
/*  90 */     this.xKnots[0] = -1;
/*  91 */     this.xKnots[this.numKnots - 1] = 256;
/*  92 */     this.yKnots[0] = this.yKnots[1];
/*  93 */     this.yKnots[this.numKnots - 1] = this.yKnots[this.numKnots - 2];
/*  94 */     for (int i = 0; i < 256; i++)
/*  95 */       this.map[i] = ImageMath.colorSpline(i, this.numKnots, this.xKnots, this.yKnots); 
/*     */   }
/*     */   
/*     */   private void sortKnots() {
/*  99 */     for (int i = 1; i < this.numKnots; i++) {
/* 100 */       for (int j = 1; j < i; j++) {
/* 101 */         if (this.xKnots[i] < this.xKnots[j]) {
/* 102 */           int t = this.xKnots[i];
/* 103 */           this.xKnots[i] = this.xKnots[j];
/* 104 */           this.xKnots[j] = t;
/* 105 */           t = this.yKnots[i];
/* 106 */           this.yKnots[i] = this.yKnots[j];
/* 107 */           this.yKnots[j] = t;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SplineColormap.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */