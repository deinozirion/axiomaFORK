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
/*     */ public class DespeckleFilter
/*     */   extends WholeImageFilter
/*     */ {
/*     */   protected short pepperAndSalt(short c, short v1, short v2) {
/*  28 */     if (c < v1)
/*  29 */       c = (short)(c + 1); 
/*  30 */     if (c < v2)
/*  31 */       c = (short)(c + 1); 
/*  32 */     if (c > v1)
/*  33 */       c = (short)(c - 1); 
/*  34 */     if (c > v2)
/*  35 */       c = (short)(c - 1); 
/*  36 */     return c;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*  40 */     int index = 0;
/*  41 */     short[][] r = new short[3][width];
/*  42 */     short[][] g = new short[3][width];
/*  43 */     short[][] b = new short[3][width];
/*  44 */     int[] outPixels = new int[width * height];
/*     */     
/*  46 */     for (int x = 0; x < width; x++) {
/*  47 */       int rgb = inPixels[x];
/*  48 */       r[1][x] = (short)(rgb >> 16 & 0xFF);
/*  49 */       g[1][x] = (short)(rgb >> 8 & 0xFF);
/*  50 */       b[1][x] = (short)(rgb & 0xFF);
/*     */     } 
/*  52 */     for (int y = 0; y < height; y++) {
/*  53 */       boolean yIn = (y > 0 && y < height - 1);
/*  54 */       int nextRowIndex = index + width;
/*  55 */       if (y < height - 1) {
/*  56 */         for (int j = 0; j < width; j++) {
/*  57 */           int rgb = inPixels[nextRowIndex++];
/*  58 */           r[2][j] = (short)(rgb >> 16 & 0xFF);
/*  59 */           g[2][j] = (short)(rgb >> 8 & 0xFF);
/*  60 */           b[2][j] = (short)(rgb & 0xFF);
/*     */         } 
/*     */       }
/*  63 */       for (int i = 0; i < width; i++) {
/*  64 */         boolean xIn = (i > 0 && i < width - 1);
/*  65 */         short or = r[1][i];
/*  66 */         short og = g[1][i];
/*  67 */         short ob = b[1][i];
/*  68 */         int w = i - 1;
/*  69 */         int e = i + 1;
/*     */         
/*  71 */         if (yIn) {
/*  72 */           or = pepperAndSalt(or, r[0][i], r[2][i]);
/*  73 */           og = pepperAndSalt(og, g[0][i], g[2][i]);
/*  74 */           ob = pepperAndSalt(ob, b[0][i], b[2][i]);
/*     */         } 
/*     */         
/*  77 */         if (xIn) {
/*  78 */           or = pepperAndSalt(or, r[1][w], r[1][e]);
/*  79 */           og = pepperAndSalt(og, g[1][w], g[1][e]);
/*  80 */           ob = pepperAndSalt(ob, b[1][w], b[1][e]);
/*     */         } 
/*     */         
/*  83 */         if (yIn && xIn) {
/*  84 */           or = pepperAndSalt(or, r[0][w], r[2][e]);
/*  85 */           og = pepperAndSalt(og, g[0][w], g[2][e]);
/*  86 */           ob = pepperAndSalt(ob, b[0][w], b[2][e]);
/*     */           
/*  88 */           or = pepperAndSalt(or, r[2][w], r[0][e]);
/*  89 */           og = pepperAndSalt(og, g[2][w], g[0][e]);
/*  90 */           ob = pepperAndSalt(ob, b[2][w], b[0][e]);
/*     */         } 
/*     */         
/*  93 */         outPixels[index] = inPixels[index] & 0xFF000000 | or << 16 | og << 8 | ob;
/*  94 */         index++;
/*     */       } 
/*     */       
/*  97 */       short[] t = r[0];
/*  98 */       r[0] = r[1];
/*  99 */       r[1] = r[2];
/* 100 */       r[2] = t;
/* 101 */       t = g[0];
/* 102 */       g[0] = g[1];
/* 103 */       g[1] = g[2];
/* 104 */       g[2] = t;
/* 105 */       t = b[0];
/* 106 */       b[0] = b[1];
/* 107 */       b[1] = b[2];
/* 108 */       b[2] = t;
/*     */     } 
/*     */     
/* 111 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 115 */     return "Blur/Despeckle...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\DespeckleFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */