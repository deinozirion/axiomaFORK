/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.RenderingHints;
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.awt.image.ColorModel;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BicubicScaleFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private int width;
/*    */   private int height;
/*    */   
/*    */   public BicubicScaleFilter() {
/* 31 */     this(32, 32);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BicubicScaleFilter(int width, int height) {
/* 40 */     this.width = width;
/* 41 */     this.height = height;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 45 */     int w = src.getWidth();
/* 46 */     int h = src.getHeight();
/*    */     
/* 48 */     if (dst == null) {
/* 49 */       ColorModel dstCM = src.getColorModel();
/* 50 */       dst = new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(this.width, this.height), dstCM.isAlphaPremultiplied(), null);
/*    */     } 
/*    */     
/* 53 */     Graphics2D g = dst.createGraphics();
/* 54 */     g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
/* 55 */     g.drawImage(src, 0, 0, this.width, this.height, null);
/* 56 */     g.dispose();
/*    */     
/* 58 */     return dst;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 62 */     return "Distort/Bicubic Scale";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\BicubicScaleFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */