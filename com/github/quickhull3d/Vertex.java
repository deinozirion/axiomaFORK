/*    */ package com.github.quickhull3d;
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
/*    */ class Vertex
/*    */ {
/*    */   Point3d pnt;
/*    */   int index;
/*    */   Vertex prev;
/*    */   Vertex next;
/*    */   Face face;
/*    */   
/*    */   public Vertex() {
/* 62 */     this.pnt = new Point3d();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Vertex(double x, double y, double z, int idx) {
/* 69 */     this.pnt = new Point3d(x, y, z);
/* 70 */     this.index = idx;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\quickhull3d\Vertex.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */