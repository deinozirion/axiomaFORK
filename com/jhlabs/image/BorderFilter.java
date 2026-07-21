/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.Paint;
/*    */ import java.awt.geom.AffineTransform;
/*    */ import java.awt.image.BufferedImage;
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
/*    */ public class BorderFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private int leftBorder;
/*    */   private int rightBorder;
/*    */   private int topBorder;
/*    */   private int bottomBorder;
/*    */   private Paint borderPaint;
/*    */   
/*    */   public BorderFilter() {}
/*    */   
/*    */   public BorderFilter(int leftBorder, int topBorder, int rightBorder, int bottomBorder, Paint borderPaint) {
/* 36 */     this.leftBorder = leftBorder;
/* 37 */     this.topBorder = topBorder;
/* 38 */     this.rightBorder = rightBorder;
/* 39 */     this.bottomBorder = bottomBorder;
/* 40 */     this.borderPaint = borderPaint;
/*    */   }
/*    */   
/*    */   public void setLeftBorder(int leftBorder) {
/* 44 */     this.leftBorder = leftBorder;
/*    */   }
/*    */   
/*    */   public int getLeftBorder() {
/* 48 */     return this.leftBorder;
/*    */   }
/*    */   
/*    */   public void setRightBorder(int rightBorder) {
/* 52 */     this.rightBorder = rightBorder;
/*    */   }
/*    */   
/*    */   public int getRightBorder() {
/* 56 */     return this.rightBorder;
/*    */   }
/*    */   
/*    */   public void setTopBorder(int topBorder) {
/* 60 */     this.topBorder = topBorder;
/*    */   }
/*    */   
/*    */   public int getTopBorder() {
/* 64 */     return this.topBorder;
/*    */   }
/*    */   
/*    */   public void setBottomBorder(int bottomBorder) {
/* 68 */     this.bottomBorder = bottomBorder;
/*    */   }
/*    */   
/*    */   public int getBottomBorder() {
/* 72 */     return this.bottomBorder;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 76 */     int width = src.getWidth();
/* 77 */     int height = src.getHeight();
/*    */     
/* 79 */     if (dst == null)
/* 80 */       dst = new BufferedImage(width + this.leftBorder + this.rightBorder, height + this.topBorder + this.bottomBorder, src.getType()); 
/* 81 */     Graphics2D g = dst.createGraphics();
/* 82 */     if (this.borderPaint != null) {
/* 83 */       g.setPaint(this.borderPaint);
/* 84 */       if (this.leftBorder > 0)
/* 85 */         g.fillRect(0, 0, this.leftBorder, height); 
/* 86 */       if (this.rightBorder > 0)
/* 87 */         g.fillRect(width - this.rightBorder, 0, this.rightBorder, height); 
/* 88 */       if (this.topBorder > 0)
/* 89 */         g.fillRect(this.leftBorder, 0, width - this.leftBorder - this.rightBorder, this.topBorder); 
/* 90 */       if (this.bottomBorder > 0)
/* 91 */         g.fillRect(this.leftBorder, height - this.bottomBorder, width - this.leftBorder - this.rightBorder, this.bottomBorder); 
/*    */     } 
/* 93 */     g.drawRenderedImage(src, AffineTransform.getTranslateInstance(this.leftBorder, this.rightBorder));
/* 94 */     g.dispose();
/* 95 */     return dst;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 99 */     return "Distort/Border...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\BorderFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */