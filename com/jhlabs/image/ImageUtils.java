/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Color;
/*     */ import java.awt.Component;
/*     */ import java.awt.Graphics;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.Image;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.Shape;
/*     */ import java.awt.geom.AffineTransform;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ImageProducer;
/*     */ import java.awt.image.PixelGrabber;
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
/*     */ public abstract class ImageUtils
/*     */ {
/*     */   public static final int SELECTED = -16777216;
/*     */   public static final int UNSELECTED = 0;
/*  30 */   public static BufferedImage backgroundImage = null;
/*     */   
/*     */   public static BufferedImage createImage(ImageProducer producer) {
/*  33 */     PixelGrabber pg = new PixelGrabber(producer, 0, 0, -1, -1, null, 0, 0);
/*     */     try {
/*  35 */       pg.grabPixels();
/*  36 */     } catch (InterruptedException e) {
/*  37 */       throw new RuntimeException("Image fetch interrupted");
/*     */     } 
/*  39 */     if ((pg.status() & 0x80) != 0)
/*  40 */       throw new RuntimeException("Image fetch aborted"); 
/*  41 */     if ((pg.status() & 0x40) != 0)
/*  42 */       throw new RuntimeException("Image fetch error"); 
/*  43 */     BufferedImage p = new BufferedImage(pg.getWidth(), pg.getHeight(), 2);
/*  44 */     p.setRGB(0, 0, pg.getWidth(), pg.getHeight(), (int[])pg.getPixels(), 0, pg.getWidth());
/*  45 */     return p;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BufferedImage convertImageToARGB(Image image) {
/*  52 */     if (image instanceof BufferedImage && ((BufferedImage)image).getType() == 2)
/*  53 */       return (BufferedImage)image; 
/*  54 */     BufferedImage p = new BufferedImage(image.getWidth(null), image.getHeight(null), 2);
/*  55 */     Graphics2D g = p.createGraphics();
/*  56 */     g.drawImage(image, 0, 0, null);
/*  57 */     g.dispose();
/*  58 */     return p;
/*     */   }
/*     */ 
/*     */   
/*     */   public static BufferedImage getSubimage(BufferedImage image, int x, int y, int w, int h) {
/*  63 */     BufferedImage newImage = new BufferedImage(w, h, 2);
/*  64 */     Graphics2D g = newImage.createGraphics();
/*  65 */     g.drawRenderedImage(image, AffineTransform.getTranslateInstance(-x, -y));
/*  66 */     g.dispose();
/*  67 */     return newImage;
/*     */   }
/*     */   
/*     */   public static BufferedImage cloneImage(BufferedImage image) {
/*  71 */     BufferedImage newImage = new BufferedImage(image.getWidth(), image.getHeight(), 2);
/*  72 */     Graphics2D g = newImage.createGraphics();
/*  73 */     g.drawRenderedImage(image, null);
/*  74 */     g.dispose();
/*  75 */     return newImage;
/*     */   }
/*     */   
/*     */   public static void paintCheckedBackground(Component c, Graphics g, int x, int y, int width, int height) {
/*  79 */     if (backgroundImage == null) {
/*  80 */       backgroundImage = new BufferedImage(64, 64, 2);
/*  81 */       Graphics bg = backgroundImage.createGraphics();
/*  82 */       for (int by = 0; by < 64; by += 8) {
/*  83 */         for (int bx = 0; bx < 64; bx += 8) {
/*  84 */           bg.setColor((((bx ^ by) & 0x8) != 0) ? Color.lightGray : Color.white);
/*  85 */           bg.fillRect(bx, by, 8, 8);
/*     */         } 
/*     */       } 
/*  88 */       bg.dispose();
/*     */     } 
/*     */     
/*  91 */     if (backgroundImage != null) {
/*  92 */       Shape saveClip = g.getClip();
/*  93 */       Rectangle r = g.getClipBounds();
/*  94 */       if (r == null)
/*  95 */         r = new Rectangle(c.getSize()); 
/*  96 */       r = r.intersection(new Rectangle(x, y, width, height));
/*  97 */       g.setClip(r);
/*  98 */       int w = backgroundImage.getWidth();
/*  99 */       int h = backgroundImage.getHeight();
/* 100 */       if (w != -1 && h != -1) {
/* 101 */         int x1 = r.x / w * w;
/* 102 */         int y1 = r.y / h * h;
/* 103 */         int x2 = (r.x + r.width + w - 1) / w * w;
/* 104 */         int y2 = (r.y + r.height + h - 1) / h * h;
/* 105 */         for (y = y1; y < y2; y += h) {
/* 106 */           for (x = x1; x < x2; x += w)
/* 107 */             g.drawImage(backgroundImage, x, y, c); 
/*     */         } 
/* 109 */       }  g.setClip(saveClip);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Rectangle getSelectedBounds(BufferedImage p) {
/* 114 */     int width = p.getWidth();
/* 115 */     int height = p.getHeight();
/* 116 */     int maxX = 0, maxY = 0, minX = width, minY = height;
/* 117 */     boolean anySelected = false;
/*     */     
/* 119 */     int[] pixels = null;
/*     */     int y1;
/* 121 */     for (y1 = height - 1; y1 >= 0; y1--) {
/* 122 */       pixels = getRGB(p, 0, y1, width, 1, pixels); int x;
/* 123 */       for (x = 0; x < minX; x++) {
/* 124 */         if ((pixels[x] & 0xFF000000) != 0) {
/* 125 */           minX = x;
/* 126 */           maxY = y1;
/* 127 */           anySelected = true;
/*     */           break;
/*     */         } 
/*     */       } 
/* 131 */       for (x = width - 1; x >= maxX; x--) {
/* 132 */         if ((pixels[x] & 0xFF000000) != 0) {
/* 133 */           maxX = x;
/* 134 */           maxY = y1;
/* 135 */           anySelected = true;
/*     */           break;
/*     */         } 
/*     */       } 
/* 139 */       if (anySelected)
/*     */         break; 
/*     */     } 
/* 142 */     pixels = null;
/* 143 */     for (int y = 0; y < y1; y++) {
/* 144 */       pixels = getRGB(p, 0, y, width, 1, pixels); int x;
/* 145 */       for (x = 0; x < minX; x++) {
/* 146 */         if ((pixels[x] & 0xFF000000) != 0) {
/* 147 */           minX = x;
/* 148 */           if (y < minY)
/* 149 */             minY = y; 
/* 150 */           anySelected = true;
/*     */           break;
/*     */         } 
/*     */       } 
/* 154 */       for (x = width - 1; x >= maxX; x--) {
/* 155 */         if ((pixels[x] & 0xFF000000) != 0) {
/* 156 */           maxX = x;
/* 157 */           if (y < minY)
/* 158 */             minY = y; 
/* 159 */           anySelected = true;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 164 */     if (anySelected)
/* 165 */       return new Rectangle(minX, minY, maxX - minX + 1, maxY - minY + 1); 
/* 166 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void composeThroughMask(Raster src, WritableRaster dst, Raster sel) {
/* 174 */     int x = src.getMinX();
/* 175 */     int y = src.getMinY();
/* 176 */     int w = src.getWidth();
/* 177 */     int h = src.getHeight();
/*     */     
/* 179 */     int[] srcRGB = null;
/* 180 */     int[] selRGB = null;
/* 181 */     int[] dstRGB = null;
/*     */     
/* 183 */     for (int i = 0; i < h; i++) {
/* 184 */       srcRGB = src.getPixels(x, y, w, 1, srcRGB);
/* 185 */       selRGB = sel.getPixels(x, y, w, 1, selRGB);
/* 186 */       dstRGB = dst.getPixels(x, y, w, 1, dstRGB);
/*     */       
/* 188 */       int k = x;
/* 189 */       for (int j = 0; j < w; j++) {
/* 190 */         int sr = srcRGB[k];
/* 191 */         int dir = dstRGB[k];
/* 192 */         int sg = srcRGB[k + 1];
/* 193 */         int dig = dstRGB[k + 1];
/* 194 */         int sb = srcRGB[k + 2];
/* 195 */         int dib = dstRGB[k + 2];
/* 196 */         int sa = srcRGB[k + 3];
/* 197 */         int dia = dstRGB[k + 3];
/*     */         
/* 199 */         float a = selRGB[k + 3] / 255.0F;
/* 200 */         float ac = 1.0F - a;
/*     */         
/* 202 */         dstRGB[k] = (int)(a * sr + ac * dir);
/* 203 */         dstRGB[k + 1] = (int)(a * sg + ac * dig);
/* 204 */         dstRGB[k + 2] = (int)(a * sb + ac * dib);
/* 205 */         dstRGB[k + 3] = (int)(a * sa + ac * dia);
/* 206 */         k += 4;
/*     */       } 
/*     */       
/* 209 */       dst.setPixels(x, y, w, 1, dstRGB);
/* 210 */       y++;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int[] getRGB(BufferedImage image, int x, int y, int width, int height, int[] pixels) {
/* 219 */     int type = image.getType();
/* 220 */     if (type == 2 || type == 1)
/* 221 */       return (int[])image.getRaster().getDataElements(x, y, width, height, pixels); 
/* 222 */     return image.getRGB(x, y, width, height, pixels, 0, width);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setRGB(BufferedImage image, int x, int y, int width, int height, int[] pixels) {
/* 230 */     int type = image.getType();
/* 231 */     if (type == 2 || type == 1) {
/* 232 */       image.getRaster().setDataElements(x, y, width, height, pixels);
/*     */     } else {
/* 234 */       image.setRGB(x, y, width, height, pixels, 0, width);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ImageUtils.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */