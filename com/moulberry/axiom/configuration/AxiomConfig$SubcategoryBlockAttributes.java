/*     */ package com.moulberry.axiom.configuration;
/*     */ 
/*     */ import com.moulberry.lattice.annotation.LatticeOption;
/*     */ import com.moulberry.lattice.annotation.widget.LatticeWidgetButton;
/*     */ 
/*     */ public class SubcategoryBlockAttributes {
/*     */   @LatticeOption(title = "axiom.block_attributes.show_collision_mesh", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean showCollisionMesh = false;
/*     */   @LatticeOption(title = "axiom.block_attributes.show_light_blocks", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean showLightBlocks = false;
/*     */   @LatticeOption(title = "axiom.block_attributes.show_structure_void_blocks", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean showStructureVoidBlocks = false;
/*     */   @LatticeOption(title = "axiom.block_attributes.expand_hitboxes_to_full_cube", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean expandHitboxesToFullCube = false;
/*     */   @LatticeOption(title = "axiom.block_attributes.make_fluid_hitboxes_solid", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean makeFluidHitboxesSolid = false;
/*     */   @LatticeOption(title = "axiom.block_attributes.prevent_interactions", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean preventInteractions = false;
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\AxiomConfig$SubcategoryBlockAttributes.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */