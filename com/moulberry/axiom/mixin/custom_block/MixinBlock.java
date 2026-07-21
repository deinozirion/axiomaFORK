/*    */ package com.moulberry.axiom.mixin.custom_block;
/*    */ 
/*    */ import com.moulberry.axiom.DefaultBlocks;
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_1792;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_1935;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2689;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_2960;
/*    */ import net.minecraft.class_4970;
/*    */ import net.minecraft.class_6880;
/*    */ import org.spongepowered.asm.mixin.Final;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ 
/*    */ @Mixin({class_2248.class})
/*    */ public abstract class MixinBlock
/*    */   extends class_4970 implements CustomBlock {
/*    */   public MixinBlock(class_4970.class_2251 properties) {
/* 26 */     super(properties);
/*    */   }
/*    */   @Shadow
/*    */   @Final
/*    */   private class_6880.class_6883<class_2248> field_36404; @Shadow
/*    */   @Final
/*    */   protected class_2689<class_2248, class_2680> field_10647;
/*    */   @Shadow
/*    */   public abstract class_2680 method_9564();
/*    */   @Shadow
/*    */   public abstract class_2689<class_2248, class_2680> method_9595();
/*    */   
/*    */   @Shadow
/*    */   public abstract class_1792 method_8389();
/*    */   
/*    */   public class_2960 axiom$getResourceLocation() {
/* 42 */     return this.field_36404.method_40237().method_29177();
/*    */   }
/*    */   
/*    */   public String axiom$translationKey() {
/* 46 */     return method_63499();
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomBlockState axiom$defaultCustomState() {
/* 51 */     return (CustomBlockState)DefaultBlocks.forBlock((class_2248)this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<class_2769<?>> axiom$getProperties() {
/* 56 */     return this.field_10647.method_11659();
/*    */   }
/*    */ 
/*    */   
/*    */   public class_1799 axiom$asItemStack() {
/* 61 */     return new class_1799((class_1935)method_8389());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<CustomBlockState> axiom$getPossibleCustomStates() {
/* 67 */     return (List<CustomBlockState>)method_9595().method_11662();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\custom_block\MixinBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */