/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.StaticValues;
/*    */ import com.moulberry.axiom.displayentity.ItemList;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.i18n.LocalizationLoader;
/*    */ import net.minecraft.class_1076;
/*    */ import net.minecraft.class_2477;
/*    */ import net.minecraft.class_3300;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_1076.class})
/*    */ public class MixinLanguageManager
/*    */ {
/*    */   @Shadow
/*    */   private String field_5323;
/*    */   
/*    */   @Inject(method = {"onResourceManagerReload"}, at = {@At("RETURN")})
/*    */   public void onReload(class_3300 resourceManager, CallbackInfo ci) {
/* 25 */     StaticValues.shouldReloadResourcesForLanguage = false;
/*    */     
/* 27 */     AxiomI18n.setLanguage(class_2477.method_10517());
/* 28 */     LocalizationLoader.languageChanged(this.field_5323);
/* 29 */     EditorUI.initFonts(this.field_5323);
/* 30 */     EditorUI.getBlockList().markNeedsReload();
/* 31 */     ItemList.INSTANCE.markDirty();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinLanguageManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */