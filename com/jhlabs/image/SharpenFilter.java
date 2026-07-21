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
/*    */ public class SharpenFilter
/*    */   extends ConvolveFilter
/*    */ {
/*    */   static final long serialVersionUID = -4883137561307845895L;
/* 25 */   protected static float[] sharpenMatrix = new float[] { 0.0F, -0.2F, 0.0F, -0.2F, 1.8F, -0.2F, 0.0F, -0.2F, 0.0F };
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SharpenFilter() {
/* 32 */     super(sharpenMatrix);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 36 */     return "Blur/Sharpen";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SharpenFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */