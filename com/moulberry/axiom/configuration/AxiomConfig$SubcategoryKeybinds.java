/*    */ package com.moulberry.axiom.configuration;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.keybinds.Keybind;
/*    */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*    */ import com.moulberry.lattice.annotation.LatticeOption;
/*    */ import com.moulberry.lattice.annotation.widget.LatticeWidgetButton;
/*    */ import com.moulberry.lattice.annotation.widget.LatticeWidgetKeybind;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_437;
/*    */ import net.minecraft.class_6599;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SubcategoryKeybinds
/*    */ {
/*    */   @LatticeOption(title = "axiom.config.keybinds.view_all_ingame_keybinds")
/*    */   @LatticeWidgetButton
/*    */   private transient Runnable viewAllIngameKeybinds = () -> class_310.method_1551().method_1507((class_437)new class_6599((class_310.method_1551()).field_1755, (class_310.method_1551()).field_1690));
/*    */   @LatticeOption(title = "axiom.config.keybinds.view_editor_keybinds")
/*    */   @LatticeWidgetButton
/*    */   private transient Runnable viewEditorKeybinds = () -> {
/*    */       if (!EditorUI.isActive()) {
/*    */         class_310.method_1551().method_1507(null);
/*    */         EditorUI.enable();
/*    */       } 
/*    */       EditorWindowType.KEYBINDS.setOpen(true);
/*    */     };
/*    */   @LatticeOption(title = "axiom.keybinds.copy_ingame", description = "axiom.config.keybinds.copy_ingame.description")
/*    */   @LatticeWidgetKeybind(allowModifiers = true)
/* 82 */   private transient Keybind copyIngameKeybind = Keybinds.COPY_INGAME;
/*    */   
/*    */   @LatticeOption(title = "axiom.keybinds.rotate_placement", description = "axiom.config.keybinds.rotate_placement.description")
/*    */   @LatticeWidgetKeybind(allowModifiers = true)
/* 86 */   private transient Keybind rotatePlacementKeybind = Keybinds.ROTATE_PLACEMENT;
/*    */   
/*    */   @LatticeOption(title = "axiom.keybinds.flip_placement", description = "axiom.config.keybinds.flip_placement.description")
/*    */   @LatticeWidgetKeybind(allowModifiers = true)
/* 90 */   private transient Keybind flipPlacementKeybind = Keybinds.FLIP_PLACEMENT;
/*    */ 
/*    */ 
/*    */   
/* 94 */   public Map<String, String> regularKeybinds = new LinkedHashMap<>();
/* 95 */   public Map<String, String> toolKeybinds = new LinkedHashMap<>();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\configuration\AxiomConfig$SubcategoryKeybinds.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */