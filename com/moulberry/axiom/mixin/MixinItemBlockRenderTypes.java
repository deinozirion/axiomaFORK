/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.class_1921;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_4696;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_4696.class})
/*    */ public class MixinItemBlockRenderTypes
/*    */ {
/*    */   @Shadow
/*    */   @Final
/*    */   private static Map<class_2248, class_1921> field_21469;
/*    */   
/*    */   @Inject(method = {"<clinit>"}, at = {@At("RETURN")})
/*    */   private static void clinit(CallbackInfo ci) {
/* 30 */     field_21469.put(class_2246.field_10369, class_1921.method_23581());
/* 31 */     field_21469.put(class_2246.field_31037, class_1921.method_23581());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinItemBlockRenderTypes.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */