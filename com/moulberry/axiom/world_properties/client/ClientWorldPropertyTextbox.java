/*    */ package com.moulberry.axiom.world_properties.client;
/*    */ 
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import imgui.ImGui;
/*    */ import imgui.type.ImString;
/*    */ import net.minecraft.class_2960;
/*    */ 
/*    */ public class ClientWorldPropertyTextbox
/*    */   extends ClientWorldProperty<String>
/*    */ {
/*    */   public ClientWorldPropertyTextbox(class_2960 id, String name, boolean localizeName, String initialValue) {
/* 13 */     super(id, name, localizeName, initialValue);
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderImgui() {
/* 18 */     ImString imString = new ImString(getLocalValue(), 64);
/* 19 */     if (ImGui.inputText(getLocalizedName() + "###" + getLocalizedName(), imString, 32))
/*    */     {
/* 21 */       changeLocalValue(ImGuiHelper.getString(imString));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public WorldPropertyDataType<String> getType() {
/* 27 */     return WorldPropertyDataType.STRING;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\client\ClientWorldPropertyTextbox.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */