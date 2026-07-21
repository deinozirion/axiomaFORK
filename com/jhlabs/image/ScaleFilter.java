/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.Image;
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
/*    */ public class ScaleFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private int width;
/*    */   private int height;
/*    */   
/*    */   public ScaleFilter() {
/* 31 */     this(32, 32);
/*    */   }
/*    */   
/*    */   public ScaleFilter(int width, int height) {
/* 35 */     this.width = width;
/* 36 */     this.height = height;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 40 */     int w = src.getWidth();
/* 41 */     int h = src.getHeight();
/*    */     
/* 43 */     if (dst == null) {
/* 44 */       ColorModel dstCM = src.getColorModel();
/* 45 */       dst = new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(w, h), dstCM.isAlphaPremultiplied(), null);
/*    */     } 
/*    */     
/* 48 */     Image scaleImage = src.getScaledInstance(w, h, 16);
/* 49 */     Graphics2D g = dst.createGraphics();
/* 50 */     g.drawImage(src, 0, 0, this.width, this.height, null);
/* 51 */     g.dispose();
/*    */     
/* 53 */     return dst;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 57 */     return "Distort/Scale";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ScaleFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */