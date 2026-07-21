/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.ClientEvents;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.fabricmc.api.EnvType;
/*    */ import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
/*    */ import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
/*    */ import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
/*    */ import net.fabricmc.loader.api.FabricLoader;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_5455;
/*    */ import net.minecraft.class_8710;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface AxiomClientboundPacket
/*    */   extends class_8710
/*    */ {
/*    */   public static final int API_VERSION = 9;
/*    */   
/*    */   class_2960 packetIdentifier();
/*    */   
/*    */   void write(class_2540 paramclass_2540);
/*    */   
/*    */   void handle(class_310 paramclass_310, class_5455 paramclass_5455);
/*    */   
/*    */   default void send(class_3222 player) {
/* 35 */     ServerPlayNetworking.send(player, this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default class_8710.class_9154<? extends class_8710> method_56479() {
/* 46 */     return new class_8710.class_9154(packetIdentifier());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static <T extends AxiomClientboundPacket> void register(class_2960 identifier, Function<class_2540, T> decoder) {
/* 53 */     Objects.requireNonNull(decoder); PayloadTypeRegistry.playS2C().register(new class_8710.class_9154(identifier), class_8710.method_56484(AxiomClientboundPacket::write, decoder::apply));
/* 54 */     if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
/* 55 */       ClientPlayNetworking.registerGlobalReceiver(new class_8710.class_9154(identifier), (payload, context) -> ClientEvents.clientboundPackets.add(payload)); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundPacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */