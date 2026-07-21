/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.AlphaComposite;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.RenderingHints;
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
/*     */ public class MotionBlurOp
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  24 */   private float centreX = 0.5F, centreY = 0.5F;
/*     */   
/*     */   private float distance;
/*     */   private float angle;
/*     */   private float rotation;
/*     */   private float zoom;
/*     */   
/*     */   public MotionBlurOp() {}
/*     */   
/*     */   public MotionBlurOp(float distance, float angle, float rotation, float zoom) {
/*  34 */     this.distance = distance;
/*  35 */     this.angle = angle;
/*  36 */     this.rotation = rotation;
/*  37 */     this.zoom = zoom;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  41 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  45 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setDistance(float distance) {
/*  49 */     this.distance = distance;
/*     */   }
/*     */   
/*     */   public float getDistance() {
/*  53 */     return this.distance;
/*     */   }
/*     */   
/*     */   public void setRotation(float rotation) {
/*  57 */     this.rotation = rotation;
/*     */   }
/*     */   
/*     */   public float getRotation() {
/*  61 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public void setZoom(float zoom) {
/*  65 */     this.zoom = zoom;
/*     */   }
/*     */   
/*     */   public float getZoom() {
/*  69 */     return this.zoom;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  73 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  77 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  81 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  85 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/*  89 */     this.centreX = (float)centre.getX();
/*  90 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/*  94 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   private int log2(int n) {
/*  98 */     int m = 1;
/*  99 */     int log2n = 0;
/*     */     
/* 101 */     while (m < n) {
/* 102 */       m *= 2;
/* 103 */       log2n++;
/*     */     } 
/* 105 */     return log2n;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 109 */     if (dst == null)
/* 110 */       dst = createCompatibleDestImage(src, null); 
/* 111 */     BufferedImage tsrc = src;
/* 112 */     float cx = src.getWidth() * this.centreX;
/* 113 */     float cy = src.getHeight() * this.centreY;
/* 114 */     float imageRadius = (float)Math.sqrt((cx * cx + cy * cy));
/* 115 */     float translateX = (float)(this.distance * Math.cos(this.angle));
/* 116 */     float translateY = (float)(this.distance * -Math.sin(this.angle));
/* 117 */     float scale = this.zoom;
/* 118 */     float rotate = this.rotation;
/* 119 */     float maxDistance = this.distance + Math.abs(this.rotation * imageRadius) + this.zoom * imageRadius;
/* 120 */     int steps = log2((int)maxDistance);
/*     */     
/* 122 */     translateX /= maxDistance;
/* 123 */     translateY /= maxDistance;
/* 124 */     scale /= maxDistance;
/* 125 */     rotate /= maxDistance;
/*     */     
/* 127 */     if (steps == 0) {
/* 128 */       Graphics2D g = dst.createGraphics();
/* 129 */       g.drawRenderedImage(src, null);
/* 130 */       g.dispose();
/* 131 */       return dst;
/*     */     } 
/*     */     
/* 134 */     BufferedImage tmp = createCompatibleDestImage(src, null);
/* 135 */     for (int i = 0; i < steps; i++) {
/* 136 */       Graphics2D g = tmp.createGraphics();
/* 137 */       g.drawImage(tsrc, null, null);
/* 138 */       g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
/* 139 */       g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
/* 140 */       g.setComposite(AlphaComposite.getInstance(3, 0.5F));
/*     */       
/* 142 */       g.translate((cx + translateX), (cy + translateY));
/* 143 */       g.scale(1.0001D + scale, 1.0001D + scale);
/* 144 */       if (this.rotation != 0.0F)
/* 145 */         g.rotate(rotate); 
/* 146 */       g.translate(-cx, -cy);
/*     */       
/* 148 */       g.drawImage(dst, null, null);
/* 149 */       g.dispose();
/* 150 */       BufferedImage ti = dst;
/* 151 */       dst = tmp;
/* 152 */       tmp = ti;
/* 153 */       tsrc = dst;
/*     */       
/* 155 */       translateX *= 2.0F;
/* 156 */       translateY *= 2.0F;
/* 157 */       scale *= 2.0F;
/* 158 */       rotate *= 2.0F;
/*     */     } 
/* 160 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 164 */     return "Blur/Motion Blur...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MotionBlurOp.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */