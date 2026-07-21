/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.geom.AffineTransform;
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
/*    */ 
/*    */ public class CropFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private int x;
/*    */   private int y;
/*    */   private int width;
/*    */   private int height;
/*    */   
/*    */   public CropFilter() {
/* 34 */     this(0, 0, 32, 32);
/*    */   }
/*    */   
/*    */   public CropFilter(int x, int y, int width, int height) {
/* 38 */     this.x = x;
/* 39 */     this.y = y;
/* 40 */     this.width = width;
/* 41 */     this.height = height;
/*    */   }
/*    */   
/*    */   public void setX(int x) {
/* 45 */     this.x = x;
/*    */   }
/*    */   
/*    */   public int getX() {
/* 49 */     return this.x;
/*    */   }
/*    */   
/*    */   public void setY(int y) {
/* 53 */     this.y = y;
/*    */   }
/*    */   
/*    */   public int getY() {
/* 57 */     return this.y;
/*    */   }
/*    */   
/*    */   public void setWidth(int width) {
/* 61 */     this.width = width;
/*    */   }
/*    */   
/*    */   public int getWidth() {
/* 65 */     return this.width;
/*    */   }
/*    */   
/*    */   public void setHeight(int height) {
/* 69 */     this.height = height;
/*    */   }
/*    */   
/*    */   public int getHeight() {
/* 73 */     return this.height;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 77 */     int w = src.getWidth();
/* 78 */     int h = src.getHeight();
/*    */     
/* 80 */     if (dst == null) {
/* 81 */       ColorModel dstCM = src.getColorModel();
/* 82 */       dst = new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(this.width, this.height), dstCM.isAlphaPremultiplied(), null);
/*    */     } 
/*    */     
/* 85 */     Graphics2D g = dst.createGraphics();
/* 86 */     g.drawRenderedImage(src, AffineTransform.getTranslateInstance(-this.x, -this.y));
/* 87 */     g.dispose();
/*    */     
/* 89 */     return dst;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 93 */     return "Distort/Crop";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CropFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */