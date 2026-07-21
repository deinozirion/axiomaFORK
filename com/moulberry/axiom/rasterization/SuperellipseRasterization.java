/*    */ package com.moulberry.axiom.rasterization;
/*    */ 
/*    */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*    */ import org.joml.Quaternionf;
/*    */ import org.joml.Vector3d;
/*    */ import org.joml.Vector3i;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SuperellipseRasterization
/*    */ {
/*    */   public static void superellipse(Vector3i center, int diameterX, int diameterZ, boolean hollow, float exponent, Quaternionf quaternionf, TriIntConsumer consumer) {
/* 13 */     if (diameterX <= 0 || diameterZ <= 0)
/*    */       return; 
/* 15 */     int centerX = center.x;
/* 16 */     int centerY = center.y;
/* 17 */     int centerZ = center.z;
/*    */     
/* 19 */     double radiusX = (diameterX - 1) / 2.0D;
/* 20 */     double radiusZ = (diameterZ - 1) / 2.0D;
/*    */     
/* 22 */     if (hollow) {
/* 23 */       double offsetX = radiusX % 1.0D + 0.5D;
/* 24 */       double offsetZ = radiusZ % 1.0D + 0.5D;
/*    */       
/* 26 */       double invRadiusX = 1.0D / (float)Math.pow(radiusX - 0.15D, exponent);
/* 27 */       double invRadiusZ = 1.0D / (float)Math.pow(radiusZ - 0.15D, exponent);
/* 28 */       if (!Double.isFinite(invRadiusX)) invRadiusX = Double.MAX_VALUE; 
/* 29 */       if (!Double.isFinite(invRadiusZ)) invRadiusZ = Double.MAX_VALUE;
/*    */       
/* 31 */       Vector3d from = new Vector3d(offsetX, 0.5D, radiusZ - 0.15000000596046448D + offsetZ);
/* 32 */       quaternionf.transformInverse(from);
/*    */       
/* 34 */       Vector3d to = new Vector3d();
/*    */       
/* 36 */       for (int a = 0; a <= 360; a++) {
/* 37 */         double currX = Math.sin(Math.toRadians(a)) * (radiusX - 0.15D);
/* 38 */         double currZ = Math.cos(Math.toRadians(a)) * (radiusZ - 0.15D);
/*    */         
/* 40 */         double rxPow = Math.pow(Math.abs(currX), exponent);
/* 41 */         double rzPow = Math.pow(Math.abs(currZ), exponent);
/*    */         
/* 43 */         double factor = rxPow * invRadiusX + rzPow * invRadiusZ;
/* 44 */         double invFactor = Math.pow(1.0D / factor, (1.0F / exponent));
/*    */         
/* 46 */         currX *= invFactor;
/* 47 */         currZ *= invFactor;
/*    */         
/* 49 */         to.set(currX + offsetX, 0.5D, currZ + offsetZ);
/* 50 */         quaternionf.transformInverse(to);
/*    */         
/* 52 */         Rasterization3D.dda(from, to, (x, y, z) -> consumer.accept(x + centerX, y + centerY, z + centerZ));
/*    */ 
/*    */ 
/*    */         
/* 56 */         Vector3d temp = from;
/* 57 */         from = to;
/* 58 */         to = temp;
/*    */       } 
/*    */     } else {
/* 61 */       int powLutSize = Math.max((int)Math.ceil(radiusX), (int)Math.ceil(radiusZ)) * 10;
/* 62 */       float[] powLookup = new float[powLutSize];
/*    */       
/* 64 */       for (int i = 0; i < powLookup.length; i++) {
/* 65 */         powLookup[i] = (float)Math.pow((i / 10.0F), exponent);
/*    */       }
/*    */       
/* 68 */       float invRadiusX = 1.0F / (float)Math.pow(radiusX + 0.5D, exponent);
/* 69 */       float invRadiusZ = 1.0F / (float)Math.pow(radiusZ + 0.5D, exponent);
/* 70 */       if (!Float.isFinite(invRadiusX)) invRadiusX = Float.MAX_VALUE; 
/* 71 */       if (!Float.isFinite(invRadiusZ)) invRadiusZ = Float.MAX_VALUE;
/*    */       
/* 73 */       float invRadiusXF = invRadiusX;
/* 74 */       float invRadiusZF = invRadiusZ;
/*    */       
/* 76 */       RasterizationHelper.planeCondition(center, diameterX, diameterZ, quaternionf, (rx, rz) -> { int rxPowIndex = (int)Math.abs(rx * 10.0F); int rzPowIndex = (int)Math.abs(rz * 10.0F); if (rxPowIndex >= powLutSize) return false;  if (rzPowIndex >= powLutSize) return false;  float rxPow = powLookup[rxPowIndex]; float rzPow = powLookup[rzPowIndex]; return (rxPow * invRadiusXF + rzPow * invRadiusZF <= 1.0F); }consumer);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\SuperellipseRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */