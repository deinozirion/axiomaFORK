/*    */ package com.moulberry.axiom.mixin.world_properties;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.ServerGamePacketListenerImplExt;
/*    */ import com.moulberry.axiom.packets.AxiomClientboundAckWorldProperties;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_3244;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_3244.class})
/*    */ public abstract class MixinServerGamePacketListenerImpl
/*    */   implements ServerGamePacketListenerImplExt
/*    */ {
/*    */   @Shadow
/*    */   public class_3222 field_14140;
/*    */   @Unique
/* 23 */   private int ackWorldPropertiesUpTo = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public void ackWorldPropertiesUpTo(int updateId) {
/* 28 */     this.ackWorldPropertiesUpTo = Math.max(this.ackWorldPropertiesUpTo, updateId);
/*    */   }
/*    */   
/*    */   @Inject(method = {"tick"}, at = {@At("HEAD")})
/*    */   public void tick(CallbackInfo ci) {
/* 33 */     if (this.ackWorldPropertiesUpTo > -1) {
/* 34 */       (new AxiomClientboundAckWorldProperties(this.ackWorldPropertiesUpTo)).send(this.field_14140);
/* 35 */       this.ackWorldPropertiesUpTo = -1;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\world_properties\MixinServerGamePacketListenerImpl.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */