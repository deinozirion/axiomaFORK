/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.world_modification.Dispatcher;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ public class AxiomClientboundUpdateAvailableDispatchSends
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 13 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:update_available_dispatch_sends");
/*    */   private final int add;
/*    */   private final int max;
/*    */   
/*    */   public AxiomClientboundUpdateAvailableDispatchSends(int add, int max) {
/* 18 */     this.add = add;
/* 19 */     this.max = max;
/*    */   }
/*    */   
/*    */   public AxiomClientboundUpdateAvailableDispatchSends(class_2540 friendlyByteBuf) {
/* 23 */     this.add = friendlyByteBuf.method_10816();
/* 24 */     this.max = friendlyByteBuf.method_10816();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 29 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 34 */     friendlyByteBuf.method_10804(this.add);
/* 35 */     friendlyByteBuf.method_10804(this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 40 */     Dispatcher.updateAvailableDispatchSends(this.add, this.max);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 44 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundUpdateAvailableDispatchSends::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundUpdateAvailableDispatchSends.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */