/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Rectangle;
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.awt.image.ColorModel;
/*    */ import java.awt.image.WritableRaster;
/*    */ import java.io.Serializable;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class WholeImageFilter
/*    */   extends AbstractBufferedImageOp
/*    */   implements Serializable
/*    */ {
/*    */   protected Rectangle transformedSpace;
/*    */   protected Rectangle originalSpace;
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 38 */     int width = src.getWidth();
/* 39 */     int height = src.getHeight();
/* 40 */     int type = src.getType();
/* 41 */     WritableRaster srcRaster = src.getRaster();
/*    */     
/* 43 */     this.originalSpace = new Rectangle(0, 0, width, height);
/* 44 */     this.transformedSpace = new Rectangle(0, 0, width, height);
/* 45 */     transformSpace(this.transformedSpace);
/*    */     
/* 47 */     if (dst == null) {
/* 48 */       ColorModel dstCM = src.getColorModel();
/* 49 */       dst = new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(this.transformedSpace.width, this.transformedSpace.height), dstCM.isAlphaPremultiplied(), null);
/*    */     } 
/* 51 */     WritableRaster dstRaster = dst.getRaster();
/*    */     
/* 53 */     int[] inPixels = getRGB(src, 0, 0, width, height, null);
/* 54 */     inPixels = filterPixels(width, height, inPixels, this.transformedSpace);
/* 55 */     setRGB(dst, 0, 0, this.transformedSpace.width, this.transformedSpace.height, inPixels);
/*    */     
/* 57 */     return dst;
/*    */   }
/*    */   
/*    */   protected void transformSpace(Rectangle rect) {}
/*    */   
/*    */   protected abstract int[] filterPixels(int paramInt1, int paramInt2, int[] paramArrayOfint, Rectangle paramRectangle);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\WholeImageFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */