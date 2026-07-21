/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Function2D;
/*     */ import com.jhlabs.math.Noise;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.image.BufferedImageOp;
/*     */ import java.io.Serializable;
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
/*     */ public class CellularFilter
/*     */   extends WholeImageFilter
/*     */   implements Function2D, MutatableFilter, Cloneable, Serializable
/*     */ {
/*  26 */   protected float scale = 32.0F;
/*  27 */   protected float stretch = 1.0F;
/*  28 */   protected float angle = 0.0F;
/*  29 */   public float amount = 1.0F;
/*  30 */   public float turbulence = 1.0F;
/*  31 */   public float gain = 0.5F;
/*  32 */   public float bias = 0.5F;
/*  33 */   public float distancePower = 2.0F;
/*     */   public boolean useColor = false;
/*  35 */   protected Colormap colormap = new Gradient();
/*  36 */   protected float[] coefficients = new float[] { 1.0F, 0.0F, 0.0F, 0.0F };
/*     */   protected float angleCoefficient;
/*  38 */   protected Random random = new Random();
/*  39 */   protected float m00 = 1.0F;
/*  40 */   protected float m01 = 0.0F;
/*  41 */   protected float m10 = 0.0F;
/*  42 */   protected float m11 = 1.0F;
/*  43 */   protected Point[] results = null;
/*  44 */   protected float randomness = 0.0F;
/*  45 */   protected int gridType = 2;
/*     */   
/*     */   private float min;
/*     */   private float max;
/*     */   private static byte[] probabilities;
/*     */   private float gradientCoefficient;
/*     */   public static final int RANDOM = 0;
/*     */   public static final int SQUARE = 1;
/*     */   public static final int HEXAGONAL = 2;
/*     */   public static final int OCTAGONAL = 3;
/*     */   public static final int TRIANGULAR = 4;
/*     */   
/*     */   public CellularFilter() {
/*  58 */     this.results = new Point[3];
/*  59 */     for (int j = 0; j < this.results.length; j++)
/*  60 */       this.results[j] = new Point(this); 
/*  61 */     if (probabilities == null) {
/*  62 */       probabilities = new byte[8192];
/*  63 */       float factorial = 1.0F;
/*  64 */       float total = 0.0F;
/*  65 */       float mean = 2.5F;
/*  66 */       for (int i = 0; i < 10; i++) {
/*  67 */         if (i > 1)
/*  68 */           factorial *= i; 
/*  69 */         float probability = (float)Math.pow(mean, i) * (float)Math.exp(-mean) / factorial;
/*  70 */         int start = (int)(total * 8192.0F);
/*  71 */         total += probability;
/*  72 */         int end = (int)(total * 8192.0F);
/*  73 */         for (int k = start; k < end; k++)
/*  74 */           probabilities[k] = (byte)i; 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setScale(float scale) {
/*  80 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  84 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setStretch(float stretch) {
/*  88 */     this.stretch = stretch;
/*     */   }
/*     */   
/*     */   public float getStretch() {
/*  92 */     return this.stretch;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  96 */     this.angle = angle;
/*  97 */     float cos = (float)Math.cos(angle);
/*  98 */     float sin = (float)Math.sin(angle);
/*  99 */     this.m00 = cos;
/* 100 */     this.m01 = sin;
/* 101 */     this.m10 = -sin;
/* 102 */     this.m11 = cos;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/* 106 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setCoefficient(int i, float v) {
/* 110 */     this.coefficients[i] = v;
/*     */   }
/*     */   
/*     */   public float getCoefficient(int i) {
/* 114 */     return this.coefficients[i];
/*     */   }
/*     */   
/*     */   public void setAngleCoefficient(float angleCoefficient) {
/* 118 */     this.angleCoefficient = angleCoefficient;
/*     */   }
/*     */   
/*     */   public float getAngleCoefficient() {
/* 122 */     return this.angleCoefficient;
/*     */   }
/*     */   
/*     */   public void setGradientCoefficient(float gradientCoefficient) {
/* 126 */     this.gradientCoefficient = gradientCoefficient;
/*     */   }
/*     */   
/*     */   public float getGradientCoefficient() {
/* 130 */     return this.gradientCoefficient;
/*     */   }
/*     */   
/*     */   public void setF1(float v) {
/* 134 */     this.coefficients[0] = v;
/*     */   }
/*     */   
/*     */   public float getF1() {
/* 138 */     return this.coefficients[0];
/*     */   }
/*     */   
/*     */   public void setF2(float v) {
/* 142 */     this.coefficients[1] = v;
/*     */   }
/*     */   
/*     */   public float getF2() {
/* 146 */     return this.coefficients[1];
/*     */   }
/*     */   
/*     */   public void setF3(float v) {
/* 150 */     this.coefficients[2] = v;
/*     */   }
/*     */   
/*     */   public float getF3() {
/* 154 */     return this.coefficients[2];
/*     */   }
/*     */   
/*     */   public void setF4(float v) {
/* 158 */     this.coefficients[3] = v;
/*     */   }
/*     */   
/*     */   public float getF4() {
/* 162 */     return this.coefficients[3];
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/* 166 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/* 170 */     return this.colormap;
/*     */   }
/*     */   
/*     */   public void setRandomness(float randomness) {
/* 174 */     this.randomness = randomness;
/*     */   }
/*     */   
/*     */   public float getRandomness() {
/* 178 */     return this.randomness;
/*     */   }
/*     */   
/*     */   public void setGridType(int gridType) {
/* 182 */     this.gridType = gridType;
/*     */   }
/*     */   
/*     */   public int getGridType() {
/* 186 */     return this.gridType;
/*     */   }
/*     */   
/*     */   public void setDistancePower(float distancePower) {
/* 190 */     this.distancePower = distancePower;
/*     */   }
/*     */   
/*     */   public float getDistancePower() {
/* 194 */     return this.distancePower;
/*     */   }
/*     */   
/*     */   public void setTurbulence(float turbulence) {
/* 198 */     this.turbulence = turbulence;
/*     */   }
/*     */   
/*     */   public float getTurbulence() {
/* 202 */     return this.turbulence;
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/* 206 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/* 210 */     return this.amount;
/*     */   }
/*     */   public class Point { public Point(CellularFilter this$0) {
/* 213 */       this.this$0 = this$0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int index;
/*     */ 
/*     */     
/*     */     public float x;
/*     */ 
/*     */     
/*     */     public float y;
/*     */ 
/*     */     
/*     */     public float dx;
/*     */ 
/*     */     
/*     */     public float dy;
/*     */ 
/*     */     
/*     */     public float cubeX;
/*     */ 
/*     */     
/*     */     public float cubeY;
/*     */ 
/*     */     
/*     */     public float distance;
/*     */ 
/*     */     
/*     */     private final CellularFilter this$0; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float checkCube(float x, float y, int cubeX, int cubeY, Point[] results) {
/*     */     int numPoints;
/* 250 */     this.random.setSeed((571 * cubeX + 23 * cubeY));
/* 251 */     switch (this.gridType) {
/*     */ 
/*     */       
/*     */       default:
/* 255 */         numPoints = probabilities[this.random.nextInt() & 0x1FFF];
/*     */         break;
/*     */       
/*     */       case 1:
/* 259 */         numPoints = 1;
/*     */         break;
/*     */       case 2:
/* 262 */         numPoints = 1;
/*     */         break;
/*     */       case 3:
/* 265 */         numPoints = 2;
/*     */         break;
/*     */       case 4:
/* 268 */         numPoints = 2;
/*     */         break;
/*     */     } 
/* 271 */     for (int i = 0; i < numPoints; i++) {
/* 272 */       float d, px = 0.0F, py = 0.0F;
/* 273 */       float weight = 1.0F;
/* 274 */       switch (this.gridType) {
/*     */         case 0:
/* 276 */           px = this.random.nextFloat();
/* 277 */           py = this.random.nextFloat();
/*     */           break;
/*     */         case 1:
/* 280 */           px = py = 0.5F;
/* 281 */           if (this.randomness != 0.0F) {
/* 282 */             px = (float)(px + this.randomness * (this.random.nextFloat() - 0.5D));
/* 283 */             py = (float)(py + this.randomness * (this.random.nextFloat() - 0.5D));
/*     */           } 
/*     */           break;
/*     */         case 2:
/* 287 */           if ((cubeX & 0x1) == 0) {
/* 288 */             px = 0.75F; py = 0.0F;
/*     */           } else {
/* 290 */             px = 0.75F; py = 0.5F;
/*     */           } 
/* 292 */           if (this.randomness != 0.0F) {
/* 293 */             px += this.randomness * Noise.noise2(271.0F * (cubeX + px), 271.0F * (cubeY + py));
/* 294 */             py += this.randomness * Noise.noise2(271.0F * (cubeX + px) + 89.0F, 271.0F * (cubeY + py) + 137.0F);
/*     */           } 
/*     */           break;
/*     */         case 3:
/* 298 */           switch (i) { case 0:
/* 299 */               px = 0.207F; py = 0.207F; break;
/* 300 */             case 1: px = 0.707F; py = 0.707F; weight = 1.6F; break; }
/*     */           
/* 302 */           if (this.randomness != 0.0F) {
/* 303 */             px += this.randomness * Noise.noise2(271.0F * (cubeX + px), 271.0F * (cubeY + py));
/* 304 */             py += this.randomness * Noise.noise2(271.0F * (cubeX + px) + 89.0F, 271.0F * (cubeY + py) + 137.0F);
/*     */           } 
/*     */           break;
/*     */         case 4:
/* 308 */           if ((cubeY & 0x1) == 0) {
/* 309 */             if (i == 0) {
/* 310 */               px = 0.25F; py = 0.35F;
/*     */             } else {
/* 312 */               px = 0.75F; py = 0.65F;
/*     */             }
/*     */           
/* 315 */           } else if (i == 0) {
/* 316 */             px = 0.75F; py = 0.35F;
/*     */           } else {
/* 318 */             px = 0.25F; py = 0.65F;
/*     */           } 
/*     */           
/* 321 */           if (this.randomness != 0.0F) {
/* 322 */             px += this.randomness * Noise.noise2(271.0F * (cubeX + px), 271.0F * (cubeY + py));
/* 323 */             py += this.randomness * Noise.noise2(271.0F * (cubeX + px) + 89.0F, 271.0F * (cubeY + py) + 137.0F);
/*     */           } 
/*     */           break;
/*     */       } 
/* 327 */       float dx = Math.abs(x - px);
/* 328 */       float dy = Math.abs(y - py);
/*     */       
/* 330 */       dx *= weight;
/* 331 */       dy *= weight;
/* 332 */       if (this.distancePower == 1.0F) {
/* 333 */         d = dx + dy;
/* 334 */       } else if (this.distancePower == 2.0F) {
/* 335 */         d = (float)Math.sqrt((dx * dx + dy * dy));
/*     */       } else {
/* 337 */         d = (float)Math.pow(((float)Math.pow(dx, this.distancePower) + (float)Math.pow(dy, this.distancePower)), (1.0F / this.distancePower));
/*     */       } 
/*     */       
/* 340 */       if (d < (results[0]).distance) {
/* 341 */         Point p = results[2];
/* 342 */         results[2] = results[1];
/* 343 */         results[1] = results[0];
/* 344 */         results[0] = p;
/* 345 */         p.distance = d;
/* 346 */         p.dx = dx;
/* 347 */         p.dy = dy;
/* 348 */         p.x = cubeX + px;
/* 349 */         p.y = cubeY + py;
/* 350 */       } else if (d < (results[1]).distance) {
/* 351 */         Point p = results[2];
/* 352 */         results[2] = results[1];
/* 353 */         results[1] = p;
/* 354 */         p.distance = d;
/* 355 */         p.dx = dx;
/* 356 */         p.dy = dy;
/* 357 */         p.x = cubeX + px;
/* 358 */         p.y = cubeY + py;
/* 359 */       } else if (d < (results[2]).distance) {
/* 360 */         Point p = results[2];
/* 361 */         p.distance = d;
/* 362 */         p.dx = dx;
/* 363 */         p.dy = dy;
/* 364 */         p.x = cubeX + px;
/* 365 */         p.y = cubeY + py;
/*     */       } 
/*     */     } 
/* 368 */     return (results[2]).distance;
/*     */   }
/*     */   
/*     */   public float evaluate(float x, float y) {
/* 372 */     for (int j = 0; j < this.results.length; j++) {
/* 373 */       (this.results[j]).distance = Float.POSITIVE_INFINITY;
/*     */     }
/* 375 */     int ix = (int)x;
/* 376 */     int iy = (int)y;
/* 377 */     float fx = x - ix;
/* 378 */     float fy = y - iy;
/*     */     
/* 380 */     float d = checkCube(fx, fy, ix, iy, this.results);
/* 381 */     if (d > fy)
/* 382 */       d = checkCube(fx, fy + 1.0F, ix, iy - 1, this.results); 
/* 383 */     if (d > 1.0F - fy)
/* 384 */       d = checkCube(fx, fy - 1.0F, ix, iy + 1, this.results); 
/* 385 */     if (d > fx) {
/* 386 */       checkCube(fx + 1.0F, fy, ix - 1, iy, this.results);
/* 387 */       if (d > fy)
/* 388 */         d = checkCube(fx + 1.0F, fy + 1.0F, ix - 1, iy - 1, this.results); 
/* 389 */       if (d > 1.0F - fy)
/* 390 */         d = checkCube(fx + 1.0F, fy - 1.0F, ix - 1, iy + 1, this.results); 
/*     */     } 
/* 392 */     if (d > 1.0F - fx) {
/* 393 */       d = checkCube(fx - 1.0F, fy, ix + 1, iy, this.results);
/* 394 */       if (d > fy)
/* 395 */         d = checkCube(fx - 1.0F, fy + 1.0F, ix + 1, iy - 1, this.results); 
/* 396 */       if (d > 1.0F - fy) {
/* 397 */         d = checkCube(fx - 1.0F, fy - 1.0F, ix + 1, iy + 1, this.results);
/*     */       }
/*     */     } 
/* 400 */     float t = 0.0F;
/* 401 */     for (int i = 0; i < 3; i++)
/* 402 */       t += this.coefficients[i] * (this.results[i]).distance; 
/* 403 */     if (this.angleCoefficient != 0.0F) {
/* 404 */       float angle = (float)Math.atan2((y - (this.results[0]).y), (x - (this.results[0]).x));
/* 405 */       if (angle < 0.0F)
/* 406 */         angle += 6.2831855F; 
/* 407 */       angle /= 12.566371F;
/* 408 */       t += this.angleCoefficient * angle;
/*     */     } 
/* 410 */     if (this.gradientCoefficient != 0.0F) {
/* 411 */       float a = 1.0F / ((this.results[0]).dy + (this.results[0]).dx);
/* 412 */       t += this.gradientCoefficient * a;
/*     */     } 
/* 414 */     return t;
/*     */   }
/*     */   
/*     */   public float turbulence2(float x, float y, float freq) {
/* 418 */     float t = 0.0F;
/*     */     float f;
/* 420 */     for (f = 1.0F; f <= freq; f *= 2.0F)
/* 421 */       t += evaluate(f * x, f * y) / f; 
/* 422 */     return t;
/*     */   }
/*     */   
/*     */   public int getPixel(int x, int y, int[] inPixels, int width, int height) {
/*     */     try {
/* 427 */       float nx = this.m00 * x + this.m01 * y;
/* 428 */       float ny = this.m10 * x + this.m11 * y;
/* 429 */       nx /= this.scale;
/* 430 */       ny /= this.scale * this.stretch;
/* 431 */       nx += 1000.0F;
/* 432 */       ny += 1000.0F;
/* 433 */       float f = (this.turbulence == 1.0F) ? evaluate(nx, ny) : turbulence2(nx, ny, this.turbulence);
/*     */ 
/*     */       
/* 436 */       f *= 2.0F;
/* 437 */       f *= this.amount;
/* 438 */       int a = -16777216;
/*     */       
/* 440 */       if (this.colormap != null) {
/* 441 */         int i = this.colormap.getColor(f);
/* 442 */         if (this.useColor) {
/* 443 */           int srcx = ImageMath.clamp((int)(((this.results[0]).x - 1000.0F) * this.scale), 0, width - 1);
/* 444 */           int srcy = ImageMath.clamp((int)(((this.results[0]).y - 1000.0F) * this.scale), 0, height - 1);
/* 445 */           i = inPixels[srcy * width + srcx];
/* 446 */           f = ((this.results[1]).distance - (this.results[0]).distance) / ((this.results[1]).distance + (this.results[0]).distance);
/* 447 */           f = ImageMath.smoothStep(this.coefficients[1], this.coefficients[0], f);
/* 448 */           i = ImageMath.mixColors(f, -16777216, i);
/*     */         } 
/* 450 */         return i;
/*     */       } 
/* 452 */       int v = PixelUtils.clamp((int)(f * 255.0F));
/* 453 */       int r = v << 16;
/* 454 */       int g = v << 8;
/* 455 */       int b = v;
/* 456 */       return a | r | g | b;
/*     */     
/*     */     }
/* 459 */     catch (Exception e) {
/* 460 */       e.printStackTrace();
/* 461 */       return 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 470 */     int index = 0;
/* 471 */     int[] outPixels = new int[width * height];
/*     */     
/* 473 */     for (int y = 0; y < height; y++) {
/* 474 */       for (int x = 0; x < width; x++) {
/* 475 */         outPixels[index++] = getPixel(x, y, inPixels, width, height);
/*     */       }
/*     */     } 
/* 478 */     return outPixels;
/*     */   }
/*     */   
/*     */   public void mutate(float mutationLevel, BufferedImageOp d, boolean keepShape, boolean keepColors) {
/* 482 */     CellularFilter dst = (CellularFilter)d;
/* 483 */     this.random.setSeed((int)System.currentTimeMillis());
/* 484 */     if (keepShape || this.amount == 0.0F) {
/* 485 */       dst.setGridType(getGridType());
/* 486 */       dst.setRandomness(getRandomness());
/* 487 */       dst.setScale(getScale());
/* 488 */       dst.setAngle(getAngle());
/* 489 */       dst.setStretch(getStretch());
/* 490 */       dst.setAmount(getAmount());
/* 491 */       dst.setTurbulence(getTurbulence());
/* 492 */       dst.setColormap(getColormap());
/* 493 */       dst.setDistancePower(getDistancePower());
/* 494 */       dst.setAngleCoefficient(getAngleCoefficient());
/* 495 */       for (int i = 0; i < 4; i++)
/* 496 */         dst.setCoefficient(i, getCoefficient(i)); 
/*     */     } else {
/* 498 */       dst.scale = mutate(this.scale, mutationLevel, 0.4F, 5.0F, 3.0F, 200.0F);
/* 499 */       dst.setAngle(mutate(this.angle, mutationLevel, 0.3F, 1.5707964F));
/* 500 */       dst.stretch = mutate(this.stretch, mutationLevel, 0.3F, 3.0F, 1.0F, 10.0F);
/* 501 */       dst.amount = mutate(this.amount, mutationLevel, 0.3F, 0.2F, 0.0F, 1.0F);
/* 502 */       dst.turbulence = mutate(this.turbulence, mutationLevel, 0.3F, 0.5F, 1.0F, 8.0F);
/* 503 */       dst.distancePower = mutate(this.distancePower, mutationLevel, 0.2F, 0.5F, 1.0F, 3.0F);
/* 504 */       dst.randomness = mutate(this.randomness, mutationLevel, 0.4F, 0.2F, 0.0F, 1.0F);
/* 505 */       for (int i = 0; i < this.coefficients.length; i++)
/* 506 */         dst.coefficients[i] = mutate(this.coefficients[i], mutationLevel, 0.3F, 0.2F, -1.0F, 1.0F); 
/* 507 */       if (this.random.nextFloat() <= mutationLevel * 0.2D)
/* 508 */         dst.gridType = this.random.nextInt() % 5; 
/* 509 */       dst.angleCoefficient = mutate(this.angleCoefficient, mutationLevel, 0.2F, 0.5F, -1.0F, 1.0F);
/*     */     } 
/* 511 */     if (keepColors || mutationLevel == 0.0F) {
/* 512 */       dst.setColormap(getColormap());
/* 513 */     } else if (this.random.nextFloat() <= mutationLevel) {
/* 514 */       if (this.random.nextFloat() <= mutationLevel) {
/* 515 */         dst.setColormap(Gradient.randomGradient());
/*     */       } else {
/* 517 */         ((Gradient)dst.getColormap()).mutate(mutationLevel);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   private float mutate(float n, float mutationLevel, float probability, float amount, float lower, float upper) {
/* 522 */     if (this.random.nextFloat() <= mutationLevel * probability)
/* 523 */       return n; 
/* 524 */     return ImageMath.clamp(n + mutationLevel * amount * (float)this.random.nextGaussian(), lower, upper);
/*     */   }
/*     */   
/*     */   private float mutate(float n, float mutationLevel, float probability, float amount) {
/* 528 */     if (this.random.nextFloat() <= mutationLevel * probability)
/* 529 */       return n; 
/* 530 */     return n + mutationLevel * amount * (float)this.random.nextGaussian();
/*     */   }
/*     */   
/*     */   public Object clone() {
/* 534 */     CellularFilter f = (CellularFilter)super.clone();
/* 535 */     f.coefficients = (float[])this.coefficients.clone();
/* 536 */     f.results = (Point[])this.results.clone();
/* 537 */     f.random = new Random();
/*     */ 
/*     */     
/* 540 */     return f;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 544 */     return "Texture/Cellular...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CellularFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */