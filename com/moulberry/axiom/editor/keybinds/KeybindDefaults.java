/*    */ package com.moulberry.axiom.editor.keybinds;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KeybindDefaults
/*    */ {
/*    */   public static void loadAxiom() {
/*  8 */     Keybinds.ROTATE_CAMERA.set(-1, false, false, false, false);
/*  9 */     Keybinds.PICK_BLOCK.set(-3, false, false, false, false);
/* 10 */     Keybinds.USE_TOOL.set(-2, false, false, false, false);
/* 11 */     Keybinds.ARCBALL_CAMERA.set(-1, false, true, false, false);
/* 12 */     Keybinds.PAN_CAMERA.set(-2, false, true, false, false);
/* 13 */     Keybinds.CROSSHAIR_CAMERA.set(-2, false, false, false, false);
/* 14 */     Keybinds.ADJUST_RADIUS.set(-3, false, true, false, false);
/*    */     
/* 16 */     Keybinds.UNDO.set(90, false, true, false, false);
/* 17 */     Keybinds.REDO.set(89, false, true, false, false);
/* 18 */     Keybinds.CUT.set(88, false, true, false, false);
/* 19 */     Keybinds.COPY.set(67, false, true, false, false);
/* 20 */     Keybinds.PASTE.set(86, false, true, false, false);
/* 21 */     Keybinds.SAVE_BLUEPRINT.set(80, false, true, false, false);
/*    */     
/* 23 */     Keybinds.SHOW_SELECTION.set(0, false, false, false, false);
/* 24 */     Keybinds.SHOW_BIOMES.set(66, false, true, false, false);
/*    */     
/* 26 */     Keybinds.QUICK_FILL.set(70, false, true, false, false);
/* 27 */     Keybinds.QUICK_REPLACE.set(82, false, true, false, false);
/*    */     
/* 29 */     Keybinds.ROTATE_PLACEMENT.set(82, false, true, false, false);
/* 30 */     Keybinds.FLIP_PLACEMENT.set(70, false, true, false, false);
/*    */     
/* 32 */     Keybinds.useVanillaMovement = true;
/* 33 */     Keybinds.MOVE_QUICK.set(341, false, false, false, false);
/* 34 */     Keybinds.MOVE_FORWARD.set(87, false, false, false, false);
/* 35 */     Keybinds.MOVE_LEFT.set(65, false, false, false, false);
/* 36 */     Keybinds.MOVE_BACKWARD.set(83, false, false, false, false);
/* 37 */     Keybinds.MOVE_RIGHT.set(68, false, false, false, false);
/* 38 */     Keybinds.MOVE_UP.set(32, false, false, false, false);
/* 39 */     Keybinds.MOVE_DOWN.set(340, false, false, false, false);
/*    */   }
/*    */   
/*    */   public static void loadBlender() {
/* 43 */     loadAxiom();
/*    */     
/* 45 */     Keybinds.ROTATE_CAMERA.set(-2, false, false, false, false);
/* 46 */     Keybinds.PICK_BLOCK.set(-1, false, true, false, false);
/* 47 */     Keybinds.USE_TOOL.set(-1, false, false, false, false);
/* 48 */     Keybinds.ARCBALL_CAMERA.set(-3, false, false, false, false);
/* 49 */     Keybinds.PAN_CAMERA.set(-3, false, true, false, false);
/* 50 */     Keybinds.CROSSHAIR_CAMERA.set(-1, false, false, false, false);
/* 51 */     Keybinds.ADJUST_RADIUS.set(-2, false, true, false, false);
/*    */     
/* 53 */     Keybinds.UNDO.set(90, false, true, false, false);
/* 54 */     Keybinds.REDO.set(90, true, true, false, false);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\keybinds\KeybindDefaults.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */