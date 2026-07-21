/*    */ package com.moulberry.axiom.mixin.world_properties;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*    */ import com.moulberry.axiom.world_properties.AxiomGameRules;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2344;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_3218;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_2344.class})
/*    */ public class MixinFarmBlock
/*    */ {
/*    */   @WrapOperation(method = {"fallOn"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/FarmBlock;turnToDirt(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V")})
/*    */   public void fallOnTurnToDirt(@Nullable class_1297 entity, class_2680 blockState, class_1937 level, class_2338 blockPos, Operation<Void> original) {
/* 23 */     if (level instanceof class_3218) { class_3218 serverLevel = (class_3218)level; if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOTRAMPLEFARMLAND))
/*    */         return;  }
/*    */     
/* 26 */     original.call(new Object[] { entity, blockState, level, blockPos });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\world_properties\MixinFarmBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */