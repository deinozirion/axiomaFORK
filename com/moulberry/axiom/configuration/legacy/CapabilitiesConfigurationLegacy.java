/*    */ package com.moulberry.axiom.configuration.legacy;
/*    */ 
/*    */ import com.moulberry.axiom.configuration.AltMenuKeybindMode;
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import com.moulberry.axiom.configuration.FlightDirection;
/*    */ import net.minecraft.class_3532;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class CapabilitiesConfigurationLegacy
/*    */   extends LegacyAbstractConfigurationCategory
/*    */ {
/*    */   public boolean bulldozer;
/*    */   public boolean replaceMode;
/*    */   public boolean forcePlace;
/*    */   public boolean noUpdates;
/*    */   public boolean tinker;
/*    */   public boolean infiniteReach;
/*    */   public boolean fastPlace;
/*    */   public boolean angelPlacement;
/*    */   public boolean noClip;
/*    */   public boolean phantom;
/*    */   public boolean typeReplace;
/*    */   public int infiniteReachLimit;
/*    */   public float flightMomentum;
/*    */   public boolean flightCameraDirection;
/*    */   public boolean autoSwapToCreative;
/*    */   public boolean tallGrassIsActuallyNotTall;
/*    */   public boolean infiniteRangeMarkers;
/*    */   public boolean autoSwapToOtherHotbarWithItem;
/*    */   public boolean separateEditorAndGameFlightSpeed;
/*    */   public boolean allowClickingHistoryInEditor;
/*    */   public boolean altMenuToggleInsteadOfHold;
/*    */   
/*    */   public CapabilitiesConfigurationLegacy(CommentedConfigurationNode node) {
/* 38 */     super(node);
/*    */     
/* 40 */     node.commentIfAbsent("Capabilities modify the way the player moves and interacts with the world");
/* 41 */     this.bulldozer = ((Boolean)load(Boolean.class, "bulldozer", Boolean.valueOf(true))).booleanValue();
/* 42 */     this.replaceMode = ((Boolean)load(Boolean.class, "replaceMode", Boolean.valueOf(false))).booleanValue();
/* 43 */     this.forcePlace = ((Boolean)load(Boolean.class, "forcePlace", Boolean.valueOf(false))).booleanValue();
/* 44 */     this.noUpdates = ((Boolean)load(Boolean.class, "noUpdates", Boolean.valueOf(false))).booleanValue();
/* 45 */     this.tinker = ((Boolean)load(Boolean.class, "tinker", Boolean.valueOf(true))).booleanValue();
/* 46 */     this.infiniteReach = ((Boolean)load(Boolean.class, "infiniteReach", Boolean.valueOf(false))).booleanValue();
/* 47 */     this.fastPlace = ((Boolean)load(Boolean.class, "fastPlace", Boolean.valueOf(false))).booleanValue();
/* 48 */     this.angelPlacement = ((Boolean)load(Boolean.class, "angelPlacement", Boolean.valueOf(false))).booleanValue();
/* 49 */     this.noClip = ((Boolean)load(Boolean.class, "noClip", Boolean.valueOf(false))).booleanValue();
/* 50 */     this.phantom = ((Boolean)load(Boolean.class, "phantom", Boolean.valueOf(false))).booleanValue();
/*    */     
/* 52 */     this.typeReplace = ((Boolean)load(Boolean.class, "typeReplace", Boolean.valueOf(false))).booleanValue();
/* 53 */     this.infiniteReachLimit = ((Number)load(Number.class, "infiniteReachLimit", Integer.valueOf(-1))).intValue();
/*    */     
/* 55 */     this.flightMomentum = class_3532.method_15363(((Number)load(Number.class, "flightMomentum", Float.valueOf(1.0F))).floatValue(), 0.0F, 1.0F);
/* 56 */     this.flightCameraDirection = ((Boolean)load(Boolean.class, "flightCameraDirection", Boolean.valueOf(false))).booleanValue();
/*    */     
/* 58 */     this.autoSwapToCreative = ((Boolean)load(Boolean.class, "autoSwapToCreative", Boolean.valueOf(true))).booleanValue();
/* 59 */     this.tallGrassIsActuallyNotTall = Boolean.TRUE.equals(load(Boolean.class, "tallGrassIsActuallyNotTall", null));
/* 60 */     this.infiniteRangeMarkers = Boolean.TRUE.equals(load(Boolean.class, "infiniteRangeMarkers", null));
/* 61 */     this.autoSwapToOtherHotbarWithItem = ((Boolean)load(Boolean.class, "autoSwapToOtherHotbarWithItem", Boolean.valueOf(false))).booleanValue();
/* 62 */     this.separateEditorAndGameFlightSpeed = ((Boolean)load(Boolean.class, "separateEditorAndGameFlightSpeed", Boolean.valueOf(false))).booleanValue();
/* 63 */     this.allowClickingHistoryInEditor = ((Boolean)load(Boolean.class, "allowClickingHistoryInEditor", Boolean.valueOf(false))).booleanValue();
/* 64 */     this.altMenuToggleInsteadOfHold = ((Boolean)load(Boolean.class, "altMenuToggleInsteadOfHold", Boolean.valueOf(false))).booleanValue();
/*    */   }
/*    */ 
/*    */   
/*    */   public void applyToNewConfiguration(AxiomConfig newConfiguration) {
/* 69 */     newConfiguration.capabilities.bulldozer = this.bulldozer;
/* 70 */     newConfiguration.capabilities.replaceMode = this.replaceMode;
/* 71 */     newConfiguration.capabilities.forcePlace = this.forcePlace;
/* 72 */     newConfiguration.capabilities.noUpdates = this.noUpdates;
/* 73 */     newConfiguration.capabilities.tinker = this.tinker;
/* 74 */     newConfiguration.capabilities.infiniteReach = this.infiniteReach;
/* 75 */     newConfiguration.capabilities.fastPlace = this.fastPlace;
/* 76 */     newConfiguration.capabilities.angelPlacement = this.angelPlacement;
/* 77 */     newConfiguration.capabilities.noClip = this.noClip;
/* 78 */     newConfiguration.capabilities.phantom = this.phantom;
/* 79 */     newConfiguration.capabilities.typeReplace = this.typeReplace;
/* 80 */     newConfiguration.capabilities.infiniteReachLimit = this.infiniteReachLimit;
/* 81 */     newConfiguration.movement.flightMomentum = Math.max(0, Math.min(100, (int)this.flightMomentum * 100));
/* 82 */     newConfiguration.movement.flightDirection = this.flightCameraDirection ? FlightDirection.CAMERA : FlightDirection.HORIZONTAL;
/* 83 */     newConfiguration.contextMenu.autoSwapToCreative = this.autoSwapToCreative;
/* 84 */     newConfiguration.internal.tallGrassIsActuallyNotTall = this.tallGrassIsActuallyNotTall;
/* 85 */     newConfiguration.contextMenu.autoSwapToOtherHotbarWithItem = this.autoSwapToOtherHotbarWithItem;
/* 86 */     newConfiguration.movement.separateFlightSpeeds = this.separateEditorAndGameFlightSpeed;
/* 87 */     newConfiguration.contextMenu.keybindMode = this.altMenuToggleInsteadOfHold ? AltMenuKeybindMode.TOGGLE : AltMenuKeybindMode.HOLD;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\legacy\CapabilitiesConfigurationLegacy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */