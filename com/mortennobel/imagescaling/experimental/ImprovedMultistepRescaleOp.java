/*    */ package com.mortennobel.imagescaling.experimental;
/*    */ 
/*    */ import com.mortennobel.imagescaling.AdvancedResizeOp;
/*    */ import com.mortennobel.imagescaling.DimensionConstrain;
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
/*    */ public class ImprovedMultistepRescaleOp
/*    */   extends AdvancedResizeOp
/*    */ {
/*    */   private final Object renderingHintInterpolation;
/*    */   
/*    */   public ImprovedMultistepRescaleOp(int dstWidth, int dstHeight) {
/* 23 */     this(dstWidth, dstHeight, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
/*    */   }
/*    */   
/*    */   public ImprovedMultistepRescaleOp(int dstWidth, int dstHeight, Object renderingHintInterpolation) {
/* 27 */     this(DimensionConstrain.createAbsolutionDimension(dstWidth, dstHeight), renderingHintInterpolation);
/*    */   }
/*    */   
/*    */   public ImprovedMultistepRescaleOp(DimensionConstrain dimensionConstain) {
/* 31 */     this(dimensionConstain, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
/*    */   }
/*    */   
/*    */   public ImprovedMultistepRescaleOp(DimensionConstrain dimensionConstain, Object renderingHintInterpolation) {
/* 35 */     super(dimensionConstain);
/* 36 */     this.renderingHintInterpolation = renderingHintInterpolation;
/*    */     
/* 38 */     assert RenderingHints.KEY_INTERPOLATION.isCompatibleValue(renderingHintInterpolation) : "Rendering hint " + renderingHintInterpolation + " is not compatible with interpolation";
/*    */   }
/*    */ 
/*    */   
/*    */   public BufferedImage doFilter(BufferedImage img, BufferedImage dest, int dstWidth, int dstHeight) {
/* 43 */     int type = (img.getTransparency() == 1) ? 1 : 2;
/*    */     
/* 45 */     BufferedImage ret = img;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 51 */     int w = img.getWidth();
/* 52 */     int h = img.getHeight();
/*    */     do {
/*    */       BufferedImage tmp;
/* 55 */       if (w > dstWidth) {
/* 56 */         w /= 2;
/* 57 */         if (w < dstWidth) {
/* 58 */           w = dstWidth;
/*    */         }
/*    */       } else {
/* 61 */         w = dstWidth;
/*    */       } 
/*    */       
/* 64 */       if (h > dstHeight) {
/* 65 */         h /= 2;
/* 66 */         if (h < dstHeight) {
/* 67 */           h = dstHeight;
/*    */         }
/*    */       } else {
/* 70 */         h = dstHeight;
/*    */       } 
/*    */ 
/*    */       
/* 74 */       if (dest != null && dest.getWidth() == w && dest.getHeight() == h && w == dstWidth && h == dstHeight) {
/* 75 */         tmp = dest;
/*    */       } else {
/* 77 */         tmp = new BufferedImage(w, h, type);
/*    */       } 
/* 79 */       Graphics2D g2 = tmp.createGraphics();
/* 80 */       g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, this.renderingHintInterpolation);
/* 81 */       g2.drawImage(ret, 0, 0, w, h, null);
/* 82 */       g2.dispose();
/*    */       
/* 84 */       ret = tmp;
/* 85 */     } while (w != dstWidth || h != dstHeight);
/*    */     
/* 87 */     return ret;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\mortennobel\imagescaling\experimental\ImprovedMultistepRescaleOp.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */