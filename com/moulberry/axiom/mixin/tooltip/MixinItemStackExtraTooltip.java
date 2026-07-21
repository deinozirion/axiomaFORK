/*    */ package com.moulberry.axiom.mixin.tooltip;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.BlockItemStatePropertiesExt;
/*    */ import com.moulberry.mixinconstraints.annotations.IfMinecraftVersion;
/*    */ import java.util.Set;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_9275;
/*    */ import net.minecraft.class_9322;
/*    */ import net.minecraft.class_9334;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @IfMinecraftVersion(minVersion = "1.20.6", maxVersion = "1.21.4")
/*    */ @Mixin({class_1799.class})
/*    */ public abstract class MixinItemStackExtraTooltip
/*    */   implements class_9322
/*    */ {
/*    */   @Inject(method = {"addAttributeTooltips"}, at = {@At("HEAD")})
/*    */   public void addAttributeTooltips(Consumer<class_2561> consumer, class_1657 player, CallbackInfo ci) {
/* 29 */     class_9275 properties = (class_9275)method_57824(class_9334.field_49623);
/* 30 */     if (properties != null)
/* 31 */       ((BlockItemStatePropertiesExt)properties).axiom$addToTooltip(consumer, Set.of()); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\tooltip\MixinItemStackExtraTooltip.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */