/*    */ package com.moulberry.axiom.tools.terraform.terrain;
/*    */ 
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorPaintjob;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ public abstract class SurfaceDistancePaintjob
/*    */   implements ClentaminatorPaintjob {
/* 10 */   private final class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getDistanceToSurface(class_1922 blockGetter, int x, int y, int z, int max) {
/* 16 */     for (int i = 0; i <= max; i++) {
/* 17 */       class_2680 block = blockGetter.method_8320((class_2338)this.mutableBlockPos.method_10103(x, y + i, z));
/* 18 */       if (!ClentaminatorPaintjob.isSolid(block)) {
/* 19 */         return i;
/*    */       }
/*    */     } 
/* 22 */     return -1;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\terrain\SurfaceDistancePaintjob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */