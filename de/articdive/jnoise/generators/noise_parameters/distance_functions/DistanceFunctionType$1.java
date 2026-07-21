/*    */ package de.articdive.jnoise.generators.noise_parameters.distance_functions;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ enum null
/*    */ {
/*    */   public double distance(double x0, double x1) {
/* 12 */     return Math.sqrt(EUCLIDEAN_SQUARED.distance(x0, x1));
/*    */   }
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double x1, double y1) {
/* 17 */     return Math.sqrt(EUCLIDEAN_SQUARED.distance(x0, y0, x1, y1));
/*    */   }
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double z0, double x1, double y1, double z1) {
/* 22 */     return Math.sqrt(EUCLIDEAN_SQUARED.distance(x0, y0, z0, x1, y1, z1));
/*    */   }
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double z0, double w0, double x1, double y1, double z1, double w1) {
/* 27 */     return Math.sqrt(EUCLIDEAN_SQUARED.distance(x0, y0, z0, w0, x1, y1, z1, w1));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noise_parameters\distance_functions\DistanceFunctionType$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */