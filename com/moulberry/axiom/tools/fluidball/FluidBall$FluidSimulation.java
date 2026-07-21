/*     */ package com.moulberry.axiom.tools.fluidball;
/*     */ 
/*     */ import com.moulberry.axiom.collections.Position2ByteMap;
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import net.minecraft.class_2338;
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
/*     */ class FluidSimulation
/*     */ {
/*     */   private float minDelta;
/*     */   private final boolean requireSupportToFlow;
/* 166 */   private long startTime = System.currentTimeMillis();
/*     */   private Position2FloatMap levelMap;
/* 168 */   private PositionSet shouldPropagate = null;
/*     */   private final PositionSet checkedExistingWater;
/*     */   private final PositionSet initialWater;
/*     */   private final Position2ByteMap worldStateMap;
/* 172 */   private int iterations = 0;
/*     */   
/*     */   public FluidSimulation(Position2FloatMap levelMap, PositionSet checkedExistingWater, Position2ByteMap worldStateMap, float minDelta, boolean infiniteSources, boolean requireSupportToFlow) {
/* 175 */     this.levelMap = levelMap;
/* 176 */     this.checkedExistingWater = checkedExistingWater;
/* 177 */     this.initialWater = infiniteSources ? checkedExistingWater.copy() : new PositionSet();
/* 178 */     this.worldStateMap = worldStateMap;
/* 179 */     this.minDelta = minDelta;
/* 180 */     this.requireSupportToFlow = requireSupportToFlow;
/*     */   }
/*     */   
/*     */   private boolean isFinished() {
/* 184 */     return (this.shouldPropagate != null && this.shouldPropagate.isEmpty());
/*     */   }
/*     */   
/*     */   private void runUntil(int maxIterations, long maxTime) {
/* 188 */     long start = System.currentTimeMillis();
/* 189 */     while (!isFinished() && System.currentTimeMillis() - start < maxTime && 
/* 190 */       this.iterations < maxIterations) {
/*     */ 
/*     */       
/* 193 */       this.iterations++;
/*     */       
/* 195 */       Position2FloatMap newLevelMap = new Position2FloatMap();
/* 196 */       Position2ByteMap spreadFromMap = new Position2ByteMap((byte)-1);
/* 197 */       Position2FloatMap oldLevelMap = this.levelMap;
/*     */       
/* 199 */       LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/*     */       
/* 201 */       PositionSet newShouldPropagate = new PositionSet();
/*     */       
/* 203 */       LongArrayList longArrayList = new LongArrayList();
/*     */       
/* 205 */       LongSet propagatedChunks = (this.shouldPropagate == null) ? null : this.shouldPropagate.chunkKeySet();
/*     */       
/* 207 */       for (ObjectIterator<Long2ObjectMap.Entry<float[]>> objectIterator = this.levelMap.unsafeGetRawMap().long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<float[]> entry = objectIterator.next();
/* 208 */         if (propagatedChunks != null && !propagatedChunks.contains(entry.getLongKey())) {
/* 209 */           longArrayList.add(entry.getLongKey());
/*     */           
/*     */           continue;
/*     */         } 
/* 213 */         int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/* 214 */         int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/* 215 */         int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/*     */         
/* 217 */         float[] array = (float[])entry.getValue();
/* 218 */         int index = 0;
/* 219 */         for (int zo = 0; zo < 16; zo++) {
/* 220 */           int z = cz + zo;
/* 221 */           for (int yo = 0; yo < 16; yo++) {
/* 222 */             int y = cy + yo;
/*     */             
/* 224 */             if (this.shouldPropagate != null && !this.shouldPropagate.containsInXRow(cx, y, z)) {
/* 225 */               for (int xo = 0; xo < 16; xo++) {
/* 226 */                 float f = array[index++];
/* 227 */                 if (f > 0.0D) {
/* 228 */                   newLevelMap.add(cx + xo, y, z, f);
/*     */                 }
/*     */               }
/*     */             
/*     */             } else {
/*     */               
/* 234 */               for (int xo = 0; xo < 16; xo++) {
/* 235 */                 float f = array[index++];
/* 236 */                 if (f != 0.0D) {
/*     */ 
/*     */ 
/*     */                   
/* 240 */                   boolean propagatedThis = false;
/*     */                   
/* 242 */                   int x = cx + xo;
/*     */                   
/* 244 */                   if (this.shouldPropagate != null && !this.shouldPropagate.contains(x, y, z)) {
/* 245 */                     newLevelMap.add(x, y, z, f);
/*     */                   
/*     */                   }
/*     */                   else {
/*     */                     
/* 250 */                     byte belowState = this.worldStateMap.getOrCreate(x, y - 1, z);
/* 251 */                     if (belowState >= 0) {
/*     */                       
/* 253 */                       if (belowState >= 1 && this.checkedExistingWater.add(x, y - 1, z)) {
/* 254 */                         longOpenHashSet.add(class_2338.method_10064(x, y - 1, z));
/* 255 */                         newLevelMap.add(x, y - 1, z, belowState);
/*     */                       } 
/*     */ 
/*     */                       
/* 259 */                       float belowLevel = oldLevelMap.get(x, y - 1, z) + belowState;
/* 260 */                       if (belowLevel < 8.0F) {
/* 261 */                         float transferred = Math.min(f, 8.0F - belowLevel);
/* 262 */                         newLevelMap.add(x, y - 1, z, transferred);
/* 263 */                         f -= transferred;
/* 264 */                         propagatedThis = true;
/*     */                       } 
/*     */                     } 
/*     */ 
/*     */                     
/* 269 */                     byte aboveState = this.worldStateMap.getOrCreate(x, y + 1, z);
/* 270 */                     if (aboveState >= 1 && this.checkedExistingWater.add(x, y + 1, z)) {
/* 271 */                       longOpenHashSet.add(class_2338.method_10064(x, y + 1, z));
/* 272 */                       newLevelMap.add(x, y + 1, z, aboveState);
/*     */                     } 
/*     */                     
/* 275 */                     if (Math.round(f) <= 1 || (this.requireSupportToFlow && belowState >= 0 && !this.initialWater.contains(x, y - 1, z))) {
/* 276 */                       newLevelMap.add(x, y, z, this.initialWater.contains(x, y, z) ? 8.0F : f);
/*     */                     } else {
/* 278 */                       float currentLevel = f;
/*     */                       
/* 280 */                       float cappedCurrentLevel = Math.min(f, 8.0F) - this.minDelta;
/* 281 */                       byte statePX = this.worldStateMap.getOrCreate(x + 1, y, z);
/* 282 */                       byte stateNX = this.worldStateMap.getOrCreate(x - 1, y, z);
/* 283 */                       byte statePZ = this.worldStateMap.getOrCreate(x, y, z + 1);
/* 284 */                       byte stateNZ = this.worldStateMap.getOrCreate(x, y, z - 1);
/* 285 */                       float spreadPX = FluidBall.getSpreadAmount(statePX, x + 1, y, z, cappedCurrentLevel, oldLevelMap);
/* 286 */                       float spreadNX = FluidBall.getSpreadAmount(stateNX, x - 1, y, z, cappedCurrentLevel, oldLevelMap);
/* 287 */                       float spreadPZ = FluidBall.getSpreadAmount(statePZ, x, y, z + 1, cappedCurrentLevel, oldLevelMap);
/* 288 */                       float spreadNZ = FluidBall.getSpreadAmount(stateNZ, x, y, z - 1, cappedCurrentLevel, oldLevelMap);
/*     */                       
/* 290 */                       int spreadableNeighbors = 0;
/* 291 */                       if (spreadPX > 0.05D) spreadableNeighbors++; 
/* 292 */                       if (spreadNX > 0.05D) spreadableNeighbors++; 
/* 293 */                       if (spreadPZ > 0.05D) spreadableNeighbors++; 
/* 294 */                       if (spreadNZ > 0.05D) spreadableNeighbors++;
/*     */                       
/* 296 */                       if (spreadableNeighbors > 0) {
/* 297 */                         if (spreadPX > 0.05D) {
/* 298 */                           if (statePX > 0) {
/*     */                             
/* 300 */                             if (this.checkedExistingWater.add(x + 1, y, z)) {
/* 301 */                               longOpenHashSet.add(class_2338.method_10064(x + 1, y, z));
/* 302 */                               newLevelMap.add(x + 1, y, z, statePX);
/*     */                             } 
/*     */                           } else {
/* 305 */                             byte spreadableFrom = FluidBall.getSpreadCount(this.worldStateMap, spreadFromMap, x + 1, y, z, this.minDelta, oldLevelMap);
/* 306 */                             float transferred = spreadPX / (spreadableNeighbors + spreadableFrom);
/* 307 */                             newLevelMap.add(x + 1, y, z, transferred);
/* 308 */                             currentLevel -= transferred;
/*     */                           } 
/*     */                         }
/* 311 */                         if (spreadNX > 0.05D) {
/* 312 */                           if (stateNX > 0) {
/*     */                             
/* 314 */                             if (this.checkedExistingWater.add(x - 1, y, z)) {
/* 315 */                               longOpenHashSet.add(class_2338.method_10064(x - 1, y, z));
/* 316 */                               newLevelMap.add(x - 1, y, z, stateNX);
/*     */                             } 
/*     */                           } else {
/* 319 */                             byte spreadableFrom = FluidBall.getSpreadCount(this.worldStateMap, spreadFromMap, x - 1, y, z, this.minDelta, oldLevelMap);
/* 320 */                             float transferred = spreadNX / (spreadableNeighbors + spreadableFrom);
/* 321 */                             newLevelMap.add(x - 1, y, z, transferred);
/* 322 */                             currentLevel -= transferred;
/*     */                           } 
/*     */                         }
/* 325 */                         if (spreadPZ > 0.05D) {
/* 326 */                           if (statePZ > 0) {
/*     */                             
/* 328 */                             if (this.checkedExistingWater.add(x, y, z + 1)) {
/* 329 */                               longOpenHashSet.add(class_2338.method_10064(x, y, z + 1));
/* 330 */                               newLevelMap.add(x, y, z + 1, statePZ);
/*     */                             } 
/*     */                           } else {
/* 333 */                             byte spreadableFrom = FluidBall.getSpreadCount(this.worldStateMap, spreadFromMap, x, y, z + 1, this.minDelta, oldLevelMap);
/* 334 */                             float transferred = spreadPZ / (spreadableNeighbors + spreadableFrom);
/* 335 */                             newLevelMap.add(x, y, z + 1, transferred);
/* 336 */                             currentLevel -= transferred;
/*     */                           } 
/*     */                         }
/* 339 */                         if (spreadNZ > 0.05D) {
/* 340 */                           if (stateNZ > 0) {
/*     */                             
/* 342 */                             if (this.checkedExistingWater.add(x, y, z - 1)) {
/* 343 */                               longOpenHashSet.add(class_2338.method_10064(x, y, z - 1));
/* 344 */                               newLevelMap.add(x, y, z - 1, stateNZ);
/*     */                             } 
/*     */                           } else {
/* 347 */                             byte spreadableFrom = FluidBall.getSpreadCount(this.worldStateMap, spreadFromMap, x, y, z - 1, this.minDelta, oldLevelMap);
/* 348 */                             float transferred = spreadNZ / (spreadableNeighbors + spreadableFrom);
/* 349 */                             newLevelMap.add(x, y, z - 1, transferred);
/* 350 */                             currentLevel -= transferred;
/*     */                           } 
/*     */                         }
/* 353 */                         propagatedThis = true;
/*     */                       } 
/*     */                       
/* 356 */                       if (currentLevel > 8.0F && aboveState >= 0) {
/* 357 */                         newLevelMap.add(x, y, z, 8.0F);
/* 358 */                         newLevelMap.add(x, y + 1, z, currentLevel - 8.0F);
/* 359 */                         propagatedThis = true;
/*     */                       } else {
/* 361 */                         newLevelMap.add(x, y, z, this.initialWater.contains(x, y, z) ? 8.0F : Math.max(0.01F, currentLevel));
/*     */                       } 
/*     */                     } 
/*     */                     
/* 365 */                     if (propagatedThis)
/* 366 */                     { newShouldPropagate.add(x, y, z);
/* 367 */                       newShouldPropagate.add(x + 1, y, z);
/* 368 */                       newShouldPropagate.add(x - 1, y, z);
/* 369 */                       newShouldPropagate.add(x, y + 1, z);
/* 370 */                       newShouldPropagate.add(x, y - 1, z);
/* 371 */                       newShouldPropagate.add(x, y, z + 1);
/* 372 */                       newShouldPropagate.add(x, y, z - 1); } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }  }
/* 379 */        longOpenHashSet.forEach(value -> {
/*     */             int x = class_2338.method_10061(value);
/*     */             
/*     */             int y = class_2338.method_10071(value);
/*     */             int z = class_2338.method_10083(value);
/*     */             this.worldStateMap.put(x, y, z, (byte)0);
/*     */           });
/* 386 */       LongIterator directCopyIterator = longArrayList.longIterator();
/* 387 */       while (directCopyIterator.hasNext()) {
/* 388 */         long pos = directCopyIterator.nextLong();
/*     */         
/* 390 */         float[] oldChunk = this.levelMap.getChunk(pos);
/* 391 */         float[] newChunk = newLevelMap.getChunk(pos);
/*     */         
/* 393 */         if (newChunk == null) {
/* 394 */           newLevelMap.unsafeGetRawMap().put(pos, oldChunk); continue;
/*     */         } 
/* 396 */         int length = oldChunk.length;
/* 397 */         for (int index = 0; index < length; index++) {
/* 398 */           newChunk[index] = newChunk[index] + oldChunk[index];
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 403 */       this.levelMap = newLevelMap;
/* 404 */       this.shouldPropagate = newShouldPropagate;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\fluidball\FluidBall$FluidSimulation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */