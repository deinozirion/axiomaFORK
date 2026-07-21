/*    */ package com.moulberry.axiom.tools.distort;
/*    */ 
/*    */ import com.moulberry.axiom.noise.NoiseHelper;
/*    */ import net.minecraft.class_243;
/*    */ 
/*    */ public class NoiseVectorField
/*    */ {
/*    */   private final int seed;
/*    */   
/*    */   public NoiseVectorField(long seed) {
/* 11 */     this.seed = Long.hashCode(seed);
/*    */   }
/*    */   
/*    */   public class_243 evaluate(double x, double y, double z) {
/* 15 */     double floorX = Math.floor(x);
/* 16 */     double floorY = Math.floor(y);
/* 17 */     double floorZ = Math.floor(z);
/* 18 */     int cellX = (int)floorX;
/* 19 */     int cellY = (int)floorY;
/* 20 */     int cellZ = (int)floorZ;
/* 21 */     float fracX = (float)(x - floorX);
/* 22 */     float fracY = (float)(y - floorY);
/* 23 */     float fracZ = (float)(z - floorZ);
/*    */     
/* 25 */     int xPrimed = (cellX - 1) * 501125321;
/* 26 */     int yPrimedBase = (cellY - 1) * 1136930381;
/* 27 */     int zPrimedBase = (cellZ - 1) * 1720413743;
/*    */     
/* 29 */     float totalX = 0.0F;
/* 30 */     float totalY = 0.0F;
/* 31 */     float totalZ = 0.0F;
/*    */     
/* 33 */     for (int xo = -1; xo <= 1; xo++) {
/* 34 */       int yPrimed = yPrimedBase;
/*    */       
/* 36 */       for (int yo = -1; yo <= 1; yo++) {
/* 37 */         int zPrimed = zPrimedBase;
/*    */         
/* 39 */         for (int zo = -1; zo <= 1; zo++) {
/* 40 */           int hash = NoiseHelper.hash(this.seed, xPrimed, yPrimed, zPrimed);
/* 41 */           int idx = hash & 0x3FC;
/*    */           
/* 43 */           double rx = NoiseHelper.RAND_VECS_3D[idx];
/* 44 */           double ry = NoiseHelper.RAND_VECS_3D[idx | 0x1];
/* 45 */           double rz = NoiseHelper.RAND_VECS_3D[idx | 0x2];
/*    */           
/* 47 */           rx += 0.3141592653589793D * xPrimed;
/* 48 */           ry += 0.2718281828459045D * yPrimed;
/* 49 */           rz += 0.4142135623730951D * zPrimed;
/* 50 */           rx -= Math.floor(rx);
/* 51 */           ry -= Math.floor(ry);
/* 52 */           rz -= Math.floor(rz);
/*    */ 
/*    */ 
/*    */           
/* 56 */           float offsetX = Math.min(1.0F, Math.abs(xo - fracX + 0.5F));
/* 57 */           float offsetY = Math.min(1.0F, Math.abs(yo - fracY + 0.5F));
/* 58 */           float offsetZ = Math.min(1.0F, Math.abs(zo - fracZ + 0.5F));
/*    */           
/* 60 */           float weight = (1.0F - offsetX) * (1.0F - offsetY) * (1.0F - offsetZ);
/*    */           
/* 62 */           totalX = (float)(totalX + (rx * 2.0D - 1.0D) * weight);
/* 63 */           totalY = (float)(totalY + (ry * 2.0D - 1.0D) * weight);
/* 64 */           totalZ = (float)(totalZ + (rz * 2.0D - 1.0D) * weight);
/*    */           
/* 66 */           zPrimed += 1720413743;
/*    */         } 
/*    */         
/* 69 */         yPrimed += 1136930381;
/*    */       } 
/*    */       
/* 72 */       xPrimed += 501125321;
/*    */     } 
/*    */     
/* 75 */     float totalSq = totalX * totalX + totalY * totalY + totalZ * totalZ;
/* 76 */     if (totalSq == 0.0F) {
/* 77 */       return new class_243(0.0D, 1.0D, 0.0D);
/*    */     }
/* 79 */     float total = (float)Math.sqrt(totalSq);
/* 80 */     return new class_243((totalX / total), (totalY / total), (totalZ / total));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\distort\NoiseVectorField.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */