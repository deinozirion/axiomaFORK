/*    */ package com.moulberry.axiom.configuration.legacy;
/*    */ 
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*    */ 
/*    */ class RenderingConfigurationLegacy
/*    */   extends LegacyAbstractConfigurationCategory {
/*    */   public float minBrightness;
/*    */   public float liquidOpacity;
/*    */   public boolean keypressOverlay;
/*    */   public boolean showKeyHints;
/*    */   public boolean showAnnotations;
/*    */   public boolean showRuler;
/*    */   public boolean showDisplayEntities;
/*    */   public boolean showMarkerEntities;
/*    */   public boolean showBuilderToolSlot;
/*    */   public boolean disableChunkRenderOverrider;
/*    */   
/*    */   public RenderingConfigurationLegacy(CommentedConfigurationNode node) {
/* 20 */     super(node);
/* 21 */     this.minBrightness = ((Number)load(Number.class, "minBrightness", Float.valueOf(0.0F))).floatValue();
/* 22 */     this.liquidOpacity = ((Number)load(Number.class, "liquidOpacity", Float.valueOf(1.0F))).floatValue();
/* 23 */     this.keypressOverlay = ((Boolean)load(Boolean.class, "keypressOverlay", Boolean.valueOf(false))).booleanValue();
/* 24 */     this.showKeyHints = ((Boolean)load(Boolean.class, "showKeyHints", Boolean.valueOf(true))).booleanValue();
/* 25 */     this.showAnnotations = ((Boolean)load(Boolean.class, "showAnnotations", Boolean.valueOf(true))).booleanValue();
/* 26 */     this.showRuler = ((Boolean)load(Boolean.class, "showRuler", Boolean.valueOf(true))).booleanValue();
/* 27 */     this.showDisplayEntities = ((Boolean)load(Boolean.class, "showDisplayEntities", Boolean.valueOf(true))).booleanValue();
/* 28 */     this.showMarkerEntities = ((Boolean)load(Boolean.class, "showMarkerEntities", Boolean.valueOf(true))).booleanValue();
/* 29 */     this.showBuilderToolSlot = ((Boolean)load(Boolean.class, "showBuilderToolSlot", Boolean.valueOf(true))).booleanValue();
/* 30 */     this.disableChunkRenderOverrider = ((Boolean)load(Boolean.class, "disableChunkRenderOverrider", Boolean.valueOf(false))).booleanValue();
/*    */   }
/*    */ 
/*    */   
/*    */   public void applyToNewConfiguration(AxiomConfig newConfiguration) {
/* 35 */     newConfiguration.visuals.minBrightness = (int)(this.minBrightness * 100.0F);
/* 36 */     newConfiguration.visuals.liquidOpacity = (int)(this.liquidOpacity * 100.0F);
/* 37 */     newConfiguration.visuals.keypressOverlay = this.keypressOverlay;
/* 38 */     newConfiguration.visuals.showKeyHints = this.showKeyHints;
/* 39 */     newConfiguration.visuals.showAnnotations = this.showAnnotations;
/* 40 */     newConfiguration.visuals.showRuler = this.showRuler;
/* 41 */     newConfiguration.entityManipulation.showDisplayEntities = this.showDisplayEntities;
/* 42 */     newConfiguration.entityManipulation.showMarkerEntities = this.showMarkerEntities;
/* 43 */     newConfiguration.builderTools.showBuilderToolSlot = this.showBuilderToolSlot;
/* 44 */     newConfiguration.internal.disableChunkRenderOverrider = this.disableChunkRenderOverrider;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\legacy\RenderingConfigurationLegacy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */