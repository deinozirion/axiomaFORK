/*    */ package com.moulberry.axiom.world_properties.client;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3902;
/*    */ 
/*    */ public class ClientWorldPropertyButton
/*    */   extends ClientWorldProperty<class_3902> {
/*    */   public ClientWorldPropertyButton(class_2960 id, String name, boolean localizeName) {
/* 11 */     super(id, name, localizeName, class_3902.field_17274);
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderImgui() {
/* 16 */     if (ImGui.button(getLocalizedName())) {
/* 17 */       changeLocalValue(class_3902.field_17274);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public WorldPropertyDataType<class_3902> getType() {
/* 23 */     return WorldPropertyDataType.EMPTY;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\client\ClientWorldPropertyButton.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */