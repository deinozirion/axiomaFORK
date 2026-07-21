/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.ServerPlayerExt;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AxiomServerboundSetNoPhysicalTrigger
/*    */   implements AxiomServerboundPacket
/*    */ {
/* 16 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:set_no_physical_trigger");
/*    */   private final boolean noPhysicalTrigger;
/*    */   
/*    */   public AxiomServerboundSetNoPhysicalTrigger(boolean noPhysicalTrigger) {
/* 20 */     this.noPhysicalTrigger = noPhysicalTrigger;
/*    */   }
/*    */   
/*    */   public AxiomServerboundSetNoPhysicalTrigger(class_2540 friendlyByteBuf) {
/* 24 */     this.noPhysicalTrigger = friendlyByteBuf.readBoolean();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 29 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 34 */     friendlyByteBuf.method_52964(this.noPhysicalTrigger);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 39 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.PLAYER_SETNOPHYSICALTRIGGER)) {
/*    */       return;
/*    */     }
/*    */     
/* 43 */     ((ServerPlayerExt)player).axiom$setNoPhysicalTrigger(this.noPhysicalTrigger);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 47 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundSetNoPhysicalTrigger::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSetNoPhysicalTrigger.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */