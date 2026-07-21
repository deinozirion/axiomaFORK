/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_5321;
/*    */ import net.minecraft.class_7924;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundTeleport
/*    */   implements AxiomServerboundPacket
/*    */ {
/* 18 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:teleport");
/*    */   private final class_5321<class_1937> world;
/*    */   private final double x;
/*    */   private final double y;
/*    */   private final double z;
/*    */   private final float yRot;
/*    */   private final float xRot;
/*    */   
/*    */   public AxiomServerboundTeleport(class_5321<class_1937> world, double x, double y, double z, float yRot, float xRot) {
/* 27 */     this.world = world;
/* 28 */     this.x = x;
/* 29 */     this.y = y;
/* 30 */     this.z = z;
/* 31 */     this.yRot = yRot;
/* 32 */     this.xRot = xRot;
/*    */   }
/*    */   
/*    */   public AxiomServerboundTeleport(class_2540 friendlyByteBuf) {
/* 36 */     this.world = friendlyByteBuf.method_44112(class_7924.field_41223);
/* 37 */     this.x = friendlyByteBuf.readDouble();
/* 38 */     this.y = friendlyByteBuf.readDouble();
/* 39 */     this.z = friendlyByteBuf.readDouble();
/* 40 */     this.yRot = friendlyByteBuf.readFloat();
/* 41 */     this.xRot = friendlyByteBuf.readFloat();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 46 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 51 */     friendlyByteBuf.method_44116(this.world);
/* 52 */     friendlyByteBuf.method_52940(this.x);
/* 53 */     friendlyByteBuf.method_52940(this.y);
/* 54 */     friendlyByteBuf.method_52940(this.z);
/* 55 */     friendlyByteBuf.method_52941(this.yRot);
/* 56 */     friendlyByteBuf.method_52941(this.xRot);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 61 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.PLAYER_TELEPORT)) {
/*    */       return;
/*    */     }
/*    */     
/* 65 */     class_3218 level = server.method_3847(this.world);
/* 66 */     if (level != null) {
/* 67 */       player.method_48105(level, this.x, this.y, this.z, Set.of(), this.yRot, this.xRot, true);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void register() {
/* 72 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundTeleport::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundTeleport.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */