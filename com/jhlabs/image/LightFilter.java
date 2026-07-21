/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Function2D;
/*     */ import com.jhlabs.math.ImageFunction2D;
/*     */ import com.jhlabs.vecmath.Color4f;
/*     */ import com.jhlabs.vecmath.Tuple3f;
/*     */ import com.jhlabs.vecmath.Tuple4f;
/*     */ import com.jhlabs.vecmath.Vector3f;
/*     */ import java.awt.Color;
/*     */ import java.awt.Image;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.Kernel;
/*     */ import java.io.Serializable;
/*     */ import java.util.Vector;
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
/*     */ public class LightFilter
/*     */   extends WholeImageFilter
/*     */   implements Serializable
/*     */ {
/*     */   public static final int COLORS_FROM_IMAGE = 0;
/*     */   public static final int COLORS_CONSTANT = 1;
/*     */   public static final int BUMPS_FROM_IMAGE = 0;
/*     */   public static final int BUMPS_FROM_IMAGE_ALPHA = 1;
/*     */   public static final int BUMPS_FROM_MAP = 2;
/*     */   public static final int BUMPS_FROM_BEVEL = 3;
/*     */   private float bumpHeight;
/*     */   private float bumpSoftness;
/*     */   private int bumpShape;
/*  39 */   private float viewDistance = 10000.0F;
/*     */   Material material;
/*     */   private Vector lights;
/*  42 */   private int colorSource = 0;
/*  43 */   private int bumpSource = 0;
/*     */   private Function2D bumpFunction;
/*     */   private Image environmentMap;
/*     */   private int[] envPixels;
/*  47 */   private int envWidth = 1; private int envHeight = 1;
/*     */   
/*     */   private Vector3f l;
/*     */   
/*     */   private Vector3f v;
/*     */   
/*     */   private Vector3f n;
/*     */   private Color4f shadedColor;
/*     */   private Color4f diffuse_color;
/*     */   private Color4f specular_color;
/*     */   
/*     */   public LightFilter() {
/*  59 */     this.lights = new Vector();
/*  60 */     addLight(new DistantLight(this));
/*  61 */     this.bumpHeight = 1.0F;
/*  62 */     this.bumpSoftness = 5.0F;
/*  63 */     this.bumpShape = 0;
/*  64 */     this.material = new Material();
/*  65 */     this.l = new Vector3f();
/*  66 */     this.v = new Vector3f();
/*  67 */     this.n = new Vector3f();
/*  68 */     this.shadedColor = new Color4f();
/*  69 */     this.diffuse_color = new Color4f();
/*  70 */     this.specular_color = new Color4f();
/*  71 */     this.tmpv = new Vector3f();
/*  72 */     this.tmpv2 = new Vector3f();
/*     */   }
/*     */   private Vector3f tmpv; private Vector3f tmpv2; protected static final float r255 = 0.003921569F; public static final int AMBIENT = 0; public static final int DISTANT = 1; public static final int POINT = 2; public static final int SPOT = 3;
/*     */   public void setBumpFunction(Function2D bumpFunction) {
/*  76 */     this.bumpFunction = bumpFunction;
/*     */   }
/*     */   
/*     */   public Function2D getBumpFunction() {
/*  80 */     return this.bumpFunction;
/*     */   }
/*     */   
/*     */   public void setBumpHeight(float bumpHeight) {
/*  84 */     this.bumpHeight = bumpHeight;
/*     */   }
/*     */   
/*     */   public float getBumpHeight() {
/*  88 */     return this.bumpHeight;
/*     */   }
/*     */   
/*     */   public void setBumpSoftness(float bumpSoftness) {
/*  92 */     this.bumpSoftness = bumpSoftness;
/*     */   }
/*     */   
/*     */   public float getBumpSoftness() {
/*  96 */     return this.bumpSoftness;
/*     */   }
/*     */   
/*     */   public void setBumpShape(int bumpShape) {
/* 100 */     this.bumpShape = bumpShape;
/*     */   }
/*     */   
/*     */   public int getBumpShape() {
/* 104 */     return this.bumpShape;
/*     */   }
/*     */   
/*     */   public void setViewDistance(float viewDistance) {
/* 108 */     this.viewDistance = viewDistance;
/*     */   }
/*     */   
/*     */   public float getViewDistance() {
/* 112 */     return this.viewDistance;
/*     */   }
/*     */   
/*     */   public void setEnvironmentMap(BufferedImage environmentMap) {
/* 116 */     this.environmentMap = environmentMap;
/* 117 */     if (environmentMap != null) {
/* 118 */       this.envWidth = environmentMap.getWidth();
/* 119 */       this.envHeight = environmentMap.getHeight();
/* 120 */       this.envPixels = getRGB(environmentMap, 0, 0, this.envWidth, this.envHeight, null);
/*     */     } else {
/* 122 */       this.envWidth = this.envHeight = 1;
/* 123 */       this.envPixels = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Image getEnvironmentMap() {
/* 128 */     return this.environmentMap;
/*     */   }
/*     */   
/*     */   public void setColorSource(int colorSource) {
/* 132 */     this.colorSource = colorSource;
/*     */   }
/*     */   
/*     */   public int getColorSource() {
/* 136 */     return this.colorSource;
/*     */   }
/*     */   
/*     */   public void setBumpSource(int bumpSource) {
/* 140 */     this.bumpSource = bumpSource;
/*     */   }
/*     */   
/*     */   public int getBumpSource() {
/* 144 */     return this.bumpSource;
/*     */   }
/*     */   
/*     */   public void setDiffuseColor(int diffuseColor) {
/* 148 */     this.material.diffuseColor = diffuseColor;
/*     */   }
/*     */   
/*     */   public int getDiffuseColor() {
/* 152 */     return this.material.diffuseColor;
/*     */   }
/*     */   
/*     */   public void addLight(Light light) {
/* 156 */     this.lights.addElement(light);
/*     */   }
/*     */   
/*     */   public void removeLight(Light light) {
/* 160 */     this.lights.removeElement(light);
/*     */   }
/*     */   
/*     */   public Vector getLights() {
/* 164 */     return this.lights;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setFromRGB(Color4f c, int argb) {
/* 170 */     c.set((argb >> 16 & 0xFF) * 0.003921569F, (argb >> 8 & 0xFF) * 0.003921569F, (argb & 0xFF) * 0.003921569F, (argb >> 24 & 0xFF) * 0.003921569F);
/*     */   }
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*     */     ImageFunction2D imageFunction2D;
/* 174 */     int index = 0;
/* 175 */     int[] outPixels = new int[width * height];
/* 176 */     float width45 = Math.abs(6.0F * this.bumpHeight);
/* 177 */     boolean invertBumps = (this.bumpHeight < 0.0F);
/* 178 */     Vector3f position = new Vector3f(0.0F, 0.0F, 0.0F);
/* 179 */     Vector3f viewpoint = new Vector3f(width / 2.0F, height / 2.0F, this.viewDistance);
/* 180 */     Vector3f normal = new Vector3f();
/* 181 */     Color4f envColor = new Color4f();
/* 182 */     Color4f diffuseColor = new Color4f(new Color(this.material.diffuseColor));
/* 183 */     Color4f specularColor = new Color4f(new Color(this.material.specularColor));
/* 184 */     Function2D bump = this.bumpFunction;
/*     */ 
/*     */     
/* 187 */     if (this.bumpSource == 0 || this.bumpSource == 1 || this.bumpSource == 2 || bump == null) {
/* 188 */       if (this.bumpSoftness != 0.0F) {
/* 189 */         int bumpWidth = width;
/* 190 */         int bumpHeight = height;
/* 191 */         int[] bumpPixels = inPixels;
/* 192 */         if (this.bumpSource == 2 && this.bumpFunction instanceof ImageFunction2D) {
/* 193 */           ImageFunction2D if2d = (ImageFunction2D)this.bumpFunction;
/* 194 */           bumpWidth = if2d.getWidth();
/* 195 */           bumpHeight = if2d.getHeight();
/* 196 */           bumpPixels = if2d.getPixels();
/*     */         } 
/* 198 */         int[] tmpPixels = new int[bumpWidth * bumpHeight];
/* 199 */         int[] softPixels = new int[bumpWidth * bumpHeight];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 206 */         Kernel kernel = GaussianFilter.makeKernel(this.bumpSoftness);
/* 207 */         GaussianFilter.convolveAndTranspose(kernel, bumpPixels, tmpPixels, bumpWidth, bumpHeight, true, ConvolveFilter.WRAP_EDGES);
/* 208 */         GaussianFilter.convolveAndTranspose(kernel, tmpPixels, softPixels, bumpHeight, bumpWidth, true, ConvolveFilter.WRAP_EDGES);
/* 209 */         imageFunction2D = new ImageFunction2D(softPixels, bumpWidth, bumpHeight, 1, (this.bumpSource == 1));
/* 210 */         ImageFunction2D imageFunction2D1 = imageFunction2D;
/* 211 */         if (this.bumpShape != 0) {
/* 212 */           Function2D function2D = new Function2D(this, (Function2D)imageFunction2D1) { private Function2D original; private final Function2D val$bbump;
/*     */               private final LightFilter this$0;
/*     */               
/*     */               public float evaluate(float x, float y) {
/* 216 */                 float v = this.original.evaluate(x, y);
/* 217 */                 switch (this.this$0.bumpShape) {
/*     */                   case 1:
/* 219 */                     v = (v > 0.5F) ? 0.5F : v;
/*     */                     break;
/*     */                   case 2:
/* 222 */                     v = (v < 0.5F) ? 0.5F : v;
/*     */                     break;
/*     */                   case 3:
/* 225 */                     v = ImageMath.triangle(v);
/*     */                     break;
/*     */                   case 4:
/* 228 */                     v = ImageMath.circleDown(v);
/*     */                     break;
/*     */                   
/*     */                   case 5:
/* 232 */                     v = ImageMath.gain(v, 0.75F);
/*     */                     break;
/*     */                 } 
/* 235 */                 return v;
/*     */               } }
/*     */             ;
/*     */         }
/* 239 */       } else if (this.bumpSource != 2) {
/* 240 */         imageFunction2D = new ImageFunction2D(inPixels, width, height, 1, (this.bumpSource == 1));
/*     */       } 
/*     */     }
/* 243 */     float reflectivity = this.material.reflectivity;
/* 244 */     float areflectivity = 1.0F - reflectivity;
/* 245 */     Vector3f v1 = new Vector3f();
/* 246 */     Vector3f v2 = new Vector3f();
/* 247 */     Vector3f n = new Vector3f();
/* 248 */     Light[] lightsArray = new Light[this.lights.size()];
/* 249 */     this.lights.copyInto((Object[])lightsArray);
/* 250 */     for (int i = 0; i < lightsArray.length; i++) {
/* 251 */       lightsArray[i].prepare(width, height);
/*     */     }
/* 253 */     float[][] heightWindow = new float[3][width];
/* 254 */     for (int x = 0; x < width; x++) {
/* 255 */       heightWindow[1][x] = width45 * imageFunction2D.evaluate(x, 0.0F);
/*     */     }
/*     */     
/* 258 */     for (int y = 0; y < height; y++) {
/* 259 */       boolean y0 = (y > 0);
/* 260 */       boolean y1 = (y < height - 1);
/* 261 */       ((Tuple3f)position).y = y; int j;
/* 262 */       for (j = 0; j < width; j++)
/* 263 */         heightWindow[2][j] = width45 * imageFunction2D.evaluate(j, (y + 1)); 
/* 264 */       for (j = 0; j < width; j++) {
/* 265 */         boolean x0 = (j > 0);
/* 266 */         boolean x1 = (j < width - 1);
/*     */ 
/*     */         
/* 269 */         if (this.bumpSource != 3) {
/*     */ 
/*     */           
/* 272 */           int count = 0;
/* 273 */           ((Tuple3f)normal).x = ((Tuple3f)normal).y = ((Tuple3f)normal).z = 0.0F;
/* 274 */           float m0 = heightWindow[1][j];
/* 275 */           float m1 = x0 ? (heightWindow[1][j - 1] - m0) : 0.0F;
/* 276 */           float m2 = y0 ? (heightWindow[0][j] - m0) : 0.0F;
/* 277 */           float m3 = x1 ? (heightWindow[1][j + 1] - m0) : 0.0F;
/* 278 */           float m4 = y1 ? (heightWindow[2][j] - m0) : 0.0F;
/*     */           
/* 280 */           if (x0 && y1) {
/* 281 */             ((Tuple3f)v1).x = -1.0F; ((Tuple3f)v1).y = 0.0F; ((Tuple3f)v1).z = m1;
/* 282 */             ((Tuple3f)v2).x = 0.0F; ((Tuple3f)v2).y = 1.0F; ((Tuple3f)v2).z = m4;
/* 283 */             n.cross(v1, v2);
/* 284 */             n.normalize();
/* 285 */             if (((Tuple3f)n).z < 0.0D)
/* 286 */               ((Tuple3f)n).z = -((Tuple3f)n).z; 
/* 287 */             normal.add((Tuple3f)n);
/* 288 */             count++;
/*     */           } 
/*     */           
/* 291 */           if (x0 && y0) {
/* 292 */             ((Tuple3f)v1).x = -1.0F; ((Tuple3f)v1).y = 0.0F; ((Tuple3f)v1).z = m1;
/* 293 */             ((Tuple3f)v2).x = 0.0F; ((Tuple3f)v2).y = -1.0F; ((Tuple3f)v2).z = m2;
/* 294 */             n.cross(v1, v2);
/* 295 */             n.normalize();
/* 296 */             if (((Tuple3f)n).z < 0.0D)
/* 297 */               ((Tuple3f)n).z = -((Tuple3f)n).z; 
/* 298 */             normal.add((Tuple3f)n);
/* 299 */             count++;
/*     */           } 
/*     */           
/* 302 */           if (y0 && x1) {
/* 303 */             ((Tuple3f)v1).x = 0.0F; ((Tuple3f)v1).y = -1.0F; ((Tuple3f)v1).z = m2;
/* 304 */             ((Tuple3f)v2).x = 1.0F; ((Tuple3f)v2).y = 0.0F; ((Tuple3f)v2).z = m3;
/* 305 */             n.cross(v1, v2);
/* 306 */             n.normalize();
/* 307 */             if (((Tuple3f)n).z < 0.0D)
/* 308 */               ((Tuple3f)n).z = -((Tuple3f)n).z; 
/* 309 */             normal.add((Tuple3f)n);
/* 310 */             count++;
/*     */           } 
/*     */           
/* 313 */           if (x1 && y1) {
/* 314 */             ((Tuple3f)v1).x = 1.0F; ((Tuple3f)v1).y = 0.0F; ((Tuple3f)v1).z = m3;
/* 315 */             ((Tuple3f)v2).x = 0.0F; ((Tuple3f)v2).y = 1.0F; ((Tuple3f)v2).z = m4;
/* 316 */             n.cross(v1, v2);
/* 317 */             n.normalize();
/* 318 */             if (((Tuple3f)n).z < 0.0D)
/* 319 */               ((Tuple3f)n).z = -((Tuple3f)n).z; 
/* 320 */             normal.add((Tuple3f)n);
/* 321 */             count++;
/*     */           } 
/*     */ 
/*     */           
/* 325 */           ((Tuple3f)normal).x /= count;
/* 326 */           ((Tuple3f)normal).y /= count;
/* 327 */           ((Tuple3f)normal).z /= count;
/*     */         } 
/* 329 */         if (invertBumps) {
/* 330 */           ((Tuple3f)normal).x = -((Tuple3f)normal).x;
/* 331 */           ((Tuple3f)normal).y = -((Tuple3f)normal).y;
/*     */         } 
/* 333 */         ((Tuple3f)position).x = j;
/*     */         
/* 335 */         if (((Tuple3f)normal).z >= 0.0F) {
/*     */           
/* 337 */           if (this.colorSource == 0) {
/* 338 */             setFromRGB(diffuseColor, inPixels[index]);
/*     */           } else {
/* 340 */             setFromRGB(diffuseColor, this.material.diffuseColor);
/* 341 */           }  if (reflectivity != 0.0F && this.environmentMap != null) {
/*     */             
/* 343 */             this.tmpv2.set((Tuple3f)viewpoint);
/* 344 */             this.tmpv2.sub((Tuple3f)position);
/* 345 */             this.tmpv2.normalize();
/* 346 */             this.tmpv.set((Tuple3f)normal);
/* 347 */             this.tmpv.normalize();
/*     */ 
/*     */             
/* 350 */             this.tmpv.scale(2.0F * this.tmpv.dot(this.tmpv2));
/* 351 */             this.tmpv.sub((Tuple3f)this.v);
/*     */             
/* 353 */             this.tmpv.normalize();
/* 354 */             setFromRGB(envColor, getEnvironmentMap(this.tmpv, inPixels, width, height));
/* 355 */             ((Tuple4f)diffuseColor).x = reflectivity * ((Tuple4f)envColor).x + areflectivity * ((Tuple4f)diffuseColor).x;
/* 356 */             ((Tuple4f)diffuseColor).y = reflectivity * ((Tuple4f)envColor).y + areflectivity * ((Tuple4f)diffuseColor).y;
/* 357 */             ((Tuple4f)diffuseColor).z = reflectivity * ((Tuple4f)envColor).z + areflectivity * ((Tuple4f)diffuseColor).z;
/*     */           } 
/*     */           
/* 360 */           Color4f c = phongShade(position, viewpoint, normal, diffuseColor, specularColor, this.material, lightsArray);
/* 361 */           int alpha = inPixels[index] & 0xFF000000;
/* 362 */           int rgb = (int)(((Tuple4f)c).x * 255.0F) << 16 | (int)(((Tuple4f)c).y * 255.0F) << 8 | (int)(((Tuple4f)c).z * 255.0F);
/* 363 */           outPixels[index++] = alpha | rgb;
/*     */         } else {
/* 365 */           outPixels[index++] = 0;
/*     */         } 
/* 367 */       }  float[] t = heightWindow[0];
/* 368 */       heightWindow[0] = heightWindow[1];
/* 369 */       heightWindow[1] = heightWindow[2];
/* 370 */       heightWindow[2] = t;
/*     */     } 
/* 372 */     return outPixels;
/*     */   }
/*     */   
/*     */   public Color4f phongShade(Vector3f position, Vector3f viewpoint, Vector3f normal, Color4f diffuseColor, Color4f specularColor, Material material, Light[] lightsArray) {
/* 376 */     this.shadedColor.set((Tuple4f)diffuseColor);
/* 377 */     this.shadedColor.scale(material.ambientIntensity);
/*     */     
/* 379 */     for (int i = 0; i < lightsArray.length; i++) {
/* 380 */       Light light = lightsArray[i];
/* 381 */       this.n.set((Tuple3f)normal);
/* 382 */       this.l.set((Tuple3f)light.position);
/* 383 */       if (light.type != 1)
/* 384 */         this.l.sub((Tuple3f)position); 
/* 385 */       this.l.normalize();
/* 386 */       float nDotL = this.n.dot(this.l);
/* 387 */       if (nDotL >= 0.0D) {
/* 388 */         float rv, dDotL = 0.0F;
/*     */         
/* 390 */         this.v.set((Tuple3f)viewpoint);
/* 391 */         this.v.sub((Tuple3f)position);
/* 392 */         this.v.normalize();
/*     */ 
/*     */         
/* 395 */         if (light.type == 3) {
/* 396 */           dDotL = light.direction.dot(this.l);
/* 397 */           if (dDotL < light.cosConeAngle) {
/*     */             continue;
/*     */           }
/*     */         } 
/* 401 */         this.n.scale(2.0F * nDotL);
/* 402 */         this.n.sub((Tuple3f)this.l);
/* 403 */         float rDotV = this.n.dot(this.v);
/*     */ 
/*     */         
/* 406 */         if (rDotV < 0.0D) {
/* 407 */           rv = 0.0F;
/*     */         } else {
/*     */           
/* 410 */           rv = rDotV / (material.highlight - material.highlight * rDotV + rDotV);
/*     */         } 
/*     */         
/* 413 */         if (light.type == 3) {
/* 414 */           dDotL = light.cosConeAngle / dDotL;
/* 415 */           float e = dDotL;
/* 416 */           e *= e;
/* 417 */           e *= e;
/* 418 */           e *= e;
/* 419 */           e = (float)Math.pow(dDotL, (light.focus * 10.0F)) * (1.0F - e);
/* 420 */           rv *= e;
/* 421 */           nDotL *= e;
/*     */         } 
/*     */         
/* 424 */         this.diffuse_color.set((Tuple4f)diffuseColor);
/* 425 */         this.diffuse_color.scale(material.diffuseReflectivity);
/* 426 */         ((Tuple4f)this.diffuse_color).x *= ((Tuple4f)light.realColor).x * nDotL;
/* 427 */         ((Tuple4f)this.diffuse_color).y *= ((Tuple4f)light.realColor).y * nDotL;
/* 428 */         ((Tuple4f)this.diffuse_color).z *= ((Tuple4f)light.realColor).z * nDotL;
/* 429 */         this.specular_color.set((Tuple4f)specularColor);
/* 430 */         this.specular_color.scale(material.specularReflectivity);
/* 431 */         ((Tuple4f)this.specular_color).x *= ((Tuple4f)light.realColor).x * rv;
/* 432 */         ((Tuple4f)this.specular_color).y *= ((Tuple4f)light.realColor).y * rv;
/* 433 */         ((Tuple4f)this.specular_color).z *= ((Tuple4f)light.realColor).z * rv;
/* 434 */         this.diffuse_color.add((Tuple4f)this.specular_color);
/* 435 */         this.diffuse_color.clamp(0.0F, 1.0F);
/* 436 */         this.shadedColor.add((Tuple4f)this.diffuse_color);
/*     */       }  continue;
/*     */     } 
/* 439 */     this.shadedColor.clamp(0.0F, 1.0F);
/* 440 */     return this.shadedColor;
/*     */   }
/*     */   
/*     */   private int getEnvironmentMap(Vector3f normal, int[] inPixels, int width, int height) {
/* 444 */     if (this.environmentMap != null) {
/* 445 */       float angle = (float)Math.acos(-((Tuple3f)normal).y);
/*     */ 
/*     */       
/* 448 */       float y = angle / 3.1415927F;
/*     */       
/* 450 */       if (y == 0.0F || y == 1.0F) {
/* 451 */         x = 0.0F;
/*     */       } else {
/* 453 */         float f = ((Tuple3f)normal).x / (float)Math.sin(angle);
/*     */         
/* 455 */         if (f > 1.0F) {
/* 456 */           f = 1.0F;
/* 457 */         } else if (f < -1.0F) {
/* 458 */           f = -1.0F;
/*     */         } 
/* 460 */         x = (float)Math.acos(f) / 3.1415927F;
/*     */       } 
/*     */       
/* 463 */       float x = ImageMath.clamp(x * this.envWidth, 0.0F, (this.envWidth - 1));
/* 464 */       y = ImageMath.clamp(y * this.envHeight, 0.0F, (this.envHeight - 1));
/* 465 */       int ix = (int)x;
/* 466 */       int iy = (int)y;
/*     */       
/* 468 */       float xWeight = x - ix;
/* 469 */       float yWeight = y - iy;
/* 470 */       int i = this.envWidth * iy + ix;
/* 471 */       int dx = (ix == this.envWidth - 1) ? 0 : 1;
/* 472 */       int dy = (iy == this.envHeight - 1) ? 0 : this.envWidth;
/* 473 */       return ImageMath.bilinearInterpolate(xWeight, yWeight, this.envPixels[i], this.envPixels[i + dx], this.envPixels[i + dy], this.envPixels[i + dx + dy]);
/*     */     } 
/* 475 */     return 0;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 479 */     return "Stylize/Light Effects...";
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
/*     */   public static class Material
/*     */   {
/* 493 */     float ambientIntensity = 0.5F;
/* 494 */     float diffuseReflectivity = 1.0F;
/* 495 */     float specularReflectivity = 1.0F;
/* 496 */     float highlight = 3.0F;
/* 497 */     float reflectivity = 0.0F;
/* 498 */     int diffuseColor = -7829368;
/* 499 */     int specularColor = -1;
/*     */ 
/*     */     
/*     */     public void setDiffuseColor(int diffuseColor) {
/* 503 */       this.diffuseColor = diffuseColor;
/*     */     }
/*     */     
/*     */     public int getDiffuseColor() {
/* 507 */       return this.diffuseColor;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Light
/*     */     implements Cloneable
/*     */   {
/* 519 */     int type = 0;
/*     */     Vector3f position;
/*     */     Vector3f direction;
/* 522 */     Color4f realColor = new Color4f();
/* 523 */     int color = -1;
/*     */     float intensity;
/*     */     float azimuth;
/*     */     float elevation;
/* 527 */     float focus = 0.5F;
/* 528 */     float centreX = 0.5F, centreY = 0.5F;
/* 529 */     float coneAngle = 0.5235988F;
/*     */     float cosConeAngle;
/* 531 */     float distance = 100.0F;
/*     */     
/*     */     public Light() {
/* 534 */       this(4.712389F, 0.5235988F, 1.0F);
/*     */     }
/*     */     
/*     */     public Light(float azimuth, float elevation, float intensity) {
/* 538 */       this.azimuth = azimuth;
/* 539 */       this.elevation = elevation;
/* 540 */       this.intensity = intensity;
/*     */     }
/*     */     
/*     */     public void setAzimuth(float azimuth) {
/* 544 */       this.azimuth = azimuth;
/*     */     }
/*     */     
/*     */     public float getAzimuth() {
/* 548 */       return this.azimuth;
/*     */     }
/*     */     
/*     */     public void setElevation(float elevation) {
/* 552 */       this.elevation = elevation;
/*     */     }
/*     */     
/*     */     public float getElevation() {
/* 556 */       return this.elevation;
/*     */     }
/*     */     
/*     */     public void setDistance(float distance) {
/* 560 */       this.distance = distance;
/*     */     }
/*     */     
/*     */     public float getDistance() {
/* 564 */       return this.distance;
/*     */     }
/*     */     
/*     */     public void setIntensity(float intensity) {
/* 568 */       this.intensity = intensity;
/*     */     }
/*     */     
/*     */     public float getIntensity() {
/* 572 */       return this.intensity;
/*     */     }
/*     */     
/*     */     public void setConeAngle(float coneAngle) {
/* 576 */       this.coneAngle = coneAngle;
/*     */     }
/*     */     
/*     */     public float getConeAngle() {
/* 580 */       return this.coneAngle;
/*     */     }
/*     */     
/*     */     public void setFocus(float focus) {
/* 584 */       this.focus = focus;
/*     */     }
/*     */     
/*     */     public float getFocus() {
/* 588 */       return this.focus;
/*     */     }
/*     */     
/*     */     public void setColor(int color) {
/* 592 */       this.color = color;
/*     */     }
/*     */     
/*     */     public int getColor() {
/* 596 */       return this.color;
/*     */     }
/*     */     
/*     */     public void setCentreX(float x) {
/* 600 */       this.centreX = x;
/*     */     }
/*     */     
/*     */     public float getCentreX() {
/* 604 */       return this.centreX;
/*     */     }
/*     */     
/*     */     public void setCentreY(float y) {
/* 608 */       this.centreY = y;
/*     */     }
/*     */     
/*     */     public float getCentreY() {
/* 612 */       return this.centreY;
/*     */     }
/*     */     
/*     */     public void prepare(int width, int height) {
/* 616 */       float lx = (float)(Math.cos(this.azimuth) * Math.cos(this.elevation));
/* 617 */       float ly = (float)(Math.sin(this.azimuth) * Math.cos(this.elevation));
/* 618 */       float lz = (float)Math.sin(this.elevation);
/* 619 */       this.direction = new Vector3f(lx, ly, lz);
/* 620 */       this.direction.normalize();
/* 621 */       if (this.type != 1) {
/* 622 */         lx *= this.distance;
/* 623 */         ly *= this.distance;
/* 624 */         lz *= this.distance;
/* 625 */         lx += width * this.centreX;
/* 626 */         ly += height * this.centreY;
/*     */       } 
/* 628 */       this.position = new Vector3f(lx, ly, lz);
/* 629 */       this.realColor.set(new Color(this.color));
/* 630 */       this.realColor.scale(this.intensity);
/* 631 */       this.cosConeAngle = (float)Math.cos(this.coneAngle);
/*     */     }
/*     */     
/*     */     public Object clone() {
/*     */       try {
/* 636 */         Light copy = (Light)super.clone();
/* 637 */         return copy;
/*     */       }
/* 639 */       catch (CloneNotSupportedException e) {
/* 640 */         return null;
/*     */       } 
/*     */     }
/*     */     
/*     */     public String toString() {
/* 645 */       return "Light";
/*     */     } }
/*     */   public class AmbientLight extends Light { private final LightFilter this$0;
/*     */     
/*     */     public AmbientLight(LightFilter this$0) {
/* 650 */       this.this$0 = this$0;
/*     */     } public String toString() {
/* 652 */       return "Ambient Light";
/*     */     } }
/*     */   public class PointLight extends Light { private final LightFilter this$0;
/*     */     
/*     */     public PointLight(LightFilter this$0) {
/* 657 */       this.this$0 = this$0;
/* 658 */       this.type = 2;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 662 */       return "Point Light";
/*     */     } }
/*     */   public class DistantLight extends Light { private final LightFilter this$0;
/*     */     
/*     */     public DistantLight(LightFilter this$0) {
/* 667 */       this.this$0 = this$0;
/* 668 */       this.type = 1;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 672 */       return "Distant Light";
/*     */     } }
/*     */   public class SpotLight extends Light { private final LightFilter this$0;
/*     */     
/*     */     public SpotLight(LightFilter this$0) {
/* 677 */       this.this$0 = this$0;
/* 678 */       this.type = 3;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 682 */       return "Spotlight";
/*     */     } }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\LightFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */