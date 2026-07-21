/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.capabilities.AngelPlacement;
/*     */ import com.moulberry.axiom.capabilities.Capability;
/*     */ import com.moulberry.axiom.capabilities.FastPlace;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.views.ViewManager;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundPacket;
/*     */ import com.moulberry.axiom.packets.SupportedProtocol;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.screen.AxiomIntroductionScreen;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiοm.utils.Authorization;
/*     */ import java.net.URI;
/*     */ import java.time.temporal.ChronoUnit;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.ConcurrentLinkedQueue;
/*     */ import net.fabricmc.api.EnvType;
/*     */ import net.fabricmc.api.Environment;
/*     */ import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
/*     */ import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
/*     */ import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
/*     */ import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
/*     */ import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
/*     */ import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
/*     */ import net.fabricmc.fabric.api.client.networking.v1.C2SPlayChannelEvents;
/*     */ import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
/*     */ import net.fabricmc.fabric.api.networking.v1.PacketSender;
/*     */ import net.fabricmc.fabric.api.util.TriState;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.fabricmc.loader.api.ModContainer;
/*     */ import net.fabricmc.loader.api.SemanticVersion;
/*     */ import net.fabricmc.loader.api.Version;
/*     */ import net.minecraft.class_1132;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_156;
/*     */ import net.minecraft.class_1934;
/*     */ import net.minecraft.class_1940;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_304;
/*     */ import net.minecraft.class_31;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3675;
/*     */ import net.minecraft.class_403;
/*     */ import net.minecraft.class_407;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_5219;
/*     */ import net.minecraft.class_5250;
/*     */ import net.minecraft.class_634;
/*     */ import net.minecraft.class_636;
/*     */ import net.minecraft.class_639;
/*     */ import net.minecraft.class_640;
/*     */ import net.minecraft.class_7157;
/*     */ import net.minecraft.class_746;
/*     */ import org.apache.commons.lang3.text.WordUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Environment(EnvType.CLIENT)
/*     */ public class ClientEvents
/*     */ {
/* 103 */   public static final class_304 contextMenuKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.context", class_3675.class_307.field_1668, 342, "axiom.keybind"));
/*     */   
/* 105 */   private static final class_304 builderToolSlotKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.builder_tool_slot", class_3675.class_307.field_1668, 48, "axiom.keybind"));
/*     */   
/* 107 */   private static final class_304 orbitCameraKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.orbit_camera", class_3675.class_307.field_1668, class_3675.field_16237
/* 108 */         .method_1444(), "axiom.keybind"));
/* 109 */   private static final class_304 jumpToBlockKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.jump_to_block", class_3675.class_307.field_1668, class_3675.field_16237
/* 110 */         .method_1444(), "axiom.keybind"));
/* 111 */   public static final class_304 toggleEditorUiKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_editor_ui", class_3675.class_307.field_1668, 344, "axiom.keybind"));
/*     */ 
/*     */   
/* 114 */   private static final class_304 toggleNoClipCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_no_clip_cap", class_3675.class_307.field_1668, class_3675.field_16237
/* 115 */         .method_1444(), "axiom.keybind_capabilities"));
/* 116 */   private static final class_304 toggleAngelPlaceCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_angel_placement_cap", class_3675.class_307.field_1668, class_3675.field_16237
/* 117 */         .method_1444(), "axiom.keybind_capabilities"));
/* 118 */   private static final class_304 toggleFastPlaceCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_fast_place_cap", class_3675.class_307.field_1668, class_3675.field_16237
/* 119 */         .method_1444(), "axiom.keybind_capabilities"));
/* 120 */   private static final class_304 toggleInfiniteReachCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_infinite_reach_cap", class_3675.class_307.field_1668, class_3675.field_16237
/* 121 */         .method_1444(), "axiom.keybind_capabilities"));
/* 122 */   private static final class_304 toggleTinkerCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_tinker_cap", class_3675.class_307.field_1668, class_3675.field_16237
/* 123 */         .method_1444(), "axiom.keybind_capabilities"));
/* 124 */   private static final class_304 toggleNoUpdatesCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_no_updates_cap", class_3675.class_307.field_1668, class_3675.field_16237
/* 125 */         .method_1444(), "axiom.keybind_capabilities"));
/* 126 */   private static final class_304 toggleForcePlaceCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_force_place_cap", class_3675.class_307.field_1668, class_3675.field_16237
/* 127 */         .method_1444(), "axiom.keybind_capabilities"));
/* 128 */   private static final class_304 toggleReplaceModeCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_replace_mode_cap", class_3675.class_307.field_1668, 82, "axiom.keybind_capabilities"));
/*     */   
/* 130 */   private static final class_304 toggleBulldozerCapKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.toggle_bulldozer_cap", class_3675.class_307.field_1668, class_3675.field_16237
/* 131 */         .method_1444(), "axiom.keybind_capabilities"));
/*     */   
/* 133 */   public static final class_304 builderToolNudgeScrollKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.nudge_with_scroll", class_3675.class_307.field_1668, class_3675.field_16237
/* 134 */         .method_1444(), "axiom.keybind_builder_tools"));
/* 135 */   public static final class_304 builderToolNudgeForwardsKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.nudge_forwards", class_3675.class_307.field_1668, class_3675.field_16237
/* 136 */         .method_1444(), "axiom.keybind_builder_tools"));
/* 137 */   public static final class_304 builderToolNudgeBackwardsKeyBind = KeyBindingHelper.registerKeyBinding(new class_304("axiom.keybind.nudge_backwards", class_3675.class_307.field_1668, class_3675.field_16237
/* 138 */         .method_1444(), "axiom.keybind_builder_tools"));
/*     */   
/* 140 */   private static final class_304[] allKeybinds = new class_304[] { contextMenuKeyBind, builderToolSlotKeyBind, orbitCameraKeyBind, jumpToBlockKeyBind, toggleEditorUiKeyBind, toggleNoClipCapKeyBind, toggleAngelPlaceCapKeyBind, toggleFastPlaceCapKeyBind, toggleInfiniteReachCapKeyBind, toggleTinkerCapKeyBind, toggleNoUpdatesCapKeyBind, toggleForcePlaceCapKeyBind, toggleReplaceModeCapKeyBind, toggleBulldozerCapKeyBind, builderToolNudgeScrollKeyBind, builderToolNudgeForwardsKeyBind, builderToolNudgeBackwardsKeyBind };
/*     */   
/*     */   public static boolean serverSupportsAxiom = false;
/*     */   
/*     */   private static boolean processedServerSupportsAxiom = false;
/*     */   
/*     */   public static boolean allowedOnServer = false;
/*     */   
/* 148 */   private static CompletableFuture<Authorization.ServerAuthorization> allowedOnServerFuture = null;
/*     */   
/*     */   private static boolean processedAllowedOnServer = false;
/* 151 */   private static byte[] messageSignatureOne = null;
/* 152 */   private static byte[] messageSignatureTwo = null;
/* 153 */   private static byte[] messageSignatureThree = null;
/*     */   
/*     */   private static boolean loadedMeta = false;
/*     */   
/*     */   public static boolean remotelyDisabled = false;
/* 158 */   public static String updateMessage = null;
/* 159 */   public static int c = 0;
/*     */   
/*     */   private static boolean hasDisconnected = false;
/*     */   
/*     */   private static boolean hasJoined = false;
/*     */   private static boolean redoHandshake = false;
/* 165 */   private static final EnumSet<SupportedProtocol> supportedProtocols = EnumSet.noneOf(SupportedProtocol.class);
/* 166 */   private static final EnumSet<SupportedProtocol> receivedProtocols = EnumSet.noneOf(SupportedProtocol.class);
/*     */   
/*     */   public static boolean waitingForOrbitCameraDepth = false;
/*     */   
/*     */   private static boolean delayedOpenConfig = false;
/* 171 */   public static TriState setNoPhysicalTrigger = TriState.DEFAULT;
/*     */   
/* 173 */   public static class_403 pendingAlertScreen = null;
/*     */   
/* 175 */   public static class_639 lastServerAddress = null;
/*     */   
/* 177 */   public static ConcurrentLinkedQueue<AxiomClientboundPacket> clientboundPackets = new ConcurrentLinkedQueue<>();
/*     */   
/* 179 */   public static List<class_640> teleportablePlayers = new ArrayList<>();
/*     */   
/* 181 */   private static String lastSerializedConfiguration = null;
/* 182 */   private static int saveConfigurationTimer = 0;
/*     */   
/*     */   public static void handshake() {
/* 185 */     redoHandshake = true;
/* 186 */     receivedProtocols.addAll(supportedProtocols);
/* 187 */     receivedProtocols.add(SupportedProtocol.HELLO);
/*     */   }
/*     */   
/*     */   public static boolean serverSupportsProtocol(SupportedProtocol protocol) {
/* 191 */     AxiomPermission permission = protocol.relatedPermission;
/* 192 */     if (permission != null && !AxiomClient.hasPermission(permission)) {
/* 193 */       return false;
/*     */     }
/* 195 */     return supportedProtocols.contains(protocol);
/*     */   }
/*     */   
/*     */   public static void register() {
/* 199 */     ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
/*     */           try {
/*     */             Axiom.LOGGER.info("Saving configuration (client stopping)...");
/*     */             Axiom.configuration.saveToDefaultFolder();
/* 203 */           } catch (Throwable e) {
/*     */             e.printStackTrace();
/*     */           } 
/*     */         });
/*     */     
/* 208 */     C2SPlayChannelEvents.REGISTER.register((handler, sender, client, channels) -> {
/*     */           for (SupportedProtocol protocol : SupportedProtocol.values()) {
/*     */             if (channels.contains(protocol.identifier)) {
/*     */               receivedProtocols.add(protocol);
/*     */             }
/*     */           } 
/*     */         });
/*     */     
/* 216 */     ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> hasJoined = true);
/*     */ 
/*     */ 
/*     */     
/* 220 */     ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
/*     */           HotbarManager.trySave(client.field_1724, false);
/*     */           
/*     */           hasDisconnected = true;
/*     */           
/*     */           receivedProtocols.clear();
/*     */           clientboundPackets.clear();
/*     */         });
/* 228 */     ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
/*     */           dispatcher.register((LiteralArgumentBuilder)ClientCommandManager.literal("axiomconfig").executes(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           dispatcher.register((LiteralArgumentBuilder)ClientCommandManager.literal("axiomhandshake").executes(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           LiteralArgumentBuilder<FabricClientCommandSource> builder = ClientCommandManager.literal("axiomtogglecapability");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           for (Capability capability : Capability.values()) {
/*     */             String name = WordUtils.capitalizeFully(capability.name().toLowerCase(Locale.ROOT).replace("_", " ")).replace(" ", "");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             builder = (LiteralArgumentBuilder<FabricClientCommandSource>)builder.then(ClientCommandManager.literal(name).executes(()));
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           dispatcher.register(builder);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal("/pos1").executes(())).then((ArgumentBuilder)ClientCommandManager.argument("arguments", (ArgumentType)StringArgumentType.greedyString())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal("/pos2").executes(())).then((ArgumentBuilder)ClientCommandManager.argument("arguments", (ArgumentType)StringArgumentType.greedyString())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           dispatcher.register((LiteralArgumentBuilder)ClientCommandManager.literal("axiomenablecheats").executes(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           dispatcher.register((LiteralArgumentBuilder)ClientCommandManager.literal("axiomintro").executes(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           dispatcher.register((LiteralArgumentBuilder)ClientCommandManager.literal("axiomdocs").executes(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           dispatcher.register((LiteralArgumentBuilder)ClientCommandManager.literal("whynoaxiom").executes(()));
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 391 */     ClientTickEvents.START_CLIENT_TICK.register(client -> {
/*     */           if (delayedOpenConfig) {
/*     */             delayedOpenConfig = false;
/*     */             
/*     */             Axiom.openConfigScreen((class_310.method_1551()).field_1755);
/*     */           } 
/*     */           if (StaticValues.shouldReloadResourcesForLanguage) {
/*     */             StaticValues.shouldReloadResourcesForLanguage = false;
/*     */             client.method_1521();
/*     */           } 
/*     */           if (!AxiomClient.isAxiomActive()) {
/*     */             return;
/*     */           }
/*     */           class_746 player = client.field_1724;
/*     */           if (player == null) {
/*     */             return;
/*     */           }
/*     */           FastPlace.tick();
/*     */           AngelPlacement.tick();
/*     */           HotbarManager.tickSaving();
/*     */           ViewManager.tickSaving();
/*     */           if (lastSerializedConfiguration == null) {
/*     */             lastSerializedConfiguration = Axiom.configuration.serialize();
/*     */             saveConfigurationTimer = 1200;
/*     */           } else if (saveConfigurationTimer > 0) {
/*     */             saveConfigurationTimer--;
/*     */           } else if (!lastSerializedConfiguration.equals(Axiom.configuration.serialize())) {
/*     */             Axiom.configuration.saveToDefaultFolder();
/*     */             lastSerializedConfiguration = Axiom.configuration.serialize();
/*     */             saveConfigurationTimer = 1200;
/*     */           } 
/*     */           if (DisplayEntityManipulator.hasGrabbedNotCenterGizmo()) {
/*     */             class_304 keyShift = (class_310.method_1551()).field_1690.field_1832;
/* 424 */             boolean shiftUsesDisplayEntityManipulatorKey = (keyShift.method_1417(340, -1) || keyShift.method_1417(344, -1) || keyShift.method_1417(class_310.field_1703 ? 343 : 341, -1) || keyShift.method_1417(class_310.field_1703 ? 347 : 345, -1));
/*     */ 
/*     */             
/*     */             if (shiftUsesDisplayEntityManipulatorKey) {
/*     */               keyShift.method_23481(false);
/*     */ 
/*     */               
/*     */               while (keyShift.method_1436());
/*     */             } 
/*     */           } 
/*     */         });
/*     */     
/* 436 */     BooleanWrapper contextMenuDown = new BooleanWrapper(true);
/* 437 */     ClientTickEvents.END_CLIENT_TICK.register(client -> {
/*     */           // Byte code:
/*     */           //   0: getstatic com/moulberry/axiom/ClientEvents.hasJoined : Z
/*     */           //   3: ifne -> 18
/*     */           //   6: getstatic com/moulberry/axiom/ClientEvents.hasDisconnected : Z
/*     */           //   9: ifne -> 18
/*     */           //   12: getstatic com/moulberry/axiom/ClientEvents.redoHandshake : Z
/*     */           //   15: ifeq -> 212
/*     */           //   18: invokestatic getInstance : ()Lcom/moulberry/axiom/Axiom;
/*     */           //   21: aconst_null
/*     */           //   22: putfield serverConfig : Lcom/moulberry/axiom/ServerConfig;
/*     */           //   25: getstatic com/moulberry/axiom/ClientEvents.hasJoined : Z
/*     */           //   28: ifne -> 37
/*     */           //   31: getstatic com/moulberry/axiom/ClientEvents.hasDisconnected : Z
/*     */           //   34: ifeq -> 63
/*     */           //   37: iconst_0
/*     */           //   38: putstatic com/moulberry/axiom/ClientEvents.serverSupportsAxiom : Z
/*     */           //   41: getstatic com/moulberry/axiom/ClientEvents.supportedProtocols : Ljava/util/EnumSet;
/*     */           //   44: invokevirtual clear : ()V
/*     */           //   47: iconst_0
/*     */           //   48: putstatic com/moulberry/axiom/ClientEvents.processedServerSupportsAxiom : Z
/*     */           //   51: aconst_null
/*     */           //   52: putstatic com/moulberry/axiom/ClientEvents.allowedOnServerFuture : Ljava/util/concurrent/CompletableFuture;
/*     */           //   55: iconst_0
/*     */           //   56: putstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   59: iconst_0
/*     */           //   60: putstatic com/moulberry/axiοm/utils/Authorization.hasServerCommercialLicense : Z
/*     */           //   63: iconst_0
/*     */           //   64: putstatic com/moulberry/axiom/ClientEvents.processedAllowedOnServer : Z
/*     */           //   67: getstatic net/fabricmc/fabric/api/util/TriState.DEFAULT : Lnet/fabricmc/fabric/api/util/TriState;
/*     */           //   70: putstatic com/moulberry/axiom/ClientEvents.setNoPhysicalTrigger : Lnet/fabricmc/fabric/api/util/TriState;
/*     */           //   73: invokestatic reset : ()V
/*     */           //   76: invokestatic updateLocation : ()V
/*     */           //   79: invokestatic clear : ()V
/*     */           //   82: invokestatic clear : ()V
/*     */           //   85: invokestatic clearRegisteredCustomBlocks : ()V
/*     */           //   88: invokestatic clear : ()V
/*     */           //   91: getstatic com/moulberry/axiom/editor/EditorUI.warnings : Ljava/util/EnumSet;
/*     */           //   94: invokevirtual clear : ()V
/*     */           //   97: invokestatic resetAll : ()V
/*     */           //   100: invokestatic clear : ()V
/*     */           //   103: iconst_1
/*     */           //   104: aconst_null
/*     */           //   105: invokestatic setServerBlueprintRegistry : (ZLcom/moulberry/axiom/blueprint/ServerBlueprintRegistry;)V
/*     */           //   108: invokestatic resetRebuildState : ()V
/*     */           //   111: invokestatic clear : ()V
/*     */           //   114: getstatic com/moulberry/axiom/displayentity/ItemList.INSTANCE : Lcom/moulberry/axiom/displayentity/ItemList;
/*     */           //   117: getfield customEntriesDefinedByPacket : Ljava/util/List;
/*     */           //   120: invokeinterface clear : ()V
/*     */           //   125: getstatic com/moulberry/axiom/displayentity/ItemList.INSTANCE : Lcom/moulberry/axiom/displayentity/ItemList;
/*     */           //   128: invokevirtual markDirty : ()V
/*     */           //   131: invokestatic getTools : ()Ljava/util/List;
/*     */           //   134: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */           //   139: astore_2
/*     */           //   140: aload_2
/*     */           //   141: invokeinterface hasNext : ()Z
/*     */           //   146: ifeq -> 197
/*     */           //   149: aload_2
/*     */           //   150: invokeinterface next : ()Ljava/lang/Object;
/*     */           //   155: checkcast com/moulberry/axiom/tools/Tool
/*     */           //   158: astore_3
/*     */           //   159: aload_3
/*     */           //   160: invokeinterface reset : ()V
/*     */           //   165: goto -> 194
/*     */           //   168: astore #4
/*     */           //   170: invokestatic getInstance : ()Lnet/fabricmc/loader/api/FabricLoader;
/*     */           //   173: invokeinterface isDevelopmentEnvironment : ()Z
/*     */           //   178: ifeq -> 194
/*     */           //   181: getstatic com/moulberry/axiom/Axiom.LOGGER : Lorg/slf4j/Logger;
/*     */           //   184: ldc_w 'Error while resetting tool options during login/logout'
/*     */           //   187: aload #4
/*     */           //   189: invokeinterface error : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */           //   194: goto -> 140
/*     */           //   197: invokestatic of : ()Ljava/util/Set;
/*     */           //   200: putstatic com/moulberry/axiom/AxiomClient.ignoredDisplayEntities : Ljava/util/Set;
/*     */           //   203: ldc_w com/moulberry/axiom/tools/annotation/AnnotationsDisabled
/*     */           //   206: invokestatic noneOf : (Ljava/lang/Class;)Ljava/util/EnumSet;
/*     */           //   209: putstatic com/moulberry/axiom/tools/annotation/AnnotationTool.annotationsDisabled : Ljava/util/EnumSet;
/*     */           //   212: getstatic com/moulberry/axiom/ClientEvents.hasDisconnected : Z
/*     */           //   215: ifeq -> 245
/*     */           //   218: invokestatic clear : ()V
/*     */           //   221: getstatic com/moulberry/axiom/render/ChunkRenderOverrider.INSTANCE : Lcom/moulberry/axiom/render/ChunkRenderOverrider;
/*     */           //   224: invokevirtual clear : ()V
/*     */           //   227: getstatic com/moulberry/axiom/render/BiomeOverlayRenderer.INSTANCE : Lcom/moulberry/axiom/render/BiomeOverlayRenderer;
/*     */           //   230: invokevirtual clear : ()V
/*     */           //   233: getstatic com/moulberry/axiom/render/CollisionMeshOverlayRenderer.INSTANCE : Lcom/moulberry/axiom/render/CollisionMeshOverlayRenderer;
/*     */           //   236: invokevirtual clear : ()V
/*     */           //   239: invokestatic reset : ()V
/*     */           //   242: invokestatic clearActiveBlockHistory : ()V
/*     */           //   245: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   248: invokevirtual method_1496 : ()Z
/*     */           //   251: ifeq -> 274
/*     */           //   254: getstatic com/moulberry/axiom/ClientEvents.supportedProtocols : Ljava/util/EnumSet;
/*     */           //   257: invokestatic values : ()[Lcom/moulberry/axiom/packets/SupportedProtocol;
/*     */           //   260: invokestatic asList : ([Ljava/lang/Object;)Ljava/util/List;
/*     */           //   263: invokevirtual addAll : (Ljava/util/Collection;)Z
/*     */           //   266: pop
/*     */           //   267: iconst_1
/*     */           //   268: putstatic com/moulberry/axiom/ClientEvents.serverSupportsAxiom : Z
/*     */           //   271: goto -> 296
/*     */           //   274: getstatic com/moulberry/axiom/ClientEvents.supportedProtocols : Ljava/util/EnumSet;
/*     */           //   277: getstatic com/moulberry/axiom/ClientEvents.receivedProtocols : Ljava/util/EnumSet;
/*     */           //   280: invokevirtual addAll : (Ljava/util/Collection;)Z
/*     */           //   283: pop
/*     */           //   284: getstatic com/moulberry/axiom/ClientEvents.supportedProtocols : Ljava/util/EnumSet;
/*     */           //   287: getstatic com/moulberry/axiom/packets/SupportedProtocol.HELLO : Lcom/moulberry/axiom/packets/SupportedProtocol;
/*     */           //   290: invokevirtual contains : (Ljava/lang/Object;)Z
/*     */           //   293: putstatic com/moulberry/axiom/ClientEvents.serverSupportsAxiom : Z
/*     */           //   296: iconst_0
/*     */           //   297: putstatic com/moulberry/axiom/ClientEvents.hasJoined : Z
/*     */           //   300: iconst_0
/*     */           //   301: putstatic com/moulberry/axiom/ClientEvents.hasDisconnected : Z
/*     */           //   304: iconst_0
/*     */           //   305: putstatic com/moulberry/axiom/ClientEvents.redoHandshake : Z
/*     */           //   308: getstatic com/moulberry/axiom/ClientEvents.receivedProtocols : Ljava/util/EnumSet;
/*     */           //   311: invokevirtual clear : ()V
/*     */           //   314: invokestatic getInstance : ()Lcom/moulberry/axiom/Axiom;
/*     */           //   317: astore_2
/*     */           //   318: aload_1
/*     */           //   319: getfield field_1724 : Lnet/minecraft/class_746;
/*     */           //   322: astore_3
/*     */           //   323: aload_3
/*     */           //   324: ifnonnull -> 328
/*     */           //   327: return
/*     */           //   328: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   331: invokevirtual method_1562 : ()Lnet/minecraft/class_634;
/*     */           //   334: astore #4
/*     */           //   336: aload #4
/*     */           //   338: ifnonnull -> 342
/*     */           //   341: return
/*     */           //   342: aload_1
/*     */           //   343: getfield field_1724 : Lnet/minecraft/class_746;
/*     */           //   346: ifnull -> 417
/*     */           //   349: getstatic com/moulberry/axiom/ClientEvents.c : I
/*     */           //   352: ifle -> 413
/*     */           //   355: getstatic com/moulberry/axiom/ClientEvents.c : I
/*     */           //   358: iconst_4
/*     */           //   359: if_icmpgt -> 391
/*     */           //   362: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   365: getfield field_1755 : Lnet/minecraft/class_437;
/*     */           //   368: ifnonnull -> 375
/*     */           //   371: iconst_1
/*     */           //   372: goto -> 376
/*     */           //   375: iconst_0
/*     */           //   376: getstatic com/moulberry/axiom/ClientEvents.c : I
/*     */           //   379: iconst_2
/*     */           //   380: if_icmple -> 387
/*     */           //   383: iconst_1
/*     */           //   384: goto -> 388
/*     */           //   387: iconst_0
/*     */           //   388: if_icmpne -> 413
/*     */           //   391: getstatic com/moulberry/axiom/ClientEvents.c : I
/*     */           //   394: iconst_1
/*     */           //   395: isub
/*     */           //   396: dup
/*     */           //   397: putstatic com/moulberry/axiom/ClientEvents.c : I
/*     */           //   400: ifne -> 413
/*     */           //   403: aconst_null
/*     */           //   404: aload_1
/*     */           //   405: aconst_null
/*     */           //   406: dup_x1
/*     */           //   407: putfield field_1724 : Lnet/minecraft/class_746;
/*     */           //   410: if_acmpne -> 417
/*     */           //   413: iconst_1
/*     */           //   414: goto -> 418
/*     */           //   417: iconst_0
/*     */           //   418: putstatic com/moulberry/axiom/StaticValues.gameHasTicked : Z
/*     */           //   421: invokestatic getInstance : ()Lnet/fabricmc/loader/api/FabricLoader;
/*     */           //   424: ldc_w 'replaymod'
/*     */           //   427: invokeinterface isModLoaded : (Ljava/lang/String;)Z
/*     */           //   432: ifeq -> 451
/*     */           //   435: getstatic com/replaymod/replay/ReplayModReplay.instance : Lcom/replaymod/replay/ReplayModReplay;
/*     */           //   438: invokevirtual getReplayHandler : ()Lcom/replaymod/replay/ReplayHandler;
/*     */           //   441: ifnull -> 451
/*     */           //   444: getstatic com/moulberry/axiom/ClientEvents.clientboundPackets : Ljava/util/concurrent/ConcurrentLinkedQueue;
/*     */           //   447: invokevirtual clear : ()V
/*     */           //   450: return
/*     */           //   451: getstatic com/moulberry/axiom/ClientEvents.clientboundPackets : Ljava/util/concurrent/ConcurrentLinkedQueue;
/*     */           //   454: invokevirtual isEmpty : ()Z
/*     */           //   457: ifne -> 489
/*     */           //   460: getstatic com/moulberry/axiom/ClientEvents.clientboundPackets : Ljava/util/concurrent/ConcurrentLinkedQueue;
/*     */           //   463: invokevirtual poll : ()Ljava/lang/Object;
/*     */           //   466: checkcast com/moulberry/axiom/packets/AxiomClientboundPacket
/*     */           //   469: astore #5
/*     */           //   471: aload #5
/*     */           //   473: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   476: aload #4
/*     */           //   478: invokevirtual method_29091 : ()Lnet/minecraft/class_5455$class_6890;
/*     */           //   481: invokeinterface handle : (Lnet/minecraft/class_310;Lnet/minecraft/class_5455;)V
/*     */           //   486: goto -> 451
/*     */           //   489: getstatic com/moulberry/axiom/ClientEvents.pendingAlertScreen : Lnet/minecraft/class_403;
/*     */           //   492: ifnull -> 517
/*     */           //   495: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   498: getfield field_1755 : Lnet/minecraft/class_437;
/*     */           //   501: ifnonnull -> 517
/*     */           //   504: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   507: getstatic com/moulberry/axiom/ClientEvents.pendingAlertScreen : Lnet/minecraft/class_403;
/*     */           //   510: invokevirtual method_1507 : (Lnet/minecraft/class_437;)V
/*     */           //   513: aconst_null
/*     */           //   514: putstatic com/moulberry/axiom/ClientEvents.pendingAlertScreen : Lnet/minecraft/class_403;
/*     */           //   517: getstatic com/moulberry/axiom/ClientEvents.loadedMeta : Z
/*     */           //   520: ifne -> 539
/*     */           //   523: iconst_1
/*     */           //   524: putstatic com/moulberry/axiom/ClientEvents.loadedMeta : Z
/*     */           //   527: invokestatic getMeta : ()Ljava/util/concurrent/CompletableFuture;
/*     */           //   530: <illegal opcode> accept : ()Ljava/util/function/Consumer;
/*     */           //   535: invokevirtual thenAccept : (Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
/*     */           //   538: pop
/*     */           //   539: getstatic com/moulberry/axiom/ClientEvents.remotelyDisabled : Z
/*     */           //   542: ifeq -> 546
/*     */           //   545: return
/*     */           //   546: getstatic com/moulberry/axiom/ClientEvents.serverSupportsAxiom : Z
/*     */           //   549: ifeq -> 1405
/*     */           //   552: getstatic com/moulberry/axiom/ClientEvents.processedAllowedOnServer : Z
/*     */           //   555: ifne -> 1405
/*     */           //   558: getstatic com/moulberry/axiom/ClientEvents.processedServerSupportsAxiom : Z
/*     */           //   561: ifne -> 837
/*     */           //   564: iconst_1
/*     */           //   565: putstatic com/moulberry/axiom/ClientEvents.processedServerSupportsAxiom : Z
/*     */           //   568: invokestatic hasCommercialLicense : ()Z
/*     */           //   571: ifne -> 583
/*     */           //   574: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   577: invokevirtual method_1496 : ()Z
/*     */           //   580: ifeq -> 590
/*     */           //   583: iconst_1
/*     */           //   584: putstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   587: goto -> 837
/*     */           //   590: aload #4
/*     */           //   592: invokevirtual method_48296 : ()Lnet/minecraft/class_2535;
/*     */           //   595: invokevirtual method_10755 : ()Ljava/net/SocketAddress;
/*     */           //   598: astore #5
/*     */           //   600: aload #5
/*     */           //   602: instanceof io/netty/channel/local/LocalAddress
/*     */           //   605: ifeq -> 615
/*     */           //   608: iconst_1
/*     */           //   609: putstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   612: goto -> 837
/*     */           //   615: aload #5
/*     */           //   617: instanceof java/net/InetSocketAddress
/*     */           //   620: ifeq -> 833
/*     */           //   623: aload #5
/*     */           //   625: checkcast java/net/InetSocketAddress
/*     */           //   628: astore #6
/*     */           //   630: new com/moulberry/axiom/utils/IpAddressMatcher
/*     */           //   633: dup
/*     */           //   634: ldc_w '10.0.0.0/8'
/*     */           //   637: invokespecial <init> : (Ljava/lang/String;)V
/*     */           //   640: astore #7
/*     */           //   642: new com/moulberry/axiom/utils/IpAddressMatcher
/*     */           //   645: dup
/*     */           //   646: ldc_w '172.16.0.0/12'
/*     */           //   649: invokespecial <init> : (Ljava/lang/String;)V
/*     */           //   652: astore #8
/*     */           //   654: new com/moulberry/axiom/utils/IpAddressMatcher
/*     */           //   657: dup
/*     */           //   658: ldc_w '192.168.0.0/16'
/*     */           //   661: invokespecial <init> : (Ljava/lang/String;)V
/*     */           //   664: astore #9
/*     */           //   666: aload #6
/*     */           //   668: invokevirtual getAddress : ()Ljava/net/InetAddress;
/*     */           //   671: invokevirtual getHostAddress : ()Ljava/lang/String;
/*     */           //   674: invokevirtual trim : ()Ljava/lang/String;
/*     */           //   677: astore #10
/*     */           //   679: aload #7
/*     */           //   681: aload #10
/*     */           //   683: invokevirtual matches : (Ljava/lang/String;)Z
/*     */           //   686: ifne -> 709
/*     */           //   689: aload #8
/*     */           //   691: aload #10
/*     */           //   693: invokevirtual matches : (Ljava/lang/String;)Z
/*     */           //   696: ifne -> 709
/*     */           //   699: aload #9
/*     */           //   701: aload #10
/*     */           //   703: invokevirtual matches : (Ljava/lang/String;)Z
/*     */           //   706: ifeq -> 716
/*     */           //   709: iconst_1
/*     */           //   710: putstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   713: goto -> 731
/*     */           //   716: aload #6
/*     */           //   718: invokevirtual getAddress : ()Ljava/net/InetAddress;
/*     */           //   721: invokevirtual isLoopbackAddress : ()Z
/*     */           //   724: ifeq -> 731
/*     */           //   727: iconst_1
/*     */           //   728: putstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   731: aload #6
/*     */           //   733: invokevirtual getHostString : ()Ljava/lang/String;
/*     */           //   736: invokevirtual trim : ()Ljava/lang/String;
/*     */           //   739: astore #11
/*     */           //   741: getstatic com/moulberry/axiom/ClientEvents.lastServerAddress : Lnet/minecraft/class_639;
/*     */           //   744: ifnull -> 776
/*     */           //   747: aload #11
/*     */           //   749: aload #10
/*     */           //   751: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */           //   754: ifne -> 768
/*     */           //   757: aload #11
/*     */           //   759: ldc_w '.'
/*     */           //   762: invokevirtual endsWith : (Ljava/lang/String;)Z
/*     */           //   765: ifeq -> 776
/*     */           //   768: getstatic com/moulberry/axiom/ClientEvents.lastServerAddress : Lnet/minecraft/class_639;
/*     */           //   771: invokevirtual method_2952 : ()Ljava/lang/String;
/*     */           //   774: astore #11
/*     */           //   776: getstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   779: ifeq -> 804
/*     */           //   782: aload #11
/*     */           //   784: ldc_w '127.0.0.1'
/*     */           //   787: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */           //   790: ifne -> 830
/*     */           //   793: aload #11
/*     */           //   795: ldc_w 'localhost'
/*     */           //   798: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */           //   801: ifne -> 830
/*     */           //   804: aload #10
/*     */           //   806: aload #11
/*     */           //   808: invokestatic checkServer : (Ljava/lang/String;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;
/*     */           //   811: putstatic com/moulberry/axiom/ClientEvents.allowedOnServerFuture : Ljava/util/concurrent/CompletableFuture;
/*     */           //   814: getstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   817: ifne -> 830
/*     */           //   820: getstatic com/moulberry/axiom/tools/annotation/AnnotationTool.annotationsDisabled : Ljava/util/EnumSet;
/*     */           //   823: getstatic com/moulberry/axiom/tools/annotation/AnnotationsDisabled.UNAVAILABLE : Lcom/moulberry/axiom/tools/annotation/AnnotationsDisabled;
/*     */           //   826: invokevirtual add : (Ljava/lang/Object;)Z
/*     */           //   829: pop
/*     */           //   830: goto -> 837
/*     */           //   833: iconst_0
/*     */           //   834: putstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   837: getstatic com/moulberry/axiom/ClientEvents.allowedOnServerFuture : Ljava/util/concurrent/CompletableFuture;
/*     */           //   840: ifnull -> 942
/*     */           //   843: getstatic com/moulberry/axiom/ClientEvents.allowedOnServerFuture : Ljava/util/concurrent/CompletableFuture;
/*     */           //   846: invokevirtual isDone : ()Z
/*     */           //   849: ifeq -> 942
/*     */           //   852: getstatic com/moulberry/axiom/ClientEvents.allowedOnServerFuture : Ljava/util/concurrent/CompletableFuture;
/*     */           //   855: invokevirtual join : ()Ljava/lang/Object;
/*     */           //   858: checkcast com/moulberry/axiοm/utils/Authorization$ServerAuthorization
/*     */           //   861: astore #5
/*     */           //   863: aload #5
/*     */           //   865: getstatic com/moulberry/axiοm/utils/Authorization$ServerAuthorization.NO : Lcom/moulberry/axiοm/utils/Authorization$ServerAuthorization;
/*     */           //   868: if_acmpne -> 874
/*     */           //   871: goto -> 938
/*     */           //   874: aload #5
/*     */           //   876: getstatic com/moulberry/axiοm/utils/Authorization$ServerAuthorization.YES : Lcom/moulberry/axiοm/utils/Authorization$ServerAuthorization;
/*     */           //   879: if_acmpne -> 889
/*     */           //   882: iconst_1
/*     */           //   883: putstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   886: goto -> 938
/*     */           //   889: aload #5
/*     */           //   891: getstatic com/moulberry/axiοm/utils/Authorization$ServerAuthorization.COMMERCIAL : Lcom/moulberry/axiοm/utils/Authorization$ServerAuthorization;
/*     */           //   894: if_acmpne -> 938
/*     */           //   897: invokestatic hasCommercialLicense : ()Z
/*     */           //   900: ifeq -> 938
/*     */           //   903: iconst_1
/*     */           //   904: putstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   907: getstatic com/moulberry/axiom/tools/annotation/AnnotationTool.annotationsDisabled : Ljava/util/EnumSet;
/*     */           //   910: getstatic com/moulberry/axiom/tools/annotation/AnnotationsDisabled.UNAVAILABLE : Lcom/moulberry/axiom/tools/annotation/AnnotationsDisabled;
/*     */           //   913: invokevirtual remove : (Ljava/lang/Object;)Z
/*     */           //   916: pop
/*     */           //   917: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   920: getfield field_1687 : Lnet/minecraft/class_638;
/*     */           //   923: astore #6
/*     */           //   925: aload #6
/*     */           //   927: ifnull -> 938
/*     */           //   930: aload #6
/*     */           //   932: invokevirtual method_27983 : ()Lnet/minecraft/class_5321;
/*     */           //   935: invokestatic loadCommercialLicenseHistory : (Lnet/minecraft/class_5321;)V
/*     */           //   938: aconst_null
/*     */           //   939: putstatic com/moulberry/axiom/ClientEvents.allowedOnServerFuture : Ljava/util/concurrent/CompletableFuture;
/*     */           //   942: getstatic com/moulberry/axiom/ClientEvents.allowedOnServerFuture : Ljava/util/concurrent/CompletableFuture;
/*     */           //   945: ifnonnull -> 1405
/*     */           //   948: iconst_1
/*     */           //   949: putstatic com/moulberry/axiom/ClientEvents.processedAllowedOnServer : Z
/*     */           //   952: getstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   955: ifeq -> 979
/*     */           //   958: new com/moulberry/axiom/packets/AxiomServerboundHello
/*     */           //   961: dup
/*     */           //   962: bipush #9
/*     */           //   964: getstatic com/moulberry/axiom/utils/DFUHelper.DATA_VERSION : I
/*     */           //   967: invokestatic method_31372 : ()I
/*     */           //   970: invokespecial <init> : (III)V
/*     */           //   973: invokevirtual send : ()V
/*     */           //   976: goto -> 1405
/*     */           //   979: getstatic net/minecraft/class_2583.field_24360 : Lnet/minecraft/class_2583;
/*     */           //   982: new net/minecraft/class_2558
/*     */           //   985: dup
/*     */           //   986: getstatic net/minecraft/class_2558$class_2559.field_11749 : Lnet/minecraft/class_2558$class_2559;
/*     */           //   989: ldc_w 'https://axiom.moulberry.com/commercial'
/*     */           //   992: invokespecial <init> : (Lnet/minecraft/class_2558$class_2559;Ljava/lang/String;)V
/*     */           //   995: invokevirtual method_10958 : (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
/*     */           //   998: new net/minecraft/class_2568
/*     */           //   1001: dup
/*     */           //   1002: getstatic net/minecraft/class_2568$class_5247.field_24342 : Lnet/minecraft/class_2568$class_5247;
/*     */           //   1005: ldc_w 'https://axiom.moulberry.com/commercial'
/*     */           //   1008: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
/*     */           //   1011: invokespecial <init> : (Lnet/minecraft/class_2568$class_5247;Ljava/lang/Object;)V
/*     */           //   1014: invokevirtual method_10949 : (Lnet/minecraft/class_2568;)Lnet/minecraft/class_2583;
/*     */           //   1017: astore #5
/*     */           //   1019: getstatic net/minecraft/class_2583.field_24360 : Lnet/minecraft/class_2583;
/*     */           //   1022: new net/minecraft/class_2558
/*     */           //   1025: dup
/*     */           //   1026: getstatic net/minecraft/class_2558$class_2559.field_11749 : Lnet/minecraft/class_2558$class_2559;
/*     */           //   1029: ldc_w 'https://discord.gg/axiomtool'
/*     */           //   1032: invokespecial <init> : (Lnet/minecraft/class_2558$class_2559;Ljava/lang/String;)V
/*     */           //   1035: invokevirtual method_10958 : (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
/*     */           //   1038: new net/minecraft/class_2568
/*     */           //   1041: dup
/*     */           //   1042: getstatic net/minecraft/class_2568$class_5247.field_24342 : Lnet/minecraft/class_2568$class_5247;
/*     */           //   1045: ldc_w 'https://discord.gg/axiomtool'
/*     */           //   1048: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
/*     */           //   1051: invokespecial <init> : (Lnet/minecraft/class_2568$class_5247;Ljava/lang/Object;)V
/*     */           //   1054: invokevirtual method_10949 : (Lnet/minecraft/class_2568;)Lnet/minecraft/class_2583;
/*     */           //   1057: astore #6
/*     */           //   1059: ldc_w '[Axiom] This server has Axiom, but your client doesn't support multiplayer.'
/*     */           //   1062: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
/*     */           //   1065: getstatic net/minecraft/class_2583.field_24360 : Lnet/minecraft/class_2583;
/*     */           //   1068: ldc_w 16742263
/*     */           //   1071: invokevirtual method_36139 : (I)Lnet/minecraft/class_2583;
/*     */           //   1074: invokevirtual method_27696 : (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
/*     */           //   1077: astore #7
/*     */           //   1079: ldc_w '[Axiom] If you are building on this server for commercial purposes, please support the mod by purchasing a '
/*     */           //   1082: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
/*     */           //   1085: ldc_w 'Commercial License'
/*     */           //   1088: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
/*     */           //   1091: iconst_2
/*     */           //   1092: anewarray net/minecraft/class_124
/*     */           //   1095: dup
/*     */           //   1096: iconst_0
/*     */           //   1097: getstatic net/minecraft/class_124.field_1078 : Lnet/minecraft/class_124;
/*     */           //   1100: aastore
/*     */           //   1101: dup
/*     */           //   1102: iconst_1
/*     */           //   1103: getstatic net/minecraft/class_124.field_1073 : Lnet/minecraft/class_124;
/*     */           //   1106: aastore
/*     */           //   1107: invokevirtual method_27695 : ([Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
/*     */           //   1110: aload #5
/*     */           //   1112: invokevirtual method_27696 : (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
/*     */           //   1115: invokevirtual method_10852 : (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
/*     */           //   1118: getstatic net/minecraft/class_2583.field_24360 : Lnet/minecraft/class_2583;
/*     */           //   1121: ldc_w 16742263
/*     */           //   1124: invokevirtual method_36139 : (I)Lnet/minecraft/class_2583;
/*     */           //   1127: invokevirtual method_27696 : (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
/*     */           //   1130: astore #8
/*     */           //   1132: ldc_w '[Axiom] Otherwise, you can request a whitelist through the '
/*     */           //   1135: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
/*     */           //   1138: ldc_w 'Discord Server'
/*     */           //   1141: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
/*     */           //   1144: iconst_2
/*     */           //   1145: anewarray net/minecraft/class_124
/*     */           //   1148: dup
/*     */           //   1149: iconst_0
/*     */           //   1150: getstatic net/minecraft/class_124.field_1078 : Lnet/minecraft/class_124;
/*     */           //   1153: aastore
/*     */           //   1154: dup
/*     */           //   1155: iconst_1
/*     */           //   1156: getstatic net/minecraft/class_124.field_1073 : Lnet/minecraft/class_124;
/*     */           //   1159: aastore
/*     */           //   1160: invokevirtual method_27695 : ([Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
/*     */           //   1163: aload #6
/*     */           //   1165: invokevirtual method_27696 : (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
/*     */           //   1168: invokevirtual method_10852 : (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
/*     */           //   1171: getstatic net/minecraft/class_2583.field_24360 : Lnet/minecraft/class_2583;
/*     */           //   1174: ldc_w 16742263
/*     */           //   1177: invokevirtual method_36139 : (I)Lnet/minecraft/class_2583;
/*     */           //   1180: invokevirtual method_27696 : (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
/*     */           //   1183: astore #9
/*     */           //   1185: getstatic com/moulberry/axiom/ClientEvents.messageSignatureOne : [B
/*     */           //   1188: ifnull -> 1211
/*     */           //   1191: aload_1
/*     */           //   1192: getfield field_1705 : Lnet/minecraft/class_329;
/*     */           //   1195: invokevirtual method_1743 : ()Lnet/minecraft/class_338;
/*     */           //   1198: new net/minecraft/class_7469
/*     */           //   1201: dup
/*     */           //   1202: getstatic com/moulberry/axiom/ClientEvents.messageSignatureOne : [B
/*     */           //   1205: invokespecial <init> : ([B)V
/*     */           //   1208: invokevirtual method_44812 : (Lnet/minecraft/class_7469;)V
/*     */           //   1211: getstatic com/moulberry/axiom/ClientEvents.messageSignatureTwo : [B
/*     */           //   1214: ifnull -> 1237
/*     */           //   1217: aload_1
/*     */           //   1218: getfield field_1705 : Lnet/minecraft/class_329;
/*     */           //   1221: invokevirtual method_1743 : ()Lnet/minecraft/class_338;
/*     */           //   1224: new net/minecraft/class_7469
/*     */           //   1227: dup
/*     */           //   1228: getstatic com/moulberry/axiom/ClientEvents.messageSignatureTwo : [B
/*     */           //   1231: invokespecial <init> : ([B)V
/*     */           //   1234: invokevirtual method_44812 : (Lnet/minecraft/class_7469;)V
/*     */           //   1237: getstatic com/moulberry/axiom/ClientEvents.messageSignatureThree : [B
/*     */           //   1240: ifnull -> 1263
/*     */           //   1243: aload_1
/*     */           //   1244: getfield field_1705 : Lnet/minecraft/class_329;
/*     */           //   1247: invokevirtual method_1743 : ()Lnet/minecraft/class_338;
/*     */           //   1250: new net/minecraft/class_7469
/*     */           //   1253: dup
/*     */           //   1254: getstatic com/moulberry/axiom/ClientEvents.messageSignatureThree : [B
/*     */           //   1257: invokespecial <init> : ([B)V
/*     */           //   1260: invokevirtual method_44812 : (Lnet/minecraft/class_7469;)V
/*     */           //   1263: invokestatic current : ()Ljava/util/concurrent/ThreadLocalRandom;
/*     */           //   1266: astore #10
/*     */           //   1268: sipush #256
/*     */           //   1271: newarray byte
/*     */           //   1273: astore #11
/*     */           //   1275: aload #10
/*     */           //   1277: aload #11
/*     */           //   1279: invokevirtual nextBytes : ([B)V
/*     */           //   1282: aload #11
/*     */           //   1284: putstatic com/moulberry/axiom/ClientEvents.messageSignatureOne : [B
/*     */           //   1287: sipush #256
/*     */           //   1290: newarray byte
/*     */           //   1292: astore #12
/*     */           //   1294: aload #10
/*     */           //   1296: aload #12
/*     */           //   1298: invokevirtual nextBytes : ([B)V
/*     */           //   1301: aload #12
/*     */           //   1303: putstatic com/moulberry/axiom/ClientEvents.messageSignatureTwo : [B
/*     */           //   1306: sipush #256
/*     */           //   1309: newarray byte
/*     */           //   1311: astore #13
/*     */           //   1313: aload #10
/*     */           //   1315: aload #13
/*     */           //   1317: invokevirtual nextBytes : ([B)V
/*     */           //   1320: aload #13
/*     */           //   1322: putstatic com/moulberry/axiom/ClientEvents.messageSignatureThree : [B
/*     */           //   1325: aload_1
/*     */           //   1326: getfield field_1705 : Lnet/minecraft/class_329;
/*     */           //   1329: invokevirtual method_1743 : ()Lnet/minecraft/class_338;
/*     */           //   1332: aload #7
/*     */           //   1334: new net/minecraft/class_7469
/*     */           //   1337: dup
/*     */           //   1338: getstatic com/moulberry/axiom/ClientEvents.messageSignatureOne : [B
/*     */           //   1341: invokespecial <init> : ([B)V
/*     */           //   1344: invokestatic method_44751 : ()Lnet/minecraft/class_7591;
/*     */           //   1347: invokevirtual method_44811 : (Lnet/minecraft/class_2561;Lnet/minecraft/class_7469;Lnet/minecraft/class_7591;)V
/*     */           //   1350: aload_1
/*     */           //   1351: getfield field_1705 : Lnet/minecraft/class_329;
/*     */           //   1354: invokevirtual method_1743 : ()Lnet/minecraft/class_338;
/*     */           //   1357: aload #8
/*     */           //   1359: new net/minecraft/class_7469
/*     */           //   1362: dup
/*     */           //   1363: getstatic com/moulberry/axiom/ClientEvents.messageSignatureTwo : [B
/*     */           //   1366: invokespecial <init> : ([B)V
/*     */           //   1369: invokestatic method_44751 : ()Lnet/minecraft/class_7591;
/*     */           //   1372: invokevirtual method_44811 : (Lnet/minecraft/class_2561;Lnet/minecraft/class_7469;Lnet/minecraft/class_7591;)V
/*     */           //   1375: aload_1
/*     */           //   1376: getfield field_1705 : Lnet/minecraft/class_329;
/*     */           //   1379: invokevirtual method_1743 : ()Lnet/minecraft/class_338;
/*     */           //   1382: aload #9
/*     */           //   1384: new net/minecraft/class_7469
/*     */           //   1387: dup
/*     */           //   1388: getstatic com/moulberry/axiom/ClientEvents.messageSignatureThree : [B
/*     */           //   1391: invokespecial <init> : ([B)V
/*     */           //   1394: invokestatic method_44751 : ()Lnet/minecraft/class_7591;
/*     */           //   1397: invokevirtual method_44811 : (Lnet/minecraft/class_2561;Lnet/minecraft/class_7469;Lnet/minecraft/class_7591;)V
/*     */           //   1400: goto -> 1405
/*     */           //   1403: astore #5
/*     */           //   1405: invokestatic tick : ()V
/*     */           //   1408: invokestatic tick : ()V
/*     */           //   1411: invokestatic tick : ()V
/*     */           //   1414: invokestatic sendPendingUpdates : ()V
/*     */           //   1417: invokestatic tick : ()V
/*     */           //   1420: invokestatic tick : ()V
/*     */           //   1423: invokestatic tick : ()V
/*     */           //   1426: invokestatic tick : ()V
/*     */           //   1429: invokestatic tick : ()V
/*     */           //   1432: invokestatic tick : ()V
/*     */           //   1435: invokestatic tick : ()V
/*     */           //   1438: aload_3
/*     */           //   1439: fconst_1
/*     */           //   1440: invokevirtual method_5828 : (F)Lnet/minecraft/class_243;
/*     */           //   1443: astore #5
/*     */           //   1445: aload #5
/*     */           //   1447: putstatic com/moulberry/axiom/capabilities/ReplaceMode.lastView : Lnet/minecraft/class_243;
/*     */           //   1450: aload #5
/*     */           //   1452: putstatic com/moulberry/axiom/capabilities/AngelPlacement.lastView : Lnet/minecraft/class_243;
/*     */           //   1455: aload #5
/*     */           //   1457: invokestatic setLastView : (Lnet/minecraft/class_243;)V
/*     */           //   1460: aload #5
/*     */           //   1462: invokestatic setLastView : (Lnet/minecraft/class_243;)V
/*     */           //   1465: aload_2
/*     */           //   1466: getfield serverConfig : Lcom/moulberry/axiom/ServerConfig;
/*     */           //   1469: ifnull -> 1484
/*     */           //   1472: getstatic com/moulberry/axiom/ClientEvents.allowedOnServer : Z
/*     */           //   1475: ifeq -> 1484
/*     */           //   1478: getstatic com/moulberry/axiom/ClientEvents.serverSupportsAxiom : Z
/*     */           //   1481: ifne -> 1562
/*     */           //   1484: getstatic com/moulberry/axiom/ClientEvents.allKeybinds : [Lnet/minecraft/class_304;
/*     */           //   1487: astore #6
/*     */           //   1489: aload #6
/*     */           //   1491: arraylength
/*     */           //   1492: istore #7
/*     */           //   1494: iconst_0
/*     */           //   1495: istore #8
/*     */           //   1497: iload #8
/*     */           //   1499: iload #7
/*     */           //   1501: if_icmpge -> 1528
/*     */           //   1504: aload #6
/*     */           //   1506: iload #8
/*     */           //   1508: aaload
/*     */           //   1509: astore #9
/*     */           //   1511: aload #9
/*     */           //   1513: invokevirtual method_1436 : ()Z
/*     */           //   1516: ifeq -> 1522
/*     */           //   1519: goto -> 1511
/*     */           //   1522: iinc #8, 1
/*     */           //   1525: goto -> 1497
/*     */           //   1528: invokestatic isLocked : ()Z
/*     */           //   1531: ifeq -> 1537
/*     */           //   1534: invokestatic unlock : ()V
/*     */           //   1537: invokestatic isActive : ()Z
/*     */           //   1540: ifeq -> 1546
/*     */           //   1543: invokestatic disable : ()V
/*     */           //   1546: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   1549: invokevirtual isActive : ()Z
/*     */           //   1552: ifeq -> 1561
/*     */           //   1555: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   1558: invokevirtual close : ()V
/*     */           //   1561: return
/*     */           //   1562: getstatic com/moulberry/axiom/ClientEvents$1.$SwitchMap$net$fabricmc$fabric$api$util$TriState : [I
/*     */           //   1565: getstatic com/moulberry/axiom/ClientEvents.setNoPhysicalTrigger : Lnet/fabricmc/fabric/api/util/TriState;
/*     */           //   1568: invokevirtual ordinal : ()I
/*     */           //   1571: iaload
/*     */           //   1572: tableswitch default -> 1600, 1 -> 1608, 2 -> 1617, 3 -> 1621
/*     */           //   1600: new java/lang/IncompatibleClassChangeError
/*     */           //   1603: dup
/*     */           //   1604: invokespecial <init> : ()V
/*     */           //   1607: athrow
/*     */           //   1608: getstatic com/moulberry/axiom/capabilities/Capability.PHANTOM : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   1611: invokevirtual isEnabled : ()Z
/*     */           //   1614: goto -> 1635
/*     */           //   1617: iconst_1
/*     */           //   1618: goto -> 1635
/*     */           //   1621: getstatic com/moulberry/axiom/capabilities/Capability.PHANTOM : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   1624: invokevirtual isEnabled : ()Z
/*     */           //   1627: ifne -> 1634
/*     */           //   1630: iconst_1
/*     */           //   1631: goto -> 1635
/*     */           //   1634: iconst_0
/*     */           //   1635: istore #6
/*     */           //   1637: iload #6
/*     */           //   1639: ifeq -> 1670
/*     */           //   1642: new com/moulberry/axiom/packets/AxiomServerboundSetNoPhysicalTrigger
/*     */           //   1645: dup
/*     */           //   1646: getstatic com/moulberry/axiom/capabilities/Capability.PHANTOM : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   1649: invokevirtual isEnabled : ()Z
/*     */           //   1652: invokespecial <init> : (Z)V
/*     */           //   1655: invokevirtual send : ()V
/*     */           //   1658: getstatic com/moulberry/axiom/capabilities/Capability.PHANTOM : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   1661: invokevirtual isEnabled : ()Z
/*     */           //   1664: invokestatic of : (Z)Lnet/fabricmc/fabric/api/util/TriState;
/*     */           //   1667: putstatic com/moulberry/axiom/ClientEvents.setNoPhysicalTrigger : Lnet/fabricmc/fabric/api/util/TriState;
/*     */           //   1670: getstatic com/moulberry/axiom/ClientEvents.contextMenuKeyBind : Lnet/minecraft/class_304;
/*     */           //   1673: invokevirtual method_1436 : ()Z
/*     */           //   1676: ifeq -> 1690
/*     */           //   1679: aload_0
/*     */           //   1680: getfield value : Z
/*     */           //   1683: ifne -> 1690
/*     */           //   1686: iconst_1
/*     */           //   1687: goto -> 1691
/*     */           //   1690: iconst_0
/*     */           //   1691: istore #7
/*     */           //   1693: aload_0
/*     */           //   1694: iload #7
/*     */           //   1696: ifne -> 1708
/*     */           //   1699: getstatic com/moulberry/axiom/ClientEvents.contextMenuKeyBind : Lnet/minecraft/class_304;
/*     */           //   1702: invokevirtual method_1434 : ()Z
/*     */           //   1705: ifeq -> 1712
/*     */           //   1708: iconst_1
/*     */           //   1709: goto -> 1713
/*     */           //   1712: iconst_0
/*     */           //   1713: putfield value : Z
/*     */           //   1716: aload_1
/*     */           //   1717: getfield field_1755 : Lnet/minecraft/class_437;
/*     */           //   1720: ifnonnull -> 1816
/*     */           //   1723: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   1726: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */           //   1729: getfield shownIntroduction : Z
/*     */           //   1732: ifne -> 1758
/*     */           //   1735: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   1738: new com/moulberry/axiom/screen/AxiomIntroductionScreen
/*     */           //   1741: dup
/*     */           //   1742: invokespecial <init> : ()V
/*     */           //   1745: invokevirtual method_1507 : (Lnet/minecraft/class_437;)V
/*     */           //   1748: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   1751: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */           //   1754: iconst_1
/*     */           //   1755: putfield shownIntroduction : Z
/*     */           //   1758: invokestatic isActive : ()Z
/*     */           //   1761: ifne -> 1794
/*     */           //   1764: aload_3
/*     */           //   1765: invokevirtual method_7337 : ()Z
/*     */           //   1768: ifne -> 1794
/*     */           //   1771: iload #7
/*     */           //   1773: ifeq -> 1794
/*     */           //   1776: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   1779: getfield contextMenu : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryContextMenu;
/*     */           //   1782: getfield autoSwapToCreative : Z
/*     */           //   1785: ifeq -> 1794
/*     */           //   1788: getstatic net/minecraft/class_1934.field_9220 : Lnet/minecraft/class_1934;
/*     */           //   1791: invokestatic changeGameMode : (Lnet/minecraft/class_1934;)V
/*     */           //   1794: getstatic com/moulberry/axiom/ClientEvents.toggleEditorUiKeyBind : Lnet/minecraft/class_304;
/*     */           //   1797: invokevirtual method_1436 : ()Z
/*     */           //   1800: ifeq -> 1816
/*     */           //   1803: invokestatic toggleEnabled : ()V
/*     */           //   1806: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   1809: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */           //   1812: iconst_0
/*     */           //   1813: putfield showOpenEditorTip : Z
/*     */           //   1816: invokestatic isAxiomActive : ()Z
/*     */           //   1819: ifeq -> 1829
/*     */           //   1822: aload_1
/*     */           //   1823: getfield field_1755 : Lnet/minecraft/class_437;
/*     */           //   1826: ifnull -> 1898
/*     */           //   1829: getstatic com/moulberry/axiom/ClientEvents.allKeybinds : [Lnet/minecraft/class_304;
/*     */           //   1832: astore #8
/*     */           //   1834: aload #8
/*     */           //   1836: arraylength
/*     */           //   1837: istore #9
/*     */           //   1839: iconst_0
/*     */           //   1840: istore #10
/*     */           //   1842: iload #10
/*     */           //   1844: iload #9
/*     */           //   1846: if_icmpge -> 1873
/*     */           //   1849: aload #8
/*     */           //   1851: iload #10
/*     */           //   1853: aaload
/*     */           //   1854: astore #11
/*     */           //   1856: aload #11
/*     */           //   1858: invokevirtual method_1436 : ()Z
/*     */           //   1861: ifeq -> 1867
/*     */           //   1864: goto -> 1856
/*     */           //   1867: iinc #10, 1
/*     */           //   1870: goto -> 1842
/*     */           //   1873: invokestatic isLocked : ()Z
/*     */           //   1876: ifeq -> 1882
/*     */           //   1879: invokestatic unlock : ()V
/*     */           //   1882: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   1885: invokevirtual isActive : ()Z
/*     */           //   1888: ifeq -> 1897
/*     */           //   1891: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   1894: invokevirtual close : ()V
/*     */           //   1897: return
/*     */           //   1898: invokestatic isToolSlotActive : ()Z
/*     */           //   1901: ifeq -> 1919
/*     */           //   1904: getstatic com/moulberry/axiom/ClientEvents.builderToolNudgeForwardsKeyBind : Lnet/minecraft/class_304;
/*     */           //   1907: invokevirtual method_1436 : ()Z
/*     */           //   1910: getstatic com/moulberry/axiom/ClientEvents.builderToolNudgeBackwardsKeyBind : Lnet/minecraft/class_304;
/*     */           //   1913: invokevirtual method_1436 : ()Z
/*     */           //   1916: invokestatic handleInput : (ZZ)V
/*     */           //   1919: getstatic com/moulberry/axiom/ClientEvents.toggleEditorUiKeyBind : Lnet/minecraft/class_304;
/*     */           //   1922: invokevirtual method_1436 : ()Z
/*     */           //   1925: ifeq -> 1960
/*     */           //   1928: getstatic com/moulberry/axiom/restrictions/AxiomPermission.EDITOR_USE : Lcom/moulberry/axiom/restrictions/AxiomPermission;
/*     */           //   1931: invokestatic hasPermission : (Lcom/moulberry/axiom/restrictions/AxiomPermission;)Z
/*     */           //   1934: ifne -> 1957
/*     */           //   1937: aload_3
/*     */           //   1938: ldc_w 'The server has disallowed the use of the editor'
/*     */           //   1941: invokestatic method_43470 : (Ljava/lang/String;)Lnet/minecraft/class_5250;
/*     */           //   1944: getstatic net/minecraft/class_124.field_1061 : Lnet/minecraft/class_124;
/*     */           //   1947: invokevirtual method_27692 : (Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
/*     */           //   1950: iconst_0
/*     */           //   1951: invokevirtual method_7353 : (Lnet/minecraft/class_2561;Z)V
/*     */           //   1954: goto -> 1960
/*     */           //   1957: invokestatic toggleEnabled : ()V
/*     */           //   1960: invokestatic isActive : ()Z
/*     */           //   1963: ifeq -> 2098
/*     */           //   1966: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   1969: invokevirtual close : ()V
/*     */           //   1972: invokestatic unlock : ()V
/*     */           //   1975: getstatic com/moulberry/axiom/ClientEvents.teleportablePlayers : Ljava/util/List;
/*     */           //   1978: invokeinterface clear : ()V
/*     */           //   1983: getstatic com/moulberry/axiom/restrictions/AxiomPermission.PLAYER_TELEPORT : Lcom/moulberry/axiom/restrictions/AxiomPermission;
/*     */           //   1986: invokestatic hasPermission : (Lcom/moulberry/axiom/restrictions/AxiomPermission;)Z
/*     */           //   1989: ifeq -> 3153
/*     */           //   1992: aload #4
/*     */           //   1994: invokevirtual method_2880 : ()Ljava/util/Collection;
/*     */           //   1997: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */           //   2002: astore #8
/*     */           //   2004: aload #8
/*     */           //   2006: invokeinterface hasNext : ()Z
/*     */           //   2011: ifeq -> 2095
/*     */           //   2014: aload #8
/*     */           //   2016: invokeinterface next : ()Ljava/lang/Object;
/*     */           //   2021: checkcast net/minecraft/class_640
/*     */           //   2024: astore #9
/*     */           //   2026: aload #9
/*     */           //   2028: invokevirtual method_2966 : ()Lcom/mojang/authlib/GameProfile;
/*     */           //   2031: invokevirtual getId : ()Ljava/util/UUID;
/*     */           //   2034: invokevirtual version : ()I
/*     */           //   2037: iconst_4
/*     */           //   2038: if_icmpeq -> 2044
/*     */           //   2041: goto -> 2004
/*     */           //   2044: aload #9
/*     */           //   2046: invokevirtual method_2966 : ()Lcom/mojang/authlib/GameProfile;
/*     */           //   2049: invokevirtual getId : ()Ljava/util/UUID;
/*     */           //   2052: aload_3
/*     */           //   2053: invokevirtual method_5667 : ()Ljava/util/UUID;
/*     */           //   2056: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */           //   2059: ifeq -> 2065
/*     */           //   2062: goto -> 2004
/*     */           //   2065: getstatic com/moulberry/axiom/ClientEvents.teleportablePlayers : Ljava/util/List;
/*     */           //   2068: aload #9
/*     */           //   2070: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2075: pop
/*     */           //   2076: getstatic com/moulberry/axiom/ClientEvents.teleportablePlayers : Ljava/util/List;
/*     */           //   2079: invokeinterface size : ()I
/*     */           //   2084: bipush #10
/*     */           //   2086: if_icmple -> 2092
/*     */           //   2089: goto -> 2095
/*     */           //   2092: goto -> 2004
/*     */           //   2095: goto -> 3153
/*     */           //   2098: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   2101: invokevirtual isActive : ()Z
/*     */           //   2104: ifeq -> 2246
/*     */           //   2107: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2110: getfield contextMenu : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryContextMenu;
/*     */           //   2113: getfield keybindMode : Lcom/moulberry/axiom/configuration/AltMenuKeybindMode;
/*     */           //   2116: getstatic com/moulberry/axiom/configuration/AltMenuKeybindMode.TOGGLE : Lcom/moulberry/axiom/configuration/AltMenuKeybindMode;
/*     */           //   2119: if_acmpne -> 2129
/*     */           //   2122: iload #7
/*     */           //   2124: istore #8
/*     */           //   2126: goto -> 2143
/*     */           //   2129: aload_0
/*     */           //   2130: getfield value : Z
/*     */           //   2133: ifne -> 2140
/*     */           //   2136: iconst_1
/*     */           //   2137: goto -> 2141
/*     */           //   2140: iconst_0
/*     */           //   2141: istore #8
/*     */           //   2143: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   2146: invokevirtual getActiveScreen : ()Lnet/minecraft/class_437;
/*     */           //   2149: ifnull -> 2180
/*     */           //   2152: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   2155: getfield field_1761 : Lnet/minecraft/class_636;
/*     */           //   2158: astore #9
/*     */           //   2160: aload #9
/*     */           //   2162: ifnull -> 2177
/*     */           //   2165: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   2168: getfield field_1724 : Lnet/minecraft/class_746;
/*     */           //   2171: invokevirtual method_56992 : ()Z
/*     */           //   2174: ifne -> 2180
/*     */           //   2177: iconst_1
/*     */           //   2178: istore #8
/*     */           //   2180: iload #8
/*     */           //   2182: ifeq -> 2194
/*     */           //   2185: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   2188: invokevirtual close : ()V
/*     */           //   2191: goto -> 2243
/*     */           //   2194: getstatic com/moulberry/axiom/ClientEvents.allKeybinds : [Lnet/minecraft/class_304;
/*     */           //   2197: astore #9
/*     */           //   2199: aload #9
/*     */           //   2201: arraylength
/*     */           //   2202: istore #10
/*     */           //   2204: iconst_0
/*     */           //   2205: istore #11
/*     */           //   2207: iload #11
/*     */           //   2209: iload #10
/*     */           //   2211: if_icmpge -> 2233
/*     */           //   2214: aload #9
/*     */           //   2216: iload #11
/*     */           //   2218: aaload
/*     */           //   2219: astore #12
/*     */           //   2221: aload #12
/*     */           //   2223: invokevirtual method_1436 : ()Z
/*     */           //   2226: pop
/*     */           //   2227: iinc #11, 1
/*     */           //   2230: goto -> 2207
/*     */           //   2233: invokestatic isLocked : ()Z
/*     */           //   2236: ifeq -> 2242
/*     */           //   2239: invokestatic unlock : ()V
/*     */           //   2242: return
/*     */           //   2243: goto -> 2296
/*     */           //   2246: iload #7
/*     */           //   2248: ifeq -> 2296
/*     */           //   2251: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2254: getfield internal : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryInternal;
/*     */           //   2257: iconst_0
/*     */           //   2258: putfield showOpenContextMenuTip : Z
/*     */           //   2261: invokestatic isToolSlotActive : ()Z
/*     */           //   2264: ifeq -> 2283
/*     */           //   2267: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   2270: new com/moulberry/axiom/screen/SwitchBuilderToolScreen
/*     */           //   2273: dup
/*     */           //   2274: invokespecial <init> : ()V
/*     */           //   2277: invokevirtual open : (Lnet/minecraft/class_437;)V
/*     */           //   2280: goto -> 2296
/*     */           //   2283: invokestatic getInstance : ()Lcom/moulberry/axiom/ContextMenuManager;
/*     */           //   2286: new com/moulberry/axiom/screen/SwitchHotbarScreen
/*     */           //   2289: dup
/*     */           //   2290: invokespecial <init> : ()V
/*     */           //   2293: invokevirtual open : (Lnet/minecraft/class_437;)V
/*     */           //   2296: getstatic com/moulberry/axiom/ClientEvents.orbitCameraKeyBind : Lnet/minecraft/class_304;
/*     */           //   2299: invokevirtual method_1436 : ()Z
/*     */           //   2302: ifeq -> 2312
/*     */           //   2305: iconst_1
/*     */           //   2306: putstatic com/moulberry/axiom/ClientEvents.waitingForOrbitCameraDepth : Z
/*     */           //   2309: goto -> 2296
/*     */           //   2312: getstatic com/moulberry/axiom/ClientEvents.orbitCameraKeyBind : Lnet/minecraft/class_304;
/*     */           //   2315: invokevirtual method_1434 : ()Z
/*     */           //   2318: ifne -> 2337
/*     */           //   2321: invokestatic isLocked : ()Z
/*     */           //   2324: ifeq -> 2337
/*     */           //   2327: invokestatic unlock : ()V
/*     */           //   2330: aload_3
/*     */           //   2331: getstatic net/minecraft/class_243.field_1353 : Lnet/minecraft/class_243;
/*     */           //   2334: invokevirtual method_18799 : (Lnet/minecraft/class_243;)V
/*     */           //   2337: getstatic com/moulberry/axiom/ClientEvents.jumpToBlockKeyBind : Lnet/minecraft/class_304;
/*     */           //   2340: invokevirtual method_1436 : ()Z
/*     */           //   2343: ifeq -> 2427
/*     */           //   2346: invokestatic raycastBlock : ()Lcom/moulberry/axiom/RayCaster$RaycastResult;
/*     */           //   2349: astore #8
/*     */           //   2351: aload #8
/*     */           //   2353: ifnull -> 2424
/*     */           //   2356: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   2359: getfield field_1687 : Lnet/minecraft/class_638;
/*     */           //   2362: astore #9
/*     */           //   2364: aload #8
/*     */           //   2366: invokevirtual blockPos : ()Lnet/minecraft/class_2338;
/*     */           //   2369: aload #8
/*     */           //   2371: invokevirtual direction : ()Lnet/minecraft/class_2350;
/*     */           //   2374: invokevirtual method_10093 : (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
/*     */           //   2377: astore #10
/*     */           //   2379: aload #10
/*     */           //   2381: invokestatic method_24955 : (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
/*     */           //   2384: astore #11
/*     */           //   2386: new com/moulberry/axiom/packets/AxiomServerboundTeleport
/*     */           //   2389: dup
/*     */           //   2390: aload #9
/*     */           //   2392: invokevirtual method_27983 : ()Lnet/minecraft/class_5321;
/*     */           //   2395: aload #11
/*     */           //   2397: getfield field_1352 : D
/*     */           //   2400: aload #11
/*     */           //   2402: getfield field_1351 : D
/*     */           //   2405: aload #11
/*     */           //   2407: getfield field_1350 : D
/*     */           //   2410: aload_3
/*     */           //   2411: invokevirtual method_36454 : ()F
/*     */           //   2414: aload_3
/*     */           //   2415: invokevirtual method_36455 : ()F
/*     */           //   2418: invokespecial <init> : (Lnet/minecraft/class_5321;DDDFF)V
/*     */           //   2421: invokevirtual send : ()V
/*     */           //   2424: goto -> 2337
/*     */           //   2427: getstatic com/moulberry/axiom/ClientEvents.builderToolSlotKeyBind : Lnet/minecraft/class_304;
/*     */           //   2430: invokevirtual method_1436 : ()Z
/*     */           //   2433: ifeq -> 2463
/*     */           //   2436: invokestatic canUseBuilderTools : ()Z
/*     */           //   2439: ifeq -> 2463
/*     */           //   2442: invokestatic isToolSlotActive : ()Z
/*     */           //   2445: ifeq -> 2459
/*     */           //   2448: invokestatic getToolSlotSelected : ()I
/*     */           //   2451: iconst_1
/*     */           //   2452: iadd
/*     */           //   2453: invokestatic setToolSlotSelected : (I)V
/*     */           //   2456: goto -> 2463
/*     */           //   2459: iconst_1
/*     */           //   2460: invokestatic setToolSlotActive : (Z)V
/*     */           //   2463: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.UNDO : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2466: iconst_0
/*     */           //   2467: invokevirtual isPressed : (Z)Z
/*     */           //   2470: ifeq -> 2481
/*     */           //   2473: getstatic com/moulberry/axiom/UserAction.UNDO : Lcom/moulberry/axiom/UserAction;
/*     */           //   2476: aconst_null
/*     */           //   2477: invokevirtual call : (Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */           //   2480: pop
/*     */           //   2481: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.REDO : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2484: iconst_0
/*     */           //   2485: invokevirtual isPressed : (Z)Z
/*     */           //   2488: ifeq -> 2499
/*     */           //   2491: getstatic com/moulberry/axiom/UserAction.REDO : Lcom/moulberry/axiom/UserAction;
/*     */           //   2494: aconst_null
/*     */           //   2495: invokevirtual call : (Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */           //   2498: pop
/*     */           //   2499: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.COPY_INGAME : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2502: iconst_0
/*     */           //   2503: invokevirtual isPressed : (Z)Z
/*     */           //   2506: ifeq -> 2517
/*     */           //   2509: getstatic com/moulberry/axiom/UserAction.COPY : Lcom/moulberry/axiom/UserAction;
/*     */           //   2512: aconst_null
/*     */           //   2513: invokevirtual call : (Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */           //   2516: pop
/*     */           //   2517: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.PASTE : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2520: iconst_0
/*     */           //   2521: invokevirtual isPressed : (Z)Z
/*     */           //   2524: ifeq -> 2535
/*     */           //   2527: getstatic com/moulberry/axiom/UserAction.PASTE : Lcom/moulberry/axiom/UserAction;
/*     */           //   2530: aconst_null
/*     */           //   2531: invokevirtual call : (Ljava/lang/Object;)Lcom/moulberry/axiom/UserAction$ActionResult;
/*     */           //   2534: pop
/*     */           //   2535: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SHOW_DISPLAY_ENTITY_GIZMOS : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2538: iconst_0
/*     */           //   2539: invokevirtual isPressed : (Z)Z
/*     */           //   2542: ifeq -> 2571
/*     */           //   2545: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2548: getfield entityManipulation : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryEntityManipulation;
/*     */           //   2551: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2554: getfield entityManipulation : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryEntityManipulation;
/*     */           //   2557: getfield showDisplayEntities : Z
/*     */           //   2560: ifne -> 2567
/*     */           //   2563: iconst_1
/*     */           //   2564: goto -> 2568
/*     */           //   2567: iconst_0
/*     */           //   2568: putfield showDisplayEntities : Z
/*     */           //   2571: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SHOW_MARKER_ENTITY_GIZMOS : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2574: iconst_0
/*     */           //   2575: invokevirtual isPressed : (Z)Z
/*     */           //   2578: ifeq -> 2607
/*     */           //   2581: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2584: getfield entityManipulation : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryEntityManipulation;
/*     */           //   2587: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2590: getfield entityManipulation : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryEntityManipulation;
/*     */           //   2593: getfield showMarkerEntities : Z
/*     */           //   2596: ifne -> 2603
/*     */           //   2599: iconst_1
/*     */           //   2600: goto -> 2604
/*     */           //   2603: iconst_0
/*     */           //   2604: putfield showMarkerEntities : Z
/*     */           //   2607: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SHOW_COLLISION_MESH : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2610: iconst_0
/*     */           //   2611: invokevirtual isPressed : (Z)Z
/*     */           //   2614: ifeq -> 2643
/*     */           //   2617: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2620: getfield blockAttributes : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryBlockAttributes;
/*     */           //   2623: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2626: getfield blockAttributes : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryBlockAttributes;
/*     */           //   2629: getfield showCollisionMesh : Z
/*     */           //   2632: ifne -> 2639
/*     */           //   2635: iconst_1
/*     */           //   2636: goto -> 2640
/*     */           //   2639: iconst_0
/*     */           //   2640: putfield showCollisionMesh : Z
/*     */           //   2643: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SHOW_LIGHT_BLOCKS : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2646: iconst_0
/*     */           //   2647: invokevirtual isPressed : (Z)Z
/*     */           //   2650: ifeq -> 2688
/*     */           //   2653: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2656: getfield blockAttributes : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryBlockAttributes;
/*     */           //   2659: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2662: getfield blockAttributes : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryBlockAttributes;
/*     */           //   2665: getfield showLightBlocks : Z
/*     */           //   2668: ifne -> 2675
/*     */           //   2671: iconst_1
/*     */           //   2672: goto -> 2676
/*     */           //   2675: iconst_0
/*     */           //   2676: putfield showLightBlocks : Z
/*     */           //   2679: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   2682: getfield field_1769 : Lnet/minecraft/class_761;
/*     */           //   2685: invokevirtual method_3279 : ()V
/*     */           //   2688: getstatic com/moulberry/axiom/editor/keybinds/Keybinds.SHOW_STRUCTURE_VOID_BLOCKS : Lcom/moulberry/axiom/editor/keybinds/Keybind;
/*     */           //   2691: iconst_0
/*     */           //   2692: invokevirtual isPressed : (Z)Z
/*     */           //   2695: ifeq -> 2733
/*     */           //   2698: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2701: getfield blockAttributes : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryBlockAttributes;
/*     */           //   2704: getstatic com/moulberry/axiom/Axiom.configuration : Lcom/moulberry/axiom/configuration/AxiomConfig;
/*     */           //   2707: getfield blockAttributes : Lcom/moulberry/axiom/configuration/AxiomConfig$SubcategoryBlockAttributes;
/*     */           //   2710: getfield showStructureVoidBlocks : Z
/*     */           //   2713: ifne -> 2720
/*     */           //   2716: iconst_1
/*     */           //   2717: goto -> 2721
/*     */           //   2720: iconst_0
/*     */           //   2721: putfield showStructureVoidBlocks : Z
/*     */           //   2724: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   2727: getfield field_1769 : Lnet/minecraft/class_761;
/*     */           //   2730: invokevirtual method_3279 : ()V
/*     */           //   2733: invokestatic isToolSlotActive : ()Z
/*     */           //   2736: ifne -> 3153
/*     */           //   2739: new java/util/ArrayList
/*     */           //   2742: dup
/*     */           //   2743: invokespecial <init> : ()V
/*     */           //   2746: astore #8
/*     */           //   2748: getstatic com/moulberry/axiom/ClientEvents.toggleNoClipCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2751: invokevirtual method_1436 : ()Z
/*     */           //   2754: ifeq -> 2771
/*     */           //   2757: aload #8
/*     */           //   2759: getstatic com/moulberry/axiom/capabilities/Capability.NO_CLIP : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2762: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2767: pop
/*     */           //   2768: goto -> 2748
/*     */           //   2771: getstatic com/moulberry/axiom/ClientEvents.toggleAngelPlaceCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2774: invokevirtual method_1436 : ()Z
/*     */           //   2777: ifeq -> 2794
/*     */           //   2780: aload #8
/*     */           //   2782: getstatic com/moulberry/axiom/capabilities/Capability.ANGEL_PLACEMENT : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2785: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2790: pop
/*     */           //   2791: goto -> 2771
/*     */           //   2794: getstatic com/moulberry/axiom/ClientEvents.toggleFastPlaceCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2797: invokevirtual method_1436 : ()Z
/*     */           //   2800: ifeq -> 2817
/*     */           //   2803: aload #8
/*     */           //   2805: getstatic com/moulberry/axiom/capabilities/Capability.FAST_PLACE : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2808: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2813: pop
/*     */           //   2814: goto -> 2794
/*     */           //   2817: getstatic com/moulberry/axiom/ClientEvents.toggleInfiniteReachCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2820: invokevirtual method_1436 : ()Z
/*     */           //   2823: ifeq -> 2840
/*     */           //   2826: aload #8
/*     */           //   2828: getstatic com/moulberry/axiom/capabilities/Capability.INFINITE_REACH : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2831: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2836: pop
/*     */           //   2837: goto -> 2817
/*     */           //   2840: getstatic com/moulberry/axiom/ClientEvents.toggleTinkerCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2843: invokevirtual method_1436 : ()Z
/*     */           //   2846: ifeq -> 2863
/*     */           //   2849: aload #8
/*     */           //   2851: getstatic com/moulberry/axiom/capabilities/Capability.TINKER : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2854: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2859: pop
/*     */           //   2860: goto -> 2840
/*     */           //   2863: getstatic com/moulberry/axiom/ClientEvents.toggleNoUpdatesCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2866: invokevirtual method_1436 : ()Z
/*     */           //   2869: ifeq -> 2886
/*     */           //   2872: aload #8
/*     */           //   2874: getstatic com/moulberry/axiom/capabilities/Capability.NO_UPDATES : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2877: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2882: pop
/*     */           //   2883: goto -> 2863
/*     */           //   2886: getstatic com/moulberry/axiom/ClientEvents.toggleForcePlaceCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2889: invokevirtual method_1436 : ()Z
/*     */           //   2892: ifeq -> 2909
/*     */           //   2895: aload #8
/*     */           //   2897: getstatic com/moulberry/axiom/capabilities/Capability.FORCE_PLACE : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2900: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2905: pop
/*     */           //   2906: goto -> 2886
/*     */           //   2909: getstatic com/moulberry/axiom/ClientEvents.toggleReplaceModeCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2912: invokevirtual method_1436 : ()Z
/*     */           //   2915: ifeq -> 2932
/*     */           //   2918: aload #8
/*     */           //   2920: getstatic com/moulberry/axiom/capabilities/Capability.REPLACE_MODE : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2923: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2928: pop
/*     */           //   2929: goto -> 2909
/*     */           //   2932: getstatic com/moulberry/axiom/ClientEvents.toggleBulldozerCapKeyBind : Lnet/minecraft/class_304;
/*     */           //   2935: invokevirtual method_1436 : ()Z
/*     */           //   2938: ifeq -> 2955
/*     */           //   2941: aload #8
/*     */           //   2943: getstatic com/moulberry/axiom/capabilities/Capability.BULLDOZER : Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2946: invokeinterface add : (Ljava/lang/Object;)Z
/*     */           //   2951: pop
/*     */           //   2952: goto -> 2932
/*     */           //   2955: aload #8
/*     */           //   2957: invokeinterface isEmpty : ()Z
/*     */           //   2962: ifne -> 3153
/*     */           //   2965: invokestatic method_1551 : ()Lnet/minecraft/class_310;
/*     */           //   2968: invokevirtual method_1483 : ()Lnet/minecraft/class_1144;
/*     */           //   2971: getstatic net/minecraft/class_3417.field_15015 : Lnet/minecraft/class_6880$class_6883;
/*     */           //   2974: fconst_1
/*     */           //   2975: invokestatic method_47978 : (Lnet/minecraft/class_6880;F)Lnet/minecraft/class_1109;
/*     */           //   2978: invokevirtual method_4873 : (Lnet/minecraft/class_1113;)V
/*     */           //   2981: aload #8
/*     */           //   2983: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */           //   2988: astore #9
/*     */           //   2990: aload #9
/*     */           //   2992: invokeinterface hasNext : ()Z
/*     */           //   2997: ifeq -> 3153
/*     */           //   3000: aload #9
/*     */           //   3002: invokeinterface next : ()Ljava/lang/Object;
/*     */           //   3007: checkcast com/moulberry/axiom/capabilities/Capability
/*     */           //   3010: astore #10
/*     */           //   3012: aload #10
/*     */           //   3014: invokevirtual toggle : ()V
/*     */           //   3017: aload #10
/*     */           //   3019: invokevirtual isEnabled : ()Z
/*     */           //   3022: ifeq -> 3089
/*     */           //   3025: new com/moulberry/axiom/Toasts$Toast
/*     */           //   3028: dup
/*     */           //   3029: ldc_w 'axiom.toasts.enabled'
/*     */           //   3032: iconst_1
/*     */           //   3033: anewarray java/lang/Object
/*     */           //   3036: dup
/*     */           //   3037: iconst_0
/*     */           //   3038: aload #10
/*     */           //   3040: getfield title : Lnet/minecraft/class_2561;
/*     */           //   3043: aastore
/*     */           //   3044: invokestatic method_43469 : (Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/class_5250;
/*     */           //   3047: ldc_w 'axiom:gui/hotbar_swapper.png'
/*     */           //   3050: invokestatic method_60654 : (Ljava/lang/String;)Lnet/minecraft/class_2960;
/*     */           //   3053: ldc_w -16711936
/*     */           //   3056: bipush #100
/*     */           //   3058: aload #10
/*     */           //   3060: invokevirtual ordinal : ()I
/*     */           //   3063: iadd
/*     */           //   3064: bipush #16
/*     */           //   3066: aload #10
/*     */           //   3068: invokevirtual ordinal : ()I
/*     */           //   3071: imul
/*     */           //   3072: bipush #24
/*     */           //   3074: sipush #256
/*     */           //   3077: sipush #256
/*     */           //   3080: invokespecial <init> : (Lnet/minecraft/class_2561;Lnet/minecraft/class_2960;IIIIII)V
/*     */           //   3083: invokestatic addToast : (Lcom/moulberry/axiom/Toasts$Toast;)V
/*     */           //   3086: goto -> 3150
/*     */           //   3089: new com/moulberry/axiom/Toasts$Toast
/*     */           //   3092: dup
/*     */           //   3093: ldc_w 'axiom.toasts.disabled'
/*     */           //   3096: iconst_1
/*     */           //   3097: anewarray java/lang/Object
/*     */           //   3100: dup
/*     */           //   3101: iconst_0
/*     */           //   3102: aload #10
/*     */           //   3104: getfield title : Lnet/minecraft/class_2561;
/*     */           //   3107: aastore
/*     */           //   3108: invokestatic method_43469 : (Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/class_5250;
/*     */           //   3111: ldc_w 'axiom:gui/hotbar_swapper.png'
/*     */           //   3114: invokestatic method_60654 : (Ljava/lang/String;)Lnet/minecraft/class_2960;
/*     */           //   3117: ldc_w -65536
/*     */           //   3120: bipush #100
/*     */           //   3122: aload #10
/*     */           //   3124: invokevirtual ordinal : ()I
/*     */           //   3127: iadd
/*     */           //   3128: bipush #16
/*     */           //   3130: aload #10
/*     */           //   3132: invokevirtual ordinal : ()I
/*     */           //   3135: imul
/*     */           //   3136: bipush #40
/*     */           //   3138: sipush #256
/*     */           //   3141: sipush #256
/*     */           //   3144: invokespecial <init> : (Lnet/minecraft/class_2561;Lnet/minecraft/class_2960;IIIIII)V
/*     */           //   3147: invokestatic addToast : (Lcom/moulberry/axiom/Toasts$Toast;)V
/*     */           //   3150: goto -> 2990
/*     */           //   3153: getstatic com/moulberry/axiom/ClientEvents.allKeybinds : [Lnet/minecraft/class_304;
/*     */           //   3156: astore #8
/*     */           //   3158: aload #8
/*     */           //   3160: arraylength
/*     */           //   3161: istore #9
/*     */           //   3163: iconst_0
/*     */           //   3164: istore #10
/*     */           //   3166: iload #10
/*     */           //   3168: iload #9
/*     */           //   3170: if_icmpge -> 3197
/*     */           //   3173: aload #8
/*     */           //   3175: iload #10
/*     */           //   3177: aaload
/*     */           //   3178: astore #11
/*     */           //   3180: aload #11
/*     */           //   3182: invokevirtual method_1436 : ()Z
/*     */           //   3185: ifeq -> 3191
/*     */           //   3188: goto -> 3180
/*     */           //   3191: iinc #10, 1
/*     */           //   3194: goto -> 3166
/*     */           //   3197: return
/*     */           // Line number table:
/*     */           //   Java source line number -> byte code offset
/*     */           //   #438	-> 0
/*     */           //   #439	-> 18
/*     */           //   #441	-> 25
/*     */           //   #442	-> 37
/*     */           //   #443	-> 41
/*     */           //   #445	-> 47
/*     */           //   #446	-> 51
/*     */           //   #447	-> 55
/*     */           //   #448	-> 59
/*     */           //   #451	-> 63
/*     */           //   #452	-> 67
/*     */           //   #454	-> 73
/*     */           //   #456	-> 76
/*     */           //   #457	-> 79
/*     */           //   #458	-> 82
/*     */           //   #459	-> 85
/*     */           //   #460	-> 88
/*     */           //   #461	-> 91
/*     */           //   #462	-> 97
/*     */           //   #463	-> 100
/*     */           //   #464	-> 103
/*     */           //   #465	-> 108
/*     */           //   #466	-> 111
/*     */           //   #467	-> 114
/*     */           //   #468	-> 125
/*     */           //   #470	-> 131
/*     */           //   #472	-> 159
/*     */           //   #477	-> 165
/*     */           //   #473	-> 168
/*     */           //   #474	-> 170
/*     */           //   #475	-> 181
/*     */           //   #478	-> 194
/*     */           //   #480	-> 197
/*     */           //   #481	-> 203
/*     */           //   #483	-> 212
/*     */           //   #484	-> 218
/*     */           //   #485	-> 221
/*     */           //   #486	-> 227
/*     */           //   #487	-> 233
/*     */           //   #488	-> 239
/*     */           //   #489	-> 242
/*     */           //   #492	-> 245
/*     */           //   #493	-> 254
/*     */           //   #494	-> 267
/*     */           //   #496	-> 274
/*     */           //   #497	-> 284
/*     */           //   #500	-> 296
/*     */           //   #501	-> 300
/*     */           //   #502	-> 304
/*     */           //   #503	-> 308
/*     */           //   #505	-> 314
/*     */           //   #506	-> 318
/*     */           //   #507	-> 323
/*     */           //   #508	-> 328
/*     */           //   #509	-> 336
/*     */           //   #511	-> 342
/*     */           //   #514	-> 421
/*     */           //   #515	-> 444
/*     */           //   #516	-> 450
/*     */           //   #519	-> 451
/*     */           //   #520	-> 460
/*     */           //   #521	-> 471
/*     */           //   #522	-> 486
/*     */           //   #524	-> 489
/*     */           //   #525	-> 504
/*     */           //   #526	-> 513
/*     */           //   #529	-> 517
/*     */           //   #530	-> 523
/*     */           //   #532	-> 527
/*     */           //   #579	-> 539
/*     */           //   #581	-> 546
/*     */           //   #582	-> 558
/*     */           //   #583	-> 564
/*     */           //   #584	-> 568
/*     */           //   #585	-> 583
/*     */           //   #587	-> 590
/*     */           //   #588	-> 600
/*     */           //   #589	-> 608
/*     */           //   #590	-> 615
/*     */           //   #591	-> 630
/*     */           //   #592	-> 642
/*     */           //   #593	-> 654
/*     */           //   #595	-> 666
/*     */           //   #597	-> 679
/*     */           //   #598	-> 709
/*     */           //   #599	-> 716
/*     */           //   #600	-> 727
/*     */           //   #603	-> 731
/*     */           //   #604	-> 741
/*     */           //   #605	-> 768
/*     */           //   #608	-> 776
/*     */           //   #609	-> 804
/*     */           //   #610	-> 814
/*     */           //   #611	-> 820
/*     */           //   #614	-> 830
/*     */           //   #615	-> 833
/*     */           //   #620	-> 837
/*     */           //   #621	-> 852
/*     */           //   #622	-> 863
/*     */           //   #624	-> 874
/*     */           //   #625	-> 882
/*     */           //   #626	-> 889
/*     */           //   #627	-> 903
/*     */           //   #628	-> 907
/*     */           //   #630	-> 917
/*     */           //   #631	-> 925
/*     */           //   #632	-> 930
/*     */           //   #635	-> 938
/*     */           //   #638	-> 942
/*     */           //   #639	-> 948
/*     */           //   #641	-> 952
/*     */           //   #642	-> 958
/*     */           //   #651	-> 979
/*     */           //   #652	-> 1008
/*     */           //   #653	-> 1019
/*     */           //   #654	-> 1048
/*     */           //   #657	-> 1059
/*     */           //   #658	-> 1071
/*     */           //   #659	-> 1079
/*     */           //   #660	-> 1088
/*     */           //   #661	-> 1124
/*     */           //   #662	-> 1132
/*     */           //   #663	-> 1141
/*     */           //   #664	-> 1177
/*     */           //   #666	-> 1185
/*     */           //   #667	-> 1191
/*     */           //   #669	-> 1211
/*     */           //   #670	-> 1217
/*     */           //   #672	-> 1237
/*     */           //   #673	-> 1243
/*     */           //   #676	-> 1263
/*     */           //   #677	-> 1268
/*     */           //   #678	-> 1275
/*     */           //   #679	-> 1282
/*     */           //   #680	-> 1287
/*     */           //   #681	-> 1294
/*     */           //   #682	-> 1301
/*     */           //   #683	-> 1306
/*     */           //   #684	-> 1313
/*     */           //   #685	-> 1320
/*     */           //   #687	-> 1325
/*     */           //   #688	-> 1350
/*     */           //   #689	-> 1375
/*     */           //   #690	-> 1400
/*     */           //   #695	-> 1405
/*     */           //   #696	-> 1408
/*     */           //   #697	-> 1411
/*     */           //   #698	-> 1414
/*     */           //   #699	-> 1417
/*     */           //   #700	-> 1420
/*     */           //   #701	-> 1423
/*     */           //   #702	-> 1426
/*     */           //   #703	-> 1429
/*     */           //   #704	-> 1432
/*     */           //   #706	-> 1435
/*     */           //   #708	-> 1438
/*     */           //   #709	-> 1445
/*     */           //   #710	-> 1450
/*     */           //   #711	-> 1455
/*     */           //   #712	-> 1460
/*     */           //   #714	-> 1465
/*     */           //   #715	-> 1484
/*     */           //   #716	-> 1511
/*     */           //   #715	-> 1522
/*     */           //   #718	-> 1528
/*     */           //   #719	-> 1537
/*     */           //   #720	-> 1546
/*     */           //   #721	-> 1555
/*     */           //   #723	-> 1561
/*     */           //   #726	-> 1562
/*     */           //   #727	-> 1608
/*     */           //   #728	-> 1617
/*     */           //   #729	-> 1621
/*     */           //   #731	-> 1637
/*     */           //   #732	-> 1642
/*     */           //   #733	-> 1658
/*     */           //   #736	-> 1670
/*     */           //   #737	-> 1693
/*     */           //   #739	-> 1716
/*     */           //   #740	-> 1723
/*     */           //   #741	-> 1735
/*     */           //   #742	-> 1748
/*     */           //   #744	-> 1758
/*     */           //   #746	-> 1788
/*     */           //   #748	-> 1794
/*     */           //   #749	-> 1803
/*     */           //   #750	-> 1806
/*     */           //   #754	-> 1816
/*     */           //   #755	-> 1829
/*     */           //   #756	-> 1856
/*     */           //   #755	-> 1867
/*     */           //   #758	-> 1873
/*     */           //   #759	-> 1882
/*     */           //   #760	-> 1891
/*     */           //   #762	-> 1897
/*     */           //   #765	-> 1898
/*     */           //   #766	-> 1904
/*     */           //   #767	-> 1907
/*     */           //   #768	-> 1913
/*     */           //   #766	-> 1916
/*     */           //   #772	-> 1919
/*     */           //   #773	-> 1928
/*     */           //   #774	-> 1937
/*     */           //   #776	-> 1957
/*     */           //   #780	-> 1960
/*     */           //   #781	-> 1966
/*     */           //   #782	-> 1972
/*     */           //   #784	-> 1975
/*     */           //   #786	-> 1983
/*     */           //   #787	-> 1992
/*     */           //   #788	-> 2026
/*     */           //   #789	-> 2044
/*     */           //   #791	-> 2065
/*     */           //   #792	-> 2076
/*     */           //   #793	-> 2089
/*     */           //   #795	-> 2092
/*     */           //   #798	-> 2098
/*     */           //   #800	-> 2107
/*     */           //   #801	-> 2122
/*     */           //   #803	-> 2129
/*     */           //   #806	-> 2143
/*     */           //   #807	-> 2152
/*     */           //   #808	-> 2160
/*     */           //   #809	-> 2177
/*     */           //   #813	-> 2180
/*     */           //   #814	-> 2185
/*     */           //   #816	-> 2194
/*     */           //   #817	-> 2221
/*     */           //   #816	-> 2227
/*     */           //   #819	-> 2233
/*     */           //   #820	-> 2242
/*     */           //   #822	-> 2243
/*     */           //   #823	-> 2251
/*     */           //   #824	-> 2261
/*     */           //   #825	-> 2267
/*     */           //   #827	-> 2283
/*     */           //   #831	-> 2296
/*     */           //   #832	-> 2305
/*     */           //   #836	-> 2312
/*     */           //   #837	-> 2321
/*     */           //   #838	-> 2327
/*     */           //   #839	-> 2330
/*     */           //   #843	-> 2337
/*     */           //   #844	-> 2346
/*     */           //   #845	-> 2351
/*     */           //   #846	-> 2356
/*     */           //   #847	-> 2364
/*     */           //   #848	-> 2379
/*     */           //   #849	-> 2386
/*     */           //   #851	-> 2424
/*     */           //   #853	-> 2427
/*     */           //   #854	-> 2442
/*     */           //   #855	-> 2448
/*     */           //   #857	-> 2459
/*     */           //   #861	-> 2463
/*     */           //   #862	-> 2481
/*     */           //   #863	-> 2499
/*     */           //   #864	-> 2517
/*     */           //   #866	-> 2535
/*     */           //   #867	-> 2545
/*     */           //   #869	-> 2571
/*     */           //   #870	-> 2581
/*     */           //   #872	-> 2607
/*     */           //   #873	-> 2617
/*     */           //   #875	-> 2643
/*     */           //   #876	-> 2653
/*     */           //   #877	-> 2679
/*     */           //   #879	-> 2688
/*     */           //   #880	-> 2698
/*     */           //   #881	-> 2724
/*     */           //   #884	-> 2733
/*     */           //   #885	-> 2739
/*     */           //   #887	-> 2748
/*     */           //   #888	-> 2771
/*     */           //   #889	-> 2794
/*     */           //   #890	-> 2817
/*     */           //   #891	-> 2840
/*     */           //   #892	-> 2863
/*     */           //   #893	-> 2886
/*     */           //   #894	-> 2909
/*     */           //   #895	-> 2932
/*     */           //   #896	-> 2955
/*     */           //   #897	-> 2965
/*     */           //   #898	-> 2981
/*     */           //   #899	-> 3012
/*     */           //   #900	-> 3017
/*     */           //   #901	-> 3025
/*     */           //   #902	-> 3050
/*     */           //   #903	-> 3060
/*     */           //   #901	-> 3083
/*     */           //   #905	-> 3089
/*     */           //   #906	-> 3114
/*     */           //   #907	-> 3124
/*     */           //   #905	-> 3147
/*     */           //   #909	-> 3150
/*     */           //   #914	-> 3153
/*     */           //   #915	-> 3180
/*     */           //   #914	-> 3191
/*     */           //   #917	-> 3197
/*     */           // Local variable table:
/*     */           //   start	length	slot	name	descriptor
/*     */           //   170	24	4	e	Ljava/lang/Exception;
/*     */           //   159	35	3	tool	Lcom/moulberry/axiom/tools/Tool;
/*     */           //   471	15	5	packet	Lcom/moulberry/axiom/packets/AxiomClientboundPacket;
/*     */           //   642	188	7	privateMatcher1	Lcom/moulberry/axiom/utils/IpAddressMatcher;
/*     */           //   654	176	8	privateMatcher2	Lcom/moulberry/axiom/utils/IpAddressMatcher;
/*     */           //   666	164	9	privateMatcher3	Lcom/moulberry/axiom/utils/IpAddressMatcher;
/*     */           //   679	151	10	ip	Ljava/lang/String;
/*     */           //   741	89	11	host	Ljava/lang/String;
/*     */           //   630	203	6	inetSocketAddress	Ljava/net/InetSocketAddress;
/*     */           //   600	237	5	address	Ljava/net/SocketAddress;
/*     */           //   925	13	6	level	Lnet/minecraft/class_1937;
/*     */           //   863	79	5	authorization	Lcom/moulberry/axiοm/utils/Authorization$ServerAuthorization;
/*     */           //   1019	381	5	commercialUrl	Lnet/minecraft/class_2583;
/*     */           //   1059	341	6	discordUrl	Lnet/minecraft/class_2583;
/*     */           //   1079	321	7	one	Lnet/minecraft/class_2561;
/*     */           //   1132	268	8	two	Lnet/minecraft/class_2561;
/*     */           //   1185	215	9	three	Lnet/minecraft/class_2561;
/*     */           //   1268	132	10	random	Ljava/util/Random;
/*     */           //   1275	125	11	bytesOne	[B
/*     */           //   1294	106	12	bytesTwo	[B
/*     */           //   1313	87	13	bytesThree	[B
/*     */           //   1511	11	9	keyMapping	Lnet/minecraft/class_304;
/*     */           //   1856	11	11	keyMapping	Lnet/minecraft/class_304;
/*     */           //   2026	66	9	playerInfo	Lnet/minecraft/class_640;
/*     */           //   2126	3	8	shouldClose	Z
/*     */           //   2160	20	9	gameMode	Lnet/minecraft/class_636;
/*     */           //   2221	6	12	keyMapping	Lnet/minecraft/class_304;
/*     */           //   2143	100	8	shouldClose	Z
/*     */           //   2364	60	9	level	Lnet/minecraft/class_638;
/*     */           //   2379	45	10	blockPosition	Lnet/minecraft/class_2338;
/*     */           //   2386	38	11	position	Lnet/minecraft/class_243;
/*     */           //   2351	73	8	result	Lcom/moulberry/axiom/RayCaster$RaycastResult;
/*     */           //   3012	138	10	capability	Lcom/moulberry/axiom/capabilities/Capability;
/*     */           //   2748	405	8	toggled	Ljava/util/List;
/*     */           //   3180	11	11	keyMapping	Lnet/minecraft/class_304;
/*     */           //   0	3198	0	contextMenuDown	Lcom/moulberry/axiom/utils/BooleanWrapper;
/*     */           //   0	3198	1	client	Lnet/minecraft/class_310;
/*     */           //   318	2880	2	axiom	Lcom/moulberry/axiom/Axiom;
/*     */           //   323	2875	3	player	Lnet/minecraft/class_746;
/*     */           //   336	2862	4	connection	Lnet/minecraft/class_634;
/*     */           //   1445	1753	5	view	Lnet/minecraft/class_243;
/*     */           //   1637	1561	6	shouldSendSetNoPhysicalTrigger	Z
/*     */           //   1693	1505	7	contextMenuPressed	Z
/*     */           // Local variable type table:
/*     */           //   start	length	slot	name	signature
/*     */           //   2748	405	8	toggled	Ljava/util/List<Lcom/moulberry/axiom/capabilities/Capability;>;
/*     */           // Exception table:
/*     */           //   from	to	target	type
/*     */           //   159	165	168	java/lang/Exception
/*     */           //   979	1400	1403	java/lang/Exception
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\ClientEvents.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */