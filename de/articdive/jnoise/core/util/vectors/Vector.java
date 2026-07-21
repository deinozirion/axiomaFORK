/*    */ package de.articdive.jnoise.core.util.vectors;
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
/*    */ public interface Vector
/*    */ {
/*    */   double x();
/*    */   
/*    */   default double y() {
/* 23 */     throw new UnsupportedOperationException("This vector does not have a Y component.");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default double z() {
/* 33 */     throw new UnsupportedOperationException("This vector does not have a Z component.");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default double w() {
/* 43 */     throw new UnsupportedOperationException("This vector does not have a W component.");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\cor\\util\vectors\Vector.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */