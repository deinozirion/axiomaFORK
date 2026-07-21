/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2520;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ public class AxiomClientboundMarkerNbtResponse
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 16 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:marker_nbt_response");
/*    */   
/*    */   public final UUID uuid;
/*    */   public final class_2487 data;
/*    */   
/*    */   public AxiomClientboundMarkerNbtResponse(UUID uuid, class_2487 data) {
/* 22 */     this.uuid = uuid;
/* 23 */     this.data = data.method_10553();
/*    */   }
/*    */   
/*    */   public AxiomClientboundMarkerNbtResponse(class_2540 friendlyByteBuf) {
/* 27 */     this.uuid = friendlyByteBuf.method_10790();
/* 28 */     this.data = friendlyByteBuf.method_10798();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 33 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 38 */     friendlyByteBuf.method_10797(this.uuid);
/* 39 */     friendlyByteBuf.method_10794((class_2520)this.data);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 44 */     MarkerEntityManipulator.receivedNbtData(this.uuid, this.data);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 48 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundMarkerNbtResponse::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundMarkerNbtResponse.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */