/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_1934;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundSetGameMode
/*    */   implements AxiomServerboundPacket {
/* 13 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:set_gamemode");
/*    */   private final class_1934 gameType;
/*    */   
/*    */   public AxiomServerboundSetGameMode(class_1934 gameType) {
/* 17 */     this.gameType = gameType;
/*    */   }
/*    */   
/*    */   public AxiomServerboundSetGameMode(class_2540 friendlyByteBuf) {
/* 21 */     this.gameType = class_1934.method_8384(friendlyByteBuf.readByte());
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 26 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 31 */     friendlyByteBuf.method_52997(this.gameType.method_8379());
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 36 */     switch (this.gameType) { case field_9215: 
/*    */       case field_9220: 
/*    */       case field_9216: 
/*    */       case field_9219: 
/*    */       default:
/* 41 */         break; }  AxiomPermission permission = AxiomPermission.PLAYER_GAMEMODE;
/*    */ 
/*    */     
/* 44 */     if (!AxiomServerboundPacket.canUseAxiom(player, permission)) {
/*    */       return;
/*    */     }
/*    */     
/* 48 */     player.method_7336(this.gameType);
/*    */   }
/*    */   
/*    */   public static void register() {
/* 52 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundSetGameMode::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSetGameMode.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */