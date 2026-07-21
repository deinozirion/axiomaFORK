/*    */ package com.moulberry.axiom.mixin.compat;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.keybinds.Keybind;
/*    */ import com.moulberry.axiom.editor.keybinds.KeybindCategory;
/*    */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*    */ import com.moulberry.mixinconstraints.annotations.IfModLoaded;
/*    */ import net.kyrptonaught.cmdkeybind.MacroTypes.BaseMacro;
/*    */ import net.minecraft.class_3675;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ 
/*    */ 
/*    */ @IfModLoaded("cmdkeybind")
/*    */ @Mixin({BaseMacro.class})
/*    */ public class MixinBaseMacro
/*    */ {
/*    */   @Shadow
/*    */   @Final
/*    */   private class_3675.class_306 modifierKey;
/*    */   
/*    */   @ModifyReturnValue(method = {"isTriggered"}, remap = false, at = {@At("RETURN")})
/*    */   public boolean isTriggered(boolean triggered) {
/* 28 */     if (triggered && AxiomClient.isAxiomActive() && EditorUI.isActive()) {
/* 29 */       boolean shiftMod = (this.modifierKey.method_1444() == 340 || this.modifierKey.method_1444() == 344);
/* 30 */       boolean ctrlMod = (this.modifierKey.method_1444() == 341 || this.modifierKey.method_1444() == 345);
/* 31 */       boolean altMod = (this.modifierKey.method_1444() == 342 || this.modifierKey.method_1444() == 346);
/* 32 */       boolean superMod = (this.modifierKey.method_1444() == 343 || this.modifierKey.method_1444() == 347);
/* 33 */       for (KeybindCategory category : Keybinds.categories) {
/* 34 */         if (!category.preventPassToGame())
/* 35 */           continue;  for (Keybind keybind : category.keybinds()) {
/* 36 */           if (keybind.wouldBePressed(this.primaryKey.method_1444(), shiftMod, ctrlMod, altMod, superMod)) {
/* 37 */             return false;
/*    */           }
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 43 */     return triggered;
/*    */   }
/*    */   
/*    */   @Shadow
/*    */   @Final
/*    */   private class_3675.class_306 primaryKey;
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\compat\MixinBaseMacro.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */