/*    */ package com.moulberry.axiom.configuration.legacy;
/*    */ 
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import org.spongepowered.configurate.CommentedConfigurationNode;
/*    */ 
/*    */ class BlockAttributesConfigurationLegacy
/*    */   extends LegacyAbstractConfigurationCategory {
/*    */   public boolean showCollisionMesh;
/*    */   public boolean showLightBlocks;
/*    */   public boolean showStructureVoidBlocks;
/*    */   public boolean expandHitboxesToFullCube;
/*    */   public boolean makeFluidHitboxesSolid;
/*    */   public boolean preventInteractions;
/*    */   
/*    */   public BlockAttributesConfigurationLegacy(CommentedConfigurationNode node) {
/* 16 */     super(node);
/*    */     
/* 18 */     this.showCollisionMesh = ((Boolean)load(Boolean.class, "showCollisionMesh", Boolean.valueOf(false))).booleanValue();
/* 19 */     this.showLightBlocks = ((Boolean)load(Boolean.class, "showLightBlocks", Boolean.valueOf(false))).booleanValue();
/* 20 */     this.showStructureVoidBlocks = ((Boolean)load(Boolean.class, "showStructureVoidBlocks", Boolean.valueOf(false))).booleanValue();
/* 21 */     this.expandHitboxesToFullCube = ((Boolean)load(Boolean.class, "expandHitboxesToFullCube", Boolean.valueOf(false))).booleanValue();
/* 22 */     this.makeFluidHitboxesSolid = ((Boolean)load(Boolean.class, "makeFluidHitboxesSolid", Boolean.valueOf(false))).booleanValue();
/* 23 */     this.preventInteractions = ((Boolean)load(Boolean.class, "preventInteractions", Boolean.valueOf(false))).booleanValue();
/*    */   }
/*    */ 
/*    */   
/*    */   public void applyToNewConfiguration(AxiomConfig newConfiguration) {
/* 28 */     newConfiguration.blockAttributes.showCollisionMesh = this.showCollisionMesh;
/* 29 */     newConfiguration.blockAttributes.showLightBlocks = this.showLightBlocks;
/* 30 */     newConfiguration.blockAttributes.showStructureVoidBlocks = this.showStructureVoidBlocks;
/* 31 */     newConfiguration.blockAttributes.expandHitboxesToFullCube = this.expandHitboxesToFullCube;
/* 32 */     newConfiguration.blockAttributes.makeFluidHitboxesSolid = this.makeFluidHitboxesSolid;
/* 33 */     newConfiguration.blockAttributes.preventInteractions = this.preventInteractions;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\legacy\BlockAttributesConfigurationLegacy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */