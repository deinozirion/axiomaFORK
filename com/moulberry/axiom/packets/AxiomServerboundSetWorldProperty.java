/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.ServerGamePacketListenerImplExt;
/*    */ import com.moulberry.axiom.hooks.ServerLevelExt;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import com.moulberry.axiom.world_properties.server.ServerWorldPropertiesRegistry;
/*    */ import com.moulberry.axiom.world_properties.server.ServerWorldProperty;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundSetWorldProperty
/*    */   implements AxiomServerboundPacket {
/* 17 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:set_world_property");
/*    */   private final class_2960 id;
/*    */   private final int type;
/*    */   private final byte[] bytes;
/*    */   private final int updateId;
/*    */   
/*    */   public AxiomServerboundSetWorldProperty(class_2960 id, int type, byte[] bytes, int updateId) {
/* 24 */     this.id = id;
/* 25 */     this.type = type;
/* 26 */     this.bytes = bytes;
/* 27 */     this.updateId = updateId;
/*    */   }
/*    */   
/*    */   public AxiomServerboundSetWorldProperty(class_2540 friendlyByteBuf) {
/* 31 */     this.id = friendlyByteBuf.method_10810();
/* 32 */     this.type = friendlyByteBuf.method_10816();
/* 33 */     this.bytes = friendlyByteBuf.method_10795();
/* 34 */     this.updateId = friendlyByteBuf.method_10816();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 39 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 44 */     friendlyByteBuf.method_10812(this.id);
/* 45 */     friendlyByteBuf.method_10804(this.type);
/* 46 */     friendlyByteBuf.method_10813(this.bytes);
/* 47 */     friendlyByteBuf.method_10804(this.updateId);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 52 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.WORLD_PROPERTY)) {
/*    */       return;
/*    */     }
/*    */     
/* 56 */     class_3218 serverLevel = player.method_51469();
/* 57 */     ServerWorldPropertiesRegistry properties = ((ServerLevelExt)serverLevel).axiom$getWorldProperties();
/*    */     
/* 59 */     ServerWorldProperty<?> property = (ServerWorldProperty)properties.propertyMap.get(this.id);
/* 60 */     if (property != null && property.getType().getTypeId() == this.type) {
/* 61 */       property.update(serverLevel, this.bytes);
/*    */     }
/*    */     
/* 64 */     ((ServerGamePacketListenerImplExt)player.field_13987).ackWorldPropertiesUpTo(this.updateId);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 68 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundSetWorldProperty::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSetWorldProperty.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */