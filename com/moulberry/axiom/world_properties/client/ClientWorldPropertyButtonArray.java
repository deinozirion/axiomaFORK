/*    */ package com.moulberry.axiom.world_properties.client;
/*    */ 
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_2960;
/*    */ 
/*    */ public class ClientWorldPropertyButtonArray
/*    */   extends ClientWorldProperty<Integer>
/*    */ {
/*    */   private final List<String> otherButtons;
/*    */   
/*    */   public ClientWorldPropertyButtonArray(class_2960 id, String name, boolean localizeName, List<String> otherButtons) {
/* 15 */     super(id, name, localizeName, Integer.valueOf(0));
/* 16 */     this.otherButtons = otherButtons;
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderImgui() {
/* 21 */     String[] array = new String[this.otherButtons.size() + 1];
/* 22 */     array[0] = getLocalizedName();
/* 23 */     for (int i = 0; i < this.otherButtons.size(); i++) {
/* 24 */       array[i + 1] = this.localizeName ? AxiomI18n.get(this.otherButtons.get(i)) : this.otherButtons.get(i);
/*    */     }
/*    */     
/* 27 */     int pressed = ImGuiHelper.buttons(array);
/* 28 */     if (pressed >= 0) {
/* 29 */       changeLocalValue(Integer.valueOf(pressed));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public WorldPropertyDataType<Integer> getType() {
/* 35 */     return WorldPropertyDataType.INTEGER;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\client\ClientWorldPropertyButtonArray.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */