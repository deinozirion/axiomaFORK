/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Composite;
/*    */ import java.awt.Font;
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.Paint;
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
/*    */ public class RenderTextFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private String text;
/*    */   private Font font;
/*    */   private Paint paint;
/*    */   private Composite composite;
/*    */   private AffineTransform transform;
/*    */   
/*    */   public RenderTextFilter() {}
/*    */   
/*    */   public RenderTextFilter(String text, Font font, Paint paint, Composite composite, AffineTransform transform) {
/* 38 */     this.text = text;
/* 39 */     this.font = font;
/* 40 */     this.composite = composite;
/* 41 */     this.paint = paint;
/* 42 */     this.transform = transform;
/*    */   }
/*    */   
/*    */   public void setComposite(String text) {
/* 46 */     this.text = text;
/*    */   }
/*    */   
/*    */   public String getText() {
/* 50 */     return this.text;
/*    */   }
/*    */   
/*    */   public void setComposite(Composite composite) {
/* 54 */     this.composite = composite;
/*    */   }
/*    */   
/*    */   public Composite getComposite() {
/* 58 */     return this.composite;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 62 */     if (dst == null) {
/* 63 */       dst = createCompatibleDestImage(src, null);
/*    */     }
/* 65 */     Graphics2D g = dst.createGraphics();
/* 66 */     g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
/* 67 */     if (this.font != null)
/* 68 */       g.setFont(this.font); 
/* 69 */     if (this.transform != null)
/* 70 */       g.setTransform(this.transform); 
/* 71 */     if (this.composite != null)
/* 72 */       g.setComposite(this.composite); 
/* 73 */     if (this.paint != null)
/* 74 */       g.setPaint(this.paint); 
/* 75 */     if (this.text != null)
/* 76 */       g.drawString(this.text, 10, 100); 
/* 77 */     g.dispose();
/* 78 */     return dst;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\RenderTextFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */