/*    */ package com.moulberry.axiom.clipboard;
/*    */ 
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*    */ import net.minecraft.class_2338;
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
/*    */ public final class CopyResult
/*    */   extends Record
/*    */ {
/*    */   private final ChunkedBlockRegion chunkedBlockRegion;
/*    */   private final Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*    */   private final class_2338 realOffset;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #49	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #49	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #49	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public CopyResult(ChunkedBlockRegion chunkedBlockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, class_2338 realOffset) {
/* 49 */     this.chunkedBlockRegion = chunkedBlockRegion; this.blockEntities = blockEntities; this.realOffset = realOffset; } public ChunkedBlockRegion chunkedBlockRegion() { return this.chunkedBlockRegion; } public Long2ObjectMap<CompressedBlockEntity> blockEntities() { return this.blockEntities; } public class_2338 realOffset() { return this.realOffset; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\SelectionBuffer$CopyResult.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */