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
/*     */ public class SkeletonFilter
/*     */   extends BinaryFilter
/*     */ {
/*  25 */   private static final byte[] skeletonTable = new byte[] { 0, 0, 0, 1, 0, 0, 1, 3, 0, 0, 3, 1, 1, 0, 1, 3, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 2, 0, 3, 0, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 3, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 2, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 3, 0, 2, 0, 0, 1, 3, 1, 0, 0, 1, 3, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3, 1, 3, 0, 0, 1, 3, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 0, 1, 0, 0, 0, 0, 2, 2, 0, 0, 2, 0, 0, 0 };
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
/*     */   public SkeletonFilter() {
/*  45 */     this.newColor = -1;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*  49 */     int[] outPixels = new int[width * height];
/*     */     
/*  51 */     int count = 0;
/*  52 */     int black = -16777216;
/*  53 */     int white = -1;
/*  54 */     for (int i = 0; i < this.iterations; i++) {
/*  55 */       count = 0;
/*  56 */       for (int pass = 0; pass < 2; pass++) {
/*  57 */         for (int y = 1; y < height - 1; y++) {
/*  58 */           int offset = y * width + 1;
/*  59 */           for (int x = 1; x < width - 1; x++) {
/*  60 */             int pixel = inPixels[offset];
/*  61 */             if (pixel == black) {
/*  62 */               int tableIndex = 0;
/*     */               
/*  64 */               if (inPixels[offset - width - 1] == black)
/*  65 */                 tableIndex |= 0x1; 
/*  66 */               if (inPixels[offset - width] == black)
/*  67 */                 tableIndex |= 0x2; 
/*  68 */               if (inPixels[offset - width + 1] == black)
/*  69 */                 tableIndex |= 0x4; 
/*  70 */               if (inPixels[offset + 1] == black)
/*  71 */                 tableIndex |= 0x8; 
/*  72 */               if (inPixels[offset + width + 1] == black)
/*  73 */                 tableIndex |= 0x10; 
/*  74 */               if (inPixels[offset + width] == black)
/*  75 */                 tableIndex |= 0x20; 
/*  76 */               if (inPixels[offset + width - 1] == black)
/*  77 */                 tableIndex |= 0x40; 
/*  78 */               if (inPixels[offset - 1] == black)
/*  79 */                 tableIndex |= 0x80; 
/*  80 */               int code = skeletonTable[tableIndex];
/*  81 */               if (pass == 1) {
/*  82 */                 if (code == 2 || code == 3) {
/*  83 */                   if (this.colormap != null) {
/*  84 */                     pixel = this.colormap.getColor(i / this.iterations);
/*     */                   } else {
/*  86 */                     pixel = this.newColor;
/*  87 */                   }  count++;
/*     */                 }
/*     */               
/*  90 */               } else if (code == 1 || code == 3) {
/*  91 */                 if (this.colormap != null) {
/*  92 */                   pixel = this.colormap.getColor(i / this.iterations);
/*     */                 } else {
/*  94 */                   pixel = this.newColor;
/*  95 */                 }  count++;
/*     */               } 
/*     */             } 
/*     */             
/*  99 */             outPixels[offset++] = pixel;
/*     */           } 
/*     */         } 
/* 102 */         if (pass == 0) {
/* 103 */           inPixels = outPixels;
/* 104 */           outPixels = new int[width * height];
/*     */         } 
/*     */       } 
/* 107 */       if (count == 0)
/*     */         break; 
/*     */     } 
/* 110 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 114 */     return "Binary/Skeletonize...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SkeletonFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */