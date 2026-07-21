/*    */ package com.moulberry.axiom.tools.terraform.decoration;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorSettings;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2487;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Settings
/*    */   implements ClentaminatorSettings
/*    */ {
/* 42 */   private CustomBlockState cropState = (CustomBlockState)class_2246.field_10293.method_9564();
/*    */   
/*    */   private boolean alwaysFullyGrown = false;
/*    */   
/*    */   public void displayImguiOptions() {
/* 47 */     CropsDecorationPlacer.selectBlockWidget.setFilter(CropsDecorationPlacer.cropsFilter);
/* 48 */     this.cropState = ImGuiHelper.blockStateWidget(CropsDecorationPlacer.selectBlockWidget, this.cropState, 
/* 49 */         AxiomI18n.get("axiom.tool.clentaminator.crop_type"), 0);
/*    */     
/* 51 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.clentaminator.fully_grown"), this.alwaysFullyGrown)) {
/* 52 */       this.alwaysFullyGrown = !this.alwaysFullyGrown;
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void writeSettings(class_2487 tag) {
/* 58 */     tag.method_10582("CropType", ServerCustomBlocks.serialize(this.cropState));
/* 59 */     tag.method_10556("CropAlwaysFullyGrown", this.alwaysFullyGrown);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\decoration\CropsDecorationPlacer$Settings.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */