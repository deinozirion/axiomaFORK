/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Color;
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
/*     */ public class Gradient
/*     */   extends ArrayColormap
/*     */   implements Cloneable, Serializable
/*     */ {
/*     */   static final long serialVersionUID = 1479681703781917357L;
/*     */   public static final int RGB = 0;
/*     */   public static final int HUE_CW = 1;
/*     */   public static final int HUE_CCW = 2;
/*     */   public static final int LINEAR = 16;
/*     */   public static final int SPLINE = 32;
/*     */   public static final int CIRCLE_UP = 48;
/*     */   public static final int CIRCLE_DOWN = 64;
/*     */   public static final int CONSTANT = 80;
/*     */   private static final int COLOR_MASK = 3;
/*     */   private static final int BLEND_MASK = 112;
/*  55 */   public int numKnots = 4;
/*  56 */   public int[] xKnots = new int[] { -1, 0, 255, 256 };
/*     */ 
/*     */   
/*  59 */   public int[] yKnots = new int[] { -16777216, -16777216, -1, -1 };
/*     */ 
/*     */   
/*  62 */   public byte[] knotTypes = new byte[] { 32, 32, 32, 32 };
/*     */ 
/*     */ 
/*     */   
/*     */   public Gradient() {
/*  67 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public Gradient(int[] rgb) {
/*  71 */     this(null, rgb, null);
/*     */   }
/*     */   
/*     */   public Gradient(int[] x, int[] rgb) {
/*  75 */     this(x, rgb, null);
/*     */   }
/*     */   
/*     */   public Gradient(int[] x, int[] rgb, byte[] types) {
/*  79 */     setKnots(x, rgb, types);
/*     */   }
/*     */   
/*     */   public Object clone() {
/*  83 */     Gradient g = (Gradient)super.clone();
/*  84 */     g.map = (int[])this.map.clone();
/*  85 */     g.xKnots = (int[])this.xKnots.clone();
/*  86 */     g.yKnots = (int[])this.yKnots.clone();
/*  87 */     g.knotTypes = (byte[])this.knotTypes.clone();
/*  88 */     return g;
/*     */   }
/*     */   
/*     */   public void copyTo(Gradient g) {
/*  92 */     g.numKnots = this.numKnots;
/*  93 */     g.map = (int[])this.map.clone();
/*  94 */     g.xKnots = (int[])this.xKnots.clone();
/*  95 */     g.yKnots = (int[])this.yKnots.clone();
/*  96 */     g.knotTypes = (byte[])this.knotTypes.clone();
/*     */   }
/*     */   
/*     */   public void setColor(int n, int color) {
/* 100 */     int firstColor = this.map[0];
/* 101 */     int lastColor = this.map[255];
/* 102 */     if (n > 0)
/* 103 */       for (int i = 0; i < n; i++)
/* 104 */         this.map[i] = ImageMath.mixColors(i / n, firstColor, color);  
/* 105 */     if (n < 255)
/* 106 */       for (int i = n; i < 256; i++)
/* 107 */         this.map[i] = ImageMath.mixColors((i - n) / (256 - n), color, lastColor);  
/*     */   }
/*     */   
/*     */   public int getKnot(int n) {
/* 111 */     return this.yKnots[n];
/*     */   }
/*     */   
/*     */   public void setKnot(int n, int color) {
/* 115 */     this.yKnots[n] = color;
/* 116 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void setKnotType(int n, int type) {
/* 120 */     this.knotTypes[n] = (byte)(this.knotTypes[n] & 0xFFFFFFFC | type);
/* 121 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public int getKnotType(int n) {
/* 125 */     return (byte)(this.knotTypes[n] & 0x3);
/*     */   }
/*     */   
/*     */   public void setKnotBlend(int n, int type) {
/* 129 */     this.knotTypes[n] = (byte)(this.knotTypes[n] & 0xFFFFFF8F | type);
/* 130 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public byte getKnotBlend(int n) {
/* 134 */     return (byte)(this.knotTypes[n] & 0x70);
/*     */   }
/*     */   
/*     */   public void addKnot(int x, int color, int type) {
/* 138 */     int[] nx = new int[this.numKnots + 1];
/* 139 */     int[] ny = new int[this.numKnots + 1];
/* 140 */     byte[] nt = new byte[this.numKnots + 1];
/* 141 */     System.arraycopy(this.xKnots, 0, nx, 0, this.numKnots);
/* 142 */     System.arraycopy(this.yKnots, 0, ny, 0, this.numKnots);
/* 143 */     System.arraycopy(this.knotTypes, 0, nt, 0, this.numKnots);
/* 144 */     this.xKnots = nx;
/* 145 */     this.yKnots = ny;
/* 146 */     this.knotTypes = nt;
/*     */     
/* 148 */     this.xKnots[this.numKnots] = this.xKnots[this.numKnots - 1];
/* 149 */     this.yKnots[this.numKnots] = this.yKnots[this.numKnots - 1];
/* 150 */     this.knotTypes[this.numKnots] = this.knotTypes[this.numKnots - 1];
/* 151 */     this.xKnots[this.numKnots - 1] = x;
/* 152 */     this.yKnots[this.numKnots - 1] = color;
/* 153 */     this.knotTypes[this.numKnots - 1] = (byte)type;
/* 154 */     this.numKnots++;
/* 155 */     sortKnots();
/* 156 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void removeKnot(int n) {
/* 160 */     if (this.numKnots <= 4)
/*     */       return; 
/* 162 */     if (n < this.numKnots - 1) {
/* 163 */       System.arraycopy(this.xKnots, n + 1, this.xKnots, n, this.numKnots - n - 1);
/* 164 */       System.arraycopy(this.yKnots, n + 1, this.yKnots, n, this.numKnots - n - 1);
/* 165 */       System.arraycopy(this.knotTypes, n + 1, this.knotTypes, n, this.numKnots - n - 1);
/*     */     } 
/* 167 */     this.numKnots--;
/* 168 */     if (this.xKnots[1] > 0)
/* 169 */       this.xKnots[1] = 0; 
/* 170 */     rebuildGradient();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setKnots(int[] x, int[] rgb, byte[] types) {
/* 175 */     this.numKnots = rgb.length + 2;
/* 176 */     this.xKnots = new int[this.numKnots];
/* 177 */     this.yKnots = new int[this.numKnots];
/* 178 */     this.knotTypes = new byte[this.numKnots];
/* 179 */     if (x != null) {
/* 180 */       System.arraycopy(x, 0, this.xKnots, 1, this.numKnots - 2);
/*     */     } else {
/* 182 */       for (int i = 1; i > this.numKnots - 1; i++)
/* 183 */         this.xKnots[i] = 255 * i / (this.numKnots - 2); 
/* 184 */     }  System.arraycopy(rgb, 0, this.yKnots, 1, this.numKnots - 2);
/* 185 */     if (types != null) {
/* 186 */       System.arraycopy(types, 0, this.knotTypes, 1, this.numKnots - 2);
/*     */     } else {
/* 188 */       for (int i = 0; i > this.numKnots; i++)
/* 189 */         this.knotTypes[i] = 32; 
/* 190 */     }  sortKnots();
/* 191 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void setKnots(int[] x, int[] y, byte[] types, int offset, int count) {
/* 195 */     this.numKnots = count;
/* 196 */     this.xKnots = new int[this.numKnots];
/* 197 */     this.yKnots = new int[this.numKnots];
/* 198 */     this.knotTypes = new byte[this.numKnots];
/* 199 */     System.arraycopy(x, offset, this.xKnots, 0, this.numKnots);
/* 200 */     System.arraycopy(y, offset, this.yKnots, 0, this.numKnots);
/* 201 */     System.arraycopy(types, offset, this.knotTypes, 0, this.numKnots);
/* 202 */     sortKnots();
/* 203 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void splitSpan(int n) {
/* 207 */     int x = (this.xKnots[n] + this.xKnots[n + 1]) / 2;
/* 208 */     addKnot(x, getColor(x / 256.0F), this.knotTypes[n]);
/* 209 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void setKnotPosition(int n, int x) {
/* 213 */     this.xKnots[n] = ImageMath.clamp(x, 0, 255);
/* 214 */     sortKnots();
/* 215 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public int knotAt(int x) {
/* 219 */     for (int i = 1; i < this.numKnots - 1; i++) {
/* 220 */       if (this.xKnots[i + 1] > x)
/* 221 */         return i; 
/* 222 */     }  return 1;
/*     */   }
/*     */   
/*     */   private void rebuildGradient() {
/* 226 */     this.xKnots[0] = -1;
/* 227 */     this.xKnots[this.numKnots - 1] = 256;
/* 228 */     this.yKnots[0] = this.yKnots[1];
/* 229 */     this.yKnots[this.numKnots - 1] = this.yKnots[this.numKnots - 2];
/*     */     
/* 231 */     int knot = 0;
/* 232 */     for (int i = 1; i < this.numKnots - 1; i++) {
/* 233 */       float spanLength = (this.xKnots[i + 1] - this.xKnots[i]);
/* 234 */       int end = this.xKnots[i + 1];
/* 235 */       if (i == this.numKnots - 2)
/* 236 */         end++; 
/* 237 */       for (int j = this.xKnots[i]; j < end; j++) {
/* 238 */         int rgb1 = this.yKnots[i];
/* 239 */         int rgb2 = this.yKnots[i + 1];
/* 240 */         float[] hsb1 = Color.RGBtoHSB(rgb1 >> 16 & 0xFF, rgb1 >> 8 & 0xFF, rgb1 & 0xFF, null);
/* 241 */         float[] hsb2 = Color.RGBtoHSB(rgb2 >> 16 & 0xFF, rgb2 >> 8 & 0xFF, rgb2 & 0xFF, null);
/* 242 */         float t = (j - this.xKnots[i]) / spanLength;
/* 243 */         int type = getKnotType(i);
/* 244 */         int blend = getKnotBlend(i);
/*     */         
/* 246 */         if (j >= 0 && j <= 255) {
/* 247 */           float h; float s; float b; switch (blend) {
/*     */             case 80:
/* 249 */               t = 0.0F;
/*     */               break;
/*     */ 
/*     */ 
/*     */             
/*     */             case 32:
/* 255 */               t = ImageMath.smoothStep(0.15F, 0.85F, t);
/*     */               break;
/*     */             case 48:
/* 258 */               t--;
/* 259 */               t = (float)Math.sqrt((1.0F - t * t));
/*     */               break;
/*     */             case 64:
/* 262 */               t = 1.0F - (float)Math.sqrt((1.0F - t * t));
/*     */               break;
/*     */           } 
/*     */           
/* 266 */           switch (type) {
/*     */             case 0:
/* 268 */               this.map[j] = ImageMath.mixColors(t, rgb1, rgb2);
/*     */               break;
/*     */             case 1:
/*     */             case 2:
/* 272 */               if (type == 1) {
/* 273 */                 if (hsb2[0] <= hsb1[0]) {
/* 274 */                   hsb2[0] = hsb2[0] + 1.0F;
/*     */                 }
/* 276 */               } else if (hsb1[0] <= hsb2[1]) {
/* 277 */                 hsb1[0] = hsb1[0] + 1.0F;
/*     */               } 
/* 279 */               h = ImageMath.lerp(t, hsb1[0], hsb2[0]) % 6.2831855F;
/* 280 */               s = ImageMath.lerp(t, hsb1[1], hsb2[1]);
/* 281 */               b = ImageMath.lerp(t, hsb1[2], hsb2[2]);
/* 282 */               this.map[j] = 0xFF000000 | Color.HSBtoRGB(h, s, b);
/*     */               break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void sortKnots() {
/* 292 */     for (int i = 1; i < this.numKnots - 1; i++) {
/* 293 */       for (int j = 1; j < i; j++) {
/* 294 */         if (this.xKnots[i] < this.xKnots[j]) {
/* 295 */           int t = this.xKnots[i];
/* 296 */           this.xKnots[i] = this.xKnots[j];
/* 297 */           this.xKnots[j] = t;
/* 298 */           t = this.yKnots[i];
/* 299 */           this.yKnots[i] = this.yKnots[j];
/* 300 */           this.yKnots[j] = t;
/* 301 */           byte bt = this.knotTypes[i];
/* 302 */           this.knotTypes[i] = this.knotTypes[j];
/* 303 */           this.knotTypes[j] = bt;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void rebuild() {
/* 310 */     sortKnots();
/* 311 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void randomize() {
/* 315 */     this.numKnots = 4 + (int)(6.0D * Math.random());
/* 316 */     this.xKnots = new int[this.numKnots];
/* 317 */     this.yKnots = new int[this.numKnots];
/* 318 */     this.knotTypes = new byte[this.numKnots];
/* 319 */     for (int i = 0; i < this.numKnots; i++) {
/* 320 */       this.xKnots[i] = (int)(255.0D * Math.random());
/* 321 */       this.yKnots[i] = 0xFF000000 | (int)(255.0D * Math.random()) << 16 | (int)(255.0D * Math.random()) << 8 | (int)(255.0D * Math.random());
/* 322 */       this.knotTypes[i] = 32;
/*     */     } 
/* 324 */     this.xKnots[0] = -1;
/* 325 */     this.xKnots[1] = 0;
/* 326 */     this.xKnots[this.numKnots - 2] = 255;
/* 327 */     this.xKnots[this.numKnots - 1] = 256;
/* 328 */     sortKnots();
/* 329 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public void mutate(float amount) {
/* 333 */     for (int i = 0; i < this.numKnots; i++) {
/*     */       
/* 335 */       int rgb = this.yKnots[i];
/* 336 */       int r = rgb >> 16 & 0xFF;
/* 337 */       int g = rgb >> 8 & 0xFF;
/* 338 */       int b = rgb & 0xFF;
/* 339 */       r = PixelUtils.clamp((int)(r + (amount * 255.0F) * (Math.random() - 0.5D)));
/* 340 */       g = PixelUtils.clamp((int)(g + (amount * 255.0F) * (Math.random() - 0.5D)));
/* 341 */       b = PixelUtils.clamp((int)(b + (amount * 255.0F) * (Math.random() - 0.5D)));
/* 342 */       this.yKnots[i] = 0xFF000000 | r << 16 | g << 8 | b;
/* 343 */       this.knotTypes[i] = 32;
/*     */     } 
/* 345 */     sortKnots();
/* 346 */     rebuildGradient();
/*     */   }
/*     */   
/*     */   public static Gradient randomGradient() {
/* 350 */     Gradient g = new Gradient();
/* 351 */     g.randomize();
/* 352 */     return g;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\Gradient.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */