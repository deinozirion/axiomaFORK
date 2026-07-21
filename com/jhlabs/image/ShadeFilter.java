/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Function2D;
/*     */ import com.jhlabs.math.ImageFunction2D;
/*     */ import com.jhlabs.vecmath.Color4f;
/*     */ import com.jhlabs.vecmath.Tuple3f;
/*     */ import com.jhlabs.vecmath.Tuple4f;
/*     */ import com.jhlabs.vecmath.Vector3f;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.Kernel;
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
/*     */ public class ShadeFilter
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
/*  38 */   private float viewDistance = 10000.0F;
/*  39 */   private int colorSource = 0;
/*  40 */   private int bumpSource = 0;
/*     */   private Function2D bumpFunction;
/*     */   private BufferedImage environmentMap;
/*     */   private int[] envPixels;
/*  44 */   private int envWidth = 1; private int envHeight = 1;
/*     */   
/*     */   private Vector3f l;
/*     */   
/*     */   private Vector3f v;
/*     */   
/*     */   private Vector3f n;
/*     */   private Color4f shadedColor;
/*     */   
/*     */   public ShadeFilter() {
/*  54 */     this.bumpHeight = 1.0F;
/*  55 */     this.bumpSoftness = 5.0F;
/*  56 */     this.l = new Vector3f();
/*  57 */     this.v = new Vector3f();
/*  58 */     this.n = new Vector3f();
/*  59 */     this.shadedColor = new Color4f();
/*  60 */     this.diffuse_color = new Color4f();
/*  61 */     this.specular_color = new Color4f();
/*  62 */     this.tmpv = new Vector3f();
/*  63 */     this.tmpv2 = new Vector3f();
/*     */   }
/*     */   private Color4f diffuse_color; private Color4f specular_color; private Vector3f tmpv; private Vector3f tmpv2; protected static final float r255 = 0.003921569F;
/*     */   public void setBumpFunction(Function2D bumpFunction) {
/*  67 */     this.bumpFunction = bumpFunction;
/*     */   }
/*     */   
/*     */   public Function2D getBumpFunction() {
/*  71 */     return this.bumpFunction;
/*     */   }
/*     */   
/*     */   public void setBumpHeight(float bumpHeight) {
/*  75 */     this.bumpHeight = bumpHeight;
/*     */   }
/*     */   
/*     */   public float getBumpHeight() {
/*  79 */     return this.bumpHeight;
/*     */   }
/*     */   
/*     */   public void setBumpSoftness(float bumpSoftness) {
/*  83 */     this.bumpSoftness = bumpSoftness;
/*     */   }
/*     */   
/*     */   public float getBumpSoftness() {
/*  87 */     return this.bumpSoftness;
/*     */   }
/*     */   
/*     */   public void setEnvironmentMap(BufferedImage environmentMap) {
/*  91 */     this.environmentMap = environmentMap;
/*  92 */     if (environmentMap != null) {
/*  93 */       this.envWidth = environmentMap.getWidth();
/*  94 */       this.envHeight = environmentMap.getHeight();
/*  95 */       this.envPixels = getRGB(environmentMap, 0, 0, this.envWidth, this.envHeight, null);
/*     */     } else {
/*  97 */       this.envWidth = this.envHeight = 1;
/*  98 */       this.envPixels = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public BufferedImage getEnvironmentMap() {
/* 103 */     return this.environmentMap;
/*     */   }
/*     */   
/*     */   public void setBumpSource(int bumpSource) {
/* 107 */     this.bumpSource = bumpSource;
/*     */   }
/*     */   
/*     */   public int getBumpSource() {
/* 111 */     return this.bumpSource;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setFromRGB(Color4f c, int argb) {
/* 117 */     c.set((argb >> 16 & 0xFF) * 0.003921569F, (argb >> 8 & 0xFF) * 0.003921569F, (argb & 0xFF) * 0.003921569F, (argb >> 24 & 0xFF) * 0.003921569F);
/*     */   }
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/*     */     ImageFunction2D imageFunction2D;
/* 121 */     int index = 0;
/* 122 */     int[] outPixels = new int[width * height];
/* 123 */     float width45 = Math.abs(6.0F * this.bumpHeight);
/* 124 */     boolean invertBumps = (this.bumpHeight < 0.0F);
/* 125 */     Vector3f position = new Vector3f(0.0F, 0.0F, 0.0F);
/* 126 */     Vector3f viewpoint = new Vector3f(width / 2.0F, height / 2.0F, this.viewDistance);
/* 127 */     Vector3f normal = new Vector3f();
/* 128 */     Color4f c = new Color4f();
/* 129 */     Function2D bump = this.bumpFunction;
/*     */     
/* 131 */     if (this.bumpSource == 0 || this.bumpSource == 1 || this.bumpSource == 2 || bump == null) {
/* 132 */       if (this.bumpSoftness != 0.0F) {
/* 133 */         int bumpWidth = width;
/* 134 */         int bumpHeight = height;
/* 135 */         int[] bumpPixels = inPixels;
/* 136 */         if (this.bumpSource == 2 && this.bumpFunction instanceof ImageFunction2D) {
/* 137 */           ImageFunction2D if2d = (ImageFunction2D)this.bumpFunction;
/* 138 */           bumpWidth = if2d.getWidth();
/* 139 */           bumpHeight = if2d.getHeight();
/* 140 */           bumpPixels = if2d.getPixels();
/*     */         } 
/* 142 */         Kernel kernel = GaussianFilter.makeKernel(this.bumpSoftness);
/* 143 */         int[] tmpPixels = new int[bumpWidth * bumpHeight];
/* 144 */         int[] softPixels = new int[bumpWidth * bumpHeight];
/* 145 */         GaussianFilter.convolveAndTranspose(kernel, bumpPixels, tmpPixels, bumpWidth, bumpHeight, true, ConvolveFilter.CLAMP_EDGES);
/* 146 */         GaussianFilter.convolveAndTranspose(kernel, tmpPixels, softPixels, bumpHeight, bumpWidth, true, ConvolveFilter.CLAMP_EDGES);
/* 147 */         imageFunction2D = new ImageFunction2D(softPixels, bumpWidth, bumpHeight, 1, (this.bumpSource == 1));
/*     */       } else {
/* 149 */         imageFunction2D = new ImageFunction2D(inPixels, width, height, 1, (this.bumpSource == 1));
/*     */       } 
/*     */     }
/* 152 */     Vector3f v1 = new Vector3f();
/* 153 */     Vector3f v2 = new Vector3f();
/* 154 */     Vector3f n = new Vector3f();
/*     */ 
/*     */     
/* 157 */     for (int y = 0; y < height; y++) {
/* 158 */       float ny = y;
/* 159 */       ((Tuple3f)position).y = y;
/* 160 */       for (int x = 0; x < width; x++) {
/* 161 */         float nx = x;
/*     */ 
/*     */         
/* 164 */         if (this.bumpSource != 3) {
/*     */ 
/*     */           
/* 167 */           int count = 0;
/* 168 */           ((Tuple3f)normal).x = ((Tuple3f)normal).y = ((Tuple3f)normal).z = 0.0F;
/* 169 */           float m0 = width45 * imageFunction2D.evaluate(nx, ny);
/* 170 */           float m1 = (x > 0) ? (width45 * imageFunction2D.evaluate(nx - 1.0F, ny) - m0) : -2.0F;
/* 171 */           float m2 = (y > 0) ? (width45 * imageFunction2D.evaluate(nx, ny - 1.0F) - m0) : -2.0F;
/* 172 */           float m3 = (x < width - 1) ? (width45 * imageFunction2D.evaluate(nx + 1.0F, ny) - m0) : -2.0F;
/* 173 */           float m4 = (y < height - 1) ? (width45 * imageFunction2D.evaluate(nx, ny + 1.0F) - m0) : -2.0F;
/*     */           
/* 175 */           if (m1 != -2.0F && m4 != -2.0F) {
/* 176 */             ((Tuple3f)v1).x = -1.0F; ((Tuple3f)v1).y = 0.0F; ((Tuple3f)v1).z = m1;
/* 177 */             ((Tuple3f)v2).x = 0.0F; ((Tuple3f)v2).y = 1.0F; ((Tuple3f)v2).z = m4;
/* 178 */             n.cross(v1, v2);
/* 179 */             n.normalize();
/* 180 */             if (((Tuple3f)n).z < 0.0D)
/* 181 */               ((Tuple3f)n).z = -((Tuple3f)n).z; 
/* 182 */             normal.add((Tuple3f)n);
/* 183 */             count++;
/*     */           } 
/*     */           
/* 186 */           if (m1 != -2.0F && m2 != -2.0F) {
/* 187 */             ((Tuple3f)v1).x = -1.0F; ((Tuple3f)v1).y = 0.0F; ((Tuple3f)v1).z = m1;
/* 188 */             ((Tuple3f)v2).x = 0.0F; ((Tuple3f)v2).y = -1.0F; ((Tuple3f)v2).z = m2;
/* 189 */             n.cross(v1, v2);
/* 190 */             n.normalize();
/* 191 */             if (((Tuple3f)n).z < 0.0D)
/* 192 */               ((Tuple3f)n).z = -((Tuple3f)n).z; 
/* 193 */             normal.add((Tuple3f)n);
/* 194 */             count++;
/*     */           } 
/*     */           
/* 197 */           if (m2 != -2.0F && m3 != -2.0F) {
/* 198 */             ((Tuple3f)v1).x = 0.0F; ((Tuple3f)v1).y = -1.0F; ((Tuple3f)v1).z = m2;
/* 199 */             ((Tuple3f)v2).x = 1.0F; ((Tuple3f)v2).y = 0.0F; ((Tuple3f)v2).z = m3;
/* 200 */             n.cross(v1, v2);
/* 201 */             n.normalize();
/* 202 */             if (((Tuple3f)n).z < 0.0D)
/* 203 */               ((Tuple3f)n).z = -((Tuple3f)n).z; 
/* 204 */             normal.add((Tuple3f)n);
/* 205 */             count++;
/*     */           } 
/*     */           
/* 208 */           if (m3 != -2.0F && m4 != -2.0F) {
/* 209 */             ((Tuple3f)v1).x = 1.0F; ((Tuple3f)v1).y = 0.0F; ((Tuple3f)v1).z = m3;
/* 210 */             ((Tuple3f)v2).x = 0.0F; ((Tuple3f)v2).y = 1.0F; ((Tuple3f)v2).z = m4;
/* 211 */             n.cross(v1, v2);
/* 212 */             n.normalize();
/* 213 */             if (((Tuple3f)n).z < 0.0D)
/* 214 */               ((Tuple3f)n).z = -((Tuple3f)n).z; 
/* 215 */             normal.add((Tuple3f)n);
/* 216 */             count++;
/*     */           } 
/*     */ 
/*     */           
/* 220 */           ((Tuple3f)normal).x /= count;
/* 221 */           ((Tuple3f)normal).y /= count;
/* 222 */           ((Tuple3f)normal).z /= count;
/*     */         } 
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
/* 244 */         if (invertBumps) {
/* 245 */           ((Tuple3f)normal).x = -((Tuple3f)normal).x;
/* 246 */           ((Tuple3f)normal).y = -((Tuple3f)normal).y;
/*     */         } 
/* 248 */         ((Tuple3f)position).x = x;
/*     */         
/* 250 */         if (((Tuple3f)normal).z >= 0.0F)
/*     */         
/* 252 */         { if (this.environmentMap != null) {
/*     */             
/* 254 */             this.tmpv2.set((Tuple3f)viewpoint);
/* 255 */             this.tmpv2.sub((Tuple3f)position);
/* 256 */             this.tmpv2.normalize();
/* 257 */             this.tmpv.set((Tuple3f)normal);
/* 258 */             this.tmpv.normalize();
/*     */ 
/*     */             
/* 261 */             this.tmpv.scale(2.0F * this.tmpv.dot(this.tmpv2));
/* 262 */             this.tmpv.sub((Tuple3f)this.v);
/*     */             
/* 264 */             this.tmpv.normalize();
/* 265 */             setFromRGB(c, getEnvironmentMapP(normal, inPixels, width, height));
/* 266 */             int alpha = inPixels[index] & 0xFF000000;
/* 267 */             int rgb = (int)(((Tuple4f)c).x * 255.0F) << 16 | (int)(((Tuple4f)c).y * 255.0F) << 8 | (int)(((Tuple4f)c).z * 255.0F);
/* 268 */             outPixels[index++] = alpha | rgb;
/*     */           } else {
/* 270 */             outPixels[index++] = 0;
/*     */           }  }
/* 272 */         else { outPixels[index++] = 0; }
/*     */       
/*     */       } 
/* 275 */     }  return outPixels;
/*     */   }
/*     */   
/*     */   private int getEnvironmentMapP(Vector3f normal, int[] inPixels, int width, int height) {
/* 279 */     if (this.environmentMap != null) {
/* 280 */       float x = 0.5F * (1.0F + ((Tuple3f)normal).x);
/* 281 */       float y = 0.5F * (1.0F + ((Tuple3f)normal).y);
/* 282 */       x = ImageMath.clamp(x * this.envWidth, 0.0F, (this.envWidth - 1));
/* 283 */       y = ImageMath.clamp(y * this.envHeight, 0.0F, (this.envHeight - 1));
/* 284 */       int ix = (int)x;
/* 285 */       int iy = (int)y;
/*     */       
/* 287 */       float xWeight = x - ix;
/* 288 */       float yWeight = y - iy;
/* 289 */       int i = this.envWidth * iy + ix;
/* 290 */       int dx = (ix == this.envWidth - 1) ? 0 : 1;
/* 291 */       int dy = (iy == this.envHeight - 1) ? 0 : this.envWidth;
/* 292 */       return ImageMath.bilinearInterpolate(xWeight, yWeight, this.envPixels[i], this.envPixels[i + dx], this.envPixels[i + dy], this.envPixels[i + dx + dy]);
/*     */     } 
/* 294 */     return 0;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 298 */     return "Stylize/Shade...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ShadeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */