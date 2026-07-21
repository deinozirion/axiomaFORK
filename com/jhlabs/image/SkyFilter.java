/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.FBM;
/*     */ import com.jhlabs.math.Function2D;
/*     */ import com.jhlabs.math.Noise;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.Toolkit;
/*     */ import java.awt.image.BufferedImage;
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
/*     */ public class SkyFilter
/*     */   extends PointFilter
/*     */ {
/*  26 */   private float scale = 0.1F;
/*  27 */   private float stretch = 1.0F;
/*  28 */   private float angle = 0.0F;
/*  29 */   private float amount = 1.0F;
/*  30 */   private float H = 1.0F;
/*  31 */   private float octaves = 8.0F;
/*  32 */   private float lacunarity = 2.0F;
/*  33 */   private float gain = 1.0F;
/*  34 */   private float bias = 0.6F;
/*     */   private int operation;
/*     */   private float min;
/*     */   private float max;
/*     */   private boolean ridged;
/*     */   private FBM fBm;
/*  40 */   protected Random random = new Random();
/*     */   
/*     */   private Function2D basis;
/*  43 */   private float cloudCover = 0.5F;
/*  44 */   private float cloudSharpness = 0.5F;
/*  45 */   private float time = 0.3F;
/*  46 */   private float glow = 0.5F;
/*  47 */   private float glowFalloff = 0.5F;
/*  48 */   private float haziness = 0.96F;
/*  49 */   private float t = 0.0F;
/*  50 */   private float sunRadius = 10.0F;
/*  51 */   private int sunColor = -1;
/*     */   private float sunR;
/*  53 */   private float sunAzimuth = 0.5F; private float sunG; private float sunB;
/*  54 */   private float sunElevation = 0.5F;
/*  55 */   private float windSpeed = 0.0F;
/*     */   
/*  57 */   private float cameraAzimuth = 0.0F;
/*  58 */   private float cameraElevation = 0.0F;
/*  59 */   private float fov = 1.0F;
/*     */   private float[] exponents;
/*     */   private float[] tan;
/*     */   private BufferedImage skyColors;
/*     */   private int[] skyPixels;
/*     */   private static final float r255 = 0.003921569F;
/*     */   private float width;
/*     */   private float height;
/*     */   float mn;
/*     */   float mx;
/*     */   
/*     */   public SkyFilter() {
/*  71 */     if (this.skyColors == null) {
/*  72 */       this.skyColors = ImageUtils.createImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("SkyColors.png")).getSource());
/*     */     }
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/*  77 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  81 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setOperation(int operation) {
/*  85 */     this.operation = operation;
/*     */   }
/*     */   
/*     */   public int getOperation() {
/*  89 */     return this.operation;
/*     */   }
/*     */   
/*     */   public void setScale(float scale) {
/*  93 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  97 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setStretch(float stretch) {
/* 101 */     this.stretch = stretch;
/*     */   }
/*     */   
/*     */   public float getStretch() {
/* 105 */     return this.stretch;
/*     */   }
/*     */   
/*     */   public void setT(float t) {
/* 109 */     this.t = t;
/*     */   }
/*     */   
/*     */   public float getT() {
/* 113 */     return this.t;
/*     */   }
/*     */   
/*     */   public void setFOV(float fov) {
/* 117 */     this.fov = fov;
/*     */   }
/*     */   
/*     */   public float getFOV() {
/* 121 */     return this.fov;
/*     */   }
/*     */   
/*     */   public void setCloudCover(float cloudCover) {
/* 125 */     this.cloudCover = cloudCover;
/*     */   }
/*     */   
/*     */   public float getCloudCover() {
/* 129 */     return this.cloudCover;
/*     */   }
/*     */   
/*     */   public void setCloudSharpness(float cloudSharpness) {
/* 133 */     this.cloudSharpness = cloudSharpness;
/*     */   }
/*     */   
/*     */   public float getCloudSharpness() {
/* 137 */     return this.cloudSharpness;
/*     */   }
/*     */   
/*     */   public void setTime(float time) {
/* 141 */     this.time = time;
/*     */   }
/*     */   
/*     */   public float getTime() {
/* 145 */     return this.time;
/*     */   }
/*     */   
/*     */   public void setGlow(float glow) {
/* 149 */     this.glow = glow;
/*     */   }
/*     */   
/*     */   public float getGlow() {
/* 153 */     return this.glow;
/*     */   }
/*     */   
/*     */   public void setGlowFalloff(float glowFalloff) {
/* 157 */     this.glowFalloff = glowFalloff;
/*     */   }
/*     */   
/*     */   public float getGlowFalloff() {
/* 161 */     return this.glowFalloff;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/* 165 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/* 169 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setOctaves(float octaves) {
/* 173 */     this.octaves = octaves;
/*     */   }
/*     */   
/*     */   public float getOctaves() {
/* 177 */     return this.octaves;
/*     */   }
/*     */   
/*     */   public void setH(float H) {
/* 181 */     this.H = H;
/*     */   }
/*     */   
/*     */   public float getH() {
/* 185 */     return this.H;
/*     */   }
/*     */   
/*     */   public void setLacunarity(float lacunarity) {
/* 189 */     this.lacunarity = lacunarity;
/*     */   }
/*     */   
/*     */   public float getLacunarity() {
/* 193 */     return this.lacunarity;
/*     */   }
/*     */   
/*     */   public void setGain(float gain) {
/* 197 */     this.gain = gain;
/*     */   }
/*     */   
/*     */   public float getGain() {
/* 201 */     return this.gain;
/*     */   }
/*     */   
/*     */   public void setBias(float bias) {
/* 205 */     this.bias = bias;
/*     */   }
/*     */   
/*     */   public float getBias() {
/* 209 */     return this.bias;
/*     */   }
/*     */   
/*     */   public void setHaziness(float haziness) {
/* 213 */     this.haziness = haziness;
/*     */   }
/*     */   
/*     */   public float getHaziness() {
/* 217 */     return this.haziness;
/*     */   }
/*     */   
/*     */   public void setSunElevation(float sunElevation) {
/* 221 */     this.sunElevation = sunElevation;
/*     */   }
/*     */   
/*     */   public float getSunElevation() {
/* 225 */     return this.sunElevation;
/*     */   }
/*     */   
/*     */   public void setSunAzimuth(float sunAzimuth) {
/* 229 */     this.sunAzimuth = sunAzimuth;
/*     */   }
/*     */   
/*     */   public float getSunAzimuth() {
/* 233 */     return this.sunAzimuth;
/*     */   }
/*     */   
/*     */   public void setSunColor(int sunColor) {
/* 237 */     this.sunColor = sunColor;
/*     */   }
/*     */   
/*     */   public int getSunColor() {
/* 241 */     return this.sunColor;
/*     */   }
/*     */   
/*     */   public void setCameraElevation(float cameraElevation) {
/* 245 */     this.cameraElevation = cameraElevation;
/*     */   }
/*     */   
/*     */   public float getCameraElevation() {
/* 249 */     return this.cameraElevation;
/*     */   }
/*     */   
/*     */   public void setCameraAzimuth(float cameraAzimuth) {
/* 253 */     this.cameraAzimuth = cameraAzimuth;
/*     */   }
/*     */   
/*     */   public float getCameraAzimuth() {
/* 257 */     return this.cameraAzimuth;
/*     */   }
/*     */   
/*     */   public void setWindSpeed(float windSpeed) {
/* 261 */     this.windSpeed = windSpeed;
/*     */   }
/*     */   
/*     */   public float getWindSpeed() {
/* 265 */     return this.windSpeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 270 */     long start = System.currentTimeMillis();
/* 271 */     this.sunR = (this.sunColor >> 16 & 0xFF) * 0.003921569F;
/* 272 */     this.sunG = (this.sunColor >> 8 & 0xFF) * 0.003921569F;
/* 273 */     this.sunB = (this.sunColor & 0xFF) * 0.003921569F;
/*     */     
/* 275 */     this.mn = 10000.0F;
/* 276 */     this.mx = -10000.0F;
/* 277 */     this.exponents = new float[(int)this.octaves + 1];
/* 278 */     float frequency = 1.0F;
/* 279 */     for (int i = 0; i <= (int)this.octaves; i++) {
/* 280 */       this.exponents[i] = (float)Math.pow(2.0D, -i);
/* 281 */       frequency *= this.lacunarity;
/*     */     } 
/*     */     
/* 284 */     this.min = -1.0F;
/* 285 */     this.max = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 290 */     this.width = src.getWidth();
/* 291 */     this.height = src.getHeight();
/*     */     
/* 293 */     int h = src.getHeight();
/* 294 */     this.tan = new float[h];
/* 295 */     for (int j = 0; j < h; j++) {
/* 296 */       this.tan[j] = (float)Math.tan((this.fov * j / h) * Math.PI * 0.5D);
/*     */     }
/* 298 */     if (dst == null)
/* 299 */       dst = createCompatibleDestImage(src, null); 
/* 300 */     int t = (int)(63.0F * this.time);
/*     */     
/* 302 */     Graphics2D g = dst.createGraphics();
/* 303 */     g.drawImage(this.skyColors, 0, 0, dst.getWidth(), dst.getHeight(), t, 0, t + 1, 64, null);
/* 304 */     g.dispose();
/* 305 */     BufferedImage clouds = super.filter(dst, dst);
/*     */ 
/*     */     
/* 308 */     long finish = System.currentTimeMillis();
/* 309 */     System.out.println(this.mn + " " + this.mx + " " + ((float)(finish - start) * 0.001F));
/* 310 */     this.exponents = null;
/* 311 */     this.tan = null;
/* 312 */     return dst;
/*     */   }
/*     */   
/*     */   public float evaluate(float x, float y) {
/* 316 */     float value = 0.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 321 */     x += 371.0F;
/* 322 */     y += 529.0F;
/*     */     int i;
/* 324 */     for (i = 0; i < (int)this.octaves; i++) {
/* 325 */       value += Noise.noise3(x, y, this.t) * this.exponents[i];
/* 326 */       x *= this.lacunarity;
/* 327 */       y *= this.lacunarity;
/*     */     } 
/*     */     
/* 330 */     float remainder = this.octaves - (int)this.octaves;
/* 331 */     if (remainder != 0.0F) {
/* 332 */       value += remainder * Noise.noise3(x, y, this.t) * this.exponents[i];
/*     */     }
/* 334 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int filterRGB(int x, int y, int rgb) {
/* 340 */     float fx = x / this.width;
/*     */     
/* 342 */     float fy = y / this.height;
/* 343 */     float haze = (float)Math.pow(this.haziness, (100.0F * fy * fy));
/*     */     
/* 345 */     float r = (rgb >> 16 & 0xFF) * 0.003921569F;
/* 346 */     float g = (rgb >> 8 & 0xFF) * 0.003921569F;
/* 347 */     float b = (rgb & 0xFF) * 0.003921569F;
/*     */     
/* 349 */     float cx = this.width * 0.5F;
/* 350 */     float nx = x - cx;
/* 351 */     float ny = y;
/*     */ 
/*     */     
/* 354 */     ny = this.tan[y];
/* 355 */     nx = (fx - 0.5F) * (1.0F + ny);
/* 356 */     ny += this.t * this.windSpeed;
/*     */ 
/*     */     
/* 359 */     nx /= this.scale;
/* 360 */     ny /= this.scale * this.stretch;
/* 361 */     float f = evaluate(nx, ny);
/* 362 */     float fg = f;
/*     */ 
/*     */ 
/*     */     
/* 366 */     f = (f + 1.23F) / 2.46F;
/*     */ 
/*     */     
/* 369 */     int a = rgb & 0xFF000000;
/*     */ 
/*     */ 
/*     */     
/* 373 */     float c = f - this.cloudCover;
/* 374 */     if (c < 0.0F) {
/* 375 */       c = 0.0F;
/*     */     }
/* 377 */     float cloudAlpha = 1.0F - (float)Math.pow(this.cloudSharpness, c);
/*     */ 
/*     */ 
/*     */     
/* 381 */     this.mn = Math.min(this.mn, cloudAlpha);
/* 382 */     this.mx = Math.max(this.mx, cloudAlpha);
/*     */ 
/*     */     
/* 385 */     float centreX = this.width * this.sunAzimuth;
/* 386 */     float centreY = this.height * this.sunElevation;
/* 387 */     float dx = x - centreX;
/* 388 */     float dy = y - centreY;
/* 389 */     float distance2 = dx * dx + dy * dy;
/*     */ 
/*     */     
/* 392 */     distance2 = (float)Math.pow(distance2, this.glowFalloff);
/* 393 */     float sun = 10.0F * (float)Math.exp((-distance2 * this.glow * 0.1F));
/*     */ 
/*     */ 
/*     */     
/* 397 */     r += sun * this.sunR;
/* 398 */     g += sun * this.sunG;
/* 399 */     b += sun * this.sunB;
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
/* 421 */     float ca = (1.0F - cloudAlpha * cloudAlpha * cloudAlpha * cloudAlpha) * this.amount;
/* 422 */     float cloudR = this.sunR * ca;
/* 423 */     float cloudG = this.sunG * ca;
/* 424 */     float cloudB = this.sunB * ca;
/*     */ 
/*     */     
/* 427 */     cloudAlpha *= haze;
/*     */ 
/*     */     
/* 430 */     float iCloudAlpha = 1.0F - cloudAlpha;
/* 431 */     r = iCloudAlpha * r + cloudAlpha * cloudR;
/* 432 */     g = iCloudAlpha * g + cloudAlpha * cloudG;
/* 433 */     b = iCloudAlpha * b + cloudAlpha * cloudB;
/*     */ 
/*     */     
/* 436 */     float exposure = this.gain;
/* 437 */     r = 1.0F - (float)Math.exp((-r * exposure));
/* 438 */     g = 1.0F - (float)Math.exp((-g * exposure));
/* 439 */     b = 1.0F - (float)Math.exp((-b * exposure));
/*     */     
/* 441 */     int ir = (int)(255.0F * r) << 16;
/* 442 */     int ig = (int)(255.0F * g) << 8;
/* 443 */     int ib = (int)(255.0F * b);
/* 444 */     int v = 0xFF000000 | ir | ig | ib;
/* 445 */     return v;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 449 */     return "Texture/Sky...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SkyFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */