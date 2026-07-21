/*     */ package com.moulberry.axiom.mixin;
/*     */ 
/*     */ import com.llamalad7.mixinextras.injector.WrapWithCondition;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.ContextMenuManager;
/*     */ import com.moulberry.axiom.GeneralGameFeatures;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.capabilities.AngelPlacement;
/*     */ import com.moulberry.axiom.capabilities.Bulldozer;
/*     */ import com.moulberry.axiom.capabilities.Capability;
/*     */ import com.moulberry.axiom.capabilities.FastPlace;
/*     */ import com.moulberry.axiom.clipboard.Placement;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.MinecraftExt;
/*     */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*     */ import com.moulberry.axiom.render.BiomeOverlayRenderer;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.CollisionMeshOverlayRenderer;
/*     */ import com.moulberry.axiom.render.ShaderManager;
/*     */ import com.moulberry.axiom.screen.CreativeColourScreen;
/*     */ import com.moulberry.axiom.screen.CreativeGradientScreen;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import net.minecraft.class_1041;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1661;
/*     */ import net.minecraft.class_1747;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2596;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_2846;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_315;
/*     */ import net.minecraft.class_329;
/*     */ import net.minecraft.class_434;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_4599;
/*     */ import net.minecraft.class_481;
/*     */ import net.minecraft.class_5455;
/*     */ import net.minecraft.class_634;
/*     */ import net.minecraft.class_636;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_7225;
/*     */ import net.minecraft.class_746;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.spongepowered.asm.mixin.Final;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Mutable;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.Unique;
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
/*     */ 
/*     */ 
/*     */ @Mixin(value = {class_310.class}, priority = 1001)
/*     */ public abstract class MixinMinecraft
/*     */   implements MinecraftExt
/*     */ {
/*     */   @Shadow
/*     */   public class_437 field_1755;
/*     */   @Shadow
/*     */   private int field_1752;
/*     */   @Shadow
/*     */   @Final
/*     */   private class_1041 field_1704;
/*     */   @Shadow
/*     */   @Final
/*     */   public class_329 field_1705;
/*     */   @Shadow
/*     */   @Nullable
/*     */   public class_239 field_1765;
/*     */   @Shadow
/*     */   @Nullable
/*     */   public class_636 field_1761;
/*     */   @Shadow
/*     */   @Nullable
/*     */   public class_746 field_1724;
/*     */   
/*     */   @Inject(method = {"pickBlock"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void pickBlockInfinite(CallbackInfo ci) {
/* 106 */     if (this.field_1765 != null && this.field_1765.method_17783() != class_239.class_240.field_1333) {
/*     */       return;
/*     */     }
/* 109 */     if (!Capability.INFINITE_REACH.isEnabled()) {
/*     */       return;
/*     */     }
/* 112 */     class_243 eye = this.field_1724.method_5836(1.0F);
/* 113 */     class_243 view = this.field_1724.method_5828(1.0F);
/*     */     
/* 115 */     RayCaster.RaycastResult result = RayCaster.raycast((class_1937)this.field_1687, eye, view, false, false);
/*     */     
/* 117 */     if (result != null && GeneralGameFeatures.tryAxiomPickBlock(this.field_1724, (class_1937)this.field_1687, result.blockPos(), true, class_437.method_25441(), false))
/* 118 */       ci.cancel();  } @Shadow @Nullable public class_638 field_1687; @Shadow @Final
/*     */   public class_315 field_1690; @Shadow
/*     */   public int field_1771; @Shadow
/*     */   @Final
/*     */   @Mutable
/*     */   private class_276 field_1689; @Shadow
/*     */   public abstract class_1297 method_1560(); @Shadow
/*     */   protected abstract void method_29041(String paramString); @Shadow
/*     */   public abstract class_4599 method_22940(); @Inject(method = {"startUseItem"}, at = {@At(value = "HEAD", target = "Lnet/minecraft/client/Minecraft;startUseItem()V")}, cancellable = true)
/* 127 */   public void startUseItem(CallbackInfo ci) { if (!AxiomClient.isAxiomActive())
/*     */       return; 
/* 129 */     if (this.field_1761.method_2923() || this.field_1724.method_3144()) {
/*     */       return;
/*     */     }
/*     */     
/* 133 */     if (ContextMenuManager.getInstance().isActive()) {
/* 134 */       this.field_1752 = 4;
/* 135 */       ci.cancel();
/*     */       
/*     */       return;
/*     */     } 
/* 139 */     if (UserAction.RIGHT_MOUSE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 140 */       this.field_1752 = 4;
/* 141 */       ci.cancel();
/*     */       
/*     */       return;
/*     */     } 
/* 145 */     if (FastPlace.handleFastPlace(this.field_1687, this.field_1724, this.field_1761)) {
/* 146 */       this.field_1752 = 4;
/* 147 */       ci.cancel();
/*     */       
/*     */       return;
/*     */     } 
/* 151 */     for (class_1268 hand : class_1268.values()) {
/* 152 */       class_1799 heldItem = this.field_1724.method_5998(hand);
/* 153 */       if (heldItem.method_7909() instanceof class_1747) {
/* 154 */         if (AngelPlacement.handlePlace(this.field_1687, this.field_1724, hand, heldItem)) {
/* 155 */           this.field_1752 = 4;
/* 156 */           ci.cancel();
/*     */         } 
/*     */         break;
/*     */       } 
/*     */     }  }
/*     */   
/*     */   @Unique
/* 163 */   private class_276 overrideMainRenderTarget = null;
/*     */ 
/*     */ 
/*     */   
/*     */   public void axiom$pushMainRenderTarget(class_276 renderTarget) {
/* 168 */     this.overrideMainRenderTarget = renderTarget;
/*     */   }
/*     */ 
/*     */   
/*     */   public void axiom$popMainRenderTarget() {
/* 173 */     this.overrideMainRenderTarget = null;
/*     */   }
/*     */   
/*     */   @Inject(method = {"getMainRenderTarget"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void getMainRenderTarget(CallbackInfoReturnable<class_276> cir) {
/* 178 */     if (this.overrideMainRenderTarget != null) {
/* 179 */       cir.setReturnValue(this.overrideMainRenderTarget);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void axiom$setRightClickDelay(int rightClickDelay) {
/* 185 */     this.field_1752 = rightClickDelay;
/*     */   }
/*     */ 
/*     */   
/*     */   public int axiom$getRightClickDelay() {
/* 190 */     return this.field_1752;
/*     */   }
/*     */   
/*     */   @Inject(method = {"resizeDisplay"}, at = {@At("RETURN")})
/*     */   public void resizeDisplay(CallbackInfo ci) {
/* 195 */     ShaderManager.INSTANCE.onResolutionChanged(this.field_1704.method_4489(), this.field_1704.method_4506());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"runTick"}, at = {@At(value = "INVOKE", target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen(II)V", shift = At.Shift.AFTER)})
/*     */   public void afterMainBlit(boolean bl, CallbackInfo ci) {
/* 204 */     if (!RenderSystem.isOnRenderThread())
/* 205 */       return;  EditorUI.drawOverlay();
/*     */   }
/*     */   
/*     */   @Inject(method = {"continueAttack"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void continueAttack(boolean attacking, CallbackInfo ci) {
/* 210 */     if (!AxiomClient.isAxiomActive())
/* 211 */       return;  if (BuilderToolManager.isToolSlotActive() || (EditorUI.isActive() && Placement.INSTANCE.isPlacing()) || ToolManager.isToolActive() || 
/* 212 */       DisplayEntityManipulator.hasActiveGizmo() || MarkerEntityManipulator.hasActiveGizmo()) {
/* 213 */       Bulldozer.resetInstabreakCountdown();
/* 214 */       ci.cancel();
/* 215 */       this.field_1771 = 5;
/*     */       
/*     */       return;
/*     */     } 
/* 219 */     class_1297 entity = method_1560();
/* 220 */     if (entity == null || entity != this.field_1724) {
/* 221 */       Bulldozer.resetInstabreakCountdown();
/*     */       
/*     */       return;
/*     */     } 
/* 225 */     if (!attacking) {
/* 226 */       Bulldozer.increaseInstabreakCountdown();
/*     */       
/*     */       return;
/*     */     } 
/* 230 */     if (!Capability.BULLDOZER.isEnabled())
/* 231 */       return;  if (this.field_1765 == null || this.field_1765.method_17783() != class_239.class_240.field_1332)
/* 232 */       return;  if (this.field_1687 == null || this.field_1761 == null || !this.field_1761.method_2920().method_8386())
/*     */       return; 
/* 234 */     if (Bulldozer.handleInstabreak(this.field_1687, this.field_1724, this.field_1761)) {
/* 235 */       ci.cancel();
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"startAttack"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void startAttack(CallbackInfoReturnable<Boolean> ci) {
/* 241 */     if (!AxiomClient.isAxiomActive())
/*     */       return; 
/* 243 */     if (UserAction.LEFT_MOUSE.call(null) == UserAction.ActionResult.USED_STOP) {
/* 244 */       ci.setReturnValue(Boolean.valueOf(false));
/* 245 */       this.field_1771 = 5;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"setLevel"}, at = {@At("HEAD")})
/*     */   public void setLevel(class_638 clientLevel, class_434.class_9678 reason, CallbackInfo ci) {
/* 255 */     ChunkRenderOverrider.INSTANCE.clear();
/* 256 */     BiomeOverlayRenderer.INSTANCE.clear();
/* 257 */     CollisionMeshOverlayRenderer.INSTANCE.clear();
/*     */   }
/*     */   
/*     */   @Inject(method = {"handleKeybinds"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;startUseItem()V", ordinal = 0, shift = At.Shift.BEFORE)})
/*     */   public void onRightClick(CallbackInfo ci) {
/* 262 */     FastPlace.resetPlacedPositions();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Redirect(method = {"handleKeybinds"}, at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/player/Inventory;selected:I", opcode = 181))
/*     */   public void updateSelectedSlot(class_1661 instance, int value) {
/* 271 */     if (ContextMenuManager.getInstance().isActive()) {
/* 272 */       ContextMenuManager.getInstance().slotSelected(value);
/*     */       
/*     */       return;
/*     */     } 
/* 276 */     BuilderToolManager.setToolSlotActive(false);
/* 277 */     DisplayEntityManipulator.disableActive();
/* 278 */     MarkerEntityManipulator.disableActive();
/* 279 */     this.field_1724.method_31548().method_61496(value);
/*     */   }
/*     */   
/*     */   @Inject(method = {"setScreen"}, at = {@At("HEAD")}, require = 0)
/*     */   public void setScreen(class_437 screen, CallbackInfo ci) {
/* 284 */     if (screen instanceof net.minecraft.class_490 || screen instanceof class_481) {
/* 285 */       GeneralGameFeatures.lastOpenedCustomCreativeTab = -1;
/* 286 */     } else if (screen instanceof CreativeColourScreen) {
/* 287 */       GeneralGameFeatures.lastOpenedCustomCreativeTab = 0;
/* 288 */     } else if (screen instanceof CreativeGradientScreen) {
/* 289 */       GeneralGameFeatures.lastOpenedCustomCreativeTab = 1;
/*     */     } 
/*     */   }
/*     */   
/*     */   @WrapOperation(method = {"handleKeybinds"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;setScreen(Lnet/minecraft/client/gui/screens/Screen;)V")}, require = 0)
/*     */   public void handleKeybinds_setScreen(class_310 instance, class_437 screen, Operation<Void> original) {
/* 295 */     if (GeneralGameFeatures.lastOpenedCustomCreativeTab >= 0 && instance.field_1724 != null) {
/* 296 */       class_481 creativeModeInventoryScreen = null;
/* 297 */       if (screen instanceof net.minecraft.class_490)
/*     */       
/* 299 */       { creativeModeInventoryScreen = new class_481(instance.field_1724, instance.field_1724.field_3944.method_45735(), ((Boolean)instance.field_1690.method_47395().method_41753()).booleanValue()); }
/* 300 */       else if (screen instanceof class_481) { class_481 creativeScreen = (class_481)screen;
/* 301 */         creativeModeInventoryScreen = creativeScreen; }
/*     */       
/* 303 */       if (creativeModeInventoryScreen != null) {
/* 304 */         if (GeneralGameFeatures.lastOpenedCustomCreativeTab == 0) {
/* 305 */           original.call(new Object[] { instance, new CreativeColourScreen(instance.field_1724, creativeModeInventoryScreen) }); return;
/*     */         } 
/* 307 */         if (GeneralGameFeatures.lastOpenedCustomCreativeTab == 1) {
/* 308 */           original.call(new Object[] { instance, new CreativeGradientScreen(instance.field_1724, creativeModeInventoryScreen) });
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     } 
/* 313 */     original.call(new Object[] { instance, screen });
/*     */   }
/*     */   
/*     */   @WrapWithCondition(method = {"handleKeybinds"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V")})
/*     */   public boolean handleKeybindsSendPacket(class_634 instance, class_2596<?> packet) {
/* 318 */     if (packet instanceof class_2846) { class_2846 serverboundPlayerActionPacket = (class_2846)packet; if (serverboundPlayerActionPacket
/* 319 */         .method_12363() == class_2846.class_2847.field_12969)
/* 320 */         return !BuilderToolManager.isToolSlotActive();  }
/*     */     
/* 322 */     return true;
/*     */   }
/*     */   
/*     */   @Inject(method = {"handleKeybinds"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void handleKeyboards(CallbackInfo ci) {
/* 327 */     if (EditorUI.isActive()) {
/* 328 */       if (this.field_1690.field_1890.method_1436()) {
/* 329 */         method_29041("");
/*     */       }
/* 331 */       if (this.field_1690.field_1845.method_1436()) {
/* 332 */         method_29041("/");
/*     */       }
/*     */       
/* 335 */       while (this.field_1690.field_1824.method_1436());
/* 336 */       while (this.field_1690.field_1816.method_1436());
/* 337 */       for (int i = 0; i < 9; i++) {
/* 338 */         while (this.field_1690.field_1852[i].method_1436());
/*     */       }
/* 340 */       while (this.field_1690.field_26845.method_1436());
/* 341 */       while (this.field_1690.field_1822.method_1436());
/* 342 */       while (this.field_1690.field_1844.method_1436());
/* 343 */       while (this.field_1690.field_1831.method_1436());
/* 344 */       while (this.field_1690.field_1869.method_1436());
/* 345 */       while (this.field_1690.field_1890.method_1436());
/* 346 */       while (this.field_1690.field_1845.method_1436());
/* 347 */       while (this.field_1690.field_1886.method_1436());
/* 348 */       while (this.field_1690.field_1904.method_1436());
/* 349 */       while (this.field_1690.field_1871.method_1436());
/*     */       
/* 351 */       ci.cancel();
/* 352 */     } else if (BuilderToolManager.isToolSlotActive()) {
/* 353 */       while (this.field_1690.field_1831.method_1436());
/* 354 */       while (this.field_1690.field_1869.method_1436());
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
/*     */   public void axiom$addCustomNbtData(class_1799 itemStack, class_2586 blockEntity, class_5455 registryAccess) {
/* 367 */     class_2487 compoundTag = blockEntity.method_58692((class_7225.class_7874)registryAccess);
/* 368 */     blockEntity.method_57569(compoundTag);
/* 369 */     class_1747.method_57338(itemStack, blockEntity.method_11017(), compoundTag);
/* 370 */     itemStack.method_57365(blockEntity.method_57590());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinMinecraft.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */