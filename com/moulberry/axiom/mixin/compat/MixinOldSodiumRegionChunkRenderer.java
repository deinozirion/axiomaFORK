/*    */ package com.moulberry.axiom.mixin.compat;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*    */ import com.llamalad7.mixinextras.sugar.Local;
/*    */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*    */ import com.moulberry.mixinconstraints.annotations.IfModLoaded;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Pseudo;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ 
/*    */ 
/*    */ @IfModLoaded("sodium")
/*    */ @Pseudo
/*    */ @Mixin(targets = {"me.jellysquid.mods.sodium.client.render.chunk.DefaultChunkRenderer"}, remap = false)
/*    */ public abstract class MixinOldSodiumRegionChunkRenderer
/*    */ {
/*    */   @WrapOperation(method = {"fillCommandBuffer"}, require = 1, remap = false, at = {@At(value = "INVOKE", target = "Lme/jellysquid/mods/sodium/client/render/chunk/data/SectionRenderDataUnsafe;getSliceMask(J)I", remap = false)})
/*    */   private static int addDrawCommands_sodium(long ptr, Operation<Integer> original, @Local(name = {"chunkX"}) int chunkX, @Local(name = {"chunkY"}) int chunkY, @Local(name = {"chunkZ"}) int chunkZ) {
/* 20 */     if (ChunkRenderOverrider.INSTANCE.isOverridingSection(chunkX, chunkY, chunkZ)) {
/* 21 */       return 0;
/*    */     }
/* 23 */     return ((Integer)original.call(new Object[] { Long.valueOf(ptr) })).intValue();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\compat\MixinOldSodiumRegionChunkRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */