/*    */ package com.moulberry.axiom.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldProperty;
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldPropertyCheckbox;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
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
/*    */ class null
/*    */   implements WorldPropertyWidgetType<Boolean>
/*    */ {
/*    */   public WorldPropertyDataType<Boolean> dataType() {
/* 32 */     return WorldPropertyDataType.BOOLEAN;
/*    */   }
/*    */ 
/*    */   
/*    */   public ClientWorldProperty<Boolean> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/* 37 */     return (ClientWorldProperty<Boolean>)new ClientWorldPropertyCheckbox(id, name, localizeName, dataType().deserialize(data));
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 42 */     friendlyByteBuf.method_10804(0);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\WorldPropertyWidgetType$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */