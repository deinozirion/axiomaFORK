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
/*    */ public class CompoundFilter
/*    */   extends AbstractBufferedImageOp
/*    */ {
/*    */   private BufferedImageOp filter1;
/*    */   private BufferedImageOp filter2;
/*    */   
/*    */   public CompoundFilter(BufferedImageOp filter1, BufferedImageOp filter2) {
/* 26 */     this.filter1 = filter1;
/* 27 */     this.filter2 = filter2;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 31 */     BufferedImage image = this.filter1.filter(src, dst);
/* 32 */     image = this.filter2.filter(image, dst);
/* 33 */     return image;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\CompoundFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */