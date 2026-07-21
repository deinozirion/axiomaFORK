/*     */ package com.moulberry.axiom.render.regions;
/*     */ 
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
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
/*     */ 
/*     */ 
/*     */ final class CleanState
/*     */   extends Record
/*     */   implements Runnable
/*     */ {
/*     */   private final ChunkedBlockRegion.RenderData renderData;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #124	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #124	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #124	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   private CleanState(ChunkedBlockRegion.RenderData renderData) {
/* 124 */     this.renderData = renderData; } public ChunkedBlockRegion.RenderData renderData() { return this.renderData; }
/*     */    public void run() {
/* 126 */     for (ObjectIterator<ChunkedBlockRegion.ChunkData> objectIterator = this.renderData.chunkData.values().iterator(); objectIterator.hasNext(); ) { ChunkedBlockRegion.ChunkData chunkDatum = objectIterator.next();
/* 127 */       if (chunkDatum.block != null) {
/* 128 */         EditorUI.deferredClose((AutoCloseable)chunkDatum.block);
/*     */       }
/* 130 */       if (chunkDatum.outline != null) {
/* 131 */         EditorUI.deferredClose((AutoCloseable)chunkDatum.outline);
/*     */       } }
/*     */     
/* 134 */     this.renderData.chunkData.clear();
/* 135 */     this.renderData.tessellatedBlockCache.close();
/* 136 */     this.renderData.outlineProvider.close();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\regions\ChunkedBlockRegion$CleanState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */