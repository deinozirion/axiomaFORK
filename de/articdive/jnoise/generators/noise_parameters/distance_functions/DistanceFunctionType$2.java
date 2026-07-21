/*    */ package de.articdive.jnoise.generators.noise_parameters.distance_functions;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ enum null
/*    */ {
/*    */   public double distance(double x0, double x1) {
/* 33 */     return (x0 - x1) * (x0 - x1);
/*    */   }
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double x1, double y1) {
/* 38 */     return (x0 - x1) * (x0 - x1) + (y0 - y1) * (y0 - y1);
/*    */   }
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double z0, double x1, double y1, double z1) {
/* 43 */     return (x0 - x1) * (x0 - x1) + (y0 - y1) * (y0 - y1) + (z0 - z1) * (z0 - z1);
/*    */   }
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double z0, double w0, double x1, double y1, double z1, double w1) {
/* 48 */     return (x0 - x1) * (x0 - x1) + (y0 - y1) * (y0 - y1) + (z0 - z1) * (z0 - z1) + (w0 - w1) * (w0 - w1);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noise_parameters\distance_functions\DistanceFunctionType$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */