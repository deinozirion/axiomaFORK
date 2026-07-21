/*     */ package com.moulberry.axiom.configuration;
/*     */ 
/*     */ import com.moulberry.lattice.annotation.LatticeFormatValues;
/*     */ import com.moulberry.lattice.annotation.LatticeOption;
/*     */ import com.moulberry.lattice.annotation.constraint.LatticeIntRange;
/*     */ import com.moulberry.lattice.annotation.widget.LatticeWidgetButton;
/*     */ import com.moulberry.lattice.annotation.widget.LatticeWidgetSlider;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SubcategoryVisuals
/*     */ {
/*     */   @LatticeOption(title = "axiom.editorui.mainmenu.view.min_brightness", description = "axiom.config.visuals.min_brightness.description")
/*     */   @LatticeFormatValues(formattingString = "%d%%")
/*     */   @LatticeIntRange(min = 0, max = 100, clampMin = 0, clampMax = 100)
/*     */   @LatticeWidgetSlider
/* 102 */   public int minBrightness = 0;
/*     */   
/*     */   @LatticeOption(title = "axiom.editorui.mainmenu.view.liquid_opacity", description = "axiom.config.visuals.liquid_opacity.description")
/*     */   @LatticeFormatValues(formattingString = "%d%%")
/*     */   @LatticeIntRange(min = 0, max = 100, clampMin = 0, clampMax = 100)
/*     */   @LatticeWidgetSlider
/* 108 */   public int liquidOpacity = 100;
/*     */   @LatticeOption(title = "axiom.editorui.mainmenu.view.show_biomes", description = "axiom.config.visuals.show_biomes.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean showBiomes = false;
/*     */   @LatticeOption(title = "axiom.editorui.mainmenu.view.show_annotations", description = "axiom.config.visuals.show_annotations.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean showAnnotations = true;
/*     */   @LatticeOption(title = "axiom.editorui.mainmenu.view.show_ruler", description = "axiom.config.visuals.show_ruler.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean showRuler = true;
/*     */   @LatticeOption(title = "axiom.editorui.mainmenu.view.show_key_presses", description = "axiom.config.visuals.show_key_presses.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean keypressOverlay = false;
/*     */   @LatticeOption(title = "axiom.contextmenu.show_key_hints", description = "axiom.config.visuals.show_key_hints.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean showKeyHints = true;
/*     */   @LatticeOption(title = "axiom.config.visuals.add_blockstate_to_tooltip", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean showBlockStateTooltip = true;
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\AxiomConfig$SubcategoryVisuals.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */