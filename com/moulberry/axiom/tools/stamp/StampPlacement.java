/*     */ package com.moulberry.axiom.tools.stamp;public final class StampPlacement extends Record { private final ChunkedBlockRegion blockRegion;
/*     */   private final Long2ObjectMap<CompressedBlockEntity> blockEntities;
/*     */   private final TransformedBlockRegions originalSet;
/*     */   private final int originalRotations;
/*     */   private final boolean originalFlipX;
/*     */   private final boolean originalFlipZ;
/*     */   private final int x;
/*     */   private final int y;
/*     */   private final int z;
/*     */   private final int baseX;
/*     */   private final int baseY;
/*     */   private final int baseZ;
/*     */   
/*  14 */   public StampPlacement(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, TransformedBlockRegions originalSet, int originalRotations, boolean originalFlipX, boolean originalFlipZ, int x, int y, int z, int baseX, int baseY, int baseZ) { this.blockRegion = blockRegion; this.blockEntities = blockEntities; this.originalSet = originalSet; this.originalRotations = originalRotations; this.originalFlipX = originalFlipX; this.originalFlipZ = originalFlipZ; this.x = x; this.y = y; this.z = z; this.baseX = baseX; this.baseY = baseY; this.baseZ = baseZ; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/stamp/StampPlacement;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #14	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*  14 */     //   0	7	0	this	Lcom/moulberry/axiom/tools/stamp/StampPlacement; } public ChunkedBlockRegion blockRegion() { return this.blockRegion; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/stamp/StampPlacement;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #14	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/tools/stamp/StampPlacement; } public final boolean equals(Object o) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/stamp/StampPlacement;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #14	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/tools/stamp/StampPlacement;
/*  14 */     //   0	8	1	o	Ljava/lang/Object; } public Long2ObjectMap<CompressedBlockEntity> blockEntities() { return this.blockEntities; } public TransformedBlockRegions originalSet() { return this.originalSet; } public int originalRotations() { return this.originalRotations; } public boolean originalFlipX() { return this.originalFlipX; } public boolean originalFlipZ() { return this.originalFlipZ; } public int x() { return this.x; } public int y() { return this.y; } public int z() { return this.z; } public int baseX() { return this.baseX; } public int baseY() { return this.baseY; } public int baseZ() { return this.baseZ; }
/*     */ 
/*     */ 
/*     */   
/*     */   public StampPlacement withBasePosition(int baseX, int baseY, int baseZ) {
/*  19 */     int relX = this.x - this.baseX;
/*  20 */     int relY = this.y - this.baseY;
/*  21 */     int relZ = this.z - this.baseZ;
/*     */     
/*  23 */     return new StampPlacement(this.blockRegion, this.blockEntities, this.originalSet, this.originalRotations, this.originalFlipX, this.originalFlipZ, baseX + relX, baseY + relY, baseZ + relZ, baseX, baseY, baseZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StampPlacement rotate(int rotations) {
/*  32 */     int newRotations = (this.originalRotations + rotations) % 4;
/*     */     
/*  34 */     return new StampPlacement(this.originalSet
/*  35 */         .getBlocks(newRotations, this.originalFlipX, this.originalFlipZ), this.originalSet
/*  36 */         .getBlockEntities(newRotations, this.originalFlipX, this.originalFlipZ), this.originalSet, newRotations, this.originalFlipX, this.originalFlipZ, this.x, this.y, this.z, this.baseX, this.baseY, this.baseZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pasteInto(ChunkedBlockRegion into, Long2ObjectMap<CompressedBlockEntity> blockEntities, MaskContext maskContext, MaskElement maskElement) {
/*  43 */     int minX = this.blockRegion.min().method_10263();
/*  44 */     int minY = this.blockRegion.min().method_10264();
/*  45 */     int minZ = this.blockRegion.min().method_10260();
/*  46 */     int maxX = this.blockRegion.max().method_10263();
/*  47 */     int maxY = this.blockRegion.max().method_10264();
/*  48 */     int maxZ = this.blockRegion.max().method_10260();
/*     */     
/*  50 */     int xo = this.x - (maxX + minX) / 2;
/*  51 */     int yo = this.y - (maxY + minY) / 2;
/*  52 */     int zo = this.z - (maxZ + minZ) / 2;
/*     */     
/*  54 */     this.blockRegion.forEachEntry((x, y, z, state) -> {
/*     */           if (!maskElement.test(maskContext.reset(), x + xo, y + yo, z + zo)) {
/*     */             return;
/*     */           }
/*     */           CompressedBlockEntity blockEntity = (CompressedBlockEntity)this.blockEntities.get(class_2338.method_10064(x, y, z));
/*     */           into.addBlock(x + xo, y + yo, z + zo, state);
/*     */           if (blockEntity != null) {
/*     */             blockEntities.put(class_2338.method_10064(x + xo, y + yo, z + zo), blockEntity);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void pasteIntoExtendToGround(ChunkedBlockRegion into, Long2ObjectMap<CompressedBlockEntity> blockEntities, MaskContext maskContext, MaskElement maskElement) {
/*  68 */     int minX = this.blockRegion.min().method_10263();
/*  69 */     int minY = this.blockRegion.min().method_10264();
/*  70 */     int minZ = this.blockRegion.min().method_10260();
/*  71 */     int maxX = this.blockRegion.max().method_10263();
/*  72 */     int maxY = this.blockRegion.max().method_10264();
/*  73 */     int maxZ = this.blockRegion.max().method_10260();
/*     */     
/*  75 */     int xo = this.x - (maxX + minX) / 2;
/*  76 */     int yo = this.y - (maxY + minY) / 2;
/*  77 */     int zo = this.z - (maxZ + minZ) / 2;
/*     */     
/*  79 */     this.blockRegion.forEachEntry((x, y, z, state) -> {
/*     */           if (!maskElement.test(maskContext.reset(), x + xo, y + yo, z + zo)) {
/*     */             return;
/*     */           }
/*     */           CompressedBlockEntity blockEntity = (CompressedBlockEntity)this.blockEntities.get(class_2338.method_10064(x, y, z));
/*     */           into.addBlock(x + xo, y + yo, z + zo, state);
/*     */           if (blockEntity != null) {
/*     */             blockEntities.put(class_2338.method_10064(x + xo, y + yo, z + zo), blockEntity);
/*     */           }
/*     */           if (y == minY && state.method_51366()) {
/*     */             for (int y2 = y - 1; y2 > y - 33; y2--) {
/*     */               if (!maskElement.test(maskContext.reset(), x + xo, y2 + yo, z + zo)) {
/*     */                 return;
/*     */               }
/*     */               if (maskContext.getBlockState(x + xo, y2 + yo, z + zo).method_51366()) {
/*     */                 break;
/*     */               }
/*     */               into.addBlock(x + xo, y2 + yo, z + zo, state);
/*     */               if (blockEntity != null) {
/*     */                 blockEntities.put(class_2338.method_10064(x + xo, y2 + yo, z + zo), blockEntity);
/*     */               }
/*     */             } 
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pasteIntoApplyGravity(ChunkedBlockRegion into, Long2ObjectMap<CompressedBlockEntity> blockEntities, class_1937 level, MaskContext maskContext, MaskElement maskElement) {
/* 109 */     int minX = this.blockRegion.min().method_10263();
/* 110 */     int minY = this.blockRegion.min().method_10264();
/* 111 */     int minZ = this.blockRegion.min().method_10260();
/* 112 */     int maxX = this.blockRegion.max().method_10263();
/* 113 */     int maxY = this.blockRegion.max().method_10264();
/* 114 */     int maxZ = this.blockRegion.max().method_10260();
/*     */     
/* 116 */     int xo = this.x - (maxX + minX) / 2;
/* 117 */     int yo = this.y - (maxY + minY) / 2;
/* 118 */     int zo = this.z - (maxZ + minZ) / 2;
/*     */     
/* 120 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 122 */     this.blockRegion.forEachEntryLowestFirst((x, y, z, state) -> {
/*     */           for (int y2 = y - 1; y2 > y - 33; y2--) {
/*     */             mutableBlockPos.method_10103(x + xo, y2 + yo, z + zo);
/*     */             class_2680 existing = into.getBlockStateOrDelegate((class_2338)mutableBlockPos, level);
/*     */             if (!existing.method_26215()) {
/*     */               if (!maskElement.test(maskContext.reset(), x + xo, y2 + yo + 1, z + zo)) {
/*     */                 return;
/*     */               }
/*     */               into.addBlock(x + xo, y2 + yo + 1, z + zo, state);
/*     */               long pos = class_2338.method_10064(x, y, z);
/*     */               CompressedBlockEntity blockEntity = (CompressedBlockEntity)this.blockEntities.get(pos);
/*     */               if (blockEntity != null) {
/*     */                 blockEntities.put(class_2338.method_10064(x + xo, y2 + yo + 1, z + zo), blockEntity);
/*     */               }
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public class_243 getRenderOffset() {
/* 146 */     int minX = this.blockRegion.min().method_10263();
/* 147 */     int minY = this.blockRegion.min().method_10264();
/* 148 */     int minZ = this.blockRegion.min().method_10260();
/* 149 */     int maxX = this.blockRegion.max().method_10263();
/* 150 */     int maxY = this.blockRegion.max().method_10264();
/* 151 */     int maxZ = this.blockRegion.max().method_10260();
/*     */     
/* 153 */     int x = this.x - (maxX + minX) / 2;
/* 154 */     int y = this.y - (maxY + minY) / 2;
/* 155 */     int z = this.z - (maxZ + minZ) / 2;
/*     */     
/* 157 */     return new class_243(x, y, z);
/*     */   }
/*     */   
/*     */   public void applyFailingDestinationMaskPreview(ChunkedBooleanRegion previewFailingDestinationMask, MaskContext maskContext, MaskElement maskElement) {
/* 161 */     int minX = this.blockRegion.min().method_10263();
/* 162 */     int minY = this.blockRegion.min().method_10264();
/* 163 */     int minZ = this.blockRegion.min().method_10260();
/* 164 */     int maxX = this.blockRegion.max().method_10263();
/* 165 */     int maxY = this.blockRegion.max().method_10264();
/* 166 */     int maxZ = this.blockRegion.max().method_10260();
/*     */     
/* 168 */     int xo = this.x - (maxX + minX) / 2;
/* 169 */     int yo = this.y - (maxY + minY) / 2;
/* 170 */     int zo = this.z - (maxZ + minZ) / 2;
/*     */     
/* 172 */     this.blockRegion.forEachEntry((x, y, z, state) -> {
/*     */           if (!maskElement.test(maskContext.reset(), x + xo, y + yo, z + zo))
/*     */             previewFailingDestinationMask.add(x + xo, y + yo, z + zo); 
/*     */         });
/*     */   } }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\stamp\StampPlacement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */