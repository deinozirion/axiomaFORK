/*     */ package com.moulberry.axiom.mixin.render;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.render.ShaderManager;
/*     */ import net.minecraft.class_286;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_5944;
/*     */ import net.minecraft.class_6367;
/*     */ import net.minecraft.class_765;
/*     */ import org.spongepowered.asm.mixin.Final;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Mixin({class_765.class})
/*     */ public class MixinLightTexture
/*     */ {
/*     */   @Shadow
/*     */   @Final
/*     */   private class_6367 field_53101;
/*     */   
/*     */   @Inject(method = {"updateLightTexture"}, at = {@At(value = "INVOKE", target = "Lcom/mojang/blaze3d/pipeline/TextureTarget;unbindWrite()V", shift = At.Shift.BEFORE)})
/*     */   public void afterUpdateLightTexture(float f, CallbackInfo ci) {
/* 136 */     if (AxiomClient.isAxiomActive()) {
/* 137 */       float minBrightness = Axiom.configuration.visuals.minBrightness / 100.0F;
/* 138 */       float sqr = minBrightness * minBrightness;
/* 139 */       float factor = 0.2F * minBrightness + 0.8F * sqr * sqr;
/* 140 */       if (factor > 0.01F) {
/* 141 */         RenderSystem.setShaderTexture(0, this.field_53101.method_30277());
/* 142 */         class_5944 shaderProgram = ShaderManager.enableBrightenLightmapShader();
/* 143 */         shaderProgram.method_35785("MinBrightness").method_1251(factor);
/* 144 */         class_287 bufferBuilder = RenderSystem.renderThreadTesselator().method_60827(class_293.class_5596.field_27382, class_290.field_29336);
/* 145 */         bufferBuilder.method_22912(0.0F, 0.0F, 0.0F);
/* 146 */         bufferBuilder.method_22912(1.0F, 0.0F, 0.0F);
/* 147 */         bufferBuilder.method_22912(1.0F, 1.0F, 0.0F);
/* 148 */         bufferBuilder.method_22912(0.0F, 1.0F, 0.0F);
/* 149 */         class_286.method_43433(bufferBuilder.method_60800());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\render\MixinLightTexture.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */