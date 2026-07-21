/*    */ package de.articdive.jnoise.generators.noise_parameters.distance_functions;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class MinkowskiDistance
/*    */   implements DistanceFunction
/*    */ {
/*    */   private final long p;
/*    */   
/*    */   public MinkowskiDistance(long p) {
/* 13 */     this.p = p;
/*    */   }
/*    */ 
/*    */   
/*    */   public double distance(double x0, double x1) {
/* 18 */     return Math.abs(x0 - x1);
/*    */   }
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double x1, double y1) {
/* 23 */     return Math.pow(
/* 24 */         Math.pow(Math.abs(x0 - x1), this.p) + Math.pow(Math.abs(y0 - y1), this.p), 1.0D / this.p);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double z0, double x1, double y1, double z1) {
/* 30 */     return Math.pow(
/* 31 */         Math.pow(Math.abs(x0 - x1), this.p) + Math.pow(Math.abs(y0 - y1), this.p) + Math.pow(Math.abs(z0 - z1), this.p), 1.0D / this.p);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public double distance(double x0, double y0, double z0, double w0, double x1, double y1, double z1, double w1) {
/* 37 */     return Math.pow(
/* 38 */         Math.pow(Math.abs(x0 - x1), this.p) + Math.pow(Math.abs(y0 - y1), this.p) + Math.pow(Math.abs(z0 - z1), this.p) + 
/* 39 */         Math.pow(Math.abs(w0 - w1), this.p), 1.0D / this.p);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\generators\noise_parameters\distance_functions\MinkowskiDistance.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */