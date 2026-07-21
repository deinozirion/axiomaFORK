/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.Noise;
/*     */ import java.awt.Rectangle;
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
/*     */ public class RippleFilter
/*     */   extends TransformFilter
/*     */ {
/*     */   static final long serialVersionUID = 5101667633854087384L;
/*     */   public static final int SINE = 0;
/*     */   public static final int SAWTOOTH = 1;
/*     */   public static final int TRIANGLE = 2;
/*     */   public static final int NOISE = 3;
/*  45 */   public float xAmplitude = 5.0F;
/*  46 */   public float yAmplitude = 0.0F;
/*  47 */   public float xWavelength = this.yWavelength = 16.0F;
/*     */   
/*     */   public float yWavelength;
/*     */   
/*     */   private int waveType;
/*     */ 
/*     */   
/*     */   public void setXAmplitude(float xAmplitude) {
/*  55 */     this.xAmplitude = xAmplitude;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getXAmplitude() {
/*  63 */     return this.xAmplitude;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setXWavelength(float xWavelength) {
/*  71 */     this.xWavelength = xWavelength;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getXWavelength() {
/*  79 */     return this.xWavelength;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setYAmplitude(float yAmplitude) {
/*  87 */     this.yAmplitude = yAmplitude;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getYAmplitude() {
/*  95 */     return this.yAmplitude;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setYWavelength(float yWavelength) {
/* 103 */     this.yWavelength = yWavelength;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getYWavelength() {
/* 111 */     return this.yWavelength;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWaveType(int waveType) {
/* 116 */     this.waveType = waveType;
/*     */   }
/*     */   
/*     */   public int getWaveType() {
/* 120 */     return this.waveType;
/*     */   }
/*     */   
/*     */   protected void transformSpace(Rectangle r) {
/* 124 */     if (this.edgeAction == 0) {
/* 125 */       r.x -= (int)this.xAmplitude;
/* 126 */       r.width += (int)(2.0F * this.xAmplitude);
/* 127 */       r.y -= (int)this.yAmplitude;
/* 128 */       r.height += (int)(2.0F * this.yAmplitude);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 133 */     float fx, fy, nx = y / this.xWavelength;
/* 134 */     float ny = x / this.yWavelength;
/*     */     
/* 136 */     switch (this.waveType) {
/*     */       
/*     */       default:
/* 139 */         fx = (float)Math.sin(nx);
/* 140 */         fy = (float)Math.sin(ny);
/*     */         break;
/*     */       case 1:
/* 143 */         fx = ImageMath.mod(nx, 1.0F);
/* 144 */         fy = ImageMath.mod(ny, 1.0F);
/*     */         break;
/*     */       case 2:
/* 147 */         fx = ImageMath.triangle(nx);
/* 148 */         fy = ImageMath.triangle(ny);
/*     */         break;
/*     */       case 3:
/* 151 */         fx = Noise.noise1(nx);
/* 152 */         fy = Noise.noise1(ny);
/*     */         break;
/*     */     } 
/* 155 */     out[0] = x + this.xAmplitude * fx;
/* 156 */     out[1] = y + this.yAmplitude * fy;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 160 */     return "Distort/Ripple...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\RippleFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */