/*    */ package com.moulberry.axiom.tools.terraform;
/*    */ 
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import net.minecraft.class_2487;
/*    */ 
/*    */ public interface ClentaminatorSettings {
/*    */   void displayImguiOptions();
/*    */   
/*    */   void writeSettings(class_2487 paramclass_2487);
/*    */   
/*    */   default void displayImGuiOptionsWithBorder() {
/* 12 */     ImGuiHelper.setupBorder();
/* 13 */     displayImguiOptions();
/* 14 */     ImGuiHelper.finishBorder();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\terraform\ClentaminatorSettings.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */