/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ColorModel;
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
/*     */ public class FlipFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*     */   public static final int FLIP_H = 1;
/*     */   public static final int FLIP_V = 2;
/*     */   public static final int FLIP_HV = 3;
/*     */   public static final int FLIP_90CW = 4;
/*     */   public static final int FLIP_90CCW = 5;
/*     */   public static final int FLIP_180 = 6;
/*     */   private int operation;
/*     */   private int width;
/*     */   private int height;
/*     */   private int newWidth;
/*     */   private int newHeight;
/*     */   
/*     */   public FlipFilter() {
/*  38 */     this(3);
/*     */   }
/*     */   
/*     */   public FlipFilter(int operation) {
/*  42 */     this.operation = operation;
/*     */   }
/*     */   
/*     */   public void setOperation(int operation) {
/*  46 */     this.operation = operation;
/*     */   }
/*     */   
/*     */   public int getOperation() {
/*  50 */     return this.operation;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  54 */     int width = src.getWidth();
/*  55 */     int height = src.getHeight();
/*  56 */     int type = src.getType();
/*  57 */     WritableRaster srcRaster = src.getRaster();
/*     */     
/*  59 */     int[] inPixels = getRGB(src, 0, 0, width, height, null);
/*     */     
/*  61 */     int x = 0, y = 0;
/*  62 */     int w = width;
/*  63 */     int h = height;
/*     */     
/*  65 */     int newX = 0;
/*  66 */     int newY = 0;
/*  67 */     int newW = w;
/*  68 */     int newH = h;
/*  69 */     switch (this.operation) {
/*     */       case 1:
/*  71 */         newX = width - x + w;
/*     */         break;
/*     */       case 2:
/*  74 */         newY = height - y + h;
/*     */         break;
/*     */       case 3:
/*  77 */         newW = h;
/*  78 */         newH = w;
/*  79 */         newX = y;
/*  80 */         newY = x;
/*     */         break;
/*     */       case 4:
/*  83 */         newW = h;
/*  84 */         newH = w;
/*  85 */         newX = height - y + h;
/*  86 */         newY = x;
/*     */         break;
/*     */       case 5:
/*  89 */         newW = h;
/*  90 */         newH = w;
/*  91 */         newX = y;
/*  92 */         newY = width - x + w;
/*     */         break;
/*     */       case 6:
/*  95 */         newX = width - x + w;
/*  96 */         newY = height - y + h;
/*     */         break;
/*     */     } 
/*     */     
/* 100 */     int[] newPixels = new int[newW * newH];
/*     */     
/* 102 */     for (int row = 0; row < h; row++) {
/* 103 */       for (int col = 0; col < w; col++) {
/* 104 */         int index = row * width + col;
/* 105 */         int newRow = row;
/* 106 */         int newCol = col;
/* 107 */         switch (this.operation) {
/*     */           case 1:
/* 109 */             newCol = w - col - 1;
/*     */             break;
/*     */           case 2:
/* 112 */             newRow = h - row - 1;
/*     */             break;
/*     */           case 3:
/* 115 */             newRow = col;
/* 116 */             newCol = row;
/*     */             break;
/*     */           case 4:
/* 119 */             newRow = col;
/* 120 */             newCol = h - row - 1;
/*     */             break;
/*     */           case 5:
/* 123 */             newRow = w - col - 1;
/* 124 */             newCol = row;
/*     */             break;
/*     */           case 6:
/* 127 */             newRow = h - row - 1;
/* 128 */             newCol = w - col - 1;
/*     */             break;
/*     */         } 
/* 131 */         int newIndex = newRow * newW + newCol;
/* 132 */         newPixels[newIndex] = inPixels[index];
/*     */       } 
/*     */     } 
/*     */     
/* 136 */     if (dst == null) {
/* 137 */       ColorModel dstCM = src.getColorModel();
/* 138 */       dst = new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(newW, newH), dstCM.isAlphaPremultiplied(), null);
/*     */     } 
/* 140 */     WritableRaster dstRaster = dst.getRaster();
/* 141 */     setRGB(dst, 0, 0, newW, newH, newPixels);
/*     */     
/* 143 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 147 */     switch (this.operation) {
/*     */       case 1:
/* 149 */         return "Flip Horizontal";
/*     */       case 2:
/* 151 */         return "Flip Vertical";
/*     */       case 3:
/* 153 */         return "Flip Diagonal";
/*     */       case 4:
/* 155 */         return "Rotate 90";
/*     */       case 5:
/* 157 */         return "Rotate -90";
/*     */       case 6:
/* 159 */         return "Rotate 180";
/*     */     } 
/* 161 */     return "Flip";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\FlipFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */