/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import java.util.Random;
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
/*     */ public class QuiltFilter
/*     */   extends WholeImageFilter
/*     */   implements Serializable
/*     */ {
/*     */   private Random randomGenerator;
/*  27 */   private long seed = 567L;
/*  28 */   private int iterations = 25000;
/*  29 */   private float a = -0.59F;
/*  30 */   private float b = 0.2F;
/*  31 */   private float c = 0.1F;
/*  32 */   private float d = 0.0F;
/*  33 */   private int k = 0;
/*  34 */   private Colormap colormap = new LinearColormap();
/*     */   
/*     */   public QuiltFilter() {
/*  37 */     this.randomGenerator = new Random();
/*     */   }
/*     */   
/*     */   public void randomize() {
/*  41 */     this.seed = (new Date()).getTime();
/*  42 */     this.randomGenerator.setSeed(this.seed);
/*  43 */     this.a = this.randomGenerator.nextFloat();
/*  44 */     this.b = this.randomGenerator.nextFloat();
/*  45 */     this.c = this.randomGenerator.nextFloat();
/*  46 */     this.d = this.randomGenerator.nextFloat();
/*  47 */     this.k = this.randomGenerator.nextInt() % 20 - 10;
/*     */   }
/*     */   
/*     */   public void setIterations(int iterations) {
/*  51 */     this.iterations = iterations;
/*     */   }
/*     */   
/*     */   public int getIterations() {
/*  55 */     return this.iterations;
/*     */   }
/*     */   
/*     */   public void setA(float a) {
/*  59 */     this.a = a;
/*     */   }
/*     */   
/*     */   public float getA() {
/*  63 */     return this.a;
/*     */   }
/*     */   
/*     */   public void setB(float b) {
/*  67 */     this.b = b;
/*     */   }
/*     */   
/*     */   public float getB() {
/*  71 */     return this.b;
/*     */   }
/*     */   
/*     */   public void setC(float c) {
/*  75 */     this.c = c;
/*     */   }
/*     */   
/*     */   public float getC() {
/*  79 */     return this.c;
/*     */   }
/*     */   
/*     */   public void setD(float d) {
/*  83 */     this.d = d;
/*     */   }
/*     */   
/*     */   public float getD() {
/*  87 */     return this.d;
/*     */   }
/*     */   
/*     */   public void setK(int k) {
/*  91 */     this.k = k;
/*     */   }
/*     */   
/*     */   public int getK() {
/*  95 */     return this.k;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/*  99 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/* 103 */     return this.colormap;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 107 */     int[] outPixels = new int[width * height];
/*     */     
/* 109 */     int i = 0;
/* 110 */     int max = 0;
/*     */     
/* 112 */     float x = 0.1F;
/* 113 */     float y = 0.3F;
/*     */     int n;
/* 115 */     for (n = 0; n < 20; n++) {
/* 116 */       float mx = 3.1415927F * x;
/* 117 */       float my = 3.1415927F * y;
/* 118 */       float smx2 = (float)Math.sin((2.0F * mx));
/* 119 */       float smy2 = (float)Math.sin((2.0F * my));
/* 120 */       float x1 = (float)((this.a * smx2) + (this.b * smx2) * Math.cos((2.0F * my)) + this.c * Math.sin((4.0F * mx)) + this.d * Math.sin((6.0F * mx)) * Math.cos((4.0F * my)) + (this.k * x));
/*     */       
/* 122 */       x1 = (x1 >= 0.0F) ? (x1 - (int)x1) : (x1 - (int)x1 + 1.0F);
/*     */       
/* 124 */       float y1 = (float)((this.a * smy2) + (this.b * smy2) * Math.cos((2.0F * mx)) + this.c * Math.sin((4.0F * my)) + this.d * Math.sin((6.0F * my)) * Math.cos((4.0F * mx)) + (this.k * y));
/*     */       
/* 126 */       y1 = (y1 >= 0.0F) ? (y1 - (int)y1) : (y1 - (int)y1 + 1.0F);
/* 127 */       x = x1;
/* 128 */       y = y1;
/*     */     } 
/*     */     
/* 131 */     for (n = 0; n < this.iterations; n++) {
/* 132 */       float mx = 3.1415927F * x;
/* 133 */       float my = 3.1415927F * y;
/* 134 */       float x1 = (float)(this.a * Math.sin((2.0F * mx)) + this.b * Math.sin((2.0F * mx)) * Math.cos((2.0F * my)) + this.c * Math.sin((4.0F * mx)) + this.d * Math.sin((6.0F * mx)) * Math.cos((4.0F * my)) + (this.k * x));
/*     */       
/* 136 */       x1 = (x1 >= 0.0F) ? (x1 - (int)x1) : (x1 - (int)x1 + 1.0F);
/*     */       
/* 138 */       float y1 = (float)(this.a * Math.sin((2.0F * my)) + this.b * Math.sin((2.0F * my)) * Math.cos((2.0F * mx)) + this.c * Math.sin((4.0F * my)) + this.d * Math.sin((6.0F * my)) * Math.cos((4.0F * mx)) + (this.k * y));
/*     */       
/* 140 */       y1 = (y1 >= 0.0F) ? (y1 - (int)y1) : (y1 - (int)y1 + 1.0F);
/* 141 */       x = x1;
/* 142 */       y = y1;
/* 143 */       int ix = (int)(width * x);
/* 144 */       int iy = (int)(height * y);
/* 145 */       if (ix >= 0 && ix < width && iy >= 0 && iy < height) {
/* 146 */         outPixels[width * iy + ix] = outPixels[width * iy + ix] + 1; int t = outPixels[width * iy + ix];
/* 147 */         if (t > max) {
/* 148 */           max = t;
/*     */         }
/*     */       } 
/*     */     } 
/* 152 */     if (this.colormap != null) {
/* 153 */       int index = 0;
/* 154 */       for (y = 0.0F; y < height; y++) {
/* 155 */         for (x = 0.0F; x < width; x++) {
/* 156 */           outPixels[index] = this.colormap.getColor(outPixels[index] / max);
/* 157 */           index++;
/*     */         } 
/*     */       } 
/*     */     } 
/* 161 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 165 */     return "Texture/Chaotic Quilt...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\QuiltFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */