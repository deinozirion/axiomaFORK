/*    */ package com.moulberry.axiom.blueprint;
/*    */ 
/*    */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import net.minecraft.class_2487;
/*    */ import net.minecraft.class_2540;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2841;
/*    */ 
/*    */ public final class RawBlueprint extends Record {
/*    */   private final BlueprintHeader header;
/*    */   private final byte[] thumbnail;
/*    */   private final Long2ObjectMap<class_2841<class_2680>> blocks;
/*    */   private final Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*    */   private final List<class_2487> entities;
/*    */   
/* 18 */   public RawBlueprint(BlueprintHeader header, byte[] thumbnail, Long2ObjectMap<class_2841<class_2680>> blocks, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities) { this.header = header; this.thumbnail = thumbnail; this.blocks = blocks; this.blockEntities = blockEntities; this.entities = entities; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/blueprint/RawBlueprint;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 18 */     //   0	7	0	this	Lcom/moulberry/axiom/blueprint/RawBlueprint; } public BlueprintHeader header() { return this.header; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/blueprint/RawBlueprint;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/blueprint/RawBlueprint; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/blueprint/RawBlueprint;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #18	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/blueprint/RawBlueprint;
/* 18 */     //   0	8	1	o	Ljava/lang/Object; } public byte[] thumbnail() { return this.thumbnail; } public Long2ObjectMap<class_2841<class_2680>> blocks() { return this.blocks; } public Long2ObjectMap<CompressedBlockEntity> blockEntities() { return this.blockEntities; } public List<class_2487> entities() { return this.entities; }
/*    */ 
/*    */   
/*    */   public static void writeHeader(class_2540 friendlyByteBuf, RawBlueprint rawBlueprint) {
/* 22 */     rawBlueprint.header.write(friendlyByteBuf);
/* 23 */     friendlyByteBuf.method_10813(rawBlueprint.thumbnail);
/*    */   }
/*    */   
/*    */   public static RawBlueprint readHeader(class_2540 friendlyByteBuf) {
/* 27 */     BlueprintHeader header = BlueprintHeader.read(friendlyByteBuf);
/* 28 */     byte[] thumbnail = friendlyByteBuf.method_10795();
/*    */     
/* 30 */     return new RawBlueprint(header, thumbnail, null, null, null);
/*    */   }
/*    */   
/*    */   public static void write(class_2540 friendlyByteBuf, RawBlueprint rawBlueprint) {
/* 34 */     rawBlueprint.header.write(friendlyByteBuf);
/* 35 */     friendlyByteBuf.method_10813(rawBlueprint.thumbnail);
/*    */     
/* 37 */     LongSet chunkKeys = rawBlueprint.blocks.keySet();
/* 38 */     friendlyByteBuf.method_10804(chunkKeys.size());
/*    */     
/* 40 */     LongIterator longIterator = chunkKeys.longIterator();
/* 41 */     while (longIterator.hasNext()) {
/* 42 */       long pos = longIterator.nextLong();
/* 43 */       friendlyByteBuf.method_52974(pos);
/* 44 */       ((class_2841)rawBlueprint.blocks.get(pos)).method_12325(friendlyByteBuf);
/*    */     } 
/*    */     
/* 47 */     LongSet blockEntityKeys = rawBlueprint.blockEntities.keySet();
/* 48 */     friendlyByteBuf.method_10804(blockEntityKeys.size());
/*    */     
/* 50 */     longIterator = blockEntityKeys.longIterator();
/* 51 */     while (longIterator.hasNext()) {
/* 52 */       long pos = longIterator.nextLong();
/* 53 */       friendlyByteBuf.method_52974(pos);
/* 54 */       ((CompressedBlockEntity)rawBlueprint.blockEntities.get(pos)).write(friendlyByteBuf);
/*    */     } 
/*    */     
/* 57 */     friendlyByteBuf.method_10804(rawBlueprint.entities.size());
/* 58 */     for (class_2487 entity : rawBlueprint.entities) {
/* 59 */       friendlyByteBuf.method_10794((class_2520)entity);
/*    */     }
/*    */   }
/*    */   
/*    */   public static RawBlueprint read(class_2540 friendlyByteBuf) {
/* 64 */     BlueprintHeader header = BlueprintHeader.read(friendlyByteBuf);
/* 65 */     byte[] thumbnail = friendlyByteBuf.method_10795();
/*    */     
/* 67 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap1 = new Long2ObjectOpenHashMap();
/*    */     
/* 69 */     class_2680 emptyBlockState = header.emptyBlockState();
/*    */     
/* 71 */     int chunkCount = friendlyByteBuf.method_10816();
/* 72 */     for (int i = 0; i < chunkCount; i++) {
/* 73 */       long pos = friendlyByteBuf.readLong();
/*    */       
/* 75 */       class_2841<class_2680> palettedContainer = new class_2841((class_2359)class_2248.field_10651, emptyBlockState, class_2841.class_6563.field_34569);
/* 76 */       palettedContainer.method_12326(friendlyByteBuf);
/*    */       
/* 78 */       long2ObjectOpenHashMap1.put(pos, palettedContainer);
/*    */     } 
/*    */     
/* 81 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap();
/*    */     
/* 83 */     int blockEntityCount = friendlyByteBuf.method_10816();
/* 84 */     for (int j = 0; j < blockEntityCount; j++) {
/* 85 */       long pos = friendlyByteBuf.readLong();
/*    */       
/* 87 */       CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.read(friendlyByteBuf);
/* 88 */       long2ObjectOpenHashMap2.put(pos, compressedBlockEntity);
/*    */     } 
/*    */     
/* 91 */     List<class_2487> entities = new ArrayList<>();
/*    */     
/* 93 */     int entityCount = friendlyByteBuf.method_10816();
/* 94 */     for (int k = 0; k < entityCount; k++) {
/* 95 */       entities.add(friendlyByteBuf.method_10798());
/*    */     }
/*    */     
/* 98 */     return new RawBlueprint(header, thumbnail, (Long2ObjectMap<class_2841<class_2680>>)long2ObjectOpenHashMap1, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap2, entities);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\blueprint\RawBlueprint.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */