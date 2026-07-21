/*    */ package com.moulberry.axiom.tools.terraform.terrain;
/*    */ 
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorPaintjob;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_5216;
/*    */ import net.minecraft.class_5819;
/*    */ import net.minecraft.class_6677;
/*    */ 
/*    */ public class SandTerrainPaintjob
/*    */   extends SurfaceDistancePaintjob {
/* 14 */   private static final class_2680 SAND = class_2246.field_10102.method_9564();
/* 15 */   private static final class_2680 SANDSTONE = class_2246.field_9979.method_9564();
/*    */   
/* 17 */   private final class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*    */   private final class_5216 surfaceNoise;
/*    */   
/*    */   public SandTerrainPaintjob() {
/* 21 */     class_6677 class_6677 = new class_6677(0L);
/* 22 */     this.surfaceNoise = class_5216.method_31927((class_5819)class_6677, -6, new double[] { 1.0D, 1.0D, 1.0D });
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2680 paint(class_1922 blockGetter, class_2680 current, int x, int y, int z) {
/* 27 */     class_2680 below = blockGetter.method_8320((class_2338)this.mutableBlockPos.method_10103(x, y - 1, z));
/* 28 */     if (!ClentaminatorPaintjob.isSolid(below)) {
/* 29 */       return SANDSTONE;
/*    */     }
/*    */     
/* 32 */     double sandNoise = this.surfaceNoise.method_27406(x, 0.0D, z);
/* 33 */     int sandHeight = Math.max(1, Math.min(10, (int)Math.round(sandNoise * 2.75D + 2.8D)));
/*    */     
/* 35 */     int distance = getDistanceToSurface(blockGetter, x, y, z, sandHeight + 1);
/*    */     
/* 37 */     if (distance == -1 || distance > sandHeight + 1) {
/* 38 */       return SANDSTONE;
/*    */     }
/* 40 */     return SAND;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\terrain\SandTerrainPaintjob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */