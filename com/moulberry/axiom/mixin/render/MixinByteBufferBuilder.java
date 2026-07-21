/*    */ package com.moulberry.axiom.mixin.render;
/*    */ 
/*    */ import net.minecraft.class_9799;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.ModifyVariable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_9799.class})
/*    */ public class MixinByteBufferBuilder
/*    */ {
/*    */   @ModifyVariable(method = {"ensureCapacity(I)V"}, at = @At("HEAD"), index = 1, argsOnly = true)
/*    */   public int modifyCapacity(int value) {
/* 28 */     return value + 256;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\render\MixinByteBufferBuilder.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */