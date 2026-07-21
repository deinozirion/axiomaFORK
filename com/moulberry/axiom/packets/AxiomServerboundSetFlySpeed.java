/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundSetFlySpeed
/*    */   implements AxiomServerboundPacket {
/* 12 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:set_fly_speed");
/*    */   private final float flySpeed;
/*    */   
/*    */   public AxiomServerboundSetFlySpeed(float flySpeed) {
/* 16 */     this.flySpeed = flySpeed;
/*    */   }
/*    */   
/*    */   public AxiomServerboundSetFlySpeed(class_2540 friendlyByteBuf) {
/* 20 */     this.flySpeed = friendlyByteBuf.readFloat();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 25 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 30 */     friendlyByteBuf.method_52941(this.flySpeed);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 35 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.PLAYER_SPEED)) {
/*    */       return;
/*    */     }
/* 38 */     player.method_31549().method_7248(this.flySpeed);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 42 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundSetFlySpeed::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSetFlySpeed.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */