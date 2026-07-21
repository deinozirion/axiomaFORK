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
/*    */ public class BumpFilter
/*    */   extends ConvolveFilter
/*    */ {
/*    */   static final long serialVersionUID = 2528502820741699111L;
/* 28 */   protected static float[] embossMatrix = new float[] { -1.0F, -1.0F, 0.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F };
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BumpFilter() {
/* 35 */     super(embossMatrix);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 39 */     return "Blur/Emboss Edges";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\BumpFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */