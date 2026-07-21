/*    */ package com.moulberry.axiom.mixin.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.ServerPlayerExt;
/*    */ import com.moulberry.axiom.world_properties.AxiomGameRules;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_3222.class})
/*    */ public abstract class MixinServerPlayer
/*    */   implements ServerPlayerExt
/*    */ {
/*    */   @Shadow
/*    */   @Final
/*    */   public MinecraftServer field_13995;
/*    */   
/*    */   @Inject(method = {"isInvulnerableTo"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void isInvulnerableTo(CallbackInfoReturnable<Boolean> cir) {
/* 28 */     if (this.field_13995.method_3767().method_8355(AxiomGameRules.RULE_PLAYERINVULNERABILITY)) {
/* 29 */       cir.setReturnValue(Boolean.valueOf(true));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   @Unique
/*    */   private boolean noPhysicalTrigger = false;
/*    */   
/*    */   public void axiom$setNoPhysicalTrigger(boolean noPhysicalTrigger) {
/* 38 */     this.noPhysicalTrigger = noPhysicalTrigger;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean axiom$isNoPhysicalTrigger() {
/* 43 */     return this.noPhysicalTrigger;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\world_properties\MixinServerPlayer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */