/*    */ package com.moulberry.axiom.custom_blocks;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_2960;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public interface CustomBlock
/*    */ {
/*    */   class_2960 axiom$getResourceLocation();
/*    */   
/*    */   String axiom$translationKey();
/*    */   
/*    */   CustomBlockState axiom$defaultCustomState();
/*    */   
/*    */   Collection<class_2769<?>> axiom$getProperties();
/*    */   
/*    */   List<CustomBlockState> axiom$getPossibleCustomStates();
/*    */   
/*    */   @Nullable
/*    */   default class_1799 axiom$customPickBlockStack() {
/* 26 */     return null;
/*    */   }
/*    */   
/*    */   class_1799 axiom$asItemStack();
/*    */   
/*    */   default boolean sendServerPickBlockIfPossible() {
/* 32 */     return true;
/*    */   }
/*    */   
/*    */   default boolean preventRightClickInteraction() {
/* 36 */     return false;
/*    */   }
/*    */   
/*    */   default boolean preventShapeUpdates() {
/* 40 */     return false;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   default CustomBlockState getCustomStateForPlacement(class_1750 blockPlaceContext, boolean force) {
/* 45 */     return axiom$defaultCustomState();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_blocks\CustomBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */