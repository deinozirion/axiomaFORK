/*    */ package com.moulberry.axiom.mixin.custom_block;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_4970;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_2680.class})
/*    */ public abstract class MixinBlockState
/*    */   extends class_4970.class_4971
/*    */   implements CustomBlockState
/*    */ {
/*    */   protected MixinBlockState() {
/* 19 */     super(null, null, null);
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2680 getVanillaState() {
/* 24 */     return (class_2680)this;
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomBlock getCustomBlock() {
/* 29 */     return (CustomBlock)method_26204();
/*    */   }
/*    */ 
/*    */   
/*    */   public <T extends Comparable<T>> T getProperty(class_2769<T> property) {
/* 34 */     return (T)method_11654(property);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T extends Comparable<T>> boolean axiomHasProperty(class_2769<T> property) {
/* 39 */     return method_28498(property);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <T extends Comparable<T>> CustomBlockState setPropertyUnsafe(class_2769<T> property, Comparable<?> value) {
/* 45 */     return (CustomBlockState)method_11657(property, value);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\custom_block\MixinBlockState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */