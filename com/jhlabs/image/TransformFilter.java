/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ColorModel;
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
/*     */ public abstract class TransformFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*     */   public static final int ZERO = 0;
/*     */   public static final int CLAMP = 1;
/*     */   public static final int WRAP = 2;
/*     */   public static final int NEAREST_NEIGHBOUR = 0;
/*     */   public static final int BILINEAR = 1;
/*  35 */   protected int edgeAction = 0;
/*  36 */   protected int interpolation = 1;
/*     */   
/*     */   protected Rectangle transformedSpace;
/*     */   protected Rectangle originalSpace;
/*     */   
/*     */   public void setEdgeAction(int edgeAction) {
/*  42 */     this.edgeAction = edgeAction;
/*     */   }
/*     */   
/*     */   public int getEdgeAction() {
/*  46 */     return this.edgeAction;
/*     */   }
/*     */   
/*     */   public void setInterpolation(int interpolation) {
/*  50 */     this.interpolation = interpolation;
/*     */   }
/*     */   
/*     */   public int getInterpolation() {
/*  54 */     return this.interpolation;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract void transformInverse(int paramInt1, int paramInt2, float[] paramArrayOffloat);
/*     */   
/*     */   protected void transformSpace(Rectangle rect) {}
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  63 */     int width = src.getWidth();
/*  64 */     int height = src.getHeight();
/*  65 */     int type = src.getType();
/*  66 */     WritableRaster srcRaster = src.getRaster();
/*     */     
/*  68 */     this.originalSpace = new Rectangle(0, 0, width, height);
/*  69 */     this.transformedSpace = new Rectangle(0, 0, width, height);
/*  70 */     transformSpace(this.transformedSpace);
/*     */     
/*  72 */     if (dst == null) {
/*  73 */       ColorModel dstCM = src.getColorModel();
/*  74 */       dst = new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(this.transformedSpace.width, this.transformedSpace.height), dstCM.isAlphaPremultiplied(), null);
/*     */     } 
/*  76 */     WritableRaster dstRaster = dst.getRaster();
/*     */     
/*  78 */     int[] inPixels = getRGB(src, 0, 0, width, height, null);
/*     */     
/*  80 */     if (this.interpolation == 0) {
/*  81 */       return filterPixelsNN(dst, width, height, inPixels, this.transformedSpace);
/*     */     }
/*  83 */     int srcWidth = width;
/*  84 */     int srcHeight = height;
/*  85 */     int srcWidth1 = width - 1;
/*  86 */     int srcHeight1 = height - 1;
/*  87 */     int outWidth = this.transformedSpace.width;
/*  88 */     int outHeight = this.transformedSpace.height;
/*     */     
/*  90 */     int index = 0;
/*  91 */     int[] outPixels = new int[outWidth];
/*     */     
/*  93 */     int outX = this.transformedSpace.x;
/*  94 */     int outY = this.transformedSpace.y;
/*  95 */     float[] out = new float[2];
/*     */     
/*  97 */     for (int y = 0; y < outHeight; y++) {
/*  98 */       for (int x = 0; x < outWidth; x++) {
/*  99 */         int nw, ne, sw, se; transformInverse(outX + x, outY + y, out);
/* 100 */         int srcX = (int)Math.floor(out[0]);
/* 101 */         int srcY = (int)Math.floor(out[1]);
/* 102 */         float xWeight = out[0] - srcX;
/* 103 */         float yWeight = out[1] - srcY;
/*     */ 
/*     */         
/* 106 */         if (srcX >= 0 && srcX < srcWidth1 && srcY >= 0 && srcY < srcHeight1) {
/*     */           
/* 108 */           int i = srcWidth * srcY + srcX;
/* 109 */           nw = inPixels[i];
/* 110 */           ne = inPixels[i + 1];
/* 111 */           sw = inPixels[i + srcWidth];
/* 112 */           se = inPixels[i + srcWidth + 1];
/*     */         } else {
/*     */           
/* 115 */           nw = getPixel(inPixels, srcX, srcY, srcWidth, srcHeight);
/* 116 */           ne = getPixel(inPixels, srcX + 1, srcY, srcWidth, srcHeight);
/* 117 */           sw = getPixel(inPixels, srcX, srcY + 1, srcWidth, srcHeight);
/* 118 */           se = getPixel(inPixels, srcX + 1, srcY + 1, srcWidth, srcHeight);
/*     */         } 
/* 120 */         outPixels[x] = ImageMath.bilinearInterpolate(xWeight, yWeight, nw, ne, sw, se);
/*     */       } 
/* 122 */       setRGB(dst, 0, y, this.transformedSpace.width, 1, outPixels);
/*     */     } 
/* 124 */     return dst;
/*     */   }
/*     */   
/*     */   private final int getPixel(int[] pixels, int x, int y, int width, int height) {
/* 128 */     if (x < 0 || x >= width || y < 0 || y >= height) {
/* 129 */       switch (this.edgeAction)
/*     */       
/*     */       { default:
/* 132 */           return 0;
/*     */         case 2:
/* 134 */           return pixels[ImageMath.mod(y, height) * width + ImageMath.mod(x, width)];
/*     */         case 1:
/* 136 */           break; }  return pixels[ImageMath.clamp(y, 0, height - 1) * width + ImageMath.clamp(x, 0, width - 1)];
/*     */     } 
/*     */     
/* 139 */     return pixels[y * width + x];
/*     */   }
/*     */   
/*     */   protected BufferedImage filterPixelsNN(BufferedImage dst, int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 143 */     int srcWidth = width;
/* 144 */     int srcHeight = height;
/* 145 */     int outWidth = transformedSpace.width;
/* 146 */     int outHeight = transformedSpace.height;
/*     */     
/* 148 */     int[] outPixels = new int[outWidth];
/*     */     
/* 150 */     int outX = transformedSpace.x;
/* 151 */     int outY = transformedSpace.y;
/* 152 */     int[] rgb = new int[4];
/* 153 */     float[] out = new float[2];
/*     */     
/* 155 */     for (int y = 0; y < outHeight; y++) {
/* 156 */       for (int x = 0; x < outWidth; x++) {
/* 157 */         transformInverse(outX + x, outY + y, out);
/* 158 */         int srcX = (int)out[0];
/* 159 */         int srcY = (int)out[1];
/*     */         
/* 161 */         if (out[0] < 0.0F || srcX >= srcWidth || out[1] < 0.0F || srcY >= srcHeight) {
/*     */           int p;
/* 163 */           switch (this.edgeAction) {
/*     */             
/*     */             default:
/* 166 */               p = 0;
/*     */               break;
/*     */             case 2:
/* 169 */               p = inPixels[ImageMath.mod(srcY, srcHeight) * srcWidth + ImageMath.mod(srcX, srcWidth)];
/*     */               break;
/*     */             case 1:
/* 172 */               p = inPixels[ImageMath.clamp(srcY, 0, srcHeight - 1) * srcWidth + ImageMath.clamp(srcX, 0, srcWidth - 1)];
/*     */               break;
/*     */           } 
/* 175 */           outPixels[x] = p;
/*     */         } else {
/* 177 */           int i = srcWidth * srcY + srcX;
/* 178 */           rgb[0] = inPixels[i];
/* 179 */           outPixels[x] = inPixels[i];
/*     */         } 
/*     */       } 
/* 182 */       setRGB(dst, 0, y, transformedSpace.width, 1, outPixels);
/*     */     } 
/* 184 */     return dst;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\TransformFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */