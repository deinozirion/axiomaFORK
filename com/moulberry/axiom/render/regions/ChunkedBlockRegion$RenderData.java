/*     */ package com.moulberry.axiom.render.regions;
/*     */ 
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.cache.TessellatedBlockCache;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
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
/*     */ final class RenderData
/*     */   extends Record
/*     */ {
/*     */   private final Long2ObjectMap<ChunkedBlockRegion.ChunkData> chunkData;
/*     */   private final TessellatedBlockCache tessellatedBlockCache;
/*     */   private final VertexConsumerProvider outlineProvider;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #122	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #122	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #122	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   private RenderData(Long2ObjectMap<ChunkedBlockRegion.ChunkData> chunkData, TessellatedBlockCache tessellatedBlockCache, VertexConsumerProvider outlineProvider) {
/* 122 */     this.chunkData = chunkData; this.tessellatedBlockCache = tessellatedBlockCache; this.outlineProvider = outlineProvider; } public Long2ObjectMap<ChunkedBlockRegion.ChunkData> chunkData() { return this.chunkData; } public TessellatedBlockCache tessellatedBlockCache() { return this.tessellatedBlockCache; } public VertexConsumerProvider outlineProvider() { return this.outlineProvider; }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\regions\ChunkedBlockRegion$RenderData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */