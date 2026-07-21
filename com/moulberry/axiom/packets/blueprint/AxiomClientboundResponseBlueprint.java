/*    */ package com.moulberry.axiom.packets.blueprint;
/*    */ 
/*    */ import com.moulberry.axiom.blueprint.BlueprintIo;
/*    */ import com.moulberry.axiom.blueprint.RawBlueprint;
/*    */ import com.moulberry.axiom.editor.windows.clipboard.BlueprintBrowserWindow;
/*    */ import com.moulberry.axiom.packets.AxiomClientboundPacket;
/*    */ import java.io.IOException;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_5455;
/*    */ 
/*    */ 
/*    */ public class AxiomClientboundResponseBlueprint
/*    */   implements AxiomClientboundPacket
/*    */ {
/* 18 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:response_blueprint");
/*    */   private final String path;
/*    */   private final RawBlueprint blueprint;
/*    */   
/*    */   public AxiomClientboundResponseBlueprint(String path, RawBlueprint blueprint) {
/* 23 */     this.path = path;
/* 24 */     this.blueprint = blueprint;
/*    */   }
/*    */   
/*    */   public AxiomClientboundResponseBlueprint(class_2540 friendlyByteBuf) {
/* 28 */     this.path = friendlyByteBuf.method_19772();
/* 29 */     this.blueprint = RawBlueprint.read(friendlyByteBuf);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2960 packetIdentifier() {
/* 34 */     return IDENTIFIER;
/*    */   }
/*    */ 
/*    */   
/*    */   public void write(class_2540 friendlyByteBuf) {
/* 39 */     friendlyByteBuf.method_10814(this.path);
/* 40 */     RawBlueprint.write(friendlyByteBuf, this.blueprint);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handle(class_310 client, class_5455 registryAccess) {
/* 45 */     if (this.path.equals(BlueprintBrowserWindow.pendingServerBlueprintDownload)) {
/*    */       try {
/* 47 */         BlueprintBrowserWindow.pendingServerBlueprintResult = BlueprintIo.createFromRaw(this.blueprint);
/* 48 */       } catch (IOException ignored) {
/* 49 */         BlueprintBrowserWindow.pendingServerBlueprintDownload = null;
/*    */       } 
/*    */     }
/*    */   }
/*    */   
/*    */   public static void register() {
/* 55 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundResponseBlueprint::new);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\blueprint\AxiomClientboundResponseBlueprint.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */