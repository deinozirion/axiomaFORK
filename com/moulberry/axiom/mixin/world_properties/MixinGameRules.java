/*    */ package com.moulberry.axiom.mixin.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import com.moulberry.axiom.editor.EditorWarningType;
/*    */ import com.moulberry.axiom.packets.AxiomClientboundEditorWarning;
/*    */ import com.moulberry.axiom.packets.AxiomClientboundSetWorldProperty;
/*    */ import com.moulberry.axiom.world_properties.DefaultServerWorldProperties;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyDataType;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.class_1928;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_1928.class})
/*    */ public class MixinGameRules {
/*    */   @Shadow
/*    */   @Final
/*    */   private static Map<class_1928.class_4313<?>, class_1928.class_4314<?>> field_9197;
/*    */   
/*    */   @Inject(method = {"<clinit>"}, at = {@At("RETURN")})
/*    */   private static void staticInitEnd(CallbackInfo ci) {
/* 30 */     for (Iterator<Map.Entry<class_1928.class_4313<?>, class_1928.class_4314<?>>> iterator = field_9197.entrySet().iterator(); iterator.hasNext(); ) { Map.Entry<class_1928.class_4313<?>, class_1928.class_4314<?>> entry = iterator.next();
/* 31 */       if (entry.getKey() == class_1928.field_19390) {
/* 32 */         class_1928.class_4314<class_1928.class_4310> type = (class_1928.class_4314<class_1928.class_4310>)entry.getValue();
/* 33 */         BiConsumer<MinecraftServer, class_1928.class_4310> callback = type.field_19416;
/* 34 */         type.field_19416 = ((server, booleanValue) -> {
/*    */             callback.accept(server, booleanValue);
/*    */             AxiomClientboundSetWorldProperty packet = new AxiomClientboundSetWorldProperty(DefaultServerWorldProperties.MOB_SPAWNING, WorldPropertyDataType.BOOLEAN.getTypeId(), WorldPropertyDataType.BOOLEAN.serialize(Boolean.valueOf(booleanValue.method_20753())));
/*    */             for (class_3222 player : server.method_3760().method_14571()) {
/*    */               if (AxiomServer.canUseAxiom(player))
/*    */                 packet.send(player); 
/*    */             } 
/*    */           });
/*    */         continue;
/*    */       } 
/* 44 */       if (entry.getKey() == class_1928.field_19387) {
/* 45 */         class_1928.class_4314<class_1928.class_4310> type = (class_1928.class_4314<class_1928.class_4310>)entry.getValue();
/* 46 */         BiConsumer<MinecraftServer, class_1928.class_4310> callback = type.field_19416;
/* 47 */         type.field_19416 = ((server, booleanValue) -> {
/*    */             callback.accept(server, booleanValue);
/*    */             AxiomClientboundSetWorldProperty packet = new AxiomClientboundSetWorldProperty(DefaultServerWorldProperties.FIRE_TICK, WorldPropertyDataType.BOOLEAN.getTypeId(), WorldPropertyDataType.BOOLEAN.serialize(Boolean.valueOf(booleanValue.method_20753())));
/*    */             for (class_3222 player : server.method_3760().method_14571()) {
/*    */               if (AxiomServer.canUseAxiom(player))
/*    */                 packet.send(player); 
/*    */             } 
/*    */           });
/*    */         continue;
/*    */       } 
/* 57 */       if (entry.getKey() == class_1928.field_19399) {
/* 58 */         class_1928.class_4314<class_1928.class_4312> type = (class_1928.class_4314<class_1928.class_4312>)entry.getValue();
/* 59 */         BiConsumer<MinecraftServer, class_1928.class_4312> callback = type.field_19416;
/* 60 */         type.field_19416 = ((server, integerValue) -> {
/*    */             callback.accept(server, integerValue);
/*    */             AxiomClientboundSetWorldProperty packet = new AxiomClientboundSetWorldProperty(DefaultServerWorldProperties.RANDOM_TICK_SPEED, WorldPropertyDataType.INTEGER.getTypeId(), WorldPropertyDataType.INTEGER.serialize(Integer.valueOf(integerValue.method_20763())));
/*    */             for (class_3222 player : server.method_3760().method_14571()) {
/*    */               if (AxiomServer.canUseAxiom(player))
/*    */                 packet.send(player); 
/*    */             } 
/*    */           });
/*    */         continue;
/*    */       } 
/* 70 */       if (entry.getKey() == class_1928.field_19406) {
/* 71 */         class_1928.class_4314<class_1928.class_4310> type = (class_1928.class_4314<class_1928.class_4310>)entry.getValue();
/* 72 */         BiConsumer<MinecraftServer, class_1928.class_4310> callback = type.field_19416;
/* 73 */         type.field_19416 = ((server, booleanValue) -> {
/*    */             callback.accept(server, booleanValue);
/*    */             AxiomClientboundSetWorldProperty packet = new AxiomClientboundSetWorldProperty(DefaultServerWorldProperties.PAUSE_WEATHER, WorldPropertyDataType.BOOLEAN.getTypeId(), WorldPropertyDataType.BOOLEAN.serialize(Boolean.valueOf(!booleanValue.method_20753())));
/*    */             for (class_3222 player : server.method_3760().method_14571()) {
/*    */               if (AxiomServer.canUseAxiom(player))
/*    */                 packet.send(player); 
/*    */             } 
/*    */           });
/*    */         continue;
/*    */       } 
/* 83 */       if (entry.getKey() == class_1928.field_19402) {
/* 84 */         class_1928.class_4314<class_1928.class_4310> type = (class_1928.class_4314<class_1928.class_4310>)entry.getValue();
/* 85 */         BiConsumer<MinecraftServer, class_1928.class_4310> callback = type.field_19416;
/* 86 */         type.field_19416 = ((server, booleanValue) -> {
/*    */             callback.accept(server, booleanValue);
/*    */             AxiomClientboundEditorWarning packet = new AxiomClientboundEditorWarning(EditorWarningType.SPECTATORS_GENERATE_CHUNKS, !booleanValue.method_20753());
/*    */             for (class_3222 player : server.method_3760().method_14571()) {
/*    */               if (AxiomServer.canUseAxiom(player))
/*    */                 packet.send(player); 
/*    */             } 
/*    */           });
/*    */       }  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\world_properties\MixinGameRules.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */