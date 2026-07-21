/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.FFT;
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
/*     */ public class LensBlurFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  30 */   private float radius = 10.0F;
/*  31 */   private float bloom = 2.0F;
/*  32 */   private float bloomThreshold = 192.0F;
/*  33 */   private float angle = 0.0F;
/*  34 */   private int sides = 5;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRadius(float radius) {
/*  41 */     this.radius = radius;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRadius() {
/*  49 */     return this.radius;
/*     */   }
/*     */   
/*     */   public void setSides(int sides) {
/*  53 */     this.sides = sides;
/*     */   }
/*     */   
/*     */   public int getSides() {
/*  57 */     return this.sides;
/*     */   }
/*     */   
/*     */   public void setBloom(float bloom) {
/*  61 */     this.bloom = bloom;
/*     */   }
/*     */   
/*     */   public float getBloom() {
/*  65 */     return this.bloom;
/*     */   }
/*     */   
/*     */   public void setBloomThreshold(float bloomThreshold) {
/*  69 */     this.bloomThreshold = bloomThreshold;
/*     */   }
/*     */   
/*     */   public float getBloomThreshold() {
/*  73 */     return this.bloomThreshold;
/*     */   }
/*     */ 
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  78 */     int width = src.getWidth();
/*  79 */     int height = src.getHeight();
/*  80 */     int rows = 1, cols = 1;
/*  81 */     int log2rows = 0, log2cols = 0;
/*  82 */     int iradius = (int)Math.ceil(this.radius);
/*  83 */     int tileWidth = 128;
/*  84 */     int tileHeight = tileWidth;
/*     */     
/*  86 */     int adjustedWidth = width + iradius * 2;
/*  87 */     int adjustedHeight = height + iradius * 2;
/*     */     
/*  89 */     tileWidth = (iradius < 32) ? Math.min(128, width + 2 * iradius) : Math.min(256, width + 2 * iradius);
/*  90 */     tileHeight = (iradius < 32) ? Math.min(128, height + 2 * iradius) : Math.min(256, height + 2 * iradius);
/*     */     
/*  92 */     if (dst == null) {
/*  93 */       dst = new BufferedImage(width, height, 2);
/*     */     }
/*  95 */     while (rows < tileHeight) {
/*  96 */       rows *= 2;
/*  97 */       log2rows++;
/*     */     } 
/*  99 */     while (cols < tileWidth) {
/* 100 */       cols *= 2;
/* 101 */       log2cols++;
/*     */     } 
/* 103 */     int w = cols;
/* 104 */     int h = rows;
/*     */     
/* 106 */     tileWidth = w;
/* 107 */     tileHeight = h;
/*     */     
/* 109 */     FFT fft = new FFT(Math.max(log2rows, log2cols));
/*     */     
/* 111 */     int[] rgb = new int[w * h];
/* 112 */     float[][] mask = new float[2][w * h];
/* 113 */     float[][] gb = new float[2][w * h];
/* 114 */     float[][] ar = new float[2][w * h];
/*     */ 
/*     */     
/* 117 */     double polyAngle = Math.PI / this.sides;
/* 118 */     double polyScale = 1.0D / Math.cos(polyAngle);
/* 119 */     double r2 = (this.radius * this.radius);
/* 120 */     double rangle = Math.toRadians(this.angle);
/* 121 */     float total = 0.0F;
/* 122 */     int i = 0; int y;
/* 123 */     for (y = 0; y < h; y++) {
/* 124 */       for (int x = 0; x < w; x++) {
/* 125 */         double dx = (x - w / 2.0F);
/* 126 */         double dy = (y - h / 2.0F);
/* 127 */         double r = dx * dx + dy * dy;
/* 128 */         double f = (r < r2) ? 1.0D : 0.0D;
/* 129 */         if (f != 0.0D) {
/* 130 */           r = Math.sqrt(r);
/* 131 */           if (this.sides != 0) {
/* 132 */             double a = Math.atan2(dy, dx) + rangle;
/* 133 */             a = ImageMath.mod(a, polyAngle * 2.0D) - polyAngle;
/* 134 */             f = Math.cos(a) * polyScale;
/*     */           } else {
/* 136 */             f = 1.0D;
/* 137 */           }  f = (f * r < this.radius) ? 1.0D : 0.0D;
/*     */         } 
/* 139 */         total += (float)f;
/*     */         
/* 141 */         mask[0][i] = (float)f;
/* 142 */         mask[1][i] = 0.0F;
/* 143 */         i++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 148 */     i = 0;
/* 149 */     for (y = 0; y < h; y++) {
/* 150 */       for (int x = 0; x < w; x++) {
/* 151 */         mask[0][i] = mask[0][i] / total;
/* 152 */         i++;
/*     */       } 
/*     */     } 
/*     */     
/* 156 */     fft.transform2D(mask[0], mask[1], w, h, true);
/*     */     int tileY;
/* 158 */     for (tileY = -iradius; tileY < height; tileY += tileHeight - 2 * iradius) {
/* 159 */       int tileX; for (tileX = -iradius; tileX < width; tileX += tileWidth - 2 * iradius) {
/*     */ 
/*     */ 
/*     */         
/* 163 */         int tx = tileX, ty = tileY, tw = tileWidth, th = tileHeight;
/* 164 */         int fx = 0, fy = 0;
/* 165 */         if (tx < 0) {
/* 166 */           tw += tx;
/* 167 */           fx -= tx;
/* 168 */           tx = 0;
/*     */         } 
/* 170 */         if (ty < 0) {
/* 171 */           th += ty;
/* 172 */           fy -= ty;
/* 173 */           ty = 0;
/*     */         } 
/* 175 */         if (tx + tw > width)
/* 176 */           tw = width - tx; 
/* 177 */         if (ty + th > height)
/* 178 */           th = height - ty; 
/* 179 */         src.getRGB(tx, ty, tw, th, rgb, fy * w + fx, w);
/*     */ 
/*     */         
/* 182 */         i = 0; int j;
/* 183 */         for (j = 0; j < h; j++) {
/* 184 */           int m, imageY = j + tileY;
/*     */           
/* 186 */           if (imageY < 0) {
/* 187 */             m = fy;
/* 188 */           } else if (imageY > height) {
/* 189 */             m = fy + th - 1;
/*     */           } else {
/* 191 */             m = j;
/* 192 */           }  m *= w;
/* 193 */           for (int x = 0; x < w; x++) {
/* 194 */             int n, imageX = x + tileX;
/*     */             
/* 196 */             if (imageX < 0) {
/* 197 */               n = fx;
/* 198 */             } else if (imageX > width) {
/* 199 */               n = fx + tw - 1;
/*     */             } else {
/* 201 */               n = x;
/* 202 */             }  n += m;
/*     */             
/* 204 */             ar[0][i] = (rgb[n] >> 24 & 0xFF);
/* 205 */             float r = (rgb[n] >> 16 & 0xFF);
/* 206 */             float g = (rgb[n] >> 8 & 0xFF);
/* 207 */             float b = (rgb[n] & 0xFF);
/*     */ 
/*     */             
/* 210 */             if (r > this.bloomThreshold) {
/* 211 */               r *= this.bloom;
/*     */             }
/* 213 */             if (g > this.bloomThreshold) {
/* 214 */               g *= this.bloom;
/*     */             }
/* 216 */             if (b > this.bloomThreshold) {
/* 217 */               b *= this.bloom;
/*     */             }
/*     */             
/* 220 */             ar[1][i] = r;
/* 221 */             gb[0][i] = g;
/* 222 */             gb[1][i] = b;
/*     */             
/* 224 */             i++;
/* 225 */             n++;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 230 */         fft.transform2D(ar[0], ar[1], cols, rows, true);
/* 231 */         fft.transform2D(gb[0], gb[1], cols, rows, true);
/*     */ 
/*     */         
/* 234 */         i = 0;
/* 235 */         for (j = 0; j < h; j++) {
/* 236 */           for (int x = 0; x < w; x++) {
/* 237 */             float re = ar[0][i];
/* 238 */             float im = ar[1][i];
/* 239 */             float rem = mask[0][i];
/* 240 */             float imm = mask[1][i];
/* 241 */             ar[0][i] = re * rem - im * imm;
/* 242 */             ar[1][i] = re * imm + im * rem;
/*     */             
/* 244 */             re = gb[0][i];
/* 245 */             im = gb[1][i];
/* 246 */             gb[0][i] = re * rem - im * imm;
/* 247 */             gb[1][i] = re * imm + im * rem;
/* 248 */             i++;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 253 */         fft.transform2D(ar[0], ar[1], cols, rows, false);
/* 254 */         fft.transform2D(gb[0], gb[1], cols, rows, false);
/*     */ 
/*     */         
/* 257 */         int row_flip = w >> 1;
/* 258 */         int col_flip = h >> 1;
/* 259 */         int index = 0;
/*     */ 
/*     */         
/* 262 */         for (int k = 0; k < w; k++) {
/* 263 */           int ym = k ^ row_flip;
/* 264 */           int yi = ym * cols;
/* 265 */           for (int x = 0; x < w; x++) {
/* 266 */             int xm = yi + (x ^ col_flip);
/* 267 */             int a = (int)ar[0][xm];
/* 268 */             int r = (int)ar[1][xm];
/* 269 */             int g = (int)gb[0][xm];
/* 270 */             int b = (int)gb[1][xm];
/*     */ 
/*     */             
/* 273 */             if (r > 255)
/* 274 */               r = 255; 
/* 275 */             if (g > 255)
/* 276 */               g = 255; 
/* 277 */             if (b > 255)
/* 278 */               b = 255; 
/* 279 */             int argb = a << 24 | r << 16 | g << 8 | b;
/* 280 */             rgb[index++] = argb;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 285 */         tx = tileX + iradius;
/* 286 */         ty = tileY + iradius;
/* 287 */         tw = tileWidth - 2 * iradius;
/* 288 */         th = tileHeight - 2 * iradius;
/* 289 */         if (tx + tw > width)
/* 290 */           tw = width - tx; 
/* 291 */         if (ty + th > height)
/* 292 */           th = height - ty; 
/* 293 */         dst.setRGB(tx, ty, tw, th, rgb, iradius * w + iradius, w);
/*     */       } 
/*     */     } 
/* 296 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 300 */     return "Blur/Lens Blur...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\LensBlurFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */