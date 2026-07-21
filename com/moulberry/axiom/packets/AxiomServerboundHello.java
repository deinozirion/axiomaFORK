/*    */ package com.moulberry.axiom.packets;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import com.moulberry.axiom.blueprint.ServerBlueprintManager;
/*    */ import com.moulberry.axiom.editor.EditorWarningType;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import com.moulberry.axiom.utils.DFUHelper;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_155;
/*    */ import net.minecraft.class_1928;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AxiomServerboundHello
/*    */   implements AxiomServerboundPacket
/*    */ {
/* 27 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:hello");
/*    */   private final int apiVersion;
/*    */   private final int dataVersion;
/*    */   private final int protocolVersion;
/*    */   
/*    */   public AxiomServerboundHello(int apiVersion, int dataVersion, int protocolVersion) {
/* 33 */     this.apiVersion = apiVersion;
/* 34 */     this.dataVersion = dataVersion;
/* 35 */     this.protocolVersion = protocolVersion;
/*    */   }
/*    */   
/*    */   public AxiomServerboundHello(class_2540 friendlyByteBuf) {
/* 39 */     this.apiVersion = friendlyByteBuf.method_10816();
/* 40 */     if (this.apiVersion != 9) {
/* 41 */       this.dataVersion = 0;
/* 42 */       this.protocolVersion = 0;
/* 43 */       friendlyByteBuf.method_52988(friendlyByteBuf.writerIndex());
/*    */       return;
/*    */     } 
/* 46 */     this.dataVersion = friendlyByteBuf.method_10816();
/* 47 */     this.protocolVersion = friendlyByteBuf.method_10816();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 52 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 57 */     friendlyByteBuf.method_10804(this.apiVersion);
/* 58 */     friendlyByteBuf.method_10804(this.dataVersion);
/* 59 */     friendlyByteBuf.method_10804(this.protocolVersion);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 64 */     if (!AxiomServer.hasPermission(player, AxiomPermission.USE)) {
/* 65 */       AxiomServer.activeAxiomPlayers.remove(player.method_5667());
/* 66 */       AxiomServer.failedPermissionPlayers.add(player.method_5667());
/*    */       
/*    */       return;
/*    */     } 
/* 70 */     if (this.apiVersion != 9) {
/* 71 */       player.field_13987.method_52396((class_2561)class_2561.method_43470("Unsupported Axiom API Version. Server supports 9, while client is " + this.apiVersion));
/*    */       
/*    */       return;
/*    */     } 
/*    */     
/* 76 */     if (this.protocolVersion != class_155.method_31372()) {
/* 77 */       int serverDataVersion = DFUHelper.DATA_VERSION;
/* 78 */       player.field_13987.method_52396((class_2561)class_2561.method_43470("Axiom: Incompatible data version detected (client " + this.dataVersion + ", server " + serverDataVersion + "), are you using ViaVersion?"));
/*    */       
/*    */       return;
/*    */     } 
/*    */     
/* 83 */     class_1928.class_4310 spectatorsGenerateChunks = (class_1928.class_4310)server.method_3767().method_20746(class_1928.field_19402);
/* 84 */     if (!spectatorsGenerateChunks.method_20753()) {
/* 85 */       (new AxiomClientboundEditorWarning(EditorWarningType.SPECTATORS_GENERATE_CHUNKS, true)).send(player);
/*    */     }
/*    */     
/* 88 */     (new AxiomClientboundEnable()).send(player);
/* 89 */     AxiomServer.tickPlayer(player);
/* 90 */     AxiomServer.activeAxiomPlayers.add(player.method_5667());
/* 91 */     AxiomServer.failedPermissionPlayers.remove(player.method_5667());
/*    */     
/* 93 */     if (AxiomServer.supportsServerBlueprints()) {
/* 94 */       ServerBlueprintManager.sendManifest(player);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void register() {
/* 99 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundHello::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundHello.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */