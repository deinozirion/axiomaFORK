/*    */ package com.moulberry.axiom.tools.terraform.terrain;
/*    */ 
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_5216;
/*    */ import net.minecraft.class_5819;
/*    */ import net.minecraft.class_6677;
/*    */ 
/*    */ public class GrassTerrainPaintjob
/*    */   extends SurfaceDistancePaintjob {
/* 12 */   private static final class_2680 GRASS_BLOCK = class_2246.field_10219.method_9564();
/* 13 */   private static final class_2680 DIRT = class_2246.field_10566.method_9564();
/* 14 */   private static final class_2680 STONE = class_2246.field_10340.method_9564();
/*    */   
/*    */   private final class_5216 surfaceNoise;
/*    */   
/*    */   public GrassTerrainPaintjob() {
/* 19 */     class_6677 class_6677 = new class_6677(0L);
/* 20 */     this.surfaceNoise = class_5216.method_31927((class_5819)class_6677, -6, new double[] { 1.0D, 1.0D, 1.0D });
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2680 paint(class_1922 blockGetter, class_2680 current, int x, int y, int z) {
/* 25 */     double dirtNoise = this.surfaceNoise.method_27406(x, 0.0D, z);
/* 26 */     int dirtHeight = Math.max(1, Math.min(10, (int)Math.round(dirtNoise * 2.75D + 2.8D)));
/*    */     
/* 28 */     int distance = getDistanceToSurface(blockGetter, x, y, z, dirtHeight + 1);
/*    */     
/* 30 */     if (distance == -1 || distance > dirtHeight + 1)
/* 31 */       return STONE; 
/* 32 */     if (distance <= 1) {
/* 33 */       return GRASS_BLOCK;
/*    */     }
/* 35 */     return DIRT;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\terrain\GrassTerrainPaintjob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */