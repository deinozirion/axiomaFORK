/*    */ package com.moulberry.axiom.mixin.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.AxiomGameRules;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_1936;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2586;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_3218;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_2248.class})
/*    */ public class MixinBlock
/*    */ {
/*    */   @Inject(method = {"dropResources(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private static void dropResources(class_2680 blockState, class_1937 level, class_2338 blockPos, CallbackInfo ci) {
/* 23 */     if (level instanceof class_3218) { class_3218 serverLevel = (class_3218)level; if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOBLOCKDROPS))
/* 24 */         ci.cancel();  }
/*    */   
/*    */   }
/*    */   
/*    */   @Inject(method = {"dropResources(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;)V"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private static void dropResources(class_2680 blockState, class_1936 levelAccessor, class_2338 blockPos, class_2586 blockEntity, CallbackInfo ci) {
/* 30 */     if (levelAccessor instanceof class_3218) { class_3218 serverLevel = (class_3218)levelAccessor; if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOBLOCKDROPS))
/* 31 */         ci.cancel();  }
/*    */   
/*    */   }
/*    */   
/*    */   @Inject(method = {"dropResources(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)V"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private static void dropResources(class_2680 blockState, class_1937 level, class_2338 blockPos, class_2586 blockEntity, class_1297 entity, class_1799 itemStack, CallbackInfo ci) {
/* 37 */     if (level instanceof class_3218) { class_3218 serverLevel = (class_3218)level; if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOBLOCKDROPS))
/* 38 */         ci.cancel();  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\world_properties\MixinBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */