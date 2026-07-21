/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ColorModel;
/*     */ import java.awt.image.WritableRaster;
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
/*     */ public class CurlFilter
/*     */   extends TransformFilter
/*     */ {
/*  28 */   private float angle = 0.0F;
/*  29 */   private float transition = 0.0F;
/*     */   
/*     */   private float width;
/*     */   
/*     */   private float height;
/*     */   
/*     */   private float radius;
/*     */ 
/*     */   
/*     */   public CurlFilter() {
/*  39 */     setEdgeAction(0);
/*     */   }
/*     */   
/*     */   public void setTransition(float transition) {
/*  43 */     this.transition = transition;
/*     */   }
/*     */   
/*     */   public float getTransition() {
/*  47 */     return this.transition;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  51 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  55 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setRadius(float radius) {
/*  59 */     this.radius = radius;
/*     */   }
/*     */   
/*     */   public float getRadius() {
/*  63 */     return this.radius;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static class Sampler
/*     */   {
/*     */     private int edgeAction;
/*     */     
/*     */     private int width;
/*     */     
/*     */     private int height;
/*     */     
/*     */     private int[] inPixels;
/*     */ 
/*     */     
/*     */     public Sampler(BufferedImage image) {
/*  80 */       int width = image.getWidth();
/*  81 */       int height = image.getHeight();
/*  82 */       int type = image.getType();
/*  83 */       this.inPixels = ImageUtils.getRGB(image, 0, 0, width, height, null);
/*     */     }
/*     */     
/*     */     public int sample(float x, float y) {
/*  87 */       int nw, ne, sw, se, srcX = (int)Math.floor(x);
/*  88 */       int srcY = (int)Math.floor(y);
/*  89 */       float xWeight = x - srcX;
/*  90 */       float yWeight = y - srcY;
/*     */ 
/*     */       
/*  93 */       if (srcX >= 0 && srcX < this.width - 1 && srcY >= 0 && srcY < this.height - 1) {
/*     */         
/*  95 */         int i = this.width * srcY + srcX;
/*  96 */         nw = this.inPixels[i];
/*  97 */         ne = this.inPixels[i + 1];
/*  98 */         sw = this.inPixels[i + this.width];
/*  99 */         se = this.inPixels[i + this.width + 1];
/*     */       } else {
/*     */         
/* 102 */         nw = getPixel(this.inPixels, srcX, srcY, this.width, this.height);
/* 103 */         ne = getPixel(this.inPixels, srcX + 1, srcY, this.width, this.height);
/* 104 */         sw = getPixel(this.inPixels, srcX, srcY + 1, this.width, this.height);
/* 105 */         se = getPixel(this.inPixels, srcX + 1, srcY + 1, this.width, this.height);
/*     */       } 
/* 107 */       return ImageMath.bilinearInterpolate(xWeight, yWeight, nw, ne, sw, se);
/*     */     }
/*     */     
/*     */     private final int getPixel(int[] pixels, int x, int y, int width, int height) {
/* 111 */       if (x < 0 || x >= width || y < 0 || y >= height) {
/* 112 */         switch (this.edgeAction)
/*     */         
/*     */         { default:
/* 115 */             return 0;
/*     */           case 2:
/* 117 */             return pixels[ImageMath.mod(y, height) * width + ImageMath.mod(x, width)];
/*     */           case 1:
/* 119 */             break; }  return pixels[ImageMath.clamp(y, 0, height - 1) * width + ImageMath.clamp(x, 0, width - 1)];
/*     */       } 
/*     */       
/* 122 */       return pixels[y * width + x];
/*     */     }
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 127 */     int width = src.getWidth();
/* 128 */     int height = src.getHeight();
/* 129 */     this.width = src.getWidth();
/* 130 */     this.height = src.getHeight();
/* 131 */     int type = src.getType();
/*     */     
/* 133 */     this.originalSpace = new Rectangle(0, 0, width, height);
/* 134 */     this.transformedSpace = new Rectangle(0, 0, width, height);
/* 135 */     transformSpace(this.transformedSpace);
/*     */     
/* 137 */     if (dst == null) {
/* 138 */       ColorModel dstCM = src.getColorModel();
/* 139 */       dst = new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(this.transformedSpace.width, this.transformedSpace.height), dstCM.isAlphaPremultiplied(), null);
/*     */     } 
/* 141 */     WritableRaster dstRaster = dst.getRaster();
/*     */     
/* 143 */     int[] inPixels = getRGB(src, 0, 0, width, height, null);
/*     */     
/* 145 */     if (this.interpolation == 0) {
/* 146 */       return filterPixelsNN(dst, width, height, inPixels, this.transformedSpace);
/*     */     }
/* 148 */     int srcWidth = width;
/* 149 */     int srcHeight = height;
/* 150 */     int srcWidth1 = width - 1;
/* 151 */     int srcHeight1 = height - 1;
/* 152 */     int outWidth = this.transformedSpace.width;
/* 153 */     int outHeight = this.transformedSpace.height;
/*     */     
/* 155 */     int index = 0;
/* 156 */     int[] outPixels = new int[outWidth];
/*     */     
/* 158 */     int outX = this.transformedSpace.x;
/* 159 */     int outY = this.transformedSpace.y;
/* 160 */     float[] out = new float[4];
/*     */     
/* 162 */     for (int y = 0; y < outHeight; y++) {
/* 163 */       for (int x = 0; x < outWidth; x++) {
/* 164 */         int nw, ne, sw, se; transformInverse(outX + x, outY + y, out);
/* 165 */         int srcX = (int)Math.floor(out[0]);
/* 166 */         int srcY = (int)Math.floor(out[1]);
/* 167 */         float xWeight = out[0] - srcX;
/* 168 */         float yWeight = out[1] - srcY;
/*     */ 
/*     */         
/* 171 */         if (srcX >= 0 && srcX < srcWidth1 && srcY >= 0 && srcY < srcHeight1) {
/*     */           
/* 173 */           int i = srcWidth * srcY + srcX;
/* 174 */           nw = inPixels[i];
/* 175 */           ne = inPixels[i + 1];
/* 176 */           sw = inPixels[i + srcWidth];
/* 177 */           se = inPixels[i + srcWidth + 1];
/*     */         } else {
/*     */           
/* 180 */           nw = getPixel(inPixels, srcX, srcY, srcWidth, srcHeight);
/* 181 */           ne = getPixel(inPixels, srcX + 1, srcY, srcWidth, srcHeight);
/* 182 */           sw = getPixel(inPixels, srcX, srcY + 1, srcWidth, srcHeight);
/* 183 */           se = getPixel(inPixels, srcX + 1, srcY + 1, srcWidth, srcHeight);
/*     */         } 
/* 185 */         int rgb = ImageMath.bilinearInterpolate(xWeight, yWeight, nw, ne, sw, se);
/* 186 */         int r = rgb >> 16 & 0xFF;
/* 187 */         int g = rgb >> 8 & 0xFF;
/* 188 */         int b = rgb & 0xFF;
/* 189 */         float shade = out[2];
/* 190 */         r = (int)(r * shade);
/* 191 */         g = (int)(g * shade);
/* 192 */         b = (int)(b * shade);
/* 193 */         rgb = rgb & 0xFF000000 | r << 16 | g << 8 | b;
/* 194 */         if (out[3] != 0.0F) {
/* 195 */           outPixels[x] = PixelUtils.combinePixels(rgb, inPixels[srcWidth * y + x], 1);
/*     */         } else {
/* 197 */           outPixels[x] = rgb;
/*     */         } 
/* 199 */       }  setRGB(dst, 0, y, this.transformedSpace.width, 1, outPixels);
/*     */     } 
/* 201 */     return dst;
/*     */   }
/*     */   
/*     */   private final int getPixel(int[] pixels, int x, int y, int width, int height) {
/* 205 */     if (x < 0 || x >= width || y < 0 || y >= height) {
/* 206 */       switch (this.edgeAction)
/*     */       
/*     */       { default:
/* 209 */           return 0;
/*     */         case 2:
/* 211 */           return pixels[ImageMath.mod(y, height) * width + ImageMath.mod(x, width)];
/*     */         case 1:
/* 213 */           break; }  return pixels[ImageMath.clamp(y, 0, height - 1) * width + ImageMath.clamp(x, 0, width - 1)];
/*     */     } 
/*     */     
/* 216 */     return pixels[y * width + x];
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 235 */     float t = this.transition;
/* 236 */     float px = x, py = y;
/* 237 */     float s = (float)Math.sin(this.angle);
/* 238 */     float c = (float)Math.cos(this.angle);
/* 239 */     float tx = t * this.width;
/* 240 */     tx = t * (float)Math.sqrt((this.width * this.width + this.height * this.height));
/*     */ 
/*     */     
/* 243 */     float xoffset = (c < 0.0F) ? this.width : 0.0F;
/* 244 */     float yoffset = (s < 0.0F) ? this.height : 0.0F;
/*     */ 
/*     */     
/* 247 */     px -= xoffset;
/* 248 */     py -= yoffset;
/*     */     
/* 250 */     float qx = px * c + py * s;
/* 251 */     float qy = -px * s + py * c;
/*     */     
/* 253 */     boolean outside = (qx < tx);
/* 254 */     boolean unfolded = (qx > tx * 2.0F);
/* 255 */     boolean oncurl = (!outside && !unfolded);
/*     */     
/* 257 */     qx = (qx > tx * 2.0F) ? qx : (2.0F * tx - qx);
/*     */ 
/*     */     
/* 260 */     px = qx * c - qy * s;
/* 261 */     py = qx * s + qy * c;
/* 262 */     px += xoffset;
/* 263 */     py += yoffset;
/*     */ 
/*     */     
/* 266 */     boolean offpage = (px < 0.0F || py < 0.0F || px >= this.width || py >= this.height);
/*     */ 
/*     */     
/* 269 */     if (offpage && oncurl) {
/* 270 */       px = x;
/* 271 */       py = y;
/*     */     } 
/*     */ 
/*     */     
/* 275 */     float shade = (!offpage && oncurl) ? (1.9F * (1.0F - (float)Math.cos(Math.exp(((qx - tx) / this.radius))))) : 0.0F;
/* 276 */     out[2] = 1.0F - shade;
/*     */     
/* 278 */     if (outside) {
/* 279 */       out[1] = -1.0F; out[0] = -1.0F;
/*     */     } else {
/* 281 */       out[0] = px;
/* 282 */       out[1] = py;
/*     */     } 
/*     */     
/* 285 */     out[3] = (!offpage && oncurl) ? 1.0F : 0.0F;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 289 */     return "Distort/Curl...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CurlFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */