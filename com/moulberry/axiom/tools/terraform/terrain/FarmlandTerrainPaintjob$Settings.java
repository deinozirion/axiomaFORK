/*    */ package com.moulberry.axiom.tools.terraform.terrain;
/*    */ 
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorSettings;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2487;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Settings
/*    */   implements ClentaminatorSettings
/*    */ {
/*    */   private boolean moistFarmland = false;
/*    */   
/*    */   public void displayImguiOptions() {
/* 19 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.clentaminator.moist_farmland"), this.moistFarmland)) {
/* 20 */       this.moistFarmland = !this.moistFarmland;
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void writeSettings(class_2487 tag) {
/* 26 */     tag.method_10556("FarmlandMoist", this.moistFarmland);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\terrain\FarmlandTerrainPaintjob$Settings.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */