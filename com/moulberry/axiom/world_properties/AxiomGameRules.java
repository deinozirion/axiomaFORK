/*    */ package com.moulberry.axiom.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import com.moulberry.axiom.hooks.ServerLevelExt;
/*    */ import com.moulberry.axiom.packets.AxiomClientboundSetWorldProperty;
/*    */ import com.moulberry.axiom.world_properties.server.ServerWorldPropertiesRegistry;
/*    */ import com.moulberry.axiom.world_properties.server.ServerWorldProperty;
/*    */ import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
/*    */ import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
/*    */ import net.minecraft.class_1928;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AxiomGameRules
/*    */ {
/*    */   public static class_1928.class_4313<class_1928.class_4310> RULE_DOBLOCKDROPS;
/*    */   public static class_1928.class_4313<class_1928.class_4310> RULE_DOBLOCKGRAVITY;
/*    */   public static class_1928.class_4313<class_1928.class_4310> RULE_DOTRAMPLEFARMLAND;
/*    */   public static class_1928.class_4313<class_1928.class_4310> RULE_PLAYERINVULNERABILITY;
/*    */   
/*    */   public static void register() {
/* 28 */     class_1928.class_4314<class_1928.class_4310> doBlockDrops = GameRuleFactory.createBooleanRule(true, (minecraftServer, booleanValue) -> {
/*    */           if (minecraftServer == null)
/*    */             return;  setBoolean(minecraftServer, DefaultServerWorldProperties.BLOCK_DROPS, booleanValue.method_20753());
/*    */         });
/* 32 */     RULE_DOBLOCKDROPS = GameRuleRegistry.register("axiomDoBlockDrops", class_1928.class_5198.field_24097, doBlockDrops);
/*    */     
/* 34 */     class_1928.class_4314<class_1928.class_4310> doBlockGravity = GameRuleFactory.createBooleanRule(true, (minecraftServer, booleanValue) -> {
/*    */           if (minecraftServer == null)
/*    */             return;  setBoolean(minecraftServer, DefaultServerWorldProperties.BLOCK_GRAVITY, booleanValue.method_20753());
/*    */         });
/* 38 */     RULE_DOBLOCKGRAVITY = GameRuleRegistry.register("axiomDoBlockGravity", class_1928.class_5198.field_24098, doBlockGravity);
/*    */     
/* 40 */     class_1928.class_4314<class_1928.class_4310> doTrampleFarmland = GameRuleFactory.createBooleanRule(true, (minecraftServer, booleanValue) -> {
/*    */           if (minecraftServer == null)
/*    */             return;  setBoolean(minecraftServer, DefaultServerWorldProperties.TRAMPLE_FARMLAND, booleanValue.method_20753());
/*    */         });
/* 44 */     RULE_DOTRAMPLEFARMLAND = GameRuleRegistry.register("axiomDoTrampleFarmland", class_1928.class_5198.field_24098, doTrampleFarmland);
/*    */     
/* 46 */     class_1928.class_4314<class_1928.class_4310> playerInvulnerability = GameRuleFactory.createBooleanRule(false, (minecraftServer, booleanValue) -> {
/*    */           if (minecraftServer == null)
/*    */             return;  setBoolean(minecraftServer, DefaultServerWorldProperties.PLAYER_INVULNERABILITY, booleanValue.method_20753());
/*    */         });
/* 50 */     RULE_PLAYERINVULNERABILITY = GameRuleRegistry.register("axiomPlayerInvulnerability", class_1928.class_5198.field_24094, playerInvulnerability);
/*    */   }
/*    */ 
/*    */   
/*    */   private static void setBoolean(MinecraftServer minecraftServer, class_2960 resourceLocation, boolean value) {
/* 55 */     for (class_3218 level : minecraftServer.method_3738()) {
/* 56 */       ServerWorldPropertiesRegistry propertiesRegistry = ((ServerLevelExt)level).axiom$getWorldProperties();
/* 57 */       ServerWorldProperty<?> property = (ServerWorldProperty)propertiesRegistry.propertyMap.get(resourceLocation);
/* 58 */       property.setValue(Boolean.valueOf(value));
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 63 */     AxiomClientboundSetWorldProperty packet = new AxiomClientboundSetWorldProperty(resourceLocation, WorldPropertyDataType.BOOLEAN.getTypeId(), WorldPropertyDataType.BOOLEAN.serialize(Boolean.valueOf(value)));
/* 64 */     for (class_3222 player : minecraftServer.method_3760().method_14571()) {
/* 65 */       if (AxiomServer.canUseAxiom(player))
/* 66 */         packet.send(player); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_properties\AxiomGameRules.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */