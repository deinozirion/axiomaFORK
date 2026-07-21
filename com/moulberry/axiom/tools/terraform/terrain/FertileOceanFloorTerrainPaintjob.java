/*    */ package com.moulberry.axiom.tools.terraform.terrain;
/*    */ 
/*    */ import com.moulberry.axiom.noise.NoiseInterface;
/*    */ import com.moulberry.axiom.noise.SimplexNoise;
/*    */ import com.moulberry.axiom.noise.WorleyNoise;
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorPaintjob;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ public class FertileOceanFloorTerrainPaintjob implements ClentaminatorPaintjob {
/* 13 */   private static final class_2680 CLAY = class_2246.field_10460.method_9564();
/* 14 */   private static final class_2680 PACKED_MUD = class_2246.field_37556.method_9564();
/* 15 */   private static final class_2680 DIRT = class_2246.field_10566.method_9564();
/* 16 */   private static final class_2680 MUD = class_2246.field_37576.method_9564();
/* 17 */   private static final class_2680 COARSE_DIRT = class_2246.field_10253.method_9564();
/*    */   
/* 19 */   private final long seed = 817238123L;
/*    */   private final NoiseInterface worleyNoise;
/*    */   private final NoiseInterface mudNoise;
/*    */   private final NoiseInterface coarseDirtNoise;
/*    */   
/*    */   public FertileOceanFloorTerrainPaintjob() {
/* 25 */     Objects.requireNonNull(this); this.worleyNoise = (NoiseInterface)new WorleyNoise(817238123L, 1.0F, -1.0F, 0.75F, 0.25F);
/* 26 */     Objects.requireNonNull(this); this.mudNoise = (NoiseInterface)new WorleyNoise(817238123L + 1L, 1.0F, 1.0F, 0.0F, 0.0F);
/* 27 */     Objects.requireNonNull(this); this.coarseDirtNoise = (NoiseInterface)new SimplexNoise(817238123L + 2L);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2680 paint(class_1922 blockGetter, class_2680 current, int x, int y, int z) {
/* 32 */     float noise = this.worleyNoise.evaluate((x + 0.5D) / 20.0D, (y + 0.5D) / 20.0D, (z + 0.5D) / 20.0D);
/* 33 */     if (noise < 0.15D) {
/* 34 */       return CLAY;
/*    */     }
/* 36 */     if (noise < 0.4D) {
/* 37 */       float mudNoise = this.mudNoise.evaluate((x + 0.5D) / 16.0D, (y + 0.5D) / 16.0D, (z + 0.5D) / 16.0D);
/* 38 */       float threshold = 0.48F - noise * noise * 3.0F;
/* 39 */       if (mudNoise < threshold) {
/* 40 */         return MUD;
/*    */       }
/*    */     } 
/*    */     
/* 44 */     float coarseDirtNoise = this.coarseDirtNoise.evaluate((x + 0.5D) / 16.0D, (y + 0.5D) / 16.0D, (z + 0.5D) / 16.0D);
/* 45 */     if (coarseDirtNoise > 0.5D) {
/* 46 */       return COARSE_DIRT;
/*    */     }
/*    */     
/* 49 */     if (noise < 0.2D) {
/* 50 */       return PACKED_MUD;
/*    */     }
/* 52 */     return DIRT;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\terrain\FertileOceanFloorTerrainPaintjob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */