/*     */ package com.moulberry.axiom.mixin;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.Dummy;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.hooks.CreativeModeInventoryScreenExt;
/*     */ import com.moulberry.axiom.screen.CreativeColourScreen;
/*     */ import com.moulberry.axiom.screen.CreativeGradientScreen;
/*     */ import com.moulberry.axiom.screen.CustomCreativeTabButton;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1661;
/*     */ import net.minecraft.class_1703;
/*     */ import net.minecraft.class_1761;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1802;
/*     */ import net.minecraft.class_1935;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_342;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_465;
/*     */ import net.minecraft.class_481;
/*     */ import net.minecraft.class_746;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.Unique;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*     */ 
/*     */ @Mixin({class_481.class})
/*     */ public abstract class MixinCreativeModeInventoryScreen extends class_465<class_481.class_483> implements CreativeModeInventoryScreenExt {
/*  38 */   private static final class_2960 RETURN = class_2960.method_60654("axiom:return");
/*     */ 
/*     */ 
/*     */   
/*     */   @Shadow
/*     */   private static class_1761 field_2896;
/*     */ 
/*     */ 
/*     */   
/*     */   @Shadow
/*     */   private class_342 field_2894;
/*     */ 
/*     */ 
/*     */   
/*     */   @Shadow
/*     */   private boolean field_2888;
/*     */ 
/*     */   
/*     */   @Unique
/*     */   private boolean forceDeselected;
/*     */ 
/*     */ 
/*     */   
/*     */   public MixinCreativeModeInventoryScreen(class_481.class_483 abstractContainerMenu, class_1661 inventory, class_2561 component) {
/*  62 */     super((class_1703)abstractContainerMenu, inventory, component);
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
/* 134 */     this.forceDeselected = false;
/*     */   }
/*     */   
/*     */   @WrapOperation(method = {"renderTabButton"}, at = {@At(value = "FIELD", target = "Lnet/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen;selectedTab:Lnet/minecraft/world/item/CreativeModeTab;")})
/*     */   public class_1761 renderTabButton_selectedTab(Operation<class_1761> original) {
/* 139 */     if (this.forceDeselected) {
/* 140 */       return null;
/*     */     }
/* 142 */     return (class_1761)original.call(new Object[0]);
/*     */   }
/*     */   
/*     */   @Inject(method = {"render"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen;renderTooltip(Lnet/minecraft/client/gui/GuiGraphics;II)V", shift = At.Shift.BEFORE)})
/*     */   public void render(class_332 guiGraphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
/*     */     if (!AxiomClient.isAxiomActive())
/*     */       return; 
/*     */     if (field_2896.method_47312() == class_1761.class_7916.field_41055 && this.field_2894.method_25370() && this.field_2894.method_1885() && !this.field_2894.method_1882().isEmpty() && !((class_481.class_483)this.field_2797).field_2897.isEmpty()) {
/*     */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, RETURN, this.field_2776 + 157, this.field_2800 + 4, 14, 12);
/*     */       if (mouseX >= this.field_2776 + 157 && mouseY >= this.field_2800 + 4 && mouseX <= this.field_2776 + 171 && mouseY <= this.field_2800 + 16)
/*     */         guiGraphics.method_51438(this.field_22793, (class_2561)class_2561.method_43471("axiom.creative_search_quick_add"), mouseX, mouseY); 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Inject(method = {"keyPressed"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void keyPressed(int i, int j, int k, CallbackInfoReturnable<Boolean> cir) {
/*     */     if (!AxiomClient.isAxiomActive())
/*     */       return; 
/*     */     if (i == 257 && field_2896.method_47312() == class_1761.class_7916.field_41055 && this.field_2894.method_25370() && this.field_2894.method_1885() && !this.field_2894.method_1882().isEmpty() && !((class_481.class_483)this.field_2797).field_2897.isEmpty()) {
/*     */       class_1799 itemStack = (class_1799)((class_481.class_483)this.field_2797).field_2897.get(0);
/*     */       class_746 player = (class_310.method_1551()).field_1724;
/*     */       if (player != null) {
/*     */         itemStack = itemStack.method_7972();
/*     */         class_1661 inventory = player.method_31548();
/*     */         inventory.method_65126(itemStack);
/*     */         (class_310.method_1551()).field_1761.method_2909(player.method_5998(class_1268.field_5808), 36 + inventory.field_7545);
/*     */         class_310.method_1551().method_1507(null);
/*     */         cir.setReturnValue(Boolean.valueOf(true));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Inject(method = {"init"}, at = {@At("RETURN")})
/*     */   public void init(CallbackInfo ci) {
/*     */     if (this.field_22787 != null && this.field_22787.field_1724.method_56992() && (class_310.method_1551()).field_1755 == this && AxiomClient.isAxiomActive()) {
/*     */       method_37063((class_364)new CustomCreativeTabButton(this.field_2776 - 36, this.field_2800 + 30, 26, 26, (class_2561)class_2561.method_43470("Colour Picker"), new class_1799((class_1935)class_1802.field_8192), () -> class_310.method_1551().method_1507((class_437)new CreativeColourScreen(this.field_22787.field_1724, (class_481)this))));
/*     */       method_37063((class_364)new CustomCreativeTabButton(this.field_2776 - 36, this.field_2800 + 30 + 36, 26, 26, (class_2561)class_2561.method_43470("Gradient Helper"), new class_1799((class_1935)class_1802.field_42716), () -> class_310.method_1551().method_1507((class_437)new CreativeGradientScreen(this.field_22787.field_1724, (class_481)this))));
/*     */     } 
/*     */   }
/*     */   
/*     */   public void axiom$renderTabButton(class_332 guiGraphics, class_1761 creativeModeTab, boolean forceDeselected) {
/*     */     this.forceDeselected = forceDeselected;
/*     */     method_2468(guiGraphics, creativeModeTab);
/*     */     this.forceDeselected = false;
/*     */   }
/*     */   
/*     */   public boolean axiom$checkTabHovering(class_332 guiGraphics, class_1761 creativeModeTab, int mouseX, int mouseY) {
/*     */     return method_2471(guiGraphics, creativeModeTab, mouseX, mouseY);
/*     */   }
/*     */   
/*     */   public boolean axiom$checkTabClicked(class_1761 creativeModeTab, double mouseX, double mouseY) {
/*     */     return method_2463(creativeModeTab, mouseX, mouseY);
/*     */   }
/*     */   
/*     */   public void axiom$selectTab(class_1761 creativeModeTab) {
/*     */     this.field_2888 = true;
/*     */     method_2466(creativeModeTab);
/*     */   }
/*     */   
/*     */   @Shadow
/*     */   protected abstract void method_2468(class_332 paramclass_332, class_1761 paramclass_1761);
/*     */   
/*     */   @Shadow
/*     */   protected abstract boolean method_2471(class_332 paramclass_332, class_1761 paramclass_1761, int paramInt1, int paramInt2);
/*     */   
/*     */   @Shadow
/*     */   protected abstract boolean method_2463(class_1761 paramclass_1761, double paramDouble1, double paramDouble2);
/*     */   
/*     */   @Shadow
/*     */   protected abstract void method_2466(class_1761 paramclass_1761);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinCreativeModeInventoryScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */