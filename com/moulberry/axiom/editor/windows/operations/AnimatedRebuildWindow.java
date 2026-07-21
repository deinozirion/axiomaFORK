/*    */ package com.moulberry.axiom.editor.windows.operations;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.operations.RebuildOperation;
/*    */ import imgui.ImGui;
/*    */ 
/*    */ public class AnimatedRebuildWindow
/*    */ {
/* 11 */   private static final float[] startDelay = new float[] { 0.5F };
/* 12 */   private static final float[] maxDelay = new float[] { 0.25F };
/* 13 */   private static final float[] airDelay = new float[] { 2.0F };
/* 14 */   private static final float[] sameBlockDelay = new float[] { 0.2F };
/* 15 */   private static final float[] differentBlockDelay = new float[] { 0.5F };
/* 16 */   private static final float[] randomExtraDelay = new float[] { 0.1F };
/* 17 */   private static final float[] horizontalDelayMultiplier = new float[] { 1.0F };
/* 18 */   private static final float[] verticalDelayMultiplier = new float[] { 1.0F };
/*    */   
/*    */   public static void render() {
/* 21 */     if (!EditorWindowType.ANIMATED_REBUILD.isOpen())
/*    */       return; 
/* 23 */     if (EditorWindowType.ANIMATED_REBUILD.begin("###AnimatedRebuild", true)) {
/* 24 */       ImGui.text("⚠ Ensure you create a backup of your build before using this operation on it");
/*    */       
/* 26 */       ImGuiHelper.separatorWithText("Parameters");
/*    */       
/* 28 */       ImGui.sliderFloat("Start Delay (Seconds)", startDelay, 0.0F, 2.0F);
/* 29 */       ImGui.sliderFloat("Max Delay (Seconds)", maxDelay, 0.0F, 2.0F);
/* 30 */       ImGui.sliderFloat("Air Block Delay (Seconds)", airDelay, 0.0F, 2.0F);
/* 31 */       ImGui.sliderFloat("Same Block Delay (Seconds)", sameBlockDelay, 0.0F, 2.0F);
/* 32 */       ImGui.sliderFloat("Different Block Delay (Seconds)", differentBlockDelay, 0.0F, 2.0F);
/* 33 */       ImGui.sliderFloat("Random Extra Delay (Seconds)", randomExtraDelay, 0.0F, 2.0F);
/* 34 */       ImGui.sliderFloat("Horizontal Multiplier", horizontalDelayMultiplier, 0.0F, 2.0F);
/* 35 */       ImGui.sliderFloat("Vertical Multiplier", verticalDelayMultiplier, 0.0F, 2.0F);
/*    */       
/* 37 */       ImGuiHelper.separatorWithText("Starting Point");
/* 38 */       ImGui.textWrapped("Place Structure Blocks to specify the starting points of the animation. If no Structure Blocks are present then the center is used instead");
/*    */       
/* 40 */       ImGuiHelper.separatorWithText("Presets");
/* 41 */       if (ImGui.button("Default")) {
/* 42 */         maxDelay[0] = 0.25F;
/* 43 */         airDelay[0] = 2.0F;
/* 44 */         sameBlockDelay[0] = 0.2F;
/* 45 */         differentBlockDelay[0] = 0.5F;
/* 46 */         randomExtraDelay[0] = 0.1F;
/* 47 */         horizontalDelayMultiplier[0] = 1.0F;
/* 48 */         verticalDelayMultiplier[0] = 1.0F;
/*    */       } 
/* 50 */       ImGui.sameLine();
/* 51 */       if (ImGui.button("Horizontal Sheets")) {
/* 52 */         maxDelay[0] = 1.0F;
/* 53 */         airDelay[0] = 1.0F;
/* 54 */         sameBlockDelay[0] = 1.0F;
/* 55 */         differentBlockDelay[0] = 1.0F;
/* 56 */         randomExtraDelay[0] = 0.0F;
/* 57 */         horizontalDelayMultiplier[0] = 0.0F;
/* 58 */         verticalDelayMultiplier[0] = 1.0F;
/*    */       } 
/* 60 */       ImGui.sameLine();
/* 61 */       if (ImGui.button("Very Random")) {
/* 62 */         maxDelay[0] = 0.25F;
/* 63 */         airDelay[0] = 0.5F;
/* 64 */         sameBlockDelay[0] = 0.1F;
/* 65 */         differentBlockDelay[0] = 0.2F;
/* 66 */         randomExtraDelay[0] = 2.0F;
/* 67 */         horizontalDelayMultiplier[0] = 1.0F;
/* 68 */         verticalDelayMultiplier[0] = 1.0F;
/*    */       } 
/*    */       
/* 71 */       ImGuiHelper.separatorWithText("Animated Rebuild");
/*    */       
/* 73 */       boolean disabled = Selection.getSelectionBuffer().isEmpty();
/*    */       
/* 75 */       if (disabled) ImGui.beginDisabled(); 
/* 76 */       if (ImGui.button("Do Animated Rebuild") && !disabled) {
/* 77 */         RebuildOperation.rebuild(new RebuildOperation.RebuildParameters(startDelay[0], maxDelay[0], airDelay[0], sameBlockDelay[0], differentBlockDelay[0], randomExtraDelay[0], horizontalDelayMultiplier[0], verticalDelayMultiplier[0]));
/*    */       }
/*    */       
/* 80 */       if (disabled) ImGui.endDisabled(); 
/*    */     } 
/* 82 */     EditorWindowType.ANIMATED_REBUILD.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\AnimatedRebuildWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */