/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.replaymod.replay.ReplayModReplay;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.SocketAddress;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.fabricmc.api.EnvType;
/*     */ import net.fabricmc.api.Environment;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.minecraft.class_1934;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_304;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_5250;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_636;
/*     */ import net.minecraft.class_746;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Environment(EnvType.CLIENT)
/*     */ public class AxiomClient
/*     */ {
/*  35 */   public static Set<UUID> ignoredDisplayEntities = Set.of();
/*     */ 
/*     */   
/*     */   public static boolean isAxiomActive(class_1934 gameType) {
/*  39 */     if (!StaticValues.gameHasTicked) return false; 
/*  40 */     if (Axiom.getInstance() == null || (Axiom.getInstance()).serverConfig == null) return false; 
/*  41 */     if (!ClientEvents.allowedOnServer || !ClientEvents.serverSupportsAxiom || ClientEvents.remotelyDisabled) return false;
/*     */ 
/*     */     
/*  44 */     if (FabricLoader.getInstance().isModLoaded("replaymod") && ReplayModReplay.instance.getReplayHandler() != null) {
/*  45 */       return false;
/*     */     }
/*     */     
/*  48 */     class_746 player = (class_310.method_1551()).field_1724;
/*  49 */     if (player == null) return false;
/*     */     
/*  51 */     class_636 gameMode = (class_310.method_1551()).field_1761;
/*  52 */     if (gameMode == null) return false;
/*     */     
/*  54 */     return (gameMode.method_2920() == gameType);
/*     */   }
/*     */   
/*     */   public static boolean hasPermission(AxiomPermission axiomPermission) {
/*  58 */     return ClientRestrictions.permissions.contains(axiomPermission);
/*     */   }
/*     */   
/*     */   public static boolean hasPermissions(EnumSet<AxiomPermission> permissions) {
/*  62 */     return ClientRestrictions.permissions.containsAll(permissions);
/*     */   }
/*     */   
/*     */   public static boolean isAxiomActive() {
/*  66 */     return isAxiomActive(EditorUI.isEnabled() ? class_1934.field_9219 : class_1934.field_9220);
/*     */   }
/*     */   
/*     */   public static void loadCommercialLicenseHistory(class_5321<class_1937> resourceKey) {
/*  70 */     if (class_310.method_1551().method_1496()) {
/*  71 */       String resource = StringUtils.convertResourceToPretty(resourceKey.method_29177());
/*  72 */       Dispatcher.historyIdentifier = "Singleplayer/" + (class_310.method_1551().method_1576()).field_23784.method_27005() + "/" + resource;
/*     */     } else {
/*     */       String addressIdentifier;
/*  75 */       SocketAddress address = class_310.method_1551().method_1562().method_48296().method_10755();
/*     */ 
/*     */       
/*  78 */       if (address instanceof InetSocketAddress) { InetSocketAddress inetSocketAddress = (InetSocketAddress)address;
/*  79 */         addressIdentifier = inetSocketAddress.getAddress().getHostAddress(); }
/*     */       else
/*  81 */       { addressIdentifier = address.toString(); }
/*     */ 
/*     */       
/*  84 */       String resource = StringUtils.convertResourceToPretty(resourceKey.method_29177());
/*  85 */       Dispatcher.historyIdentifier = "Multiplayer/" + addressIdentifier + "/" + resource;
/*     */     } 
/*     */     
/*  88 */     Dispatcher.tryLoadHistory();
/*     */   }
/*     */   
/*     */   public static void onAxiomEnabled(class_310 client) {
/*  92 */     if (!Axiom.configuration.internal.shownIntroduction) {
/*     */       return;
/*     */     }
/*     */     
/*  96 */     if (Axiom.configuration.internal.hadEditorUIOpen && client.field_1761 != null && client.field_1761.method_2920() == class_1934.field_9219) {
/*  97 */       EditorUI.enable();
/*     */     }
/*     */     
/* 100 */     class_2561 conflicts = getEditorUiKeybindConflicts(client);
/* 101 */     if (conflicts != null) {
/* 102 */       ChatUtils.error((class_2561)class_2561.method_43470("The Editor UI keybind has conflicts: ").method_10852(conflicts));
/* 103 */     } else if (Axiom.configuration.internal.showOpenConfigTip) {
/* 104 */       ChatUtils.tip("Tip: Access the Axiom config by running /axiomconfig");
/* 105 */     } else if (Axiom.configuration.internal.showOpenContextMenuTip) {
/* 106 */       ChatUtils.tip((class_2561)class_2561.method_43470("Tip: Access the Axiom context menu by holding [").method_10852((class_2561)class_2561.method_43472("axiom.keybind.context").method_27693("]")));
/* 107 */     } else if (Axiom.configuration.internal.showOpenEditorTip) {
/* 108 */       ChatUtils.tip((class_2561)class_2561.method_43470("Tip: Access the Axiom Editor UI by pressing [").method_10852((class_2561)class_2561.method_43472("axiom.keybind.toggle_editor_ui").method_27693("]")));
/*     */     } 
/*     */   }
/*     */   @Nullable
/*     */   private static class_2561 getEditorUiKeybindConflicts(class_310 client) {
/* 113 */     class_304 toggleEditor = ClientEvents.toggleEditorUiKeyBind;
/* 114 */     if (!toggleEditor.method_1415()) {
/* 115 */       boolean hasCollision = false;
/* 116 */       class_5250 mutableComponent = class_2561.method_43473();
/* 117 */       for (class_304 other : client.field_1690.field_1839) {
/* 118 */         if (other != toggleEditor && toggleEditor.method_1435(other)) {
/* 119 */           if (hasCollision) {
/* 120 */             mutableComponent.method_27693(", ");
/*     */           }
/*     */           
/* 123 */           hasCollision = true;
/* 124 */           mutableComponent.method_10852((class_2561)class_2561.method_43471(other.method_1431()));
/*     */         } 
/*     */       } 
/* 127 */       return hasCollision ? (class_2561)mutableComponent : null;
/*     */     } 
/* 129 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\AxiomClient.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */