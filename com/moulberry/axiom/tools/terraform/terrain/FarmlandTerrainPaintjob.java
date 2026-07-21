/*    */ package com.moulberry.axiom.tools.terraform.terrain;
/*    */ 
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorSettings;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2741;
/*    */ import net.minecraft.class_2769;
/*    */ 
/*    */ public class FarmlandTerrainPaintjob
/*    */   extends SurfaceDistancePaintjob {
/*    */   public static class Settings implements ClentaminatorSettings {
/*    */     private boolean moistFarmland = false;
/*    */     
/*    */     public void displayImguiOptions() {
/* 19 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.clentaminator.moist_farmland"), this.moistFarmland)) {
/* 20 */         this.moistFarmland = !this.moistFarmland;
/*    */       }
/*    */     }
/*    */ 
/*    */     
/*    */     public void writeSettings(class_2487 tag) {
/* 26 */       tag.method_10556("FarmlandMoist", this.moistFarmland);
/*    */     }
/*    */   }
/*    */   
/* 30 */   private static final class_2680 DIRT = class_2246.field_10566.method_9564();
/* 31 */   private static final class_2680 MOIST = (class_2680)class_2246.field_10362.method_9564().method_11657((class_2769)class_2741.field_12510, Integer.valueOf(7));
/* 32 */   private static final class_2680 DRY = (class_2680)class_2246.field_10362.method_9564().method_11657((class_2769)class_2741.field_12510, Integer.valueOf(0));
/*    */   
/*    */   private final boolean moistFarmland;
/*    */   
/*    */   public FarmlandTerrainPaintjob(Settings settings) {
/* 37 */     this.moistFarmland = settings.moistFarmland;
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2680 paint(class_1922 blockGetter, class_2680 current, int x, int y, int z) {
/* 42 */     int distance = getDistanceToSurface(blockGetter, x, y, z, 2);
/*    */     
/* 44 */     class_2680 farmland = this.moistFarmland ? MOIST : DRY;
/*    */     
/* 46 */     if (distance == 1)
/* 47 */       return farmland; 
/* 48 */     if (distance == 2) {
/* 49 */       return DIRT;
/*    */     }
/* 51 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\terrain\FarmlandTerrainPaintjob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */