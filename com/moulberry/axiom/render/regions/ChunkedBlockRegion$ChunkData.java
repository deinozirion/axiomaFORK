/*     */ package com.moulberry.axiom.render.regions;
/*     */ 
/*     */ import com.moulberry.axiom.collections.list.IntrusiveLinkedElement;
/*     */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*     */ import com.moulberry.axiom.render.SortStateWrapper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ChunkData
/*     */   extends IntrusiveLinkedElement<ChunkedBlockRegion.ChunkData>
/*     */ {
/* 107 */   AxiomDrawBuffer block = null;
/* 108 */   AxiomDrawBuffer outline = null;
/* 109 */   SortStateWrapper sortState = null;
/*     */   int offsetX;
/*     */   int offsetY;
/*     */   int offsetZ;
/*     */   float distanceSqToCamera;
/*     */   
/*     */   public ChunkData(int offsetX, int offsetY, int offsetZ) {
/* 116 */     this.offsetX = offsetX;
/* 117 */     this.offsetY = offsetY;
/* 118 */     this.offsetZ = offsetZ;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\regions\ChunkedBlockRegion$ChunkData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */