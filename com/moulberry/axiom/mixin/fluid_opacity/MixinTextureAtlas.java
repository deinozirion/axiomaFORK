/*    */ package com.moulberry.axiom.mixin.fluid_opacity;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.hooks.SpriteContentsExt;
/*    */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*    */ import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandler;
/*    */ import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
/*    */ import net.minecraft.class_1044;
/*    */ import net.minecraft.class_1058;
/*    */ import net.minecraft.class_1059;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_3610;
/*    */ import net.minecraft.class_3611;
/*    */ import net.minecraft.class_4696;
/*    */ import net.minecraft.class_7764;
/*    */ import net.minecraft.class_7923;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_1059.class})
/*    */ public abstract class MixinTextureAtlas
/*    */   extends class_1044 {
/*    */   @Shadow
/*    */   @Final
/*    */   private class_2960 field_21749;
/*    */   @Unique
/* 32 */   private static int lastOpacity = 255;
/*    */ 
/*    */   
/*    */   @Shadow
/*    */   @Final
/*    */   @Deprecated
/*    */   public static class_2960 field_5275;
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"cycleAnimationFrames"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureAtlas;bind()V", shift = At.Shift.AFTER)})
/*    */   public void cycleAnimationFrames(CallbackInfo ci) {
/* 44 */     if (this.field_21749.equals(field_5275)) {
/* 45 */       int opacity = (int)(Axiom.configuration.visuals.liquidOpacity / 100.0F * 255.0F);
/*    */       
/* 47 */       if (lastOpacity == opacity && opacity >= 255)
/* 48 */         return;  lastOpacity = opacity;
/*    */       
/* 50 */       for (class_3611 fluid : class_7923.field_41173) {
/* 51 */         FluidRenderHandler fluidRenderHandler = FluidRenderHandlerRegistry.INSTANCE.get(fluid);
/* 52 */         if (fluidRenderHandler == null)
/*    */           continue; 
/* 54 */         class_3610 fluidState = fluid.method_15785();
/*    */         
/*    */         try {
/* 57 */           if ((ChunkRenderOverrider.AxiomChunkOverrideLayer.fromVanilla(class_4696.method_23680(fluidState))).isTranslucent) {
/* 58 */             for (class_1058 sprite : fluidRenderHandler.getFluidSprites(null, null, fluidState)) {
/*    */               try {
/* 60 */                 if (sprite != null) {
/* 61 */                   class_7764 contents = sprite.method_45851();
/* 62 */                   ((SpriteContentsExt)contents).axiom$setOpacity(opacity, sprite.method_35806(), sprite.method_35807());
/* 63 */                   if (contents.method_45817().count() <= 1L)
/*    */                   {
/*    */ 
/*    */                     
/* 67 */                     contents.method_45809(sprite.method_35806(), sprite.method_35807());
/*    */                   }
/*    */                 } 
/* 70 */               } catch (Exception exception) {}
/*    */             } 
/*    */           }
/* 73 */         } catch (Exception exception) {}
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\fluid_opacity\MixinTextureAtlas.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */