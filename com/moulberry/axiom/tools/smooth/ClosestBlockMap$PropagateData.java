/*    */ package com.moulberry.axiom.tools.smooth;
/*    */ 
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class PropagateData
/*    */ {
/*    */   private int minDistanceSq;
/*    */   private boolean queued = false;
/*    */   private final List<ClosestBlockMap.PropagateDataBlock> blocks;
/*    */   
/*    */   private PropagateData(int minDistanceSq, List<ClosestBlockMap.PropagateDataBlock> blocks) {
/* 43 */     this.minDistanceSq = minDistanceSq;
/* 44 */     this.blocks = blocks;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\smooth\ClosestBlockMap$PropagateData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */