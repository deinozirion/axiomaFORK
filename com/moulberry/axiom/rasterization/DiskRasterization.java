/*    */ package com.moulberry.axiom.rasterization;
/*    */ 
/*    */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*    */ import org.joml.Quaternionf;
/*    */ import org.joml.Vector3d;
/*    */ import org.joml.Vector3i;
/*    */ 
/*    */ 
/*    */ public class DiskRasterization
/*    */ {
/*    */   public static void disk(Vector3i center, int diameterX, int diameterZ, boolean hollow, Quaternionf quaternionf, TriIntConsumer consumer) {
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
/* 25 */       Vector3d from = new Vector3d(offsetX, 0.5D, radiusZ - 0.15D + offsetZ);
/* 26 */       quaternionf.transformInverse(from);
/*    */       
/* 28 */       Vector3d to = new Vector3d();
/*    */       
/* 30 */       for (int a = 0; a <= 360; a++) {
/* 31 */         double currX = Math.sin(Math.toRadians(a)) * (radiusX - 0.15D) + offsetX;
/* 32 */         double currZ = Math.cos(Math.toRadians(a)) * (radiusZ - 0.15D) + offsetZ;
/*    */         
/* 34 */         to.set(currX, 0.5D, currZ);
/* 35 */         quaternionf.transformInverse(to);
/*    */         
/* 37 */         Rasterization3D.dda(from, to, (x, y, z) -> consumer.accept(x + centerX, y + centerY, z + centerZ));
/*    */ 
/*    */ 
/*    */         
/* 41 */         Vector3d temp = from;
/* 42 */         from = to;
/* 43 */         to = temp;
/*    */       } 
/*    */     } else {
/* 46 */       float invRadiusSqX = RasterizationHelper.calcInvRadiusSq((float)radiusX);
/* 47 */       float invRadiusSqZ = RasterizationHelper.calcInvRadiusSq((float)radiusZ);
/*    */       
/* 49 */       RasterizationHelper.planeCondition(center, diameterX, diameterZ, quaternionf, (x, y) -> (x * x * invRadiusSqX + y * y * invRadiusSqZ <= 1.0F), consumer);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\DiskRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */