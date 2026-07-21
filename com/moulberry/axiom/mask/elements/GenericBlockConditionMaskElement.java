/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import java.util.List;
/*    */ 
/*    */ public interface GenericBlockConditionMaskElement
/*    */ {
/*    */   String cmdStringName();
/*    */   
/*    */   BlockCondition getBlockCondition();
/*    */   
/*    */   List<BlockConditionWidget.BlockConditionState> getConditionStates();
/*    */   
/*    */   default boolean canCombine(GenericBlockConditionMaskElement other) {
/* 16 */     return (getClass() == other.getClass());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\GenericBlockConditionMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */