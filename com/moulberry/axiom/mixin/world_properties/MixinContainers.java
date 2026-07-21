/*    */ package com.moulberry.axiom.mixin.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.world_properties.AxiomGameRules;
/*    */ import net.minecraft.class_1263;
/*    */ import net.minecraft.class_1264;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2371;
/*    */ import net.minecraft.class_3218;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_1264.class})
/*    */ public class MixinContainers
/*    */ {
/*    */   @Inject(method = {"dropContents(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/Container;)V"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private static void dropContents(class_1937 level, class_2338 blockPos, class_1263 container, CallbackInfo ci) {
/* 21 */     if (level instanceof class_3218) { class_3218 serverLevel = (class_3218)level; if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOBLOCKDROPS))
/* 22 */         ci.cancel();  }
/*    */   
/*    */   }
/*    */   
/*    */   @Inject(method = {"dropContents(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/NonNullList;)V"}, at = {@At("HEAD")}, cancellable = true)
/*    */   private static void dropContents(class_1937 level, class_2338 blockPos, class_2371<class_1799> nonNullList, CallbackInfo ci) {
/* 28 */     if (level instanceof class_3218) { class_3218 serverLevel = (class_3218)level; if (!serverLevel.method_64395().method_8355(AxiomGameRules.RULE_DOBLOCKDROPS))
/* 29 */         ci.cancel();  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\world_properties\MixinContainers.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */