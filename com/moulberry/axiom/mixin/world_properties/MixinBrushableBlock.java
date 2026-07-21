/*    */ package com.moulberry.axiom.mixin.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.AxiomGameRules;
/*    */ import net.minecraft.class_10225;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_3218;
/*    */ import net.minecraft.class_4538;
/*    */ import net.minecraft.class_5819;
/*    */ import net.minecraft.class_8170;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ @Mixin({class_8170.class})
/*    */ public class MixinBrushableBlock
/*    */ {
/*    */   @Inject(method = {"onPlace"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void onPlace(class_2680 blockState, class_1937 level, class_2338 blockPos, class_2680 blockState2, boolean bl, CallbackInfo ci) {
/* 25 */     if (level instanceof class_3218) { class_3218 serverLevel = (class_3218)level; if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOBLOCKGRAVITY)) {
/* 26 */         ci.cancel();
/*    */       } }
/*    */   
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"updateShape"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void updateShape(class_2680 blockState, class_4538 levelAccessor, class_10225 scheduledTickAccess, class_2338 blockPos, class_2350 direction, class_2338 blockPos2, class_2680 blockState2, class_5819 randomSource, CallbackInfoReturnable<class_2680> cir) {
/* 36 */     if (levelAccessor instanceof class_3218) { class_3218 serverLevel = (class_3218)levelAccessor; if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOBLOCKGRAVITY))
/* 37 */         cir.setReturnValue(blockState);  }
/*    */   
/*    */   }
/*    */   
/*    */   @Inject(method = {"tick"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/item/FallingBlockEntity;fall(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/entity/item/FallingBlockEntity;", shift = At.Shift.BEFORE)}, cancellable = true)
/*    */   public void tick(class_2680 blockState, class_3218 serverLevel, class_2338 blockPos, class_5819 randomSource, CallbackInfo ci) {
/* 43 */     if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOBLOCKGRAVITY))
/* 44 */       ci.cancel(); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\world_properties\MixinBrushableBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */