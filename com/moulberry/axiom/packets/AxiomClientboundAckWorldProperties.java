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
/*    */ public class AxiomClientboundAckWorldProperties
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 14 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:ack_world_properties");
/*    */   private final int updateId;
/*    */   
/*    */   public AxiomClientboundAckWorldProperties(int updateId) {
/* 18 */     this.updateId = updateId;
/*    */   }
/*    */   
/*    */   public AxiomClientboundAckWorldProperties(class_2540 friendlyByteBuf) {
/* 22 */     this.updateId = friendlyByteBuf.method_10816();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 27 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 32 */     friendlyByteBuf.method_10804(this.updateId);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 37 */     for (ClientWorldProperty<?> worldProperty : (Iterable<ClientWorldProperty<?>>)ClientWorldPropertiesRegistry.PROPERTY_MAP.values()) {
/* 38 */       worldProperty.ackChangesUpTo(this.updateId);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void register() {
/* 43 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundAckWorldProperties::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundAckWorldProperties.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */