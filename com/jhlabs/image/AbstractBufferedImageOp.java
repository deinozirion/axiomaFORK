/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Rectangle;
/*    */ import java.awt.RenderingHints;
/*    */ import java.awt.geom.Point2D;
/*    */ import java.awt.geom.Rectangle2D;
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.awt.image.BufferedImageOp;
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
/*    */ public abstract class AbstractBufferedImageOp
/*    */   implements BufferedImageOp, Cloneable
/*    */ {
/*    */   public BufferedImage createCompatibleDestImage(BufferedImage src, ColorModel dstCM) {
/* 29 */     if (dstCM == null)
/* 30 */       dstCM = src.getColorModel(); 
/* 31 */     return new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(src.getWidth(), src.getHeight()), dstCM.isAlphaPremultiplied(), null);
/*    */   }
/*    */   
/*    */   public Rectangle2D getBounds2D(BufferedImage src) {
/* 35 */     return new Rectangle(0, 0, src.getWidth(), src.getHeight());
/*    */   }
/*    */   
/*    */   public Point2D getPoint2D(Point2D srcPt, Point2D dstPt) {
/* 39 */     if (dstPt == null)
/* 40 */       dstPt = new Point2D.Double(); 
/* 41 */     dstPt.setLocation(srcPt.getX(), srcPt.getY());
/* 42 */     return dstPt;
/*    */   }
/*    */   
/*    */   public RenderingHints getRenderingHints() {
/* 46 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int[] getRGB(BufferedImage image, int x, int y, int width, int height, int[] pixels) {
/* 54 */     int type = image.getType();
/* 55 */     if (type == 2 || type == 1)
/* 56 */       return (int[])image.getRaster().getDataElements(x, y, width, height, pixels); 
/* 57 */     return image.getRGB(x, y, width, height, pixels, 0, width);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setRGB(BufferedImage image, int x, int y, int width, int height, int[] pixels) {
/* 65 */     int type = image.getType();
/* 66 */     if (type == 2 || type == 1) {
/* 67 */       image.getRaster().setDataElements(x, y, width, height, pixels);
/*    */     } else {
/* 69 */       image.setRGB(x, y, width, height, pixels, 0, width);
/*    */     } 
/*    */   }
/*    */   public Object clone() {
/*    */     try {
/* 74 */       return super.clone();
/*    */     }
/* 76 */     catch (CloneNotSupportedException e) {
/* 77 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public abstract BufferedImage filter(BufferedImage paramBufferedImage1, BufferedImage paramBufferedImage2);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\AbstractBufferedImageOp.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */