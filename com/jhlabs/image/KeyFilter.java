/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Color;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.WritableRaster;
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
/*     */ public class KeyFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  28 */   private float hTolerance = 0.0F;
/*  29 */   private float sTolerance = 0.0F;
/*  30 */   private float bTolerance = 0.0F;
/*     */ 
/*     */ 
/*     */   
/*     */   private BufferedImage destination;
/*     */ 
/*     */   
/*     */   private BufferedImage cleanImage;
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHTolerance(float hTolerance) {
/*  42 */     this.hTolerance = hTolerance;
/*     */   }
/*     */   
/*     */   public float getHTolerance() {
/*  46 */     return this.hTolerance;
/*     */   }
/*     */   
/*     */   public void setSTolerance(float sTolerance) {
/*  50 */     this.sTolerance = sTolerance;
/*     */   }
/*     */   
/*     */   public float getSTolerance() {
/*  54 */     return this.sTolerance;
/*     */   }
/*     */   
/*     */   public void setBTolerance(float bTolerance) {
/*  58 */     this.bTolerance = bTolerance;
/*     */   }
/*     */   
/*     */   public float getBTolerance() {
/*  62 */     return this.bTolerance;
/*     */   }
/*     */   
/*     */   public void setDestination(BufferedImage destination) {
/*  66 */     this.destination = destination;
/*     */   }
/*     */   
/*     */   public BufferedImage getDestination() {
/*  70 */     return this.destination;
/*     */   }
/*     */   
/*     */   public void setCleanImage(BufferedImage cleanImage) {
/*  74 */     this.cleanImage = cleanImage;
/*     */   }
/*     */   
/*     */   public BufferedImage getCleanImage() {
/*  78 */     return this.cleanImage;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  82 */     int width = src.getWidth();
/*  83 */     int height = src.getHeight();
/*  84 */     int type = src.getType();
/*  85 */     WritableRaster srcRaster = src.getRaster();
/*     */     
/*  87 */     if (dst == null)
/*  88 */       dst = createCompatibleDestImage(src, null); 
/*  89 */     WritableRaster dstRaster = dst.getRaster();
/*     */     
/*  91 */     if (this.destination != null && this.cleanImage != null) {
/*  92 */       float[] hsb1 = null;
/*  93 */       float[] hsb2 = null;
/*  94 */       int[] inPixels = null;
/*  95 */       int[] outPixels = null;
/*  96 */       int[] cleanPixels = null;
/*  97 */       for (int y = 0; y < height; y++) {
/*  98 */         inPixels = getRGB(src, 0, y, width, 1, inPixels);
/*  99 */         outPixels = getRGB(this.destination, 0, y, width, 1, outPixels);
/* 100 */         cleanPixels = getRGB(this.cleanImage, 0, y, width, 1, cleanPixels);
/* 101 */         for (int x = 0; x < width; x++) {
/* 102 */           int rgb1 = inPixels[x];
/* 103 */           int out = outPixels[x];
/* 104 */           int rgb2 = cleanPixels[x];
/*     */           
/* 106 */           int r1 = rgb1 >> 16 & 0xFF;
/* 107 */           int g1 = rgb1 >> 8 & 0xFF;
/* 108 */           int b1 = rgb1 & 0xFF;
/* 109 */           int r2 = rgb2 >> 16 & 0xFF;
/* 110 */           int g2 = rgb2 >> 8 & 0xFF;
/* 111 */           int b2 = rgb2 & 0xFF;
/* 112 */           hsb1 = Color.RGBtoHSB(r1, b1, g1, hsb1);
/* 113 */           hsb2 = Color.RGBtoHSB(r2, b2, g2, hsb2);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 118 */           if (Math.abs(hsb1[0] - hsb2[0]) < this.hTolerance && Math.abs(hsb1[1] - hsb2[1]) < this.sTolerance && Math.abs(hsb1[2] - hsb2[2]) < this.bTolerance) {
/* 119 */             inPixels[x] = out;
/*     */           } else {
/* 121 */             inPixels[x] = rgb1;
/*     */           } 
/* 123 */         }  setRGB(dst, 0, y, width, 1, inPixels);
/*     */       } 
/*     */     } 
/*     */     
/* 127 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 131 */     return "Keying/Key...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\KeyFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */