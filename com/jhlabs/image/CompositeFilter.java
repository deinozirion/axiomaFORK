/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Composite;
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.RenderingHints;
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
/*    */ 
/*    */ public class CompositeFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private Composite composite;
/*    */   private AffineTransform transform;
/*    */   
/*    */   public CompositeFilter() {}
/*    */   
/*    */   public CompositeFilter(Composite composite) {
/* 35 */     this.composite = composite;
/*    */   }
/*    */   
/*    */   public CompositeFilter(Composite composite, AffineTransform transform) {
/* 39 */     this.composite = composite;
/* 40 */     this.transform = transform;
/*    */   }
/*    */   
/*    */   public void setComposite(Composite composite) {
/* 44 */     this.composite = composite;
/*    */   }
/*    */   
/*    */   public Composite getComposite() {
/* 48 */     return this.composite;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 52 */     if (dst == null) {
/* 53 */       dst = createCompatibleDestImage(src, null);
/*    */     }
/* 55 */     Graphics2D g = dst.createGraphics();
/* 56 */     g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
/* 57 */     g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
/* 58 */     g.setComposite(this.composite);
/* 59 */     g.drawRenderedImage(src, this.transform);
/* 60 */     g.dispose();
/* 61 */     return dst;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 65 */     return "Composite";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CompositeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */