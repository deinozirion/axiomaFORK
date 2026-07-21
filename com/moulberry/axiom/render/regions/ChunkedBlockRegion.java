/*      */ package com.moulberry.axiom.render.regions;
/*      */ 
/*      */ import com.mojang.serialization.Codec;
/*      */ import com.mojang.serialization.DynamicOps;
/*      */ import com.moulberry.axiom.VersionUtils;
/*      */ import com.moulberry.axiom.VersionUtilsClient;
/*      */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*      */ import com.moulberry.axiom.collections.PositionConsumer;
/*      */ import com.moulberry.axiom.collections.list.IntrusiveLinkedElement;
/*      */ import com.moulberry.axiom.collections.list.IntrusiveLinkedList;
/*      */ import com.moulberry.axiom.core_rendering.AxiomBufferUsage;
/*      */ import com.moulberry.axiom.core_rendering.AxiomDraw;
/*      */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderPipeline;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*      */ import com.moulberry.axiom.render.BlockTessellator;
/*      */ import com.moulberry.axiom.render.MeshDataHelper;
/*      */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*      */ import com.moulberry.axiom.render.cache.TessellatedBlockCache;
/*      */ import com.moulberry.axiom.utils.AxiomVertexFormats;
/*      */ import com.moulberry.axiom.utils.BlockHelper;
/*      */ import com.moulberry.axiom.utils.RenderHelper;
/*      */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*      */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*      */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.longs.LongSet;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Comparator;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.OptionalLong;
/*      */ import java.util.function.Predicate;
/*      */ import net.minecraft.class_1163;
/*      */ import net.minecraft.class_1266;
/*      */ import net.minecraft.class_1267;
/*      */ import net.minecraft.class_1297;
/*      */ import net.minecraft.class_1657;
/*      */ import net.minecraft.class_1920;
/*      */ import net.minecraft.class_1922;
/*      */ import net.minecraft.class_1933;
/*      */ import net.minecraft.class_1936;
/*      */ import net.minecraft.class_1937;
/*      */ import net.minecraft.class_1944;
/*      */ import net.minecraft.class_1953;
/*      */ import net.minecraft.class_2246;
/*      */ import net.minecraft.class_2248;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2350;
/*      */ import net.minecraft.class_2359;
/*      */ import net.minecraft.class_238;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2470;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2499;
/*      */ import net.minecraft.class_2509;
/*      */ import net.minecraft.class_2520;
/*      */ import net.minecraft.class_2586;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_276;
/*      */ import net.minecraft.class_2841;
/*      */ import net.minecraft.class_287;
/*      */ import net.minecraft.class_2874;
/*      */ import net.minecraft.class_2902;
/*      */ import net.minecraft.class_293;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_3419;
/*      */ import net.minecraft.class_3568;
/*      */ import net.minecraft.class_3610;
/*      */ import net.minecraft.class_3611;
/*      */ import net.minecraft.class_4076;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4543;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_5217;
/*      */ import net.minecraft.class_5455;
/*      */ import net.minecraft.class_5575;
/*      */ import net.minecraft.class_5712;
/*      */ import net.minecraft.class_5819;
/*      */ import net.minecraft.class_6017;
/*      */ import net.minecraft.class_6019;
/*      */ import net.minecraft.class_6539;
/*      */ import net.minecraft.class_6756;
/*      */ import net.minecraft.class_6880;
/*      */ import net.minecraft.class_7134;
/*      */ import net.minecraft.class_7699;
/*      */ import net.minecraft.class_776;
/*      */ import net.minecraft.class_8251;
/*      */ import net.minecraft.class_9801;
/*      */ import org.jetbrains.annotations.NotNull;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.joml.Matrix4d;
/*      */ import org.joml.Matrix4f;
/*      */ import org.joml.Matrix4fc;
/*      */ import org.joml.Quaternionf;
/*      */ import org.joml.Quaternionfc;
/*      */ 
/*      */ public class ChunkedBlockRegion implements FabricBlockView, class_1920, class_1936, BlockRegion, RenderAttachedBlockView {
/*      */   public static final int SOLID_RENDER_LIMIT = 16777216;
/*      */   public static final int TRANSLUCENT_RENDER_LIMIT = 262144;
/*      */   
/*  107 */   private static final class ChunkData extends IntrusiveLinkedElement<ChunkData> { AxiomDrawBuffer block = null;
/*  108 */     AxiomDrawBuffer outline = null;
/*  109 */     SortStateWrapper sortState = null;
/*      */     int offsetX;
/*      */     int offsetY;
/*      */     int offsetZ;
/*      */     float distanceSqToCamera;
/*      */     
/*      */     public ChunkData(int offsetX, int offsetY, int offsetZ) {
/*  116 */       this.offsetX = offsetX;
/*  117 */       this.offsetY = offsetY;
/*  118 */       this.offsetZ = offsetZ;
/*      */     } }
/*      */   private static final class RenderData extends Record {
/*      */     private final Long2ObjectMap<ChunkedBlockRegion.ChunkData> chunkData; private final TessellatedBlockCache tessellatedBlockCache; private final VertexConsumerProvider outlineProvider;
/*  122 */     private RenderData(Long2ObjectMap<ChunkedBlockRegion.ChunkData> chunkData, TessellatedBlockCache tessellatedBlockCache, VertexConsumerProvider outlineProvider) { this.chunkData = chunkData; this.tessellatedBlockCache = tessellatedBlockCache; this.outlineProvider = outlineProvider; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #122	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #122	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData; } public final boolean equals(Object o) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #122	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$RenderData;
/*  122 */       //   0	8	1	o	Ljava/lang/Object; } public Long2ObjectMap<ChunkedBlockRegion.ChunkData> chunkData() { return this.chunkData; } public TessellatedBlockCache tessellatedBlockCache() { return this.tessellatedBlockCache; } public VertexConsumerProvider outlineProvider() { return this.outlineProvider; }
/*      */   
/*  124 */   } private static final class CleanState extends Record implements Runnable { private final ChunkedBlockRegion.RenderData renderData; private CleanState(ChunkedBlockRegion.RenderData renderData) { this.renderData = renderData; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #124	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #124	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState; } public final boolean equals(Object o) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #124	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/render/regions/ChunkedBlockRegion$CleanState;
/*  124 */       //   0	8	1	o	Ljava/lang/Object; } public ChunkedBlockRegion.RenderData renderData() { return this.renderData; }
/*      */      public void run() {
/*  126 */       for (ObjectIterator<ChunkedBlockRegion.ChunkData> objectIterator = this.renderData.chunkData.values().iterator(); objectIterator.hasNext(); ) { ChunkedBlockRegion.ChunkData chunkDatum = objectIterator.next();
/*  127 */         if (chunkDatum.block != null) {
/*  128 */           EditorUI.deferredClose((AutoCloseable)chunkDatum.block);
/*      */         }
/*  130 */         if (chunkDatum.outline != null) {
/*  131 */           EditorUI.deferredClose((AutoCloseable)chunkDatum.outline);
/*      */         } }
/*      */       
/*  134 */       this.renderData.chunkData.clear();
/*  135 */       this.renderData.tessellatedBlockCache.close();
/*  136 */       this.renderData.outlineProvider.close();
/*      */     } }
/*      */ 
/*      */   
/*  140 */   public static int staticPackReloadIndex = 0;
/*      */   
/*      */   private int packReloadIndex;
/*  143 */   private class_2338.class_2339 min = null;
/*  144 */   private class_2338.class_2339 max = null;
/*  145 */   public class_2680 uniqueBlockState = null;
/*      */   
/*      */   private int count;
/*      */   private final Position2ObjectMap<class_2680> blockData;
/*  149 */   private LongSet dirtyChunks = (LongSet)new LongOpenHashSet(); private long lastSortMillis; private float lastSortX; private float lastSortY;
/*      */   private float lastSortZ;
/*      */   private int lastSortChunkX;
/*      */   private int lastSortChunkY;
/*      */   private int lastSortChunkZ;
/*      */   private final boolean drawOutlineForNonBlockingMotion;
/*      */   @Nullable
/*  156 */   private RenderData renderData = null;
/*      */   
/*  158 */   private float lastBlockOpacity = 1.0F;
/*      */ 
/*      */   
/*  161 */   private final IntrusiveLinkedList<ChunkData> sortedChunkData = new IntrusiveLinkedList();
/*      */   
/*      */   public ChunkedBlockRegion() {
/*  164 */     this(true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void render(class_4184 camera, class_243 translation, class_4587 matrix, Matrix4f projection, float blockOpacity, float outlineOpacity) {
/*  174 */     render(camera, translation, null, matrix, projection, blockOpacity, outlineOpacity);
/*      */   }
/*      */   
/*      */   public void render(class_4184 camera, class_243 translation, Quaternionf rotation, class_4587 matrix, Matrix4f projection, float blockOpacity, float outlineOpacity) {
/*  178 */     render(camera, translation, rotation, matrix, projection, blockOpacity, outlineOpacity, true);
/*      */   }
/*      */   
/*      */   public void render(class_4184 camera, class_243 translation, Quaternionf rotation, class_4587 matrix, Matrix4f projection, float blockOpacity, float outlineOpacity, boolean polygonOffset) {
/*  182 */     render(camera, translation, rotation, matrix, projection, blockOpacity, outlineOpacity, polygonOffset, null);
/*      */   }
/*      */   
/*      */   public void render(class_4184 camera, class_243 translation, Quaternionf rotation, class_4587 matrix, Matrix4f projection, float blockOpacity, float outlineOpacity, boolean polygonOffset, class_276 renderTarget) {
/*  186 */     RenderSystem.assertOnRenderThread();
/*      */     
/*  188 */     if (blockOpacity <= 0.01F && outlineOpacity <= 0.01F) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  193 */     if (count() <= 0 || count() >= 16777216)
/*  194 */       return;  boolean canUseAmbientOcclusion = true;
/*  195 */     boolean canResort = (blockOpacity < 0.99D);
/*  196 */     if (count() > 262144) {
/*  197 */       canUseAmbientOcclusion = false;
/*      */       
/*  199 */       if (this.lastBlockOpacity < 1.0F) {
/*  200 */         this.lastBlockOpacity += Math.max(0.001F, VersionUtilsClient.getPartialTick() / 50.0F);
/*      */       }
/*  202 */       if (this.lastBlockOpacity > 1.0F) this.lastBlockOpacity = 1.0F; 
/*  203 */       blockOpacity = this.lastBlockOpacity;
/*  204 */       canResort = false;
/*      */     } else {
/*  206 */       this.lastBlockOpacity = blockOpacity;
/*      */     } 
/*      */     
/*  209 */     if (this.packReloadIndex != staticPackReloadIndex) {
/*  210 */       this.packReloadIndex = staticPackReloadIndex;
/*  211 */       dirtyAll();
/*      */     } 
/*      */     
/*  214 */     uploadDirty(camera, translation, canResort, canUseAmbientOcclusion);
/*      */     
/*  216 */     if (this.sortedChunkData.isEmpty())
/*      */       return; 
/*  218 */     ChunkData firstChunkData = (ChunkData)this.sortedChunkData.first();
/*  219 */     double originX = firstChunkData.offsetX;
/*  220 */     double originY = firstChunkData.offsetY;
/*  221 */     double originZ = firstChunkData.offsetZ;
/*      */ 
/*      */     
/*  224 */     Matrix4d initialTransform = new Matrix4d();
/*  225 */     initialTransform.translate(translation.field_1352, translation.field_1351, translation.field_1350);
/*  226 */     if (camera != null) initialTransform.translate(-(camera.method_19326()).field_1352, -(camera.method_19326()).field_1351, -(camera.method_19326()).field_1350); 
/*  227 */     if (rotation != null) initialTransform.rotate((Quaternionfc)rotation); 
/*  228 */     initialTransform.translate(originX, originY, originZ);
/*      */     
/*  230 */     matrix.method_22903();
/*  231 */     matrix.method_34425(new Matrix4f((Matrix4dc)initialTransform));
/*      */     
/*  233 */     Matrix4f modelViewMatrix = matrix.method_23760().method_23761();
/*  234 */     RenderHelper.pushModelViewMatrix(modelViewMatrix);
/*      */     
/*  236 */     List<AxiomDraw> blockDraws = new ArrayList<>(this.sortedChunkData.size());
/*  237 */     List<AxiomDraw> outlineDraws = new ArrayList<>(this.sortedChunkData.size());
/*      */     
/*  239 */     for (ChunkData data : this.sortedChunkData) {
/*  240 */       Matrix4f translated = new Matrix4f((Matrix4fc)modelViewMatrix);
/*  241 */       translated = translated.translate((float)(data.offsetX - originX), (float)(data.offsetY - originY), (float)(data.offsetZ - originZ));
/*  242 */       if (data.block != null && blockOpacity > 0.01F) {
/*  243 */         blockDraws.add(new AxiomDraw(data.block, translated, null));
/*      */       }
/*  245 */       if (data.outline != null && outlineOpacity > 0.01F) {
/*  246 */         outlineDraws.add(new AxiomDraw(data.outline, translated, null));
/*      */       }
/*      */     } 
/*      */     
/*  250 */     if (blockOpacity > 0.01F && !blockDraws.isEmpty()) {
/*      */       
/*  252 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, blockOpacity);
/*      */       
/*  254 */       AxiomRenderPipeline pipeline = polygonOffset ? AxiomRenderPipelines.AXIOM_BLOCK_WITH_OFFSET : AxiomRenderPipelines.AXIOM_BLOCK;
/*  255 */       AxiomRenderer.renderPipeline(pipeline, renderTarget, blockDraws);
/*      */     } 
/*      */     
/*  258 */     if (outlineOpacity > 0.01F && !outlineDraws.isEmpty()) {
/*      */       
/*  260 */       AxiomRenderer.setShaderColour(0.7F, 0.7F, 1.0F, outlineOpacity);
/*  261 */       AxiomRenderPipeline pipeline = polygonOffset ? AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH_WITH_OFFSET : AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH;
/*  262 */       AxiomRenderer.renderPipeline(pipeline, renderTarget, outlineDraws);
/*      */     } 
/*      */     
/*  265 */     RenderHelper.popModelViewStack();
/*      */     
/*  267 */     matrix.method_22909();
/*      */     
/*  269 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*      */   }
/*      */   
/*      */   private void uploadDirty(class_4184 camera, class_243 translation, boolean canResort, boolean canUseAmbientOcclusion) {
/*  273 */     if (this.renderData == null) {
/*  274 */       this.renderData = new RenderData((Long2ObjectMap<ChunkData>)new Long2ObjectOpenHashMap(), new TessellatedBlockCache(), VertexConsumerProvider.owned(256));
/*  275 */       GlobalCleaner.INSTANCE.register(this, new CleanState(this.renderData));
/*      */     } 
/*      */     
/*  278 */     LongSet chunksToUpload = this.dirtyChunks;
/*  279 */     this.dirtyChunks = (LongSet)new LongOpenHashSet();
/*      */     
/*  281 */     VertexConsumerProvider blockProvider = VertexConsumerProvider.shared();
/*      */     
/*  283 */     class_776 renderManager = class_310.method_1551().method_1541();
/*  284 */     class_5819 rand = class_5819.method_43047();
/*  285 */     class_4587 matrices = new class_4587();
/*  286 */     class_2338.class_2339 blockPos = new class_2338.class_2339();
/*  287 */     float sortX = (float)(((camera != null) ? (camera.method_19326()).field_1352 : 0.0D) - translation.field_1352);
/*  288 */     float sortY = (float)(((camera != null) ? (camera.method_19326()).field_1351 : 0.0D) - translation.field_1351);
/*  289 */     float sortZ = (float)(((camera != null) ? (camera.method_19326()).field_1350 : 0.0D) - translation.field_1350);
/*      */     
/*  291 */     boolean addedNewChunk = false;
/*      */     
/*  293 */     TessellatedBlockCache tessellatedBlockCache = null;
/*  294 */     if (this.uniqueBlockState != null && this.blockData.chunkKeySet().size() > 8) {
/*  295 */       this.renderData.tessellatedBlockCache.setBlockState(this.uniqueBlockState);
/*  296 */       tessellatedBlockCache = this.renderData.tessellatedBlockCache;
/*      */     } 
/*      */     
/*  299 */     BlockTessellator blockTessellator = new BlockTessellator((class_310.method_1588() && canUseAmbientOcclusion), true);
/*      */     
/*  301 */     LongIterator longIterator = chunksToUpload.longIterator();
/*  302 */     while (longIterator.hasNext()) {
/*  303 */       long pos = longIterator.nextLong();
/*  304 */       int i = class_2338.method_10061(pos);
/*  305 */       int j = class_2338.method_10071(pos);
/*  306 */       int k = class_2338.method_10083(pos);
/*  307 */       int offsetX = i * 16;
/*  308 */       int offsetY = j * 16;
/*  309 */       int offsetZ = k * 16;
/*      */ 
/*      */       
/*  312 */       class_287 blockBuilder = blockProvider.begin(class_293.class_5596.field_27382, AxiomVertexFormats.AXIOM_BLOCK);
/*  313 */       class_287 outlineBuilder = this.renderData.outlineProvider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*  314 */       this.renderData.tessellatedBlockCache.setVertexFormat(AxiomVertexFormats.AXIOM_BLOCK);
/*      */       
/*  316 */       class_2680[] blocks = (class_2680[])this.blockData.getChunk(pos);
/*      */       
/*  318 */       class_2680[] plusX = (class_2680[])this.blockData.getChunk(class_2338.method_10064(i + 1, j, k));
/*  319 */       class_2680[] plusY = (class_2680[])this.blockData.getChunk(class_2338.method_10064(i, j + 1, k));
/*  320 */       class_2680[] plusXY = (class_2680[])this.blockData.getChunk(class_2338.method_10064(i + 1, j + 1, k));
/*  321 */       class_2680[] plusZ = (class_2680[])this.blockData.getChunk(class_2338.method_10064(i, j, k + 1));
/*  322 */       class_2680[] plusXZ = (class_2680[])this.blockData.getChunk(class_2338.method_10064(i + 1, j, k + 1));
/*  323 */       class_2680[] plusYZ = (class_2680[])this.blockData.getChunk(class_2338.method_10064(i, j + 1, k + 1));
/*      */       
/*  325 */       Matrix4f currentPoseMatrix = matrices.method_23760().method_23761();
/*  326 */       Matrix4f basePoseMatrix = new Matrix4f((Matrix4fc)currentPoseMatrix);
/*      */ 
/*      */       
/*  329 */       for (int z = 0; z < 15; z++) {
/*  330 */         for (int i1 = 0; i1 < 15; i1++) {
/*  331 */           if (blocks != null) {
/*  332 */             for (int i3 = 0; i3 < 15; i3++) {
/*  333 */               int i4 = z * 16 * 16 + i1 * 16 + i3;
/*  334 */               class_2680 class_26803 = blocks[i4];
/*      */               
/*  336 */               if (class_26803 != null) {
/*  337 */                 blockPos.method_10103(offsetX + i3, offsetY + i1, offsetZ + z);
/*      */                 
/*  339 */                 if (tessellatedBlockCache != null) {
/*  340 */                   tessellatedBlockCache.renderBlock(blockBuilder, renderManager, this, (class_2338)blockPos, i3, i1, z);
/*      */                 } else {
/*  342 */                   blockTessellator.tessellateBlockAndLiquidWithOffset(blockBuilder, renderManager, blockPos, rand, matrices, this, currentPoseMatrix, basePoseMatrix, i3, i1, z, class_26803);
/*      */                 } 
/*      */               } 
/*      */ 
/*      */               
/*  347 */               boolean bool15 = shouldBlockBeOutlined(class_26803);
/*  348 */               boolean bool16 = shouldBlockBeOutlined(blocks[i4 + 1]);
/*  349 */               boolean bool17 = shouldBlockBeOutlined(blocks[i4 + 16]);
/*  350 */               boolean bool18 = shouldBlockBeOutlined(blocks[i4 + 256]);
/*  351 */               boolean bool19 = shouldBlockBeOutlined(blocks[i4 + 17]);
/*  352 */               boolean bool20 = shouldBlockBeOutlined(blocks[i4 + 257]);
/*  353 */               boolean bool21 = shouldBlockBeOutlined(blocks[i4 + 272]);
/*      */               
/*  355 */               renderOutline(outlineBuilder, i3, i1, z, bool15, bool16, bool17, bool18, bool19, bool20, bool21);
/*      */             } 
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  363 */           int i2 = z * 16 * 16 + i1 * 16 + 15;
/*  364 */           class_2680 class_26802 = (blocks == null) ? null : blocks[i2];
/*      */           
/*  366 */           if (class_26802 != null) {
/*  367 */             blockPos.method_10103(offsetX + 15, offsetY + i1, offsetZ + z);
/*      */             
/*  369 */             if (tessellatedBlockCache != null) {
/*  370 */               tessellatedBlockCache.renderBlock(blockBuilder, renderManager, this, (class_2338)blockPos, 15, i1, z);
/*      */             } else {
/*  372 */               blockTessellator.tessellateBlockAndLiquidWithOffset(blockBuilder, renderManager, blockPos, rand, matrices, this, currentPoseMatrix, basePoseMatrix, 15, i1, z, class_26802);
/*      */             } 
/*      */           } 
/*      */ 
/*      */           
/*  377 */           boolean bool8 = shouldBlockBeOutlined(class_26802);
/*  378 */           boolean bool9 = (plusX != null && shouldBlockBeOutlined(plusX[i1 * 16 + z * 16 * 16]));
/*  379 */           boolean bool10 = (blocks != null && shouldBlockBeOutlined(blocks[i2 + 16]));
/*  380 */           boolean bool11 = (blocks != null && shouldBlockBeOutlined(blocks[i2 + 256]));
/*  381 */           boolean bool12 = (plusX != null && shouldBlockBeOutlined(plusX[(i1 + 1) * 16 + z * 16 * 16]));
/*  382 */           boolean bool13 = (plusX != null && shouldBlockBeOutlined(plusX[i1 * 16 + (z + 1) * 16 * 16]));
/*  383 */           boolean bool14 = (blocks != null && shouldBlockBeOutlined(blocks[i2 + 272]));
/*      */           
/*  385 */           renderOutline(outlineBuilder, 15, i1, z, bool8, bool9, bool10, bool11, bool12, bool13, bool14);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  392 */         for (int n = 0; n < 15; n++) {
/*  393 */           int i2 = z * 16 * 16 + 240 + n;
/*  394 */           class_2680 class_26802 = (blocks == null) ? null : blocks[i2];
/*      */           
/*  396 */           if (class_26802 != null) {
/*  397 */             blockPos.method_10103(offsetX + n, offsetY + 15, offsetZ + z);
/*      */             
/*  399 */             if (tessellatedBlockCache != null) {
/*  400 */               tessellatedBlockCache.renderBlock(blockBuilder, renderManager, this, (class_2338)blockPos, n, 15, z);
/*      */             } else {
/*  402 */               blockTessellator.tessellateBlockAndLiquidWithOffset(blockBuilder, renderManager, blockPos, rand, matrices, this, currentPoseMatrix, basePoseMatrix, n, 15, z, class_26802);
/*      */             } 
/*      */           } 
/*      */ 
/*      */           
/*  407 */           boolean bool8 = shouldBlockBeOutlined(class_26802);
/*  408 */           boolean bool9 = (blocks != null && shouldBlockBeOutlined(blocks[i2 + 1]));
/*  409 */           boolean bool10 = (plusY != null && shouldBlockBeOutlined(plusY[n + z * 16 * 16]));
/*  410 */           boolean bool11 = (blocks != null && shouldBlockBeOutlined(blocks[i2 + 256]));
/*  411 */           boolean bool12 = (plusY != null && shouldBlockBeOutlined(plusY[n + 1 + z * 16 * 16]));
/*  412 */           boolean bool13 = (blocks != null && shouldBlockBeOutlined(blocks[i2 + 257]));
/*  413 */           boolean bool14 = (plusY != null && shouldBlockBeOutlined(plusY[n + (z + 1) * 16 * 16]));
/*      */           
/*  415 */           renderOutline(outlineBuilder, n, 15, z, bool8, bool9, bool10, bool11, bool12, bool13, bool14);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  422 */         int m = z * 16 * 16 + 240 + 15;
/*  423 */         class_2680 class_26801 = (blocks == null) ? null : blocks[m];
/*      */         
/*  425 */         if (class_26801 != null) {
/*  426 */           blockPos.method_10103(offsetX + 15, offsetY + 15, offsetZ + z);
/*      */           
/*  428 */           if (tessellatedBlockCache != null) {
/*  429 */             tessellatedBlockCache.renderBlock(blockBuilder, renderManager, this, (class_2338)blockPos, 15, 15, z);
/*      */           } else {
/*  431 */             blockTessellator.tessellateBlockAndLiquidWithOffset(blockBuilder, renderManager, blockPos, rand, matrices, this, currentPoseMatrix, basePoseMatrix, 15, 15, z, class_26801);
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  436 */         boolean bool1 = shouldBlockBeOutlined(class_26801);
/*  437 */         boolean bool2 = (plusX != null && shouldBlockBeOutlined(plusX[240 + z * 16 * 16]));
/*  438 */         boolean bool3 = (plusY != null && shouldBlockBeOutlined(plusY[15 + z * 16 * 16]));
/*  439 */         boolean bool4 = (blocks != null && shouldBlockBeOutlined(blocks[m + 256]));
/*  440 */         boolean bool5 = (plusXY != null && shouldBlockBeOutlined(plusXY[z * 16 * 16]));
/*  441 */         boolean bool6 = (plusX != null && shouldBlockBeOutlined(plusX[240 + (z + 1) * 16 * 16]));
/*  442 */         boolean bool7 = (plusY != null && shouldBlockBeOutlined(plusY[15 + (z + 1) * 16 * 16]));
/*      */         
/*  444 */         renderOutline(outlineBuilder, 15, 15, z, bool1, bool2, bool3, bool4, bool5, bool6, bool7);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  451 */       for (int y = 0; y < 15; y++) {
/*  452 */         for (int n = 0; n < 15; n++) {
/*  453 */           int i1 = 3840 + y * 16 + n;
/*  454 */           class_2680 class_26802 = (blocks == null) ? null : blocks[i1];
/*      */           
/*  456 */           if (class_26802 != null) {
/*  457 */             blockPos.method_10103(offsetX + n, offsetY + y, offsetZ + 15);
/*      */             
/*  459 */             if (tessellatedBlockCache != null) {
/*  460 */               tessellatedBlockCache.renderBlock(blockBuilder, renderManager, this, (class_2338)blockPos, n, y, 15);
/*      */             } else {
/*  462 */               blockTessellator.tessellateBlockAndLiquidWithOffset(blockBuilder, renderManager, blockPos, rand, matrices, this, currentPoseMatrix, basePoseMatrix, n, y, 15, class_26802);
/*      */             } 
/*      */           } 
/*      */ 
/*      */           
/*  467 */           boolean bool8 = shouldBlockBeOutlined(class_26802);
/*  468 */           boolean bool9 = (blocks != null && shouldBlockBeOutlined(blocks[i1 + 1]));
/*  469 */           boolean bool10 = (blocks != null && shouldBlockBeOutlined(blocks[i1 + 16]));
/*  470 */           boolean bool11 = (plusZ != null && shouldBlockBeOutlined(plusZ[n + y * 16]));
/*  471 */           boolean bool12 = (blocks != null && shouldBlockBeOutlined(blocks[i1 + 17]));
/*  472 */           boolean bool13 = (plusZ != null && shouldBlockBeOutlined(plusZ[n + 1 + y * 16]));
/*  473 */           boolean bool14 = (plusZ != null && shouldBlockBeOutlined(plusZ[n + (y + 1) * 16]));
/*      */           
/*  475 */           renderOutline(outlineBuilder, n, y, 15, bool8, bool9, bool10, bool11, bool12, bool13, bool14);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  482 */         int m = 3840 + y * 16 + 15;
/*  483 */         class_2680 class_26801 = (blocks == null) ? null : blocks[m];
/*      */         
/*  485 */         if (class_26801 != null) {
/*  486 */           blockPos.method_10103(offsetX + 15, offsetY + y, offsetZ + 15);
/*      */           
/*  488 */           if (tessellatedBlockCache != null) {
/*  489 */             tessellatedBlockCache.renderBlock(blockBuilder, renderManager, this, (class_2338)blockPos, 15, y, 15);
/*      */           } else {
/*  491 */             blockTessellator.tessellateBlockAndLiquidWithOffset(blockBuilder, renderManager, blockPos, rand, matrices, this, currentPoseMatrix, basePoseMatrix, 15, y, 15, class_26801);
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  496 */         boolean bool1 = shouldBlockBeOutlined(class_26801);
/*  497 */         boolean bool2 = (plusX != null && shouldBlockBeOutlined(plusX[y * 16 + 3840]));
/*  498 */         boolean bool3 = (blocks != null && shouldBlockBeOutlined(blocks[m + 16]));
/*  499 */         boolean bool4 = (plusZ != null && shouldBlockBeOutlined(plusZ[15 + y * 16]));
/*  500 */         boolean bool5 = (plusX != null && shouldBlockBeOutlined(plusX[(y + 1) * 16 + 3840]));
/*  501 */         boolean bool6 = (plusXZ != null && shouldBlockBeOutlined(plusXZ[y * 16]));
/*  502 */         boolean bool7 = (plusZ != null && shouldBlockBeOutlined(plusZ[15 + (y + 1) * 16]));
/*      */         
/*  504 */         renderOutline(outlineBuilder, 15, y, 15, bool1, bool2, bool3, bool4, bool5, bool6, bool7);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  511 */       for (int x = 0; x < 15; x++) {
/*  512 */         int m = 4080 + x;
/*  513 */         class_2680 class_26801 = (blocks == null) ? null : blocks[m];
/*      */         
/*  515 */         if (class_26801 != null) {
/*  516 */           blockPos.method_10103(offsetX + x, offsetY + 15, offsetZ + 15);
/*      */           
/*  518 */           if (tessellatedBlockCache != null) {
/*  519 */             tessellatedBlockCache.renderBlock(blockBuilder, renderManager, this, (class_2338)blockPos, x, 15, 15);
/*      */           } else {
/*  521 */             blockTessellator.tessellateBlockAndLiquidWithOffset(blockBuilder, renderManager, blockPos, rand, matrices, this, currentPoseMatrix, basePoseMatrix, x, 15, 15, class_26801);
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  526 */         boolean bool1 = shouldBlockBeOutlined(class_26801);
/*  527 */         boolean bool2 = (blocks != null && shouldBlockBeOutlined(blocks[m + 1]));
/*  528 */         boolean bool3 = (plusY != null && shouldBlockBeOutlined(plusY[x + 3840]));
/*  529 */         boolean bool4 = (plusZ != null && shouldBlockBeOutlined(plusZ[x + 240]));
/*  530 */         boolean bool5 = (plusY != null && shouldBlockBeOutlined(plusY[x + 1 + 3840]));
/*  531 */         boolean bool6 = (plusZ != null && shouldBlockBeOutlined(plusZ[x + 1 + 240]));
/*  532 */         boolean bool7 = (plusYZ != null && shouldBlockBeOutlined(plusYZ[x]));
/*      */         
/*  534 */         renderOutline(outlineBuilder, x, 15, 15, bool1, bool2, bool3, bool4, bool5, bool6, bool7);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  541 */       int index = 4095;
/*  542 */       class_2680 dataState = (blocks == null) ? null : blocks[index];
/*      */       
/*  544 */       if (dataState != null) {
/*  545 */         blockPos.method_10103(offsetX + 15, offsetY + 15, offsetZ + 15);
/*      */         
/*  547 */         if (tessellatedBlockCache != null) {
/*  548 */           tessellatedBlockCache.renderBlock(blockBuilder, renderManager, this, (class_2338)blockPos, 15, 15, 15);
/*      */         } else {
/*  550 */           blockTessellator.tessellateBlockAndLiquidWithOffset(blockBuilder, renderManager, blockPos, rand, matrices, this, currentPoseMatrix, basePoseMatrix, 15, 15, 15, dataState);
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  555 */       boolean blockOutline = shouldBlockBeOutlined(dataState);
/*  556 */       boolean blockPlusX = (plusX != null && shouldBlockBeOutlined(plusX[4080]));
/*  557 */       boolean blockPlusY = (plusY != null && shouldBlockBeOutlined(plusY[3855]));
/*  558 */       boolean blockPlusZ = (plusZ != null && shouldBlockBeOutlined(plusZ[255]));
/*  559 */       boolean blockPlusXY = (plusXY != null && shouldBlockBeOutlined(plusXY[3840]));
/*  560 */       boolean blockPlusXZ = (plusXZ != null && shouldBlockBeOutlined(plusXZ[240]));
/*  561 */       boolean blockPlusYZ = (plusYZ != null && shouldBlockBeOutlined(plusYZ[15]));
/*      */       
/*  563 */       renderOutline(outlineBuilder, 15, 15, 15, blockOutline, blockPlusX, blockPlusY, blockPlusZ, blockPlusXY, blockPlusXZ, blockPlusYZ);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  568 */       currentPoseMatrix.set((Matrix4fc)basePoseMatrix);
/*      */       
/*  570 */       if (blockBuilder.field_1554 == 0 && outlineBuilder.field_1554 == 0) {
/*  571 */         MeshDataHelper.discard(blockBuilder.method_60794());
/*  572 */         MeshDataHelper.discard(outlineBuilder.method_60794());
/*      */         
/*  574 */         ChunkData chunkData1 = (ChunkData)this.renderData.chunkData.remove(pos);
/*  575 */         if (chunkData1 != null) {
/*  576 */           this.sortedChunkData.remove(chunkData1);
/*      */           
/*  578 */           if (chunkData1.block != null) {
/*  579 */             chunkData1.block.close();
/*  580 */             chunkData1.block = null;
/*      */           } 
/*      */           
/*  583 */           if (chunkData1.outline != null) {
/*  584 */             chunkData1.outline.close();
/*  585 */             chunkData1.outline = null;
/*      */           } 
/*      */         }  continue;
/*      */       } 
/*  589 */       ChunkData chunkData = (ChunkData)this.renderData.chunkData.get(pos);
/*  590 */       if (chunkData == null) {
/*  591 */         chunkData = new ChunkData(offsetX, offsetY, offsetZ);
/*  592 */         this.renderData.chunkData.put(pos, chunkData);
/*      */         
/*  594 */         float dx = (this.lastSortChunkX * 16 - chunkData.offsetX);
/*  595 */         float dy = (this.lastSortChunkY * 16 - chunkData.offsetY);
/*  596 */         float dz = (this.lastSortChunkZ * 16 - chunkData.offsetZ);
/*  597 */         chunkData.distanceSqToCamera = dx * dx + dy * dy + dz * dz;
/*      */         
/*  599 */         this.sortedChunkData.add(chunkData);
/*  600 */         addedNewChunk = true;
/*      */       } 
/*      */       
/*  603 */       if (blockBuilder.field_1554 > 0) {
/*      */         
/*  605 */         MeshDataHelper.MeshDataAndSortState meshDataAndSortState = MeshDataHelper.buildAndSort(blockBuilder, class_8251.method_49906(sortX - chunkData.offsetX, sortY - chunkData.offsetY, sortZ - chunkData.offsetZ));
/*      */ 
/*      */         
/*  608 */         if (meshDataAndSortState != null) {
/*  609 */           chunkData.sortState = meshDataAndSortState.sortStateWrapper();
/*      */           
/*  611 */           if (chunkData.block == null) {
/*  612 */             chunkData.block = new AxiomDrawBuffer(AxiomBufferUsage.STATIC_WRITE);
/*      */           }
/*  614 */           chunkData.block.upload(meshDataAndSortState.meshData());
/*      */         } 
/*      */       } else {
/*  617 */         MeshDataHelper.discard(blockBuilder.method_60794());
/*      */       } 
/*      */       
/*  620 */       if (outlineBuilder.field_1554 > 0) {
/*  621 */         class_9801 meshData = outlineBuilder.method_60794();
/*  622 */         if (meshData != null) {
/*  623 */           if (chunkData.outline == null) {
/*  624 */             chunkData.outline = new AxiomDrawBuffer(AxiomBufferUsage.STATIC_WRITE);
/*      */           }
/*  626 */           chunkData.outline.upload(meshData);
/*      */         }  continue;
/*      */       } 
/*  629 */       MeshDataHelper.discard(outlineBuilder.method_60794());
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  634 */     if (!canResort) {
/*  635 */       if (addedNewChunk) this.sortedChunkData.sort(Comparator.comparingDouble(c -> -c.distanceSqToCamera));
/*      */       
/*      */       return;
/*      */     } 
/*  639 */     long currentTime = System.currentTimeMillis();
/*  640 */     if (currentTime - this.lastSortMillis < 250L) {
/*  641 */       if (addedNewChunk) this.sortedChunkData.sort(Comparator.comparingDouble(c -> -c.distanceSqToCamera)); 
/*      */       return;
/*      */     } 
/*  644 */     this.lastSortMillis = currentTime;
/*      */     
/*  646 */     double dX = (sortX - this.lastSortX);
/*  647 */     double dY = (sortY - this.lastSortY);
/*  648 */     double dZ = (sortZ - this.lastSortZ);
/*      */     
/*  650 */     if (dX * dX + dY * dY + dZ * dZ < 1.0D) {
/*  651 */       if (addedNewChunk) this.sortedChunkData.sort(Comparator.comparingDouble(c -> -c.distanceSqToCamera));
/*      */       
/*      */       return;
/*      */     } 
/*  655 */     this.lastSortX = sortX;
/*  656 */     this.lastSortY = sortY;
/*  657 */     this.lastSortZ = sortZ;
/*      */     
/*  659 */     int chunkX = class_4076.method_32204(sortX);
/*  660 */     int chunkY = class_4076.method_32204(sortY);
/*  661 */     int chunkZ = class_4076.method_32204(sortZ);
/*  662 */     boolean resortChunkList = (chunkX != this.lastSortChunkX || chunkY != this.lastSortChunkY || chunkZ != this.lastSortChunkZ);
/*      */     
/*  664 */     for (ChunkData chunkData : this.sortedChunkData) {
/*  665 */       float relSortX = sortX - chunkData.offsetX;
/*  666 */       float relSortY = sortY - chunkData.offsetY;
/*  667 */       float relSortZ = sortZ - chunkData.offsetZ;
/*      */       
/*  669 */       if (chunkData.sortState != null && chunkData.block != null) {
/*  670 */         class_287 bufferBuilder = blockProvider.begin(class_293.class_5596.field_27382, AxiomVertexFormats.AXIOM_BLOCK);
/*  671 */         chunkData.sortState = MeshDataHelper.resort(bufferBuilder, chunkData.sortState, chunkData.block, class_8251.method_49906(relSortX, relSortY, relSortZ));
/*      */       } 
/*      */       
/*  674 */       if (resortChunkList) {
/*  675 */         float dx = (chunkX * 16 - chunkData.offsetX);
/*  676 */         float dy = (chunkY * 16 - chunkData.offsetY);
/*  677 */         float dz = (chunkZ * 16 - chunkData.offsetZ);
/*  678 */         chunkData.distanceSqToCamera = dx * dx + dy * dy + dz * dz;
/*      */       } 
/*      */     } 
/*      */     
/*  682 */     if (resortChunkList) {
/*  683 */       this.lastSortChunkX = chunkX;
/*  684 */       this.lastSortChunkY = chunkY;
/*  685 */       this.lastSortChunkZ = chunkZ;
/*  686 */       this.sortedChunkData.sort(Comparator.comparingDouble(c -> -c.distanceSqToCamera));
/*  687 */     } else if (addedNewChunk) {
/*  688 */       this.sortedChunkData.sort(Comparator.comparingDouble(c -> -c.distanceSqToCamera));
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void renderOutline(class_287 outlineBuilder, int x, int y, int z, boolean blockOutline, boolean blockPlusX, boolean blockPlusY, boolean blockPlusZ, boolean blockPlusXY, boolean blockPlusXZ, boolean blockPlusYZ) {
/*  693 */     if (blockOutline ^ blockPlusZ ^ blockPlusY ^ blockPlusYZ) {
/*  694 */       outlineBuilder.method_22912(x, (y + 1), (z + 1)).method_39415(-1).method_22914(1.0F, 0.0F, 0.0F);
/*  695 */       outlineBuilder.method_22912((x + 1), (y + 1), (z + 1)).method_39415(-1).method_22914(1.0F, 0.0F, 0.0F);
/*      */     } 
/*  697 */     if (blockOutline ^ blockPlusZ ^ blockPlusX ^ blockPlusXZ) {
/*  698 */       outlineBuilder.method_22912((x + 1), y, (z + 1)).method_39415(-1).method_22914(0.0F, 1.0F, 0.0F);
/*  699 */       outlineBuilder.method_22912((x + 1), (y + 1), (z + 1)).method_39415(-1).method_22914(0.0F, 1.0F, 0.0F);
/*      */     } 
/*  701 */     if (blockOutline ^ blockPlusX ^ blockPlusY ^ blockPlusXY) {
/*  702 */       outlineBuilder.method_22912((x + 1), (y + 1), z).method_39415(-1).method_22914(0.0F, 0.0F, 1.0F);
/*  703 */       outlineBuilder.method_22912((x + 1), (y + 1), (z + 1)).method_39415(-1).method_22914(0.0F, 0.0F, 1.0F);
/*      */     } 
/*      */   }
/*      */   
/*      */   public class_2338 min() {
/*  708 */     return (class_2338)this.min;
/*      */   }
/*      */   
/*      */   public class_2338 max() {
/*  712 */     return (class_2338)this.max;
/*      */   }
/*      */   
/*      */   public void forEachEntry(PositionConsumer<class_2680> consumer) {
/*  716 */     this.blockData.forEachEntry(consumer);
/*      */   }
/*      */   
/*      */   public void forEachEntryLowestFirst(PositionConsumer<class_2680> consumer) {
/*  720 */     LongArrayList longArrayList = new LongArrayList((LongCollection)this.blockData.chunkKeySet());
/*  721 */     longArrayList.sort((first, second) -> Integer.compare(class_2338.method_10071(first), class_2338.method_10071(second)));
/*  722 */     LongIterator longIterator = longArrayList.longIterator();
/*  723 */     while (longIterator.hasNext()) {
/*  724 */       long pos = longIterator.nextLong();
/*  725 */       class_2680[] chunk = (class_2680[])this.blockData.getChunk(pos);
/*      */       
/*  727 */       int cx = class_2338.method_10061(pos) * 16;
/*  728 */       int cy = class_2338.method_10071(pos) * 16;
/*  729 */       int cz = class_2338.method_10083(pos) * 16;
/*      */       
/*  731 */       int index = 0;
/*  732 */       for (int z = 0; z < 16; z++) {
/*  733 */         for (int y = 0; y < 16; y++) {
/*  734 */           for (int x = 0; x < 16; x++) {
/*  735 */             class_2680 t = chunk[index++];
/*  736 */             if (t != null) {
/*  737 */               consumer.accept(cx + x, cy + y, cz + z, t);
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void forEachChunk(PositionConsumer<class_2680[]> consumer) {
/*  746 */     this.blockData.forEachChunk(consumer);
/*      */   }
/*      */   
/*      */   public ChunkedBlockRegion rotate(class_2350.class_2351 axis, int count) {
/*  750 */     count %= 4;
/*  751 */     if (count < 0) count += 4; 
/*  752 */     if (count == 0) return this;
/*      */ 
/*      */     
/*  755 */     ChunkedBlockRegion rotated = new ChunkedBlockRegion();
/*  756 */     switch (axis) {
/*      */       case field_11033:
/*  758 */         switch (count) { case 1:
/*  759 */             forEachEntry((x, y, z, block) -> rotated.addBlock(x, -z, y, block));
/*      */             break;
/*      */           case 2:
/*  762 */             forEachEntry((x, y, z, block) -> rotated.addBlock(x, -y, -z, block));
/*      */             break;
/*      */           case 3:
/*  765 */             forEachEntry((x, y, z, block) -> rotated.addBlock(x, z, -y, block));
/*      */             break; }
/*      */         
/*  768 */         throw new FaultyImplementationError();
/*      */ 
/*      */       
/*      */       case field_11036:
/*  772 */         switch (count) { case 1:
/*  773 */             forEachEntry((x, y, z, block) -> rotated.addBlock(z, y, -x, BlockHelper.rotate(block, class_2470.field_11465)));
/*      */             break;
/*      */           case 2:
/*  776 */             forEachEntry((x, y, z, block) -> rotated.addBlock(-x, y, -z, BlockHelper.rotate(block, class_2470.field_11464)));
/*      */             break;
/*      */           case 3:
/*  779 */             forEachEntry((x, y, z, block) -> rotated.addBlock(-z, y, x, BlockHelper.rotate(block, class_2470.field_11463)));
/*      */             break; }
/*      */         
/*  782 */         throw new FaultyImplementationError();
/*      */ 
/*      */       
/*      */       case field_11043:
/*  786 */         switch (count) { case 1:
/*  787 */             forEachEntry((x, y, z, block) -> rotated.addBlock(-y, x, z, block));
/*      */             break;
/*      */           case 2:
/*  790 */             forEachEntry((x, y, z, block) -> rotated.addBlock(-x, -y, z, block));
/*      */             break;
/*      */           case 3:
/*  793 */             forEachEntry((x, y, z, block) -> rotated.addBlock(y, -x, z, block));
/*      */             break; }
/*      */         
/*  796 */         throw new FaultyImplementationError();
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  801 */     return rotated;
/*      */   }
/*      */   
/*      */   public ChunkedBlockRegion flip(class_2350.class_2351 axis) {
/*  805 */     ChunkedBlockRegion flipped = new ChunkedBlockRegion();
/*      */     
/*  807 */     switch (axis) { case field_11033:
/*  808 */         forEachEntry((x, y, z, block) -> flipped.addBlock(-x, y, z, BlockHelper.flipX(block))); break;
/*  809 */       case field_11036: forEachEntry((x, y, z, block) -> flipped.addBlock(x, -y, z, BlockHelper.flipY(block))); break;
/*  810 */       case field_11043: forEachEntry((x, y, z, block) -> flipped.addBlock(x, y, -z, BlockHelper.flipZ(block))); break; }
/*      */     
/*  812 */     return flipped;
/*      */   }
/*      */   
/*      */   public void save(class_2499 list) {
/*  816 */     Codec<class_2841<class_2680>> codec = BlockBuffer.getCodecForEmptyBlockState(BlockBuffer.EMPTY_STATE);
/*      */     
/*  818 */     this.blockData.forEachChunk((cx, cy, cz, data) -> {
/*      */           class_2841<class_2680> container = new class_2841((class_2359)class_2248.field_10651, BlockBuffer.EMPTY_STATE, class_2841.class_6563.field_34569);
/*      */           boolean containsBlock = false;
/*      */           int index = 0;
/*      */           for (int z = 0; z < 16; z++) {
/*      */             for (int y = 0; y < 16; y++) {
/*      */               for (int x = 0; x < 16; x++) {
/*      */                 class_2680 blockState = data[index++];
/*      */                 if (blockState != null) {
/*      */                   container.method_35321(x, y, z, blockState);
/*      */                   containsBlock = true;
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */           if (!containsBlock) {
/*      */             return;
/*      */           }
/*      */           class_2487 tag = new class_2487();
/*      */           tag.method_10569("X", cx);
/*      */           tag.method_10569("Y", cy);
/*      */           tag.method_10569("Z", cz);
/*      */           class_2520 encoded = (class_2520)VersionUtils.getOrThrow(codec.encodeStart((DynamicOps)class_2509.field_11560, container));
/*      */           tag.method_10566("BlockStates", encoded);
/*      */           list.add(tag);
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public LongSet chunkKeySet() {
/*  849 */     return this.blockData.chunkKeySet();
/*      */   }
/*      */   
/*      */   public class_2680[] getChunk(int cx, int cy, int cz) {
/*  853 */     return (class_2680[])this.blockData.getChunk(cx, cy, cz);
/*      */   }
/*      */   
/*      */   public Position2ObjectMap<class_2680> copyBlockData() {
/*  857 */     return this.blockData.copy();
/*      */   }
/*      */   
/*      */   public boolean isEmpty() {
/*  861 */     return (this.count == 0);
/*      */   }
/*      */   
/*      */   public int count() {
/*  865 */     return this.count;
/*      */   }
/*      */   
/*      */   public void clear() {
/*  869 */     if (this.renderData != null) {
/*  870 */       for (ObjectIterator<ChunkData> objectIterator = this.renderData.chunkData.values().iterator(); objectIterator.hasNext(); ) { ChunkData chunkDatum = objectIterator.next();
/*  871 */         if (chunkDatum.block != null) {
/*  872 */           chunkDatum.block.close();
/*      */         }
/*  874 */         if (chunkDatum.outline != null) {
/*  875 */           chunkDatum.outline.close();
/*      */         } }
/*      */       
/*  878 */       this.renderData.chunkData.clear();
/*  879 */       this.renderData.tessellatedBlockCache.clear();
/*      */     } 
/*      */     
/*  882 */     this.blockData.clear();
/*  883 */     this.sortedChunkData.clear();
/*  884 */     this.dirtyChunks.clear();
/*      */     
/*  886 */     this.min = null;
/*  887 */     this.max = null;
/*  888 */     this.uniqueBlockState = null;
/*  889 */     this.count = 0;
/*      */   }
/*      */   
/*      */   public class_2338 getCenter() {
/*  893 */     if (this.min == null || this.max == null) return class_2338.field_10980;
/*      */     
/*  895 */     return new class_2338((this.min
/*  896 */         .method_10263() + this.max.method_10263()) / 2, (this.min
/*  897 */         .method_10264() + this.max.method_10264()) / 2, (this.min
/*  898 */         .method_10260() + this.max.method_10260()) / 2);
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean shouldBlockBeOutlined(class_2680 blockState) {
/*  903 */     if (blockState == null) return false; 
/*  904 */     if (this.drawOutlineForNonBlockingMotion) {
/*  905 */       return !blockState.method_26215();
/*      */     }
/*  907 */     return blockState.method_51366();
/*      */   }
/*      */ 
/*      */   
/*      */   public void addBlockIfNotPresent(int x, int y, int z, class_2680 block) {
/*  912 */     if (this.blockData.get(x, y, z) == null) {
/*  913 */       addBlock(x, y, z, block);
/*      */     }
/*      */   }
/*      */   
/*      */   public void addBlock(int x, int y, int z, class_2680 block) {
/*  918 */     Objects.requireNonNull(block);
/*      */     
/*  920 */     if (this.count == 0) {
/*  921 */       this.min = new class_2338.class_2339(x, y, z);
/*  922 */       this.max = new class_2338.class_2339(x, y, z);
/*  923 */       this.uniqueBlockState = block;
/*      */     } else {
/*  925 */       if (x < this.min.method_10263()) this.min.method_33097(x); 
/*  926 */       if (y < this.min.method_10264()) this.min.method_33098(y); 
/*  927 */       if (z < this.min.method_10260()) this.min.method_33099(z); 
/*  928 */       if (x > this.max.method_10263()) this.max.method_33097(x); 
/*  929 */       if (y > this.max.method_10264()) this.max.method_33098(y); 
/*  930 */       if (z > this.max.method_10260()) this.max.method_33099(z); 
/*  931 */       if (this.uniqueBlockState != block) {
/*  932 */         this.uniqueBlockState = null;
/*      */       }
/*      */     } 
/*      */     
/*  936 */     class_2680 oldState = (class_2680)this.blockData.getAndPut(x, y, z, block);
/*  937 */     if (oldState == block)
/*  938 */       return;  if (oldState == null) this.count++;
/*      */     
/*  940 */     int chunkX = x >> 4;
/*  941 */     int chunkY = y >> 4;
/*  942 */     int chunkZ = z >> 4;
/*  943 */     boolean onNegXBorder = ((x & 0xF) == 0);
/*  944 */     boolean onNegYBorder = ((y & 0xF) == 0);
/*  945 */     boolean onNegZBorder = ((z & 0xF) == 0);
/*      */     
/*  947 */     if (onNegXBorder) {
/*  948 */       this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY, chunkZ));
/*  949 */       if (onNegYBorder) {
/*  950 */         this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY - 1, chunkZ));
/*      */       }
/*  952 */       if (onNegZBorder) {
/*  953 */         this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY, chunkZ - 1));
/*      */       }
/*  955 */     } else if ((x & 0xF) == 15) {
/*  956 */       this.dirtyChunks.add(class_2338.method_10064(chunkX + 1, chunkY, chunkZ));
/*      */     } 
/*      */     
/*  959 */     if (onNegYBorder) {
/*  960 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY - 1, chunkZ));
/*  961 */       if (onNegZBorder) {
/*  962 */         this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY - 1, chunkZ - 1));
/*      */       }
/*  964 */     } else if ((y & 0xF) == 15) {
/*  965 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY + 1, chunkZ));
/*      */     } 
/*      */     
/*  968 */     if (onNegZBorder) {
/*  969 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ - 1));
/*  970 */     } else if ((z & 0xF) == 15) {
/*  971 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ + 1));
/*      */     } 
/*      */     
/*  974 */     this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ));
/*      */   }
/*      */   
/*      */   public void addBlock(class_2338 pos, class_2680 block) {
/*  978 */     addBlock(pos.method_10263(), pos.method_10264(), pos.method_10260(), block);
/*      */   }
/*      */   
/*      */   public void addBlockWithoutDirty(int x, int y, int z, class_2680 block) {
/*  982 */     Objects.requireNonNull(block);
/*      */     
/*  984 */     if (this.min == null) {
/*  985 */       this.min = new class_2338.class_2339(x, y, z);
/*      */     } else {
/*  987 */       if (x < this.min.method_10263()) this.min.method_33097(x); 
/*  988 */       if (y < this.min.method_10264()) this.min.method_33098(y); 
/*  989 */       if (z < this.min.method_10260()) this.min.method_33099(z);
/*      */     
/*      */     } 
/*  992 */     if (this.max == null) {
/*  993 */       this.max = new class_2338.class_2339(x, y, z);
/*      */     } else {
/*  995 */       if (x > this.max.method_10263()) this.max.method_33097(x); 
/*  996 */       if (y > this.max.method_10264()) this.max.method_33098(y); 
/*  997 */       if (z > this.max.method_10260()) this.max.method_33099(z);
/*      */     
/*      */     } 
/* 1000 */     class_2680 oldState = (class_2680)this.blockData.getAndPut(x, y, z, block);
/* 1001 */     if (oldState == null) this.count++; 
/*      */   }
/*      */   
/*      */   public void dirtyAll() {
/* 1005 */     LongIterator iterator = this.blockData.chunkKeySet().iterator();
/* 1006 */     while (iterator.hasNext()) {
/* 1007 */       long chunkPos = iterator.nextLong();
/* 1008 */       int chunkX = class_2338.method_10061(chunkPos);
/* 1009 */       int chunkY = class_2338.method_10071(chunkPos);
/* 1010 */       int chunkZ = class_2338.method_10083(chunkPos);
/*      */ 
/*      */ 
/*      */       
/* 1014 */       this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY, chunkZ));
/* 1015 */       this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY - 1, chunkZ));
/* 1016 */       this.dirtyChunks.add(class_2338.method_10064(chunkX - 1, chunkY, chunkZ - 1));
/* 1017 */       this.dirtyChunks.add(class_2338.method_10064(chunkX + 1, chunkY, chunkZ));
/* 1018 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY - 1, chunkZ));
/* 1019 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY - 1, chunkZ - 1));
/* 1020 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY + 1, chunkZ));
/* 1021 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ - 1));
/* 1022 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ + 1));
/* 1023 */       this.dirtyChunks.add(class_2338.method_10064(chunkX, chunkY, chunkZ));
/*      */     } 
/*      */   }
/*      */   
/*      */   public class_2680 getBlockStateOrDelegate(class_2338 blockPos, class_1937 level) {
/* 1028 */     class_2680 blockState = (class_2680)this.blockData.get(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260());
/* 1029 */     if (blockState != null) return blockState; 
/* 1030 */     return level.method_8320(blockPos);
/*      */   }
/*      */ 
/*      */   
/*      */   public float method_24852(class_2350 direction, boolean shaded) {
/* 1035 */     switch (direction) {
/*      */       case field_11033:
/* 1037 */         return 0.5F;
/*      */       
/*      */       case field_11036:
/* 1040 */         return 1.0F;
/*      */       case field_11043:
/*      */       case field_11035:
/* 1043 */         return 0.8F;
/*      */       case field_11039:
/*      */       case field_11034:
/* 1046 */         return 0.6F;
/*      */     } 
/*      */     
/* 1049 */     return 1.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public class_3568 method_22336() {
/* 1054 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   public int method_8314(class_1944 type, class_2338 pos) {
/* 1059 */     return 15;
/*      */   }
/*      */ 
/*      */   
/*      */   public int method_22335(class_2338 pos, int ambientDarkness) {
/* 1064 */     return 15;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_8311(class_2338 pos) {
/* 1069 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public class_2791 method_8402(int i, int j, class_2806 chunkStatus, boolean bl) {
/* 1075 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public int method_8624(class_2902.class_2903 types, int i, int j) {
/* 1080 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public int method_8594() {
/* 1085 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public class_4543 method_22385() {
/* 1090 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public int method_23752(class_2338 pos, class_6539 colorResolver) {
/* 1095 */     if (colorResolver == class_1163.field_5666)
/* 1096 */       return 4159204; 
/* 1097 */     if (colorResolver == class_1163.field_5665)
/* 1098 */       return class_1933.method_8377(0.800000011920929D, 0.4000000059604645D); 
/* 1099 */     if (colorResolver == class_1163.field_5664) {
/* 1100 */       return class_1926.method_8344(0.800000011920929D, 0.4000000059604645D);
/*      */     }
/* 1102 */     return 16777215;
/*      */   }
/*      */ 
/*      */   
/*      */   public class_6880<class_1959> method_22387(int i, int j, int k) {
/* 1107 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_8608() {
/* 1112 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public int method_8615() {
/* 1117 */     return 70;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1123 */   private static final class_2874 DUMMY_DIMENSION_TYPE = new class_2874(OptionalLong.empty(), true, false, false, true, 1.0D, true, false, -64, 384, 384, class_3481.field_25588, class_7134.field_37670, 0.0F, new class_2874.class_7512(false, true, (class_6017)class_6019.method_35017(0, 7), 0));
/*      */ 
/*      */ 
/*      */   
/*      */   public class_2874 method_8597() {
/* 1128 */     return DUMMY_DIMENSION_TYPE;
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public class_2586 method_8321(class_2338 pos) {
/* 1134 */     return null;
/*      */   }
/*      */   
/* 1137 */   private static final class_2680 AIR = class_2246.field_10124.method_9564(); private final EmptyChunkSource emptyChunkSource; private final class_5819 randomSource;
/*      */   
/*      */   public class_2680 getBlockStateOrNull(int x, int y, int z) {
/* 1140 */     return (class_2680)this.blockData.get(x, y, z);
/*      */   }
/*      */   
/*      */   public class_2680 getBlockStateOrAir(int x, int y, int z) {
/* 1144 */     class_2680 blockState = (class_2680)this.blockData.get(x, y, z);
/* 1145 */     if (blockState != null) return blockState; 
/* 1146 */     return AIR;
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   public class_2680 method_8320(class_2338 pos) {
/* 1151 */     class_2680 blockState = (class_2680)this.blockData.get(pos.method_10263(), pos.method_10264(), pos.method_10260());
/* 1152 */     if (blockState != null) return blockState; 
/* 1153 */     return AIR;
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   public class_3610 method_8316(class_2338 pos) {
/* 1158 */     return method_8320(pos).method_26227();
/*      */   }
/*      */ 
/*      */   
/*      */   public int method_31607() {
/* 1163 */     return this.min.method_10264();
/*      */   }
/*      */ 
/*      */   
/*      */   public int method_31605() {
/* 1168 */     return this.max.method_10264() - this.min.method_10264() + 1;
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   public class_5455 method_30349() {
/* 1173 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   public class_7699 method_45162() {
/* 1178 */     return class_7699.method_45397();
/*      */   }
/*      */ 
/*      */   
/*      */   public long method_39224() {
/* 1183 */     return 0L;
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   public class_6756<class_2248> method_8397() {
/* 1188 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   public class_6756<class_3611> method_8405() {
/* 1193 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   public class_5217 method_8401() {
/* 1198 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   @NotNull
/*      */   public class_1266 method_8404(class_2338 blockPos) {
/* 1203 */     return new class_1266(class_1267.field_5802, 0L, 0L, 0.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public MinecraftServer method_8503() {
/* 1209 */     return null;
/*      */   }
/*      */   
/* 1212 */   public ChunkedBlockRegion(boolean drawOutlineForNonBlockingMotion) { this.emptyChunkSource = new EmptyChunkSource((class_1922)this);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1219 */     this.randomSource = class_5819.method_43049(0L);
/*      */     this.drawOutlineForNonBlockingMotion = drawOutlineForNonBlockingMotion;
/*      */     this.blockData = new Position2ObjectMap(k -> new class_2680[4096]);
/*      */     this.packReloadIndex = staticPackReloadIndex; }
/* 1223 */   @NotNull public class_2802 method_8398() { return this.emptyChunkSource; } @NotNull public class_5819 method_8409() { return this.randomSource; }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void method_8396(@Nullable class_1657 player, class_2338 blockPos, class_3414 soundEvent, class_3419 soundSource, float f, float g) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void method_8406(class_2394 particleOptions, double d, double e, double f, double g, double h, double i) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void method_8444(@Nullable class_1657 player, int i, class_2338 blockPos, int j) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void method_32888(class_6880<class_5712> holder, class_243 vec3, class_5712.class_7397 context) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public class_2784 method_8621() {
/* 1255 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */   
/*      */   public List<class_1297> method_8333(@Nullable class_1297 entity, class_238 aABB, Predicate<? super class_1297> predicate) {
/* 1260 */     return List.of();
/*      */   }
/*      */ 
/*      */   
/*      */   public <T extends class_1297> List<T> method_18023(class_5575<class_1297, T> entityTypeTest, class_238 aABB, Predicate<? super T> predicate) {
/* 1265 */     return List.of();
/*      */   }
/*      */ 
/*      */   
/*      */   public List<? extends class_1657> method_18456() {
/* 1270 */     return List.of();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_16358(class_2338 blockPos, Predicate<class_2680> predicate) {
/* 1275 */     return predicate.test(method_8320(blockPos));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_35237(class_2338 blockPos, Predicate<class_3610> predicate) {
/* 1280 */     return predicate.test(method_8316(blockPos));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_30092(class_2338 blockPos, class_2680 blockState, int i, int j) {
/* 1285 */     addBlock(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260(), blockState);
/* 1286 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_8650(class_2338 blockPos, boolean bl) {
/* 1291 */     addBlock(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260(), AIR);
/* 1292 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_30093(class_2338 blockPos, boolean bl, @Nullable class_1297 entity, int i) {
/* 1297 */     addBlock(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260(), AIR);
/* 1298 */     return true;
/*      */   }
/*      */   
/*      */   public void method_64310(class_2338 blockPos, class_2248 block, int i) {}
/*      */   
/*      */   public void method_64312(class_2338 blockPos, class_3611 fluid, int i) {}
/*      */   
/*      */   public void method_64311(class_2338 blockPos, class_2248 block, int i, class_1953 tickPriority) {}
/*      */   
/*      */   public void method_64313(class_2338 blockPos, class_3611 fluid, int i, class_1953 tickPriority) {}
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\regions\ChunkedBlockRegion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */