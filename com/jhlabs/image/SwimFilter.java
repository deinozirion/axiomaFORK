/*     */ package com.jhlabs.image;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ public class SwimFilter
/*     */   extends TransformFilter
/*     */ {
/*  25 */   private float scale = 32.0F;
/*  26 */   private float stretch = 1.0F;
/*  27 */   private float angle = 0.0F;
/*  28 */   private float amount = 1.0F;
/*  29 */   private float turbulence = 1.0F;
/*  30 */   private float time = 0.0F;
/*  31 */   private float m00 = 1.0F;
/*  32 */   private float m01 = 0.0F;
/*  33 */   private float m10 = 0.0F;
/*  34 */   private float m11 = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAmount(float amount) {
/*  40 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  44 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setScale(float scale) {
/*  48 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  52 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setStretch(float stretch) {
/*  56 */     this.stretch = stretch;
/*     */   }
/*     */   
/*     */   public float getStretch() {
/*  60 */     return this.stretch;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  64 */     this.angle = angle;
/*  65 */     float cos = (float)Math.cos(angle);
/*  66 */     float sin = (float)Math.sin(angle);
/*  67 */     this.m00 = cos;
/*  68 */     this.m01 = sin;
/*  69 */     this.m10 = -sin;
/*  70 */     this.m11 = cos;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/*  74 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setTurbulence(float turbulence) {
/*  78 */     this.turbulence = turbulence;
/*     */   }
/*     */   
/*     */   public float getTurbulence() {
/*  82 */     return this.turbulence;
/*     */   }
/*     */   
/*     */   public void setTime(float time) {
/*  86 */     this.time = time;
/*     */   }
/*     */   
/*     */   public float getTime() {
/*  90 */     return this.time;
/*     */   }
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/*  94 */     float nx = this.m00 * x + this.m01 * y;
/*  95 */     float ny = this.m10 * x + this.m11 * y;
/*  96 */     nx /= this.scale;
/*  97 */     ny /= this.scale * this.stretch;
/*     */     
/*  99 */     if (this.turbulence == 1.0F) {
/* 100 */       out[0] = x + this.amount * Noise.noise3(nx + 0.5F, ny, this.time);
/* 101 */       out[1] = y + this.amount * Noise.noise3(nx, ny + 0.5F, this.time);
/*     */     } else {
/* 103 */       out[0] = x + this.amount * Noise.turbulence3(nx + 0.5F, ny, this.turbulence, this.time);
/* 104 */       out[1] = y + this.amount * Noise.turbulence3(nx, ny + 0.5F, this.turbulence, this.time);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 109 */     return "Distort/Swim...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SwimFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */