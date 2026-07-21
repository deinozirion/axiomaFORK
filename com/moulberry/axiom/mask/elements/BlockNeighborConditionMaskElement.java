/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import java.util.List;
/*    */ 
/*    */ public class BlockNeighborConditionMaskElement
/*    */   implements MaskElement, GenericBlockConditionMaskElement
/*    */ {
/*    */   private final BlockCondition blockCondition;
/*    */   private final List<BlockConditionWidget.BlockConditionState> blockConditionStates;
/*    */   
/*    */   public BlockNeighborConditionMaskElement(BlockCondition blockCondition, List<BlockConditionWidget.BlockConditionState> blockConditionStates) {
/* 16 */     this.blockCondition = blockCondition;
/* 17 */     this.blockConditionStates = blockConditionStates;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 22 */     if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, 0, 0))) return true; 
/* 23 */     if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, 0, 0))) return true; 
/* 24 */     if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, -1, 0))) return true; 
/* 25 */     if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 1, 0))) return true; 
/* 26 */     if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 0, -1))) return true; 
/* 27 */     if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 0, 1))) return true; 
/* 28 */     return false;
/*    */   }
/*    */   
/*    */   public BlockCondition getBlockCondition() {
/* 32 */     return this.blockCondition;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<BlockConditionWidget.BlockConditionState> getConditionStates() {
/* 37 */     return this.blockConditionStates;
/*    */   }
/*    */ 
/*    */   
/*    */   public String cmdStringName() {
/* 42 */     return "neighbor";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\BlockNeighborConditionMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */