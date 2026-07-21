/*     */ package com.moulberry.axiom.packets.blueprint;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.ServerConfig;
/*     */ import com.moulberry.axiom.blueprint.RawBlueprint;
/*     */ import com.moulberry.axiom.blueprint.ServerBlueprintRegistry;
/*     */ import com.moulberry.axiom.editor.windows.clipboard.BlueprintBrowserWindow;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundEnable;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundPacket;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_5455;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AxiomClientboundBlueprintManifest
/*     */   implements AxiomClientboundPacket
/*     */ {
/*  26 */   private static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:blueprint_manifest");
/*     */   private final boolean replace;
/*     */   private final ServerBlueprintRegistry registry;
/*     */   private final class_2540 rawByteBuf;
/*     */   private static final int MAX_SIZE = 1000000;
/*     */   
/*     */   public AxiomClientboundBlueprintManifest(boolean replace, ServerBlueprintRegistry registry) {
/*  33 */     this.replace = replace;
/*  34 */     this.registry = registry;
/*  35 */     this.rawByteBuf = null;
/*     */   }
/*     */   
/*     */   public AxiomClientboundBlueprintManifest(class_2540 rawByteBuf) {
/*  39 */     this.replace = false;
/*  40 */     this.registry = null;
/*  41 */     this.rawByteBuf = rawByteBuf;
/*     */   }
/*     */   
/*     */   public static AxiomClientboundBlueprintManifest read(class_2540 friendlyByteBuf) {
/*  45 */     ServerConfig serverConfig = (Axiom.getInstance()).serverConfig;
/*  46 */     if (serverConfig == null) {
/*  47 */       serverConfig = AxiomClientboundEnable.lastReadServerConfig;
/*     */     }
/*  49 */     if (serverConfig == null || serverConfig.blueprintVersion() != 2) {
/*  50 */       friendlyByteBuf.method_52988(friendlyByteBuf.writerIndex());
/*  51 */       return new AxiomClientboundBlueprintManifest(true, new ServerBlueprintRegistry(new HashMap<>()));
/*     */     } 
/*     */     
/*  54 */     boolean replace = friendlyByteBuf.readBoolean();
/*  55 */     ServerBlueprintRegistry registry = ServerBlueprintRegistry.readManifest(friendlyByteBuf);
/*  56 */     return new AxiomClientboundBlueprintManifest(replace, registry);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 packetIdentifier() {
/*  61 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  66 */     if (this.rawByteBuf != null) {
/*  67 */       friendlyByteBuf.method_52975((ByteBuf)this.rawByteBuf);
/*     */       
/*     */       return;
/*     */     } 
/*  71 */     friendlyByteBuf.method_52964(this.replace);
/*  72 */     this.registry.writeManifest(friendlyByteBuf);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void sendMulti(class_3222 serverPlayer, ServerBlueprintRegistry registry) {
/*  78 */     class_2540 buf = new class_2540(Unpooled.buffer());
/*  79 */     buf.method_52964(true);
/*     */     
/*  81 */     for (Map.Entry<String, RawBlueprint> entry : (Iterable<Map.Entry<String, RawBlueprint>>)registry.blueprints().entrySet()) {
/*  82 */       buf.method_10814(entry.getKey());
/*  83 */       RawBlueprint.writeHeader(buf, entry.getValue());
/*     */       
/*  85 */       if (buf.writerIndex() > 1000000) {
/*     */         
/*  87 */         buf.method_10814("");
/*  88 */         (new AxiomClientboundBlueprintManifest(buf)).send(serverPlayer);
/*     */ 
/*     */         
/*  91 */         buf = new class_2540(Unpooled.buffer());
/*  92 */         buf.method_52964(false);
/*     */       } 
/*     */     } 
/*     */     
/*  96 */     buf.method_10814("");
/*  97 */     (new AxiomClientboundBlueprintManifest(buf)).send(serverPlayer);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(class_310 client, class_5455 registryAccess) {
/* 102 */     BlueprintBrowserWindow.setServerBlueprintRegistry(this.replace, this.registry);
/*     */   }
/*     */   
/*     */   public static void register() {
/* 106 */     AxiomClientboundPacket.register(IDENTIFIER, AxiomClientboundBlueprintManifest::read);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\blueprint\AxiomClientboundBlueprintManifest.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */