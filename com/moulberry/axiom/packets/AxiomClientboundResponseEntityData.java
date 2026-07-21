/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.world_modification.Dispatcher;
/*    */ import java.util.Map;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2520;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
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
/*    */ public class AxiomClientboundResponseEntityData
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 28 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:response_entity_data");
/*    */   private final long id;
/*    */   private final boolean finished;
/*    */   private final Map<UUID, class_2487> entityData;
/*    */   
/*    */   public AxiomClientboundResponseEntityData(long id, boolean finished, Map<UUID, class_2487> entityData) {
/* 34 */     this.id = id;
/* 35 */     this.finished = finished;
/* 36 */     this.entityData = Map.copyOf(entityData);
/*    */   }
/*    */   
/*    */   public static AxiomClientboundResponseEntityData read(class_2540 friendlyByteBuf) {
/* 40 */     long id = friendlyByteBuf.readLong();
/* 41 */     boolean finished = friendlyByteBuf.readBoolean();
/* 42 */     Map<UUID, class_2487> entityData = friendlyByteBuf.method_34067(buf -> buf.method_10790(), buf -> buf.method_10798());
/* 43 */     return new AxiomClientboundResponseEntityData(id, finished, entityData);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 48 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 53 */     friendlyByteBuf.method_52974(this.id);
/* 54 */     friendlyByteBuf.method_52964(this.finished);
/* 55 */     friendlyByteBuf.method_34063(this.entityData, (buf, uuid) -> buf.method_10797(uuid), (buf, nbt) -> buf.method_10794((class_2520)nbt));
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 60 */     Dispatcher.finishRequestEntityData(this.id, this.finished, this.entityData);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 64 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundResponseEntityData::read);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundResponseEntityData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */