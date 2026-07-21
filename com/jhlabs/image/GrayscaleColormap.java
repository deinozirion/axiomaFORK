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
/*    */ public class GrayscaleColormap
/*    */   implements Colormap, Serializable
/*    */ {
/*    */   static final long serialVersionUID = -6015170137060961021L;
/*    */   
/*    */   public int getColor(float v) {
/* 35 */     int n = (int)(v * 255.0F);
/* 36 */     if (n < 0) {
/* 37 */       n = 0;
/* 38 */     } else if (n > 255) {
/* 39 */       n = 255;
/* 40 */     }  return 0xFF000000 | n << 16 | n << 8 | n;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\GrayscaleColormap.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */