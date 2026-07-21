/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.geom.AffineTransform;
/*     */ import java.awt.geom.Point2D;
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
/*     */ public class MotionBlurFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*     */   public static final int LINEAR = 0;
/*     */   public static final int RADIAL = 1;
/*     */   public static final int ZOOM = 2;
/*  31 */   private float angle = 0.0F;
/*  32 */   private float falloff = 1.0F;
/*  33 */   private float distance = 1.0F;
/*  34 */   private float zoom = 0.0F;
/*  35 */   private float rotation = 0.0F;
/*     */ 
/*     */   
/*     */   private boolean wrapEdges = false;
/*     */ 
/*     */   
/*     */   public void setAngle(float angle) {
/*  42 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  46 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setDistance(float distance) {
/*  50 */     this.distance = distance;
/*     */   }
/*     */   
/*     */   public float getDistance() {
/*  54 */     return this.distance;
/*     */   }
/*     */   
/*     */   public void setRotation(float rotation) {
/*  58 */     this.rotation = rotation;
/*     */   }
/*     */   
/*     */   public float getRotation() {
/*  62 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public void setZoom(float zoom) {
/*  66 */     this.zoom = zoom;
/*     */   }
/*     */   
/*     */   public float getZoom() {
/*  70 */     return this.zoom;
/*     */   }
/*     */   
/*     */   public void setWrapEdges(boolean wrapEdges) {
/*  74 */     this.wrapEdges = wrapEdges;
/*     */   }
/*     */   
/*     */   public boolean getWrapEdges() {
/*  78 */     return this.wrapEdges;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  82 */     int width = src.getWidth();
/*  83 */     int height = src.getHeight();
/*     */     
/*  85 */     if (dst == null) {
/*  86 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/*  88 */     int[] inPixels = new int[width * height];
/*  89 */     int[] outPixels = new int[width * height];
/*  90 */     getRGB(src, 0, 0, width, height, inPixels);
/*     */     
/*  92 */     float sinAngle = (float)Math.sin(this.angle);
/*  93 */     float cosAngle = (float)Math.cos(this.angle);
/*     */ 
/*     */     
/*  96 */     int cx = width / 2;
/*  97 */     int cy = height / 2;
/*  98 */     int index = 0;
/*     */     
/* 100 */     float imageRadius = (float)Math.sqrt((cx * cx + cy * cy));
/* 101 */     float translateX = (float)(this.distance * Math.cos(this.angle));
/* 102 */     float translateY = (float)(this.distance * -Math.sin(this.angle));
/* 103 */     float maxDistance = this.distance + Math.abs(this.rotation * imageRadius) + this.zoom * imageRadius;
/* 104 */     int repetitions = (int)maxDistance;
/* 105 */     AffineTransform t = new AffineTransform();
/* 106 */     Point2D.Float p = new Point2D.Float();
/*     */     
/* 108 */     for (int y = 0; y < height; y++) {
/* 109 */       for (int x = 0; x < width; x++) {
/* 110 */         int a = 0, r = 0, g = 0, b = 0;
/* 111 */         int count = 0;
/* 112 */         for (int i = 0; i < repetitions; i++) {
/* 113 */           int newX = x, newY = y;
/* 114 */           float f = i / repetitions;
/*     */           
/* 116 */           p.x = x;
/* 117 */           p.y = y;
/* 118 */           t.setToIdentity();
/* 119 */           t.translate((cx + f * translateX), (cy + f * translateY));
/* 120 */           float s = 1.0F - this.zoom * f;
/* 121 */           t.scale(s, s);
/* 122 */           if (this.rotation != 0.0F)
/* 123 */             t.rotate((-this.rotation * f)); 
/* 124 */           t.translate(-cx, -cy);
/* 125 */           t.transform(p, p);
/* 126 */           newX = (int)p.x;
/* 127 */           newY = (int)p.y;
/*     */           
/* 129 */           if (newX < 0 || newX >= width)
/* 130 */             if (this.wrapEdges) {
/* 131 */               newX = ImageMath.mod(newX, width);
/*     */             } else {
/*     */               break;
/*     */             }  
/* 135 */           if (newY < 0 || newY >= height) {
/* 136 */             if (this.wrapEdges) {
/* 137 */               newY = ImageMath.mod(newY, height);
/*     */             } else {
/*     */               break;
/*     */             } 
/*     */           }
/* 142 */           count++;
/* 143 */           int rgb = inPixels[newY * width + newX];
/* 144 */           a += rgb >> 24 & 0xFF;
/* 145 */           r += rgb >> 16 & 0xFF;
/* 146 */           g += rgb >> 8 & 0xFF;
/* 147 */           b += rgb & 0xFF;
/*     */         } 
/* 149 */         if (count == 0) {
/* 150 */           outPixels[index] = inPixels[index];
/*     */         } else {
/* 152 */           a = PixelUtils.clamp(a / count);
/* 153 */           r = PixelUtils.clamp(r / count);
/* 154 */           g = PixelUtils.clamp(g / count);
/* 155 */           b = PixelUtils.clamp(b / count);
/* 156 */           outPixels[index] = a << 24 | r << 16 | g << 8 | b;
/*     */         } 
/* 158 */         index++;
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     setRGB(dst, 0, 0, width, height, outPixels);
/* 163 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 167 */     return "Blur/Motion Blur...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MotionBlurFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */