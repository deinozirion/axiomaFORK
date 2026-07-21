/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.hooks.ConnectionProtocolExt;
/*    */ import net.minecraft.class_2539;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_2539.class})
/*    */ public class MixinConnectionProtocol
/*    */   implements ConnectionProtocolExt
/*    */ {
/*    */   public int axiom$getCustomPacketPayloadId() {
/* 19 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinConnectionProtocol.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */