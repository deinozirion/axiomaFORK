/*    */ package com.moulberry.axiom.world_modification;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2841;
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
/*    */ final class PendingChunkData
/*    */   extends Record
/*    */ {
/*    */   private final Long2ObjectMap<CompressedBlockEntity> compressedBlockEntityMap;
/*    */   private final Long2ObjectMap<class_2841<class_2680>> chunkSections;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #60	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #60	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #60	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   private PendingChunkData(Long2ObjectMap<CompressedBlockEntity> compressedBlockEntityMap, Long2ObjectMap<class_2841<class_2680>> chunkSections) {
/* 60 */     this.compressedBlockEntityMap = compressedBlockEntityMap; this.chunkSections = chunkSections; } public Long2ObjectMap<CompressedBlockEntity> compressedBlockEntityMap() { return this.compressedBlockEntityMap; } public Long2ObjectMap<class_2841<class_2680>> chunkSections() { return this.chunkSections; }
/*    */ 
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\Dispatcher$PendingChunkData.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */