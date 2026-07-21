/*    */ package com.moulberry.axiom.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldProperty;
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldPropertyTextbox;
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
/*    */   implements WorldPropertyWidgetType<String>
/*    */ {
/*    */   public WorldPropertyDataType<String> dataType() {
/* 68 */     return WorldPropertyDataType.STRING;
/*    */   }
/*    */ 
/*    */   
/*    */   public ClientWorldProperty<String> create(class_2960 id, String name, boolean localizeName, byte[] data) {
/* 73 */     return (ClientWorldProperty<String>)new ClientWorldPropertyTextbox(id, name, localizeName, dataType().deserialize(data));
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 78 */     friendlyByteBuf.method_10804(2);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\WorldPropertyWidgetType$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */