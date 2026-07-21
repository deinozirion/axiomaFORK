/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*     */ import java.util.EnumMap;
/*     */ import java.util.EnumSet;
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
/*     */ final class RenderedChunkData
/*     */ {
/*  89 */   EnumMap<ChunkRenderOverrider.AxiomChunkOverrideLayer, AxiomDrawBuffer> buffers = new EnumMap<>(ChunkRenderOverrider.AxiomChunkOverrideLayer.class);
/*  90 */   EnumSet<ChunkRenderOverrider.AxiomChunkOverrideLayer> hasBlocks = EnumSet.noneOf(ChunkRenderOverrider.AxiomChunkOverrideLayer.class);
/*  91 */   SortStateWrapper sortState = null;
/*     */   int offsetX;
/*     */   int offsetY;
/*     */   int offsetZ;
/*     */   float distanceSqToCamera;
/*     */   
/*     */   public RenderedChunkData(int offsetX, int offsetY, int offsetZ) {
/*  98 */     this.offsetX = offsetX;
/*  99 */     this.offsetY = offsetY;
/* 100 */     this.offsetZ = offsetZ;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\ChunkRenderOverrider$RenderedChunkData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */