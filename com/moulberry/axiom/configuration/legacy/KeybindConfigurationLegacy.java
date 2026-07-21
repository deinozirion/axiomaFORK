/*    */ package com.moulberry.axiom.configuration.legacy;
/*    */ 
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.Map;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KeybindConfigurationLegacy
/*    */   extends LegacyAbstractConfigurationCategory
/*    */ {
/*    */   public boolean swapLeftRightClickDisplayEntities;
/*    */   public boolean invertCameraRotate;
/*    */   public boolean useCenterOfScreenForArcball;
/*    */   public boolean pickBlockDrag;
/*    */   public boolean cutAlsoCopiesToClipboard;
/*    */   public boolean builderToolDirectionLock;
/*    */   public int toolSmoothSteps;
/*    */   public boolean forceEnhancedFlight;
/*    */   public boolean useVanillaMovement;
/* 25 */   public Map<String, String> regularKeybinds = new LinkedHashMap<>();
/*    */   public Map<String, String> toolKeybinds;
/*    */   
/*    */   public KeybindConfigurationLegacy(CommentedConfigurationNode node) {
/* 29 */     super(node);
/*    */     
/* 31 */     this.swapLeftRightClickDisplayEntities = ((Boolean)load(Boolean.class, "swapLeftRightClickDisplayEntities", Boolean.valueOf(false))).booleanValue();
/* 32 */     this.invertCameraRotate = ((Boolean)load(Boolean.class, "invertCameraRotate", Boolean.valueOf(false))).booleanValue();
/* 33 */     this.useCenterOfScreenForArcball = ((Boolean)load(Boolean.class, "useCenterOfScreenForArcball", Boolean.valueOf(false))).booleanValue();
/* 34 */     this.pickBlockDrag = ((Boolean)load(Boolean.class, "pickBlockDrag", Boolean.valueOf(true))).booleanValue();
/* 35 */     this.cutAlsoCopiesToClipboard = ((Boolean)load(Boolean.class, "cutAlsoCopiesToClipboard", Boolean.valueOf(false))).booleanValue();
/* 36 */     this.builderToolDirectionLock = ((Boolean)load(Boolean.class, "builderToolDirectionLock", Boolean.valueOf(true))).booleanValue();
/* 37 */     this.toolSmoothSteps = ((Integer)load(Integer.class, "toolSmoothSteps", Integer.valueOf(0))).intValue();
/*    */     
/* 39 */     this.forceEnhancedFlight = ((Boolean)load(Boolean.class, "useEnhancedFlight", Boolean.valueOf(true))).booleanValue();
/* 40 */     this.useVanillaMovement = ((Boolean)load(Boolean.class, "useVanillaMovement", Boolean.valueOf(true))).booleanValue();
/*    */     
/* 42 */     this.toolKeybinds = load((Class)Map.class, "toolKeybinds", new LinkedHashMap<>());
/*    */     
/* 44 */     Keybinds.loadLegacy(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public void applyToNewConfiguration(AxiomConfig newConfiguration) {
/* 49 */     newConfiguration.entityManipulation.swapLeftRightClick = this.swapLeftRightClickDisplayEntities;
/* 50 */     newConfiguration.internal.invertCameraRotate = this.invertCameraRotate;
/* 51 */     newConfiguration.internal.useCenterOfScreenForArcball = this.useCenterOfScreenForArcball;
/* 52 */     newConfiguration.internal.pickBlockDrag = this.pickBlockDrag;
/* 53 */     newConfiguration.internal.cutAlsoCopiesToClipboard = this.cutAlsoCopiesToClipboard;
/* 54 */     newConfiguration.builderTools.directionLock = this.builderToolDirectionLock;
/* 55 */     newConfiguration.editor.toolStabilization = this.toolSmoothSteps / 10.0F;
/*    */     
/* 57 */     newConfiguration.movement.syncIngameMovementWithEditorUI = !this.forceEnhancedFlight;
/* 58 */     newConfiguration.internal.useVanillaMovementForEditor = this.useVanillaMovement;
/*    */     
/* 60 */     newConfiguration.keybinds.regularKeybinds = this.regularKeybinds;
/* 61 */     newConfiguration.keybinds.toolKeybinds = this.toolKeybinds;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\legacy\KeybindConfigurationLegacy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */