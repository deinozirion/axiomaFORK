/*    */ package com.moulberry.axiom.rasterization;
/*    */ 
/*    */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*    */ import org.joml.Quaternionf;
/*    */ import org.joml.Vector3d;
/*    */ import org.joml.Vector3i;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RegularPolygonRasterization
/*    */ {
/*    */   public static void regularPolygon(Vector3i center, int diameterX, int diameterZ, boolean hollow, int vertices, Quaternionf quaternionf, TriIntConsumer consumer) {
/* 13 */     if (diameterX <= 0 || diameterZ <= 0)
/* 14 */       return;  if (vertices < 3)
/*    */       return; 
/* 16 */     int centerX = center.x;
/* 17 */     int centerY = center.y;
/* 18 */     int centerZ = center.z;
/*    */     
/* 20 */     double radiusX = (diameterX - 1) / 2.0D;
/* 21 */     double radiusZ = (diameterZ - 1) / 2.0D;
/*    */     
/* 23 */     if (hollow) {
/* 24 */       double offsetX = radiusX % 1.0D + 0.5D;
/* 25 */       double offsetZ = radiusZ % 1.0D + 0.5D;
/*    */       
/* 27 */       Vector3d from = new Vector3d(offsetX, 0.5D, radiusZ + offsetZ);
/* 28 */       quaternionf.transformInverse(from);
/*    */       
/* 30 */       Vector3d to = new Vector3d();
/*    */       
/* 32 */       for (int a = 1; a <= vertices; a++) {
/* 33 */         double currX = Math.sin(a * Math.PI * 2.0D / vertices) * (radiusX - 0.15D) + offsetX;
/* 34 */         double currZ = Math.cos(a * Math.PI * 2.0D / vertices) * (radiusZ - 0.15D) + offsetZ;
/*    */         
/* 36 */         to.set(currX, 0.5D, currZ);
/* 37 */         quaternionf.transformInverse(to);
/*    */         
/* 39 */         Rasterization3D.dda(from, to, (x, y, z) -> consumer.accept(x + centerX, y + centerY, z + centerZ));
/*    */ 
/*    */ 
/*    */         
/* 43 */         Vector3d temp = from;
/* 44 */         from = to;
/* 45 */         to = temp;
/*    */       } 
/*    */     } else {
/* 48 */       double[] lineSegments = new double[2 * (vertices + 1)];
/*    */       
/* 50 */       for (int a = 0; a <= vertices; a++) {
/* 51 */         double x = (float)Math.sin(a * Math.PI * 2.0D / vertices) * (radiusX + 0.5D);
/* 52 */         double z = (float)Math.cos(a * Math.PI * 2.0D / vertices) * (radiusZ + 0.5D);
/*    */         
/* 54 */         lineSegments[a * 2] = x;
/* 55 */         lineSegments[a * 2 + 1] = z;
/*    */       } 
/*    */       
/* 58 */       RasterizationHelper.planeCondition(center, diameterX, diameterZ, quaternionf, (x, y) -> { for (int i = 0; i < lineSegments.length - 2; i += 2) { double x1 = lineSegments[i]; double y1 = lineSegments[i + 1]; double x2 = lineSegments[i + 2]; double y2 = lineSegments[i + 3]; if ((x2 - x1) * (y - y1) - (y2 - y1) * (x - x1) > 0.0D) return false;  }  return true; }consumer);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\RegularPolygonRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */