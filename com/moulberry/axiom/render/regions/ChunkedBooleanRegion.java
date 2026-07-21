/*      */ package com.moulberry.axiom.render.regions;
/*      */ import com.mojang.blaze3d.systems.RenderSystem;
/*      */ import com.moulberry.axiom.GlobalCleaner;
/*      */ import com.moulberry.axiom.collections.Position2ByteMap;
/*      */ import com.moulberry.axiom.collections.PositionSet;
/*      */ import com.moulberry.axiom.collections.list.IntrusiveLinkedElement;
/*      */ import com.moulberry.axiom.collections.list.IntrusiveLinkedList;
/*      */ import com.moulberry.axiom.core_rendering.AxiomBufferUsage;
/*      */ import com.moulberry.axiom.core_rendering.AxiomDraw;
/*      */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderPipeline;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*      */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*      */ import com.moulberry.axiom.render.MeshDataHelper;
/*      */ import com.moulberry.axiom.render.SortStateWrapper;
/*      */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*      */ import com.moulberry.axiom.utils.ExpandOffsets;
/*      */ import com.moulberry.axiom.utils.FramebufferUtils;
/*      */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*      */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*      */ import com.moulberry.axiomclientapi.regions.BooleanRegion;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*      */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.longs.LongSet;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Comparator;
/*      */ import java.util.List;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_276;
/*      */ import net.minecraft.class_287;
/*      */ import net.minecraft.class_290;
/*      */ import net.minecraft.class_293;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_4076;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.joml.Matrix4d;
/*      */ import org.joml.Matrix4dc;
/*      */ import org.joml.Matrix4f;
/*      */ import org.joml.Matrix4fc;
/*      */ 
/*      */ public class ChunkedBooleanRegion implements BooleanRegion {
/*      */   private static final class ChunkData extends IntrusiveLinkedElement<ChunkData> {
/*   49 */     AxiomDrawBuffer buffer = new AxiomDrawBuffer(AxiomBufferUsage.STATIC_WRITE);
/*   50 */     SortStateWrapper sortState = null;
/*      */     int offsetX;
/*      */     int offsetY;
/*      */     int offsetZ;
/*      */     float distanceSqToCamera;
/*      */     
/*      */     public ChunkData(int offsetX, int offsetY, int offsetZ) {
/*   57 */       this.offsetX = offsetX;
/*   58 */       this.offsetY = offsetY;
/*   59 */       this.offsetZ = offsetZ;
/*      */     }
/*      */   }
/*      */   
/*      */   private boolean closed = false;
/*      */   
/*      */   private GlobalCleaner.LeakChecker leakChecker;
/*      */   private PositionSet positionSet;
/*   67 */   private final class_2338.class_2339 min = new class_2338.class_2339();
/*   68 */   private final class_2338.class_2339 max = new class_2338.class_2339();
/*   69 */   private float scaleX = 1.0F;
/*   70 */   private float scaleY = 1.0F;
/*   71 */   private float scaleZ = 1.0F;
/*      */   
/*   73 */   private final Long2ObjectMap<ChunkData> chunkData = (Long2ObjectMap<ChunkData>)new Long2ObjectOpenHashMap();
/*   74 */   private LongSet dirtyChunks = (LongSet)new LongOpenHashSet(); private boolean clearChunkData = false;
/*      */   private long lastSortMillis;
/*      */   private float lastSortX;
/*      */   private float lastSortY;
/*      */   private float lastSortZ;
/*      */   private int lastSortChunkX;
/*      */   private int lastSortChunkY;
/*      */   private int lastSortChunkZ;
/*   82 */   private final IntrusiveLinkedList<ChunkData> sortedChunkData = new IntrusiveLinkedList();
/*      */   
/*      */   public ChunkedBooleanRegion() {
/*   85 */     this(new PositionSet());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ChunkedBooleanRegion(PositionSet positionSet) {
/*   92 */     this.positionSet = positionSet.copy();
/*   93 */     if (!positionSet.isEmpty()) {
/*   94 */       updateBoundingMinMax(true, true, true, true, true, true);
/*   95 */       this.positionSet.forEachChunk((cx, cy, cz, array) -> {
/*      */             this.dirtyChunks.add(class_2338.method_10064(cx, cy, cz));
/*      */             this.dirtyChunks.add(class_2338.method_10064(cx - 1, cy, cz));
/*      */             this.dirtyChunks.add(class_2338.method_10064(cx + 1, cy, cz));
/*      */             this.dirtyChunks.add(class_2338.method_10064(cx, cy - 1, cz));
/*      */             this.dirtyChunks.add(class_2338.method_10064(cx, cy + 1, cz));
/*      */             this.dirtyChunks.add(class_2338.method_10064(cx, cy, cz - 1));
/*      */             this.dirtyChunks.add(class_2338.method_10064(cx, cy, cz + 1));
/*      */           });
/*      */     } 
/*      */   }
/*      */   
/*  107 */   private static class_276 copiedDepth = null; private static final float EPS = 1.0E-5F; private static final int SHADE_X = 178;
/*      */   public void render(class_4184 camera, class_243 translation, class_4587 matrix, Matrix4f projection, long time, int effects) {
/*      */     class_276 renderTarget;
/*  110 */     uploadDirty(camera, translation);
/*      */     
/*  112 */     if (this.sortedChunkData.isEmpty())
/*      */       return; 
/*  114 */     class_276 mainRenderTarget = class_310.method_1551().method_1522();
/*      */     
/*  116 */     int width = mainRenderTarget.field_1482;
/*  117 */     int height = mainRenderTarget.field_1481;
/*      */     
/*  119 */     class_276 particlesTarget = (class_310.method_1551()).field_1769.method_29362();
/*      */ 
/*      */     
/*  122 */     if (particlesTarget != null) {
/*  123 */       renderTarget = particlesTarget;
/*  124 */       if (copiedDepth != null) {
/*  125 */         copiedDepth.method_1238();
/*  126 */         copiedDepth = null;
/*      */       } 
/*      */     } else {
/*  129 */       copiedDepth = FramebufferUtils.resizeOrCreateFramebuffer(copiedDepth, width, height);
/*  130 */       FramebufferUtils.clear(copiedDepth, 0);
/*  131 */       FramebufferUtils.copyDepth(mainRenderTarget, copiedDepth);
/*  132 */       renderTarget = mainRenderTarget;
/*      */     } 
/*      */     
/*  135 */     List<AxiomDraw> axiomDraws = new ArrayList<>(this.sortedChunkData.size());
/*      */     
/*  137 */     ChunkData firstChunkData = (ChunkData)this.sortedChunkData.first();
/*  138 */     double originX = firstChunkData.offsetX;
/*  139 */     double originY = firstChunkData.offsetY;
/*  140 */     double originZ = firstChunkData.offsetZ;
/*      */ 
/*      */     
/*  143 */     Matrix4d initialTransform = new Matrix4d();
/*  144 */     if (camera != null) initialTransform.translate(-(camera.method_19326()).field_1352, -(camera.method_19326()).field_1351, -(camera.method_19326()).field_1350); 
/*  145 */     initialTransform.translate(translation.field_1352, translation.field_1351, translation.field_1350);
/*  146 */     initialTransform.scale(this.scaleX, this.scaleY, this.scaleZ);
/*  147 */     initialTransform.translate(originX, originY, originZ);
/*      */     
/*  149 */     matrix.method_22903();
/*  150 */     matrix.method_34425(new Matrix4f((Matrix4dc)initialTransform));
/*      */     
/*  152 */     Matrix4f modelViewMatrix = matrix.method_23760().method_23761();
/*  153 */     for (ChunkData data : this.sortedChunkData) {
/*  154 */       Matrix4f matrix4f = new Matrix4f((Matrix4fc)modelViewMatrix);
/*  155 */       matrix4f.translate((float)(data.offsetX - originX), (float)(data.offsetY - originY), (float)(data.offsetZ - originZ));
/*  156 */       axiomDraws.add(new AxiomDraw(data.buffer, matrix4f, null));
/*      */     } 
/*      */     
/*  159 */     EffectRenderer.render((pipeline, target) -> AxiomRenderer.renderPipeline(pipeline, (target != null) ? target : renderTarget, axiomDraws), time, effects);
/*      */ 
/*      */ 
/*      */     
/*  163 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*      */     
/*  165 */     if (copiedDepth != null) {
/*  166 */       FramebufferUtils.copyDepth(copiedDepth, mainRenderTarget);
/*      */     }
/*      */     
/*  169 */     matrix.method_22909();
/*      */   }
/*      */   private static final int SHADE_PLUS_Y = 255; private static final int SHADE_MINUS_Y = 153; private static final int SHADE_Z = 222;
/*      */   private void uploadDirty(class_4184 camera, class_243 translation) {
/*  173 */     RenderSystem.assertOnRenderThread();
/*      */     
/*  175 */     if (this.clearChunkData) {
/*  176 */       this.clearChunkData = false;
/*  177 */       for (ObjectIterator<ChunkData> objectIterator = this.chunkData.values().iterator(); objectIterator.hasNext(); ) { ChunkData chunkDatum = objectIterator.next();
/*  178 */         chunkDatum.buffer.close(); }
/*      */       
/*  180 */       this.chunkData.clear();
/*  181 */       this.sortedChunkData.clear();
/*      */     } 
/*      */     
/*  184 */     LongSet chunksToUpload = this.dirtyChunks;
/*  185 */     this.dirtyChunks = (LongSet)new LongOpenHashSet();
/*      */     
/*  187 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*      */     
/*  189 */     float sortX = (float)(((camera != null) ? (camera.method_19326()).field_1352 : 0.0D) - translation.field_1352) / this.scaleX;
/*  190 */     float sortY = (float)(((camera != null) ? (camera.method_19326()).field_1351 : 0.0D) - translation.field_1351) / this.scaleY;
/*  191 */     float sortZ = (float)(((camera != null) ? (camera.method_19326()).field_1350 : 0.0D) - translation.field_1350) / this.scaleZ;
/*      */     
/*  193 */     boolean addedNewChunk = false;
/*      */     
/*  195 */     for (LongIterator<Long> longIterator = chunksToUpload.iterator(); longIterator.hasNext(); ) { long pos = ((Long)longIterator.next()).longValue();
/*  196 */       int i = class_2338.method_10061(pos);
/*  197 */       int j = class_2338.method_10071(pos);
/*  198 */       int k = class_2338.method_10083(pos);
/*      */       
/*  200 */       class_287 bufferBuilder = null;
/*      */       
/*  202 */       short[] chunk = this.positionSet.getChunk(pos);
/*      */       
/*  204 */       if (chunk != null) {
/*  205 */         short[] up = this.positionSet.getChunk(class_2338.method_10064(i, j + 1, k));
/*  206 */         short[] down = this.positionSet.getChunk(class_2338.method_10064(i, j - 1, k));
/*  207 */         short[] north = this.positionSet.getChunk(class_2338.method_10064(i, j, k - 1));
/*  208 */         short[] south = this.positionSet.getChunk(class_2338.method_10064(i, j, k + 1));
/*  209 */         short[] east = this.positionSet.getChunk(class_2338.method_10064(i - 1, j, k));
/*  210 */         short[] west = this.positionSet.getChunk(class_2338.method_10064(i + 1, j, k));
/*      */         
/*  212 */         bufferBuilder = buildChunkVanilla(provider, chunk, up, down, north, south, east, west);
/*      */       } 
/*      */       
/*  215 */       if (bufferBuilder != null && bufferBuilder.field_1554 > 0) {
/*  216 */         ChunkData chunkData1 = (ChunkData)this.chunkData.get(pos);
/*  217 */         if (chunkData1 == null) {
/*  218 */           chunkData1 = new ChunkData(i * 16, j * 16, k * 16);
/*  219 */           this.chunkData.put(pos, chunkData1);
/*      */           
/*  221 */           float dx = (this.lastSortChunkX * 16 - chunkData1.offsetX);
/*  222 */           float dy = (this.lastSortChunkY * 16 - chunkData1.offsetY);
/*  223 */           float dz = (this.lastSortChunkZ * 16 - chunkData1.offsetZ);
/*  224 */           chunkData1.distanceSqToCamera = dx * dx + dy * dy + dz * dz;
/*      */           
/*  226 */           this.sortedChunkData.add(chunkData1);
/*  227 */           addedNewChunk = true;
/*      */         } 
/*      */         
/*  230 */         MeshDataHelper.MeshDataAndSortState meshDataAndSortState = MeshDataHelper.buildAndSort(bufferBuilder, InvertedVertexSorting.byDistance(sortX - chunkData1.offsetX, sortY - chunkData1.offsetY, sortZ - chunkData1.offsetZ));
/*      */ 
/*      */         
/*  233 */         if (meshDataAndSortState != null) {
/*  234 */           chunkData1.buffer.upload(meshDataAndSortState.meshData());
/*  235 */           chunkData1.sortState = meshDataAndSortState.sortStateWrapper();
/*      */         }  continue;
/*      */       } 
/*  238 */       if (bufferBuilder != null) {
/*  239 */         MeshDataHelper.discard(bufferBuilder.method_60794());
/*      */       }
/*      */       
/*  242 */       ChunkData chunkData = (ChunkData)this.chunkData.remove(pos);
/*  243 */       if (chunkData != null) {
/*  244 */         this.sortedChunkData.remove(chunkData);
/*  245 */         chunkData.buffer.close();
/*      */       }  }
/*      */ 
/*      */ 
/*      */     
/*  250 */     long currentTime = System.currentTimeMillis();
/*  251 */     if (currentTime - this.lastSortMillis < 250L) {
/*  252 */       if (addedNewChunk) this.sortedChunkData.sort(Comparator.comparingDouble(c -> c.distanceSqToCamera));
/*      */       
/*      */       return;
/*      */     } 
/*  256 */     double dX = (sortX - this.lastSortX);
/*  257 */     double dY = (sortY - this.lastSortY);
/*  258 */     double dZ = (sortZ - this.lastSortZ);
/*      */     
/*  260 */     if (dX * dX + dY * dY + dZ * dZ < 1.0D) {
/*  261 */       if (addedNewChunk) this.sortedChunkData.sort(Comparator.comparingDouble(c -> c.distanceSqToCamera));
/*      */       
/*      */       return;
/*      */     } 
/*  265 */     this.lastSortX = sortX;
/*  266 */     this.lastSortY = sortY;
/*  267 */     this.lastSortZ = sortZ;
/*  268 */     this.lastSortMillis = currentTime;
/*      */     
/*  270 */     int chunkX = class_4076.method_32204(sortX);
/*  271 */     int chunkY = class_4076.method_32204(sortY);
/*  272 */     int chunkZ = class_4076.method_32204(sortZ);
/*  273 */     boolean resortChunkList = (chunkX != this.lastSortChunkX || chunkY != this.lastSortChunkY || chunkZ != this.lastSortChunkZ);
/*      */     
/*  275 */     for (ChunkData chunkData : this.sortedChunkData) {
/*  276 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27382, class_290.field_1576);
/*  277 */       chunkData.sortState = MeshDataHelper.resort(bufferBuilder, chunkData.sortState, chunkData.buffer, InvertedVertexSorting.byDistance(sortX - chunkData.offsetX, sortY - chunkData.offsetY, sortZ - chunkData.offsetZ));
/*      */ 
/*      */ 
/*      */       
/*  281 */       if (resortChunkList) {
/*  282 */         float dx = (chunkX * 16 - chunkData.offsetX);
/*  283 */         float dy = (chunkY * 16 - chunkData.offsetY);
/*  284 */         float dz = (chunkZ * 16 - chunkData.offsetZ);
/*  285 */         chunkData.distanceSqToCamera = dx * dx + dy * dy + dz * dz;
/*      */       } 
/*      */     } 
/*      */     
/*  289 */     if (resortChunkList) {
/*  290 */       this.lastSortChunkX = chunkX;
/*  291 */       this.lastSortChunkY = chunkY;
/*  292 */       this.lastSortChunkZ = chunkZ;
/*  293 */       this.sortedChunkData.sort(Comparator.comparingDouble(c -> c.distanceSqToCamera));
/*  294 */     } else if (addedNewChunk) {
/*  295 */       this.sortedChunkData.sort(Comparator.comparingDouble(c -> c.distanceSqToCamera));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   private static class_287 buildChunkVanilla(VertexConsumerProvider provider, short[] chunk, short[] up, short[] down, short[] north, short[] south, short[] east, short[] west) {
/*  307 */     class_287 bufferBuilder = null;
/*      */     
/*  309 */     int index = 0;
/*  310 */     for (int z = 0; z < 16; z++) {
/*  311 */       for (int y = 0; y < 16; y++) {
/*  312 */         short v = chunk[index++];
/*      */         
/*  314 */         if (v != 0) {
/*  315 */           if (bufferBuilder == null) {
/*  316 */             bufferBuilder = provider.begin(class_293.class_5596.field_27382, class_290.field_1576);
/*      */           }
/*      */           
/*  319 */           for (int x = 0; x < 16; x++) {
/*  320 */             if ((v & 1 << x) != 0) {
/*      */               boolean plusX; boolean minusX; boolean plusY; boolean minusY; boolean plusZ;
/*      */               boolean minusZ;
/*  323 */               if (x == 0) {
/*  324 */                 plusX = ((v & 0x2) == 0);
/*  325 */                 minusX = (east == null || (east[y + z * 16] & 0x8000) == 0);
/*  326 */               } else if (x == 15) {
/*  327 */                 plusX = (west == null || (west[y + z * 16] & 0x1) == 0);
/*  328 */                 minusX = ((v & 0x4000) == 0);
/*      */               } else {
/*  330 */                 plusX = ((v & 1 << x + 1) == 0);
/*  331 */                 minusX = ((v & 1 << x - 1) == 0);
/*      */               } 
/*      */               
/*  334 */               if (plusX) {
/*  335 */                 bufferBuilder.method_22912((x + 1) + 1.0E-5F, y, z).method_1336(178, 178, 178, 255);
/*  336 */                 bufferBuilder.method_22912((x + 1) + 1.0E-5F, (y + 1), z).method_1336(178, 178, 178, 255);
/*  337 */                 bufferBuilder.method_22912((x + 1) + 1.0E-5F, (y + 1), (z + 1)).method_1336(178, 178, 178, 255);
/*  338 */                 bufferBuilder.method_22912((x + 1) + 1.0E-5F, y, (z + 1)).method_1336(178, 178, 178, 255);
/*      */               } 
/*  340 */               if (minusX) {
/*  341 */                 bufferBuilder.method_22912(x - 1.0E-5F, y, (z + 1)).method_1336(178, 178, 178, 255);
/*  342 */                 bufferBuilder.method_22912(x - 1.0E-5F, (y + 1), (z + 1)).method_1336(178, 178, 178, 255);
/*  343 */                 bufferBuilder.method_22912(x - 1.0E-5F, (y + 1), z).method_1336(178, 178, 178, 255);
/*  344 */                 bufferBuilder.method_22912(x - 1.0E-5F, y, z).method_1336(178, 178, 178, 255);
/*      */               } 
/*      */ 
/*      */ 
/*      */               
/*  349 */               if (y == 0) {
/*  350 */                 plusY = ((chunk[1 + z * 16] & 1 << x) == 0);
/*  351 */                 minusY = (down == null || (down[15 + z * 16] & 1 << x) == 0);
/*  352 */               } else if (y == 15) {
/*  353 */                 plusY = (up == null || (up[z * 16] & 1 << x) == 0);
/*  354 */                 minusY = ((chunk[14 + z * 16] & 1 << x) == 0);
/*      */               } else {
/*  356 */                 plusY = ((chunk[y + 1 + z * 16] & 1 << x) == 0);
/*  357 */                 minusY = ((chunk[y - 1 + z * 16] & 1 << x) == 0);
/*      */               } 
/*      */               
/*  360 */               if (plusY) {
/*  361 */                 bufferBuilder.method_22912(x, (y + 1) + 1.0E-5F, (z + 1)).method_1336(255, 255, 255, 255);
/*  362 */                 bufferBuilder.method_22912((x + 1), (y + 1) + 1.0E-5F, (z + 1)).method_1336(255, 255, 255, 255);
/*  363 */                 bufferBuilder.method_22912((x + 1), (y + 1) + 1.0E-5F, z).method_1336(255, 255, 255, 255);
/*  364 */                 bufferBuilder.method_22912(x, (y + 1) + 1.0E-5F, z).method_1336(255, 255, 255, 255);
/*      */               } 
/*  366 */               if (minusY) {
/*  367 */                 bufferBuilder.method_22912(x, y - 1.0E-5F, z).method_1336(153, 153, 153, 255);
/*  368 */                 bufferBuilder.method_22912((x + 1), y - 1.0E-5F, z).method_1336(153, 153, 153, 255);
/*  369 */                 bufferBuilder.method_22912((x + 1), y - 1.0E-5F, (z + 1)).method_1336(153, 153, 153, 255);
/*  370 */                 bufferBuilder.method_22912(x, y - 1.0E-5F, (z + 1)).method_1336(153, 153, 153, 255);
/*      */               } 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  376 */               if (z == 0) {
/*  377 */                 plusZ = ((chunk[y + 16] & 1 << x) == 0);
/*  378 */                 minusZ = (north == null || (north[y + 240] & 1 << x) == 0);
/*  379 */               } else if (z == 15) {
/*  380 */                 plusZ = (south == null || (south[y] & 1 << x) == 0);
/*  381 */                 minusZ = ((chunk[y + 224] & 1 << x) == 0);
/*      */               } else {
/*  383 */                 plusZ = ((chunk[y + (z + 1) * 16] & 1 << x) == 0);
/*  384 */                 minusZ = ((chunk[y + (z - 1) * 16] & 1 << x) == 0);
/*      */               } 
/*  386 */               if (plusZ) {
/*  387 */                 bufferBuilder.method_22912(x, y, (z + 1) + 1.0E-5F).method_1336(222, 222, 222, 255);
/*  388 */                 bufferBuilder.method_22912((x + 1), y, (z + 1) + 1.0E-5F).method_1336(222, 222, 222, 255);
/*  389 */                 bufferBuilder.method_22912((x + 1), (y + 1), (z + 1) + 1.0E-5F).method_1336(222, 222, 222, 255);
/*  390 */                 bufferBuilder.method_22912(x, (y + 1), (z + 1) + 1.0E-5F).method_1336(222, 222, 222, 255);
/*      */               } 
/*  392 */               if (minusZ) {
/*  393 */                 bufferBuilder.method_22912(x, (y + 1), z - 1.0E-5F).method_1336(222, 222, 222, 255);
/*  394 */                 bufferBuilder.method_22912((x + 1), (y + 1), z - 1.0E-5F).method_1336(222, 222, 222, 255);
/*  395 */                 bufferBuilder.method_22912((x + 1), y, z - 1.0E-5F).method_1336(222, 222, 222, 255);
/*  396 */                 bufferBuilder.method_22912(x, y, z - 1.0E-5F).method_1336(222, 222, 222, 255);
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*  403 */     return bufferBuilder;
/*      */   }
/*      */   
/*      */   public class_2338 min() {
/*  407 */     return (class_2338)this.min;
/*      */   }
/*      */   
/*      */   public class_2338 max() {
/*  411 */     return (class_2338)this.max;
/*      */   }
/*      */   
/*      */   public int count() {
/*  415 */     return this.positionSet.count();
/*      */   }
/*      */   
/*      */   public class_2338 getCenter() {
/*  419 */     return new class_2338((this.min
/*  420 */         .method_10263() + this.max.method_10263()) / 2, this.min
/*  421 */         .method_10264(), (this.min
/*  422 */         .method_10260() + this.max.method_10260()) / 2);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setScale(float scaleX, float scaleY, float scaleZ) {
/*  427 */     this.scaleX = scaleX;
/*  428 */     this.scaleY = scaleY;
/*  429 */     this.scaleZ = scaleZ;
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public PositionSet unsafeGetPositionSet() {
/*  434 */     return this.positionSet;
/*      */   }
/*      */   
/*      */   public PositionSet copyPositionSet() {
/*  438 */     return this.positionSet.copy();
/*      */   }
/*      */   
/*      */   public void forEach(TriIntConsumer consumer) {
/*  442 */     this.positionSet.forEach(consumer);
/*      */   }
/*      */   
/*      */   public void forEachChunk(PositionSet.ChunkConsumer consumer) {
/*  446 */     this.positionSet.forEachChunk(consumer);
/*      */   }
/*      */   
/*      */   public void close() {
/*  450 */     if (this.closed) throw new FaultyImplementationError(); 
/*  451 */     this.closed = true;
/*  452 */     this.positionSet.clear();
/*  453 */     this.dirtyChunks.clear();
/*      */     
/*  455 */     for (ObjectIterator<ChunkData> objectIterator = this.chunkData.values().iterator(); objectIterator.hasNext(); ) { ChunkData chunkDatum = objectIterator.next();
/*  456 */       chunkDatum.buffer.close(); }
/*      */     
/*  458 */     this.chunkData.clear();
/*  459 */     this.sortedChunkData.clear();
/*  460 */     if (this.leakChecker != null) this.leakChecker.disarm(); 
/*      */   }
/*      */   
/*      */   public void clear() {
/*  464 */     this.positionSet.clear();
/*  465 */     this.clearChunkData = true;
/*  466 */     this.dirtyChunks.clear();
/*      */     
/*  468 */     this.min.method_10103(0, 0, 0);
/*  469 */     this.max.method_10103(0, 0, 0);
/*      */   }
/*      */   
/*      */   public boolean contains(int x, int y, int z) {
/*  473 */     if (x < this.min.method_10263() || x > this.max.method_10263() || y < this.min
/*  474 */       .method_10264() || y > this.max.method_10264() || z < this.min
/*  475 */       .method_10260() || z > this.max.method_10260()) {
/*  476 */       return false;
/*      */     }
/*      */     
/*  479 */     return this.positionSet.contains(x, y, z);
/*      */   }
/*      */   
/*      */   public boolean subtractAABB(class_2338 min, class_2338 max) {
/*  483 */     if (this.positionSet.count() <= 0) {
/*  484 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  490 */     min = new class_2338(Math.max(min.method_10263(), this.min.method_10263()), Math.max(min.method_10264(), this.min.method_10264()), Math.max(min.method_10260(), this.min.method_10260()));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  495 */     max = new class_2338(Math.min(max.method_10263(), this.max.method_10263()), Math.min(max.method_10264(), this.max.method_10264()), Math.min(max.method_10260(), this.max.method_10260()));
/*      */ 
/*      */     
/*  498 */     if (min.method_10263() > max.method_10263() || min
/*  499 */       .method_10264() > max.method_10264() || min
/*  500 */       .method_10260() > max.method_10260()) {
/*  501 */       return false;
/*      */     }
/*      */     
/*  504 */     int oldCount = this.positionSet.count();
/*  505 */     int minRemoveSectionX = min.method_10263() >> 4;
/*  506 */     int minRemoveSectionY = min.method_10264() >> 4;
/*  507 */     int minRemoveSectionZ = min.method_10260() >> 4;
/*  508 */     int maxRemoveSectionX = max.method_10263() >> 4;
/*  509 */     int maxRemoveSectionY = max.method_10264() >> 4;
/*  510 */     int maxRemoveSectionZ = max.method_10260() >> 4;
/*      */ 
/*      */ 
/*      */     
/*  514 */     for (int sx = minRemoveSectionX; sx <= maxRemoveSectionX; sx++) {
/*  515 */       for (int sy = minRemoveSectionY; sy <= maxRemoveSectionY; sy++) {
/*  516 */         for (int sz = minRemoveSectionZ; sz <= maxRemoveSectionZ; sz++) {
/*  517 */           long pos = class_2338.method_10064(sx, sy, sz);
/*      */           
/*  519 */           int lx = Math.max(0, min.method_10263() - sx * 16);
/*  520 */           int ux = Math.min(15, max.method_10263() - sx * 16);
/*  521 */           int ly = Math.max(0, min.method_10264() - sy * 16);
/*  522 */           int uy = Math.min(15, max.method_10264() - sy * 16);
/*  523 */           int lz = Math.max(0, min.method_10260() - sz * 16);
/*  524 */           int uz = Math.min(15, max.method_10260() - sz * 16);
/*      */           
/*  526 */           if (lx == 0 && ux == 15 && ly == 0 && uy == 15 && lz == 0 && uz == 15) {
/*      */ 
/*      */             
/*  529 */             if (this.positionSet.removeChunk(pos) > 0) {
/*  530 */               this.dirtyChunks.add(pos);
/*  531 */               if (sx == maxRemoveSectionX) this.dirtyChunks.add(class_2338.method_10064(sx + 1, sy, sz)); 
/*  532 */               if (sy == maxRemoveSectionY) this.dirtyChunks.add(class_2338.method_10064(sx, sy + 1, sz)); 
/*  533 */               if (sz == maxRemoveSectionZ) this.dirtyChunks.add(class_2338.method_10064(sx, sy, sz + 1)); 
/*  534 */               if (sx == minRemoveSectionX) this.dirtyChunks.add(class_2338.method_10064(sx - 1, sy, sz)); 
/*  535 */               if (sy == minRemoveSectionY) this.dirtyChunks.add(class_2338.method_10064(sx, sy - 1, sz)); 
/*  536 */               if (sz == minRemoveSectionZ) this.dirtyChunks.add(class_2338.method_10064(sx, sy, sz - 1)); 
/*      */             } 
/*      */           } else {
/*  539 */             short[] section = this.positionSet.getChunk(pos);
/*  540 */             if (section != null) {
/*      */ 
/*      */ 
/*      */               
/*  544 */               int mask = (1 << ux - lx + 1) - 1 << lx;
/*      */               
/*  546 */               int removedCount = 0;
/*  547 */               for (int z = lz; z <= uz; z++) {
/*  548 */                 for (int y = ly; y <= uy; y++) {
/*  549 */                   short value = section[y + z * 16];
/*  550 */                   removedCount += Integer.bitCount(value & mask);
/*  551 */                   section[y + z * 16] = (short)(value & (mask ^ 0xFFFFFFFF));
/*      */                 } 
/*      */               } 
/*      */               
/*  555 */               if (removedCount > 0) {
/*  556 */                 this.positionSet.unsafeSetCount(this.positionSet.count() - removedCount);
/*  557 */                 this.dirtyChunks.add(pos);
/*  558 */                 if (ux == 15) this.dirtyChunks.add(class_2338.method_10064(sx + 1, sy, sz)); 
/*  559 */                 if (uy == 15) this.dirtyChunks.add(class_2338.method_10064(sx, sy + 1, sz)); 
/*  560 */                 if (uz == 15) this.dirtyChunks.add(class_2338.method_10064(sx, sy, sz + 1)); 
/*  561 */                 if (lx == 0) this.dirtyChunks.add(class_2338.method_10064(sx - 1, sy, sz)); 
/*  562 */                 if (ly == 0) this.dirtyChunks.add(class_2338.method_10064(sx, sy - 1, sz)); 
/*  563 */                 if (lz == 0) this.dirtyChunks.add(class_2338.method_10064(sx, sy, sz - 1));
/*      */                 
/*  565 */                 boolean empty = true;
/*  566 */                 for (short s : this.positionSet.getChunk(pos)) {
/*  567 */                   if (s != 0) {
/*  568 */                     empty = false;
/*      */                     
/*      */                     break;
/*      */                   } 
/*      */                 } 
/*  573 */                 if (empty) {
/*  574 */                   this.positionSet.removeEmptyChunk(pos);
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*  582 */     if (oldCount == this.positionSet.count()) {
/*  583 */       return false;
/*      */     }
/*      */     
/*  586 */     if (this.positionSet.count() <= 0) {
/*  587 */       clear();
/*  588 */       return true;
/*      */     } 
/*      */     
/*  591 */     boolean removeCoversMinX = (min.method_10263() <= this.min.method_10263());
/*  592 */     boolean removeCoversMinY = (min.method_10264() <= this.min.method_10264());
/*  593 */     boolean removeCoversMinZ = (min.method_10260() <= this.min.method_10260());
/*  594 */     boolean removeCoversMaxX = (max.method_10263() >= this.max.method_10263());
/*  595 */     boolean removeCoversMaxY = (max.method_10264() >= this.max.method_10264());
/*  596 */     boolean removeCoversMaxZ = (max.method_10260() >= this.max.method_10260());
/*      */     
/*  598 */     updateBoundingMinMax(removeCoversMinX, removeCoversMinY, removeCoversMinZ, removeCoversMaxX, removeCoversMaxY, removeCoversMaxZ);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  613 */     return true;
/*      */   }
/*      */   
/*      */   public void updateBoundingMinMax(boolean updateMinX, boolean updateMinY, boolean updateMinZ, boolean updateMaxX, boolean updateMaxY, boolean updateMaxZ) {
/*  617 */     if (!updateMinX && !updateMinY && !updateMinZ && !updateMaxX && !updateMaxY && !updateMaxZ) {
/*      */       return;
/*      */     }
/*      */     
/*  621 */     List<short[]> minXChunks = (List)new ArrayList<>(); int minXChunk = updateMinX ? Integer.MAX_VALUE : Integer.MIN_VALUE;
/*  622 */     List<short[]> minYChunks = (List)new ArrayList<>(); int minYChunk = updateMinY ? Integer.MAX_VALUE : Integer.MIN_VALUE;
/*  623 */     List<short[]> minZChunks = (List)new ArrayList<>(); int minZChunk = updateMinZ ? Integer.MAX_VALUE : Integer.MIN_VALUE;
/*  624 */     List<short[]> maxXChunks = (List)new ArrayList<>(); int maxXChunk = updateMaxX ? Integer.MIN_VALUE : Integer.MAX_VALUE;
/*  625 */     List<short[]> maxYChunks = (List)new ArrayList<>(); int maxYChunk = updateMaxY ? Integer.MIN_VALUE : Integer.MAX_VALUE;
/*  626 */     List<short[]> maxZChunks = (List)new ArrayList<>(); int maxZChunk = updateMaxZ ? Integer.MIN_VALUE : Integer.MAX_VALUE;
/*      */     
/*  628 */     for (ObjectIterator<Long2ObjectMap.Entry<short[]>> objectIterator = this.positionSet.unsafeGetRawMap().long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<short[]> entry = objectIterator.next();
/*  629 */       long key = entry.getLongKey();
/*      */       
/*  631 */       int sx = class_2338.method_10061(key);
/*  632 */       int sy = class_2338.method_10071(key);
/*  633 */       int sz = class_2338.method_10083(key);
/*      */       
/*  635 */       if (sx < minXChunk) {
/*  636 */         minXChunks.clear();
/*  637 */         minXChunks.add((short[])entry.getValue());
/*  638 */         minXChunk = sx;
/*  639 */       } else if (sx == minXChunk) {
/*  640 */         minXChunks.add((short[])entry.getValue());
/*      */       } 
/*  642 */       if (sy < minYChunk) {
/*  643 */         minYChunks.clear();
/*  644 */         minYChunks.add((short[])entry.getValue());
/*  645 */         minYChunk = sy;
/*  646 */       } else if (sy == minYChunk) {
/*  647 */         minYChunks.add((short[])entry.getValue());
/*      */       } 
/*  649 */       if (sz < minZChunk) {
/*  650 */         minZChunks.clear();
/*  651 */         minZChunks.add((short[])entry.getValue());
/*  652 */         minZChunk = sz;
/*  653 */       } else if (sz == minZChunk) {
/*  654 */         minZChunks.add((short[])entry.getValue());
/*      */       } 
/*  656 */       if (sx > maxXChunk) {
/*  657 */         maxXChunks.clear();
/*  658 */         maxXChunks.add((short[])entry.getValue());
/*  659 */         maxXChunk = sx;
/*  660 */       } else if (sx == maxXChunk) {
/*  661 */         maxXChunks.add((short[])entry.getValue());
/*      */       } 
/*  663 */       if (sy > maxYChunk) {
/*  664 */         maxYChunks.clear();
/*  665 */         maxYChunks.add((short[])entry.getValue());
/*  666 */         maxYChunk = sy;
/*  667 */       } else if (sy == maxYChunk) {
/*  668 */         maxYChunks.add((short[])entry.getValue());
/*      */       } 
/*  670 */       if (sz > maxZChunk) {
/*  671 */         maxZChunks.clear();
/*  672 */         maxZChunks.add((short[])entry.getValue());
/*  673 */         maxZChunk = sz; continue;
/*  674 */       }  if (sz == maxZChunk) {
/*  675 */         maxZChunks.add((short[])entry.getValue());
/*      */       } }
/*      */ 
/*      */ 
/*      */     
/*  680 */     if (updateMinX) {
/*  681 */       int minXSectionRelative = 15;
/*  682 */       for (short[] chunk : minXChunks) {
/*  683 */         for (short value : chunk) {
/*  684 */           minXSectionRelative = Math.min(minXSectionRelative, Integer.numberOfTrailingZeros(value & 0xFFFF));
/*      */         }
/*  686 */         if (minXSectionRelative == 0)
/*      */           break; 
/*      */       } 
/*  689 */       this.min.method_33097(minXChunk * 16 + minXSectionRelative);
/*      */     } 
/*      */ 
/*      */     
/*  693 */     if (updateMinY) {
/*  694 */       int minYSectionRelative = 15;
/*  695 */       for (short[] chunk : minYChunks) {
/*  696 */         for (int y = 0; y < minYSectionRelative; y++) {
/*  697 */           for (int z = 0; z < 16; z++) {
/*  698 */             if (chunk[y + z * 16] != 0) {
/*  699 */               minYSectionRelative = y;
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*  704 */         if (minYSectionRelative == 0)
/*      */           break; 
/*      */       } 
/*  707 */       this.min.method_33098(minYChunk * 16 + minYSectionRelative);
/*      */     } 
/*      */ 
/*      */     
/*  711 */     if (updateMinZ) {
/*  712 */       int minZSectionRelative = 15;
/*  713 */       for (short[] chunk : minZChunks) {
/*  714 */         for (int z = 0; z < minZSectionRelative; z++) {
/*  715 */           for (int y = 0; y < 16; y++) {
/*  716 */             if (chunk[y + z * 16] != 0) {
/*  717 */               minZSectionRelative = z;
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*  722 */         if (minZSectionRelative == 0)
/*      */           break; 
/*      */       } 
/*  725 */       this.min.method_33099(minZChunk * 16 + minZSectionRelative);
/*      */     } 
/*      */ 
/*      */     
/*  729 */     if (updateMaxX) {
/*  730 */       int maxXSectionRelative = 0;
/*  731 */       for (short[] chunk : maxXChunks) {
/*  732 */         for (short value : chunk) {
/*  733 */           maxXSectionRelative = Math.max(maxXSectionRelative, 31 - Integer.numberOfLeadingZeros(value & 0xFFFF));
/*      */         }
/*  735 */         if (maxXSectionRelative == 15)
/*      */           break; 
/*      */       } 
/*  738 */       this.max.method_33097(maxXChunk * 16 + maxXSectionRelative);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  743 */     if (updateMaxY) {
/*  744 */       int maxYSectionRelative = 0;
/*  745 */       for (short[] chunk : maxYChunks) {
/*  746 */         for (int y = 15; y > maxYSectionRelative; y--) {
/*  747 */           for (int z = 0; z < 16; z++) {
/*  748 */             if (chunk[y + z * 16] != 0) {
/*  749 */               maxYSectionRelative = y;
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*  754 */         if (maxYSectionRelative == 15)
/*      */           break; 
/*      */       } 
/*  757 */       this.max.method_33098(maxYChunk * 16 + maxYSectionRelative);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  762 */     if (updateMaxZ) {
/*  763 */       int maxZSectionRelative = 0;
/*  764 */       for (short[] chunk : maxZChunks) {
/*  765 */         for (int z = 15; z > maxZSectionRelative; z--) {
/*  766 */           for (int y = 0; y < 16; y++) {
/*  767 */             if (chunk[y + z * 16] != 0) {
/*  768 */               maxZSectionRelative = z;
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*  773 */         if (maxZSectionRelative == 15)
/*      */           break; 
/*      */       } 
/*  776 */       this.max.method_33099(maxZChunk * 16 + maxZSectionRelative);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean intersectAABB(class_2338 min, class_2338 max) {
/*  783 */     if (this.positionSet.count() <= 0) {
/*  784 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  790 */     min = new class_2338(Math.max(min.method_10263(), this.min.method_10263()), Math.max(min.method_10264(), this.min.method_10264()), Math.max(min.method_10260(), this.min.method_10260()));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  795 */     max = new class_2338(Math.min(max.method_10263(), this.max.method_10263()), Math.min(max.method_10264(), this.max.method_10264()), Math.min(max.method_10260(), this.max.method_10260()));
/*      */ 
/*      */     
/*  798 */     if (min.method_10263() > max.method_10263() || min
/*  799 */       .method_10264() > max.method_10264() || min
/*  800 */       .method_10260() > max.method_10260()) {
/*  801 */       clear();
/*  802 */       return true;
/*      */     } 
/*      */     
/*  805 */     if (min.method_10263() == this.min.method_10263() && min
/*  806 */       .method_10264() == this.min.method_10264() && min
/*  807 */       .method_10260() == this.min.method_10260() && max
/*  808 */       .method_10263() == this.max.method_10263() && max
/*  809 */       .method_10264() == this.max.method_10264() && max
/*  810 */       .method_10260() == this.max.method_10260()) {
/*  811 */       return false;
/*      */     }
/*      */     
/*  814 */     int minSectionX = min.method_10263() >> 4;
/*  815 */     int minSectionY = min.method_10264() >> 4;
/*  816 */     int minSectionZ = min.method_10260() >> 4;
/*  817 */     int maxSectionX = max.method_10263() >> 4;
/*  818 */     int maxSectionY = max.method_10264() >> 4;
/*  819 */     int maxSectionZ = max.method_10260() >> 4;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  826 */     this.dirtyChunks.clear();
/*  827 */     this.clearChunkData = true;
/*      */     
/*  829 */     int oldCount = this.positionSet.count();
/*  830 */     int newCount = 0;
/*      */     
/*  832 */     PositionSet oldPositionSet = this.positionSet;
/*  833 */     this.positionSet = new PositionSet();
/*  834 */     Long2ObjectMap<short[]> newPositionSetMap = this.positionSet.unsafeGetRawMap();
/*  835 */     for (int sx = minSectionX; sx <= maxSectionX; sx++) {
/*  836 */       for (int sy = minSectionY; sy <= maxSectionY; sy++) {
/*  837 */         for (int sz = minSectionZ; sz <= maxSectionZ; sz++) {
/*  838 */           long pos = class_2338.method_10064(sx, sy, sz);
/*  839 */           short[] chunk = oldPositionSet.getChunk(pos);
/*      */           
/*  841 */           if (chunk != null) {
/*  842 */             int lx = Math.max(0, min.method_10263() - sx * 16);
/*  843 */             int ux = Math.min(15, max.method_10263() - sx * 16);
/*  844 */             int ly = Math.max(0, min.method_10264() - sy * 16);
/*  845 */             int uy = Math.min(15, max.method_10264() - sy * 16);
/*  846 */             int lz = Math.max(0, min.method_10260() - sz * 16);
/*  847 */             int uz = Math.min(15, max.method_10260() - sz * 16);
/*      */             
/*  849 */             if (lx == 0 && ux == 15 && ly == 0 && uy == 15 && lz == 0 && uz == 15) {
/*      */ 
/*      */               
/*  852 */               for (short s : chunk) {
/*  853 */                 newCount += Integer.bitCount(s & 0xFFFF);
/*      */               }
/*      */             }
/*      */             else {
/*      */               
/*  858 */               int mask = (1 << ux - lx + 1) - 1 << lx;
/*      */               
/*  860 */               for (int z = 0; z < 16; z++) {
/*  861 */                 int i; for (i = 0; i < ly; i++) {
/*  862 */                   chunk[i + z * 16] = 0;
/*      */                 }
/*  864 */                 for (i = uy + 1; i < 16; i++) {
/*  865 */                   chunk[i + z * 16] = 0;
/*      */                 }
/*      */               } 
/*      */               
/*  869 */               boolean empty = true;
/*  870 */               for (int y = ly; y <= uy; y++) {
/*  871 */                 int i; for (i = 0; i < lz; i++) {
/*  872 */                   chunk[y + i * 16] = 0;
/*      */                 }
/*  874 */                 for (i = uz + 1; i < 16; i++) {
/*  875 */                   chunk[y + i * 16] = 0;
/*      */                 }
/*  877 */                 for (i = lz; i <= uz; i++) {
/*  878 */                   int masked = chunk[y + i * 16] & mask;
/*  879 */                   if (masked != 0) {
/*  880 */                     empty = false;
/*  881 */                     newCount += Integer.bitCount(masked);
/*      */                   } 
/*  883 */                   chunk[y + i * 16] = (short)masked;
/*      */                 } 
/*      */               } 
/*      */               
/*  887 */               if (empty)
/*      */                 continue; 
/*      */             } 
/*  890 */             newPositionSetMap.put(pos, chunk);
/*  891 */             this.dirtyChunks.add(pos);
/*      */           } 
/*      */           continue;
/*      */         } 
/*      */       } 
/*      */     } 
/*  897 */     boolean removeCoversMinX = (min.method_10263() <= this.min.method_10263());
/*  898 */     boolean removeCoversMinY = (min.method_10264() <= this.min.method_10264());
/*  899 */     boolean removeCoversMinZ = (min.method_10260() <= this.min.method_10260());
/*  900 */     boolean removeCoversMaxX = (max.method_10263() >= this.max.method_10263());
/*  901 */     boolean removeCoversMaxY = (max.method_10264() >= this.max.method_10264());
/*  902 */     boolean removeCoversMaxZ = (max.method_10260() >= this.max.method_10260());
/*      */ 
/*      */     
/*  905 */     boolean updateMinX = (!removeCoversMinX || !removeCoversMinY || !removeCoversMaxY || !removeCoversMinZ || !removeCoversMaxZ);
/*  906 */     boolean updateMinY = (!removeCoversMinX || !removeCoversMaxX || !removeCoversMinY || !removeCoversMinZ || !removeCoversMaxZ);
/*  907 */     boolean updateMinZ = (!removeCoversMinX || !removeCoversMaxX || !removeCoversMinY || !removeCoversMaxY || !removeCoversMinZ);
/*  908 */     boolean updateMaxX = (!removeCoversMaxX || !removeCoversMinY || !removeCoversMaxY || !removeCoversMinZ || !removeCoversMaxZ);
/*  909 */     boolean updateMaxY = (!removeCoversMinX || !removeCoversMaxX || !removeCoversMaxY || !removeCoversMinZ || !removeCoversMaxZ);
/*  910 */     boolean updateMaxZ = (!removeCoversMinX || !removeCoversMaxX || !removeCoversMinY || !removeCoversMaxY || !removeCoversMaxZ);
/*      */     
/*  912 */     updateBoundingMinMax(updateMinX, updateMinY, updateMinZ, updateMaxX, updateMaxY, updateMaxZ);
/*      */     
/*  914 */     if (oldCount <= newCount) throw new FaultyImplementationError("Count should have decreased. Was " + oldCount + ", now " + newCount); 
/*  915 */     this.positionSet.unsafeSetCount(newCount);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  929 */     return true;
/*      */   }
/*      */   
/*      */   private void validateNoEmpty() {
/*  933 */     for (ObjectIterator<short[]> objectIterator = this.positionSet.unsafeGetRawMap().values().iterator(); objectIterator.hasNext(); ) { short[] chunk = objectIterator.next();
/*  934 */       boolean empty = true;
/*  935 */       for (short value : chunk) {
/*  936 */         if (value != 0) {
/*  937 */           empty = false;
/*      */           break;
/*      */         } 
/*      */       } 
/*  941 */       if (empty) {
/*  942 */         throw new FaultyImplementationError("Empty chunk");
/*      */       } }
/*      */   
/*      */   }
/*      */   
/*      */   private void validateMinMax() {
/*  948 */     this.positionSet.forEach((x, y, z) -> {
/*      */           if (x < this.min.method_10263())
/*      */             throw new FaultyImplementationError("MinX: " + this.min.method_10263() + ", contained x: " + x); 
/*      */           if (y < this.min.method_10264())
/*      */             throw new FaultyImplementationError("MinY: " + this.min.method_10264() + ", contained y: " + y); 
/*      */           if (z < this.min.method_10260())
/*      */             throw new FaultyImplementationError("MinZ: " + this.min.method_10260() + ", contained z: " + z); 
/*      */           if (x > this.max.method_10263())
/*      */             throw new FaultyImplementationError("MaxX: " + this.max.method_10263() + ", contained x: " + x); 
/*      */           if (y > this.max.method_10264())
/*      */             throw new FaultyImplementationError("MaxY: " + this.max.method_10264() + ", contained y: " + y); 
/*      */           if (z > this.max.method_10260())
/*      */             throw new FaultyImplementationError("MaxZ: " + this.max.method_10260() + ", contained z: " + z); 
/*  961 */         }); } public void expand(BallShape ballShape, int amount) { if (amount <= 0)
/*  962 */       return;  if (this.positionSet.isEmpty()) {
/*      */       return;
/*      */     }
/*  965 */     this.min.method_33097(this.min.method_10263() - amount);
/*  966 */     this.min.method_33098(this.min.method_10264() - amount);
/*  967 */     this.min.method_33099(this.min.method_10260() - amount);
/*  968 */     this.max.method_33097(this.max.method_10263() + amount);
/*  969 */     this.max.method_33098(this.max.method_10264() + amount);
/*  970 */     this.max.method_33099(this.max.method_10260() + amount);
/*      */     
/*  972 */     int[][] allOffsets = ExpandOffsets.create(ballShape, amount);
/*      */     
/*  974 */     PositionSet copied = this.positionSet.copy();
/*  975 */     copied.forEach((x, y, z) -> {
/*      */           int offsetIndex = 63;
/*      */           if (copied.contains(x - 1, y, z)) {
/*      */             offsetIndex--;
/*      */           }
/*      */           if (copied.contains(x, y - 1, z)) {
/*      */             offsetIndex -= 2;
/*      */           }
/*      */           if (copied.contains(x, y, z - 1))
/*      */             offsetIndex -= 4; 
/*      */           if (copied.contains(x + 1, y, z))
/*      */             offsetIndex -= 8; 
/*      */           if (copied.contains(x, y + 1, z))
/*      */             offsetIndex -= 16; 
/*      */           if (copied.contains(x, y, z + 1))
/*      */             offsetIndex -= 32; 
/*      */           int[] offsets = allOffsets[offsetIndex];
/*      */           for (int i = 0; i < offsets.length; i += 3)
/*      */             addSkipMinMax(x + offsets[i], y + offsets[i + 1], z + offsets[i + 2]); 
/*      */         }); }
/*      */ 
/*      */   
/*      */   public void shrink(BallShape ballShape, int amount) {
/*  998 */     if (amount <= 0)
/*  999 */       return;  if (this.positionSet.isEmpty())
/*      */       return; 
/* 1001 */     int radiusSquared = amount * amount;
/* 1002 */     class_2338[][] offsets = new class_2338[64][];
/* 1003 */     for (int index = 0; index < 64; index++) {
/* 1004 */       int minRadiusX = ((index & 0x1) == 0) ? 0 : -amount;
/* 1005 */       int minRadiusY = ((index & 0x2) == 0) ? 0 : -amount;
/* 1006 */       int minRadiusZ = ((index & 0x4) == 0) ? 0 : -amount;
/* 1007 */       int maxRadiusX = ((index & 0x8) == 0) ? 0 : amount;
/* 1008 */       int maxRadiusY = ((index & 0x10) == 0) ? 0 : amount;
/* 1009 */       int maxRadiusZ = ((index & 0x20) == 0) ? 0 : amount;
/*      */       
/* 1011 */       List<class_2338> off = new ArrayList<>();
/*      */       
/* 1013 */       for (int xo = minRadiusX; xo <= maxRadiusX; xo++) {
/* 1014 */         for (int yo = minRadiusY; yo <= maxRadiusY; yo++) {
/* 1015 */           for (int zo = minRadiusZ; zo <= maxRadiusZ; zo++) {
/* 1016 */             if ((xo != 0 || yo != 0 || zo != 0) && 
/* 1017 */               ballShape.distanceSq(xo, yo, zo) <= radiusSquared) {
/* 1018 */               off.add(new class_2338(xo, yo, zo));
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/* 1024 */       offsets[index] = off.<class_2338>toArray(new class_2338[0]);
/*      */     } 
/*      */     
/* 1027 */     Position2ByteMap edges = new Position2ByteMap();
/*      */     
/* 1029 */     this.positionSet.forEach((x, y, z) -> {
/*      */           if (!this.positionSet.contains(x + 1, y, z))
/*      */             edges.add(x + 1, y, z, (byte)1);  if (!this.positionSet.contains(x - 1, y, z))
/*      */             edges.add(x - 1, y, z, (byte)8);  if (!this.positionSet.contains(x, y + 1, z))
/*      */             edges.add(x, y + 1, z, (byte)2);  if (!this.positionSet.contains(x, y - 1, z))
/*      */             edges.add(x, y - 1, z, (byte)16);  if (!this.positionSet.contains(x, y, z + 1))
/*      */             edges.add(x, y, z + 1, (byte)4);  if (!this.positionSet.contains(x, y, z - 1))
/*      */             edges.add(x, y, z - 1, (byte)32); 
/*      */         });
/* 1038 */     PositionSet removedFromChunks = new PositionSet();
/*      */     
/* 1040 */     edges.forEachEntry((x, y, z, v) -> {
/*      */           for (class_2338 offset : offsets[v]) {
/*      */             int bx = x + offset.method_10263();
/*      */             
/*      */             int by = y + offset.method_10264();
/*      */             
/*      */             int bz = z + offset.method_10260();
/*      */             if (this.positionSet.remove(bx, by, bz)) {
/*      */               removedFromChunks.add(bx >> 4, by >> 4, bz >> 4);
/*      */             }
/*      */           } 
/*      */         });
/* 1052 */     if (this.positionSet.isEmpty()) {
/* 1053 */       clear();
/*      */     } else {
/*      */       
/* 1056 */       Long2ObjectMap<short[]> map = this.positionSet.unsafeGetRawMap();
/* 1057 */       removedFromChunks.forEach((sx, sy, sz) -> {
/*      */             long key = class_2338.method_10064(sx, sy, sz);
/*      */             
/*      */             this.dirtyChunks.add(key);
/*      */             
/*      */             short[] array = (short[])map.get(key);
/*      */             
/*      */             for (short s : array) {
/*      */               if (s != 0) {
/*      */                 return;
/*      */               }
/*      */             } 
/*      */             
/*      */             map.remove(key);
/*      */           });
/*      */       
/* 1073 */       updateBoundingMinMax(true, true, true, true, true, true);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addAll(PositionSet set) {
/* 1086 */     set.forEach(this::add);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void addSkipMinMax(int x, int y, int z) {
/* 1092 */     if (this.positionSet.add(x, y, z)) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1103 */       int chunkX = x >> 4;
/* 1104 */       int chunkY = y >> 4;
/* 1105 */       int chunkZ = z >> 4;
/* 1106 */       boolean onNegXBorder = ((x & 0xF) == 0);
/* 1107 */       boolean onNegYBorder = ((y & 0xF) == 0);
/* 1108 */       boolean onNegZBorder = ((z & 0xF) == 0);
/*      */       
/* 1110 */       if (onNegXBorder) {
/* 1111 */         this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY, chunkZ));
/* 1112 */         if (onNegYBorder) {
/* 1113 */           this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY - 1, chunkZ));
/*      */         }
/* 1115 */         if (onNegZBorder) {
/* 1116 */           this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY, chunkZ - 1));
/*      */         }
/* 1118 */       } else if ((x & 0xF) == 15) {
/* 1119 */         this.dirtyChunks.add(class_2338.method_10064(chunkX + 1, chunkY, chunkZ));
/*      */       } 
/*      */       
/* 1122 */       if (onNegYBorder) {
/* 1123 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY - 1, chunkZ));
/* 1124 */         if (onNegZBorder) {
/* 1125 */           this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY - 1, chunkZ - 1));
/*      */         }
/* 1127 */       } else if ((y & 0xF) == 15) {
/* 1128 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY + 1, chunkZ));
/*      */       } 
/*      */       
/* 1131 */       if (onNegZBorder) {
/* 1132 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ - 1));
/* 1133 */       } else if ((z & 0xF) == 15) {
/* 1134 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ + 1));
/*      */       } 
/*      */       
/* 1137 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean add(int x, int y, int z) {
/* 1144 */     if (this.positionSet.add(x, y, z)) {
/* 1145 */       if (this.positionSet.count() == 1) {
/* 1146 */         this.min.method_10103(x, y, z);
/* 1147 */         this.max.method_10103(x, y, z);
/*      */       } else {
/* 1149 */         if (x < this.min.method_10263()) this.min.method_33097(x); 
/* 1150 */         if (y < this.min.method_10264()) this.min.method_33098(y); 
/* 1151 */         if (z < this.min.method_10260()) this.min.method_33099(z); 
/* 1152 */         if (x > this.max.method_10263()) this.max.method_33097(x); 
/* 1153 */         if (y > this.max.method_10264()) this.max.method_33098(y); 
/* 1154 */         if (z > this.max.method_10260()) this.max.method_33099(z);
/*      */       
/*      */       } 
/* 1157 */       int chunkX = x >> 4;
/* 1158 */       int chunkY = y >> 4;
/* 1159 */       int chunkZ = z >> 4;
/* 1160 */       boolean onNegXBorder = ((x & 0xF) == 0);
/* 1161 */       boolean onNegYBorder = ((y & 0xF) == 0);
/* 1162 */       boolean onNegZBorder = ((z & 0xF) == 0);
/*      */       
/* 1164 */       if (onNegXBorder) {
/* 1165 */         this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY, chunkZ));
/* 1166 */         if (onNegYBorder) {
/* 1167 */           this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY - 1, chunkZ));
/*      */         }
/* 1169 */         if (onNegZBorder) {
/* 1170 */           this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY, chunkZ - 1));
/*      */         }
/* 1172 */       } else if ((x & 0xF) == 15) {
/* 1173 */         this.dirtyChunks.add(class_2338.method_10064(chunkX + 1, chunkY, chunkZ));
/*      */       } 
/*      */       
/* 1176 */       if (onNegYBorder) {
/* 1177 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY - 1, chunkZ));
/* 1178 */         if (onNegZBorder) {
/* 1179 */           this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY - 1, chunkZ - 1));
/*      */         }
/* 1181 */       } else if ((y & 0xF) == 15) {
/* 1182 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY + 1, chunkZ));
/*      */       } 
/*      */       
/* 1185 */       if (onNegZBorder) {
/* 1186 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ - 1));
/* 1187 */       } else if ((z & 0xF) == 15) {
/* 1188 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ + 1));
/*      */       } 
/*      */       
/* 1191 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ));
/*      */       
/* 1193 */       return true;
/*      */     } 
/* 1195 */     return false;
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\regions\ChunkedBooleanRegion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */