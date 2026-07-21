/*    */ package com.harium.storage.kdtree;
/*    */ 
/*    */ import java.io.Serializable;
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
/*    */ class HPoint
/*    */   implements Serializable
/*    */ {
/*    */   protected double[] coord;
/*    */   
/*    */   protected HPoint(int n) {
/* 33 */     this.coord = new double[n];
/*    */   }
/*    */ 
/*    */   
/*    */   protected HPoint(double[] x) {
/* 38 */     this.coord = new double[x.length];
/* 39 */     for (int i = 0; i < x.length; ) { this.coord[i] = x[i]; i++; }
/*    */   
/*    */   }
/*    */   
/*    */   protected Object clone() {
/* 44 */     return new HPoint(this.coord);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean equals(HPoint p) {
/* 51 */     for (int i = 0; i < this.coord.length; i++) {
/* 52 */       if (this.coord[i] != p.coord[i])
/* 53 */         return false; 
/*    */     } 
/* 55 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected static double sqrdist(HPoint x, HPoint y) {
/* 60 */     return EuclideanDistance.sqrdist(x.coord, y.coord);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 65 */     String s = "";
/* 66 */     for (int i = 0; i < this.coord.length; i++) {
/* 67 */       s = s + this.coord[i] + " ";
/*    */     }
/* 69 */     return s;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\harium\storage\kdtree\HPoint.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */