/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Function2D;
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
/*     */ public class TextureFilter
/*     */   extends PointFilter
/*     */   implements Serializable
/*     */ {
/*     */   static final long serialVersionUID = -7538331862272404352L;
/*  26 */   private float scale = 32.0F;
/*  27 */   private float stretch = 1.0F;
/*  28 */   private float angle = 0.0F;
/*  29 */   public float amount = 1.0F;
/*  30 */   public float turbulence = 1.0F;
/*  31 */   public float gain = 0.5F;
/*  32 */   public float bias = 0.5F;
/*     */   public int operation;
/*  34 */   private float m00 = 1.0F;
/*  35 */   private float m01 = 0.0F;
/*  36 */   private float m10 = 0.0F;
/*  37 */   private float m11 = 1.0F;
/*  38 */   private Colormap colormap = new Gradient();
/*  39 */   private Function2D function = (Function2D)new Noise();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAmount(float amount) {
/*  45 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  49 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setFunction(Function2D function) {
/*  53 */     this.function = function;
/*     */   }
/*     */   
/*     */   public Function2D getFunction() {
/*  57 */     return this.function;
/*     */   }
/*     */   
/*     */   public void setOperation(int operation) {
/*  61 */     this.operation = operation;
/*     */   }
/*     */   
/*     */   public int getOperation() {
/*  65 */     return this.operation;
/*     */   }
/*     */   
/*     */   public void setScale(float scale) {
/*  69 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  73 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setStretch(float stretch) {
/*  77 */     this.stretch = stretch;
/*     */   }
/*     */   
/*     */   public float getStretch() {
/*  81 */     return this.stretch;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  85 */     this.angle = angle;
/*  86 */     float cos = (float)Math.cos(angle);
/*  87 */     float sin = (float)Math.sin(angle);
/*  88 */     this.m00 = cos;
/*  89 */     this.m01 = sin;
/*  90 */     this.m10 = -sin;
/*  91 */     this.m11 = cos;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  95 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setTurbulence(float turbulence) {
/*  99 */     this.turbulence = turbulence;
/*     */   }
/*     */   
/*     */   public float getTurbulence() {
/* 103 */     return this.turbulence;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/* 107 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/* 111 */     return this.colormap;
/*     */   }
/*     */   public int filterRGB(int x, int y, int rgb) {
/*     */     int v;
/* 115 */     float nx = this.m00 * x + this.m01 * y;
/* 116 */     float ny = this.m10 * x + this.m11 * y;
/* 117 */     nx /= this.scale;
/* 118 */     ny /= this.scale * this.stretch;
/* 119 */     float f = (this.turbulence == 1.0D) ? Noise.noise2(nx, ny) : Noise.turbulence2(nx, ny, this.turbulence);
/* 120 */     f = f * 0.5F + 0.5F;
/* 121 */     f = ImageMath.gain(f, this.gain);
/* 122 */     f = ImageMath.bias(f, this.bias);
/* 123 */     f *= this.amount;
/* 124 */     int a = rgb & 0xFF000000;
/*     */     
/* 126 */     if (this.colormap != null) {
/* 127 */       v = this.colormap.getColor(f);
/*     */     } else {
/* 129 */       v = PixelUtils.clamp((int)(f * 255.0F));
/* 130 */       int r = v << 16;
/* 131 */       int g = v << 8;
/* 132 */       int b = v;
/* 133 */       v = a | r | g | b;
/*     */     } 
/* 135 */     if (this.operation != 0)
/* 136 */       v = PixelUtils.combinePixels(rgb, v, this.operation); 
/* 137 */     return v;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 141 */     return "Texture/Noise...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\TextureFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */