/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.ClientEvents;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import com.moulberry.axiom.utils.ChatUtils;
/*    */ import java.util.List;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_124;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundDeleteEntity
/*    */   implements AxiomServerboundPacket
/*    */ {
/* 21 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:delete_entity");
/*    */   
/*    */   private final List<UUID> delete;
/*    */   
/*    */   public AxiomServerboundDeleteEntity(List<UUID> delete) {
/* 26 */     this.delete = List.copyOf(delete);
/*    */   }
/*    */   
/*    */   public AxiomServerboundDeleteEntity(class_2540 friendlyByteBuf) {
/* 30 */     this.delete = friendlyByteBuf.method_34066(buf -> buf.method_10790());
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 35 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 40 */     friendlyByteBuf.method_34062(this.delete, (buf, uuid) -> buf.method_10797(uuid));
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 45 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.ENTITY_DELETE)) {
/*    */       return;
/*    */     }
/*    */     
/* 49 */     class_3218 serverLevel = player.method_51469();
/*    */     
/* 51 */     for (UUID uuid : this.delete) {
/* 52 */       class_1297 entity = serverLevel.method_14190(uuid);
/* 53 */       if (entity == null || entity instanceof net.minecraft.class_1657 || entity.method_5703(e -> e instanceof net.minecraft.class_1657))
/*    */         continue; 
/* 55 */       entity.method_5650(class_1297.class_5529.field_26999);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void register() {
/* 60 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundDeleteEntity::new);
/*    */   }
/*    */   
/* 63 */   private static final class_2561 UNSUPPORTED_MESSAGE = (class_2561)class_2561.method_43470("Server doesn't support (or doesn't allow) deleting entities").method_27692(class_124.field_1061);
/*    */ 
/*    */   
/*    */   public void send() {
/* 67 */     if (!ClientEvents.serverSupportsProtocol(SupportedProtocol.DELETE_ENTITY)) {
/* 68 */       ChatUtils.error(UNSUPPORTED_MESSAGE);
/*    */       return;
/*    */     } 
/* 71 */     super.send();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundDeleteEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */