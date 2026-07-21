/*    */ package com.jhlabs.image;
/*    */ 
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SpectrumColormap
/*    */   implements Colormap, Serializable
/*    */ {
/*    */   public int getColor(float v) {
/* 36 */     return Spectrum.wavelengthToRGB(380.0F + 400.0F * ImageMath.clamp(v, 0.0F, 1.0F));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SpectrumColormap.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */