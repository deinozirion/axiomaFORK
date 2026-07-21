/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.AlphaComposite;
/*     */ import java.awt.Color;
/*     */ import java.awt.GradientPaint;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.Shape;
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
/*     */ public class MirrorFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  24 */   private float opacity = 1.0F;
/*  25 */   private float centreY = 0.5F;
/*     */   
/*     */   private float distance;
/*     */   
/*     */   private float angle;
/*     */   
/*     */   private float rotation;
/*     */   private float gap;
/*     */   
/*     */   public void setAngle(float angle) {
/*  35 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  39 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setDistance(float distance) {
/*  43 */     this.distance = distance;
/*     */   }
/*     */   
/*     */   public float getDistance() {
/*  47 */     return this.distance;
/*     */   }
/*     */   
/*     */   public void setRotation(float rotation) {
/*  51 */     this.rotation = rotation;
/*     */   }
/*     */   
/*     */   public float getRotation() {
/*  55 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public void setGap(float gap) {
/*  59 */     this.gap = gap;
/*     */   }
/*     */   
/*     */   public float getGap() {
/*  63 */     return this.gap;
/*     */   }
/*     */   
/*     */   public void setOpacity(float opacity) {
/*  67 */     this.opacity = opacity;
/*     */   }
/*     */   
/*     */   public float getOpacity() {
/*  71 */     return this.opacity;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  75 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  79 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  83 */     if (dst == null)
/*  84 */       dst = createCompatibleDestImage(src, null); 
/*  85 */     BufferedImage tsrc = src;
/*     */     
/*  87 */     int width = src.getWidth();
/*  88 */     int height = src.getHeight();
/*  89 */     int h = (int)(this.centreY * height);
/*  90 */     int d = (int)(this.gap * height);
/*     */     
/*  92 */     Graphics2D g = dst.createGraphics();
/*  93 */     Shape clip = g.getClip();
/*  94 */     g.clipRect(0, 0, width, h);
/*  95 */     g.drawRenderedImage(src, null);
/*  96 */     g.setClip(clip);
/*  97 */     g.clipRect(0, h + d, width, height - h - d);
/*  98 */     g.translate(0, 2 * h + d);
/*  99 */     g.scale(1.0D, -1.0D);
/* 100 */     g.drawRenderedImage(src, null);
/* 101 */     g.setPaint(new GradientPaint(0.0F, 0.0F, new Color(1.0F, 0.0F, 0.0F, 0.0F), 0.0F, h, new Color(0.0F, 1.0F, 0.0F, this.opacity)));
/* 102 */     g.setComposite(AlphaComposite.getInstance(6));
/* 103 */     g.fillRect(0, 0, width, h);
/* 104 */     g.setClip(clip);
/* 105 */     g.dispose();
/*     */     
/* 107 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 111 */     return "Effects/Mirror...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MirrorFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */