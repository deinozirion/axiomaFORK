/*    */ package com.jhlabs.image;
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
/*    */ public class JavaLnFFilter
/*    */   extends PointFilter
/*    */ {
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 31 */     if ((x & 0x1) == (y & 0x1))
/* 32 */       return rgb; 
/* 33 */     return ImageMath.mixColors(0.25F, -6710887, rgb);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 37 */     return "Stylize/Java L&F Stipple";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\JavaLnFFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */