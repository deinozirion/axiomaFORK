/*    */ package com.mortennobel.imagescaling;
/*    */ 
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.RenderingHints;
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
/*    */ public class MultiStepRescaleOp
/*    */   extends AdvancedResizeOp
/*    */ {
/*    */   private final Object renderingHintInterpolation;
/*    */   
/*    */   public MultiStepRescaleOp(int dstWidth, int dstHeight) {
/* 24 */     this(dstWidth, dstHeight, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
/*    */   }
/*    */   
/*    */   public MultiStepRescaleOp(int dstWidth, int dstHeight, Object renderingHintInterpolation) {
/* 28 */     this(DimensionConstrain.createAbsolutionDimension(dstWidth, dstHeight), renderingHintInterpolation);
/*    */   }
/*    */   
/*    */   public MultiStepRescaleOp(DimensionConstrain dimensionConstain) {
/* 32 */     this(dimensionConstain, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
/*    */   }
/*    */   
/*    */   public MultiStepRescaleOp(DimensionConstrain dimensionConstain, Object renderingHintInterpolation) {
/* 36 */     super(dimensionConstain);
/* 37 */     this.renderingHintInterpolation = renderingHintInterpolation;
/*    */     
/* 39 */     assert RenderingHints.KEY_INTERPOLATION.isCompatibleValue(renderingHintInterpolation) : "Rendering hint " + renderingHintInterpolation + " is not compatible with interpolation";
/*    */   }
/*    */ 
/*    */   
/*    */   public BufferedImage doFilter(BufferedImage img, BufferedImage dest, int dstWidth, int dstHeight) {
/* 44 */     int type = (img.getTransparency() == 1) ? 1 : 2;
/*    */     
/* 46 */     BufferedImage ret = img;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 52 */     int w = img.getWidth();
/* 53 */     int h = img.getHeight();
/*    */     do {
/*    */       BufferedImage tmp;
/* 56 */       if (w > dstWidth) {
/* 57 */         w /= 2;
/* 58 */         if (w < dstWidth) {
/* 59 */           w = dstWidth;
/*    */         }
/*    */       } else {
/* 62 */         w = dstWidth;
/*    */       } 
/*    */       
/* 65 */       if (h > dstHeight) {
/* 66 */         h /= 2;
/* 67 */         if (h < dstHeight) {
/* 68 */           h = dstHeight;
/*    */         }
/*    */       } else {
/* 71 */         h = dstHeight;
/*    */       } 
/*    */ 
/*    */       
/* 75 */       if (dest != null && dest.getWidth() == w && dest.getHeight() == h && w == dstWidth && h == dstHeight) {
/* 76 */         tmp = dest;
/*    */       } else {
/* 78 */         tmp = new BufferedImage(w, h, type);
/*    */       } 
/* 80 */       Graphics2D g2 = tmp.createGraphics();
/* 81 */       g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, this.renderingHintInterpolation);
/* 82 */       g2.drawImage(ret, 0, 0, w, h, null);
/* 83 */       g2.dispose();
/*    */       
/* 85 */       ret = tmp;
/* 86 */     } while (w != dstWidth || h != dstHeight);
/*    */     
/* 88 */     return ret;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\MultiStepRescaleOp.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */