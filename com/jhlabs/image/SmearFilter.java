/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import java.util.Random;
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
/*     */ public class SmearFilter
/*     */   extends WholeImageFilter
/*     */   implements Serializable
/*     */ {
/*     */   static final long serialVersionUID = 6491871753122667752L;
/*     */   public static final int CROSSES = 0;
/*     */   public static final int LINES = 1;
/*     */   public static final int CIRCLES = 2;
/*     */   public static final int SQUARES = 3;
/*  33 */   private Colormap colormap = new LinearColormap();
/*  34 */   private float angle = 0.0F;
/*  35 */   private float density = 0.5F;
/*  36 */   private float scatter = 0.0F;
/*  37 */   private int distance = 8;
/*     */   private Random randomGenerator;
/*  39 */   private long seed = 567L;
/*  40 */   private int shape = 1;
/*  41 */   private float mix = 0.5F;
/*  42 */   private int fadeout = 0;
/*     */   private boolean background = false;
/*     */   
/*     */   public SmearFilter() {
/*  46 */     this.randomGenerator = new Random();
/*     */   }
/*     */   
/*     */   public void setShape(int shape) {
/*  50 */     this.shape = shape;
/*     */   }
/*     */   
/*     */   public int getShape() {
/*  54 */     return this.shape;
/*     */   }
/*     */   
/*     */   public void setDistance(int distance) {
/*  58 */     this.distance = distance;
/*     */   }
/*     */   
/*     */   public int getDistance() {
/*  62 */     return this.distance;
/*     */   }
/*     */   
/*     */   public void setDensity(float density) {
/*  66 */     this.density = density;
/*     */   }
/*     */   
/*     */   public float getDensity() {
/*  70 */     return this.density;
/*     */   }
/*     */   
/*     */   public void setScatter(float scatter) {
/*  74 */     this.scatter = scatter;
/*     */   }
/*     */   
/*     */   public float getScatter() {
/*  78 */     return this.scatter;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  82 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  86 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setMix(float mix) {
/*  90 */     this.mix = mix;
/*     */   }
/*     */   
/*     */   public float getMix() {
/*  94 */     return this.mix;
/*     */   }
/*     */   
/*     */   public void setFadeout(int fadeout) {
/*  98 */     this.fadeout = fadeout;
/*     */   }
/*     */   
/*     */   public int getFadeout() {
/* 102 */     return this.fadeout;
/*     */   }
/*     */   
/*     */   public void setBackground(boolean background) {
/* 106 */     this.background = background;
/*     */   }
/*     */   
/*     */   public boolean getBackground() {
/* 110 */     return this.background;
/*     */   }
/*     */   
/*     */   public void randomize() {
/* 114 */     this.seed = (new Date()).getTime();
/*     */   }
/*     */   
/*     */   private float random(float low, float high) {
/* 118 */     return low + (high - low) * this.randomGenerator.nextFloat();
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 122 */     int numShapes, radius, radius2, outPixels[] = new int[width * height];
/*     */     
/* 124 */     this.randomGenerator.setSeed(this.seed);
/* 125 */     float sinAngle = (float)Math.sin(this.angle);
/* 126 */     float cosAngle = (float)Math.cos(this.angle);
/*     */     
/* 128 */     int i = 0;
/*     */ 
/*     */     
/* 131 */     for (int y = 0; y < height; y++) {
/* 132 */       for (int x = 0; x < width; x++) {
/* 133 */         outPixels[i] = this.background ? -1 : inPixels[i];
/* 134 */         i++;
/*     */       } 
/*     */     } 
/* 137 */     switch (this.shape) {
/*     */       
/*     */       case 0:
/* 140 */         numShapes = (int)(2.0F * this.density * width * height / (this.distance + 1));
/* 141 */         for (i = 0; i < numShapes; i++) {
/* 142 */           int x = (this.randomGenerator.nextInt() & Integer.MAX_VALUE) % width;
/* 143 */           int j = (this.randomGenerator.nextInt() & Integer.MAX_VALUE) % height;
/* 144 */           int length = this.randomGenerator.nextInt() % this.distance + 1;
/* 145 */           int rgb = inPixels[j * width + x];
/* 146 */           for (int x1 = x - length; x1 < x + length + 1; x1++) {
/* 147 */             if (x1 >= 0 && x1 < width) {
/* 148 */               int rgb2 = this.background ? -1 : outPixels[j * width + x1];
/* 149 */               outPixels[j * width + x1] = ImageMath.mixColors(this.mix, rgb2, rgb);
/*     */             } 
/*     */           } 
/* 152 */           for (int y1 = j - length; y1 < j + length + 1; y1++) {
/* 153 */             if (y1 >= 0 && y1 < height) {
/* 154 */               int rgb2 = this.background ? -1 : outPixels[y1 * width + x];
/* 155 */               outPixels[y1 * width + x] = ImageMath.mixColors(this.mix, rgb2, rgb);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         break;
/*     */       case 1:
/* 161 */         numShapes = (int)(2.0F * this.density * width * height / 2.0F);
/*     */         
/* 163 */         for (i = 0; i < numShapes; i++) {
/* 164 */           int ddx, ddy, sx = (this.randomGenerator.nextInt() & Integer.MAX_VALUE) % width;
/* 165 */           int sy = (this.randomGenerator.nextInt() & Integer.MAX_VALUE) % height;
/* 166 */           int rgb = inPixels[sy * width + sx];
/* 167 */           int length = (this.randomGenerator.nextInt() & Integer.MAX_VALUE) % this.distance;
/* 168 */           int dx = (int)(length * cosAngle);
/* 169 */           int dy = (int)(length * sinAngle);
/*     */           
/* 171 */           int x0 = sx - dx;
/* 172 */           int y0 = sy - dy;
/* 173 */           int x1 = sx + dx;
/* 174 */           int y1 = sy + dy;
/*     */ 
/*     */           
/* 177 */           if (x1 < x0) {
/* 178 */             ddx = -1;
/*     */           } else {
/* 180 */             ddx = 1;
/* 181 */           }  if (y1 < y0) {
/* 182 */             ddy = -1;
/*     */           } else {
/* 184 */             ddy = 1;
/* 185 */           }  dx = x1 - x0;
/* 186 */           dy = y1 - y0;
/* 187 */           dx = Math.abs(dx);
/* 188 */           dy = Math.abs(dy);
/* 189 */           int x = x0;
/* 190 */           int j = y0;
/*     */           
/* 192 */           if (x < width && x >= 0 && j < height && j >= 0) {
/* 193 */             int rgb2 = this.background ? -1 : outPixels[j * width + x];
/* 194 */             outPixels[j * width + x] = ImageMath.mixColors(this.mix, rgb2, rgb);
/*     */           } 
/* 196 */           if (Math.abs(dx) > Math.abs(dy)) {
/* 197 */             int d = 2 * dy - dx;
/* 198 */             int incrE = 2 * dy;
/* 199 */             int incrNE = 2 * (dy - dx);
/*     */             
/* 201 */             while (x != x1) {
/* 202 */               if (d <= 0) {
/* 203 */                 d += incrE;
/*     */               } else {
/* 205 */                 d += incrNE;
/* 206 */                 j += ddy;
/*     */               } 
/* 208 */               x += ddx;
/* 209 */               if (x < width && x >= 0 && j < height && j >= 0) {
/* 210 */                 int rgb2 = this.background ? -1 : outPixels[j * width + x];
/* 211 */                 outPixels[j * width + x] = ImageMath.mixColors(this.mix, rgb2, rgb);
/*     */               } 
/*     */             } 
/*     */           } else {
/* 215 */             int d = 2 * dx - dy;
/* 216 */             int incrE = 2 * dx;
/* 217 */             int incrNE = 2 * (dx - dy);
/*     */             
/* 219 */             while (j != y1) {
/* 220 */               if (d <= 0) {
/* 221 */                 d += incrE;
/*     */               } else {
/* 223 */                 d += incrNE;
/* 224 */                 x += ddx;
/*     */               } 
/* 226 */               j += ddy;
/* 227 */               if (x < width && x >= 0 && j < height && j >= 0) {
/* 228 */                 int rgb2 = this.background ? -1 : outPixels[j * width + x];
/* 229 */                 outPixels[j * width + x] = ImageMath.mixColors(this.mix, rgb2, rgb);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         break;
/*     */       case 2:
/*     */       case 3:
/* 237 */         radius = this.distance + 1;
/* 238 */         radius2 = radius * radius;
/* 239 */         numShapes = (int)(2.0F * this.density * width * height / radius);
/* 240 */         for (i = 0; i < numShapes; i++) {
/* 241 */           int sx = (this.randomGenerator.nextInt() & Integer.MAX_VALUE) % width;
/* 242 */           int sy = (this.randomGenerator.nextInt() & Integer.MAX_VALUE) % height;
/* 243 */           int rgb = inPixels[sy * width + sx];
/* 244 */           for (int x = sx - radius; x < sx + radius + 1; x++) {
/* 245 */             for (int j = sy - radius; j < sy + radius + 1; j++) {
/*     */               int f;
/* 247 */               if (this.shape == 2) {
/* 248 */                 f = (x - sx) * (x - sx) + (j - sy) * (j - sy);
/*     */               } else {
/* 250 */                 f = 0;
/* 251 */               }  if (x >= 0 && x < width && j >= 0 && j < height && f <= radius2) {
/* 252 */                 int rgb2 = this.background ? -1 : outPixels[j * width + x];
/* 253 */                 outPixels[j * width + x] = ImageMath.mixColors(this.mix, rgb2, rgb);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         break;
/*     */     } 
/* 260 */     return outPixels;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 264 */     return "Effects/Smear...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SmearFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */