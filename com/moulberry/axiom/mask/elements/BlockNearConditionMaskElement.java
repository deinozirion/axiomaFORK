/*    */ package com.moulberry.axiom.mask.elements;
/*    */ 
/*    */ import com.moulberry.axiom.collections.ChunkedPredicateDistanceField;
/*    */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.mask.MaskElement;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import com.moulberry.axiom.utils.IntegerDistanceFieldConstants;
/*    */ import java.util.BitSet;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class BlockNearConditionMaskElement
/*    */   implements MaskElement, GenericBlockConditionMaskElement
/*    */ {
/*    */   private final BlockCondition blockCondition;
/*    */   private final List<BlockConditionWidget.BlockConditionState> blockConditionStates;
/*    */   public final int radius;
/*    */   private final int distanceThreshold;
/*    */   private final int maxWhitelist;
/*    */   private final BitSet whitelist;
/*    */   
/*    */   public BlockNearConditionMaskElement(BlockCondition blockCondition, List<BlockConditionWidget.BlockConditionState> blockConditionStates, int radius) {
/* 24 */     this.blockCondition = blockCondition;
/* 25 */     this.blockConditionStates = blockConditionStates;
/* 26 */     this.radius = radius;
/*    */     
/* 28 */     int clampedRadius = Math.max(1, Math.min(16, this.radius));
/* 29 */     this.distanceThreshold = IntegerDistanceFieldConstants.DISTANCE_THRESHOLDS[clampedRadius];
/* 30 */     this.maxWhitelist = IntegerDistanceFieldConstants.MAX_WHITELIST[clampedRadius];
/* 31 */     this.whitelist = IntegerDistanceFieldConstants.WHITELIST[clampedRadius];
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean test(MaskContext context, int x, int y, int z) {
/* 36 */     if (this.radius <= 1) {
/* 37 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, -1, -1))) return true; 
/* 38 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, -1, 0))) return true; 
/* 39 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, -1, 1))) return true; 
/* 40 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, 0, -1))) return true; 
/* 41 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, 0, 0))) return true; 
/* 42 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, 0, 1))) return true; 
/* 43 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, 1, -1))) return true; 
/* 44 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, 1, 0))) return true; 
/* 45 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, -1, 1, 1))) return true; 
/* 46 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, -1, -1))) return true; 
/* 47 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, -1, 0))) return true; 
/* 48 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, -1, 1))) return true; 
/* 49 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 0, -1))) return true; 
/* 50 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 0, 0))) return true; 
/* 51 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 0, 1))) return true; 
/* 52 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 1, -1))) return true; 
/* 53 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 1, 0))) return true; 
/* 54 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 0, 1, 1))) return true; 
/* 55 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, -1, -1))) return true; 
/* 56 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, -1, 0))) return true; 
/* 57 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, -1, 1))) return true; 
/* 58 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, 0, -1))) return true; 
/* 59 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, 0, 0))) return true; 
/* 60 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, 0, 1))) return true; 
/* 61 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, 1, -1))) return true; 
/* 62 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, 1, 0))) return true; 
/* 63 */       if (this.blockCondition.matches(context.getBlockState(x, y, z, 1, 1, 1))) return true; 
/* 64 */       return false;
/*    */     } 
/* 66 */     ChunkedPredicateDistanceField distanceField = context.getPredicateDistanceField(this.blockCondition);
/*    */     
/* 68 */     int distance = distanceField.getDistance(x, y, z);
/*    */     
/* 70 */     if (distance <= this.distanceThreshold)
/* 71 */       return true; 
/* 72 */     if (distance > this.maxWhitelist) {
/* 73 */       return false;
/*    */     }
/* 75 */     return this.whitelist.get(distance - this.distanceThreshold);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockCondition getBlockCondition() {
/* 81 */     return this.blockCondition;
/*    */   }
/*    */   
/*    */   public List<BlockConditionWidget.BlockConditionState> getConditionStates() {
/* 85 */     return this.blockConditionStates;
/*    */   }
/*    */ 
/*    */   
/*    */   public String cmdStringName() {
/* 90 */     if (this.radius <= 1) {
/* 91 */       return "near";
/*    */     }
/* 93 */     return "near(" + this.radius + ")";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean canCombine(GenericBlockConditionMaskElement other) {
/* 99 */     if (other instanceof BlockNearConditionMaskElement) { BlockNearConditionMaskElement otherNear = (BlockNearConditionMaskElement)other; if (otherNear.radius == this.radius); }  return false;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\elements\BlockNearConditionMaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */