/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.marker.MarkerData;
/*    */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ 
/*    */ public class AxiomClientboundMarkerData
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 19 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:marker_data");
/*    */   
/*    */   public final List<MarkerData> entries;
/*    */   public final Set<UUID> removedMarkers;
/*    */   
/*    */   public AxiomClientboundMarkerData(List<MarkerData> entries, Set<UUID> removedMarkers) {
/* 25 */     this.entries = List.copyOf(entries);
/* 26 */     this.removedMarkers = Set.copyOf(removedMarkers);
/*    */   }
/*    */   
/*    */   public AxiomClientboundMarkerData(class_2540 friendlyByteBuf) {
/* 30 */     this.entries = friendlyByteBuf.method_34066(MarkerData::read);
/* 31 */     this.removedMarkers = (Set<UUID>)friendlyByteBuf.method_34068(java.util.HashSet::new, buf -> buf.method_10790());
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 36 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 41 */     friendlyByteBuf.method_34062(this.entries, MarkerData::write);
/* 42 */     friendlyByteBuf.method_34062(this.removedMarkers, (buf, uuid) -> buf.method_10797(uuid));
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 47 */     MarkerEntityManipulator.update(this);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 51 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundMarkerData::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundMarkerData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */