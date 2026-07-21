/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import java.util.EnumMap;
/*     */ import net.minecraft.class_9801;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class CompiledChunkData
/*     */ {
/* 105 */   EnumMap<ChunkRenderOverrider.AxiomChunkOverrideLayer, class_9801> buffers = new EnumMap<>(ChunkRenderOverrider.AxiomChunkOverrideLayer.class);
/* 106 */   SortStateWrapper sortState = null;
/*     */   int offsetX;
/*     */   int offsetY;
/*     */   int offsetZ;
/*     */   
/*     */   public CompiledChunkData(int offsetX, int offsetY, int offsetZ) {
/* 112 */     this.offsetX = offsetX;
/* 113 */     this.offsetY = offsetY;
/* 114 */     this.offsetZ = offsetZ;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\ChunkRenderOverrider$CompiledChunkData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */