/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.BlockOrBiomeBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue;
/*     */ import java.util.Comparator;
/*     */ import java.util.concurrent.ThreadLocalRandom;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RebuildOperation
/*     */ {
/*     */   public static void rebuild(RebuildParameters parameters) {
/*  33 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*     */     
/*  35 */     ChunkedBlockRegion region = new ChunkedBlockRegion();
/*     */     
/*  37 */     class_638 level = (class_310.method_1551()).field_1687;
/*  38 */     if (level == null) {
/*     */       return;
/*     */     }
/*     */     
/*  42 */     ChunkedBlockRegion clear = new ChunkedBlockRegion();
/*     */     
/*  44 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  45 */     selectionBuffer.forEach((x, y, z) -> {
/*     */           class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           
/*     */           if (blockState.method_26204() != class_2246.field_10243) {
/*     */             region.addBlockWithoutDirty(x, y, z, blockState);
/*     */             
/*     */             clear.addBlockWithoutDirty(x, y, z, class_2246.field_10124.method_9564());
/*     */           } 
/*     */         });
/*  54 */     if (region.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/*  58 */     RegionHelper.pushBlockRegionChange(clear, "Animated Rebuild");
/*     */     
/*  60 */     rebuild(region, parameters);
/*     */   }
/*     */   
/*     */   public static void resetRebuildState() {
/*  64 */     priorityMap.clear();
/*  65 */     queue.clear();
/*  66 */     processed.clear();
/*  67 */     rebuildRegion = null;
/*  68 */     rebuildParameters = null;
/*  69 */     currentPriority = 0.0D;
/*     */   }
/*     */   
/*     */   private static void rebuild(ChunkedBlockRegion region, RebuildParameters parameters) {
/*  73 */     resetRebuildState();
/*     */     
/*  75 */     rebuildRegion = region;
/*  76 */     rebuildParameters = parameters;
/*     */     
/*  78 */     region.forEachEntry((x, y, z, blockState) -> {
/*     */           if (blockState.method_26204() == class_2246.field_10465) {
/*     */             queue.enqueue(new QueueObject(x, y, z, parameters.startDelay * 20.0F));
/*     */             
/*     */             priorityMap.put(x, y, z, parameters.startDelay * 20.0F);
/*     */           } 
/*     */         });
/*  85 */     if (queue.isEmpty()) {
/*  86 */       class_2338 min = region.min();
/*  87 */       class_2338 max = region.max();
/*     */       
/*  89 */       int x = Math.floorDiv(min.method_10263() + max.method_10263(), 2);
/*  90 */       int y = Math.floorDiv(min.method_10264() + max.method_10264(), 2);
/*  91 */       int z = Math.floorDiv(min.method_10260() + max.method_10260(), 2);
/*     */       
/*  93 */       queue.enqueue(new QueueObject(x, y, z, parameters.startDelay * 20.0F));
/*  94 */       priorityMap.put(x, y, z, parameters.startDelay * 20.0F);
/*     */     } 
/*     */   }
/*     */   private static final class QueueObject extends Record { private final int x; private final int y; private final int z; private final float priority;
/*  98 */     private QueueObject(int x, int y, int z, float priority) { this.x = x; this.y = y; this.z = z; this.priority = priority; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/RebuildOperation$QueueObject;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #98	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  98 */       //   0	7	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$QueueObject; } public int x() { return this.x; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/RebuildOperation$QueueObject;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #98	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$QueueObject; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/RebuildOperation$QueueObject;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #98	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$QueueObject;
/*  98 */       //   0	8	1	o	Ljava/lang/Object; } public int y() { return this.y; } public int z() { return this.z; } public float priority() { return this.priority; }
/*     */      }
/*     */   public static final class RebuildParameters extends Record { private final float startDelay; private final float maxDelay; private final float airDelay; private final float sameBlockDelay; private final float differentBlockDelay; private final float randomExtraDelay; private final float horizontalDelayMultiplier; private final float verticalDelayMultiplier;
/* 101 */     public RebuildParameters(float startDelay, float maxDelay, float airDelay, float sameBlockDelay, float differentBlockDelay, float randomExtraDelay, float horizontalDelayMultiplier, float verticalDelayMultiplier) { this.startDelay = startDelay; this.maxDelay = maxDelay; this.airDelay = airDelay; this.sameBlockDelay = sameBlockDelay; this.differentBlockDelay = differentBlockDelay; this.randomExtraDelay = randomExtraDelay; this.horizontalDelayMultiplier = horizontalDelayMultiplier; this.verticalDelayMultiplier = verticalDelayMultiplier; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #101	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #101	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #101	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/operations/RebuildOperation$RebuildParameters;
/* 101 */       //   0	8	1	o	Ljava/lang/Object; } public float startDelay() { return this.startDelay; } public float maxDelay() { return this.maxDelay; } public float airDelay() { return this.airDelay; } public float sameBlockDelay() { return this.sameBlockDelay; } public float differentBlockDelay() { return this.differentBlockDelay; } public float randomExtraDelay() { return this.randomExtraDelay; } public float horizontalDelayMultiplier() { return this.horizontalDelayMultiplier; } public float verticalDelayMultiplier() { return this.verticalDelayMultiplier; }
/*     */      }
/*     */ 
/*     */   
/* 105 */   private static final Position2FloatMap priorityMap = new Position2FloatMap(Float.MAX_VALUE);
/* 106 */   private static final PositionSet processed = new PositionSet(); private static final ObjectHeapPriorityQueue<QueueObject> queue; static {
/* 107 */     queue = new ObjectHeapPriorityQueue(Comparator.comparingDouble(k -> k.priority));
/* 108 */   } private static ChunkedBlockRegion rebuildRegion = null;
/* 109 */   private static double currentPriority = 0.0D;
/* 110 */   private static RebuildParameters rebuildParameters = null;
/*     */   
/*     */   public static void tick() {
/* 113 */     if (rebuildRegion == null || rebuildParameters == null) {
/*     */       return;
/*     */     }
/*     */     
/* 117 */     if ((class_310.method_1551()).field_1724 == null || (class_310.method_1551()).field_1687 == null) {
/* 118 */       resetRebuildState();
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*     */     while (true) {
/* 125 */       if (queue.isEmpty()) {
/* 126 */         resetRebuildState();
/*     */         
/*     */         return;
/*     */       } 
/* 130 */       QueueObject object = (QueueObject)queue.dequeue();
/* 131 */       if (!processed.contains(object.x, object.y, object.z)) {
/* 132 */         queue.enqueue(object);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 137 */         currentPriority++;
/* 138 */         object = (QueueObject)queue.first();
/* 139 */         if (rebuildParameters.maxDelay >= 0.0F && object.priority > currentPriority + (rebuildParameters.maxDelay * 20.0F)) {
/* 140 */           currentPriority = (object.priority - rebuildParameters.maxDelay * 20.0F);
/*     */         }
/*     */         
/* 143 */         BlockBuffer blockBuffer = null;
/*     */         
/*     */         while (true) {
/* 146 */           if (queue.isEmpty()) {
/* 147 */             resetRebuildState();
/*     */             
/*     */             break;
/*     */           } 
/* 151 */           object = (QueueObject)queue.dequeue();
/* 152 */           if (object.priority > currentPriority) {
/* 153 */             queue.enqueue(object);
/*     */             
/*     */             break;
/*     */           } 
/* 157 */           if (!processed.add(object.x, object.y, object.z)) {
/*     */             continue;
/*     */           }
/*     */           
/* 161 */           class_2680 blockState = rebuildRegion.getBlockStateOrAir(object.x, object.y, object.z);
/*     */           
/* 163 */           for (class_2350 direction : class_2350.values()) {
/* 164 */             int neighborX = object.x + direction.method_10148();
/* 165 */             int neighborY = object.y + direction.method_10164();
/* 166 */             int neighborZ = object.z + direction.method_10165();
/*     */             
/* 168 */             class_2680 neighbor = rebuildRegion.getBlockStateOrNull(neighborX, neighborY, neighborZ);
/*     */             
/* 170 */             if (neighbor != null) {
/*     */               float penalty;
/*     */ 
/*     */ 
/*     */               
/* 175 */               if (neighbor.method_26215()) {
/* 176 */                 penalty = rebuildParameters.airDelay * 20.0F;
/* 177 */               } else if (neighbor.method_26204() == blockState.method_26204()) {
/* 178 */                 penalty = rebuildParameters.sameBlockDelay * 20.0F;
/*     */               } else {
/* 180 */                 penalty = rebuildParameters.differentBlockDelay * 20.0F;
/*     */               } 
/*     */               
/* 183 */               if (rebuildParameters.randomExtraDelay > 0.0F) {
/* 184 */                 penalty += ThreadLocalRandom.current().nextFloat(rebuildParameters.randomExtraDelay * 20.0F);
/*     */               }
/*     */               
/* 187 */               if (direction.method_10164() != 0) {
/* 188 */                 penalty *= rebuildParameters.verticalDelayMultiplier;
/*     */               } else {
/* 190 */                 penalty *= rebuildParameters.horizontalDelayMultiplier;
/*     */               } 
/*     */               
/* 193 */               float priority = object.priority + penalty;
/* 194 */               if (priority < priorityMap.get(neighborX, neighborY, neighborZ)) {
/* 195 */                 priorityMap.put(neighborX, neighborY, neighborZ, priority);
/* 196 */                 queue.enqueue(new QueueObject(neighborX, neighborY, neighborZ, priority));
/*     */               } 
/*     */             } 
/*     */           } 
/* 200 */           if (blockState.method_26204() != class_2246.field_10465) {
/* 201 */             if (blockBuffer == null) {
/* 202 */               blockBuffer = new BlockBuffer();
/*     */             }
/* 204 */             blockBuffer.set(object.x, object.y, object.z, blockState);
/*     */           } 
/*     */         } 
/*     */         
/* 208 */         if (blockBuffer != null)
/* 209 */           Dispatcher.apply((BlockOrBiomeBuffer)blockBuffer, false); 
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\RebuildOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */