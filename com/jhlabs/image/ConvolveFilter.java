/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.RenderingHints;
/*     */ import java.awt.geom.Point2D;
/*     */ import java.awt.geom.Rectangle2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ColorModel;
/*     */ import java.awt.image.Kernel;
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
/*     */ public class ConvolveFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*     */   static final long serialVersionUID = 2239251672685254626L;
/*  31 */   public static int ZERO_EDGES = 0;
/*  32 */   public static int CLAMP_EDGES = 1;
/*  33 */   public static int WRAP_EDGES = 2;
/*     */   
/*  35 */   protected Kernel kernel = null;
/*     */   protected boolean alpha = true;
/*  37 */   private int edgeAction = CLAMP_EDGES;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConvolveFilter() {
/*  43 */     this(new float[9]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConvolveFilter(float[] matrix) {
/*  51 */     this(new Kernel(3, 3, matrix));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConvolveFilter(int rows, int cols, float[] matrix) {
/*  61 */     this(new Kernel(cols, rows, matrix));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConvolveFilter(Kernel kernel) {
/*  69 */     this.kernel = kernel;
/*     */   }
/*     */   
/*     */   public void setKernel(Kernel kernel) {
/*  73 */     this.kernel = kernel;
/*     */   }
/*     */   
/*     */   public Kernel getKernel() {
/*  77 */     return this.kernel;
/*     */   }
/*     */   
/*     */   public void setEdgeAction(int edgeAction) {
/*  81 */     this.edgeAction = edgeAction;
/*     */   }
/*     */   
/*     */   public int getEdgeAction() {
/*  85 */     return this.edgeAction;
/*     */   }
/*     */   
/*     */   public void setUseAlpha(boolean useAlpha) {
/*  89 */     this.alpha = useAlpha;
/*     */   }
/*     */   
/*     */   public boolean getUseAlpha() {
/*  93 */     return this.alpha;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/*  97 */     int width = src.getWidth();
/*  98 */     int height = src.getHeight();
/*     */     
/* 100 */     if (dst == null) {
/* 101 */       dst = createCompatibleDestImage(src, null);
/*     */     }
/* 103 */     int[] inPixels = new int[width * height];
/* 104 */     int[] outPixels = new int[width * height];
/* 105 */     getRGB(src, 0, 0, width, height, inPixels);
/*     */     
/* 107 */     convolve(this.kernel, inPixels, outPixels, width, height, this.alpha, this.edgeAction);
/*     */     
/* 109 */     setRGB(dst, 0, 0, width, height, outPixels);
/* 110 */     return dst;
/*     */   }
/*     */   
/*     */   public BufferedImage createCompatibleDestImage(BufferedImage src, ColorModel dstCM) {
/* 114 */     if (dstCM == null)
/* 115 */       dstCM = src.getColorModel(); 
/* 116 */     return new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(src.getWidth(), src.getHeight()), dstCM.isAlphaPremultiplied(), null);
/*     */   }
/*     */   
/*     */   public Rectangle2D getBounds2D(BufferedImage src) {
/* 120 */     return new Rectangle(0, 0, src.getWidth(), src.getHeight());
/*     */   }
/*     */   
/*     */   public Point2D getPoint2D(Point2D srcPt, Point2D dstPt) {
/* 124 */     if (dstPt == null)
/* 125 */       dstPt = new Point2D.Double(); 
/* 126 */     dstPt.setLocation(srcPt.getX(), srcPt.getY());
/* 127 */     return dstPt;
/*     */   }
/*     */   
/*     */   public RenderingHints getRenderingHints() {
/* 131 */     return null;
/*     */   }
/*     */   
/*     */   public static void convolve(Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, int edgeAction) {
/* 135 */     convolve(kernel, inPixels, outPixels, width, height, true, edgeAction);
/*     */   }
/*     */   
/*     */   public static void convolve(Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, boolean alpha, int edgeAction) {
/* 139 */     if (kernel.getHeight() == 1) {
/* 140 */       convolveH(kernel, inPixels, outPixels, width, height, alpha, edgeAction);
/* 141 */     } else if (kernel.getWidth() == 1) {
/* 142 */       convolveV(kernel, inPixels, outPixels, width, height, alpha, edgeAction);
/*     */     } else {
/* 144 */       convolveHV(kernel, inPixels, outPixels, width, height, alpha, edgeAction);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void convolveHV(Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, boolean alpha, int edgeAction) {
/* 151 */     int index = 0;
/* 152 */     float[] matrix = kernel.getKernelData(null);
/* 153 */     int rows = kernel.getHeight();
/* 154 */     int cols = kernel.getWidth();
/* 155 */     int rows2 = rows / 2;
/* 156 */     int cols2 = cols / 2;
/*     */     
/* 158 */     for (int y = 0; y < height; y++) {
/* 159 */       for (int x = 0; x < width; x++) {
/* 160 */         float r = 0.0F, g = 0.0F, b = 0.0F, a = 0.0F;
/*     */         
/* 162 */         for (int row = -rows2; row <= rows2; row++) {
/* 163 */           int ioffset, iy = y + row;
/*     */           
/* 165 */           if (0 <= iy && iy < height) {
/* 166 */             ioffset = iy * width;
/* 167 */           } else if (edgeAction == CLAMP_EDGES) {
/* 168 */             ioffset = y * width;
/* 169 */           } else if (edgeAction == WRAP_EDGES) {
/* 170 */             ioffset = (iy + height) % height * width;
/*     */           } else {
/*     */             continue;
/* 173 */           }  int moffset = cols * (row + rows2) + cols2;
/* 174 */           for (int col = -cols2; col <= cols2; col++) {
/* 175 */             float f = matrix[moffset + col];
/*     */             
/* 177 */             if (f != 0.0F) {
/* 178 */               int ix = x + col;
/* 179 */               if (0 > ix || ix >= width)
/* 180 */                 if (edgeAction == CLAMP_EDGES) {
/* 181 */                   ix = x;
/* 182 */                 } else if (edgeAction == WRAP_EDGES) {
/* 183 */                   ix = (x + width) % width;
/*     */                 } else {
/*     */                   continue;
/*     */                 }  
/* 187 */               int rgb = inPixels[ioffset + ix];
/* 188 */               a += f * (rgb >> 24 & 0xFF);
/* 189 */               r += f * (rgb >> 16 & 0xFF);
/* 190 */               g += f * (rgb >> 8 & 0xFF);
/* 191 */               b += f * (rgb & 0xFF);
/*     */             }  continue;
/*     */           }  continue;
/*     */         } 
/* 195 */         int ia = alpha ? PixelUtils.clamp((int)(a + 0.5D)) : 255;
/* 196 */         int ir = PixelUtils.clamp((int)(r + 0.5D));
/* 197 */         int ig = PixelUtils.clamp((int)(g + 0.5D));
/* 198 */         int ib = PixelUtils.clamp((int)(b + 0.5D));
/* 199 */         outPixels[index++] = ia << 24 | ir << 16 | ig << 8 | ib;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void convolveH(Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, boolean alpha, int edgeAction) {
/* 208 */     int index = 0;
/* 209 */     float[] matrix = kernel.getKernelData(null);
/* 210 */     int cols = kernel.getWidth();
/* 211 */     int cols2 = cols / 2;
/*     */     
/* 213 */     for (int y = 0; y < height; y++) {
/* 214 */       int ioffset = y * width;
/* 215 */       for (int x = 0; x < width; x++) {
/* 216 */         float r = 0.0F, g = 0.0F, b = 0.0F, a = 0.0F;
/* 217 */         int moffset = cols2;
/* 218 */         for (int col = -cols2; col <= cols2; col++) {
/* 219 */           float f = matrix[moffset + col];
/*     */           
/* 221 */           if (f != 0.0F) {
/* 222 */             int ix = x + col;
/* 223 */             if (ix < 0) {
/* 224 */               if (edgeAction == CLAMP_EDGES)
/* 225 */               { ix = 0; }
/* 226 */               else if (edgeAction == WRAP_EDGES)
/* 227 */               { ix = (x + width) % width; } 
/* 228 */             } else if (ix >= width) {
/* 229 */               if (edgeAction == CLAMP_EDGES) {
/* 230 */                 ix = width - 1;
/* 231 */               } else if (edgeAction == WRAP_EDGES) {
/* 232 */                 ix = (x + width) % width;
/*     */               } 
/* 234 */             }  int rgb = inPixels[ioffset + ix];
/* 235 */             a += f * (rgb >> 24 & 0xFF);
/* 236 */             r += f * (rgb >> 16 & 0xFF);
/* 237 */             g += f * (rgb >> 8 & 0xFF);
/* 238 */             b += f * (rgb & 0xFF);
/*     */           } 
/*     */         } 
/* 241 */         int ia = alpha ? PixelUtils.clamp((int)(a + 0.5D)) : 255;
/* 242 */         int ir = PixelUtils.clamp((int)(r + 0.5D));
/* 243 */         int ig = PixelUtils.clamp((int)(g + 0.5D));
/* 244 */         int ib = PixelUtils.clamp((int)(b + 0.5D));
/* 245 */         outPixels[index++] = ia << 24 | ir << 16 | ig << 8 | ib;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void convolveV(Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, boolean alpha, int edgeAction) {
/* 254 */     int index = 0;
/* 255 */     float[] matrix = kernel.getKernelData(null);
/* 256 */     int rows = kernel.getHeight();
/* 257 */     int rows2 = rows / 2;
/*     */     
/* 259 */     for (int y = 0; y < height; y++) {
/* 260 */       for (int x = 0; x < width; x++) {
/* 261 */         float r = 0.0F, g = 0.0F, b = 0.0F, a = 0.0F;
/*     */         
/* 263 */         for (int row = -rows2; row <= rows2; row++) {
/* 264 */           int ioffset, iy = y + row;
/*     */           
/* 266 */           if (iy < 0)
/* 267 */           { if (edgeAction == CLAMP_EDGES)
/* 268 */             { ioffset = 0; }
/* 269 */             else if (edgeAction == WRAP_EDGES)
/* 270 */             { ioffset = (y + height) % height * width; }
/*     */             else
/* 272 */             { ioffset = iy * width; }  }
/* 273 */           else if (iy >= height)
/* 274 */           { if (edgeAction == CLAMP_EDGES) {
/* 275 */               ioffset = (height - 1) * width;
/* 276 */             } else if (edgeAction == WRAP_EDGES) {
/* 277 */               ioffset = (y + height) % height * width;
/*     */             } else {
/* 279 */               ioffset = iy * width;
/*     */             }  }
/* 281 */           else { ioffset = iy * width; }
/*     */           
/* 283 */           float f = matrix[row + rows2];
/*     */           
/* 285 */           if (f != 0.0F) {
/* 286 */             int rgb = inPixels[ioffset + x];
/* 287 */             a += f * (rgb >> 24 & 0xFF);
/* 288 */             r += f * (rgb >> 16 & 0xFF);
/* 289 */             g += f * (rgb >> 8 & 0xFF);
/* 290 */             b += f * (rgb & 0xFF);
/*     */           } 
/*     */         } 
/* 293 */         int ia = alpha ? PixelUtils.clamp((int)(a + 0.5D)) : 255;
/* 294 */         int ir = PixelUtils.clamp((int)(r + 0.5D));
/* 295 */         int ig = PixelUtils.clamp((int)(g + 0.5D));
/* 296 */         int ib = PixelUtils.clamp((int)(b + 0.5D));
/* 297 */         outPixels[index++] = ia << 24 | ir << 16 | ig << 8 | ib;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 303 */     return "Blur/Convolve...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ConvolveFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */