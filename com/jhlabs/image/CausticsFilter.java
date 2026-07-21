/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Noise;
/*     */ import java.awt.Rectangle;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CausticsFilter
/*     */   extends WholeImageFilter
/*     */ {
/*  29 */   private float scale = 32.0F;
/*  30 */   private float angle = 0.0F;
/*  31 */   public int brightness = 10;
/*  32 */   public float amount = 1.0F;
/*  33 */   public float turbulence = 1.0F;
/*  34 */   public float dispersion = 0.0F;
/*  35 */   public float time = 0.0F;
/*  36 */   private int samples = 2;
/*  37 */   private int bgColor = -8806401;
/*     */   
/*     */   private float s;
/*     */   
/*     */   private float c;
/*     */ 
/*     */   
/*     */   public void setScale(float scale) {
/*  45 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  49 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setBrightness(int brightness) {
/*  53 */     this.brightness = brightness;
/*     */   }
/*     */   
/*     */   public int getBrightness() {
/*  57 */     return this.brightness;
/*     */   }
/*     */   
/*     */   public void setTurbulence(float turbulence) {
/*  61 */     this.turbulence = turbulence;
/*     */   }
/*     */   
/*     */   public float getTurbulence() {
/*  65 */     return this.turbulence;
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/*  69 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  73 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setDispersion(float dispersion) {
/*  77 */     this.dispersion = dispersion;
/*     */   }
/*     */   
/*     */   public float getDispersion() {
/*  81 */     return this.dispersion;
/*     */   }
/*     */   
/*     */   public void setTime(float time) {
/*  85 */     this.time = time;
/*     */   }
/*     */   
/*     */   public float getTime() {
/*  89 */     return this.time;
/*     */   }
/*     */   
/*     */   public void setSamples(int samples) {
/*  93 */     this.samples = samples;
/*     */   }
/*     */   
/*     */   public int getSamples() {
/*  97 */     return this.samples;
/*     */   }
/*     */   
/*     */   public void setBgColor(int c) {
/* 101 */     this.bgColor = c;
/*     */   }
/*     */   
/*     */   public int getBgColor() {
/* 105 */     return this.bgColor;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 109 */     Random random = new Random(0L);
/*     */     
/* 111 */     this.s = (float)Math.sin(0.1D);
/* 112 */     this.c = (float)Math.cos(0.1D);
/*     */     
/* 114 */     int srcWidth = this.originalSpace.width;
/* 115 */     int srcHeight = this.originalSpace.height;
/* 116 */     int outWidth = transformedSpace.width;
/* 117 */     int outHeight = transformedSpace.height;
/* 118 */     int index = 0;
/* 119 */     int[] pixels = new int[outWidth * outHeight];
/*     */     
/* 121 */     for (int y = 0; y < outHeight; y++) {
/* 122 */       for (int x = 0; x < outWidth; x++) {
/* 123 */         pixels[index++] = this.bgColor;
/*     */       }
/*     */     } 
/*     */     
/* 127 */     int v = this.brightness / this.samples;
/* 128 */     if (v == 0) {
/* 129 */       v = 1;
/*     */     }
/* 131 */     float rs = 1.0F / this.scale;
/* 132 */     float d = 0.95F;
/* 133 */     index = 0;
/* 134 */     for (int i = 0; i < outHeight; i++) {
/* 135 */       for (int x = 0; x < outWidth; x++) {
/* 136 */         for (int s = 0; s < this.samples; s++) {
/* 137 */           float sx = x + random.nextFloat();
/* 138 */           float sy = i + random.nextFloat();
/* 139 */           float nx = sx * rs;
/* 140 */           float ny = sy * rs;
/*     */           
/* 142 */           float focus = 0.1F + this.amount;
/* 143 */           float xDisplacement = evaluate(nx - d, ny) - evaluate(nx + d, ny);
/* 144 */           float yDisplacement = evaluate(nx, ny + d) - evaluate(nx, ny - d);
/*     */           
/* 146 */           if (this.dispersion > 0.0F) {
/* 147 */             for (int c = 0; c < 3; c++) {
/* 148 */               float ca = 1.0F + c * this.dispersion;
/* 149 */               float srcX = sx + this.scale * focus * xDisplacement * ca;
/* 150 */               float srcY = sy + this.scale * focus * yDisplacement * ca;
/*     */               
/* 152 */               if (srcX >= 0.0F && srcX < (outWidth - 1) && srcY >= 0.0F && srcY < (outHeight - 1)) {
/*     */                 
/* 154 */                 int j = (int)srcY * outWidth + (int)srcX;
/* 155 */                 int rgb = pixels[j];
/* 156 */                 int r = rgb >> 16 & 0xFF;
/* 157 */                 int g = rgb >> 8 & 0xFF;
/* 158 */                 int b = rgb & 0xFF;
/* 159 */                 if (c == 2) {
/* 160 */                   r += v;
/* 161 */                 } else if (c == 1) {
/* 162 */                   g += v;
/*     */                 } else {
/* 164 */                   b += v;
/* 165 */                 }  if (r > 255)
/* 166 */                   r = 255; 
/* 167 */                 if (g > 255)
/* 168 */                   g = 255; 
/* 169 */                 if (b > 255)
/* 170 */                   b = 255; 
/* 171 */                 pixels[j] = 0xFF000000 | r << 16 | g << 8 | b;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 175 */             float srcX = sx + this.scale * focus * xDisplacement;
/* 176 */             float srcY = sy + this.scale * focus * yDisplacement;
/*     */             
/* 178 */             if (srcX >= 0.0F && srcX < (outWidth - 1) && srcY >= 0.0F && srcY < (outHeight - 1)) {
/*     */               
/* 180 */               int j = (int)srcY * outWidth + (int)srcX;
/* 181 */               int rgb = pixels[j];
/* 182 */               int r = rgb >> 16 & 0xFF;
/* 183 */               int g = rgb >> 8 & 0xFF;
/* 184 */               int b = rgb & 0xFF;
/* 185 */               r += v;
/* 186 */               g += v;
/* 187 */               b += v;
/* 188 */               if (r > 255)
/* 189 */                 r = 255; 
/* 190 */               if (g > 255)
/* 191 */                 g = 255; 
/* 192 */               if (b > 255)
/* 193 */                 b = 255; 
/* 194 */               pixels[j] = 0xFF000000 | r << 16 | g << 8 | b;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 200 */     return pixels;
/*     */   }
/*     */   
/*     */   private static int add(int rgb, float brightness) {
/* 204 */     int r = rgb >> 16 & 0xFF;
/* 205 */     int g = rgb >> 8 & 0xFF;
/* 206 */     int b = rgb & 0xFF;
/* 207 */     r = (int)(r + brightness);
/* 208 */     g = (int)(g + brightness);
/* 209 */     b = (int)(b + brightness);
/* 210 */     if (r > 255)
/* 211 */       r = 255; 
/* 212 */     if (g > 255)
/* 213 */       g = 255; 
/* 214 */     if (b > 255)
/* 215 */       b = 255; 
/* 216 */     return 0xFF000000 | r << 16 | g << 8 | b;
/*     */   }
/*     */   
/*     */   private static int add(int rgb, float brightness, int c) {
/* 220 */     int r = rgb >> 16 & 0xFF;
/* 221 */     int g = rgb >> 8 & 0xFF;
/* 222 */     int b = rgb & 0xFF;
/* 223 */     if (c == 2) {
/* 224 */       r = (int)(r + brightness);
/* 225 */     } else if (c == 1) {
/* 226 */       g = (int)(g + brightness);
/*     */     } else {
/* 228 */       b = (int)(b + brightness);
/* 229 */     }  if (r > 255)
/* 230 */       r = 255; 
/* 231 */     if (g > 255)
/* 232 */       g = 255; 
/* 233 */     if (b > 255)
/* 234 */       b = 255; 
/* 235 */     return 0xFF000000 | r << 16 | g << 8 | b;
/*     */   }
/*     */   
/*     */   public static float turbulence2(float x, float y, float time, float octaves) {
/* 239 */     float value = 0.0F;
/*     */     
/* 241 */     float lacunarity = 2.0F;
/* 242 */     float f = 1.0F;
/*     */ 
/*     */ 
/*     */     
/* 246 */     x += 371.0F;
/* 247 */     y += 529.0F;
/*     */     
/* 249 */     for (int i = 0; i < (int)octaves; i++) {
/* 250 */       value += Noise.noise3(x, y, time) / f;
/* 251 */       x *= lacunarity;
/* 252 */       y *= lacunarity;
/* 253 */       f *= 2.0F;
/*     */     } 
/*     */     
/* 256 */     float remainder = octaves - (int)octaves;
/* 257 */     if (remainder != 0.0F) {
/* 258 */       value += remainder * Noise.noise3(x, y, time) / f;
/*     */     }
/* 260 */     return value;
/*     */   }
/*     */   
/*     */   protected float evaluate(float x, float y) {
/* 264 */     float xt = this.s * x + this.c * this.time;
/* 265 */     float tt = this.c * x - this.c * this.time;
/* 266 */     float f = (this.turbulence == 0.0D) ? Noise.noise3(xt, y, tt) : turbulence2(xt, y, tt, this.turbulence);
/* 267 */     return f;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 271 */     return "Texture/Caustics...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CausticsFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */