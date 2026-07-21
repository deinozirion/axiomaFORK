/*    */ package com.moulberry.axiom.world_properties.client;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2960;
/*    */ 
/*    */ public class ClientWorldPropertySlider
/*    */   extends ClientWorldProperty<Integer> {
/*    */   private int min;
/*    */   private int max;
/*    */   
/*    */   public ClientWorldPropertySlider(class_2960 id, String name, boolean localizeName, Integer initialValue, int min, int max) {
/* 13 */     super(id, name, localizeName, initialValue);
/* 14 */     this.min = min;
/* 15 */     this.max = max;
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderImgui() {
/* 20 */     int localValue = getLocalValue().intValue();
/* 21 */     int[] wrapper = { localValue };
/* 22 */     ImGui.setNextItemWidth(ImGui.calcItemWidth() / 2.0F);
/* 23 */     if (ImGui.sliderInt(getLocalizedName(), wrapper, this.min, this.max) && 
/* 24 */       wrapper[0] != localValue) {
/* 25 */       changeLocalValue(Integer.valueOf(wrapper[0]));
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public WorldPropertyDataType<Integer> getType() {
/* 32 */     return WorldPropertyDataType.INTEGER;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\client\ClientWorldPropertySlider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */