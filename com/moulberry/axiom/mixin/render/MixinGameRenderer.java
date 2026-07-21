/*     */ package com.moulberry.axiom.mixin.render;
/*     */ 
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.capabilities.Capability;
/*     */ import com.moulberry.axiom.capabilities.ReplaceMode;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.GameRendererExt;
/*     */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*     */ import com.moulberry.axiom.restrictions.ClientRestrictions;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_315;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_757;
/*     */ import org.spongepowered.asm.mixin.Final;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.Redirect;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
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
/*     */ @Mixin({class_757.class})
/*     */ public abstract class MixinGameRenderer
/*     */   implements GameRendererExt
/*     */ {
/*     */   @Shadow
/*     */   @Final
/*     */   class_310 field_4015;
/*     */   
/*     */   @Shadow
/*     */   public abstract void method_3203();
/*     */   
/*     */   @Redirect(method = {"render"}, at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;pauseOnLostFocus:Z"))
/*     */   public boolean getPauseOnLostFocus(class_315 instance) {
/*  56 */     return (!EditorUI.isActive() && instance.field_1837);
/*     */   }
/*     */   
/*     */   @Inject(method = {"renderItemInHand"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void renderItemInHand(CallbackInfo ci) {
/*  61 */     if (EditorUI.isActive()) {
/*  62 */       ci.cancel();
/*     */     }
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
/*     */   @Inject(method = {"pick(F)V"}, at = {@At("RETURN")})
/*     */   public void pickReturn(float f, CallbackInfo ci) {
/*  76 */     if (!AxiomClient.isAxiomActive())
/*  77 */       return;  if (!BuilderToolManager.isToolSlotActive() && Capability.INFINITE_REACH.isEnabled() && this.field_4015.field_1765 != null && this.field_4015.field_1765
/*  78 */       .method_17783() == class_239.class_240.field_1333) {
/*  79 */       class_1297 entity = this.field_4015.method_1560();
/*  80 */       if (entity == null)
/*  81 */         return;  if (this.field_4015.field_1687 == null)
/*     */         return; 
/*  83 */       int infiniteReachLimit = ClientRestrictions.getInfiniteReachLimit();
/*  84 */       if (infiniteReachLimit < 0) {
/*  85 */         class_243 eye = entity.method_5836(f);
/*  86 */         class_243 view = entity.method_5828(1.0F);
/*     */         
/*  88 */         RayCaster.RaycastResult result = RayCaster.raycast((class_1937)this.field_4015.field_1687, eye, view, false, false);
/*     */ 
/*     */         
/*  91 */         if (result != null) {
/*  92 */           this.field_4015.field_1765 = (class_239)new class_3965(result.getLocation(), result.direction(), result.blockPos(), false);
/*     */         }
/*     */       } else {
/*  95 */         this.field_4015.field_1765 = entity.method_5745(infiniteReachLimit, f, false);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Inject(method = {"pick(F)V"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void pickHead(float f, CallbackInfo ci) {
/* 102 */     if (!AxiomClient.isAxiomActive())
/* 103 */       return;  if (BuilderToolManager.isToolSlotActive()) {
/* 104 */       class_1297 entity = this.field_4015.method_1560();
/* 105 */       if (entity == null)
/* 106 */         return;  if (this.field_4015.field_1687 == null)
/*     */         return; 
/* 108 */       class_243 eye = entity.method_5836(f);
/* 109 */       class_243 view = entity.method_5828(1.0F);
/*     */       
/* 111 */       RayCaster.RaycastResult result = RayCaster.raycast((class_1937)this.field_4015.field_1687, eye, view, false, false);
/*     */ 
/*     */       
/* 114 */       if (result != null) {
/* 115 */         this.field_4015.field_1765 = (class_239)new class_3965(result.getLocation(), result.direction(), result.blockPos(), false);
/*     */       } else {
/* 117 */         class_243 to = eye.method_1031(view.field_1352 * 64.0D, view.field_1351 * 64.0D, view.field_1350 * 64.0D);
/* 118 */         this.field_4015.field_1765 = (class_239)class_3965.method_17778(to, PositionUtils.getNearestDirection(view.field_1352, view.field_1351, view.field_1350), class_2338.method_49638((class_2374)to));
/*     */       } 
/*     */       
/* 121 */       ci.cancel();
/*     */     } 
/*     */   }
/*     */   
/*     */   @Inject(method = {"shouldRenderBlockOutline"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void shouldRenderBlockOutline(CallbackInfoReturnable<Boolean> cir) {
/* 127 */     if (EditorUI.isActive()) {
/* 128 */       ReplaceMode.releaseChunkRenderOverrider();
/* 129 */       cir.setReturnValue(Boolean.valueOf(false));
/* 130 */     } else if (DisplayEntityManipulator.hoveredGizmoPart()) {
/* 131 */       cir.setReturnValue(Boolean.valueOf(false));
/* 132 */     } else if (MarkerEntityManipulator.hoveredGizmoPart()) {
/* 133 */       cir.setReturnValue(Boolean.valueOf(false));
/*     */     } 
/*     */     
/* 136 */     if (BuilderToolManager.isToolSlotActive()) {
/* 137 */       ReplaceMode.releaseChunkRenderOverrider();
/*     */       
/* 139 */       class_239 hitResult = this.field_4015.field_1765;
/* 140 */       cir.setReturnValue(Boolean.valueOf((hitResult != null && hitResult.method_17783() == class_239.class_240.field_1332 && 
/* 141 */             BuilderToolManager.shouldRenderBlockOutline(((class_3965)hitResult).method_17777()))));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\render\MixinGameRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */