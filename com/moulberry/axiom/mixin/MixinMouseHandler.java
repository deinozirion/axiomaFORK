/*     */ package com.moulberry.axiom.mixin;
/*     */ 
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.ContextMenuManager;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.capabilities.ArcballCamera;
/*     */ import com.moulberry.axiom.editor.CustomImGuiImplGlfw;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_312;
/*     */ import net.minecraft.class_3673;
/*     */ import net.minecraft.class_3675;
/*     */ import org.spongepowered.asm.mixin.Final;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.Unique;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Mixin({class_312.class})
/*     */ public abstract class MixinMouseHandler
/*     */ {
/*     */   @Shadow
/*     */   @Final
/*     */   private class_310 field_1779;
/*     */   @Shadow
/*     */   private int field_1780;
/*     */   @Shadow
/*     */   private double field_1792;
/*     */   
/*     */   @Inject(method = {"onPress"}, at = {@At("HEAD")}, cancellable = true)
/*     */   private void onPress(long window, int button, int action, int mods, CallbackInfo ci) {
/*  43 */     if (!AxiomClient.isAxiomActive())
/*     */       return; 
/*  45 */     ContextMenuManager context = ContextMenuManager.getInstance();
/*     */     
/*  47 */     if (context.isActive()) {
/*  48 */       boolean clicked = (action == 1);
/*     */       
/*  50 */       class_3675.class_306 contextKey = ClientEvents.contextMenuKeyBind.field_1655;
/*  51 */       if (contextKey.method_1442() != class_3675.class_307.field_1672 || contextKey.method_1444() != button) {
/*  52 */         double mouseX = this.field_1795 * this.field_1779.method_22683().method_4486() / this.field_1779.method_22683().method_4480();
/*  53 */         double mouseY = this.field_1794 * this.field_1779.method_22683().method_4502() / this.field_1779.method_22683().method_4507();
/*  54 */         if (clicked) {
/*  55 */           this.field_1780 = button;
/*  56 */           this.field_1792 = class_3673.method_15974();
/*  57 */           context.mouseClicked(mouseX, mouseY, button);
/*     */         } else {
/*  59 */           this.field_1780 = -1;
/*  60 */           context.mouseReleased(mouseX, mouseY, button);
/*     */         } 
/*  62 */         ci.cancel();
/*     */       } 
/*     */     }  } @Shadow
/*     */   private double field_1795; @Shadow
/*     */   private double field_1794; @Unique
/*     */   private double accumulatedXScroll; @Unique
/*     */   private double accumulatedYScroll; @Inject(method = {"onScroll"}, at = {@At("HEAD")}, cancellable = true)
/*  69 */   private void onScroll(long window, double xScroll, double yScroll, CallbackInfo ci) { if (!AxiomClient.isAxiomActive() || (class_310.method_1551()).field_1755 != null)
/*     */       return; 
/*  71 */     double yScrollWithSens = (((Boolean)this.field_1779.field_1690.method_42439().method_41753()).booleanValue() ? Math.signum(yScroll) : yScroll) * ((Double)this.field_1779.field_1690.method_41806().method_41753()).doubleValue();
/*  72 */     double xScrollWithSens = (((Boolean)this.field_1779.field_1690.method_42439().method_41753()).booleanValue() ? Math.signum(xScroll) : xScroll) * ((Double)this.field_1779.field_1690.method_41806().method_41753()).doubleValue();
/*     */ 
/*     */     
/*  75 */     if (this.accumulatedYScroll != 0.0D && Math.signum(yScrollWithSens) != Math.signum(this.accumulatedYScroll)) {
/*  76 */       this.accumulatedYScroll = 0.0D;
/*     */     }
/*  78 */     this.accumulatedYScroll += yScrollWithSens;
/*  79 */     int yScrollI = (int)this.accumulatedYScroll;
/*  80 */     this.accumulatedYScroll -= yScrollI;
/*     */ 
/*     */     
/*  83 */     if (this.accumulatedXScroll != 0.0D && Math.signum(xScrollWithSens) != Math.signum(this.accumulatedXScroll)) {
/*  84 */       this.accumulatedXScroll = 0.0D;
/*     */     }
/*  86 */     this.accumulatedXScroll += xScrollWithSens;
/*  87 */     int xScrollI = (int)this.accumulatedXScroll;
/*  88 */     this.accumulatedXScroll -= xScrollI;
/*     */     
/*  90 */     if (xScrollI != 0 || yScrollI != 0) {
/*  91 */       if (ArcballCamera.isLocked() && yScrollI != 0) {
/*  92 */         ArcballCamera.addTargetDistance(yScrollI);
/*  93 */         ci.cancel();
/*     */         
/*     */         return;
/*     */       } 
/*  97 */       if (ContextMenuManager.getInstance().isActive()) {
/*  98 */         double mx = this.field_1795 * this.field_1779.method_22683().method_4486() / this.field_1779.method_22683().method_4480();
/*  99 */         double my = this.field_1794 * this.field_1779.method_22683().method_4502() / this.field_1779.method_22683().method_4507();
/*     */ 
/*     */         
/* 102 */         ContextMenuManager.getInstance().mouseScrolled(mx, my, xScrollI, yScrollI);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 107 */         ci.cancel();
/*     */         
/*     */         return;
/*     */       } 
/* 111 */       UserAction.ScrollAmount scrollAmount = new UserAction.ScrollAmount(xScrollI, yScrollI);
/* 112 */       if (UserAction.SCROLL.call(scrollAmount) == UserAction.ActionResult.USED_STOP) {
/* 113 */         ci.cancel();
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 118 */     if (EditorUI.isActive()) {
/* 119 */       ci.cancel();
/*     */     } }
/*     */ 
/*     */   
/*     */   @Inject(method = {"onMove"}, at = {@At("HEAD")}, cancellable = true)
/*     */   private void onMove(long window, double x, double y, CallbackInfo ci) {
/* 125 */     if (!AxiomClient.isAxiomActive())
/*     */       return; 
/* 127 */     ContextMenuManager context = ContextMenuManager.getInstance();
/*     */     
/* 129 */     if (context.isActive()) {
/* 130 */       if (window != class_310.method_1551().method_22683().method_4490()) {
/*     */         return;
/*     */       }
/*     */       
/* 134 */       double mouseX = x * this.field_1779.method_22683().method_4486() / this.field_1779.method_22683().method_4480();
/* 135 */       double mouseY = y * this.field_1779.method_22683().method_4502() / this.field_1779.method_22683().method_4507();
/* 136 */       context.mouseMoved(mouseX, mouseY);
/* 137 */       if (this.field_1780 != -1 && this.field_1792 > 0.0D) {
/* 138 */         double deltaX = (x - this.field_1795) * this.field_1779.method_22683().method_4486() / this.field_1779.method_22683().method_4480();
/* 139 */         double deltaY = (y - this.field_1794) * this.field_1779.method_22683().method_4502() / this.field_1779.method_22683().method_4507();
/* 140 */         context.mouseDragged(mouseX, mouseY, this.field_1780, deltaX, deltaY);
/*     */       } 
/*     */       
/* 143 */       this.field_1795 = x;
/* 144 */       this.field_1794 = y;
/*     */       
/* 146 */       ci.cancel();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @WrapOperation(method = {"onScroll"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/ScrollWheelHandler;getNextScrollWheelSelection(DII)I")})
/*     */   public int onScroll_getNextScrollWheelSelection(double scroll, int oldSlot, int slotCount, Operation<Integer> original) {
/* 153 */     if (EditorUI.isActive()) {
/* 154 */       return oldSlot;
/*     */     }
/* 156 */     int newSlot = ((Integer)original.call(new Object[] { Double.valueOf(scroll), Integer.valueOf(oldSlot), Integer.valueOf(slotCount) })).intValue();
/* 157 */     int changedSlot = BuilderToolManager.scroll(oldSlot, newSlot, (int)Math.signum(scroll));
/* 158 */     if (changedSlot >= 0) {
/* 159 */       return changedSlot;
/*     */     }
/* 161 */     return newSlot;
/*     */   }
/*     */ 
/*     */   
/*     */   @Inject(method = {"isMouseGrabbed"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void isMouseGrabbed(CallbackInfoReturnable<Boolean> cir) {
/* 167 */     if (EditorUI.isActive() && EditorUI.imguiGlfw.getMouseHandledBy() != CustomImGuiImplGlfw.MouseHandledBy.GAME) {
/* 168 */       cir.setReturnValue(Boolean.valueOf(false));
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"grabMouse"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void grabMouse(CallbackInfo ci) {
/* 174 */     if (EditorUI.isActive()) ci.cancel(); 
/*     */   }
/*     */   
/*     */   @Inject(method = {"releaseMouse"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void releaseMouse(CallbackInfo ci) {
/* 179 */     if (EditorUI.isActive()) ci.cancel();
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"turnPlayer"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void onTurnPlayer(CallbackInfo ci) {
/* 187 */     if ((class_310.method_1551()).field_1724 == null)
/* 188 */       ci.cancel(); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinMouseHandler.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */