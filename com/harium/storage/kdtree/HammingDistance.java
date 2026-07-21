/*    */ package com.harium.storage.kdtree;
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
/*    */ class HammingDistance
/*    */   extends DistanceMetric
/*    */ {
/*    */   protected double distance(double[] a, double[] b) {
/* 30 */     double dist = 0.0D;
/*    */     
/* 32 */     for (int i = 0; i < a.length; i++) {
/* 33 */       double diff = a[i] - b[i];
/* 34 */       dist += Math.abs(diff);
/*    */     } 
/*    */     
/* 37 */     return dist;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\harium\storage\kdtree\HammingDistance.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */