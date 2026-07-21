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
/*     */ public class FeedbackFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  24 */   private float centreX = 0.5F, centreY = 0.5F;
/*     */   private float distance;
/*     */   private float angle;
/*     */   private float rotation;
/*     */   private float zoom;
/*  29 */   private float startAlpha = 1.0F;
/*  30 */   private float endAlpha = 1.0F;
/*     */   
/*     */   private int iterations;
/*     */   
/*     */   public FeedbackFilter() {}
/*     */   
/*     */   public FeedbackFilter(float distance, float angle, float rotation, float zoom) {
/*  37 */     this.distance = distance;
/*  38 */     this.angle = angle;
/*  39 */     this.rotation = rotation;
/*  40 */     this.zoom = zoom;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  44 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  48 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setDistance(float distance) {
/*  52 */     this.distance = distance;
/*     */   }
/*     */   
/*     */   public float getDistance() {
/*  56 */     return this.distance;
/*     */   }
/*     */   
/*     */   public void setRotation(float rotation) {
/*  60 */     this.rotation = rotation;
/*     */   }
/*     */   
/*     */   public float getRotation() {
/*  64 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public void setZoom(float zoom) {
/*  68 */     this.zoom = zoom;
/*     */   }
/*     */   
/*     */   public float getZoom() {
/*  72 */     return this.zoom;
/*     */   }
/*     */   
/*     */   public void setStartAlpha(float startAlpha) {
/*  76 */     this.startAlpha = startAlpha;
/*     */   }
/*     */   
/*     */   public float getStartAlpha() {
/*  80 */     return this.startAlpha;
/*     */   }
/*     */   
/*     */   public void setEndAlpha(float endAlpha) {
/*  84 */     this.endAlpha = endAlpha;
/*     */   }
/*     */   
/*     */   public float getEndAlpha() {
/*  88 */     return this.endAlpha;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  92 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  96 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/* 100 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/* 104 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/* 108 */     this.centreX = (float)centre.getX();
/* 109 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/* 113 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public void setIterations(int iterations) {
/* 117 */     this.iterations = iterations;
/*     */   }
/*     */   
/*     */   public int getIterations() {
/* 121 */     return this.iterations;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 125 */     if (dst == null)
/* 126 */       dst = createCompatibleDestImage(src, null); 
/* 127 */     float cx = src.getWidth() * this.centreX;
/* 128 */     float cy = src.getHeight() * this.centreY;
/* 129 */     float imageRadius = (float)Math.sqrt((cx * cx + cy * cy));
/* 130 */     float translateX = (float)(this.distance * Math.cos(this.angle));
/* 131 */     float translateY = (float)(this.distance * -Math.sin(this.angle));
/* 132 */     float scale = (float)Math.exp(this.zoom);
/* 133 */     float rotate = this.rotation;
/*     */     
/* 135 */     if (this.iterations == 0) {
/* 136 */       Graphics2D graphics2D = dst.createGraphics();
/* 137 */       graphics2D.drawRenderedImage(src, null);
/* 138 */       graphics2D.dispose();
/* 139 */       return dst;
/*     */     } 
/*     */     
/* 142 */     Graphics2D g = dst.createGraphics();
/* 143 */     g.drawImage(src, null, null);
/* 144 */     for (int i = 0; i < this.iterations; i++) {
/* 145 */       g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
/* 146 */       g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
/* 147 */       g.setComposite(AlphaComposite.getInstance(3, ImageMath.lerp(i / (this.iterations - 1), this.startAlpha, this.endAlpha)));
/*     */       
/* 149 */       g.translate((cx + translateX), (cy + translateY));
/* 150 */       g.scale(scale, scale);
/* 151 */       if (this.rotation != 0.0F)
/* 152 */         g.rotate(rotate); 
/* 153 */       g.translate(-cx, -cy);
/*     */       
/* 155 */       g.drawImage(src, null, null);
/*     */     } 
/* 157 */     g.dispose();
/* 158 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 162 */     return "Effects/Feedback...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\FeedbackFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */