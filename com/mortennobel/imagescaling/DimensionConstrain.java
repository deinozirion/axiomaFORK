/*     */ package com.mortennobel.imagescaling;
/*     */ 
/*     */ import java.awt.Dimension;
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
/*     */ public class DimensionConstrain
/*     */ {
/*     */   public Dimension getDimension(Dimension dimension) {
/*  28 */     return dimension;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DimensionConstrain createAbsolutionDimension(final int width, final int height) {
/*  38 */     assert width > 0 && height > 0 : "Dimension must be a positive integer";
/*  39 */     return new DimensionConstrain() {
/*     */         public Dimension getDimension(Dimension dimension) {
/*  41 */           return new Dimension(width, height);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DimensionConstrain createRelativeDimension(float fraction) {
/*  52 */     return createRelativeDimension(fraction, fraction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DimensionConstrain createRelativeDimension(final float fractionWidth, final float fractionHeight) {
/*  62 */     assert fractionHeight > 0.0F && fractionWidth > 0.0F : "Fractions must be larger than 0.0";
/*  63 */     return new DimensionConstrain() {
/*     */         public Dimension getDimension(Dimension dimension) {
/*  65 */           int width = Math.max(1, Math.round(fractionWidth * dimension.width));
/*  66 */           int height = Math.max(1, Math.round(fractionHeight * dimension.height));
/*  67 */           return new Dimension(width, height);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DimensionConstrain createMaxDimension(int width, int height) {
/*  79 */     return createMaxDimension(width, height, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DimensionConstrain createMaxDimension(final int width, final int height, final boolean neverEnlargeImage) {
/*  90 */     assert width > 0 && height > 0 : "Dimension must be larger that 0";
/*  91 */     final double scaleFactor = width / height;
/*  92 */     return new DimensionConstrain() {
/*     */         public Dimension getDimension(Dimension dimension) {
/*  94 */           double scale, srcScaleFactor = dimension.width / dimension.height;
/*     */           
/*  96 */           if (srcScaleFactor > scaleFactor) {
/*  97 */             scale = width / dimension.width;
/*     */           } else {
/*     */             
/* 100 */             scale = height / dimension.height;
/*     */           } 
/* 102 */           if (neverEnlargeImage) {
/* 103 */             scale = Math.min(scale, 1.0D);
/*     */           }
/* 105 */           int dstWidth = (int)Math.round(dimension.width * scale);
/* 106 */           int dstHeight = (int)Math.round(dimension.height * scale);
/* 107 */           return new Dimension(dstWidth, dstHeight);
/*     */         }
/*     */       };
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
/*     */   public static DimensionConstrain createMaxDimensionNoOrientation(int length1, int length2) {
/* 124 */     return createMaxDimensionNoOrientation(length1, length2, false);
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
/*     */   public static DimensionConstrain createMaxDimensionNoOrientation(final int length1, final int length2, final boolean neverEnlargeImage) {
/* 140 */     assert length1 > 0 && length2 > 0 : "Dimension must be larger that 0";
/* 141 */     final double scaleFactor = length1 / length2;
/* 142 */     return new DimensionConstrain() { public Dimension getDimension(Dimension dimension) {
/*     */           int width, height;
/* 144 */           double scale, srcScaleFactor = dimension.width / dimension.height;
/*     */ 
/*     */ 
/*     */           
/* 148 */           if (srcScaleFactor > scaleFactor) {
/* 149 */             width = length1;
/* 150 */             height = length2;
/*     */           } else {
/*     */             
/* 153 */             width = length2;
/* 154 */             height = length1;
/*     */           } 
/*     */ 
/*     */           
/* 158 */           double scaleFactor = width / height;
/*     */           
/* 160 */           if (srcScaleFactor > scaleFactor) {
/* 161 */             scale = width / dimension.width;
/*     */           } else {
/*     */             
/* 164 */             scale = height / dimension.height;
/*     */           } 
/* 166 */           if (neverEnlargeImage) {
/* 167 */             scale = Math.min(scale, 1.0D);
/*     */           }
/* 169 */           int dstWidth = (int)Math.round(dimension.width * scale);
/* 170 */           int dstHeight = (int)Math.round(dimension.height * scale);
/* 171 */           return new Dimension(dstWidth, dstHeight);
/*     */         } }
/*     */       ;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\DimensionConstrain.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */