/*     */ package com.moulberry.axiom.tools.smooth;
/*     */ 
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayFIFOQueue;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ClosestBlockMap
/*     */ {
/*     */   private static final int STRIDE_X = 2304;
/*     */   private static final int STRIDE_Y = 48;
/*     */   private static final int STRIDE_Z = 1;
/*     */   private final Predicate<class_2680> blockFilter;
/*     */   private final class_2680[] emptyArray;
/*  31 */   private final Long2ObjectMap<class_2680[]> map = (Long2ObjectMap<class_2680[]>)new Long2ObjectOpenHashMap();
/*     */   
/*  33 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  34 */   private class_2680[] lastChunk = null; private final PropagateData[] propagateDataArray;
/*     */   private static final class PropagateDataBlock extends Record { private final int origin; private final class_2680 blockState;
/*  36 */     private PropagateDataBlock(int origin, class_2680 blockState) { this.origin = origin; this.blockState = blockState; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/smooth/ClosestBlockMap$PropagateDataBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #36	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  36 */       //   0	7	0	this	Lcom/moulberry/axiom/tools/smooth/ClosestBlockMap$PropagateDataBlock; } public int origin() { return this.origin; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/smooth/ClosestBlockMap$PropagateDataBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #36	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  36 */       //   0	7	0	this	Lcom/moulberry/axiom/tools/smooth/ClosestBlockMap$PropagateDataBlock; } public class_2680 blockState() { return this.blockState; }
/*     */     
/*     */     public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/smooth/ClosestBlockMap$PropagateDataBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #36	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/smooth/ClosestBlockMap$PropagateDataBlock;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */     } }
/*     */   private static final class PropagateData { private int minDistanceSq; private boolean queued = false; private final List<ClosestBlockMap.PropagateDataBlock> blocks;
/*     */     private PropagateData(int minDistanceSq, List<ClosestBlockMap.PropagateDataBlock> blocks) {
/*  43 */       this.minDistanceSq = minDistanceSq;
/*  44 */       this.blocks = blocks;
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public class_2680 get(int x, int y, int z) {
/*  57 */     int xC = x >> 4;
/*  58 */     int yC = y >> 4;
/*  59 */     int zC = z >> 4;
/*     */     
/*  61 */     class_2680[] array = getOrCreateChunk(xC, yC, zC);
/*  62 */     return array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16];
/*     */   }
/*     */   
/*     */   private class_2680[] getOrCreateChunk(int xC, int yC, int zC) {
/*  66 */     return getOrCreateChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   private class_2680[] getOrCreateChunk(long pos) {
/*  70 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/*  71 */       class_2680[] chunk = (class_2680[])this.map.computeIfAbsent(pos, this::calculateBlocks);
/*  72 */       this.lastChunkPos = pos;
/*  73 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/*  76 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public ClosestBlockMap(Predicate<class_2680> blockFilter, class_2680 emptyState)
/*     */   {
/*  81 */     this.propagateDataArray = new PropagateData[110592]; this.blockFilter = blockFilter; if (!blockFilter.test(emptyState))
/*     */       throw new FaultyImplementationError();  this.emptyArray = new class_2680[4096];
/*  83 */     Arrays.fill((Object[])this.emptyArray, emptyState); } private class_2680[] calculateBlocks(long pos) { int cx = class_2338.method_10061(pos);
/*  84 */     int cy = class_2338.method_10071(pos);
/*  85 */     int cz = class_2338.method_10083(pos);
/*     */     
/*  87 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/*  88 */     if (class_638 == null) {
/*  89 */       return this.emptyArray;
/*     */     }
/*     */     
/*  92 */     Arrays.fill((Object[])this.propagateDataArray, (Object)null);
/*     */     
/*  94 */     IntArrayFIFOQueue propagateQueue = new IntArrayFIFOQueue();
/*     */ 
/*     */     
/*  97 */     class_2818 chunk = (class_2818)class_638.method_8402(cx, cz, class_2806.field_12803, false);
/*  98 */     if (chunk == null) {
/*  99 */       return this.emptyArray;
/*     */     }
/*     */     
/* 102 */     int sectionIndex = chunk.method_31603(cy);
/* 103 */     if (sectionIndex < 0 || sectionIndex >= chunk.method_32890()) {
/* 104 */       return this.emptyArray;
/*     */     }
/*     */     
/* 107 */     class_2826 section = chunk.method_38259(sectionIndex);
/* 108 */     if (section.method_38292()) {
/* 109 */       if (this.blockFilter.test(class_2246.field_10124.method_9564())) {
/* 110 */         return this.emptyArray;
/*     */       }
/* 112 */     } else if (section.method_19523(this.blockFilter)) {
/* 113 */       initialQueueChunkSection(propagateQueue, 0, 0, 0, section);
/*     */     } 
/*     */ 
/*     */     
/* 117 */     for (int cxo = -1; cxo <= 1; cxo++) {
/* 118 */       for (int czo = -1; czo <= 1; czo++) {
/* 119 */         class_2818 class_2818 = (class_2818)class_638.method_8402(cx + cxo, cz + czo, class_2806.field_12803, false);
/* 120 */         if (class_2818 != null)
/*     */         {
/* 122 */           for (int cyo = -1; cyo <= 1; cyo++) {
/* 123 */             if (cxo != 0 || cyo != 0 || czo != 0) {
/*     */               
/* 125 */               int i = class_2818.method_31603(cy + cyo);
/* 126 */               if (i >= 0 && i < class_2818.method_32890()) {
/*     */ 
/*     */ 
/*     */                 
/* 130 */                 class_2826 class_2826 = class_2818.method_38259(i);
/* 131 */                 if (class_2826.method_38292()) {
/* 132 */                   if (this.blockFilter.test(class_2246.field_10124.method_9564())) {
/* 133 */                     class_2680 air = class_2246.field_10124.method_9564();
/*     */                     
/* 135 */                     int baseIndex = (cxo + 1) * 16 * 2304 + (cyo + 1) * 16 * 48 + (czo + 1) * 16 * 1;
/*     */                     
/* 137 */                     int minX = 0;
/* 138 */                     int minY = 0;
/* 139 */                     int minZ = 0;
/* 140 */                     int maxX = 16;
/* 141 */                     int maxY = 16;
/* 142 */                     int maxZ = 16;
/*     */                     
/* 144 */                     if (cxo == -1) { minX = 15; }
/* 145 */                     else if (cxo == 1) { maxX = 1; }
/* 146 */                      if (cyo == -1) { minY = 15; }
/* 147 */                     else if (cyo == 1) { maxY = 1; }
/* 148 */                      if (czo == -1) { minZ = 15; }
/* 149 */                     else if (czo == 1) { maxZ = 1; }
/*     */                     
/* 151 */                     for (int x = minX; x < maxX; x++) {
/* 152 */                       for (int y = minY; y < maxY; y++) {
/* 153 */                         for (int j = minZ; j < maxZ; j++) {
/* 154 */                           int k = baseIndex + x * 2304 + y * 48 + j * 1;
/*     */                           
/* 156 */                           PropagateDataBlock propagateDataBlock = new PropagateDataBlock(k, air);
/* 157 */                           PropagateData propagateData = new PropagateData(0, List.of(propagateDataBlock));
/* 158 */                           propagateData.queued = true;
/* 159 */                           this.propagateDataArray[k] = propagateData;
/* 160 */                           propagateQueue.enqueue(k);
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/* 165 */                 } else if (class_2826.method_19523(this.blockFilter)) {
/* 166 */                   initialQueueChunkSection(propagateQueue, cxo, czo, cyo, class_2826);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }  } 
/*     */       } 
/* 172 */     }  if (propagateQueue.isEmpty())
/*     */     {
/* 174 */       return this.emptyArray;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 180 */     while (!propagateQueue.isEmpty()) {
/* 181 */       int i = propagateQueue.dequeueInt();
/* 182 */       int x = i / 2304;
/* 183 */       int y = (i - x * 2304) / 48;
/* 184 */       int j = (i - x * 2304 - y * 48) / 1;
/*     */       
/* 186 */       PropagateData propagateData = this.propagateDataArray[i];
/* 187 */       propagateData.queued = false;
/*     */       
/* 189 */       if (x < 31) {
/* 190 */         propagateTo(i + 2304, this.propagateDataArray, propagateQueue, propagateData.blocks);
/*     */       }
/* 192 */       if (x > 16) {
/* 193 */         propagateTo(i - 2304, this.propagateDataArray, propagateQueue, propagateData.blocks);
/*     */       }
/* 195 */       if (y < 31) {
/* 196 */         propagateTo(i + 48, this.propagateDataArray, propagateQueue, propagateData.blocks);
/*     */       }
/* 198 */       if (y > 16) {
/* 199 */         propagateTo(i - 48, this.propagateDataArray, propagateQueue, propagateData.blocks);
/*     */       }
/* 201 */       if (j < 31) {
/* 202 */         propagateTo(i + 1, this.propagateDataArray, propagateQueue, propagateData.blocks);
/*     */       }
/* 204 */       if (j > 16) {
/* 205 */         propagateTo(i - 1, this.propagateDataArray, propagateQueue, propagateData.blocks);
/*     */       }
/*     */     } 
/*     */     
/* 209 */     class_2680[] finalBlocks = new class_2680[4096];
/* 210 */     int index = 0;
/* 211 */     for (int z = 16; z < 32; z++) {
/* 212 */       for (int y = 16; y < 32; y++) {
/* 213 */         for (int x = 16; x < 32; x++) {
/* 214 */           List<PropagateDataBlock> blockList = (this.propagateDataArray[x * 2304 + y * 48 + z * 1]).blocks;
/*     */           
/* 216 */           if (blockList.size() == 1) {
/* 217 */             finalBlocks[index++] = ((PropagateDataBlock)blockList.get(0)).blockState;
/*     */           } else {
/* 219 */             class_2680 bestBlock = null;
/* 220 */             int leastVerticalDistance = Integer.MAX_VALUE;
/* 221 */             for (PropagateDataBlock block : blockList) {
/* 222 */               int oy = (block.origin - block.origin / 2304 * 2304) / 48;
/* 223 */               int dy = Math.abs(oy - y);
/*     */               
/* 225 */               if (dy < leastVerticalDistance) {
/* 226 */                 leastVerticalDistance = dy;
/* 227 */                 bestBlock = block.blockState;
/*     */               } 
/*     */             } 
/*     */             
/* 231 */             finalBlocks[index++] = bestBlock;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 236 */     return finalBlocks; }
/*     */ 
/*     */ 
/*     */   
/*     */   private void initialQueueChunkSection(IntArrayFIFOQueue propagateQueue, int cxo, int czo, int cyo, class_2826 section) {
/* 241 */     class_2841<class_2680> container = section.method_12265();
/*     */     
/* 243 */     int index = (cxo + 1) * 16 * 2304 + (cyo + 1) * 16 * 48 + (czo + 1) * 16 * 1;
/* 244 */     for (int x = 0; x < 16; x++) {
/* 245 */       for (int y = 0; y < 16; y++) {
/* 246 */         for (int z = 0; z < 16; z++) {
/* 247 */           class_2680 block = (class_2680)container.method_12321(x, y, z);
/* 248 */           if (this.blockFilter.test(block)) {
/* 249 */             PropagateDataBlock propagateDataBlock = new PropagateDataBlock(index, block);
/* 250 */             PropagateData propagateData = new PropagateData(0, List.of(propagateDataBlock));
/* 251 */             propagateData.queued = true;
/* 252 */             this.propagateDataArray[index] = propagateData;
/* 253 */             propagateQueue.enqueue(index);
/*     */           } 
/*     */           
/* 256 */           index++;
/*     */         } 
/* 258 */         index += 32;
/*     */       } 
/* 260 */       index += 1536;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void propagateTo(int index, PropagateData[] propagateDataArray, IntArrayFIFOQueue propagateQueue, List<PropagateDataBlock> blocks) {
/* 266 */     PropagateData propagateData = propagateDataArray[index];
/* 267 */     if (propagateData != null && propagateData.minDistanceSq == 0)
/*     */       return; 
/* 269 */     int minDistanceSq = Integer.MAX_VALUE;
/* 270 */     PropagateDataBlock minPropagate = null;
/*     */     
/* 272 */     int x = index / 2304;
/* 273 */     int y = (index - x * 2304) / 48;
/* 274 */     int z = (index - x * 2304 - y * 48) / 1;
/*     */     
/* 276 */     for (PropagateDataBlock block : blocks) {
/* 277 */       int ox = block.origin / 2304;
/* 278 */       int oy = (block.origin - ox * 2304) / 48;
/* 279 */       int oz = (block.origin - ox * 2304 - oy * 48) / 1;
/*     */       
/* 281 */       int dx = ox - x;
/* 282 */       int dy = oy - y;
/* 283 */       int dz = oz - z;
/*     */       
/* 285 */       int distanceSq = dx * dx + dy * dy + dz * dz;
/* 286 */       if (distanceSq < minDistanceSq) {
/* 287 */         minDistanceSq = distanceSq;
/* 288 */         minPropagate = block;
/*     */       } 
/*     */     } 
/*     */     
/* 292 */     if (propagateData == null) {
/* 293 */       List<PropagateDataBlock> list = new ArrayList<>();
/* 294 */       list.add(minPropagate);
/* 295 */       propagateData = new PropagateData(minDistanceSq, list);
/* 296 */       propagateData.queued = true;
/* 297 */       propagateDataArray[index] = propagateData;
/* 298 */       propagateQueue.enqueue(index);
/* 299 */     } else if (minDistanceSq < propagateData.minDistanceSq) {
/* 300 */       propagateData.minDistanceSq = minDistanceSq;
/* 301 */       propagateData.blocks.clear();
/* 302 */       propagateData.blocks.add(minPropagate);
/* 303 */       if (!propagateData.queued) {
/* 304 */         propagateQueue.enqueue(index);
/* 305 */         propagateData.queued = true;
/*     */       } 
/* 307 */     } else if (minDistanceSq == propagateData.minDistanceSq) {
/* 308 */       propagateData.blocks.add(minPropagate);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\smooth\ClosestBlockMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */