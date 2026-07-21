/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.ClientEvents;
/*    */ import com.moulberry.axiom.hooks.MarkerEntityExt;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import com.moulberry.axiom.utils.ChatUtils;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_124;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_6335;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundMarkerNbtRequest
/*    */   implements AxiomServerboundPacket {
/* 21 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:marker_nbt_request");
/*    */   
/* 23 */   public static int REASON_COPY = 0;
/* 24 */   public static int REASON_RIGHT_CLICK = 1;
/*    */   
/*    */   private final UUID uuid;
/*    */   private final int reason;
/*    */   
/*    */   public AxiomServerboundMarkerNbtRequest(UUID uuid, int reason) {
/* 30 */     this.uuid = uuid;
/* 31 */     this.reason = reason;
/*    */   }
/*    */   
/*    */   public AxiomServerboundMarkerNbtRequest(class_2540 friendlyByteBuf) {
/* 35 */     this.uuid = friendlyByteBuf.method_10790();
/* 36 */     this.reason = friendlyByteBuf.method_10816();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 41 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 46 */     friendlyByteBuf.method_10797(this.uuid);
/* 47 */     friendlyByteBuf.method_10804(this.reason);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 52 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.ENTITY_REQUESTDATA)) {
/*    */       return;
/*    */     }
/*    */     
/* 56 */     class_3218 serverLevel = player.method_51469();
/*    */     
/* 58 */     class_1297 entity = serverLevel.method_14190(this.uuid);
/* 59 */     if (entity instanceof class_6335) { class_6335 marker = (class_6335)entity;
/* 60 */       (new AxiomClientboundMarkerNbtResponse(this.uuid, ((MarkerEntityExt)marker).axiom$getData())).send(player); }
/*    */   
/*    */   }
/*    */   
/*    */   public static void register() {
/* 65 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundMarkerNbtRequest::new);
/*    */   }
/*    */   
/* 68 */   private static final class_2561 UNSUPPORTED_MESSAGE = (class_2561)class_2561.method_43470("Server doesn't support (or doesn't allow) manipulating entities").method_27692(class_124.field_1061);
/*    */ 
/*    */   
/*    */   public void send() {
/* 72 */     if (!ClientEvents.serverSupportsProtocol(SupportedProtocol.MANIPULATE_ENTITY)) {
/* 73 */       ChatUtils.error(UNSUPPORTED_MESSAGE);
/*    */       return;
/*    */     } 
/* 76 */     super.send();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundMarkerNbtRequest.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */