/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import net.minecraft.class_2535;
/*    */ import net.minecraft.class_2598;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ @Mixin({class_2535.class})
/*    */ public class MixinConnection
/*    */ {
/*    */   @Shadow
/*    */   @Final
/*    */   private class_2598 field_11643;
/*    */   @Unique
/* 23 */   private static long lastStackTrace = 0L;
/*    */   
/*    */   @Inject(method = {"exceptionCaught"}, at = {@At("HEAD")})
/*    */   public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable, CallbackInfo ci) {
/* 27 */     if (this.field_11643 == class_2598.field_11942) {
/* 28 */       long time = System.currentTimeMillis();
/* 29 */       long delta = time - lastStackTrace;
/*    */       
/* 31 */       if (delta < 0L || delta > 1000L) {
/* 32 */         lastStackTrace = time;
/* 33 */         Axiom.LOGGER.error("Exception in connection. Logging for debug purposes", throwable);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinConnection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */