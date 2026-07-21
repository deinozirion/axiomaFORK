/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
/*    */ import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
/*    */ import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_8710;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface AxiomServerboundPacket
/*    */   extends class_8710
/*    */ {
/*    */   public static final int API_VERSION = 9;
/*    */   
/*    */   class_2960 id();
/*    */   
/*    */   void write(class_2540 paramclass_2540);
/*    */   
/*    */   void handle(MinecraftServer paramMinecraftServer, class_3222 paramclass_3222);
/*    */   
/*    */   default void send() {
/* 34 */     ClientPlayNetworking.send(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static boolean canUseAxiom(class_3222 player, AxiomPermission axiomPermission) {
/* 43 */     return AxiomServer.canUseAxiom(player, axiomPermission);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   default class_8710.class_9154<? extends class_8710> method_56479() {
/* 49 */     return new class_8710.class_9154(id());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static <T extends AxiomServerboundPacket> void register(class_2960 identifier, Function<class_2540, T> decoder) {
/* 56 */     Objects.requireNonNull(decoder); PayloadTypeRegistry.playC2S().register(new class_8710.class_9154(identifier), class_8710.method_56484(AxiomServerboundPacket::write, decoder::apply));
/* 57 */     ServerPlayNetworking.registerGlobalReceiver(new class_8710.class_9154(identifier), (payload, context) -> payload.handle(context.player().method_5682(), context.player()));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundPacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */