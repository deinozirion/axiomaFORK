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
/*     */ public class WeaveFilter
/*     */   extends PointFilter
/*     */   implements Serializable
/*     */ {
/*     */   static final long serialVersionUID = 4847932412277504482L;
/*  26 */   private float xWidth = 16.0F;
/*  27 */   private float yWidth = 16.0F;
/*  28 */   private float xGap = 6.0F;
/*  29 */   private float yGap = 6.0F;
/*  30 */   private int rows = 4;
/*  31 */   private int cols = 4;
/*  32 */   private int rgbX = -32640;
/*  33 */   private int rgbY = -8355585;
/*     */   
/*     */   private boolean useImageColors = true;
/*     */   private boolean roundThreads = false;
/*     */   private boolean shadeCrossings = true;
/*  38 */   public int[][] matrix = new int[][] { { 0, 1, 0, 1 }, { 1, 0, 1, 0 }, { 0, 1, 0, 1 }, { 1, 0, 1, 0 } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setXGap(float xGap) {
/*  49 */     this.xGap = xGap;
/*     */   }
/*     */   
/*     */   public void setXWidth(float xWidth) {
/*  53 */     this.xWidth = xWidth;
/*     */   }
/*     */   
/*     */   public float getXWidth() {
/*  57 */     return this.xWidth;
/*     */   }
/*     */   
/*     */   public void setYWidth(float yWidth) {
/*  61 */     this.yWidth = yWidth;
/*     */   }
/*     */   
/*     */   public float getYWidth() {
/*  65 */     return this.yWidth;
/*     */   }
/*     */   
/*     */   public float getXGap() {
/*  69 */     return this.xGap;
/*     */   }
/*     */   
/*     */   public void setYGap(float yGap) {
/*  73 */     this.yGap = yGap;
/*     */   }
/*     */   
/*     */   public float getYGap() {
/*  77 */     return this.yGap;
/*     */   }
/*     */   
/*     */   public void setCrossings(int[][] matrix) {
/*  81 */     this.matrix = matrix;
/*     */   }
/*     */   
/*     */   public int[][] getCrossings() {
/*  85 */     return this.matrix;
/*     */   }
/*     */   
/*     */   public void setUseImageColors(boolean useImageColors) {
/*  89 */     this.useImageColors = useImageColors;
/*     */   }
/*     */   
/*     */   public boolean getUseImageColors() {
/*  93 */     return this.useImageColors;
/*     */   }
/*     */   
/*     */   public void setRoundThreads(boolean roundThreads) {
/*  97 */     this.roundThreads = roundThreads;
/*     */   }
/*     */   
/*     */   public boolean getRoundThreads() {
/* 101 */     return this.roundThreads;
/*     */   }
/*     */   
/*     */   public void setShadeCrossings(boolean shadeCrossings) {
/* 105 */     this.shadeCrossings = shadeCrossings;
/*     */   }
/*     */   
/*     */   public boolean getShadeCrossings() {
/* 109 */     return this.shadeCrossings;
/*     */   } public int filterRGB(int x, int y, int rgb) {
/*     */     float dX, dY, cX, cY;
/*     */     int lrgbX, lrgbY, v;
/* 113 */     x = (int)(x + this.xWidth + this.xGap / 2.0F);
/* 114 */     y = (int)(y + this.yWidth + this.yGap / 2.0F);
/* 115 */     float nx = ImageMath.mod(x, this.xWidth + this.xGap);
/* 116 */     float ny = ImageMath.mod(y, this.yWidth + this.yGap);
/* 117 */     int ix = (int)(x / (this.xWidth + this.xGap));
/* 118 */     int iy = (int)(y / (this.yWidth + this.yGap));
/* 119 */     boolean inX = (nx < this.xWidth);
/* 120 */     boolean inY = (ny < this.yWidth);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 125 */     if (this.roundThreads) {
/* 126 */       dX = Math.abs(this.xWidth / 2.0F - nx) / this.xWidth / 2.0F;
/* 127 */       dY = Math.abs(this.yWidth / 2.0F - ny) / this.yWidth / 2.0F;
/*     */     } else {
/* 129 */       dX = dY = 0.0F;
/*     */     } 
/*     */     
/* 132 */     if (this.shadeCrossings) {
/* 133 */       cX = ImageMath.smoothStep(this.xWidth / 2.0F, this.xWidth / 2.0F + this.xGap, Math.abs(this.xWidth / 2.0F - nx));
/* 134 */       cY = ImageMath.smoothStep(this.yWidth / 2.0F, this.yWidth / 2.0F + this.yGap, Math.abs(this.yWidth / 2.0F - ny));
/*     */     } else {
/* 136 */       cX = cY = 0.0F;
/*     */     } 
/*     */     
/* 139 */     if (this.useImageColors) {
/* 140 */       lrgbX = lrgbY = rgb;
/*     */     } else {
/* 142 */       lrgbX = this.rgbX;
/* 143 */       lrgbY = this.rgbY;
/*     */     } 
/*     */     
/* 146 */     int ixc = ix % this.cols;
/* 147 */     int iyr = iy % this.rows;
/* 148 */     int m = this.matrix[iyr][ixc];
/* 149 */     if (inX) {
/* 150 */       if (inY) {
/* 151 */         v = (m == 1) ? lrgbX : lrgbY;
/* 152 */         v = ImageMath.mixColors(2.0F * ((m == 1) ? dX : dY), v, -16777216);
/*     */       } else {
/* 154 */         if (this.shadeCrossings)
/* 155 */           if (m != this.matrix[(iy + 1) % this.rows][ixc]) {
/* 156 */             if (m == 0)
/* 157 */               cY = 1.0F - cY; 
/* 158 */             cY *= 0.5F;
/* 159 */             lrgbX = ImageMath.mixColors(cY, lrgbX, -16777216);
/* 160 */           } else if (m == 0) {
/* 161 */             lrgbX = ImageMath.mixColors(0.5F, lrgbX, -16777216);
/*     */           }  
/* 163 */         v = ImageMath.mixColors(2.0F * dX, lrgbX, -16777216);
/*     */       } 
/* 165 */     } else if (inY) {
/* 166 */       if (this.shadeCrossings)
/* 167 */         if (m != this.matrix[iyr][(ix + 1) % this.cols]) {
/* 168 */           if (m == 1)
/* 169 */             cX = 1.0F - cX; 
/* 170 */           cX *= 0.5F;
/* 171 */           lrgbY = ImageMath.mixColors(cX, lrgbY, -16777216);
/* 172 */         } else if (m == 1) {
/* 173 */           lrgbY = ImageMath.mixColors(0.5F, lrgbY, -16777216);
/*     */         }  
/* 175 */       v = ImageMath.mixColors(2.0F * dY, lrgbY, -16777216);
/*     */     } else {
/* 177 */       v = 0;
/* 178 */     }  return v;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 182 */     return "Texture/Weave...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\WeaveFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */