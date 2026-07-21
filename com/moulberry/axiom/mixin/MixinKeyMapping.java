/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*    */ import net.minecraft.class_304;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_315;
/*    */ import net.minecraft.class_3675;
/*    */ import net.minecraft.class_437;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ @Mixin({class_304.class})
/*    */ public class MixinKeyMapping
/*    */ {
/*    */   @Inject(method = {"isDown"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void isDown(CallbackInfoReturnable<Boolean> cir) {
/* 21 */     if (EditorUI.isActive()) {
/* 22 */       if (EditorUI.getIO().getWantTextInput()) {
/* 23 */         cir.setReturnValue(Boolean.valueOf(false));
/*    */         
/*    */         return;
/*    */       } 
/* 27 */       class_304 thisMapping = (class_304)this;
/* 28 */       class_3675.class_307 type = thisMapping.field_1655.method_1442();
/* 29 */       int value = thisMapping.field_1655.method_1444();
/*    */       
/* 31 */       if (Keybinds.hasShiftCtrl && type == class_3675.class_307.field_1668 && (value == 340 || value == 344) && 
/* 32 */         class_437.method_25441()) {
/* 33 */         cir.setReturnValue(Boolean.valueOf(false));
/*    */         
/*    */         return;
/*    */       } 
/* 37 */       if (Keybinds.hasShiftAlt && type == class_3675.class_307.field_1668 && (value == 340 || value == 344) && 
/* 38 */         class_437.method_25443()) {
/* 39 */         cir.setReturnValue(Boolean.valueOf(false));
/*    */         
/*    */         return;
/*    */       } 
/*    */       
/* 44 */       class_315 options = (class_310.method_1551()).field_1690;
/* 45 */       if (!Keybinds.useVanillaMovement) {
/* 46 */         if (thisMapping == options.field_1867) {
/* 47 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_QUICK.isDownIgnoreMods()));
/* 48 */         } else if (thisMapping == options.field_1894) {
/* 49 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_FORWARD.isDownIgnoreMods()));
/* 50 */         } else if (thisMapping == options.field_1913) {
/* 51 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_LEFT.isDownIgnoreMods()));
/* 52 */         } else if (thisMapping == options.field_1881) {
/* 53 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_BACKWARD.isDownIgnoreMods()));
/* 54 */         } else if (thisMapping == options.field_1849) {
/* 55 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_RIGHT.isDownIgnoreMods()));
/* 56 */         } else if (thisMapping == options.field_1903) {
/* 57 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_UP.isDownIgnoreMods()));
/* 58 */         } else if (thisMapping == options.field_1832) {
/* 59 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_DOWN.isDownIgnoreMods()));
/*    */         } 
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   @Inject(method = {"consumeClick"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void isPressed(CallbackInfoReturnable<Boolean> cir) {
/* 67 */     if (EditorUI.isActive()) {
/* 68 */       class_315 options = (class_310.method_1551()).field_1690;
/*    */       
/* 70 */       if (!Keybinds.useVanillaMovement)
/* 71 */         if (this == options.field_1867) {
/* 72 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_QUICK.isPressedIgnoreMods(false)));
/* 73 */         } else if (this == options.field_1894) {
/* 74 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_FORWARD.isPressedIgnoreMods(false)));
/* 75 */         } else if (this == options.field_1913) {
/* 76 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_LEFT.isPressedIgnoreMods(false)));
/* 77 */         } else if (this == options.field_1881) {
/* 78 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_BACKWARD.isPressedIgnoreMods(false)));
/* 79 */         } else if (this == options.field_1849) {
/* 80 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_RIGHT.isPressedIgnoreMods(false)));
/* 81 */         } else if (this == options.field_1903) {
/* 82 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_UP.isPressedIgnoreMods(false)));
/* 83 */         } else if (this == options.field_1832) {
/* 84 */           cir.setReturnValue(Boolean.valueOf(Keybinds.MOVE_DOWN.isPressedIgnoreMods(false)));
/*    */         }  
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinKeyMapping.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */