/*     */ package com.moulberry.axiom.tools.fluidball;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.Position2ByteMap;
/*     */ import com.moulberry.axiom.collections.Position2FloatMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2758;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3610;
/*     */ import net.minecraft.class_3611;
/*     */ import net.minecraft.class_3612;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class FluidBall
/*     */   implements Tool {
/*  57 */   private final ChunkedBooleanRegion chunkedBooleanRegion = new ChunkedBooleanRegion();
/*     */   
/*     */   private boolean usingTool = false;
/*  60 */   private AsyncToolPathProvider pathProvider = null;
/*     */ 
/*     */   
/*  63 */   private final BrushWidget brushWidget = new BrushWidget();
/*     */   
/*  65 */   private final int[] quality = new int[] { 10 };
/*  66 */   private final int[] flowLength = new int[] { 8 };
/*     */   private boolean removeFluidsWithoutSource = true;
/*     */   private boolean fillEdges = true;
/*  69 */   private final int[] fluidType = new int[] { 0 };
/*     */   
/*     */   private boolean infiniteSources = true;
/*     */   private boolean requireSupportToFlow = false;
/*  73 */   private FluidSimulation currentJob = null;
/*     */ 
/*     */   
/*     */   public void reset() {
/*  77 */     this.usingTool = false;
/*  78 */     this.currentJob = null;
/*     */     
/*  80 */     if (this.pathProvider != null) {
/*  81 */       this.pathProvider.close();
/*  82 */       this.pathProvider = null;
/*     */     } 
/*     */     
/*  85 */     this.chunkedBooleanRegion.clear();
/*     */   } public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     BrushShape brushShape;
/*     */     MaskElement maskElement;
/*     */     MaskContext maskContext;
/*  90 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  92 */         reset();
/*     */         
/*  94 */         this.usingTool = true;
/*  95 */         brushShape = this.brushWidget.getBrushShape();
/*     */         
/*  97 */         maskElement = MaskManager.getDestMask();
/*  98 */         maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*     */         
/* 100 */         this.pathProvider = new AsyncToolPathProvider((AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */                 maskContext.reset();
/*     */                 class_2680 blockState = maskContext.getBlockState(x, y, z);
/*     */                 if (blockState.method_45474() && maskElement.test(maskContext, x, y, z)) {
/*     */                   this.chunkedBooleanRegion.add(x, y, z);
/*     */                 }
/*     */               }));
/* 107 */         this.pathProvider.includeFluids = true;
/*     */         
/* 109 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/* 112 */         if (this.usingTool) {
/* 113 */           reset();
/* 114 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 118 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 123 */     if (this.currentJob != null) {
/* 124 */       runFluidSimulationJob(250L, false);
/*     */       
/*     */       return;
/*     */     } 
/* 128 */     if (!this.usingTool) {
/* 129 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/* 130 */       if (result == null) {
/* 131 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 135 */       Selection.render(camera, time, matrices, projection, 4);
/* 136 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 1);
/* 137 */     } else if (Tool.cancelUsing()) {
/* 138 */       reset();
/* 139 */     } else if (!Tool.isMouseDown(1)) {
/* 140 */       this.pathProvider.finish();
/*     */       
/* 142 */       FluidSimulation job = createFluidSimulationJob();
/* 143 */       reset();
/* 144 */       this.currentJob = job;
/* 145 */       runFluidSimulationJob(1000L, false);
/*     */     } else {
/* 147 */       Selection.render(camera, time, matrices, projection, 4);
/* 148 */       this.pathProvider.update();
/* 149 */       this.chunkedBooleanRegion.render(camera, class_243.field_1353, matrices, projection, time, 1);
/*     */     } 
/*     */   }
/*     */   
/*     */   private Position2FloatMap createInitialLevelMap() {
/* 154 */     Position2FloatMap levelMap = new Position2FloatMap();
/*     */     
/* 156 */     this.chunkedBooleanRegion.forEach((x, y, z) -> levelMap.put(x, y, z, 8.0F));
/*     */ 
/*     */ 
/*     */     
/* 160 */     return levelMap;
/*     */   }
/*     */   
/*     */   private static class FluidSimulation {
/*     */     private float minDelta;
/*     */     private final boolean requireSupportToFlow;
/* 166 */     private long startTime = System.currentTimeMillis();
/*     */     private Position2FloatMap levelMap;
/* 168 */     private PositionSet shouldPropagate = null;
/*     */     private final PositionSet checkedExistingWater;
/*     */     private final PositionSet initialWater;
/*     */     private final Position2ByteMap worldStateMap;
/* 172 */     private int iterations = 0;
/*     */     
/*     */     public FluidSimulation(Position2FloatMap levelMap, PositionSet checkedExistingWater, Position2ByteMap worldStateMap, float minDelta, boolean infiniteSources, boolean requireSupportToFlow) {
/* 175 */       this.levelMap = levelMap;
/* 176 */       this.checkedExistingWater = checkedExistingWater;
/* 177 */       this.initialWater = infiniteSources ? checkedExistingWater.copy() : new PositionSet();
/* 178 */       this.worldStateMap = worldStateMap;
/* 179 */       this.minDelta = minDelta;
/* 180 */       this.requireSupportToFlow = requireSupportToFlow;
/*     */     }
/*     */     
/*     */     private boolean isFinished() {
/* 184 */       return (this.shouldPropagate != null && this.shouldPropagate.isEmpty());
/*     */     }
/*     */     
/*     */     private void runUntil(int maxIterations, long maxTime) {
/* 188 */       long start = System.currentTimeMillis();
/* 189 */       while (!isFinished() && System.currentTimeMillis() - start < maxTime && 
/* 190 */         this.iterations < maxIterations) {
/*     */ 
/*     */         
/* 193 */         this.iterations++;
/*     */         
/* 195 */         Position2FloatMap newLevelMap = new Position2FloatMap();
/* 196 */         Position2ByteMap spreadFromMap = new Position2ByteMap((byte)-1);
/* 197 */         Position2FloatMap oldLevelMap = this.levelMap;
/*     */         
/* 199 */         LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/*     */         
/* 201 */         PositionSet newShouldPropagate = new PositionSet();
/*     */         
/* 203 */         LongArrayList longArrayList = new LongArrayList();
/*     */         
/* 205 */         LongSet propagatedChunks = (this.shouldPropagate == null) ? null : this.shouldPropagate.chunkKeySet();
/*     */         
/* 207 */         for (ObjectIterator<Long2ObjectMap.Entry<float[]>> objectIterator = this.levelMap.unsafeGetRawMap().long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<float[]> entry = objectIterator.next();
/* 208 */           if (propagatedChunks != null && !propagatedChunks.contains(entry.getLongKey())) {
/* 209 */             longArrayList.add(entry.getLongKey());
/*     */             
/*     */             continue;
/*     */           } 
/* 213 */           int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/* 214 */           int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/* 215 */           int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/*     */           
/* 217 */           float[] array = (float[])entry.getValue();
/* 218 */           int index = 0;
/* 219 */           for (int zo = 0; zo < 16; zo++) {
/* 220 */             int z = cz + zo;
/* 221 */             for (int yo = 0; yo < 16; yo++) {
/* 222 */               int y = cy + yo;
/*     */               
/* 224 */               if (this.shouldPropagate != null && !this.shouldPropagate.containsInXRow(cx, y, z)) {
/* 225 */                 for (int xo = 0; xo < 16; xo++) {
/* 226 */                   float f = array[index++];
/* 227 */                   if (f > 0.0D) {
/* 228 */                     newLevelMap.add(cx + xo, y, z, f);
/*     */                   }
/*     */                 }
/*     */               
/*     */               } else {
/*     */                 
/* 234 */                 for (int xo = 0; xo < 16; xo++) {
/* 235 */                   float f = array[index++];
/* 236 */                   if (f != 0.0D) {
/*     */ 
/*     */ 
/*     */                     
/* 240 */                     boolean propagatedThis = false;
/*     */                     
/* 242 */                     int x = cx + xo;
/*     */                     
/* 244 */                     if (this.shouldPropagate != null && !this.shouldPropagate.contains(x, y, z)) {
/* 245 */                       newLevelMap.add(x, y, z, f);
/*     */                     
/*     */                     }
/*     */                     else {
/*     */                       
/* 250 */                       byte belowState = this.worldStateMap.getOrCreate(x, y - 1, z);
/* 251 */                       if (belowState >= 0) {
/*     */                         
/* 253 */                         if (belowState >= 1 && this.checkedExistingWater.add(x, y - 1, z)) {
/* 254 */                           longOpenHashSet.add(class_2338.method_10064(x, y - 1, z));
/* 255 */                           newLevelMap.add(x, y - 1, z, belowState);
/*     */                         } 
/*     */ 
/*     */                         
/* 259 */                         float belowLevel = oldLevelMap.get(x, y - 1, z) + belowState;
/* 260 */                         if (belowLevel < 8.0F) {
/* 261 */                           float transferred = Math.min(f, 8.0F - belowLevel);
/* 262 */                           newLevelMap.add(x, y - 1, z, transferred);
/* 263 */                           f -= transferred;
/* 264 */                           propagatedThis = true;
/*     */                         } 
/*     */                       } 
/*     */ 
/*     */                       
/* 269 */                       byte aboveState = this.worldStateMap.getOrCreate(x, y + 1, z);
/* 270 */                       if (aboveState >= 1 && this.checkedExistingWater.add(x, y + 1, z)) {
/* 271 */                         longOpenHashSet.add(class_2338.method_10064(x, y + 1, z));
/* 272 */                         newLevelMap.add(x, y + 1, z, aboveState);
/*     */                       } 
/*     */                       
/* 275 */                       if (Math.round(f) <= 1 || (this.requireSupportToFlow && belowState >= 0 && !this.initialWater.contains(x, y - 1, z))) {
/* 276 */                         newLevelMap.add(x, y, z, this.initialWater.contains(x, y, z) ? 8.0F : f);
/*     */                       } else {
/* 278 */                         float currentLevel = f;
/*     */                         
/* 280 */                         float cappedCurrentLevel = Math.min(f, 8.0F) - this.minDelta;
/* 281 */                         byte statePX = this.worldStateMap.getOrCreate(x + 1, y, z);
/* 282 */                         byte stateNX = this.worldStateMap.getOrCreate(x - 1, y, z);
/* 283 */                         byte statePZ = this.worldStateMap.getOrCreate(x, y, z + 1);
/* 284 */                         byte stateNZ = this.worldStateMap.getOrCreate(x, y, z - 1);
/* 285 */                         float spreadPX = FluidBall.getSpreadAmount(statePX, x + 1, y, z, cappedCurrentLevel, oldLevelMap);
/* 286 */                         float spreadNX = FluidBall.getSpreadAmount(stateNX, x - 1, y, z, cappedCurrentLevel, oldLevelMap);
/* 287 */                         float spreadPZ = FluidBall.getSpreadAmount(statePZ, x, y, z + 1, cappedCurrentLevel, oldLevelMap);
/* 288 */                         float spreadNZ = FluidBall.getSpreadAmount(stateNZ, x, y, z - 1, cappedCurrentLevel, oldLevelMap);
/*     */                         
/* 290 */                         int spreadableNeighbors = 0;
/* 291 */                         if (spreadPX > 0.05D) spreadableNeighbors++; 
/* 292 */                         if (spreadNX > 0.05D) spreadableNeighbors++; 
/* 293 */                         if (spreadPZ > 0.05D) spreadableNeighbors++; 
/* 294 */                         if (spreadNZ > 0.05D) spreadableNeighbors++;
/*     */                         
/* 296 */                         if (spreadableNeighbors > 0) {
/* 297 */                           if (spreadPX > 0.05D) {
/* 298 */                             if (statePX > 0) {
/*     */                               
/* 300 */                               if (this.checkedExistingWater.add(x + 1, y, z)) {
/* 301 */                                 longOpenHashSet.add(class_2338.method_10064(x + 1, y, z));
/* 302 */                                 newLevelMap.add(x + 1, y, z, statePX);
/*     */                               } 
/*     */                             } else {
/* 305 */                               byte spreadableFrom = FluidBall.getSpreadCount(this.worldStateMap, spreadFromMap, x + 1, y, z, this.minDelta, oldLevelMap);
/* 306 */                               float transferred = spreadPX / (spreadableNeighbors + spreadableFrom);
/* 307 */                               newLevelMap.add(x + 1, y, z, transferred);
/* 308 */                               currentLevel -= transferred;
/*     */                             } 
/*     */                           }
/* 311 */                           if (spreadNX > 0.05D) {
/* 312 */                             if (stateNX > 0) {
/*     */                               
/* 314 */                               if (this.checkedExistingWater.add(x - 1, y, z)) {
/* 315 */                                 longOpenHashSet.add(class_2338.method_10064(x - 1, y, z));
/* 316 */                                 newLevelMap.add(x - 1, y, z, stateNX);
/*     */                               } 
/*     */                             } else {
/* 319 */                               byte spreadableFrom = FluidBall.getSpreadCount(this.worldStateMap, spreadFromMap, x - 1, y, z, this.minDelta, oldLevelMap);
/* 320 */                               float transferred = spreadNX / (spreadableNeighbors + spreadableFrom);
/* 321 */                               newLevelMap.add(x - 1, y, z, transferred);
/* 322 */                               currentLevel -= transferred;
/*     */                             } 
/*     */                           }
/* 325 */                           if (spreadPZ > 0.05D) {
/* 326 */                             if (statePZ > 0) {
/*     */                               
/* 328 */                               if (this.checkedExistingWater.add(x, y, z + 1)) {
/* 329 */                                 longOpenHashSet.add(class_2338.method_10064(x, y, z + 1));
/* 330 */                                 newLevelMap.add(x, y, z + 1, statePZ);
/*     */                               } 
/*     */                             } else {
/* 333 */                               byte spreadableFrom = FluidBall.getSpreadCount(this.worldStateMap, spreadFromMap, x, y, z + 1, this.minDelta, oldLevelMap);
/* 334 */                               float transferred = spreadPZ / (spreadableNeighbors + spreadableFrom);
/* 335 */                               newLevelMap.add(x, y, z + 1, transferred);
/* 336 */                               currentLevel -= transferred;
/*     */                             } 
/*     */                           }
/* 339 */                           if (spreadNZ > 0.05D) {
/* 340 */                             if (stateNZ > 0) {
/*     */                               
/* 342 */                               if (this.checkedExistingWater.add(x, y, z - 1)) {
/* 343 */                                 longOpenHashSet.add(class_2338.method_10064(x, y, z - 1));
/* 344 */                                 newLevelMap.add(x, y, z - 1, stateNZ);
/*     */                               } 
/*     */                             } else {
/* 347 */                               byte spreadableFrom = FluidBall.getSpreadCount(this.worldStateMap, spreadFromMap, x, y, z - 1, this.minDelta, oldLevelMap);
/* 348 */                               float transferred = spreadNZ / (spreadableNeighbors + spreadableFrom);
/* 349 */                               newLevelMap.add(x, y, z - 1, transferred);
/* 350 */                               currentLevel -= transferred;
/*     */                             } 
/*     */                           }
/* 353 */                           propagatedThis = true;
/*     */                         } 
/*     */                         
/* 356 */                         if (currentLevel > 8.0F && aboveState >= 0) {
/* 357 */                           newLevelMap.add(x, y, z, 8.0F);
/* 358 */                           newLevelMap.add(x, y + 1, z, currentLevel - 8.0F);
/* 359 */                           propagatedThis = true;
/*     */                         } else {
/* 361 */                           newLevelMap.add(x, y, z, this.initialWater.contains(x, y, z) ? 8.0F : Math.max(0.01F, currentLevel));
/*     */                         } 
/*     */                       } 
/*     */                       
/* 365 */                       if (propagatedThis)
/* 366 */                       { newShouldPropagate.add(x, y, z);
/* 367 */                         newShouldPropagate.add(x + 1, y, z);
/* 368 */                         newShouldPropagate.add(x - 1, y, z);
/* 369 */                         newShouldPropagate.add(x, y + 1, z);
/* 370 */                         newShouldPropagate.add(x, y - 1, z);
/* 371 */                         newShouldPropagate.add(x, y, z + 1);
/* 372 */                         newShouldPropagate.add(x, y, z - 1); } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }  }
/* 379 */          longOpenHashSet.forEach(value -> {
/*     */               int x = class_2338.method_10061(value);
/*     */               
/*     */               int y = class_2338.method_10071(value);
/*     */               int z = class_2338.method_10083(value);
/*     */               this.worldStateMap.put(x, y, z, (byte)0);
/*     */             });
/* 386 */         LongIterator directCopyIterator = longArrayList.longIterator();
/* 387 */         while (directCopyIterator.hasNext()) {
/* 388 */           long pos = directCopyIterator.nextLong();
/*     */           
/* 390 */           float[] oldChunk = this.levelMap.getChunk(pos);
/* 391 */           float[] newChunk = newLevelMap.getChunk(pos);
/*     */           
/* 393 */           if (newChunk == null) {
/* 394 */             newLevelMap.unsafeGetRawMap().put(pos, oldChunk); continue;
/*     */           } 
/* 396 */           int length = oldChunk.length;
/* 397 */           for (int index = 0; index < length; index++) {
/* 398 */             newChunk[index] = newChunk[index] + oldChunk[index];
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 403 */         this.levelMap = newLevelMap;
/* 404 */         this.shouldPropagate = newShouldPropagate;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private FluidSimulation createFluidSimulationJob() {
/* 410 */     class_638 level = (class_310.method_1551()).field_1687;
/* 411 */     if (level == null) {
/* 412 */       return null;
/*     */     }
/*     */     
/* 415 */     PositionSet checkedExistingWater = new PositionSet();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 420 */     Position2ByteMap worldStateMap = createWorldStateMap(level, this.fluidType[0]);
/*     */     
/* 422 */     this.chunkedBooleanRegion.forEach((x, y, z) -> {
/*     */           checkedExistingWater.add(x, y, z);
/*     */           
/*     */           worldStateMap.put(x, y, z, (byte)0);
/*     */         });
/* 427 */     float minDelta = 8.0F / Math.max(1, Math.min(32, this.flowLength[0]));
/*     */     
/* 429 */     return new FluidSimulation(createInitialLevelMap(), checkedExistingWater, worldStateMap, minDelta, this.infiniteSources, this.requireSupportToFlow);
/*     */   }
/*     */   
/*     */   private void runFluidSimulationJob(long millis, boolean forceFinish) {
/* 433 */     class_638 level = (class_310.method_1551()).field_1687;
/* 434 */     if (level == null) {
/* 435 */       this.currentJob = null;
/*     */       
/*     */       return;
/*     */     } 
/* 439 */     int maxIterations = this.quality[0] * 1000;
/* 440 */     this.currentJob.runUntil(maxIterations, millis);
/* 441 */     if (this.currentJob.iterations >= maxIterations || this.currentJob.isFinished() || forceFinish) {
/* 442 */       class_2680 fluid; class_2758 property; Position2FloatMap levelMap = this.currentJob.levelMap;
/* 443 */       Position2ByteMap worldStateMap = this.currentJob.worldStateMap;
/* 444 */       PositionSet checkedExistingWater = this.currentJob.checkedExistingWater;
/* 445 */       float minDelta = this.currentJob.minDelta;
/*     */       
/* 447 */       BooleanWrapper booleanWrapper = new BooleanWrapper(true);
/*     */       
/* 449 */       while (booleanWrapper.value) {
/* 450 */         booleanWrapper.value = false;
/* 451 */         Position2FloatMap newLevelMap = new Position2FloatMap();
/* 452 */         Position2FloatMap oldLevelMap = levelMap;
/*     */         
/* 454 */         levelMap.forEachEntry((x, y, z, f) -> {
/*     */               byte belowState = worldStateMap.getOrCreate(x, y - 1, z);
/*     */               
/*     */               if (belowState >= 0) {
/*     */                 float belowLevel;
/*     */                 
/*     */                 if (belowState >= 1 && checkedExistingWater.add(x, y - 1, z)) {
/*     */                   belowLevel = newLevelMap.add(x, y - 1, z, belowState);
/*     */                   
/*     */                   booleanWrapper.value = true;
/*     */                 } else {
/*     */                   belowLevel = oldLevelMap.get(x, y - 1, z);
/*     */                 } 
/*     */                 
/*     */                 if (belowLevel < 8.0F) {
/*     */                   float transferred = Math.min(f, 8.0F - belowLevel);
/*     */                   
/*     */                   newLevelMap.add(x, y - 1, z, transferred);
/*     */                   f -= transferred;
/*     */                   booleanWrapper.value = true;
/*     */                 } 
/*     */               } 
/*     */               if (f > 8.0F) {
/*     */                 newLevelMap.add(x, y, z, 8.0F);
/*     */                 newLevelMap.add(x, y + 1, z, f - 8.0F);
/*     */                 booleanWrapper.value = true;
/*     */               } else {
/*     */                 newLevelMap.add(x, y, z, f);
/*     */               } 
/*     */             });
/* 484 */         levelMap = newLevelMap;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 489 */       if (this.removeFluidsWithoutSource) {
/* 490 */         LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/*     */         
/* 492 */         Position2FloatMap newLevelMap = new Position2FloatMap();
/*     */         
/* 494 */         levelMap.forEachEntry((x, y, z, f) -> {
/*     */               if (Math.round(f) >= 8) {
/*     */                 newLevelMap.put(x, y, z, 8.0F);
/*     */                 
/*     */                 check.add(class_2338.method_10064(x, y, z));
/*     */               } 
/*     */             });
/* 501 */         LongOpenHashSet longOpenHashSet2 = longOpenHashSet1;
/*     */ 
/*     */         
/* 504 */         while (!longOpenHashSet2.isEmpty()) {
/* 505 */           LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/*     */           
/* 507 */           LongIterator longIterator = longOpenHashSet2.longIterator();
/* 508 */           while (longIterator.hasNext()) {
/* 509 */             long pos = longIterator.nextLong();
/* 510 */             int x = class_2338.method_10061(pos);
/* 511 */             int y = class_2338.method_10071(pos);
/* 512 */             int z = class_2338.method_10083(pos);
/*     */             
/* 514 */             float threshold = newLevelMap.get(x, y, z);
/* 515 */             if (Math.round(threshold) <= 0) {
/*     */               continue;
/*     */             }
/*     */             
/* 519 */             float plusX = levelMap.get(x + 1, y, z);
/* 520 */             if (Math.round(plusX) > 0 && newLevelMap.max(x + 1, y, z, Math.min(plusX, threshold - minDelta))) {
/* 521 */               longOpenHashSet.add(class_2338.method_10064(x + 1, y, z));
/*     */             }
/*     */             
/* 524 */             float minusX = levelMap.get(x - 1, y, z);
/* 525 */             if (Math.round(minusX) > 0 && newLevelMap.max(x - 1, y, z, Math.min(minusX, threshold - minDelta))) {
/* 526 */               longOpenHashSet.add(class_2338.method_10064(x - 1, y, z));
/*     */             }
/*     */             
/* 529 */             float plusZ = levelMap.get(x, y, z + 1);
/* 530 */             if (Math.round(plusZ) > 0 && newLevelMap.max(x, y, z + 1, Math.min(plusZ, threshold - minDelta))) {
/* 531 */               longOpenHashSet.add(class_2338.method_10064(x, y, z + 1));
/*     */             }
/*     */             
/* 534 */             float minusZ = levelMap.get(x, y, z - 1);
/* 535 */             if (Math.round(minusZ) > 0 && newLevelMap.max(x, y, z - 1, Math.min(minusZ, threshold - minDelta))) {
/* 536 */               longOpenHashSet.add(class_2338.method_10064(x, y, z - 1));
/*     */             }
/*     */           } 
/*     */           
/* 540 */           longOpenHashSet2 = longOpenHashSet;
/*     */         } 
/*     */         
/* 543 */         levelMap = newLevelMap;
/*     */       } 
/*     */       
/* 546 */       if (this.fillEdges) {
/* 547 */         Position2FloatMap newLevelMap = new Position2FloatMap();
/* 548 */         Position2FloatMap oldLevelMap = levelMap;
/*     */         
/* 550 */         int[] offsets = { 1, 0, -1, 0, 0, 1, 0, -1 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 557 */         class_2338.class_2339 class_2339 = new class_2338.class_2339();
/*     */         
/* 559 */         levelMap.forEachEntry((x, y, z, f) -> {
/*     */               newLevelMap.max(x, y, z, f);
/*     */ 
/*     */               
/*     */               if (Math.round(f) <= 0) {
/*     */                 return;
/*     */               }
/*     */ 
/*     */               
/*     */               class_2680 below = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z));
/*     */ 
/*     */               
/*     */               if (below.method_45474()) {
/*     */                 return;
/*     */               }
/*     */ 
/*     */               
/*     */               for (int offsetIndex = 0; offsetIndex < offsets.length; offsetIndex += 2) {
/*     */                 int offsetX = offsets[offsetIndex];
/*     */ 
/*     */                 
/*     */                 int offsetZ = offsets[offsetIndex + 1];
/*     */ 
/*     */                 
/*     */                 if (oldLevelMap.get(x + offsetX, y, z + offsetZ) <= 0.5F) {
/*     */                   if (level.method_8320((class_2338)mutableBlockPos.method_10103(x + offsetX, y, z + offsetZ)).method_45474()) {
/*     */                     class_2680 down = level.method_8320((class_2338)mutableBlockPos.method_10103(x + offsetX, y - 1, z + offsetZ));
/*     */ 
/*     */                     
/*     */                     if (down.method_45474()) {
/*     */                       if (newLevelMap.get(x + offsetX, y, z + offsetZ) <= 1.0F) {
/*     */                         boolean foundFluid = false;
/*     */                         
/*     */                         int ny = y - 1;
/*     */                         
/*     */                         while (down.method_45474() && down.method_26204() != class_2246.field_10243) {
/*     */                           if (oldLevelMap.get(x + offsetX, ny, z + offsetZ) > 0.5F) {
/*     */                             foundFluid = true;
/*     */                             
/*     */                             break;
/*     */                           } 
/*     */                           
/*     */                           down = level.method_8320((class_2338)mutableBlockPos.method_10103(x + offsetX, --ny, z + offsetZ));
/*     */                         } 
/*     */                         
/*     */                         if (foundFluid) {
/*     */                           newLevelMap.put(x + offsetX, y, z + offsetZ, 1.0F);
/*     */                           
/*     */                           for (int yo = ny; yo < y; yo++) {
/*     */                             newLevelMap.put(x + offsetX, yo, z + offsetZ, 8.0F);
/*     */                           }
/*     */                         } 
/*     */                       } 
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */               } 
/*     */             });
/*     */         
/* 618 */         levelMap = newLevelMap;
/*     */       } 
/*     */       
/* 621 */       ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */       
/* 623 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */ 
/*     */ 
/*     */       
/* 627 */       if (this.fluidType[0] == 1) {
/* 628 */         fluid = class_2246.field_10164.method_9564();
/* 629 */         property = class_2741.field_12538;
/* 630 */       } else if (this.fluidType[0] == 2) {
/* 631 */         fluid = (class_2680)class_2246.field_10477.method_9564().method_11657((class_2769)class_2741.field_12536, Integer.valueOf(8));
/* 632 */         property = class_2741.field_12536;
/*     */       } else {
/* 634 */         fluid = class_2246.field_10382.method_9564();
/* 635 */         property = class_2741.field_12538;
/*     */       } 
/*     */       
/* 638 */       Position2FloatMap finalLevelMap = levelMap;
/*     */       
/* 640 */       checkedExistingWater.forEach((x, y, z) -> {
/*     */             class_2680 existing = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */             
/*     */             if (existing.method_26204() == class_2246.field_10243) {
/*     */               return;
/*     */             }
/*     */             
/*     */             if (finalLevelMap.get(x, y, z) > 0.0F) {
/*     */               return;
/*     */             }
/*     */             
/*     */             if (this.fluidType[0] == 0 && existing.method_28498((class_2769)class_2741.field_12508)) {
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, (class_2680)existing.method_11657((class_2769)class_2741.field_12508, Boolean.valueOf(false)));
/*     */             } else {
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, class_2246.field_10124.method_9564());
/*     */             } 
/*     */           });
/* 657 */       levelMap.forEachEntry((x, y, z, f) -> {
/*     */             class_2680 existing = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */             
/*     */             if (existing.method_26204() == class_2246.field_10243) {
/*     */               return;
/*     */             }
/*     */             
/*     */             int roundedLevel = Math.round(f);
/*     */             
/*     */             if (this.fluidType[0] == 0 && existing.method_26204() != fluid.method_26204()) {
/*     */               if (existing.method_28498((class_2769)class_2741.field_12508)) {
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x, y, z, (class_2680)existing.method_11657((class_2769)class_2741.field_12508, Boolean.valueOf((roundedLevel > 0))));
/*     */                 
/*     */                 return;
/*     */               } 
/*     */               
/*     */               if (roundedLevel > 0) {
/*     */                 class_3610 fluidState = existing.method_26227();
/*     */                 
/*     */                 if (fluidState.method_39360((class_3611)class_3612.field_15910) || fluidState.method_39360((class_3611)class_3612.field_15909)) {
/*     */                   return;
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             if (roundedLevel >= 8) {
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, fluid);
/*     */             } else if (roundedLevel > 0) {
/*     */               class_2680 blockState;
/*     */               if (property == class_2741.field_12538) {
/*     */                 blockState = (class_2680)fluid.method_11657((class_2769)class_2741.field_12538, Integer.valueOf(8 - roundedLevel));
/*     */               } else {
/*     */                 blockState = (class_2680)fluid.method_11657((class_2769)property, Integer.valueOf(roundedLevel));
/*     */               } 
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, blockState);
/*     */             } else {
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, class_2246.field_10124.method_9564());
/*     */             } 
/*     */           });
/* 695 */       String countString = NumberFormat.getInstance().format(chunkedBlockRegion.count());
/* 696 */       String historyDescription = AxiomI18n.get("axiom.history_description.drew", new Object[] { countString });
/* 697 */       RegionHelper.pushBlockRegionChange(chunkedBlockRegion, historyDescription);
/*     */       
/* 699 */       this.currentJob = null;
/* 700 */       reset();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static float getSpreadAmount(byte neighborState, int x, int y, int z, float f, Position2FloatMap oldLevelMap) {
/* 706 */     if (neighborState < 0 || neighborState >= 8) {
/* 707 */       return 0.0F;
/*     */     }
/*     */     
/* 710 */     if (neighborState >= 1 && (f - neighborState) <= 0.0D) {
/* 711 */       return 0.0F;
/*     */     }
/*     */     
/* 714 */     float neighborLevel = oldLevelMap.get(x, y, z);
/* 715 */     return Math.max(0.0F, f - neighborLevel);
/*     */   }
/*     */   
/*     */   private static byte getSpreadCount(Position2ByteMap worldStateMap, Position2ByteMap spreadFromMap, int x, int y, int z, float minDelta, Position2FloatMap oldLevelMap) {
/* 719 */     byte spreadFrom = spreadFromMap.get(x, y, z);
/* 720 */     if (spreadFrom == -1) {
/* 721 */       float centerLevel = oldLevelMap.get(x, y, z);
/* 722 */       byte centerState = worldStateMap.getOrCreate(x, y, z);
/*     */ 
/*     */       
/* 725 */       if (centerState < 0 || centerState >= 8) {
/* 726 */         spreadFromMap.put(x, y, z, (byte)0);
/* 727 */         return 0;
/*     */       } 
/*     */       
/* 730 */       spreadFrom = 4;
/*     */       
/* 732 */       float plusX = oldLevelMap.get(x + 1, y, z);
/* 733 */       if ((plusX - minDelta - centerLevel) < 0.05D) {
/* 734 */         spreadFrom = (byte)(spreadFrom - 1);
/*     */       }
/*     */       
/* 737 */       float minusX = oldLevelMap.get(x - 1, y, z);
/* 738 */       if ((minusX - minDelta - centerLevel) < 0.05D) {
/* 739 */         spreadFrom = (byte)(spreadFrom - 1);
/*     */       }
/*     */       
/* 742 */       float plusZ = oldLevelMap.get(x, y, z + 1);
/* 743 */       if ((plusZ - minDelta - centerLevel) < 0.05D) {
/* 744 */         spreadFrom = (byte)(spreadFrom - 1);
/*     */       }
/*     */       
/* 747 */       float minusZ = oldLevelMap.get(x, y, z - 1);
/* 748 */       if ((minusZ - minDelta - centerLevel) < 0.05D) {
/* 749 */         spreadFrom = (byte)(spreadFrom - 1);
/*     */       }
/*     */       
/* 752 */       spreadFromMap.put(x, y, z, spreadFrom);
/*     */     } 
/* 754 */     return spreadFrom;
/*     */   }
/*     */   @NotNull
/*     */   private static Position2ByteMap createWorldStateMap(class_638 level, int fluidType) {
/* 758 */     class_2338.class_2339 mutableBlockPosForWorldState = new class_2338.class_2339();
/* 759 */     Position2ByteMap worldStateMap = new Position2ByteMap((byte)-1, k -> {
/*     */           byte[] values = new byte[4096];
/*     */           
/*     */           int cx = class_2338.method_10061(k) * 16;
/*     */           
/*     */           int cy = class_2338.method_10071(k) * 16;
/*     */           int cz = class_2338.method_10083(k) * 16;
/*     */           for (int index = 0; index < 4096; index++) {
/*     */             int x = cx + (index & 0xF);
/*     */             int y = cy + (index >> 4 & 0xF);
/*     */             int z = cz + (index >> 8 & 0xF);
/*     */             class_2680 blockState = level.method_8320((class_2338)mutableBlockPosForWorldState.method_10103(x, y, z));
/*     */             class_3610 fluidState = blockState.method_26227();
/*     */             if (fluidType == 1) {
/*     */               if (fluidState.method_39360((class_3611)class_3612.field_15908) || fluidState.method_39360((class_3611)class_3612.field_15907)) {
/*     */                 values[index] = (byte)fluidState.method_15761();
/*     */                 continue;
/*     */               } 
/*     */             } else if (fluidType == 2) {
/*     */               if (blockState.method_26204() == class_2246.field_10491) {
/*     */                 values[index] = 8;
/*     */                 continue;
/*     */               } 
/*     */               if (blockState.method_26204() == class_2246.field_10477) {
/*     */                 values[index] = (byte)((Integer)blockState.method_11654((class_2769)class_2741.field_12536)).intValue();
/*     */                 continue;
/*     */               } 
/*     */             } else {
/*     */               if (fluidState.method_39360((class_3611)class_3612.field_15910) || fluidState.method_39360((class_3611)class_3612.field_15909)) {
/*     */                 values[index] = (byte)fluidState.method_15761();
/*     */                 continue;
/*     */               } 
/*     */               if (blockState.method_28498((class_2769)class_2741.field_12508)) {
/*     */                 if (((Boolean)blockState.method_11654((class_2769)class_2741.field_12508)).booleanValue()) {
/*     */                   values[index] = 8;
/*     */                 } else {
/*     */                   values[index] = 0;
/*     */                 } 
/*     */                 continue;
/*     */               } 
/*     */             } 
/*     */             if (!fluidState.method_15769()) {
/*     */               values[index] = -1;
/*     */             } else if (blockState.method_45474() && blockState.method_26204() != class_2246.field_10243) {
/*     */               values[index] = 0;
/*     */             } else {
/*     */               values[index] = -1;
/*     */             } 
/*     */             continue;
/*     */           } 
/*     */           return values;
/*     */         });
/* 811 */     return worldStateMap;
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 816 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 817 */     this.brushWidget.displayImgui();
/*     */     
/* 819 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.fluid_ball"));
/*     */     
/* 821 */     ImGuiHelper.combo("Fluid Type", this.fluidType, new String[] { "Water", "Lava", "Snow" });
/*     */ 
/*     */ 
/*     */     
/* 825 */     ImGui.sliderInt("Quality", this.quality, 0, 100);
/* 826 */     ImGui.sliderInt("Flow Length", this.flowLength, 2, 16);
/*     */     
/* 828 */     if (ImGui.checkbox("Remove Fluids Without Sources", this.removeFluidsWithoutSource)) {
/* 829 */       this.removeFluidsWithoutSource = !this.removeFluidsWithoutSource;
/*     */     }
/* 831 */     ImGuiHelper.tooltip("Removes extraneous fluids at the end of the operation if it isn't connected to a source block");
/*     */     
/* 833 */     if (ImGui.checkbox("Fill Edges", this.fillEdges)) {
/* 834 */       this.fillEdges = !this.fillEdges;
/*     */     }
/* 836 */     ImGuiHelper.tooltip("Adds fluid around the edge of blocks to make it look like it's flowing over the edge");
/*     */     
/* 838 */     if (ImGui.checkbox("Infinite Sources", this.infiniteSources)) {
/* 839 */       this.infiniteSources = !this.infiniteSources;
/*     */     }
/* 841 */     ImGuiHelper.tooltip("Turns the initial region into infinite sources, making them able to propagate water without being drained");
/*     */     
/* 843 */     if (ImGui.checkbox("Require Support To Flow", this.requireSupportToFlow)) {
/* 844 */       this.requireSupportToFlow = !this.requireSupportToFlow;
/*     */     }
/* 846 */     ImGuiHelper.tooltip("Only propagates water sideways if the block below is solid");
/*     */     
/* 848 */     if (this.currentJob != null) {
/* 849 */       if (!ImGui.isPopupOpen("Fluid Simulation")) {
/* 850 */         ImGui.openPopup("Fluid Simulation");
/*     */       }
/* 852 */       if (ImGuiHelper.beginPopupModal("Fluid Simulation", 64)) {
/* 853 */         int maxIterations = this.quality[0] * 1000;
/* 854 */         int percentage = this.currentJob.iterations * 100 / maxIterations;
/*     */         
/* 856 */         ImGui.text("Progress: " + percentage + "%");
/*     */         
/* 858 */         long currentTime = System.currentTimeMillis();
/* 859 */         if (currentTime < this.currentJob.startTime) {
/* 860 */           this.currentJob.startTime = 0L;
/*     */         }
/* 862 */         if (this.currentJob.startTime > 0L) {
/* 863 */           long duration = (currentTime - this.currentJob.startTime) / 1000L;
/* 864 */           String durationString = String.format("Elapsed Time: %02d:%02d", new Object[] { Long.valueOf(duration / 60L), Long.valueOf(duration % 60L) });
/* 865 */           ImGui.text(durationString);
/*     */         } 
/*     */         
/* 868 */         if (ImGui.button("Cancel")) {
/* 869 */           this.currentJob = null;
/* 870 */           reset();
/*     */         } 
/* 872 */         ImGui.sameLine();
/* 873 */         if (ImGui.button("Finish Early")) {
/* 874 */           runFluidSimulationJob(250L, true);
/* 875 */           reset();
/*     */         } 
/*     */         
/* 878 */         ImGui.endPopup();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 885 */     if (!this.usingTool) return null; 
/* 886 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 891 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 896 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 901 */     return AxiomI18n.get("axiom.tool.fluid_ball");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 906 */     this.brushWidget.writeSettings(tag);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 911 */     this.brushWidget.loadSettings(tag);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 916 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 921 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 926 */     return "fluid_ball";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 931 */     return EnumSet.of(AxiomPermission.TOOL_FLUIDBALL, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\fluidball\FluidBall.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */