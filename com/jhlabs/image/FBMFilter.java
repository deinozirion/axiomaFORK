/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import com.jhlabs.math.CellularFunction2D;
/*     */ import com.jhlabs.math.FBM;
/*     */ import com.jhlabs.math.Function2D;
/*     */ import com.jhlabs.math.Noise;
/*     */ import com.jhlabs.math.RidgedFBM;
/*     */ import com.jhlabs.math.SCNoise;
/*     */ import com.jhlabs.math.VLNoise;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.util.Random;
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
/*     */ public class FBMFilter
/*     */   extends PointFilter
/*     */   implements Cloneable
/*     */ {
/*     */   public static final int NOISE = 0;
/*     */   public static final int RIDGED = 1;
/*     */   public static final int VLNOISE = 2;
/*     */   public static final int SCNOISE = 3;
/*     */   public static final int CELLULAR = 4;
/*  34 */   private float scale = 32.0F;
/*  35 */   private float stretch = 1.0F;
/*  36 */   private float angle = 0.0F;
/*  37 */   private float amount = 1.0F;
/*  38 */   private float H = 1.0F;
/*  39 */   private float octaves = 4.0F;
/*  40 */   private float lacunarity = 2.0F;
/*  41 */   private float gain = 0.5F;
/*  42 */   private float bias = 0.5F;
/*     */   private int operation;
/*  44 */   private float m00 = 1.0F;
/*  45 */   private float m01 = 0.0F;
/*  46 */   private float m10 = 0.0F;
/*  47 */   private float m11 = 1.0F;
/*     */   private float min;
/*     */   private float max;
/*  50 */   private Colormap colormap = new Gradient();
/*     */   private boolean ridged;
/*     */   private FBM fBm;
/*  53 */   protected Random random = new Random();
/*  54 */   private int basisType = 0;
/*     */   private Function2D basis;
/*     */   
/*     */   public FBMFilter() {
/*  58 */     setBasisType(0);
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/*  62 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  66 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setOperation(int operation) {
/*  70 */     this.operation = operation;
/*     */   }
/*     */   
/*     */   public int getOperation() {
/*  74 */     return this.operation;
/*     */   }
/*     */   
/*     */   public void setScale(float scale) {
/*  78 */     this.scale = scale;
/*     */   }
/*     */   
/*     */   public float getScale() {
/*  82 */     return this.scale;
/*     */   }
/*     */   
/*     */   public void setStretch(float stretch) {
/*  86 */     this.stretch = stretch;
/*     */   }
/*     */   
/*     */   public float getStretch() {
/*  90 */     return this.stretch;
/*     */   }
/*     */   
/*     */   public void setAngle(float angle) {
/*  94 */     this.angle = angle;
/*  95 */     float cos = (float)Math.cos(this.angle);
/*  96 */     float sin = (float)Math.sin(this.angle);
/*  97 */     this.m00 = cos;
/*  98 */     this.m01 = sin;
/*  99 */     this.m10 = -sin;
/* 100 */     this.m11 = cos;
/*     */   }
/*     */   
/*     */   public float getAngle() {
/* 104 */     return this.angle;
/*     */   }
/*     */   
/*     */   public void setOctaves(float octaves) {
/* 108 */     this.octaves = octaves;
/*     */   }
/*     */   
/*     */   public float getOctaves() {
/* 112 */     return this.octaves;
/*     */   }
/*     */   
/*     */   public void setH(float H) {
/* 116 */     this.H = H;
/*     */   }
/*     */   
/*     */   public float getH() {
/* 120 */     return this.H;
/*     */   }
/*     */   
/*     */   public void setLacunarity(float lacunarity) {
/* 124 */     this.lacunarity = lacunarity;
/*     */   }
/*     */   
/*     */   public float getLacunarity() {
/* 128 */     return this.lacunarity;
/*     */   }
/*     */   
/*     */   public void setGain(float gain) {
/* 132 */     this.gain = gain;
/*     */   }
/*     */   
/*     */   public float getGain() {
/* 136 */     return this.gain;
/*     */   }
/*     */   
/*     */   public void setBias(float bias) {
/* 140 */     this.bias = bias;
/*     */   }
/*     */   
/*     */   public float getBias() {
/* 144 */     return this.bias;
/*     */   }
/*     */   
/*     */   public void setColormap(Colormap colormap) {
/* 148 */     this.colormap = colormap;
/*     */   }
/*     */   
/*     */   public Colormap getColormap() {
/* 152 */     return this.colormap;
/*     */   }
/*     */   
/*     */   public void setBasisType(int basisType) {
/* 156 */     this.basisType = basisType;
/* 157 */     switch (basisType) {
/*     */       
/*     */       default:
/* 160 */         this.basis = (Function2D)new Noise();
/*     */         return;
/*     */       case 1:
/* 163 */         this.basis = (Function2D)new RidgedFBM();
/*     */         return;
/*     */       case 2:
/* 166 */         this.basis = (Function2D)new VLNoise();
/*     */         return;
/*     */       case 3:
/* 169 */         this.basis = (Function2D)new SCNoise(); return;
/*     */       case 4:
/*     */         break;
/* 172 */     }  this.basis = (Function2D)new CellularFunction2D();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBasisType() {
/* 178 */     return this.basisType;
/*     */   }
/*     */   
/*     */   public void setBasis(Function2D basis) {
/* 182 */     this.basis = basis;
/*     */   }
/*     */   
/*     */   public Function2D getBasis() {
/* 186 */     return this.basis;
/*     */   }
/*     */   
/*     */   protected FBM makeFBM(float H, float lacunarity, float octaves) {
/* 190 */     FBM fbm = new FBM(H, lacunarity, octaves, this.basis);
/* 191 */     float[] minmax = Noise.findRange((Function2D)fbm, null);
/* 192 */     this.min = minmax[0];
/* 193 */     this.max = minmax[1];
/* 194 */     return fbm;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 198 */     this.fBm = makeFBM(this.H, this.lacunarity, this.octaves);
/* 199 */     return super.filter(src, dst);
/*     */   }
/*     */   public int filterRGB(int x, int y, int rgb) {
/*     */     int v;
/* 203 */     float nx = this.m00 * x + this.m01 * y;
/* 204 */     float ny = this.m10 * x + this.m11 * y;
/* 205 */     nx /= this.scale;
/* 206 */     ny /= this.scale * this.stretch;
/* 207 */     float f = this.fBm.evaluate(nx, ny);
/*     */     
/* 209 */     f = (f - this.min) / (this.max - this.min);
/* 210 */     f = ImageMath.gain(f, this.gain);
/* 211 */     f = ImageMath.bias(f, this.bias);
/* 212 */     f *= this.amount;
/* 213 */     int a = rgb & 0xFF000000;
/*     */     
/* 215 */     if (this.colormap != null) {
/* 216 */       v = this.colormap.getColor(f);
/*     */     } else {
/* 218 */       v = PixelUtils.clamp((int)(f * 255.0F));
/* 219 */       int r = v << 16;
/* 220 */       int g = v << 8;
/* 221 */       int b = v;
/* 222 */       v = a | r | g | b;
/*     */     } 
/* 224 */     if (this.operation != 0)
/* 225 */       v = PixelUtils.combinePixels(rgb, v, this.operation); 
/* 226 */     return v;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 230 */     return "Texture/Fractal Brownian Motion...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\FBMFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */