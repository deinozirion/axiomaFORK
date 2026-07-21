/*    */ package com.moulberry.axiom.mixin.block_attributes;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import com.moulberry.axiom.StaticValues;
/*    */ import net.minecraft.class_2464;
/*    */ import net.minecraft.class_2518;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ 
/*    */ 
/*    */ @Mixin({class_2518.class})
/*    */ public class MixinStructureVoidBlock
/*    */ {
/*    */   @ModifyReturnValue(method = {"getRenderShape"}, at = {@At("RETURN")})
/*    */   public class_2464 getShape(class_2464 voxelShape) {
/* 18 */     if (StaticValues.gameHasTicked && AxiomClient.isAxiomActive() && Axiom.configuration.blockAttributes.showStructureVoidBlocks) {
/* 19 */       return class_2464.field_11458;
/*    */     }
/* 21 */     return voxelShape;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\block_attributes\MixinStructureVoidBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */