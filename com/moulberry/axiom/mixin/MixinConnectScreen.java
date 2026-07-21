/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.ClientEvents;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_412;
/*    */ import net.minecraft.class_437;
/*    */ import net.minecraft.class_639;
/*    */ import net.minecraft.class_642;
/*    */ import net.minecraft.class_9112;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_412.class})
/*    */ public class MixinConnectScreen
/*    */ {
/*    */   @Inject(method = {"startConnecting"}, at = {@At("HEAD")})
/*    */   private static void startConnecting(class_437 screen, class_310 minecraft, class_639 serverAddress, class_642 serverData, boolean bl, @Nullable class_9112 transferState, CallbackInfo ci) {
/* 26 */     ClientEvents.lastServerAddress = serverAddress;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinConnectScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */