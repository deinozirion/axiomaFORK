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
/*    */ class EuclideanDistance
/*    */   extends DistanceMetric
/*    */ {
/*    */   protected double distance(double[] a, double[] b) {
/* 29 */     return Math.sqrt(sqrdist(a, b));
/*    */   }
/*    */   
/*    */   protected static double sqrdist(double[] a, double[] b) {
/* 33 */     double dist = 0.0D;
/*    */     
/* 35 */     for (int i = 0; i < a.length; i++) {
/* 36 */       double diff = a[i] - b[i];
/* 37 */       dist += diff * diff;
/*    */     } 
/*    */     
/* 40 */     return dist;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\harium\storage\kdtree\EuclideanDistance.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */