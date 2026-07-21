/*    */ package com.moulberry.axiom.configuration.legacy;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*    */ import org.spongepowered.configurate.hocon.HoconConfigurationLoader;
/*    */ 
/*    */ 
/*    */ public class LegacyConfiguration
/*    */ {
/*    */   public static void tryLoadAndApplyLegacy(Path mainPath, Path internalPath, AxiomConfig newConfiguration) {
/* 15 */     boolean appliedMainConfig = false;
/*    */     try {
/* 17 */       if (Files.exists(mainPath, new java.nio.file.LinkOption[0]) && Files.size(mainPath) > 1L) {
/* 18 */         HoconConfigurationLoader mainLoader = ((HoconConfigurationLoader.Builder)HoconConfigurationLoader.builder().path(mainPath)).build();
/* 19 */         CommentedConfigurationNode mainRoot = (CommentedConfigurationNode)mainLoader.load();
/*    */         
/* 21 */         CapabilitiesConfigurationLegacy capabilities = new CapabilitiesConfigurationLegacy((CommentedConfigurationNode)mainRoot.node(new Object[] { "capabilities" }));
/* 22 */         BlockAttributesConfigurationLegacy blockAttributes = new BlockAttributesConfigurationLegacy((CommentedConfigurationNode)mainRoot.node(new Object[] { "blockAttributes" }));
/* 23 */         RenderingConfigurationLegacy rendering = new RenderingConfigurationLegacy((CommentedConfigurationNode)mainRoot.node(new Object[] { "rendering" }));
/* 24 */         KeybindConfigurationLegacy keybind = new KeybindConfigurationLegacy((CommentedConfigurationNode)mainRoot.node(new Object[] { "keybinds" }));
/* 25 */         BlueprintConfigurationLegacy blueprint = new BlueprintConfigurationLegacy((CommentedConfigurationNode)mainRoot.node(new Object[] { "blueprint" }));
/*    */         
/* 27 */         capabilities.applyToNewConfiguration(newConfiguration);
/* 28 */         blockAttributes.applyToNewConfiguration(newConfiguration);
/* 29 */         rendering.applyToNewConfiguration(newConfiguration);
/* 30 */         keybind.applyToNewConfiguration(newConfiguration);
/* 31 */         blueprint.applyToNewConfiguration(newConfiguration);
/* 32 */         appliedMainConfig = true;
/*    */       } 
/* 34 */     } catch (Exception e) {
/* 35 */       Axiom.LOGGER.error("Failed to load and apply legacy main config", e);
/*    */     } 
/*    */     
/* 38 */     boolean appliedInternalConfig = false;
/*    */     try {
/* 40 */       if (Files.exists(internalPath, new java.nio.file.LinkOption[0]) && Files.size(internalPath) > 1L) {
/* 41 */         HoconConfigurationLoader internalLoader = ((HoconConfigurationLoader.Builder)HoconConfigurationLoader.builder().path(internalPath)).build();
/* 42 */         CommentedConfigurationNode internalRoot = (CommentedConfigurationNode)internalLoader.load();
/* 43 */         InternalConfigurationLegacy internal = new InternalConfigurationLegacy(internalRoot);
/*    */         
/* 45 */         internal.applyToNewConfiguration(newConfiguration);
/* 46 */         appliedInternalConfig = true;
/*    */       } 
/* 48 */     } catch (Exception e) {
/* 49 */       Axiom.LOGGER.error("Failed to load and apply legacy internal config", e);
/*    */     } 
/*    */     
/* 52 */     if (appliedMainConfig || appliedInternalConfig) {
/* 53 */       newConfiguration.saveToDefaultFolder();
/*    */     }
/*    */     
/* 56 */     if (appliedMainConfig) {
/*    */       try {
/* 58 */         Files.deleteIfExists(mainPath);
/* 59 */       } catch (IOException e) {
/* 60 */         Axiom.LOGGER.error("Failed to delete legacy main config", e);
/*    */       } 
/*    */     }
/* 63 */     if (appliedInternalConfig)
/*    */       try {
/* 65 */         Files.deleteIfExists(internalPath);
/* 66 */       } catch (IOException e) {
/* 67 */         Axiom.LOGGER.error("Failed to delete legacy internal config", e);
/*    */       }  
/*    */   }
/*    */   
/*    */   private static void init() {}
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\legacy\LegacyConfiguration.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */