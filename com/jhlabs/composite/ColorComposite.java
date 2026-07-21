/*    */ package com.jhlabs.composite;
/*    */ 
/*    */ import java.awt.Color;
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
/*    */ public final class ColorComposite
/*    */   extends RGBComposite
/*    */ {
/*    */   public ColorComposite(float alpha) {
/* 25 */     super(alpha);
/*    */   }
/*    */   
/*    */   public CompositeContext createContext(ColorModel srcColorModel, ColorModel dstColorModel, RenderingHints hints) {
/* 29 */     return new Context(this.extraAlpha, srcColorModel, dstColorModel);
/*    */   }
/*    */   
/*    */   static class Context extends RGBComposite.RGBCompositeContext {
/* 33 */     private float[] sHSB = new float[3];
/* 34 */     private float[] dHSB = new float[3];
/*    */     
/*    */     public Context(float alpha, ColorModel srcColorModel, ColorModel dstColorModel) {
/* 37 */       super(alpha, srcColorModel, dstColorModel);
/*    */     }
/*    */     
/*    */     public void composeRGB(int[] src, int[] dst, float alpha) {
/* 41 */       int w = src.length;
/*    */       
/* 43 */       for (int i = 0; i < w; i += 4) {
/* 44 */         int sr = src[i];
/* 45 */         int dir = dst[i];
/* 46 */         int sg = src[i + 1];
/* 47 */         int dig = dst[i + 1];
/* 48 */         int sb = src[i + 2];
/* 49 */         int dib = dst[i + 2];
/* 50 */         int sa = src[i + 3];
/* 51 */         int dia = dst[i + 3];
/*    */ 
/*    */         
/* 54 */         Color.RGBtoHSB(sr, sg, sb, this.sHSB);
/* 55 */         Color.RGBtoHSB(dir, dig, dib, this.dHSB);
/*    */         
/* 57 */         this.dHSB[0] = this.sHSB[0];
/* 58 */         this.dHSB[1] = this.sHSB[1];
/*    */         
/* 60 */         int doRGB = Color.HSBtoRGB(this.dHSB[0], this.dHSB[1], this.dHSB[2]);
/* 61 */         int dor = (doRGB & 0xFF0000) >> 16;
/* 62 */         int dog = (doRGB & 0xFF00) >> 8;
/* 63 */         int dob = doRGB & 0xFF;
/*    */         
/* 65 */         float a = alpha * sa / 255.0F;
/* 66 */         float ac = 1.0F - a;
/*    */         
/* 68 */         dst[i] = (int)(a * dor + ac * dir);
/* 69 */         dst[i + 1] = (int)(a * dog + ac * dig);
/* 70 */         dst[i + 2] = (int)(a * dob + ac * dib);
/* 71 */         dst[i + 3] = (int)(sa * alpha + dia * ac);
/*    */       } 
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\composite\ColorComposite.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */