/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import java.util.List;
/*    */ 
/*    */ public class BlockBelowConditionMaskElement
/*    */   implements MaskElement, GenericBlockConditionMaskElement
/*    */ {
/*    */   private final BlockCondition blockCondition;
/*    */   private final List<BlockConditionWidget.BlockConditionState> blockConditionStates;
/*    */   
/*    */   public BlockBelowConditionMaskElement(BlockCondition blockCondition, List<BlockConditionWidget.BlockConditionState> blockConditionStates) {
/* 16 */     this.blockCondition = blockCondition;
/* 17 */     this.blockConditionStates = blockConditionStates;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 22 */     return this.blockCondition.matches(context.getBlockState(x, y, z, 0, -1, 0));
/*    */   }
/*    */   
/*    */   public BlockCondition getBlockCondition() {
/* 26 */     return this.blockCondition;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<BlockConditionWidget.BlockConditionState> getConditionStates() {
/* 31 */     return this.blockConditionStates;
/*    */   }
/*    */ 
/*    */   
/*    */   public String cmdStringName() {
/* 36 */     return "below";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\BlockBelowConditionMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */