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
/*     */ public class ContourFilter
/*     */   extends WholeImageFilter
/*     */ {
/*  24 */   private float levels = 5.0F;
/*  25 */   private float scale = 1.0F;
/*  26 */   private float offset = 0.0F;
/*  27 */   private int contourColor = -16777216;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLevels(float levels) {
/*  33 */     this.levels = levels;
/*     */   }
/*     */   
/*     */   public float getLevels() {
/*  37 */     return this.levels;
/*     */   }
/*     */   
/*     */   public void setScale(float scale) {
/*  41 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  45 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setOffset(float offset) {
/*  49 */     this.offset = offset;
/*     */   }
/*     */   
/*     */   public float getOffset() {
/*  53 */     return this.offset;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*  57 */     int index = 0;
/*  58 */     short[][] r = new short[3][width];
/*  59 */     int[] outPixels = new int[width * height];
/*     */     
/*  61 */     short[] table = new short[256];
/*  62 */     int offsetl = (int)(this.offset * 256.0F / this.levels);
/*  63 */     for (int i = 0; i < 256; i++) {
/*  64 */       table[i] = (short)PixelUtils.clamp((int)(255.0D * Math.floor((this.levels * (i + offsetl) / 256.0F)) / (this.levels - 1.0F) - offsetl));
/*     */     }
/*  66 */     for (int x = 0; x < width; x++) {
/*  67 */       int rgb = inPixels[x];
/*  68 */       r[1][x] = (short)PixelUtils.brightness(rgb);
/*     */     } 
/*  70 */     for (int y = 0; y < height; y++) {
/*  71 */       boolean yIn = (y > 0 && y < height - 1);
/*  72 */       int nextRowIndex = index + width;
/*  73 */       if (y < height - 1) {
/*  74 */         for (int k = 0; k < width; k++) {
/*  75 */           int rgb = inPixels[nextRowIndex++];
/*  76 */           r[2][k] = (short)PixelUtils.brightness(rgb);
/*     */         } 
/*     */       }
/*  79 */       for (int j = 0; j < width; j++) {
/*  80 */         boolean xIn = (j > 0 && j < width - 1);
/*  81 */         int w = j - 1;
/*  82 */         int e = j + 1;
/*  83 */         int v = 0;
/*     */         
/*  85 */         if (yIn && xIn) {
/*  86 */           short nwb = r[0][w];
/*  87 */           short neb = r[0][j];
/*  88 */           short swb = r[1][w];
/*  89 */           short seb = r[1][j];
/*  90 */           short nw = table[nwb];
/*  91 */           short ne = table[neb];
/*  92 */           short sw = table[swb];
/*  93 */           short se = table[seb];
/*     */           
/*  95 */           if (nw != ne || nw != sw || ne != se || sw != se) {
/*  96 */             v = (int)(this.scale * (Math.abs(nwb - neb) + Math.abs(nwb - swb) + Math.abs(neb - seb) + Math.abs(swb - seb)));
/*     */             
/*  98 */             if (v > 255) {
/*  99 */               v = 255;
/*     */             }
/*     */           } 
/*     */         } 
/* 103 */         if (v != 0) {
/* 104 */           outPixels[index] = PixelUtils.combinePixels(inPixels[index], this.contourColor, 1, v);
/*     */         } else {
/* 106 */           outPixels[index] = inPixels[index];
/* 107 */         }  index++;
/*     */       } 
/*     */       
/* 110 */       short[] t = r[0];
/* 111 */       r[0] = r[1];
/* 112 */       r[1] = r[2];
/* 113 */       r[2] = t;
/*     */     } 
/*     */     
/* 116 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 120 */     return "Stylize/Contour...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ContourFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */