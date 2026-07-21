/*    */ package com.moulberry.axiom.mixin.block_attributes;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*    */ import com.llamalad7.mixinextras.sugar.Local;
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import com.moulberry.axiom.StaticValues;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2464;
/*    */ import net.minecraft.class_265;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2758;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_3726;
/*    */ import net.minecraft.class_3727;
/*    */ import net.minecraft.class_4970;
/*    */ import net.minecraft.class_6089;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.Unique;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ 
/*    */ @Mixin({class_6089.class})
/*    */ public class MixinLightBlock
/*    */   extends class_2248
/*    */ {
/*    */   @Shadow
/*    */   @Final
/*    */   public static class_2758 field_31187;
/*    */   @Unique
/* 33 */   private static final class_265 SHAPE = class_2248.method_9541(2.0D, 2.0D, 2.0D, 14.0D, 14.0D, 14.0D);
/*    */   
/*    */   public MixinLightBlock(class_4970.class_2251 properties) {
/* 36 */     super(properties);
/*    */   }
/*    */   
/*    */   @ModifyReturnValue(method = {"getRenderShape"}, at = {@At("RETURN")})
/*    */   public class_2464 getShape(class_2464 voxelShape) {
/* 41 */     if (StaticValues.gameHasTicked && AxiomClient.isAxiomActive() && Axiom.configuration.blockAttributes.showLightBlocks) {
/* 42 */       return class_2464.field_11458;
/*    */     }
/* 44 */     return voxelShape;
/*    */   }
/*    */   
/*    */   @ModifyReturnValue(method = {"getShape"}, at = {@At("RETURN")})
/*    */   public class_265 getShape(class_265 voxelShape, @Local(argsOnly = true) class_3726 context) {
/* 49 */     if (StaticValues.gameHasTicked && AxiomClient.isAxiomActive() && Axiom.configuration.blockAttributes.showLightBlocks && context instanceof class_3727) {
/* 50 */       class_3727 entityCollisionContext = (class_3727)context; if (entityCollisionContext.method_32480() instanceof net.minecraft.class_746)
/* 51 */         return SHAPE; 
/*    */     } 
/* 53 */     return voxelShape;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean method_9522(class_2680 blockState, class_2680 blockState2, class_2350 direction) {
/* 58 */     return (blockState2.method_27852(this) && ((Integer)blockState2.method_11654((class_2769)field_31187)).equals(blockState.method_11654((class_2769)field_31187)));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\block_attributes\MixinLightBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */