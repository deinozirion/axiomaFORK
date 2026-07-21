/*    */ package com.moulberry.axiom.rasterization;
/*    */ 
/*    */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*    */ import org.joml.Quaternionf;
/*    */ import org.joml.Vector3d;
/*    */ import org.joml.Vector3i;
/*    */ 
/*    */ 
/*    */ public class SpiralRasterization
/*    */ {
/*    */   public static void archimedean(Vector3i center, int diameterX, int diameterZ, float loops, Quaternionf quaternionf, TriIntConsumer consumer) {
/* 12 */     if (diameterX <= 0 || diameterZ <= 0)
/*    */       return; 
/* 14 */     int centerX = center.x;
/* 15 */     int centerY = center.y;
/* 16 */     int centerZ = center.z;
/*    */     
/* 18 */     double radiusX = (diameterX - 1) / 2.0D;
/* 19 */     double radiusZ = (diameterZ - 1) / 2.0D;
/*    */     
/* 21 */     double offsetX = radiusX % 1.0D + 0.5D;
/* 22 */     double offsetZ = radiusZ % 1.0D + 0.5D;
/*    */     
/* 24 */     Vector3d from = new Vector3d(offsetX, 0.5D, offsetZ);
/* 25 */     quaternionf.transformInverse(from);
/*    */     
/* 27 */     Vector3d to = new Vector3d();
/*    */     
/* 29 */     for (int a = 0; a <= 360.0F * loops; a++) {
/* 30 */       double amount = (a / 360.0F * loops);
/* 31 */       double currX = Math.sin(Math.toRadians(a)) * amount * (radiusX - 0.15D) + offsetX;
/* 32 */       double currZ = Math.cos(Math.toRadians(a)) * amount * (radiusZ - 0.15D) + offsetZ;
/*    */       
/* 34 */       to.set(currX, 0.5D, currZ);
/* 35 */       quaternionf.transformInverse(to);
/*    */       
/* 37 */       Rasterization3D.dda(from, to, (x, y, z) -> consumer.accept(x + centerX, y + centerY, z + centerZ));
/*    */ 
/*    */ 
/*    */       
/* 41 */       Vector3d temp = from;
/* 42 */       from = to;
/* 43 */       to = temp;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\SpiralRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */