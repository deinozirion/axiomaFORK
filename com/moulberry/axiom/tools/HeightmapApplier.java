/*     */ package com.moulberry.axiom.tools;
/*     */ import com.moulberry.axiom.collections.Position2dToIntMap;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.class_1923;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2791;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class HeightmapApplier {
/*  26 */   public ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*  27 */   public ChunkedBooleanRegion removeRegion = new ChunkedBooleanRegion();
/*     */   
/*  29 */   private final Position2dToIntMap originalHeights = new Position2dToIntMap(-2147483648);
/*  30 */   private final Position2dToIntMap modifiedHeights = new Position2dToIntMap(-2147483648);
/*  31 */   private Position2dToIntMap constrainedHeights = new Position2dToIntMap(-2147483648);
/*  32 */   private final LongSet dirtyChunks = (LongSet)new LongOpenHashSet();
/*     */   
/*     */   private float smoothing;
/*     */   
/*     */   public void reset(float smoothing) {
/*  37 */     this.blockRegion.clear();
/*  38 */     this.removeRegion.clear();
/*     */     
/*  40 */     this.originalHeights.clear();
/*  41 */     this.modifiedHeights.clear();
/*  42 */     this.constrainedHeights.clear();
/*     */     
/*  44 */     this.smoothing = smoothing;
/*     */   }
/*     */   
/*     */   public void setOriginalY(int x, int z, int y) {
/*  48 */     this.originalHeights.put(x, z, y);
/*     */   }
/*     */   
/*     */   public void setModifiedY(int x, int z, int y) {
/*  52 */     this.modifiedHeights.put(x, z, y);
/*  53 */     this.dirtyChunks.add(class_1923.method_8331(x >> 4, z >> 4));
/*     */   }
/*     */   
/*     */   public int getOriginalY(int x, int z) {
/*  57 */     return this.originalHeights.get(x, z);
/*     */   }
/*     */   
/*     */   public int getModifiedY(int x, int z) {
/*  61 */     return this.modifiedHeights.get(x, z);
/*     */   }
/*     */   
/*     */   public int getConstrainedY(int x, int z) {
/*  65 */     return this.constrainedHeights.get(x, z);
/*     */   }
/*     */   
/*     */   public void iterateOriginalY(TriIntConsumer consumer) {
/*  69 */     this.originalHeights.forEachEntry(consumer);
/*     */   }
/*     */   
/*     */   public void update() {
/*  73 */     if (this.dirtyChunks.isEmpty())
/*  74 */       return;  LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/*     */     
/*  76 */     LongIterator longIterator = this.dirtyChunks.longIterator();
/*  77 */     while (longIterator.hasNext()) {
/*  78 */       long pos = longIterator.nextLong();
/*  79 */       int chunkX = class_1923.method_8325(pos);
/*  80 */       int chunkZ = class_1923.method_8332(pos);
/*     */       
/*  82 */       longOpenHashSet.add(class_1923.method_8331(chunkX - 1, chunkZ - 1));
/*  83 */       longOpenHashSet.add(class_1923.method_8331(chunkX, chunkZ - 1));
/*  84 */       longOpenHashSet.add(class_1923.method_8331(chunkX + 1, chunkZ - 1));
/*  85 */       longOpenHashSet.add(class_1923.method_8331(chunkX - 1, chunkZ));
/*  86 */       longOpenHashSet.add(class_1923.method_8331(chunkX, chunkZ));
/*  87 */       longOpenHashSet.add(class_1923.method_8331(chunkX + 1, chunkZ));
/*  88 */       longOpenHashSet.add(class_1923.method_8331(chunkX - 1, chunkZ + 1));
/*  89 */       longOpenHashSet.add(class_1923.method_8331(chunkX, chunkZ + 1));
/*  90 */       longOpenHashSet.add(class_1923.method_8331(chunkX + 1, chunkZ + 1));
/*     */     } 
/*  92 */     this.dirtyChunks.clear();
/*     */     
/*  94 */     if (this.smoothing < 0.01D) {
/*  95 */       updateRegion((LongSet)longOpenHashSet, this.modifiedHeights);
/*     */       
/*     */       return;
/*     */     } 
/*  99 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap1 = new Long2ObjectOpenHashMap();
/* 100 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap();
/*     */     
/* 102 */     Long2ObjectMap<int[]> oldModifiedHeightsMap = this.modifiedHeights.unsafeGetMap();
/* 103 */     Long2ObjectMap<int[]> oldOriginalHeightsMap = this.originalHeights.unsafeGetMap();
/*     */ 
/*     */     
/* 106 */     longIterator = longOpenHashSet.longIterator();
/* 107 */     while (longIterator.hasNext()) {
/* 108 */       long pos = longIterator.nextLong();
/*     */       
/* 110 */       int[] modifiedValues = (int[])oldModifiedHeightsMap.get(pos);
/* 111 */       int[] originalValues = (int[])oldOriginalHeightsMap.get(pos);
/* 112 */       if (modifiedValues != null && originalValues != null) {
/* 113 */         long2ObjectOpenHashMap1.put(pos, Arrays.copyOf(modifiedValues, modifiedValues.length));
/* 114 */         long2ObjectOpenHashMap2.put(pos, Arrays.copyOf(originalValues, originalValues.length));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 119 */     Long2ObjectMap<int[]> oldConstrainedHeightsMap = this.constrainedHeights.unsafeGetMap();
/* 120 */     for (ObjectIterator<Long2ObjectMap.Entry<int[]>> objectIterator = oldConstrainedHeightsMap.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<int[]> entry = objectIterator.next();
/* 121 */       if (!long2ObjectOpenHashMap1.containsKey(entry.getLongKey())) {
/* 122 */         long2ObjectOpenHashMap1.put(entry.getLongKey(), Arrays.copyOf((int[])entry.getValue(), ((int[])entry.getValue()).length));
/*     */       } }
/*     */ 
/*     */     
/* 126 */     Position2dToIntMap newConstrainedHeights = new Position2dToIntMap(-2147483648, (Long2ObjectMap)long2ObjectOpenHashMap1);
/* 127 */     Position2dToIntMap baseHeights = new Position2dToIntMap(-2147483648, (Long2ObjectMap)long2ObjectOpenHashMap2);
/*     */     
/* 129 */     int errorThreshold = 15 - (int)(this.smoothing * 15.0F);
/*     */     
/* 131 */     BooleanWrapper continueConstraining = new BooleanWrapper(true);
/* 132 */     while (continueConstraining.value) {
/* 133 */       continueConstraining.value = false;
/* 134 */       baseHeights.removeIf((x, z, baseHeight) -> {
/*     */             int modifiedHeight = newConstrainedHeights.get(x, z);
/*     */             
/*     */             if (baseHeight == modifiedHeight) {
/*     */               return true;
/*     */             }
/*     */             
/*     */             int constrainedHeight = (baseHeight < modifiedHeight) ? (modifiedHeight - 1) : (modifiedHeight + 1);
/*     */             
/*     */             int height1 = newConstrainedHeights.get(x + 1, z);
/*     */             
/*     */             int height2 = newConstrainedHeights.get(x - 1, z);
/*     */             
/*     */             int height3 = newConstrainedHeights.get(x, z + 1);
/*     */             
/*     */             int height4 = newConstrainedHeights.get(x, z - 1);
/*     */             int origErr1 = height1 - constrainedHeight;
/*     */             int origErr2 = height2 - constrainedHeight;
/*     */             int origErr3 = height3 - constrainedHeight;
/*     */             int origErr4 = height4 - constrainedHeight;
/*     */             int newError = origErr1 * origErr1 + origErr2 * origErr2 + origErr3 * origErr3 + origErr4 * origErr4;
/*     */             int modErr1 = height1 - modifiedHeight;
/*     */             int modErr2 = height2 - modifiedHeight;
/*     */             int modErr3 = height3 - modifiedHeight;
/*     */             int modErr4 = height4 - modifiedHeight;
/*     */             int oldError = modErr1 * modErr1 + modErr2 * modErr2 + modErr3 * modErr3 + modErr4 * modErr4;
/*     */             if (newError + errorThreshold < oldError) {
/*     */               newConstrainedHeights.put(x, z, constrainedHeight);
/*     */               continueConstraining.value = true;
/*     */               return (constrainedHeight == baseHeight);
/*     */             } 
/*     */             return false;
/*     */           });
/*     */     } 
/* 168 */     this.constrainedHeights = newConstrainedHeights;
/* 169 */     updateRegion((LongSet)longOpenHashSet, this.constrainedHeights);
/*     */   }
/*     */   
/*     */   private void updateRegion(LongSet dirtyChunksAndNeighbors, Position2dToIntMap constrained) {
/* 173 */     class_2680 dirt = class_2246.field_10566.method_9564();
/*     */     
/* 175 */     class_638 level = (class_310.method_1551()).field_1687;
/* 176 */     if (level == null)
/*     */       return; 
/* 178 */     MaskElement destMask = MaskManager.getDestMask();
/* 179 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*     */     
/* 181 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 183 */     LongIterator longIterator = dirtyChunksAndNeighbors.longIterator();
/* 184 */     while (longIterator.hasNext()) {
/* 185 */       long pos = longIterator.nextLong();
/* 186 */       int[] heights = this.originalHeights.getChunk(pos);
/* 187 */       if (heights == null)
/*     */         continue; 
/* 189 */       int cx = class_1923.method_8325(pos);
/* 190 */       int cz = class_1923.method_8332(pos);
/* 191 */       int wcx = cx * 16;
/* 192 */       int wcz = cz * 16;
/*     */       
/* 194 */       class_2791 chunk = level.method_8402(cx, cz, class_2806.field_12803, false);
/* 195 */       if (chunk == null)
/*     */         continue; 
/* 197 */       int index = 0;
/* 198 */       for (int zo = 0; zo < 16; zo++) {
/* 199 */         for (int xo = 0; xo < 16; xo++) {
/* 200 */           int originalHeight = heights[index++];
/* 201 */           if (originalHeight != Integer.MIN_VALUE) {
/* 202 */             int x = wcx + xo;
/* 203 */             int z = wcz + zo;
/*     */             
/* 205 */             int modifiedHeight = constrained.get(x, z);
/*     */             
/* 207 */             if (modifiedHeight < originalHeight) {
/* 208 */               int y = originalHeight;
/*     */               
/* 210 */               for (; y > modifiedHeight && 
/* 211 */                 destMask.test(maskContext.reset(), x, y, z); y--) {
/*     */                 
/* 213 */                 this.blockRegion.addBlock(x, y, z, class_2246.field_10124.method_9564());
/* 214 */                 ChunkRenderOverrider.INSTANCE.setBlock(x, y, z, class_2246.field_10124.method_9564());
/* 215 */                 this.removeRegion.add(x, y, z);
/*     */               } 
/*     */               
/* 218 */               for (int i = 0; i < 8; i++) {
/* 219 */                 class_2680 aboveState = chunk.method_8320((class_2338)mutableBlockPos.method_10103(x, originalHeight + i + 1, z));
/* 220 */                 if (aboveState.method_26215() || aboveState.method_51366() || !aboveState.method_26227().method_15769()) {
/*     */                   break;
/*     */                 }
/*     */                 
/* 224 */                 this.blockRegion.addBlock(x, originalHeight + i + 1, z, class_2246.field_10124.method_9564());
/* 225 */                 ChunkRenderOverrider.INSTANCE.setBlock(x, originalHeight + i + 1, z, class_2246.field_10124.method_9564());
/* 226 */                 this.removeRegion.add(x, originalHeight + i + 1, z);
/*     */                 
/* 228 */                 this.blockRegion.addBlock(x, y + 1 + i, z, aboveState);
/*     */               } 
/* 230 */             } else if (modifiedHeight > originalHeight) {
/* 231 */               int y = originalHeight;
/*     */               
/* 233 */               class_2680 blockState = chunk.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/* 234 */               if (blockState.method_26204() == class_2246.field_10219) {
/* 235 */                 for (; y <= modifiedHeight && 
/* 236 */                   destMask.test(maskContext.reset(), x, y, z); y++) {
/* 237 */                   this.blockRegion.addBlock(x, y, z, dirt);
/*     */                 }
/*     */                 
/* 240 */                 if (y > originalHeight) {
/* 241 */                   this.blockRegion.addBlock(x, y - 1, z, class_2246.field_10219.method_9564());
/*     */                 }
/*     */               } else {
/* 244 */                 for (; y <= modifiedHeight && 
/* 245 */                   destMask.test(maskContext.reset(), x, y, z); y++) {
/* 246 */                   this.blockRegion.addBlock(x, y, z, blockState);
/*     */                 }
/*     */               } 
/*     */               
/* 250 */               for (int i = 0; i < 8; i++) {
/* 251 */                 class_2680 aboveState = chunk.method_8320((class_2338)mutableBlockPos.method_10103(x, originalHeight + i + 1, z));
/* 252 */                 if (aboveState.method_26215() || aboveState.method_51366() || !aboveState.method_26227().method_15769()) {
/*     */                   break;
/*     */                 }
/* 255 */                 if (!destMask.test(maskContext.reset(), x, y + i, z))
/* 256 */                   break;  this.blockRegion.addBlock(x, y + i, z, aboveState);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\HeightmapApplier.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */