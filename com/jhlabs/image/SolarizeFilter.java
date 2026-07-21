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
/*    */ public class SolarizeFilter
/*    */   extends TransferFilter
/*    */ {
/*    */   protected float transferFunction(float v) {
/* 27 */     return (v > 0.5F) ? (2.0F * (v - 0.5F)) : (2.0F * (0.5F - v));
/*    */   }
/*    */   
/*    */   public String toString() {
/* 31 */     return "Colors/Solarize";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\SolarizeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */