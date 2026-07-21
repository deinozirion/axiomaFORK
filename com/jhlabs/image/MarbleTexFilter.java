/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Noise;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MarbleTexFilter
/*     */   extends PointFilter
/*     */   implements Serializable
/*     */ {
/*  25 */   private float scale = 32.0F;
/*  26 */   private float stretch = 1.0F;
/*  27 */   private float angle = 0.0F;
/*  28 */   private float turbulence = 1.0F;
/*  29 */   private float turbulenceFactor = 0.5F;
/*     */   private Colormap colormap;
/*  31 */   private float m00 = 1.0F;
/*  32 */   private float m01 = 0.0F;
/*  33 */   private float m10 = 0.0F;
/*  34 */   private float m11 = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScale(float scale) {
/*  40 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  44 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setStretch(float stretch) {
/*  48 */     this.stretch = stretch;
/*     */   }
/*     */   
/*     */   public float getStretch() {
/*  52 */     return this.stretch;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  56 */     this.angle = angle;
/*  57 */     float cos = (float)Math.cos(angle);
/*  58 */     float sin = (float)Math.sin(angle);
/*  59 */     this.m00 = cos;
/*  60 */     this.m01 = sin;
/*  61 */     this.m10 = -sin;
/*  62 */     this.m11 = cos;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  66 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setTurbulence(float turbulence) {
/*  70 */     this.turbulence = turbulence;
/*     */   }
/*     */   
/*     */   public float getTurbulence() {
/*  74 */     return this.turbulence;
/*     */   }
/*     */   
/*     */   public void setTurbulenceFactor(float turbulenceFactor) {
/*  78 */     this.turbulenceFactor = turbulenceFactor;
/*     */   }
/*     */   
/*     */   public float getTurbulenceFactor() {
/*  82 */     return this.turbulenceFactor;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/*  86 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/*  90 */     return this.colormap;
/*     */   }
/*     */   
/*     */   public int filterRGB(int x, int y, int rgb) {
/*  94 */     float nx = this.m00 * x + this.m01 * y;
/*  95 */     float ny = this.m10 * x + this.m11 * y;
/*  96 */     nx /= this.scale * this.stretch;
/*  97 */     ny /= this.scale;
/*     */     
/*  99 */     int a = rgb & 0xFF000000;
/* 100 */     if (this.colormap != null) {
/*     */ 
/*     */ 
/*     */       
/* 104 */       float f1 = this.turbulenceFactor * Noise.turbulence2(nx, ny, this.turbulence);
/*     */       
/* 106 */       float f = 3.0F * this.turbulenceFactor * f1 + ny;
/* 107 */       f = (float)Math.sin(f * Math.PI);
/* 108 */       float f2 = (float)Math.sin(40.0D * f1);
/* 109 */       f = (float)(f + 0.2D * f2);
/* 110 */       return this.colormap.getColor(f);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     float chaos = this.turbulenceFactor * Noise.turbulence2(nx, ny, this.turbulence);
/* 118 */     float t = (float)Math.sin(Math.sin(8.0D * chaos + (7.0F * nx) + 3.0D * ny));
/*     */     
/* 120 */     float brownLayer = Math.abs(t), greenLayer = brownLayer;
/*     */     
/* 122 */     float perturb = (float)Math.sin(40.0D * chaos);
/* 123 */     perturb = Math.abs(perturb);
/*     */     
/* 125 */     float brownPerturb = 0.6F * perturb + 0.3F;
/* 126 */     float greenPerturb = 0.2F * perturb + 0.8F;
/* 127 */     float grnPerturb = 0.15F * perturb + 0.85F;
/* 128 */     float grn = 0.5F * (float)Math.pow(Math.abs(brownLayer), 0.3D);
/* 129 */     brownLayer = (float)Math.pow(0.5D * (brownLayer + 1.0D), 0.6D) * brownPerturb;
/* 130 */     greenLayer = (float)Math.pow(0.5D * (greenLayer + 1.0D), 0.6D) * greenPerturb;
/*     */     
/* 132 */     float red = (0.5F * brownLayer + 0.35F * greenLayer) * 2.0F * grn;
/* 133 */     float blu = (0.25F * brownLayer + 0.35F * greenLayer) * 2.0F * grn;
/* 134 */     grn *= Math.max(brownLayer, greenLayer) * grnPerturb;
/* 135 */     int r = rgb >> 16 & 0xFF;
/* 136 */     int g = rgb >> 8 & 0xFF;
/* 137 */     int b = rgb & 0xFF;
/* 138 */     r = PixelUtils.clamp((int)(r * red));
/* 139 */     g = PixelUtils.clamp((int)(g * grn));
/* 140 */     b = PixelUtils.clamp((int)(b * blu));
/* 141 */     return rgb & 0xFF000000 | r << 16 | g << 8 | b;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 146 */     return "Texture/Marble Texture...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MarbleTexFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */