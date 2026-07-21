/*    */ package com.moulberry.axiom.tools.terraform.decoration;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.tools.terraform.ClentaminatorDecorationPlacer;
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
/*    */ public class Settings
/*    */   implements ClentaminatorSettings
/*    */ {
/* 30 */   private final float[] grassiness = new float[] { 0.5F };
/*    */   private boolean allowTallGrass = true;
/* 32 */   private CustomBlockState shortState = (CustomBlockState)class_2246.field_10479.method_9564();
/* 33 */   private CustomBlockState tallState = (CustomBlockState)class_2246.field_10214.method_9564();
/*    */ 
/*    */   
/*    */   public void displayImguiOptions() {
/* 37 */     ImGui.sliderFloat(AxiomI18n.get("axiom.tool.clentaminator.grassiness"), this.grassiness, 0.0F, 1.0F);
/* 38 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.clentaminator.allow_tall_grass"), this.allowTallGrass)) {
/* 39 */       this.allowTallGrass = !this.allowTallGrass;
/*    */     }
/*    */     
/* 42 */     GrassyDecorationPlacer.selectBlockWidget.setFilter(ClentaminatorDecorationPlacer.DECORATION_FILTER);
/* 43 */     this.shortState = ImGuiHelper.blockStateWidget(GrassyDecorationPlacer.selectBlockWidget, this.shortState, 
/* 44 */         AxiomI18n.get("axiom.tool.clentaminator.grass_block"), 0);
/* 45 */     if (this.allowTallGrass) {
/* 46 */       this.tallState = ImGuiHelper.blockStateWidget(GrassyDecorationPlacer.selectBlockWidget, this.tallState, 
/* 47 */           AxiomI18n.get("axiom.tool.clentaminator.tall_grass_block"), 1);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void writeSettings(class_2487 tag) {
/* 53 */     tag.method_10548("GrassGrassiness", this.grassiness[0]);
/* 54 */     tag.method_10556("GrassAllowTallGrass", this.allowTallGrass);
/* 55 */     tag.method_10582("GrassBlock", ServerCustomBlocks.serialize(this.shortState));
/* 56 */     tag.method_10582("GrassTallBlock", ServerCustomBlocks.serialize(this.tallState));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\decoration\GrassyDecorationPlacer$Settings.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */