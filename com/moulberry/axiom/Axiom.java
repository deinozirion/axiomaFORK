/*     */ package com.moulberry.axiom;
/*     */ import com.moulberry.axiom.block_maps.BlockColourMap;
/*     */ import com.moulberry.axiom.blueprint.ServerBlueprintManager;
/*     */ import com.moulberry.axiom.capabilities.BuildSymmetry;
/*     */ import com.moulberry.axiom.configuration.AxiomConfig;
/*     */ import com.moulberry.axiom.configuration.legacy.LegacyConfiguration;
/*     */ import com.moulberry.axiom.displayentity.ItemList;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.tutorial.TutorialManager;
/*     */ import com.moulberry.axiom.hooks.ServerLevelExt;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundCustomBlocks;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundEnable;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundMarkerData;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundMarkerNbtResponse;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundRedoHandshake;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundResponseChunkData;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundResponseEntityData;
/*     */ import com.moulberry.axiom.packets.AxiomClientboundSetWorldProperty;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundMarkerNbtRequest;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundRequestChunkData;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundRequestEntityData;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetGameMode;
/*     */ import com.moulberry.axiom.packets.AxiomServerboundSetNoPhysicalTrigger;
/*     */ import com.moulberry.axiom.packets.blueprint.AxiomClientboundBlueprintManifest;
/*     */ import com.moulberry.axiom.packets.blueprint.AxiomServerboundRequestBlueprint;
/*     */ import com.moulberry.axiom.render.BiomeOverlayRenderer;
/*     */ import com.moulberry.axiom.render.ShaderManager;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.utils.DFUHelper;
/*     */ import com.moulberry.axiom.world_properties.AxiomGameRules;
/*     */ import com.moulberry.axiοm.utils.Authorization;
/*     */ import com.moulberry.lattice.Lattice;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.DirectoryStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import net.fabricmc.api.EnvType;
/*     */ import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
/*     */ import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
/*     */ import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3264;
/*     */ import net.minecraft.class_3300;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_5321;
/*     */ import org.slf4j.LoggerFactory;
/*     */ 
/*     */ public class Axiom implements ModInitializer {
/*  56 */   public static final Logger LOGGER = LoggerFactory.getLogger("axiom");
/*     */   
/*     */   private static Axiom INSTANCE;
/*  59 */   public ServerConfig serverConfig = null;
/*     */   private Path configDirectory;
/*     */   private Path blueprintDirectory;
/*     */   private boolean shouldInitializeServerBlueprints = false;
/*  63 */   public static boolean enableAssertions = FabricLoader.getInstance().isDevelopmentEnvironment();
/*     */   
/*  65 */   public static AxiomConfig configuration = null;
/*  66 */   private static LatticeElements configElements = null;
/*     */   
/*     */   public static Axiom getInstance() {
/*  69 */     return INSTANCE;
/*     */   }
/*     */   
/*     */   public Path getConfigDirectory() {
/*  73 */     return this.configDirectory;
/*     */   }
/*     */   
/*     */   public Path getBlueprintDirectory() {
/*  77 */     return this.blueprintDirectory;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onInitialize() {
/*  82 */     INSTANCE = this;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     LOGGER.info("Initializing " + Authorization.getUserAgent() + ". Build timestamp: " + BuildConfig.BUILD_TIME);
/*     */ 
/*     */     
/*  90 */     AxiomGameRules.register();
/*     */     
/*  92 */     this.configDirectory = FabricLoader.getInstance().getConfigDir().resolve("axiom");
/*     */     
/*  94 */     if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
/*  95 */       DFUHelper.checkContainerFormat();
/*  96 */       IrisApiWrapper.setupIfIrisInstalled();
/*  97 */       NvidiumApiWrapper.setupIfNvidiumInstalled();
/*     */       
/*  99 */       ToolManager.initializeTools();
/*     */       
/* 101 */       configuration = AxiomConfig.tryLoadFromFolder(this.configDirectory);
/* 102 */       LegacyConfiguration.tryLoadAndApplyLegacy(this.configDirectory.resolve("axiom.hocon"), this.configDirectory
/* 103 */           .resolve(".axiominternal.hocon"), configuration);
/*     */       
/* 105 */       Keybinds.load(configuration);
/* 106 */       EditorWindowType.setOpenByName(configuration.internal.openEditorWindowTypes);
/*     */       
/* 108 */       configElements = configuration.createElements();
/*     */       
/* 110 */       if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
/* 111 */         class_310.method_1551().method_63588(() -> Lattice.performTest(configElements));
/*     */       }
/*     */       
/* 114 */       this.blueprintDirectory = this.configDirectory.resolve("blueprints");
/*     */ 
/*     */       
/* 117 */       clearEmptyHistory();
/*     */ 
/*     */       
/* 120 */       String customBlueprintPath = configuration.blueprint.customPath.trim();
/* 121 */       if (!customBlueprintPath.isEmpty()) {
/* 122 */         Path path = Path.of(customBlueprintPath, new String[0]);
/* 123 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) {
/* 124 */           if (Files.isDirectory(path, new java.nio.file.LinkOption[0])) {
/* 125 */             this.blueprintDirectory = path;
/*     */           } else {
/* 127 */             LOGGER.error("Unable to set custom blueprint path, {} is not a directory", path);
/*     */           } 
/*     */         } else {
/* 130 */           LOGGER.error("Unable to set custom blueprint path, folder {} does not exist", path);
/*     */         } 
/*     */       } 
/*     */       
/*     */       try {
/* 135 */         Files.createDirectories(this.blueprintDirectory, (FileAttribute<?>[])new FileAttribute[0]);
/* 136 */       } catch (Exception exception) {}
/*     */       
/* 138 */       Authorization.checkCommercial();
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
/* 153 */       ShaderManager.INSTANCE.register();
/* 154 */       ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener((IdentifiableResourceReloadListener)ShaderManager.INSTANCE);
/* 155 */       ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener((IdentifiableResourceReloadListener)new SimpleSynchronousResourceReloadListener()
/*     */           {
/*     */             public class_2960 getFabricId() {
/* 158 */               return class_2960.method_60654("axiom:blocklist");
/*     */             }
/*     */ 
/*     */             
/*     */             public void method_14491(class_3300 resourceManager) {
/* 163 */               EditorUI.getBlockList().markNeedsReload();
/* 164 */               ItemList.INSTANCE.markDirty();
/* 165 */               BlockColourMap.invalidateCache();
/* 166 */               ChunkedBlockRegion.staticPackReloadIndex++;
/*     */             }
/*     */           });
/*     */       
/* 170 */       TutorialManager.initialize();
/* 171 */       ClientEvents.register();
/*     */     } 
/*     */     
/* 174 */     if (AxiomServer.supportsServerBlueprints()) {
/* 175 */       this.blueprintDirectory = this.configDirectory.resolve("blueprints");
/*     */       
/*     */       try {
/* 178 */         Files.createDirectories(this.blueprintDirectory, (FileAttribute<?>[])new FileAttribute[0]);
/* 179 */       } catch (Exception exception) {}
/*     */       
/* 181 */       this.shouldInitializeServerBlueprints = true;
/*     */     } 
/*     */     
/* 184 */     AxiomServer.register();
/*     */     
/* 186 */     ServerTickEvents.END_WORLD_TICK.register(world -> {
/*     */           ((ServerLevelExt)world).axiom$processTasks();
/*     */           
/*     */           if (this.shouldInitializeServerBlueprints) {
/*     */             this.shouldInitializeServerBlueprints = false;
/*     */             
/*     */             ServerBlueprintManager.initialize(this.blueprintDirectory);
/*     */           } 
/*     */         });
/*     */     
/* 196 */     AxiomClientboundAckWorldProperties.register();
/* 197 */     AxiomClientboundSetWorldProperty.register();
/* 198 */     AxiomClientboundEnable.register();
/* 199 */     AxiomClientboundCustomBlocks.register();
/* 200 */     AxiomClientboundRegisterCustomBlockV2.register();
/* 201 */     AxiomClientboundEditorWarning.register();
/* 202 */     AxiomClientboundIgnoreDisplayEntities.register();
/* 203 */     AxiomClientboundRegisterCustomItems.register();
/* 204 */     AxiomClientboundRedoHandshake.register();
/* 205 */     AxiomClientboundAnnotationUpdate.register();
/* 206 */     AxiomClientboundAddServerHeightmap.register();
/* 207 */     AxiomClientboundResponseChunkData.register();
/* 208 */     AxiomClientboundRegisterWorldProperties.register();
/* 209 */     AxiomClientboundRestrictions.register();
/* 210 */     AxiomClientboundMarkerData.register();
/* 211 */     AxiomClientboundMarkerNbtResponse.register();
/* 212 */     AxiomClientboundBlueprintManifest.register();
/* 213 */     AxiomClientboundResponseBlueprint.register();
/* 214 */     AxiomClientboundResponseEntityData.register();
/* 215 */     AxiomClientboundUpdateAvailableDispatchSends.register();
/*     */ 
/*     */     
/* 218 */     AxiomServerboundHello.register();
/* 219 */     AxiomServerboundAnnotationUpdate.register();
/* 220 */     AxiomServerboundSetTime.register();
/* 221 */     AxiomServerboundSetWorldProperty.register();
/* 222 */     AxiomServerboundSetGameMode.register();
/* 223 */     AxiomServerboundSetNoPhysicalTrigger.register();
/* 224 */     AxiomServerboundSetFlySpeed.register();
/* 225 */     AxiomServerboundTeleport.register();
/* 226 */     AxiomServerboundSetBlock.register();
/* 227 */     AxiomServerboundSetBuffer.register();
/* 228 */     AxiomServerboundRequestChunkData.register();
/* 229 */     AxiomServerboundManipulateEntity.register();
/* 230 */     AxiomServerboundSpawnEntity.register();
/* 231 */     AxiomServerboundDeleteEntity.register();
/* 232 */     AxiomServerboundMarkerNbtRequest.register();
/* 233 */     AxiomServerboundRequestBlueprint.register();
/* 234 */     AxiomServerboundUploadBlueprint.register();
/* 235 */     AxiomServerboundRequestEntityData.register();
/*     */   }
/*     */   
/*     */   public static class_437 createConfigScreen(class_437 oldScreen) {
/* 239 */     Objects.requireNonNull(configuration); return Lattice.createConfigScreen(configElements, configuration::saveToDefaultFolder, oldScreen);
/*     */   }
/*     */   
/*     */   public static void openConfigScreen(class_437 oldScreen) {
/* 243 */     class_310.method_1551().method_1507(createConfigScreen(oldScreen));
/*     */   }
/*     */   
/*     */   private void clearEmptyHistory() {
/* 247 */     Path historyFolder = this.configDirectory.resolve("history");
/* 248 */     if (Files.exists(historyFolder, new java.nio.file.LinkOption[0])) {
/* 249 */       try { DirectoryStream<Path> folders = Files.newDirectoryStream(historyFolder); 
/* 250 */         try { for (Path folder : folders) {
/*     */             boolean isEmpty;
/* 252 */             DirectoryStream<Path> children = Files.newDirectoryStream(folder); 
/* 253 */             try { isEmpty = !children.iterator().hasNext();
/* 254 */               if (children != null) children.close();  } catch (Throwable throwable) { if (children != null)
/* 255 */                 try { children.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  if (isEmpty) {
/* 256 */               Files.delete(folder);
/*     */             }
/*     */           } 
/* 259 */           if (folders != null) folders.close();  } catch (Throwable throwable) { if (folders != null) try { folders.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException e)
/* 260 */       { LOGGER.error("Failed to clear empty history folders", e); }
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   public void dimensionChanged(class_5321<class_1937> resourceKey) {
/* 266 */     ChunkRenderOverrider.INSTANCE.clear();
/* 267 */     BiomeOverlayRenderer.INSTANCE.clear();
/* 268 */     CollisionMeshOverlayRenderer.INSTANCE.clear();
/* 269 */     Dispatcher.reset();
/* 270 */     BuildSymmetry.clear();
/* 271 */     MarkerEntityManipulator.clear();
/*     */     
/* 273 */     if (Authorization.hasCommercialLicense()) {
/* 274 */       AxiomClient.loadCommercialLicenseHistory(resourceKey);
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean isDebugEnvironment() {
/* 279 */     return true;
/*     */   }
/*     */   
/*     */   public static void dbg(String string) {
/* 283 */     LOGGER.info(string);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\Axiom.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */