/*     */ package com.mortennobel.imagescaling;
/*     */ 
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ImageObserver;
/*     */ import java.awt.image.Raster;
/*     */ import java.awt.image.WritableRaster;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.Iterator;
/*     */ import javax.imageio.IIOImage;
/*     */ import javax.imageio.ImageIO;
/*     */ import javax.imageio.ImageReader;
/*     */ import javax.imageio.ImageWriter;
/*     */ import javax.imageio.metadata.IIOMetadata;
/*     */ import javax.imageio.stream.ImageInputStream;
/*     */ import javax.imageio.stream.ImageOutputStream;
/*     */ import javax.imageio.stream.MemoryCacheImageInputStream;
/*     */ import javax.imageio.stream.MemoryCacheImageOutputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImageUtils
/*     */ {
/*     */   public static String imageTypeName(BufferedImage img) {
/*  33 */     switch (img.getType()) { case 5:
/*  34 */         return "TYPE_3BYTE_BGR";
/*  35 */       case 6: return "TYPE_4BYTE_ABGR";
/*  36 */       case 7: return "TYPE_4BYTE_ABGR_PRE";
/*  37 */       case 12: return "TYPE_BYTE_BINARY";
/*  38 */       case 10: return "TYPE_BYTE_GRAY";
/*  39 */       case 13: return "TYPE_BYTE_INDEXED";
/*  40 */       case 0: return "TYPE_CUSTOM";
/*  41 */       case 2: return "TYPE_INT_ARGB";
/*  42 */       case 3: return "TYPE_INT_ARGB_PRE";
/*  43 */       case 4: return "TYPE_INT_BGR";
/*  44 */       case 1: return "TYPE_INT_RGB";
/*  45 */       case 9: return "TYPE_USHORT_555_RGB";
/*  46 */       case 8: return "TYPE_USHORT_565_RGB";
/*  47 */       case 11: return "TYPE_USHORT_GRAY"; }
/*     */     
/*  49 */     return "unknown image type #" + img.getType();
/*     */   }
/*     */   
/*     */   public static int nrChannels(BufferedImage img) {
/*  53 */     switch (img.getType()) { case 5:
/*  54 */         return 3;
/*  55 */       case 6: return 4;
/*  56 */       case 10: return 1;
/*  57 */       case 4: return 3;
/*  58 */       case 2: return 4;
/*  59 */       case 1: return 3;
/*  60 */       case 0: return 4;
/*  61 */       case 7: return 4;
/*  62 */       case 3: return 4;
/*  63 */       case 9: return 3;
/*  64 */       case 8: return 3;
/*  65 */       case 11: return 1; }
/*     */     
/*  67 */     return 0;
/*     */   }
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
/*     */   public static byte[] getPixelsBGR(BufferedImage img, int y, int w, byte[] array, int[] temp) {
/*     */     Raster raster;
/*  84 */     int x = 0;
/*  85 */     int h = 1;
/*     */     
/*  87 */     assert array.length == temp.length * nrChannels(img);
/*  88 */     assert temp.length == w;
/*     */     
/*  90 */     int imageType = img.getType();
/*     */     
/*  92 */     switch (imageType)
/*     */     { case 5:
/*     */       case 6:
/*     */       case 7:
/*     */       case 10:
/*  97 */         raster = img.getRaster();
/*     */         
/*  99 */         raster.getDataElements(0, y, w, 1, array);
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
/* 127 */         return array;case 4: raster = img.getRaster(); raster.getDataElements(0, y, w, 1, temp); ints2bytes(temp, array, 0, 1, 2); return array;case 1: raster = img.getRaster(); raster.getDataElements(0, y, w, 1, temp); ints2bytes(temp, array, 2, 1, 0); return array;case 2: case 3: raster = img.getRaster(); raster.getDataElements(0, y, w, 1, temp); ints2bytes(temp, array, 2, 1, 0, 3); return array;case 0: img.getRGB(0, y, w, 1, temp, 0, w); ints2bytes(temp, array, 2, 1, 0, 3); return array; }  img.getRGB(0, y, w, 1, temp, 0, w); ints2bytes(temp, array, 2, 1, 0); return array;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setBGRPixels(byte[] bgrPixels, BufferedImage img, int x, int y, int w, int h) {
/* 139 */     int imageType = img.getType();
/* 140 */     WritableRaster raster = img.getRaster();
/*     */     
/* 142 */     if (imageType == 5 || imageType == 6 || imageType == 7 || imageType == 10) {
/*     */ 
/*     */ 
/*     */       
/* 146 */       raster.setDataElements(x, y, w, h, bgrPixels);
/*     */     } else {
/*     */       int[] pixels;
/* 149 */       if (imageType == 4) {
/* 150 */         pixels = bytes2int(bgrPixels, 2, 1, 0);
/* 151 */       } else if (imageType == 2 || imageType == 3) {
/*     */         
/* 153 */         pixels = bytes2int(bgrPixels, 3, 0, 1, 2);
/*     */       } else {
/* 155 */         pixels = bytes2int(bgrPixels, 0, 1, 2);
/*     */       } 
/* 157 */       if (w == 0 || h == 0)
/*     */         return; 
/* 159 */       if (pixels.length < w * h) {
/* 160 */         throw new IllegalArgumentException("pixels array must have a length >= w*h");
/*     */       }
/* 162 */       if (imageType == 2 || imageType == 1 || imageType == 3 || imageType == 4) {
/*     */ 
/*     */ 
/*     */         
/* 166 */         raster.setDataElements(x, y, w, h, pixels);
/*     */       } else {
/*     */         
/* 169 */         img.setRGB(x, y, w, h, pixels, 0, w);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void ints2bytes(int[] in, byte[] out, int index1, int index2, int index3) {
/* 176 */     for (int i = 0; i < in.length; i++) {
/* 177 */       int index = i * 3;
/* 178 */       int value = in[i];
/* 179 */       out[index + index1] = (byte)value;
/* 180 */       value >>= 8;
/* 181 */       out[index + index2] = (byte)value;
/* 182 */       value >>= 8;
/* 183 */       out[index + index3] = (byte)value;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void ints2bytes(int[] in, byte[] out, int index1, int index2, int index3, int index4) {
/* 188 */     for (int i = 0; i < in.length; i++) {
/* 189 */       int index = i * 4;
/* 190 */       int value = in[i];
/* 191 */       out[index + index1] = (byte)value;
/* 192 */       value >>= 8;
/* 193 */       out[index + index2] = (byte)value;
/* 194 */       value >>= 8;
/* 195 */       out[index + index3] = (byte)value;
/* 196 */       value >>= 8;
/* 197 */       out[index + index4] = (byte)value;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int[] bytes2int(byte[] in, int index1, int index2, int index3) {
/* 202 */     int[] out = new int[in.length / 3];
/* 203 */     for (int i = 0; i < out.length; i++) {
/* 204 */       int index = i * 3;
/* 205 */       int b1 = (in[index + index1] & 0xFF) << 16;
/* 206 */       int b2 = (in[index + index2] & 0xFF) << 8;
/* 207 */       int b3 = in[index + index3] & 0xFF;
/* 208 */       out[i] = b1 | b2 | b3;
/*     */     } 
/* 210 */     return out;
/*     */   }
/*     */   
/*     */   public static int[] bytes2int(byte[] in, int index1, int index2, int index3, int index4) {
/* 214 */     int[] out = new int[in.length / 4];
/* 215 */     for (int i = 0; i < out.length; i++) {
/* 216 */       int index = i * 4;
/* 217 */       int b1 = (in[index + index1] & 0xFF) << 24;
/* 218 */       int b2 = (in[index + index2] & 0xFF) << 16;
/* 219 */       int b3 = (in[index + index3] & 0xFF) << 8;
/* 220 */       int b4 = in[index + index4] & 0xFF;
/* 221 */       out[i] = b1 | b2 | b3 | b4;
/*     */     } 
/* 223 */     return out;
/*     */   }
/*     */   
/*     */   public static BufferedImage convert(BufferedImage src, int bufImgType) {
/* 227 */     BufferedImage img = new BufferedImage(src.getWidth(), src.getHeight(), bufImgType);
/* 228 */     Graphics2D g2d = img.createGraphics();
/* 229 */     g2d.drawImage(src, 0, 0, (ImageObserver)null);
/* 230 */     g2d.dispose();
/* 231 */     return img;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] copyJpegMetaData(byte[] source, byte[] dest) throws IOException {
/* 243 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 244 */     ImageOutputStream out = new MemoryCacheImageOutputStream(baos);
/* 245 */     copyJpegMetaData(new ByteArrayInputStream(source), new ByteArrayInputStream(dest), out);
/* 246 */     return baos.toByteArray();
/*     */   }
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
/*     */   public static void copyJpegMetaData(InputStream source, InputStream dest, ImageOutputStream out) throws IOException {
/* 259 */     Iterator<ImageReader> iter = ImageIO.getImageReadersByFormatName("jpeg");
/* 260 */     ImageReader reader = iter.next();
/* 261 */     ImageInputStream iis = new MemoryCacheImageInputStream(source);
/* 262 */     reader.setInput(iis);
/* 263 */     IIOMetadata metadata = reader.getImageMetadata(0);
/* 264 */     iis.close();
/*     */     
/* 266 */     ImageInputStream outIis = new MemoryCacheImageInputStream(dest);
/* 267 */     reader.setInput(outIis);
/* 268 */     IIOImage image = reader.readAll(0, null);
/* 269 */     image.setMetadata(metadata);
/* 270 */     outIis.close();
/*     */     
/* 272 */     iter = (Iterator)ImageIO.getImageWritersByFormatName("jpeg");
/* 273 */     ImageWriter writer = (ImageWriter)iter.next();
/* 274 */     writer.setOutput(out);
/* 275 */     writer.write(image);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\ImageUtils.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */