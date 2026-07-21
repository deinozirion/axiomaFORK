/*     */ package com.moulberry.axiom.configuration;
/*     */ 
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.lattice.annotation.LatticeOption;
/*     */ import com.moulberry.lattice.annotation.widget.LatticeWidgetButton;
/*     */ import com.moulberry.lattice.annotation.widget.LatticeWidgetKeybind;
/*     */ import net.minecraft.class_304;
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
/*     */ public class SubcategoryContextMenu
/*     */ {
/*     */   @LatticeOption(title = "axiom.config.context_menu.keybind")
/*     */   @LatticeWidgetKeybind
/* 143 */   private transient class_304 contextMenuKeybind = ClientEvents.contextMenuKeyBind;
/*     */   
/*     */   @LatticeOption(title = "axiom.config.context_menu.keybind_mode")
/*     */   @LatticeWidgetButton
/* 147 */   public AltMenuKeybindMode keybindMode = AltMenuKeybindMode.HOLD;
/*     */   @LatticeOption(title = "axiom.config.context_menu.auto_swap_to_creative", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean autoSwapToCreative = true;
/*     */   @LatticeOption(title = "axiom.config.context_menu.auto_swap_to_hotbar_with_item", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean autoSwapToOtherHotbarWithItem = false;
/*     */   @LatticeOption(title = "axiom.config.context_menu.global_hotbars", description = "!!.description")
/*     */   @LatticeWidgetButton
/*     */   public boolean globalHotbars = false;
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\AxiomConfig$SubcategoryContextMenu.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */