/*    */ package de.articdive.jnoise.generators.noise_parameters.distance_functions;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum DistanceFunctionType
/*    */   implements DistanceFunction
/*    */ {
/*  9 */   EUCLIDEAN
/*    */   {
/*    */     public double distance(double x0, double x1) {
/* 12 */       return Math.sqrt(EUCLIDEAN_SQUARED.distance(x0, x1));
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double x1, double y1) {
/* 17 */       return Math.sqrt(EUCLIDEAN_SQUARED.distance(x0, y0, x1, y1));
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double z0, double x1, double y1, double z1) {
/* 22 */       return Math.sqrt(EUCLIDEAN_SQUARED.distance(x0, y0, z0, x1, y1, z1));
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double z0, double w0, double x1, double y1, double z1, double w1) {
/* 27 */       return Math.sqrt(EUCLIDEAN_SQUARED.distance(x0, y0, z0, w0, x1, y1, z1, w1));
/*    */     }
/*    */   },
/* 30 */   EUCLIDEAN_SQUARED
/*    */   {
/*    */     public double distance(double x0, double x1) {
/* 33 */       return (x0 - x1) * (x0 - x1);
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double x1, double y1) {
/* 38 */       return (x0 - x1) * (x0 - x1) + (y0 - y1) * (y0 - y1);
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double z0, double x1, double y1, double z1) {
/* 43 */       return (x0 - x1) * (x0 - x1) + (y0 - y1) * (y0 - y1) + (z0 - z1) * (z0 - z1);
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double z0, double w0, double x1, double y1, double z1, double w1) {
/* 48 */       return (x0 - x1) * (x0 - x1) + (y0 - y1) * (y0 - y1) + (z0 - z1) * (z0 - z1) + (w0 - w1) * (w0 - w1);
/*    */     }
/*    */   },
/* 51 */   MANHATTAN
/*    */   {
/*    */     public double distance(double x0, double x1) {
/* 54 */       return Math.abs(x0 - x1);
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double x1, double y1) {
/* 59 */       return Math.abs(x0 - x1) + Math.abs(y0 - y1);
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double z0, double x1, double y1, double z1) {
/* 64 */       return Math.abs(x0 - x1) + Math.abs(y0 - y1) + Math.abs(z0 - z1);
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double z0, double w0, double x1, double y1, double z1, double w1) {
/* 69 */       return Math.abs(x0 - x1) + Math.abs(y0 - y1) + Math.abs(z0 - z1) + Math.abs(w0 - w1);
/*    */     }
/*    */   },
/* 72 */   CHEBYSHEV
/*    */   {
/*    */     public double distance(double x0, double x1) {
/* 75 */       return Math.abs(x0 - x1);
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double x1, double y1) {
/* 80 */       return Math.max(Math.abs(x0 - x1), Math.abs(y0 - y1));
/*    */     }
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double z0, double x1, double y1, double z1) {
/* 85 */       return Math.max(
/* 86 */           Math.max(Math.abs(x0 - x1), Math.abs(y0 - y1)), 
/* 87 */           Math.abs(z0 - z1));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public double distance(double x0, double y0, double z0, double w0, double x1, double y1, double z1, double w1) {
/* 93 */       return Math.max(
/* 94 */           Math.max(Math.abs(x0 - x1), Math.abs(y0 - y1)), 
/* 95 */           Math.max(Math.abs(z0 - z1), Math.abs(w0 - w1)));
/*    */     }
/*    */   };
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noise_parameters\distance_functions\DistanceFunctionType.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */