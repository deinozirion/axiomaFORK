/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.awt.image.BufferedImageOp;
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
/*    */ public class IteratedFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private BufferedImageOp filter;
/*    */   private int iterations;
/*    */   
/*    */   public IteratedFilter(BufferedImageOp filter, int iterations) {
/* 26 */     this.filter = filter;
/* 27 */     this.iterations = iterations;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 31 */     BufferedImage image = src;
/*    */     
/* 33 */     for (int i = 0; i < this.iterations; i++) {
/* 34 */       image = this.filter.filter(image, dst);
/*    */     }
/* 36 */     return image;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\IteratedFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */