/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyCategory;
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldPropertiesRegistry;
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldProperty;
/*    */ import com.moulberry.axiom.world_properties.server.ServerWorldProperty;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ 
/*    */ public class AxiomClientboundRegisterWorldProperties
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 20 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:register_world_properties");
/*    */   private final LinkedHashMap<WorldPropertyCategory, List<ClientWorldProperty<?>>> clientProperties;
/*    */   private final LinkedHashMap<WorldPropertyCategory, List<ServerWorldProperty<?>>> serverProperties;
/*    */   
/*    */   public AxiomClientboundRegisterWorldProperties(LinkedHashMap<WorldPropertyCategory, List<ServerWorldProperty<?>>> properties) {
/* 25 */     this.serverProperties = new LinkedHashMap<>(properties);
/* 26 */     this.clientProperties = null;
/*    */   }
/*    */   
/*    */   public AxiomClientboundRegisterWorldProperties(class_2540 friendlyByteBuf) {
/* 30 */     int count = friendlyByteBuf.method_10816();
/*    */     
/* 32 */     this.clientProperties = new LinkedHashMap<>();
/*    */     
/* 34 */     for (int i = 0; i < count; i++) {
/* 35 */       WorldPropertyCategory category = WorldPropertyCategory.read(friendlyByteBuf);
/* 36 */       List<ClientWorldProperty<?>> properties = friendlyByteBuf.method_34066(ClientWorldProperty::read);
/* 37 */       this.clientProperties.put(category, properties);
/*    */     } 
/*    */     
/* 40 */     this.serverProperties = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 45 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 50 */     friendlyByteBuf.method_10804(this.serverProperties.size());
/*    */     
/* 52 */     for (Map.Entry<WorldPropertyCategory, List<ServerWorldProperty<?>>> entry : this.serverProperties.entrySet()) {
/* 53 */       ((WorldPropertyCategory)entry.getKey()).write(friendlyByteBuf);
/* 54 */       friendlyByteBuf.method_34062(entry.getValue(), (buf, p) -> p.write(buf));
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 60 */     ClientWorldPropertiesRegistry.loadAll(this.clientProperties);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 64 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundRegisterWorldProperties::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundRegisterWorldProperties.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */