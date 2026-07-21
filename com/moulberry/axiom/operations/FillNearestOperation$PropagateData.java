/*    */ package com.moulberry.axiom.operations;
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
/*    */ 
/*    */ final class PropagateData
/*    */ {
/*    */   private int minDistanceSq;
/*    */   private boolean queued = false;
/*    */   private final List<FillNearestOperation.PropagateDataBlock> blocks;
/*    */   
/*    */   PropagateData(int minDistanceSq, List<FillNearestOperation.PropagateDataBlock> blocks) {
/* 44 */     this.minDistanceSq = minDistanceSq;
/* 45 */     this.blocks = blocks;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\FillNearestOperation$PropagateData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */