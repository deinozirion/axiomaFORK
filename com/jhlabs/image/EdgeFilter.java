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
/*     */ public class EdgeFilter
/*     */   extends WholeImageFilter
/*     */ {
/*     */   static final long serialVersionUID = -1084121755410916989L;
/*  29 */   public static final float R2 = (float)Math.sqrt(2.0D);
/*     */   
/*  31 */   public static final float[] ROBERTS_V = new float[] { 0.0F, 0.0F, -1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  36 */   public static final float[] ROBERTS_H = new float[] { -1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  41 */   public static final float[] PREWITT_V = new float[] { -1.0F, 0.0F, 1.0F, -1.0F, 0.0F, 1.0F, -1.0F, 0.0F, 1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  46 */   public static final float[] PREWITT_H = new float[] { -1.0F, -1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  51 */   public static final float[] SOBEL_V = new float[] { -1.0F, 0.0F, 1.0F, -2.0F, 0.0F, 2.0F, -1.0F, 0.0F, 1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  56 */   public static float[] SOBEL_H = new float[] { -1.0F, -2.0F, -1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  61 */   public static final float[] FREI_CHEN_V = new float[] { -1.0F, 0.0F, 1.0F, -R2, 0.0F, R2, -1.0F, 0.0F, 1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  66 */   public static float[] FREI_CHEN_H = new float[] { -1.0F, -R2, -1.0F, 0.0F, 0.0F, 0.0F, 1.0F, R2, 1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  72 */   protected float[] vEdgeMatrix = SOBEL_V;
/*  73 */   protected float[] hEdgeMatrix = SOBEL_H;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVEdgeMatrix(float[] vEdgeMatrix) {
/*  79 */     this.vEdgeMatrix = vEdgeMatrix;
/*     */   }
/*     */   
/*     */   public float[] getVEdgeMatrix() {
/*  83 */     return this.vEdgeMatrix;
/*     */   }
/*     */   
/*     */   public void setHEdgeMatrix(float[] hEdgeMatrix) {
/*  87 */     this.hEdgeMatrix = hEdgeMatrix;
/*     */   }
/*     */   
/*     */   public float[] getHEdgeMatrix() {
/*  91 */     return this.hEdgeMatrix;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*  95 */     int index = 0;
/*  96 */     int[] outPixels = new int[width * height];
/*     */     
/*  98 */     for (int y = 0; y < height; y++) {
/*  99 */       for (int x = 0; x < width; x++) {
/* 100 */         int r = 0, g = 0, b = 0;
/* 101 */         int rh = 0, gh = 0, bh = 0;
/* 102 */         int rv = 0, gv = 0, bv = 0;
/* 103 */         int a = inPixels[y * width + x] & 0xFF000000;
/*     */         
/* 105 */         for (int row = -1; row <= 1; row++) {
/* 106 */           int ioffset, iy = y + row;
/*     */           
/* 108 */           if (0 <= iy && iy < height) {
/* 109 */             ioffset = iy * width;
/*     */           } else {
/* 111 */             ioffset = y * width;
/* 112 */           }  int moffset = 3 * (row + 1) + 1;
/* 113 */           for (int col = -1; col <= 1; col++) {
/* 114 */             int ix = x + col;
/* 115 */             if (0 > ix || ix >= width)
/* 116 */               ix = x; 
/* 117 */             int rgb = inPixels[ioffset + ix];
/* 118 */             float h = this.hEdgeMatrix[moffset + col];
/* 119 */             float v = this.vEdgeMatrix[moffset + col];
/*     */             
/* 121 */             r = (rgb & 0xFF0000) >> 16;
/* 122 */             g = (rgb & 0xFF00) >> 8;
/* 123 */             b = rgb & 0xFF;
/* 124 */             rh += (int)(h * r);
/* 125 */             gh += (int)(h * g);
/* 126 */             bh += (int)(h * b);
/* 127 */             rv += (int)(v * r);
/* 128 */             gv += (int)(v * g);
/* 129 */             bv += (int)(v * b);
/*     */           } 
/*     */         } 
/* 132 */         r = (int)(Math.sqrt((rh * rh + rv * rv)) / 1.8D);
/* 133 */         g = (int)(Math.sqrt((gh * gh + gv * gv)) / 1.8D);
/* 134 */         b = (int)(Math.sqrt((bh * bh + bv * bv)) / 1.8D);
/* 135 */         r = PixelUtils.clamp(r);
/* 136 */         g = PixelUtils.clamp(g);
/* 137 */         b = PixelUtils.clamp(b);
/* 138 */         outPixels[index++] = a | r << 16 | g << 8 | b;
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 146 */     return "Blur/Detect Edges";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\EdgeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */