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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DisplaceFilter
/*     */   extends TransformFilter
/*     */ {
/*  29 */   private float amount = 1.0F;
/*  30 */   private BufferedImage displacementMap = null;
/*     */   
/*     */   private int[] xmap;
/*     */   private int[] ymap;
/*     */   private int dw;
/*     */   private int dh;
/*     */   
/*     */   public void setDisplacementMap(BufferedImage displacementMap) {
/*  38 */     this.displacementMap = displacementMap;
/*     */   }
/*     */   
/*     */   public BufferedImage getDisplacementMap() {
/*  42 */     return this.displacementMap;
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/*  46 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  50 */     return this.amount;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  54 */     int w = src.getWidth();
/*  55 */     int h = src.getHeight();
/*     */     
/*  57 */     BufferedImage dm = (this.displacementMap != null) ? this.displacementMap : src;
/*     */     
/*  59 */     this.dw = dm.getWidth();
/*  60 */     this.dh = dm.getHeight();
/*     */     
/*  62 */     int[] mapPixels = new int[this.dw * this.dh];
/*  63 */     getRGB(dm, 0, 0, this.dw, this.dh, mapPixels);
/*  64 */     this.xmap = new int[this.dw * this.dh];
/*  65 */     this.ymap = new int[this.dw * this.dh];
/*     */     
/*  67 */     int i = 0; int y;
/*  68 */     for (y = 0; y < this.dh; y++) {
/*  69 */       for (int x = 0; x < this.dw; x++) {
/*  70 */         int rgb = mapPixels[i];
/*  71 */         int r = rgb >> 16 & 0xFF;
/*  72 */         int g = rgb >> 8 & 0xFF;
/*  73 */         int b = rgb & 0xFF;
/*  74 */         mapPixels[i] = (r + g + b) / 8;
/*  75 */         i++;
/*     */       } 
/*     */     } 
/*     */     
/*  79 */     i = 0;
/*  80 */     for (y = 0; y < this.dh; y++) {
/*  81 */       int j1 = (y + this.dh - 1) % this.dh * this.dw;
/*  82 */       int j2 = y * this.dw;
/*  83 */       int j3 = (y + 1) % this.dh * this.dw;
/*  84 */       for (int x = 0; x < this.dw; x++) {
/*  85 */         int k1 = (x + this.dw - 1) % this.dw;
/*  86 */         int k2 = x;
/*  87 */         int k3 = (x + 1) % this.dw;
/*  88 */         this.xmap[i] = mapPixels[k1 + j1] + mapPixels[k1 + j2] + mapPixels[k1 + j3] - mapPixels[k3 + j1] - mapPixels[k3 + j2] - mapPixels[k3 + j3];
/*  89 */         this.ymap[i] = mapPixels[k1 + j3] + mapPixels[k2 + j3] + mapPixels[k3 + j3] - mapPixels[k1 + j1] - mapPixels[k2 + j1] - mapPixels[k3 + j1];
/*  90 */         i++;
/*     */       } 
/*     */     } 
/*  93 */     mapPixels = null;
/*  94 */     dst = super.filter(src, dst);
/*  95 */     this.xmap = this.ymap = null;
/*  96 */     return dst;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 101 */     float nx = x;
/* 102 */     float ny = y;
/* 103 */     int i = y % this.dh * this.dw + x % this.dw;
/* 104 */     out[0] = x + this.amount * this.xmap[i];
/* 105 */     out[1] = y + this.amount * this.ymap[i];
/*     */   }
/*     */   
/*     */   public String toString() {
/* 109 */     return "Distort/Displace...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\DisplaceFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */