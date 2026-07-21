/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldPropertiesRegistry;
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldProperty;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ public class AxiomClientboundSetWorldProperty
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 14 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:set_world_property");
/*    */   private final class_2960 id;
/*    */   private final int type;
/*    */   private final byte[] bytes;
/*    */   
/*    */   public AxiomClientboundSetWorldProperty(class_2960 id, int type, byte[] bytes) {
/* 20 */     this.id = id;
/* 21 */     this.type = type;
/* 22 */     this.bytes = bytes;
/*    */   }
/*    */   
/*    */   public AxiomClientboundSetWorldProperty(class_2540 friendlyByteBuf) {
/* 26 */     this.id = friendlyByteBuf.method_10810();
/* 27 */     this.type = friendlyByteBuf.method_10816();
/* 28 */     this.bytes = friendlyByteBuf.method_10795();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 33 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 38 */     friendlyByteBuf.method_10812(this.id);
/* 39 */     friendlyByteBuf.method_10804(this.type);
/* 40 */     friendlyByteBuf.method_10813(this.bytes);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 45 */     ClientWorldProperty<?> worldProperty = (ClientWorldProperty)ClientWorldPropertiesRegistry.PROPERTY_MAP.get(this.id);
/* 46 */     if (worldProperty != null && worldProperty.getType().getTypeId() == this.type) {
/* 47 */       worldProperty.setRemoteValue(this.bytes);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void register() {
/* 52 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundSetWorldProperty::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundSetWorldProperty.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */