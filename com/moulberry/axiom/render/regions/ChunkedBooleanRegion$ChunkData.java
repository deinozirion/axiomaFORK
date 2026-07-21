/*    */ package com.moulberry.axiom.render.regions;
/*    */ 
/*    */ import com.moulberry.axiom.collections.list.IntrusiveLinkedElement;
/*    */ import com.moulberry.axiom.core_rendering.AxiomBufferUsage;
/*    */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*    */ import com.moulberry.axiom.render.SortStateWrapper;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class ChunkData
/*    */   extends IntrusiveLinkedElement<ChunkedBooleanRegion.ChunkData>
/*    */ {
/* 49 */   AxiomDrawBuffer buffer = new AxiomDrawBuffer(AxiomBufferUsage.STATIC_WRITE);
/* 50 */   SortStateWrapper sortState = null;
/*    */   int offsetX;
/*    */   int offsetY;
/*    */   int offsetZ;
/*    */   float distanceSqToCamera;
/*    */   
/*    */   public ChunkData(int offsetX, int offsetY, int offsetZ) {
/* 57 */     this.offsetX = offsetX;
/* 58 */     this.offsetY = offsetY;
/* 59 */     this.offsetZ = offsetZ;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\regions\ChunkedBooleanRegion$ChunkData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */