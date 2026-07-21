/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Point;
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
/*     */ 
/*     */ public class GradientFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*     */   public static final int LINEAR = 0;
/*     */   public static final int BILINEAR = 1;
/*     */   public static final int RADIAL = 2;
/*     */   public static final int CONICAL = 3;
/*     */   public static final int BICONICAL = 4;
/*     */   public static final int SQUARE = 5;
/*     */   public static final int INT_LINEAR = 0;
/*     */   public static final int INT_CIRCLE_UP = 1;
/*     */   public static final int INT_CIRCLE_DOWN = 2;
/*     */   public static final int INT_SMOOTH = 3;
/*  41 */   private float angle = 0.0F;
/*  42 */   private int color1 = -16777216;
/*  43 */   private int color2 = -1;
/*  44 */   private Point p1 = new Point(0, 0); private Point p2 = new Point(64, 64);
/*     */   private boolean repeat = false;
/*     */   private float x1;
/*     */   private float y1;
/*     */   private float dx;
/*     */   private float dy;
/*  50 */   private Colormap colormap = null;
/*     */   private int type;
/*  52 */   private int interpolation = 0;
/*  53 */   private int paintMode = 1;
/*     */ 
/*     */   
/*     */   public GradientFilter() {}
/*     */   
/*     */   public GradientFilter(Point p1, Point p2, int color1, int color2, boolean repeat, int type, int interpolation) {
/*  59 */     this.p1 = p1;
/*  60 */     this.p2 = p2;
/*  61 */     this.color1 = color1;
/*  62 */     this.color2 = color2;
/*  63 */     this.repeat = repeat;
/*  64 */     this.type = type;
/*  65 */     this.interpolation = interpolation;
/*  66 */     this.colormap = new LinearColormap(color1, color2);
/*     */   }
/*     */   
/*     */   public void setPoint1(Point point1) {
/*  70 */     this.p1 = point1;
/*     */   }
/*     */   
/*     */   public Point getPoint1() {
/*  74 */     return this.p1;
/*     */   }
/*     */   
/*     */   public void setPoint2(Point point2) {
/*  78 */     this.p2 = point2;
/*     */   }
/*     */   
/*     */   public Point getPoint2() {
/*  82 */     return this.p2;
/*     */   }
/*     */   
/*     */   public void setType(int type) {
/*  86 */     this.type = type;
/*     */   }
/*     */   
/*     */   public int getType() {
/*  90 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setInterpolation(int interpolation) {
/*  94 */     this.interpolation = interpolation;
/*     */   }
/*     */   
/*     */   public int getInterpolation() {
/*  98 */     return this.interpolation;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/* 102 */     this.angle = angle;
/* 103 */     this.p2 = new Point((int)(64.0D * Math.cos(angle)), (int)(64.0D * Math.sin(angle)));
/*     */   }
/*     */   
/*     */   public float getAngle() {
/* 107 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/* 111 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/* 115 */     return this.colormap;
/*     */   }
/*     */   
/*     */   public void setPaintMode(int paintMode) {
/* 119 */     this.paintMode = paintMode;
/*     */   }
/*     */   
/*     */   public int getPaintMode() {
/* 123 */     return this.paintMode;
/*     */   }
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*     */     float y1, y2;
/* 127 */     int width = src.getWidth();
/* 128 */     int height = src.getHeight();
/*     */     
/* 130 */     if (dst == null) {
/* 131 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/*     */ 
/*     */     
/* 135 */     float x1 = this.p1.x;
/* 136 */     float x2 = this.p2.x;
/*     */     
/* 138 */     if (x1 > x2 && this.type != 2) {
/* 139 */       y1 = x1;
/* 140 */       x1 = x2;
/* 141 */       x2 = y1;
/* 142 */       y1 = this.p2.y;
/* 143 */       y2 = this.p1.y;
/* 144 */       int rgb1 = this.color2;
/* 145 */       int rgb2 = this.color1;
/*     */     } else {
/* 147 */       y1 = this.p1.y;
/* 148 */       y2 = this.p2.y;
/* 149 */       int rgb1 = this.color1;
/* 150 */       int rgb2 = this.color2;
/*     */     } 
/* 152 */     float dx = x2 - x1;
/* 153 */     float dy = y2 - y1;
/* 154 */     float lenSq = dx * dx + dy * dy;
/* 155 */     this.x1 = x1;
/* 156 */     this.y1 = y1;
/* 157 */     if (lenSq >= Float.MIN_VALUE) {
/* 158 */       dx /= lenSq;
/* 159 */       dy /= lenSq;
/* 160 */       if (this.repeat) {
/* 161 */         dx %= 1.0F;
/* 162 */         dy %= 1.0F;
/*     */       } 
/*     */     } 
/* 165 */     this.dx = dx;
/* 166 */     this.dy = dy;
/*     */     
/* 168 */     int[] pixels = new int[width];
/* 169 */     for (int y = 0; y < height; y++) {
/* 170 */       getRGB(src, 0, y, width, 1, pixels);
/* 171 */       switch (this.type) {
/*     */         case 0:
/*     */         case 1:
/* 174 */           linearGradient(pixels, y, width, 1);
/*     */           break;
/*     */         case 2:
/* 177 */           radialGradient(pixels, y, width, 1);
/*     */           break;
/*     */         case 3:
/*     */         case 4:
/* 181 */           conicalGradient(pixels, y, width, 1);
/*     */           break;
/*     */         case 5:
/* 184 */           squareGradient(pixels, y, width, 1);
/*     */           break;
/*     */       } 
/* 187 */       setRGB(dst, 0, y, width, 1, pixels);
/*     */     } 
/* 189 */     return dst;
/*     */   }
/*     */   
/*     */   private void repeatGradient(int[] pixels, int w, int h, float rowrel, float dx, float dy) {
/* 193 */     int off = 0;
/* 194 */     for (int y = 0; y < h; y++) {
/* 195 */       float colrel = rowrel;
/* 196 */       int j = w;
/*     */       
/* 198 */       while (--j >= 0) {
/* 199 */         int rgb; if (this.type == 1) {
/* 200 */           rgb = this.colormap.getColor(map(ImageMath.triangle(colrel)));
/*     */         } else {
/* 202 */           rgb = this.colormap.getColor(map(ImageMath.mod(colrel, 1.0F)));
/* 203 */         }  pixels[off] = PixelUtils.combinePixels(rgb, pixels[off], this.paintMode);
/* 204 */         off++;
/* 205 */         colrel += dx;
/*     */       } 
/* 207 */       rowrel += dy;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void singleGradient(int[] pixels, int w, int h, float rowrel, float dx, float dy) {
/* 212 */     int off = 0;
/* 213 */     for (int y = 0; y < h; y++) {
/* 214 */       float colrel = rowrel;
/* 215 */       int j = w;
/*     */       
/* 217 */       if (colrel <= 0.0D) {
/* 218 */         int rgb = this.colormap.getColor(0.0F);
/*     */         do {
/* 220 */           pixels[off] = PixelUtils.combinePixels(rgb, pixels[off], this.paintMode);
/* 221 */           off++;
/* 222 */           colrel += dx;
/* 223 */         } while (--j > 0 && colrel <= 0.0D);
/*     */       } 
/* 225 */       while (colrel < 1.0D && --j >= 0) {
/* 226 */         int rgb; if (this.type == 1) {
/* 227 */           rgb = this.colormap.getColor(map(ImageMath.triangle(colrel)));
/*     */         } else {
/* 229 */           rgb = this.colormap.getColor(map(colrel));
/* 230 */         }  pixels[off] = PixelUtils.combinePixels(rgb, pixels[off], this.paintMode);
/* 231 */         off++;
/* 232 */         colrel += dx;
/*     */       } 
/* 234 */       if (j > 0) {
/* 235 */         int rgb; if (this.type == 1) {
/* 236 */           rgb = this.colormap.getColor(0.0F);
/*     */         } else {
/* 238 */           rgb = this.colormap.getColor(1.0F);
/*     */         }  do {
/* 240 */           pixels[off] = PixelUtils.combinePixels(rgb, pixels[off], this.paintMode);
/* 241 */           off++;
/* 242 */         } while (--j > 0);
/*     */       } 
/* 244 */       rowrel += dy;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void linearGradient(int[] pixels, int y, int w, int h) {
/* 249 */     int x = 0;
/* 250 */     float rowrel = (x - this.x1) * this.dx + (y - this.y1) * this.dy;
/* 251 */     if (this.repeat) {
/* 252 */       repeatGradient(pixels, w, h, rowrel, this.dx, this.dy);
/*     */     } else {
/* 254 */       singleGradient(pixels, w, h, rowrel, this.dx, this.dy);
/*     */     } 
/*     */   }
/*     */   private void radialGradient(int[] pixels, int y, int w, int h) {
/* 258 */     int off = 0;
/* 259 */     float radius = distance((this.p2.x - this.p1.x), (this.p2.y - this.p1.y));
/* 260 */     for (int x = 0; x < w; x++) {
/* 261 */       float distance = distance((x - this.p1.x), (y - this.p1.y));
/* 262 */       float ratio = distance / radius;
/* 263 */       if (this.repeat) {
/* 264 */         ratio %= 2.0F;
/* 265 */       } else if (ratio > 1.0D) {
/* 266 */         ratio = 1.0F;
/* 267 */       }  int rgb = this.colormap.getColor(map(ratio));
/* 268 */       pixels[off] = PixelUtils.combinePixels(rgb, pixels[off], this.paintMode);
/* 269 */       off++;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void squareGradient(int[] pixels, int y, int w, int h) {
/* 274 */     int off = 0;
/* 275 */     float radius = Math.max(Math.abs(this.p2.x - this.p1.x), Math.abs(this.p2.y - this.p1.y));
/* 276 */     for (int x = 0; x < w; x++) {
/* 277 */       float distance = Math.max(Math.abs(x - this.p1.x), Math.abs(y - this.p1.y));
/* 278 */       float ratio = distance / radius;
/* 279 */       if (this.repeat) {
/* 280 */         ratio %= 2.0F;
/* 281 */       } else if (ratio > 1.0D) {
/* 282 */         ratio = 1.0F;
/* 283 */       }  int rgb = this.colormap.getColor(map(ratio));
/* 284 */       pixels[off] = PixelUtils.combinePixels(rgb, pixels[off], this.paintMode);
/* 285 */       off++;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void conicalGradient(int[] pixels, int y, int w, int h) {
/* 290 */     int off = 0;
/* 291 */     float angle0 = (float)Math.atan2((this.p2.x - this.p1.x), (this.p2.y - this.p1.y));
/* 292 */     for (int x = 0; x < w; x++) {
/* 293 */       float angle = (float)(Math.atan2((x - this.p1.x), (y - this.p1.y)) - angle0) / 6.2831855F;
/* 294 */       angle++;
/* 295 */       angle %= 1.0F;
/* 296 */       if (this.type == 4)
/* 297 */         angle = ImageMath.triangle(angle); 
/* 298 */       int rgb = this.colormap.getColor(map(angle));
/* 299 */       pixels[off] = PixelUtils.combinePixels(rgb, pixels[off], this.paintMode);
/* 300 */       off++;
/*     */     } 
/*     */   }
/*     */   
/*     */   private float map(float v) {
/* 305 */     if (this.repeat)
/* 306 */       v = (v > 1.0D) ? (2.0F - v) : v; 
/* 307 */     switch (this.interpolation) {
/*     */       case 1:
/* 309 */         v = ImageMath.circleUp(ImageMath.clamp(v, 0.0F, 1.0F));
/*     */         break;
/*     */       case 2:
/* 312 */         v = ImageMath.circleDown(ImageMath.clamp(v, 0.0F, 1.0F));
/*     */         break;
/*     */       case 3:
/* 315 */         v = ImageMath.smoothStep(0.0F, 1.0F, v);
/*     */         break;
/*     */     } 
/* 318 */     return v;
/*     */   }
/*     */   
/*     */   private float distance(float a, float b) {
/* 322 */     return (float)Math.sqrt((a * a + b * b));
/*     */   }
/*     */   
/*     */   public String toString() {
/* 326 */     return "Other/Gradient Fill...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\GradientFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */