/*    */ package com.moulberry.axiom.rasterization;
/*    */ 
/*    */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*    */ import org.joml.Quaternionf;
/*    */ import org.joml.Vector3d;
/*    */ import org.joml.Vector3i;
/*    */ 
/*    */ 
/*    */ public class PlaneRasterization
/*    */ {
/*    */   public static void plane(Vector3i center, int diameterX, int diameterZ, boolean hollow, Quaternionf quaternionf, TriIntConsumer consumer) {
/* 12 */     if (diameterX <= 0 || diameterZ <= 0)
/*    */       return; 
/* 14 */     int centerX = center.x;
/* 15 */     int centerY = center.y;
/* 16 */     int centerZ = center.z;
/*    */     
/* 18 */     double radiusX = (diameterX - 1) / 2.0D;
/* 19 */     double radiusZ = (diameterZ - 1) / 2.0D;
/*    */     
/* 21 */     if (hollow) {
/* 22 */       double offsetX = radiusX % 1.0D + 0.5D;
/* 23 */       double offsetZ = radiusZ % 1.0D + 0.5D;
/*    */       
/* 25 */       Vector3d one = new Vector3d(-(radiusX - 0.15D) + offsetX, 0.5D, -(radiusZ - 0.15D) + offsetZ);
/* 26 */       quaternionf.transformInverse(one);
/* 27 */       Vector3d two = new Vector3d(-(radiusX - 0.15D) + offsetX, 0.5D, radiusZ - 0.15D + offsetZ);
/* 28 */       quaternionf.transformInverse(two);
/* 29 */       Vector3d three = new Vector3d(radiusX - 0.15D + offsetX, 0.5D, radiusZ - 0.15D + offsetZ);
/* 30 */       quaternionf.transformInverse(three);
/* 31 */       Vector3d four = new Vector3d(radiusX - 0.15D + offsetX, 0.5D, -(radiusZ - 0.15D) + offsetZ);
/* 32 */       quaternionf.transformInverse(four);
/*    */       
/* 34 */       TriIntConsumer offsetConsumer = (x, y, z) -> consumer.accept(x + centerX, y + centerY, z + centerZ);
/* 35 */       Rasterization3D.dda(one, two, offsetConsumer);
/* 36 */       Rasterization3D.dda(two, three, offsetConsumer);
/* 37 */       Rasterization3D.dda(three, four, offsetConsumer);
/* 38 */       Rasterization3D.dda(four, one, offsetConsumer);
/*    */     } else {
/* 40 */       RasterizationHelper.planeCondition(center, diameterX, diameterZ, quaternionf, (x, y) -> 
/* 41 */           (Math.abs(x) <= radiusX && Math.abs(y) <= radiusZ), consumer);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\PlaneRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */