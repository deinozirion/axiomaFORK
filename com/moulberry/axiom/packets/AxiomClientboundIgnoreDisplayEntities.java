/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import java.util.HashSet;
/*    */ import java.util.Set;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AxiomClientboundIgnoreDisplayEntities
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 18 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:ignore_display_entities");
/*    */   private final Set<UUID> ignoredEntities;
/*    */   
/*    */   public AxiomClientboundIgnoreDisplayEntities(Set<UUID> ignoredEntities) {
/* 22 */     this.ignoredEntities = Set.copyOf(ignoredEntities);
/*    */   }
/*    */   
/*    */   public AxiomClientboundIgnoreDisplayEntities(class_2540 friendlyByteBuf) {
/* 26 */     this.ignoredEntities = (Set<UUID>)friendlyByteBuf.method_34068(count -> new HashSet(Math.min(count, 65536)), buf -> buf.method_10790());
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 31 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 36 */     friendlyByteBuf.method_34062(this.ignoredEntities, (buf, uuid) -> buf.method_10797(uuid));
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 41 */     AxiomClient.ignoredDisplayEntities = this.ignoredEntities;
/*    */   }
/*    */   
/*    */   public static void register() {
/* 45 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundIgnoreDisplayEntities::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundIgnoreDisplayEntities.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */