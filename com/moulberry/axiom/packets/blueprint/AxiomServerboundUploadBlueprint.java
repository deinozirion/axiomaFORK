/*     */ package com.moulberry.axiom.packets.blueprint;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomServer;
/*     */ import com.moulberry.axiom.blueprint.BlueprintIo;
/*     */ import com.moulberry.axiom.blueprint.RawBlueprint;
/*     */ import com.moulberry.axiom.blueprint.ServerBlueprintManager;
/*     */ import com.moulberry.axiom.blueprint.ServerBlueprintRegistry;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundPacket;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ 
/*     */ public class AxiomServerboundUploadBlueprint
/*     */   implements AxiomServerboundPacket
/*     */ {
/*  26 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:upload_blueprint");
/*     */   private final String path;
/*     */   private final RawBlueprint rawBlueprint;
/*     */   
/*     */   public AxiomServerboundUploadBlueprint(String path, RawBlueprint rawBlueprint) {
/*  31 */     this.path = path;
/*  32 */     this.rawBlueprint = rawBlueprint;
/*     */   }
/*     */   
/*     */   public AxiomServerboundUploadBlueprint(class_2540 friendlyByteBuf) {
/*  36 */     this.path = friendlyByteBuf.method_19772();
/*  37 */     this.rawBlueprint = RawBlueprint.read(friendlyByteBuf);
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 id() {
/*  42 */     return IDENTIFIER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/*  47 */     friendlyByteBuf.method_10814(this.path);
/*  48 */     RawBlueprint.write(friendlyByteBuf, this.rawBlueprint);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(MinecraftServer server, class_3222 player) {
/*  53 */     if (!AxiomServer.supportsServerBlueprints()) {
/*     */       return;
/*     */     }
/*  56 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.BLUEPRINT_UPLOAD)) {
/*     */       return;
/*     */     }
/*     */     
/*  60 */     ServerBlueprintRegistry registry = ServerBlueprintManager.getRegistry();
/*  61 */     if (registry == null) {
/*     */       return;
/*     */     }
/*     */     
/*  65 */     String pathStr = this.path;
/*  66 */     pathStr = pathStr.replace("\\", "/");
/*     */     
/*  68 */     if (!pathStr.endsWith(".bp") || pathStr.contains("..") || !pathStr.startsWith("/")) {
/*     */       return;
/*     */     }
/*     */     
/*  72 */     pathStr = pathStr.substring(1);
/*     */     
/*  74 */     Path relative = Path.of(pathStr, new String[0]).normalize();
/*  75 */     if (relative.isAbsolute()) {
/*     */       return;
/*     */     }
/*     */     
/*  79 */     Path path = Axiom.getInstance().getBlueprintDirectory().resolve(relative);
/*     */ 
/*     */     
/*     */     try {
/*  83 */       Files.createDirectories(path.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/*  84 */     } catch (IOException e) {
/*     */       return;
/*     */     }  
/*  87 */     try { OutputStream outputStream = new BufferedOutputStream(Files.newOutputStream(path, new java.nio.file.OpenOption[0])); 
/*  88 */       try { BlueprintIo.writeRaw(outputStream, this.rawBlueprint);
/*  89 */         outputStream.close(); } catch (Throwable throwable) { try { outputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException e)
/*     */     { return; }
/*     */ 
/*     */ 
/*     */     
/*  94 */     registry.blueprints().put("/" + pathStr.substring(0, pathStr.length() - 3), this.rawBlueprint);
/*     */ 
/*     */     
/*  97 */     for (class_3222 serverPlayer : server.method_3760().method_14571()) {
/*  98 */       if (AxiomServer.canUseAxiom(serverPlayer)) {
/*  99 */         ServerBlueprintManager.sendManifest(serverPlayer);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void register() {
/* 105 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundUploadBlueprint::new);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\blueprint\AxiomServerboundUploadBlueprint.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */