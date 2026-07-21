/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.AlphaComposite;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.geom.AffineTransform;
/*     */ import java.awt.image.BandCombineOp;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ColorModel;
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
/*     */ public class ShadowFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*     */   static final long serialVersionUID = 6310370419462785691L;
/*  27 */   private float radius = 5.0F;
/*  28 */   private float angle = 4.712389F;
/*  29 */   private float distance = 5.0F;
/*  30 */   private float opacity = 0.5F;
/*     */   private boolean addMargins = false;
/*     */   private boolean shadowOnly = false;
/*  33 */   private int shadowColor = -16777216;
/*     */ 
/*     */   
/*     */   public ShadowFilter() {}
/*     */   
/*     */   public ShadowFilter(float radius, float xOffset, float yOffset, float opacity) {
/*  39 */     this.radius = radius;
/*  40 */     this.angle = (float)Math.atan2(yOffset, xOffset);
/*  41 */     this.distance = (float)Math.sqrt((xOffset * xOffset + yOffset * yOffset));
/*  42 */     this.opacity = opacity;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  46 */     this.angle = angle;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  50 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setDistance(float distance) {
/*  54 */     this.distance = distance;
/*     */   }
/*     */   
/*     */   public float getDistance() {
/*  58 */     return this.distance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRadius(float radius) {
/*  66 */     this.radius = radius;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRadius() {
/*  74 */     return this.radius;
/*     */   }
/*     */   
/*     */   public void setOpacity(float opacity) {
/*  78 */     this.opacity = opacity;
/*     */   }
/*     */   
/*     */   public float getOpacity() {
/*  82 */     return this.opacity;
/*     */   }
/*     */   
/*     */   public void setShadowColor(int shadowColor) {
/*  86 */     this.shadowColor = shadowColor;
/*     */   }
/*     */   
/*     */   public int getShadowColor() {
/*  90 */     return this.shadowColor;
/*     */   }
/*     */   
/*     */   public void setAddMargins(boolean addMargins) {
/*  94 */     this.addMargins = addMargins;
/*     */   }
/*     */   
/*     */   public boolean getAddMargins() {
/*  98 */     return this.addMargins;
/*     */   }
/*     */   
/*     */   public void setShadowOnly(boolean shadowOnly) {
/* 102 */     this.shadowOnly = shadowOnly;
/*     */   }
/*     */   
/*     */   public boolean getShadowOnly() {
/* 106 */     return this.shadowOnly;
/*     */   }
/*     */   
/*     */   protected void transformSpace(Rectangle r) {
/* 110 */     if (this.addMargins) {
/* 111 */       float xOffset = this.distance * (float)Math.cos(this.angle);
/* 112 */       float yOffset = -this.distance * (float)Math.sin(this.angle);
/* 113 */       r.width += (int)(Math.abs(xOffset) + 2.0F * this.radius);
/* 114 */       r.height += (int)(Math.abs(yOffset) + 2.0F * this.radius);
/*     */     } 
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 119 */     int width = src.getWidth();
/* 120 */     int height = src.getHeight();
/*     */     
/* 122 */     if (dst == null) {
/* 123 */       if (this.addMargins) {
/* 124 */         ColorModel cm = src.getColorModel();
/* 125 */         dst = new BufferedImage(cm, cm.createCompatibleWritableRaster(src.getWidth(), src.getHeight()), cm.isAlphaPremultiplied(), null);
/*     */       } else {
/* 127 */         dst = createCompatibleDestImage(src, null);
/*     */       } 
/*     */     }
/* 130 */     float shadowR = (this.shadowColor >> 16 & 0xFF) / 255.0F;
/* 131 */     float shadowG = (this.shadowColor >> 8 & 0xFF) / 255.0F;
/* 132 */     float shadowB = (this.shadowColor & 0xFF) / 255.0F;
/*     */ 
/*     */     
/* 135 */     float[][] extractAlpha = { { 0.0F, 0.0F, 0.0F, shadowR }, { 0.0F, 0.0F, 0.0F, shadowG }, { 0.0F, 0.0F, 0.0F, shadowB }, { 0.0F, 0.0F, 0.0F, this.opacity } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     BufferedImage shadow = new BufferedImage(width, height, 2);
/* 142 */     (new BandCombineOp(extractAlpha, null)).filter(src.getRaster(), shadow.getRaster());
/* 143 */     shadow = (new GaussianFilter(this.radius)).filter(shadow, null);
/*     */     
/* 145 */     float xOffset = this.distance * (float)Math.cos(this.angle);
/* 146 */     float yOffset = -this.distance * (float)Math.sin(this.angle);
/*     */     
/* 148 */     Graphics2D g = dst.createGraphics();
/* 149 */     g.setComposite(AlphaComposite.getInstance(3, this.opacity));
/* 150 */     if (this.addMargins) {
/* 151 */       float radius2 = this.radius / 2.0F;
/* 152 */       float topShadow = Math.max(0.0F, this.radius - yOffset);
/* 153 */       float leftShadow = Math.max(0.0F, this.radius - xOffset);
/* 154 */       g.translate(topShadow, leftShadow);
/*     */     } 
/* 156 */     g.drawRenderedImage(shadow, AffineTransform.getTranslateInstance(xOffset, yOffset));
/* 157 */     if (!this.shadowOnly) {
/* 158 */       g.setComposite(AlphaComposite.SrcOver);
/* 159 */       g.drawRenderedImage(src, null);
/*     */     } 
/* 161 */     g.dispose();
/*     */     
/* 163 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 167 */     return "Stylize/Drop Shadow...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ShadowFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */