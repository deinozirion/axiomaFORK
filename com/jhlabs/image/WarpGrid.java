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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WarpGrid
/*     */   implements Serializable
/*     */ {
/*     */   static final long serialVersionUID = 4312410199770201968L;
/*  30 */   public float[] xGrid = null; public int rows; public int cols; private static final float m00 = -0.5F;
/*  31 */   public float[] yGrid = null; private static final float m01 = 1.5F; private static final float m02 = -1.5F;
/*     */   private static final float m03 = 0.5F;
/*     */   
/*     */   public WarpGrid(int rows, int cols, int w, int h) {
/*  35 */     this.rows = rows;
/*  36 */     this.cols = cols;
/*  37 */     this.xGrid = new float[rows * cols];
/*  38 */     this.yGrid = new float[rows * cols];
/*  39 */     int index = 0;
/*  40 */     for (int row = 0; row < rows; row++) {
/*  41 */       for (int col = 0; col < cols; col++) {
/*  42 */         this.xGrid[index] = col * (w - 1) / (cols - 1);
/*  43 */         this.yGrid[index] = row * (h - 1) / (rows - 1);
/*  44 */         index++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   private static final float m10 = 1.0F; private static final float m11 = -2.5F; private static final float m12 = 2.0F; private static final float m13 = -0.5F; private static final float m20 = -0.5F;
/*     */   private static final float m22 = 0.5F;
/*     */   private static final float m31 = 1.0F;
/*     */   
/*     */   public void addRow(int before) {
/*  53 */     int size = (this.rows + 1) * this.cols;
/*  54 */     float[] x = new float[size];
/*  55 */     float[] y = new float[size];
/*     */     
/*  57 */     this.rows++;
/*  58 */     int i = 0;
/*  59 */     int j = 0;
/*  60 */     for (int row = 0; row < this.rows; row++) {
/*  61 */       for (int col = 0; col < this.cols; col++) {
/*  62 */         int k = j + col;
/*  63 */         int l = i + col;
/*  64 */         if (row == before) {
/*  65 */           x[k] = (this.xGrid[l] + this.xGrid[k]) / 2.0F;
/*  66 */           y[k] = (this.yGrid[l] + this.yGrid[k]) / 2.0F;
/*     */         } else {
/*  68 */           x[k] = this.xGrid[l];
/*  69 */           y[k] = this.yGrid[l];
/*     */         } 
/*     */       } 
/*  72 */       if (row != before - 1)
/*  73 */         i += this.cols; 
/*  74 */       j += this.cols;
/*     */     } 
/*  76 */     this.xGrid = x;
/*  77 */     this.yGrid = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addCol(int before) {
/*  84 */     int size = this.rows * (this.cols + 1);
/*  85 */     float[] x = new float[size];
/*  86 */     float[] y = new float[size];
/*     */     
/*  88 */     this.cols++;
/*  89 */     int i = 0;
/*  90 */     int j = 0;
/*  91 */     for (int row = 0; row < this.rows; row++) {
/*     */ 
/*     */       
/*  94 */       for (int col = 0; col < this.cols; col++) {
/*  95 */         if (col == before) {
/*  96 */           x[j] = (this.xGrid[i] + this.xGrid[i - 1]) / 2.0F;
/*  97 */           y[j] = (this.yGrid[i] + this.yGrid[i - 1]) / 2.0F;
/*     */         } else {
/*  99 */           x[j] = this.xGrid[i];
/* 100 */           y[j] = this.yGrid[i];
/* 101 */           i++;
/*     */         } 
/* 103 */         j++;
/*     */       } 
/*     */     } 
/* 106 */     this.xGrid = x;
/* 107 */     this.yGrid = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeRow(int r) {
/* 114 */     int size = (this.rows - 1) * this.cols;
/* 115 */     float[] x = new float[size];
/* 116 */     float[] y = new float[size];
/*     */     
/* 118 */     this.rows--;
/* 119 */     int i = 0;
/* 120 */     int j = 0;
/* 121 */     for (int row = 0; row < this.rows; row++) {
/* 122 */       for (int col = 0; col < this.cols; col++) {
/* 123 */         int k = j + col;
/* 124 */         int l = i + col;
/* 125 */         x[k] = this.xGrid[l];
/* 126 */         y[k] = this.yGrid[l];
/*     */       } 
/* 128 */       if (row == r - 1)
/* 129 */         i += this.cols; 
/* 130 */       i += this.cols;
/* 131 */       j += this.cols;
/*     */     } 
/* 133 */     this.xGrid = x;
/* 134 */     this.yGrid = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeCol(int r) {
/* 141 */     int size = this.rows * (this.cols + 1);
/* 142 */     float[] x = new float[size];
/* 143 */     float[] y = new float[size];
/*     */     
/* 145 */     this.cols--;
/* 146 */     for (int row = 0; row < this.rows; row++) {
/* 147 */       int i = row * (this.cols + 1);
/* 148 */       int j = row * this.cols;
/* 149 */       for (int col = 0; col < this.cols; col++) {
/* 150 */         x[j] = this.xGrid[i];
/* 151 */         y[j] = this.yGrid[i];
/* 152 */         if (col == r - 1)
/* 153 */           i++; 
/* 154 */         i++;
/* 155 */         j++;
/*     */       } 
/*     */     } 
/* 158 */     this.xGrid = x;
/* 159 */     this.yGrid = y;
/*     */   }
/*     */   
/*     */   public void lerp(float t, WarpGrid destination, WarpGrid intermediate) {
/* 163 */     if (this.rows != destination.rows || this.cols != destination.cols)
/* 164 */       throw new IllegalArgumentException("source and destination are different sizes"); 
/* 165 */     if (this.rows != intermediate.rows || this.cols != intermediate.cols)
/* 166 */       throw new IllegalArgumentException("source and intermediate are different sizes"); 
/* 167 */     int index = 0;
/* 168 */     for (int row = 0; row < this.rows; row++) {
/* 169 */       for (int col = 0; col < this.cols; col++) {
/* 170 */         intermediate.xGrid[index] = ImageMath.lerp(t, this.xGrid[index], destination.xGrid[index]);
/* 171 */         intermediate.yGrid[index] = ImageMath.lerp(t, this.yGrid[index], destination.yGrid[index]);
/* 172 */         index++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void warp(int[] inPixels, int cols, int rows, WarpGrid sourceGrid, WarpGrid destGrid, int[] outPixels) {
/*     */     try {
/* 184 */       if (sourceGrid.rows != destGrid.rows || sourceGrid.cols != destGrid.cols) {
/* 185 */         throw new IllegalArgumentException("source and destination grids are different sizes");
/*     */       }
/* 187 */       int size = Math.max(cols, rows);
/* 188 */       float[] xrow = new float[size];
/* 189 */       float[] yrow = new float[size];
/* 190 */       float[] scale = new float[size + 1];
/* 191 */       float[] interpolated = new float[size + 1];
/*     */       
/* 193 */       int gridCols = sourceGrid.cols;
/* 194 */       int gridRows = sourceGrid.rows;
/*     */       
/* 196 */       WarpGrid splines = new WarpGrid(rows, gridCols, 1, 1);
/*     */       int u;
/* 198 */       for (u = 0; u < gridCols; u++) {
/* 199 */         int i = u;
/*     */         
/* 201 */         for (int k = 0; k < gridRows; k++) {
/* 202 */           xrow[k] = sourceGrid.xGrid[i];
/* 203 */           yrow[k] = sourceGrid.yGrid[i];
/* 204 */           i += gridCols;
/*     */         } 
/*     */         
/* 207 */         interpolateSpline(yrow, xrow, 0, gridRows, interpolated, 0, rows);
/*     */         
/* 209 */         i = u;
/* 210 */         for (int j = 0; j < rows; j++) {
/* 211 */           splines.xGrid[i] = interpolated[j];
/* 212 */           i += gridCols;
/*     */         } 
/*     */       } 
/*     */       
/* 216 */       for (u = 0; u < gridCols; u++) {
/* 217 */         int i = u;
/*     */         
/* 219 */         for (int k = 0; k < gridRows; k++) {
/* 220 */           xrow[k] = destGrid.xGrid[i];
/* 221 */           yrow[k] = destGrid.yGrid[i];
/* 222 */           i += gridCols;
/*     */         } 
/*     */         
/* 225 */         interpolateSpline(yrow, xrow, 0, gridRows, interpolated, 0, rows);
/*     */         
/* 227 */         i = u;
/* 228 */         for (int j = 0; j < rows; j++) {
/* 229 */           splines.yGrid[i] = interpolated[j];
/* 230 */           i += gridCols;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 235 */       int[] intermediate = new int[rows * cols];
/*     */       
/* 237 */       int offset = 0;
/* 238 */       for (int y = 0; y < rows; y++) {
/*     */         
/* 240 */         interpolateSpline(splines.xGrid, splines.yGrid, offset, gridCols, scale, 0, cols);
/* 241 */         scale[cols] = cols;
/* 242 */         ImageMath.resample(inPixels, intermediate, cols, y * cols, 1, scale);
/* 243 */         offset += gridCols;
/*     */       } 
/*     */ 
/*     */       
/* 247 */       splines = new WarpGrid(gridRows, cols, 1, 1);
/*     */       
/* 249 */       offset = 0;
/* 250 */       int offset2 = 0; int v;
/* 251 */       for (v = 0; v < gridRows; v++) {
/* 252 */         interpolateSpline(sourceGrid.xGrid, sourceGrid.yGrid, offset, gridCols, splines.xGrid, offset2, cols);
/* 253 */         offset += gridCols;
/* 254 */         offset2 += cols;
/*     */       } 
/*     */       
/* 257 */       offset = 0;
/* 258 */       offset2 = 0;
/* 259 */       for (v = 0; v < gridRows; v++) {
/* 260 */         interpolateSpline(destGrid.xGrid, destGrid.yGrid, offset, gridCols, splines.yGrid, offset2, cols);
/* 261 */         offset += gridCols;
/* 262 */         offset2 += cols;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 267 */       for (int x = 0; x < cols; x++) {
/* 268 */         int i = x;
/*     */         
/* 270 */         for (v = 0; v < gridRows; v++) {
/* 271 */           xrow[v] = splines.xGrid[i];
/* 272 */           yrow[v] = splines.yGrid[i];
/* 273 */           i += cols;
/*     */         } 
/*     */         
/* 276 */         interpolateSpline(xrow, yrow, 0, gridRows, scale, 0, rows);
/* 277 */         scale[rows] = rows;
/* 278 */         ImageMath.resample(intermediate, outPixels, rows, x, cols, scale);
/*     */       }
/*     */     
/* 281 */     } catch (Exception e) {
/* 282 */       e.printStackTrace();
/*     */     } 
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
/*     */   protected void interpolateSpline(float[] xKnots, float[] yKnots, int offset, int length, float[] splineY, int splineOffset, int splineLength) {
/* 299 */     int index = offset;
/* 300 */     int end = offset + length - 1;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 305 */     float x0 = xKnots[index];
/* 306 */     float k2 = yKnots[index], k1 = k2, k0 = k1;
/* 307 */     float x1 = xKnots[index + 1];
/* 308 */     float k3 = yKnots[index + 1];
/*     */     
/* 310 */     for (int i = 0; i < splineLength; i++) {
/* 311 */       if (index <= end && i > xKnots[index]) {
/* 312 */         k0 = k1;
/* 313 */         k1 = k2;
/* 314 */         k2 = k3;
/* 315 */         x0 = xKnots[index];
/* 316 */         index++;
/* 317 */         if (index <= end)
/* 318 */           x1 = xKnots[index]; 
/* 319 */         if (index < end) {
/* 320 */           k3 = yKnots[index + 1];
/*     */         } else {
/* 322 */           k3 = k2;
/*     */         } 
/* 324 */       }  float t = (i - x0) / (x1 - x0);
/* 325 */       float c3 = -0.5F * k0 + 1.5F * k1 + -1.5F * k2 + 0.5F * k3;
/* 326 */       float c2 = 1.0F * k0 + -2.5F * k1 + 2.0F * k2 + -0.5F * k3;
/* 327 */       float c1 = -0.5F * k0 + 0.5F * k2;
/* 328 */       float c0 = 1.0F * k1;
/*     */       
/* 330 */       splineY[splineOffset + i] = ((c3 * t + c2) * t + c1) * t + c0;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void interpolateSpline2(float[] xKnots, float[] yKnots, int offset, float[] splineY, int splineOffset, int splineLength) {
/* 335 */     int index = offset;
/*     */ 
/*     */ 
/*     */     
/* 339 */     float leftX = xKnots[index];
/* 340 */     float leftY = yKnots[index];
/* 341 */     float rightX = xKnots[index + 1];
/* 342 */     float rightY = yKnots[index + 1];
/*     */     
/* 344 */     for (int i = 0; i < splineLength; i++) {
/* 345 */       if (i > xKnots[index]) {
/* 346 */         leftX = xKnots[index];
/* 347 */         leftY = yKnots[index];
/* 348 */         index++;
/* 349 */         rightX = xKnots[index];
/* 350 */         rightY = yKnots[index];
/*     */       } 
/* 352 */       float f = (i - leftX) / (rightX - leftX);
/* 353 */       splineY[splineOffset + i] = leftY + f * (rightY - leftY);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\WarpGrid.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */