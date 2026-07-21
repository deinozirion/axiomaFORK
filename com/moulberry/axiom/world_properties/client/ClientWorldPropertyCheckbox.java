/*    */ package com.moulberry.axiom.world_properties.client;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2960;
/*    */ 
/*    */ public class ClientWorldPropertyCheckbox
/*    */   extends ClientWorldProperty<Boolean> {
/*    */   public ClientWorldPropertyCheckbox(class_2960 id, String name, boolean localizeName, Boolean initialValue) {
/* 10 */     super(id, name, localizeName, initialValue);
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderImgui() {
/* 15 */     if (ImGui.checkbox(getLocalizedName(), getLocalValue().booleanValue())) {
/* 16 */       changeLocalValue(Boolean.valueOf(!getLocalValue().booleanValue()));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public WorldPropertyDataType<Boolean> getType() {
/* 22 */     return WorldPropertyDataType.BOOLEAN;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\client\ClientWorldPropertyCheckbox.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */