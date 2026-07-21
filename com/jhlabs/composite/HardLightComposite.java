/*    */ package com.jhlabs.composite;
/*    */ 
/*    */ import java.awt.CompositeContext;
/*    */ import java.awt.RenderingHints;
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
/*    */ public final class HardLightComposite
/*    */   extends RGBComposite
/*    */ {
/*    */   public HardLightComposite(float alpha) {
/* 25 */     super(alpha);
/*    */   }
/*    */   
/*    */   public CompositeContext createContext(ColorModel srcColorModel, ColorModel dstColorModel, RenderingHints hints) {
/* 29 */     return new Context(this.extraAlpha, srcColorModel, dstColorModel);
/*    */   }
/*    */   
/*    */   static class Context extends RGBComposite.RGBCompositeContext {
/*    */     public Context(float alpha, ColorModel srcColorModel, ColorModel dstColorModel) {
/* 34 */       super(alpha, srcColorModel, dstColorModel);
/*    */     }
/*    */     
/*    */     public void composeRGB(int[] src, int[] dst, float alpha) {
/* 38 */       int w = src.length;
/*    */       
/* 40 */       for (int i = 0; i < w; i += 4) {
/* 41 */         int dor, dog, dob, sr = src[i];
/* 42 */         int dir = dst[i];
/* 43 */         int sg = src[i + 1];
/* 44 */         int dig = dst[i + 1];
/* 45 */         int sb = src[i + 2];
/* 46 */         int dib = dst[i + 2];
/* 47 */         int sa = src[i + 3];
/* 48 */         int dia = dst[i + 3];
/*    */ 
/*    */         
/* 51 */         if (sr > 127) {
/* 52 */           dor = 255 - 2 * RGBComposite.RGBCompositeContext.multiply255(255 - sr, 255 - dir);
/*    */         } else {
/* 54 */           dor = 2 * RGBComposite.RGBCompositeContext.multiply255(sr, dir);
/* 55 */         }  if (sg > 127) {
/* 56 */           dog = 255 - 2 * RGBComposite.RGBCompositeContext.multiply255(255 - sg, 255 - dig);
/*    */         } else {
/* 58 */           dog = 2 * RGBComposite.RGBCompositeContext.multiply255(sg, dig);
/* 59 */         }  if (sb > 127) {
/* 60 */           dob = 255 - 2 * RGBComposite.RGBCompositeContext.multiply255(255 - sb, 255 - dib);
/*    */         } else {
/* 62 */           dob = 2 * RGBComposite.RGBCompositeContext.multiply255(sb, dib);
/*    */         } 
/* 64 */         float a = alpha * sa / 255.0F;
/* 65 */         float ac = 1.0F - a;
/*    */         
/* 67 */         dst[i] = (int)(a * dor + ac * dir);
/* 68 */         dst[i + 1] = (int)(a * dog + ac * dig);
/* 69 */         dst[i + 2] = (int)(a * dob + ac * dib);
/* 70 */         dst[i + 3] = (int)(sa * alpha + dia * ac);
/*    */       } 
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\composite\HardLightComposite.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */