/*    */ package com.moulberry.axiom.custom_blocks;
/*    */ 
/*    */ import com.moulberry.axiom.editor.palette.CustomBlockStateOrTombstone;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2769;
/*    */ 
/*    */ public interface CustomBlockState extends CustomBlockStateOrTombstone {
/*    */   class_2680 getVanillaState();
/*    */   
/*    */   CustomBlock getCustomBlock();
/*    */   
/*    */   <T extends Comparable<T>> boolean axiomHasProperty(class_2769<T> paramclass_2769);
/*    */   
/*    */   <T extends Comparable<T>> T getProperty(class_2769<T> paramclass_2769);
/*    */   
/*    */   <T extends Comparable<T>> CustomBlockState setPropertyUnsafe(class_2769<T> paramclass_2769, Comparable<?> paramComparable);
/*    */   
/*    */   default Collection<class_2769<?>> getProperties() {
/* 20 */     return getCustomBlock().axiom$getProperties();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_blocks\CustomBlockState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */