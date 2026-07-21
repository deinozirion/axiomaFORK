/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Function2D;
/*     */ import com.jhlabs.math.Noise;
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
/*     */ public class WoodFilter
/*     */   extends PointFilter
/*     */ {
/*  24 */   private float scale = 200.0F;
/*  25 */   private float stretch = 10.0F;
/*  26 */   private float angle = 1.5707964F;
/*  27 */   public float rings = 0.5F;
/*  28 */   public float turbulence = 0.0F;
/*  29 */   public float fibres = 0.5F;
/*  30 */   public float gain = 0.8F;
/*  31 */   private float m00 = 1.0F;
/*  32 */   private float m01 = 0.0F;
/*  33 */   private float m10 = 0.0F;
/*  34 */   private float m11 = 1.0F;
/*  35 */   private Colormap colormap = new LinearColormap(-1719148, -6784175);
/*  36 */   private Function2D function = (Function2D)new Noise();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRings(float rings) {
/*  42 */     this.rings = rings;
/*     */   }
/*     */   
/*     */   public float getRings() {
/*  46 */     return this.rings;
/*     */   }
/*     */   
/*     */   public void setFunction(Function2D function) {
/*  50 */     this.function = function;
/*     */   }
/*     */   
/*     */   public Function2D getFunction() {
/*  54 */     return this.function;
/*     */   }
/*     */   
/*     */   public void setScale(float scale) {
/*  58 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  62 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setStretch(float stretch) {
/*  66 */     this.stretch = stretch;
/*     */   }
/*     */   
/*     */   public float getStretch() {
/*  70 */     return this.stretch;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  74 */     this.angle = angle;
/*  75 */     float cos = (float)Math.cos(angle);
/*  76 */     float sin = (float)Math.sin(angle);
/*  77 */     this.m00 = cos;
/*  78 */     this.m01 = sin;
/*  79 */     this.m10 = -sin;
/*  80 */     this.m11 = cos;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  84 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setTurbulence(float turbulence) {
/*  88 */     this.turbulence = turbulence;
/*     */   }
/*     */   
/*     */   public float getTurbulence() {
/*  92 */     return this.turbulence;
/*     */   }
/*     */   
/*     */   public void setFibres(float fibres) {
/*  96 */     this.fibres = fibres;
/*     */   }
/*     */   
/*     */   public float getFibres() {
/* 100 */     return this.fibres;
/*     */   }
/*     */   
/*     */   public void setgain(float gain) {
/* 104 */     this.gain = gain;
/*     */   }
/*     */   
/*     */   public float getGain() {
/* 108 */     return this.gain;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/* 112 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/* 116 */     return this.colormap;
/*     */   }
/*     */   public int filterRGB(int x, int y, int rgb) {
/*     */     int v;
/* 120 */     float nx = this.m00 * x + this.m01 * y;
/* 121 */     float ny = this.m10 * x + this.m11 * y;
/* 122 */     nx /= this.scale;
/* 123 */     ny /= this.scale * this.stretch;
/* 124 */     float f = Noise.noise2(nx, ny);
/* 125 */     f += 0.1F * this.turbulence * Noise.noise2(nx * 0.05F, ny * 20.0F);
/* 126 */     f = f * 0.5F + 0.5F;
/*     */     
/* 128 */     f *= this.rings * 50.0F;
/* 129 */     f -= (int)f;
/* 130 */     f *= 1.0F - ImageMath.smoothStep(this.gain, 1.0F, f);
/*     */     
/* 132 */     f += this.fibres * Noise.noise2(nx * this.scale, ny * 50.0F);
/*     */     
/* 134 */     int a = rgb & 0xFF000000;
/*     */     
/* 136 */     if (this.colormap != null) {
/* 137 */       v = this.colormap.getColor(f);
/*     */     } else {
/* 139 */       v = PixelUtils.clamp((int)(f * 255.0F));
/* 140 */       int r = v << 16;
/* 141 */       int g = v << 8;
/* 142 */       int b = v;
/* 143 */       v = a | r | g | b;
/*     */     } 
/*     */     
/* 146 */     return v;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 150 */     return "Texture/Wood...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\WoodFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */