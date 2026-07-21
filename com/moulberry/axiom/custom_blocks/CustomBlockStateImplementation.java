/*    */ package com.moulberry.axiom.custom_blocks;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2688;
/*    */ import net.minecraft.class_2769;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CustomBlockStateImplementation
/*    */   extends class_2688<CustomBlock, CustomBlockStateImplementation>
/*    */   implements CustomBlockState
/*    */ {
/*    */   private final class_2680 vanillaState;
/*    */   private final CustomBlock block;
/*    */   
/*    */   public CustomBlockStateImplementation(CustomBlock block, class_2680 vanillaState, Reference2ObjectArrayMap<class_2769<?>, Comparable<?>> immutableMap, MapCodec<CustomBlockStateImplementation> mapCodec) {
/* 21 */     super(block, immutableMap, mapCodec);
/* 22 */     this.vanillaState = vanillaState;
/* 23 */     this.block = block;
/*    */   }
/*    */ 
/*    */   
/*    */   public class_2680 getVanillaState() {
/* 28 */     return this.vanillaState;
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomBlock getCustomBlock() {
/* 33 */     return this.block;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T extends Comparable<T>> boolean axiomHasProperty(class_2769<T> property) {
/* 38 */     return method_28498(property);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T extends Comparable<T>> T getProperty(class_2769<T> property) {
/* 43 */     return (T)method_11654(property);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <T extends Comparable<T>> CustomBlockState setPropertyUnsafe(class_2769<T> property, Comparable<?> value) {
/* 49 */     return (CustomBlockState)method_11657(property, value);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_blocks\CustomBlockStateImplementation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */