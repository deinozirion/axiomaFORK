/*     */ package com.moulberry.axiom.mixin.render;
/*     */ 
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*     */ import com.llamalad7.mixinextras.sugar.Local;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.capabilities.NoClip;
/*     */ import com.moulberry.axiom.capabilities.ReplaceMode;
/*     */ import com.moulberry.axiom.capabilities.Tinker;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.LevelRendererExt;
/*     */ import com.moulberry.axiom.hooks.WorldRenderHook;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.utils.IrisApiWrapper;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_156;
/*     */ import net.minecraft.class_1921;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3695;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_4599;
/*     */ import net.minecraft.class_4604;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_757;
/*     */ import net.minecraft.class_761;
/*     */ import net.minecraft.class_9779;
/*     */ import net.minecraft.class_9909;
/*     */ import net.minecraft.class_9916;
/*     */ import net.minecraft.class_9922;
/*     */ import net.minecraft.class_9925;
/*     */ import net.minecraft.class_9958;
/*     */ import net.minecraft.class_9960;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.spongepowered.asm.mixin.Final;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.Unique;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*     */ 
/*     */ @Mixin(value = {class_761.class}, priority = 1007)
/*     */ public class MixinLevelRenderer
/*     */   implements LevelRendererExt {
/*     */   @Shadow
/*     */   @Nullable
/*     */   private class_638 field_4085;
/*     */   @Shadow
/*     */   @Final
/*     */   private class_4599 field_20951;
/*     */   @Shadow
/*     */   @Final
/*     */   private class_9960 field_53081;
/*     */   @Unique
/*  65 */   private class_276 overrideTranslucentRenderTarget = null;
/*     */ 
/*     */ 
/*     */   
/*     */   public void axiom$pushTranslucentRenderTarget(class_276 renderTarget) {
/*  70 */     this.overrideTranslucentRenderTarget = renderTarget;
/*     */   }
/*     */ 
/*     */   
/*     */   public void axiom$popTranslucentRenderTarget() {
/*  75 */     this.overrideTranslucentRenderTarget = null;
/*     */   }
/*     */   
/*     */   @Inject(method = {"getTranslucentTarget"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void getMainRenderTarget(CallbackInfoReturnable<class_276> cir) {
/*  80 */     if (this.overrideTranslucentRenderTarget != null) {
/*  81 */       cir.setReturnValue(this.overrideTranslucentRenderTarget);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"compileSections"}, at = {@At("HEAD")})
/*     */   public void compileSections(class_4184 camera, CallbackInfo ci) {
/*  91 */     class_243 position = camera.method_19326();
/*  92 */     ChunkRenderOverrider.INSTANCE.uploadDirty(position.field_1352, position.field_1351, position.field_1350);
/*     */   }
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
/*     */   @Inject(method = {"renderSectionLayer"}, at = {@At("RETURN")})
/*     */   public void renderSectionLayerPost(class_1921 renderType, double d, double e, double f, Matrix4f transform, Matrix4f projection, CallbackInfo ci) {
/* 113 */     ChunkRenderOverrider.AxiomChunkOverrideLayer axiomLayer = ChunkRenderOverrider.AxiomChunkOverrideLayer.fromVanilla(renderType);
/*     */ 
/*     */ 
/*     */     
/* 117 */     class_276 target = class_310.method_1551().method_1522();
/*     */     
/* 119 */     ChunkRenderOverrider.INSTANCE.render(axiomLayer, target, transform, d, e, f);
/*     */   }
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
/*     */   @Inject(method = {"renderLevel"}, at = {@At("HEAD")})
/*     */   public void renderLevelHead(CallbackInfo ci, @Local(argsOnly = true, ordinal = 1) Matrix4f projection) {
/* 137 */     EditorUI.lastProjectionMatrix = projection;
/*     */   }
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
/*     */   @Inject(method = {"method_62214"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/debug/DebugRenderer;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/culling/Frustum;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;DDD)V", shift = At.Shift.AFTER)})
/*     */   public void renderLevelPre(class_9958 fogParameters, class_9779 deltaTracker, class_4184 camera, class_3695 profilerFiller, Matrix4f matrix4f, Matrix4f projection, class_9925 resourceHandle, class_9925 resourceHandle2, class_9925 resourceHandle3, class_9925 resourceHandle4, boolean renderBlockOutline, class_4604 frustum, class_9925 resourceHandle5, CallbackInfo ci) {
/* 154 */     float tickDelta = deltaTracker.method_60637(false);
/* 155 */     long limitTime = class_156.method_648();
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
/* 175 */     if (!AxiomClient.isAxiomActive() || IrisApiWrapper.isUsingShaders())
/*     */       return; 
/* 177 */     this.field_20951.method_23000().method_22993();
/*     */ 
/*     */     
/* 180 */     class_4587 poseStack = new class_4587();
/* 181 */     poseStack.method_34425(matrix4f);
/*     */ 
/*     */     
/* 184 */     RenderHelper.pushModelViewStackWithIdentity();
/*     */     
/* 186 */     WorldRenderHook.renderPre(poseStack, tickDelta, limitTime, camera, projection);
/*     */     
/* 188 */     this.field_20951.method_23000().method_22993();
/*     */     
/* 190 */     RenderHelper.popModelViewStack();
/*     */   }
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
/*     */   @Inject(method = {"renderLevel"}, at = {@At("RETURN")})
/*     */   public void renderLevelLast(class_9922 graphicsResourceAllocator, class_9779 deltaTracker, boolean renderBlockOutline, class_4184 camera, class_757 gameRenderer, Matrix4f matrix4f, Matrix4f projection, CallbackInfo ci) {
/* 207 */     float tickDelta = deltaTracker.method_60637(false);
/* 208 */     long limitTime = class_156.method_648();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     if (!AxiomClient.isAxiomActive() || !IrisApiWrapper.isUsingShaders())
/*     */       return; 
/* 216 */     this.field_20951.method_23000().method_22993();
/*     */ 
/*     */     
/* 219 */     class_4587 poseStack = new class_4587();
/* 220 */     poseStack.method_34425(matrix4f);
/*     */ 
/*     */     
/* 223 */     RenderHelper.pushModelViewStackWithIdentity();
/*     */     
/* 225 */     WorldRenderHook.renderPre(poseStack, tickDelta, limitTime, camera, projection);
/* 226 */     WorldRenderHook.renderPost(poseStack, tickDelta, limitTime, camera, projection);
/*     */     
/* 228 */     this.field_20951.method_23000().method_22993();
/*     */     
/* 230 */     RenderHelper.popModelViewStack();
/*     */   }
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
/*     */   @Inject(method = {"renderLevel"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/Options;getCloudsType()Lnet/minecraft/client/CloudStatus;", shift = At.Shift.BEFORE)})
/*     */   public void renderLevelPost(class_9922 graphicsResourceAllocator, class_9779 deltaTracker, boolean renderBlockOutline, class_4184 camera, class_757 gameRenderer, Matrix4f matrix4f, Matrix4f projection, CallbackInfo ci, @Local class_9909 frameGraphBuilder) {
/* 251 */     float tickDelta = deltaTracker.method_60637(false);
/* 252 */     long limitTime = class_156.method_648();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 258 */     if (!AxiomClient.isAxiomActive() || IrisApiWrapper.isUsingShaders()) {
/*     */       return;
/*     */     }
/* 261 */     class_9916 framePass = frameGraphBuilder.method_61911("axiom_post");
/* 262 */     this.field_53081.field_53091 = framePass.method_61933(this.field_53081.field_53091);
/* 263 */     if (this.field_53081.field_53092 != null) {
/* 264 */       this.field_53081.field_53092 = framePass.method_61933(this.field_53081.field_53092);
/*     */     }
/* 266 */     if (this.field_53081.field_53093 != null) {
/* 267 */       this.field_53081.field_53093 = framePass.method_61933(this.field_53081.field_53093);
/*     */     }
/* 269 */     if (this.field_53081.field_53094 != null) {
/* 270 */       this.field_53081.field_53094 = framePass.method_61933(this.field_53081.field_53094);
/*     */     }
/* 272 */     class_9925<class_276> resourceHandle = this.field_53081.field_53091;
/* 273 */     framePass.method_61929(() -> {
/*     */           this.field_20951.method_23000().method_22993();
/*     */           ((class_276)resourceHandle.get()).method_1235(false);
/*     */           this.field_20951.method_23000().method_22993();
/*     */           class_4587 poseStack = new class_4587();
/*     */           poseStack.method_34425(matrix4f);
/*     */           RenderHelper.pushModelViewStackWithIdentity();
/*     */           WorldRenderHook.renderPost(poseStack, tickDelta, limitTime, camera, projection);
/*     */           this.field_20951.method_23000().method_22993();
/*     */           RenderHelper.popModelViewStack();
/*     */         });
/*     */   }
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
/*     */   @Inject(method = {"renderHitOutline"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void renderHitOutline(class_4587 poseStack, class_4588 vertexConsumer, class_1297 entity, double d, double e, double f, class_2338 blockPos, class_2680 blockState, int colour, CallbackInfo ci) {
/* 304 */     if (ReplaceMode.renderHitOutline(poseStack, this.field_20951.method_23000(), entity, d, e, f, blockPos, blockState)) {
/* 305 */       ci.cancel();
/* 306 */     } else if (Tinker.renderHitOutline(poseStack, vertexConsumer, entity, d, e, f, blockPos, blockState)) {
/* 307 */       ci.cancel();
/*     */     } 
/*     */   }
/*     */   
/*     */   @WrapOperation(method = {"renderLevel"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isSpectator()Z")})
/*     */   public boolean tick_isSpectator(class_746 instance, Operation<Boolean> original) {
/* 313 */     if (NoClip.canNoClip(instance)) {
/* 314 */       return true;
/*     */     }
/* 316 */     return ((Boolean)original.call(new Object[] { instance })).booleanValue();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\render\MixinLevelRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */