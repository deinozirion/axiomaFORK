/*     */ package com.jhlabs.image;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UnsharpFilter
/*     */   extends GaussianFilter
/*     */ {
/*     */   static final long serialVersionUID = 5377089073023183684L;
/*  29 */   private float amount = 0.5F;
/*  30 */   private int threshold = 1;
/*     */   
/*     */   public UnsharpFilter() {
/*  33 */     this.radius = 2.0F;
/*     */   }
/*     */   
/*     */   public void setThreshold(int threshold) {
/*  37 */     this.threshold = threshold;
/*     */   }
/*     */   
/*     */   public int getThreshold() {
/*  41 */     return this.threshold;
/*     */   }
/*     */   
/*     */   public void setAmount(float amount) {
/*  45 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  49 */     return this.amount;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  53 */     int width = src.getWidth();
/*  54 */     int height = src.getHeight();
/*     */     
/*  56 */     if (dst == null) {
/*  57 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/*  59 */     int[] inPixels = new int[width * height];
/*  60 */     int[] outPixels = new int[width * height];
/*  61 */     src.getRGB(0, 0, width, height, inPixels, 0, width);
/*     */     
/*  63 */     if (this.radius > 0.0F) {
/*  64 */       GaussianFilter.convolveAndTranspose(this.kernel, inPixels, outPixels, width, height, this.alpha, ConvolveFilter.CLAMP_EDGES);
/*  65 */       GaussianFilter.convolveAndTranspose(this.kernel, outPixels, inPixels, height, width, this.alpha, ConvolveFilter.CLAMP_EDGES);
/*     */     } 
/*     */     
/*  68 */     src.getRGB(0, 0, width, height, outPixels, 0, width);
/*     */     
/*  70 */     float a = 4.0F * this.amount;
/*     */     
/*  72 */     int index = 0;
/*  73 */     for (int y = 0; y < height; y++) {
/*  74 */       for (int x = 0; x < width; x++) {
/*  75 */         int rgb1 = outPixels[index];
/*  76 */         int r1 = rgb1 >> 16 & 0xFF;
/*  77 */         int g1 = rgb1 >> 8 & 0xFF;
/*  78 */         int b1 = rgb1 & 0xFF;
/*     */         
/*  80 */         int rgb2 = inPixels[index];
/*  81 */         int r2 = rgb2 >> 16 & 0xFF;
/*  82 */         int g2 = rgb2 >> 8 & 0xFF;
/*  83 */         int b2 = rgb2 & 0xFF;
/*     */         
/*  85 */         if (Math.abs(r1 - r2) >= this.threshold)
/*  86 */           r1 = PixelUtils.clamp((int)((a + 1.0F) * (r1 - r2) + r2)); 
/*  87 */         if (Math.abs(g1 - g2) >= this.threshold)
/*  88 */           g1 = PixelUtils.clamp((int)((a + 1.0F) * (g1 - g2) + g2)); 
/*  89 */         if (Math.abs(b1 - b2) >= this.threshold) {
/*  90 */           b1 = PixelUtils.clamp((int)((a + 1.0F) * (b1 - b2) + b2));
/*     */         }
/*  92 */         inPixels[index] = rgb1 & 0xFF000000 | r1 << 16 | g1 << 8 | b1;
/*  93 */         index++;
/*     */       } 
/*     */     } 
/*     */     
/*  97 */     dst.setRGB(0, 0, width, height, inPixels, 0, width);
/*  98 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 102 */     return "Blur/Unsharp Mask...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\UnsharpFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */