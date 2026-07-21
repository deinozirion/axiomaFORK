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
/*    */ public class AverageFilter
/*    */   extends ConvolveFilter
/*    */ {
/* 26 */   protected static float[] theMatrix = new float[] { 0.1F, 0.1F, 0.1F, 0.1F, 0.2F, 0.1F, 0.1F, 0.1F, 0.1F };
/*    */   
/*    */   public AverageFilter() {
/* 29 */     super(theMatrix);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 33 */     return "Blur/Average Blur";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\AverageFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */