/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.Raster;
/*     */ import java.awt.image.WritableRaster;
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
/*     */ public class ApplyMaskFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*     */   private BufferedImage destination;
/*     */   private BufferedImage maskImage;
/*     */   
/*     */   public void setDestination(BufferedImage destination) {
/*  35 */     this.destination = destination;
/*     */   }
/*     */   
/*     */   public BufferedImage getDestination() {
/*  39 */     return this.destination;
/*     */   }
/*     */   
/*     */   public void setMaskImage(BufferedImage maskImage) {
/*  43 */     this.maskImage = maskImage;
/*     */   }
/*     */   
/*     */   public BufferedImage getMaskImage() {
/*  47 */     return this.maskImage;
/*     */   }
/*     */   
/*     */   public static void composeThroughMask(Raster src, WritableRaster dst, Raster sel) {
/*  51 */     int x = src.getMinX();
/*  52 */     int y = src.getMinY();
/*  53 */     int w = src.getWidth();
/*  54 */     int h = src.getHeight();
/*     */     
/*  56 */     int[] srcRGB = null;
/*  57 */     int[] selRGB = null;
/*  58 */     int[] dstRGB = null;
/*     */     
/*  60 */     for (int i = 0; i < h; i++) {
/*  61 */       srcRGB = src.getPixels(x, y, w, 1, srcRGB);
/*  62 */       selRGB = sel.getPixels(x, y, w, 1, selRGB);
/*  63 */       dstRGB = dst.getPixels(x, y, w, 1, dstRGB);
/*     */       
/*  65 */       int k = x;
/*  66 */       for (int j = 0; j < w; j++) {
/*  67 */         int sr = srcRGB[k];
/*  68 */         int dir = dstRGB[k];
/*  69 */         int sg = srcRGB[k + 1];
/*  70 */         int dig = dstRGB[k + 1];
/*  71 */         int sb = srcRGB[k + 2];
/*  72 */         int dib = dstRGB[k + 2];
/*  73 */         int sa = srcRGB[k + 3];
/*  74 */         int dia = dstRGB[k + 3];
/*     */         
/*  76 */         float a = selRGB[k + 3] / 255.0F;
/*  77 */         float ac = 1.0F - a;
/*     */         
/*  79 */         dstRGB[k] = (int)(a * sr + ac * dir);
/*  80 */         dstRGB[k + 1] = (int)(a * sg + ac * dig);
/*  81 */         dstRGB[k + 2] = (int)(a * sb + ac * dib);
/*  82 */         dstRGB[k + 3] = (int)(a * sa + ac * dia);
/*  83 */         k += 4;
/*     */       } 
/*     */       
/*  86 */       dst.setPixels(x, y, w, 1, dstRGB);
/*  87 */       y++;
/*     */     } 
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  92 */     int width = src.getWidth();
/*  93 */     int height = src.getHeight();
/*  94 */     int type = src.getType();
/*  95 */     WritableRaster srcRaster = src.getRaster();
/*     */     
/*  97 */     if (dst == null)
/*  98 */       dst = createCompatibleDestImage(src, null); 
/*  99 */     WritableRaster dstRaster = dst.getRaster();
/*     */     
/* 101 */     if (this.destination != null && this.maskImage != null) {
/* 102 */       composeThroughMask(src.getRaster(), dst.getRaster(), this.maskImage.getRaster());
/*     */     }
/* 104 */     return dst;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 108 */     return "Keying/Key...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ApplyMaskFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */