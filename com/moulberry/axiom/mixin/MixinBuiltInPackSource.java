/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.i18n.LocalizationSource;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.class_3288;
/*    */ import net.minecraft.class_7678;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin(value = {class_7678.class}, priority = 900)
/*    */ public class MixinBuiltInPackSource
/*    */ {
/*    */   @Inject(method = {"loadPacks"}, at = {@At("RETURN")})
/*    */   public void loadPacks(Consumer<class_3288> consumer, CallbackInfo ci) {
/* 19 */     if (this instanceof net.minecraft.class_1065)
/* 20 */       LocalizationSource.INSTANCE.method_14453(consumer); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinBuiltInPackSource.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */