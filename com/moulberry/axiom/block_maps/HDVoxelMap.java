/*     */ package com.moulberry.axiom.block_maps;
/*     */ 
/*     */ import com.moulberry.axiom.capabilities.Tinker;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_5794;
/*     */ 
/*     */ public class HDVoxelMap {
/*     */   public static final class HDVoxelBaseBlocks extends Record { private final class_2248 full;
/*     */     private final class_2248 stair;
/*     */     private final class_2248 slab;
/*     */     
/*  18 */     public HDVoxelBaseBlocks(class_2248 full, class_2248 stair, class_2248 slab) { this.full = full; this.stair = stair; this.slab = slab; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  18 */       //   0	7	0	this	Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks; } public class_2248 full() { return this.full; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/block_maps/HDVoxelMap$HDVoxelBaseBlocks;
/*  18 */       //   0	8	1	o	Ljava/lang/Object; } public class_2248 stair() { return this.stair; } public class_2248 slab() { return this.slab; }
/*  19 */      } private static final Map<class_2248, HDVoxelBaseBlocks> VOXEL_BASE_BLOCKS_MAP = new HashMap<>();
/*  20 */   private static final Map<class_2248, HDVoxelBaseBlocks> VOXEL_BASE_BLOCKS_FULL_MAP = new HashMap<>();
/*     */   static {
/*  22 */     class_5793.method_33467().forEach(blockFamily -> {
/*     */           class_2248 base = blockFamily.method_33469();
/*     */           class_2248 stairs = blockFamily.method_33470(class_5794.class_5796.field_28540);
/*     */           class_2248 slab = blockFamily.method_33470(class_5794.class_5796.field_28539);
/*     */           if (stairs != null && slab != null) {
/*     */             process(base, stairs, slab);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private static void process(class_2248 full, class_2248 stair, class_2248 slab) {
/*  34 */     HDVoxelBaseBlocks hdVoxelBaseBlocks = new HDVoxelBaseBlocks(full, stair, slab);
/*  35 */     VOXEL_BASE_BLOCKS_FULL_MAP.put(full, hdVoxelBaseBlocks);
/*  36 */     VOXEL_BASE_BLOCKS_MAP.put(full, hdVoxelBaseBlocks);
/*  37 */     VOXEL_BASE_BLOCKS_MAP.put(stair, hdVoxelBaseBlocks);
/*  38 */     VOXEL_BASE_BLOCKS_MAP.put(slab, hdVoxelBaseBlocks);
/*     */   }
/*     */   
/*     */   public static HDVoxelBaseBlocks getAssociatedBlocks(class_2248 block) {
/*  42 */     return VOXEL_BASE_BLOCKS_MAP.get(block);
/*     */   }
/*     */   
/*     */   public static HDVoxelBaseBlocks getAssociatedBlocksForFull(class_2248 block) {
/*  46 */     return VOXEL_BASE_BLOCKS_FULL_MAP.get(block);
/*     */   }
/*     */   
/*     */   public static void downsizePathTool(ChunkedBlockRegion doubleSizeRegion, ChunkedBlockRegion into) { class_2680 full, stair, slab;
/*  50 */     PositionSet tempSet = new PositionSet();
/*     */     
/*  52 */     doubleSizeRegion.forEachChunk((cx, cy, cz, blocks) -> {
/*     */           class_2680[] minusX = doubleSizeRegion.getChunk(cx - 1, cy, cz);
/*     */           class_2680[] plusX = doubleSizeRegion.getChunk(cx + 1, cy, cz);
/*     */           class_2680[] minusY = doubleSizeRegion.getChunk(cx, cy - 1, cz);
/*     */           class_2680[] plusY = doubleSizeRegion.getChunk(cx, cy + 1, cz);
/*     */           class_2680[] minusZ = doubleSizeRegion.getChunk(cx, cy, cz - 1);
/*     */           class_2680[] plusZ = doubleSizeRegion.getChunk(cx, cy, cz + 1);
/*     */           for (int x = 0; x < 16; x += 2) {
/*     */             for (int y = 0; y < 16; y += 2) {
/*     */               for (int z = 0; z < 16; z += 2) {
/*     */                 int bits = 0;
/*     */                 if (blocks[x + y * 16 + z * 16 * 16] != null)
/*     */                   bits |= 0x80; 
/*     */                 if (blocks[x + y * 16 + (z + 1) * 16 * 16] != null)
/*     */                   bits |= 0x40; 
/*     */                 if (blocks[x + 1 + y * 16 + z * 16 * 16] != null)
/*     */                   bits |= 0x20; 
/*     */                 if (blocks[x + 1 + y * 16 + (z + 1) * 16 * 16] != null)
/*     */                   bits |= 0x10; 
/*     */                 if (blocks[x + (y + 1) * 16 + z * 16 * 16] != null)
/*     */                   bits |= 0x8; 
/*     */                 if (blocks[x + (y + 1) * 16 + (z + 1) * 16 * 16] != null)
/*     */                   bits |= 0x4; 
/*     */                 if (blocks[x + 1 + (y + 1) * 16 + z * 16 * 16] != null)
/*     */                   bits |= 0x2; 
/*     */                 if (blocks[x + 1 + (y + 1) * 16 + (z + 1) * 16 * 16] != null)
/*     */                   bits |= 0x1; 
/*     */                 if (bits != 0) {
/*     */                   int minError = Integer.MAX_VALUE;
/*     */                   int closestValid = 255;
/*     */                   for (int voxel : Tinker.validVoxel222) {
/*     */                     int different = (bits ^ voxel) & 0xFF;
/*     */                     int error = Integer.bitCount(different) * 3;
/*     */                     if ((different & 0x80) != 0 && (voxel & 0x80) != 0)
/*     */                       error += penalizeJagged(x, y, z, blocks, minusX, plusX, minusY, plusY, minusZ, plusZ) * 2; 
/*     */                     if ((different & 0x40) != 0 && (voxel & 0x40) != 0)
/*     */                       error += penalizeJagged(x, y, z + 1, blocks, minusX, plusX, minusY, plusY, minusZ, plusZ) * 2; 
/*     */                     if ((different & 0x20) != 0 && (voxel & 0x20) != 0)
/*     */                       error += penalizeJagged(x + 1, y, z, blocks, minusX, plusX, minusY, plusY, minusZ, plusZ) * 2; 
/*     */                     if ((different & 0x10) != 0 && (voxel & 0x10) != 0)
/*     */                       error += penalizeJagged(x + 1, y, z + 1, blocks, minusX, plusX, minusY, plusY, minusZ, plusZ) * 2; 
/*     */                     if ((different & 0x8) != 0 && (voxel & 0x8) != 0)
/*     */                       error += penalizeJagged(x, y + 1, z, blocks, minusX, plusX, minusY, plusY, minusZ, plusZ) * 2; 
/*     */                     if ((different & 0x4) != 0 && (voxel & 0x4) != 0)
/*     */                       error += penalizeJagged(x, y + 1, z + 1, blocks, minusX, plusX, minusY, plusY, minusZ, plusZ) * 2; 
/*     */                     if ((different & 0x2) != 0 && (voxel & 0x2) != 0)
/*     */                       error += penalizeJagged(x + 1, y + 1, z, blocks, minusX, plusX, minusY, plusY, minusZ, plusZ) * 2; 
/*     */                     if ((different & 0x1) != 0 && (voxel & 0x1) != 0)
/*     */                       error += penalizeJagged(x + 1, y + 1, z + 1, blocks, minusX, plusX, minusY, plusY, minusZ, plusZ) * 2; 
/*     */                     error *= 16;
/*     */                     error += 8 - Integer.bitCount(voxel & 0xFF);
/*     */                     if (error < minError) {
/*     */                       minError = error;
/*     */                       closestValid = voxel;
/*     */                     } 
/*     */                   } 
/*     */                   if ((closestValid & 0x80) != 0)
/*     */                     tempSet.add(cx * 16 + x, cy * 16 + y, cz * 16 + z); 
/*     */                   if ((closestValid & 0x40) != 0)
/*     */                     tempSet.add(cx * 16 + x, cy * 16 + y, cz * 16 + z + 1); 
/*     */                   if ((closestValid & 0x20) != 0)
/*     */                     tempSet.add(cx * 16 + x + 1, cy * 16 + y, cz * 16 + z); 
/*     */                   if ((closestValid & 0x10) != 0)
/*     */                     tempSet.add(cx * 16 + x + 1, cy * 16 + y, cz * 16 + z + 1); 
/*     */                   if ((closestValid & 0x8) != 0)
/*     */                     tempSet.add(cx * 16 + x, cy * 16 + y + 1, cz * 16 + z); 
/*     */                   if ((closestValid & 0x4) != 0)
/*     */                     tempSet.add(cx * 16 + x, cy * 16 + y + 1, cz * 16 + z + 1); 
/*     */                   if ((closestValid & 0x2) != 0)
/*     */                     tempSet.add(cx * 16 + x + 1, cy * 16 + y + 1, cz * 16 + z); 
/*     */                   if ((closestValid & 0x1) != 0)
/*     */                     tempSet.add(cx * 16 + x + 1, cy * 16 + y + 1, cz * 16 + z + 1); 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/* 129 */     PositionSet tempSet2 = new PositionSet();
/*     */     
/* 131 */     tempSet.forEach((x, y, z) -> {
/*     */           tempSet2.add(x, y, z); if (tempSet.contains(x + 2, y, z))
/*     */             tempSet2.add(x + 1, y, z);  if (tempSet.contains(x, y + 2, z))
/*     */             tempSet2.add(x, y + 1, z); 
/*     */           if (tempSet.contains(x, y, z + 2))
/*     */             tempSet2.add(x, y, z + 1); 
/*     */         });
/* 138 */     class_2680 activeBlock = Tool.getActiveBlock();
/* 139 */     HDVoxelBaseBlocks blocks = getAssociatedBlocks(activeBlock.method_26204());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 145 */     if (blocks == null) {
/* 146 */       full = class_2246.field_10340.method_9564();
/* 147 */       stair = class_2246.field_10440.method_9564();
/* 148 */       slab = class_2246.field_10454.method_9564();
/*     */     } else {
/* 150 */       full = blocks.full().method_9564();
/* 151 */       stair = blocks.stair().method_9564();
/* 152 */       slab = blocks.slab().method_9564();
/*     */     } 
/*     */     
/* 155 */     tempSet2.forEachChunk((cx, cy, cz, chunk) -> {
/*     */           for (int x = 0; x < 16; x += 2) {
/*     */             for (int y = 0; y < 16; y += 2) {
/*     */               for (int z = 0; z < 16; z += 2) {
/*     */                 int bits = 0; if ((chunk[y + z * 16] & 1 << x) != 0)
/*     */                   bits |= 0x80;  if ((chunk[y + (z + 1) * 16] & 1 << x) != 0)
/*     */                   bits |= 0x40;  if ((chunk[y + z * 16] & 1 << x + 1) != 0)
/*     */                   bits |= 0x20; 
/*     */                 if ((chunk[y + (z + 1) * 16] & 1 << x + 1) != 0)
/*     */                   bits |= 0x10; 
/*     */                 if ((chunk[y + 1 + z * 16] & 1 << x) != 0)
/*     */                   bits |= 0x8; 
/*     */                 if ((chunk[y + 1 + (z + 1) * 16] & 1 << x) != 0)
/*     */                   bits |= 0x4; 
/*     */                 if ((chunk[y + 1 + z * 16] & 1 << x + 1) != 0)
/*     */                   bits |= 0x2; 
/*     */                 if ((chunk[y + 1 + (z + 1) * 16] & 1 << x + 1) != 0)
/*     */                   bits |= 0x1; 
/*     */                 if (bits != 0) {
/*     */                   class_2680 validBlock = Tinker.createFromVoxel222(bits, full, stair, slab);
/*     */                   into.addBlockWithoutDirty(cx * 8 + x / 2, cy * 8 + y / 2, cz * 8 + z / 2, validBlock);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/* 180 */         }); } private static int penalizeJagged(int x, int y, int z, class_2680[] blocks, class_2680[] minusX, class_2680[] plusX, class_2680[] minusY, class_2680[] plusY, class_2680[] minusZ, class_2680[] plusZ) { int jagged = 0;
/*     */     
/* 182 */     boolean plusEmpty = (x == 15) ? ((plusX == null || plusX[0 + y * 16 + z * 16 * 16] == null)) : ((blocks[x + 1 + y * 16 + z * 16 * 16] == null));
/* 183 */     boolean minusEmpty = (x == 0) ? ((minusX == null || minusX[15 + y * 16 + z * 16 * 16] == null)) : ((blocks[x - 1 + y * 16 + z * 16 * 16] == null));
/* 184 */     if (plusEmpty && minusEmpty) {
/* 185 */       jagged++;
/*     */     }
/*     */     
/* 188 */     plusEmpty = (y == 15) ? ((plusY == null || plusY[x + 0 + z * 16 * 16] == null)) : ((blocks[x + (y + 1) * 16 + z * 16 * 16] == null));
/* 189 */     minusEmpty = (y == 0) ? ((minusY == null || minusY[x + 240 + z * 16 * 16] == null)) : ((blocks[x + (y - 1) * 16 + z * 16 * 16] == null));
/* 190 */     if (plusEmpty && minusEmpty) {
/* 191 */       jagged++;
/*     */     }
/*     */     
/* 194 */     plusEmpty = (z == 15) ? ((plusZ == null || plusZ[x + y * 16 + 0] == null)) : ((blocks[x + y * 16 + (z + 1) * 16 * 16] == null));
/* 195 */     minusEmpty = (z == 0) ? ((minusZ == null || minusZ[x + y * 16 + 3840] == null)) : ((blocks[x + y * 16 + (z - 1) * 16 * 16] == null));
/* 196 */     if (plusEmpty && minusEmpty) {
/* 197 */       jagged++;
/*     */     }
/*     */     
/* 200 */     return jagged; }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\HDVoxelMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */