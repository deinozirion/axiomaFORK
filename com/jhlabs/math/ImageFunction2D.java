/*     */ package com.jhlabs.math;
/*     */ 
/*     */ import com.jhlabs.image.ImageMath;
/*     */ import com.jhlabs.image.PixelUtils;
/*     */ import java.awt.Image;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.PixelGrabber;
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
/*     */ public class ImageFunction2D
/*     */   implements Function2D
/*     */ {
/*     */   public static final int ZERO = 0;
/*     */   public static final int CLAMP = 1;
/*     */   public static final int WRAP = 2;
/*     */   protected int[] pixels;
/*     */   protected int width;
/*     */   protected int height;
/*  32 */   protected int edgeAction = 0;
/*     */   protected boolean alpha = false;
/*     */   
/*     */   public ImageFunction2D(BufferedImage image) {
/*  36 */     this(image, false);
/*     */   }
/*     */   
/*     */   public ImageFunction2D(BufferedImage image, boolean alpha) {
/*  40 */     this(image, 0, alpha);
/*     */   }
/*     */   
/*     */   public ImageFunction2D(BufferedImage image, int edgeAction, boolean alpha) {
/*  44 */     init(getRGB(image, 0, 0, image.getWidth(), image.getHeight(), null), image.getWidth(), image.getHeight(), edgeAction, alpha);
/*     */   }
/*     */   
/*     */   public ImageFunction2D(int[] pixels, int width, int height, int edgeAction, boolean alpha) {
/*  48 */     init(pixels, width, height, edgeAction, alpha);
/*     */   }
/*     */   
/*     */   public ImageFunction2D(Image image) {
/*  52 */     this(image, 0, false);
/*     */   }
/*     */   
/*     */   public ImageFunction2D(Image image, int edgeAction, boolean alpha) {
/*  56 */     PixelGrabber pg = new PixelGrabber(image, 0, 0, -1, -1, null, 0, -1);
/*     */     try {
/*  58 */       pg.grabPixels();
/*  59 */     } catch (InterruptedException e) {
/*  60 */       throw new RuntimeException("interrupted waiting for pixels!");
/*     */     } 
/*  62 */     if ((pg.status() & 0x80) != 0) {
/*  63 */       throw new RuntimeException("image fetch aborted");
/*     */     }
/*  65 */     init((int[])pg.getPixels(), pg.getWidth(), pg.getHeight(), edgeAction, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getRGB(BufferedImage image, int x, int y, int width, int height, int[] pixels) {
/*  73 */     int type = image.getType();
/*  74 */     if (type == 2 || type == 1)
/*  75 */       return (int[])image.getRaster().getDataElements(x, y, width, height, pixels); 
/*  76 */     return image.getRGB(x, y, width, height, pixels, 0, width);
/*     */   }
/*     */   
/*     */   public void init(int[] pixels, int width, int height, int edgeAction, boolean alpha) {
/*  80 */     this.pixels = pixels;
/*  81 */     this.width = width;
/*  82 */     this.height = height;
/*  83 */     this.edgeAction = edgeAction;
/*  84 */     this.alpha = alpha;
/*     */   }
/*     */   
/*     */   public float evaluate(float x, float y) {
/*  88 */     int ix = (int)x;
/*  89 */     int iy = (int)y;
/*  90 */     if (this.edgeAction == 2) {
/*  91 */       ix = ImageMath.mod(ix, this.width);
/*  92 */       iy = ImageMath.mod(iy, this.height);
/*  93 */     } else if (ix < 0 || iy < 0 || ix >= this.width || iy >= this.height) {
/*  94 */       if (this.edgeAction == 0)
/*  95 */         return 0.0F; 
/*  96 */       if (ix < 0) {
/*  97 */         ix = 0;
/*  98 */       } else if (ix >= this.width) {
/*  99 */         ix = this.width - 1;
/* 100 */       }  if (iy < 0) {
/* 101 */         iy = 0;
/* 102 */       } else if (iy >= this.height) {
/* 103 */         iy = this.height - 1;
/*     */       } 
/* 105 */     }  return this.alpha ? ((this.pixels[iy * this.width + ix] >> 24 & 0xFF) / 255.0F) : (PixelUtils.brightness(this.pixels[iy * this.width + ix]) / 255.0F);
/*     */   }
/*     */   
/*     */   public void setEdgeAction(int edgeAction) {
/* 109 */     this.edgeAction = edgeAction;
/*     */   }
/*     */   
/*     */   public int getEdgeAction() {
/* 113 */     return this.edgeAction;
/*     */   }
/*     */   
/*     */   public int getWidth() {
/* 117 */     return this.width;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 121 */     return this.height;
/*     */   }
/*     */   
/*     */   public int[] getPixels() {
/* 125 */     return this.pixels;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\ImageFunction2D.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */