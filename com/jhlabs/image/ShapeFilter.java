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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShapeFilter
/*     */   extends WholeImageFilter
/*     */ {
/*     */   public static final int LINEAR = 0;
/*     */   public static final int CIRCLE_UP = 1;
/*     */   public static final int CIRCLE_DOWN = 2;
/*     */   public static final int SMOOTH = 3;
/*  36 */   private float factor = 1.0F;
/*     */   
/*     */   protected Colormap colormap;
/*     */   private boolean useAlpha = true;
/*     */   private boolean invert = false;
/*     */   private boolean merge = false;
/*     */   private int type;
/*     */   private static final int one = 41;
/*  44 */   private static final int sqrt2 = (int)(41.0D * Math.sqrt(2.0D));
/*  45 */   private static final int sqrt5 = (int)(41.0D * Math.sqrt(5.0D));
/*     */   
/*     */   public ShapeFilter() {
/*  48 */     this.colormap = new LinearColormap();
/*     */   }
/*     */   
/*     */   public void setFactor(float factor) {
/*  52 */     this.factor = factor;
/*     */   }
/*     */   
/*     */   public float getFactor() {
/*  56 */     return this.factor;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/*  60 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/*  64 */     return this.colormap;
/*     */   }
/*     */   
/*     */   public void setUseAlpha(boolean useAlpha) {
/*  68 */     this.useAlpha = useAlpha;
/*     */   }
/*     */   
/*     */   public boolean getUseAlpha() {
/*  72 */     return this.useAlpha;
/*     */   }
/*     */   
/*     */   public void setType(int type) {
/*  76 */     this.type = type;
/*     */   }
/*     */   
/*     */   public int getType() {
/*  80 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setInvert(boolean invert) {
/*  84 */     this.invert = invert;
/*     */   }
/*     */   
/*     */   public boolean getInvert() {
/*  88 */     return this.invert;
/*     */   }
/*     */   
/*     */   public void setMerge(boolean merge) {
/*  92 */     this.merge = merge;
/*     */   }
/*     */   
/*     */   public boolean getMerge() {
/*  96 */     return this.merge;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 100 */     int[] map = new int[width * height];
/* 101 */     makeMap(inPixels, map, width, height);
/* 102 */     int max = distanceMap(map, width, height);
/* 103 */     applyMap(map, inPixels, width, height, max);
/*     */     
/* 105 */     return inPixels;
/*     */   }
/*     */   
/*     */   public int distanceMap(int[] map, int width, int height) {
/* 109 */     int xmax = width - 3;
/* 110 */     int ymax = height - 3;
/* 111 */     int max = 0;
/*     */     
/*     */     int y;
/* 114 */     for (y = 0; y < height; y++) {
/* 115 */       for (int x = 0; x < width; x++) {
/* 116 */         int offset = x + y * width;
/* 117 */         if (map[offset] > 0) {
/* 118 */           int v; if (x < 2 || x > xmax || y < 2 || y > ymax) {
/* 119 */             v = setEdgeValue(x, y, map, width, offset, xmax, ymax);
/*     */           } else {
/* 121 */             v = setValue(map, width, offset);
/* 122 */           }  if (v > max)
/* 123 */             max = v; 
/*     */         } 
/*     */       } 
/*     */     } 
/* 127 */     for (y = height - 1; y >= 0; y--) {
/* 128 */       for (int x = width - 1; x >= 0; x--) {
/* 129 */         int offset = x + y * width;
/* 130 */         if (map[offset] > 0) {
/* 131 */           int v; if (x < 2 || x > xmax || y < 2 || y > ymax) {
/* 132 */             v = setEdgeValue(x, y, map, width, offset, xmax, ymax);
/*     */           } else {
/* 134 */             v = setValue(map, width, offset);
/* 135 */           }  if (v > max)
/* 136 */             max = v; 
/*     */         } 
/*     */       } 
/*     */     } 
/* 140 */     return max;
/*     */   }
/*     */   
/*     */   private void makeMap(int[] pixels, int[] map, int width, int height) {
/* 144 */     for (int y = 0; y < height; y++) {
/* 145 */       for (int x = 0; x < width; x++) {
/* 146 */         int offset = x + y * width;
/* 147 */         int b = this.useAlpha ? (pixels[offset] >> 24 & 0xFF) : PixelUtils.brightness(pixels[offset]);
/*     */         
/* 149 */         map[offset] = b * 41 / 10;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void applyMap(int[] map, int[] pixels, int width, int height, int max) {
/* 155 */     if (max == 0)
/* 156 */       max = 1; 
/* 157 */     for (int y = 0; y < height; y++) {
/* 158 */       for (int x = 0; x < width; x++) {
/* 159 */         int offset = x + y * width;
/* 160 */         int m = map[offset];
/* 161 */         float v = 0.0F;
/* 162 */         int sa = 0, sr = 0, sg = 0, sb = 0;
/*     */         
/* 164 */         if (m == 0) {
/*     */           
/* 166 */           sa = sr = sg = sb = 0;
/* 167 */           sa = pixels[offset] >> 24 & 0xFF;
/*     */         } else {
/*     */           
/* 170 */           v = ImageMath.clamp(this.factor * m / max, 0.0F, 1.0F);
/* 171 */           switch (this.type) {
/*     */             case 1:
/* 173 */               v = ImageMath.circleUp(v);
/*     */               break;
/*     */             case 2:
/* 176 */               v = ImageMath.circleDown(v);
/*     */               break;
/*     */             case 3:
/* 179 */               v = ImageMath.smoothStep(0.0F, 1.0F, v);
/*     */               break;
/*     */           } 
/*     */           
/* 183 */           if (this.colormap == null) {
/* 184 */             sr = sg = sb = (int)(v * 255.0F);
/*     */           } else {
/* 186 */             int c = this.colormap.getColor(v);
/*     */             
/* 188 */             sr = c >> 16 & 0xFF;
/* 189 */             sg = c >> 8 & 0xFF;
/* 190 */             sb = c & 0xFF;
/*     */           } 
/*     */           
/* 193 */           sa = this.useAlpha ? (pixels[offset] >> 24 & 0xFF) : PixelUtils.brightness(pixels[offset]);
/*     */ 
/*     */           
/* 196 */           if (this.invert) {
/* 197 */             sr = 255 - sr;
/* 198 */             sg = 255 - sg;
/* 199 */             sb = 255 - sb;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 204 */         if (this.merge) {
/*     */           
/* 206 */           int transp = 255;
/* 207 */           int col = pixels[offset];
/*     */           
/* 209 */           int a = (col & 0xFF000000) >> 24;
/* 210 */           int r = (col & 0xFF0000) >> 16;
/* 211 */           int g = (col & 0xFF00) >> 8;
/* 212 */           int b = col & 0xFF;
/*     */           
/* 214 */           r = sr * r / transp;
/* 215 */           g = sg * g / transp;
/* 216 */           b = sb * b / transp;
/*     */ 
/*     */           
/* 219 */           if (r < 0)
/* 220 */             r = 0; 
/* 221 */           if (r > 255)
/* 222 */             r = 255; 
/* 223 */           if (g < 0)
/* 224 */             g = 0; 
/* 225 */           if (g > 255)
/* 226 */             g = 255; 
/* 227 */           if (b < 0)
/* 228 */             b = 0; 
/* 229 */           if (b > 255) {
/* 230 */             b = 255;
/*     */           }
/* 232 */           pixels[offset] = a << 24 | r << 16 | g << 8 | b;
/*     */         } else {
/*     */           
/* 235 */           pixels[offset] = sa << 24 | sr << 16 | sg << 8 | sb;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int setEdgeValue(int x, int y, int[] map, int width, int offset, int xmax, int ymax) {
/* 245 */     int r1 = offset - width - width - 2;
/* 246 */     int r2 = r1 + width;
/* 247 */     int r3 = r2 + width;
/* 248 */     int r4 = r3 + width;
/* 249 */     int r5 = r4 + width;
/*     */     
/* 251 */     if (y == 0 || x == 0 || y == ymax + 2 || x == xmax + 2) {
/* 252 */       map[offset] = 41; return 41;
/*     */     } 
/* 254 */     int v = map[r2 + 2] + 41;
/* 255 */     int min = v;
/*     */     
/* 257 */     v = map[r3 + 1] + 41;
/* 258 */     if (v < min) {
/* 259 */       min = v;
/*     */     }
/* 261 */     v = map[r3 + 3] + 41;
/* 262 */     if (v < min) {
/* 263 */       min = v;
/*     */     }
/* 265 */     v = map[r4 + 2] + 41;
/* 266 */     if (v < min) {
/* 267 */       min = v;
/*     */     }
/* 269 */     v = map[r2 + 1] + sqrt2;
/* 270 */     if (v < min) {
/* 271 */       min = v;
/*     */     }
/* 273 */     v = map[r2 + 3] + sqrt2;
/* 274 */     if (v < min) {
/* 275 */       min = v;
/*     */     }
/* 277 */     v = map[r4 + 1] + sqrt2;
/* 278 */     if (v < min) {
/* 279 */       min = v;
/*     */     }
/* 281 */     v = map[r4 + 3] + sqrt2;
/* 282 */     if (v < min) {
/* 283 */       min = v;
/*     */     }
/* 285 */     if (y == 1 || x == 1 || y == ymax + 1 || x == xmax + 1) {
/* 286 */       map[offset] = min; return min;
/*     */     } 
/* 288 */     v = map[r1 + 1] + sqrt5;
/* 289 */     if (v < min) {
/* 290 */       min = v;
/*     */     }
/* 292 */     v = map[r1 + 3] + sqrt5;
/* 293 */     if (v < min) {
/* 294 */       min = v;
/*     */     }
/* 296 */     v = map[r2 + 4] + sqrt5;
/* 297 */     if (v < min) {
/* 298 */       min = v;
/*     */     }
/* 300 */     v = map[r4 + 4] + sqrt5;
/* 301 */     if (v < min) {
/* 302 */       min = v;
/*     */     }
/* 304 */     v = map[r5 + 3] + sqrt5;
/* 305 */     if (v < min) {
/* 306 */       min = v;
/*     */     }
/* 308 */     v = map[r5 + 1] + sqrt5;
/* 309 */     if (v < min) {
/* 310 */       min = v;
/*     */     }
/* 312 */     v = map[r4] + sqrt5;
/* 313 */     if (v < min) {
/* 314 */       min = v;
/*     */     }
/* 316 */     v = map[r2] + sqrt5;
/* 317 */     if (v < min) {
/* 318 */       min = v;
/*     */     }
/* 320 */     map[offset] = min; return min;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int setValue(int[] map, int width, int offset) {
/* 327 */     int r1 = offset - width - width - 2;
/* 328 */     int r2 = r1 + width;
/* 329 */     int r3 = r2 + width;
/* 330 */     int r4 = r3 + width;
/* 331 */     int r5 = r4 + width;
/*     */     
/* 333 */     int v = map[r2 + 2] + 41;
/* 334 */     int min = v;
/* 335 */     v = map[r3 + 1] + 41;
/* 336 */     if (v < min)
/* 337 */       min = v; 
/* 338 */     v = map[r3 + 3] + 41;
/* 339 */     if (v < min)
/* 340 */       min = v; 
/* 341 */     v = map[r4 + 2] + 41;
/* 342 */     if (v < min) {
/* 343 */       min = v;
/*     */     }
/* 345 */     v = map[r2 + 1] + sqrt2;
/* 346 */     if (v < min)
/* 347 */       min = v; 
/* 348 */     v = map[r2 + 3] + sqrt2;
/* 349 */     if (v < min)
/* 350 */       min = v; 
/* 351 */     v = map[r4 + 1] + sqrt2;
/* 352 */     if (v < min)
/* 353 */       min = v; 
/* 354 */     v = map[r4 + 3] + sqrt2;
/* 355 */     if (v < min) {
/* 356 */       min = v;
/*     */     }
/* 358 */     v = map[r1 + 1] + sqrt5;
/* 359 */     if (v < min)
/* 360 */       min = v; 
/* 361 */     v = map[r1 + 3] + sqrt5;
/* 362 */     if (v < min)
/* 363 */       min = v; 
/* 364 */     v = map[r2 + 4] + sqrt5;
/* 365 */     if (v < min)
/* 366 */       min = v; 
/* 367 */     v = map[r4 + 4] + sqrt5;
/* 368 */     if (v < min)
/* 369 */       min = v; 
/* 370 */     v = map[r5 + 3] + sqrt5;
/* 371 */     if (v < min)
/* 372 */       min = v; 
/* 373 */     v = map[r5 + 1] + sqrt5;
/* 374 */     if (v < min)
/* 375 */       min = v; 
/* 376 */     v = map[r4] + sqrt5;
/* 377 */     if (v < min)
/* 378 */       min = v; 
/* 379 */     v = map[r2] + sqrt5;
/* 380 */     if (v < min) {
/* 381 */       min = v;
/*     */     }
/* 383 */     map[offset] = min; return min;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 387 */     return "Stylize/Shapeburst...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ShapeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */