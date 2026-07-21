/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.ClientEvents;
/*    */ import java.util.function.Function;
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
/*    */ public class AxiomClientboundRedoHandshake
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 22 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:redo_handshake");
/*    */ 
/*    */   
/*    */   public AxiomClientboundRedoHandshake() {}
/*    */ 
/*    */   
/*    */   public AxiomClientboundRedoHandshake(class_2540 friendlyByteBuf) {}
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 32 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {}
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 41 */     ClientEvents.handshake();
/*    */   }
/*    */   
/*    */   public static void register() {
/* 45 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundRedoHandshake::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomClientboundRedoHandshake.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */