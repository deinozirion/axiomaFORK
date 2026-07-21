/*    */ package com.moulberry.axiom.world_properties.client;
/*    */ 
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.hooks.ClientLevelExt;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.integration.ServerIntegration;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3902;
/*    */ import net.minecraft.class_638;
/*    */ 
/*    */ public class ClientWorldPropertyTime
/*    */   extends ClientWorldProperty<class_3902> {
/*    */   public ClientWorldPropertyTime(class_2960 id, String name, boolean localizeName) {
/* 17 */     super(id, name, localizeName, class_3902.field_17274);
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderImgui() {
/* 22 */     class_638 level = (class_310.method_1551()).field_1687;
/* 23 */     if (level == null)
/*    */       return; 
/* 25 */     boolean isFrozen = ((ClientLevelExt)level).axiom$isTimeFrozen();
/* 26 */     if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.world_properties.freeze_time"), isFrozen)) {
/* 27 */       ServerIntegration.changeTimeFrozen(!isFrozen);
/*    */     }
/*    */     
/* 30 */     int currentTime = (int)(level.method_8532() % 24000L);
/* 31 */     int[] time = { currentTime };
/* 32 */     ImGui.sliderInt(getLocalizedName() + "##TimeSlider", time, 0, 24000);
/*    */     
/* 34 */     switch (ImGuiHelper.buttons(new String[] {
/* 35 */           AxiomI18n.get("axiom.editorui.window.world_properties.day"), 
/* 36 */           AxiomI18n.get("axiom.editorui.window.world_properties.noon"), 
/* 37 */           AxiomI18n.get("axiom.editorui.window.world_properties.night"), 
/* 38 */           AxiomI18n.get("axiom.editorui.window.world_properties.midnight") })) { case 0:
/* 39 */         time[0] = 1000; break;
/* 40 */       case 1: time[0] = 6000; break;
/* 41 */       case 2: time[0] = 13000; break;
/* 42 */       case 3: time[0] = 18000;
/*    */         break; }
/*    */ 
/*    */     
/* 46 */     if (time[0] != currentTime) {
/* 47 */       ServerIntegration.changeTime(time[0]);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public WorldPropertyDataType<class_3902> getType() {
/* 53 */     return WorldPropertyDataType.EMPTY;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\client\ClientWorldPropertyTime.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */