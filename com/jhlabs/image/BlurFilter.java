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
/*    */ public class BlurFilter
/*    */   extends ConvolveFilter
/*    */ {
/*    */   static final long serialVersionUID = -4753886159026796838L;
/* 28 */   protected static float[] blurMatrix = new float[] { 0.071428575F, 0.14285715F, 0.071428575F, 0.14285715F, 0.14285715F, 0.14285715F, 0.071428575F, 0.14285715F, 0.071428575F };
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BlurFilter() {
/* 35 */     super(blurMatrix);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 39 */     return "Blur/Simple Blur";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\BlurFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */