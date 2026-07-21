/*    */ package com.moulberry.axiom.packets.blueprint;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import com.moulberry.axiom.blueprint.RawBlueprint;
/*    */ import com.moulberry.axiom.blueprint.ServerBlueprintManager;
/*    */ import com.moulberry.axiom.blueprint.ServerBlueprintRegistry;
/*    */ import com.moulberry.axiom.packets.AxiomServerboundPacket;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class AxiomServerboundRequestBlueprint
/*    */   implements AxiomServerboundPacket
/*    */ {
/* 18 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:request_blueprint");
/*    */   private final String path;
/*    */   
/*    */   public AxiomServerboundRequestBlueprint(String path) {
/* 22 */     this.path = path;
/*    */   }
/*    */   
/*    */   public AxiomServerboundRequestBlueprint(class_2540 friendlyByteBuf) {
/* 26 */     this.path = friendlyByteBuf.method_19772();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 id() {
/* 31 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 36 */     friendlyByteBuf.method_10814(this.path);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(MinecraftServer server, class_3222 player) {
/* 41 */     if (AxiomServer.supportsServerBlueprints()) {
/*    */       return;
/*    */     }
/* 44 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.BLUEPRINT_REQUEST)) {
/*    */       return;
/*    */     }
/*    */     
/* 48 */     ServerBlueprintRegistry registry = ServerBlueprintManager.getRegistry();
/* 49 */     if (registry == null) {
/*    */       return;
/*    */     }
/*    */     
/* 53 */     RawBlueprint rawBlueprint = (RawBlueprint)registry.blueprints().get(this.path);
/* 54 */     if (rawBlueprint != null) {
/* 55 */       (new AxiomClientboundResponseBlueprint(this.path, rawBlueprint)).send(player);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void register() {
/* 60 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundRequestBlueprint::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\blueprint\AxiomServerboundRequestBlueprint.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */