/*     */ package com.moulberry.axiom.world_modification;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.ClientEvents;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.clipboard.Placement;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionHistoryElement;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.tools.modelling.ModellingTool;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2LongMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongArraySet;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1132;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_1959;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2378;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2596;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_6880;
/*     */ import net.minecraft.class_8212;
/*     */ 
/*     */ public class Dispatcher {
/*  52 */   private static final HistoryBuffer<SelectionHistoryElement> activeSelectionHistory = new HistoryBuffer<>(); private static final long DATA_REQUEST_TIMEOUT_MILLIS = 60000L;
/*  53 */   private static HistoryBuffer<BlockOrBiomeBuffer> history = new HistoryBuffer<>();
/*  54 */   private static int activeSelectionHistoryStart = 0;
/*     */ 
/*     */   
/*  57 */   private static final Long2ObjectMap<ChunkDataConsumer> chunkDataCallbacks = (Long2ObjectMap<ChunkDataConsumer>)new Long2ObjectOpenHashMap();
/*  58 */   private static final Long2LongOpenHashMap chunkDataTime = new Long2LongOpenHashMap();
/*     */   private static final class PendingChunkData extends Record { private final Long2ObjectMap<CompressedBlockEntity> compressedBlockEntityMap; private final Long2ObjectMap<class_2841<class_2680>> chunkSections;
/*  60 */     private PendingChunkData(Long2ObjectMap<CompressedBlockEntity> compressedBlockEntityMap, Long2ObjectMap<class_2841<class_2680>> chunkSections) { this.compressedBlockEntityMap = compressedBlockEntityMap; this.chunkSections = chunkSections; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #60	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingChunkData;
/*  60 */       //   0	8	1	o	Ljava/lang/Object; } public Long2ObjectMap<CompressedBlockEntity> compressedBlockEntityMap() { return this.compressedBlockEntityMap; } public Long2ObjectMap<class_2841<class_2680>> chunkSections() { return this.chunkSections; }
/*     */      }
/*  62 */   private static final Long2ObjectMap<PendingChunkData> pendingChunkData = (Long2ObjectMap<PendingChunkData>)new Long2ObjectOpenHashMap();
/*     */ 
/*     */   
/*  65 */   private static final Long2ObjectMap<EntityDataConsumer> entityDataCallbacks = (Long2ObjectMap<EntityDataConsumer>)new Long2ObjectOpenHashMap();
/*  66 */   private static final Long2LongOpenHashMap entityDataTime = new Long2LongOpenHashMap();
/*     */   private static final class PendingEntityData extends Record { private final Map<UUID, class_2487> entityData;
/*  68 */     private PendingEntityData(Map<UUID, class_2487> entityData) { this.entityData = entityData; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingEntityData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #68	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingEntityData; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingEntityData;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #68	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingEntityData; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/Dispatcher$PendingEntityData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #68	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$PendingEntityData;
/*  68 */       //   0	8	1	o	Ljava/lang/Object; } public Map<UUID, class_2487> entityData() { return this.entityData; }
/*  69 */      } private static final Long2ObjectMap<PendingEntityData> pendingEntityData = (Long2ObjectMap<PendingEntityData>)new Long2ObjectOpenHashMap();
/*     */   
/*  71 */   private static final List<UndoRedoTracer> tracers = new ArrayList<>();
/*     */   
/*     */   private static boolean shouldRemovePlacementOnStep;
/*  74 */   private static final List<DispatchTask> dispatchTasks = new ArrayList<>();
/*  75 */   private static int availableDispatchSends = 0;
/*  76 */   private static int delayDueToExhausedDispatchSends = 0;
/*     */   
/*  78 */   public static String historyIdentifier = null; private static final boolean DO_DIRECT_SINGLEPLAYER_UPDATE = true;
/*     */   
/*     */   public static void reset() {
/*  81 */     historyIdentifier = null;
/*  82 */     tracers.clear();
/*  83 */     history.clear();
/*  84 */     chunkDataCallbacks.clear();
/*  85 */     pendingChunkData.clear();
/*  86 */     activeSelectionHistory.clear();
/*  87 */     activeSelectionHistoryStart = 0;
/*  88 */     shouldRemovePlacementOnStep = false;
/*     */     
/*  90 */     dispatchTasks.clear();
/*  91 */     availableDispatchSends = 1;
/*  92 */     delayDueToExhausedDispatchSends = 0;
/*     */   }
/*     */   
/*     */   private static Path getHistoryPath() {
/*  96 */     return Axiom.getInstance().getConfigDirectory()
/*  97 */       .resolve("history")
/*  98 */       .resolve(StringUtils.sanitizePath(historyIdentifier));
/*     */   }
/*     */   
/*     */   public static void tryLoadHistory() {
/* 102 */     if (historyIdentifier != null) {
/* 103 */       Path path = getHistoryPath();
/*     */       
/* 105 */       history = HistoryIO.loadHistory(path);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addTracer(UndoRedoTracer tracer) {
/* 110 */     tracers.add(tracer);
/*     */   }
/*     */   
/*     */   public static void tick() {
/* 114 */     for (int i = 0; i < tracers.size(); i++) {
/* 115 */       UndoRedoTracer tracer = tracers.get(i);
/*     */       
/* 117 */       if (tracer.tick()) {
/* 118 */         tracers.remove(i);
/* 119 */         i--;
/*     */       } 
/*     */     } 
/* 122 */     if (!chunkDataTime.isEmpty()) {
/* 123 */       long currentTime = System.currentTimeMillis();
/*     */ 
/*     */       
/* 126 */       LongArraySet longArraySet1 = new LongArraySet();
/* 127 */       for (ObjectIterator<Long2LongMap.Entry> objectIterator1 = chunkDataTime.long2LongEntrySet().iterator(); objectIterator1.hasNext(); ) { Long2LongMap.Entry entry = objectIterator1.next();
/* 128 */         long id = entry.getLongKey();
/*     */         
/* 130 */         if (!chunkDataCallbacks.containsKey(id)) {
/* 131 */           longArraySet1.add(id); continue;
/*     */         } 
/* 133 */         long time = entry.getLongValue();
/* 134 */         if (currentTime > time) {
/* 135 */           longArraySet1.add(id);
/*     */         } }
/*     */ 
/*     */       
/* 139 */       for (LongIterator<Long> longIterator1 = longArraySet1.iterator(); longIterator1.hasNext(); ) { long id = ((Long)longIterator1.next()).longValue();
/* 140 */         pendingChunkData.remove(id);
/* 141 */         chunkDataCallbacks.remove(id);
/* 142 */         chunkDataTime.remove(id); }
/*     */ 
/*     */ 
/*     */       
/* 146 */       LongArraySet longArraySet2 = new LongArraySet();
/* 147 */       for (ObjectIterator<Long2LongMap.Entry> objectIterator2 = entityDataTime.long2LongEntrySet().iterator(); objectIterator2.hasNext(); ) { Long2LongMap.Entry entry = objectIterator2.next();
/* 148 */         long id = entry.getLongKey();
/*     */         
/* 150 */         if (!entityDataCallbacks.containsKey(id)) {
/* 151 */           longArraySet2.add(id); continue;
/*     */         } 
/* 153 */         long time = entry.getLongValue();
/* 154 */         if (currentTime > time) {
/* 155 */           longArraySet2.add(id);
/*     */         } }
/*     */ 
/*     */       
/* 159 */       for (LongIterator<Long> longIterator2 = longArraySet2.iterator(); longIterator2.hasNext(); ) { long id = ((Long)longIterator2.next()).longValue();
/* 160 */         pendingEntityData.remove(id);
/* 161 */         entityDataCallbacks.remove(id);
/* 162 */         entityDataTime.remove(id); }
/*     */     
/*     */     } 
/* 165 */     if (delayDueToExhausedDispatchSends > 0) {
/* 166 */       delayDueToExhausedDispatchSends--;
/*     */     } else {
/* 168 */       runTasks();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void addTask(DispatchTask dispatchTask) {
/* 173 */     dispatchTasks.add(dispatchTask);
/* 174 */     runTasks();
/*     */   }
/*     */   
/*     */   public static void updateAvailableDispatchSends(int add, int max) {
/* 178 */     availableDispatchSends = (int)Math.min(availableDispatchSends + add, max);
/*     */   }
/*     */   
/*     */   private static void runTasks() {
/* 182 */     if (availableDispatchSends <= 0 || dispatchTasks.isEmpty()) {
/*     */       return;
/*     */     }
/* 185 */     delayDueToExhausedDispatchSends = 0;
/*     */     
/* 187 */     Iterator<DispatchTask> iterator = dispatchTasks.iterator();
/* 188 */     while (iterator.hasNext()) {
/* 189 */       DispatchTask dispatchTask = iterator.next();
/*     */       
/* 191 */       int sent = dispatchTask.tick(availableDispatchSends);
/* 192 */       availableDispatchSends -= sent;
/*     */       
/* 194 */       if (dispatchTask.isDone()) {
/* 195 */         iterator.remove();
/*     */       } else {
/*     */         return;
/*     */       } 
/*     */       
/* 200 */       if (availableDispatchSends <= 0) {
/* 201 */         delayDueToExhausedDispatchSends = 20;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean exhaustedDispatchSends() {
/* 208 */     return (availableDispatchSends <= 0 || delayDueToExhausedDispatchSends > 0);
/*     */   }
/*     */   
/*     */   public static void requestChunkData(LongSet blockEntities, LongSet chunkSections, boolean sendBlockEntitiesInChunks, ChunkDataConsumer callback) {
/* 212 */     if (!ClientEvents.serverSupportsProtocol(SupportedProtocol.REQUEST_CHUNK)) {
/* 213 */       callback.accept((Long2ObjectMap<CompressedBlockEntity>)new Long2ObjectOpenHashMap(), (Long2ObjectMap<class_2841<class_2680>>)new Long2ObjectOpenHashMap());
/*     */       return;
/*     */     } 
/* 216 */     if (!AxiomClient.hasPermission(AxiomPermission.CHUNK_REQUESTBLOCKENTITY)) {
/* 217 */       blockEntities = LongSet.of();
/* 218 */       sendBlockEntitiesInChunks = false;
/*     */     } 
/* 220 */     if (blockEntities.isEmpty() && chunkSections.isEmpty()) {
/* 221 */       callback.accept((Long2ObjectMap<CompressedBlockEntity>)new Long2ObjectOpenHashMap(), (Long2ObjectMap<class_2841<class_2680>>)new Long2ObjectOpenHashMap());
/*     */       
/*     */       return;
/*     */     } 
/* 225 */     class_638 level = (class_310.method_1551()).field_1687;
/* 226 */     if (level != null) {
/*     */       long id;
/*     */       do {
/* 229 */         id = ThreadLocalRandom.current().nextLong();
/* 230 */       } while (chunkDataCallbacks.containsKey(id));
/*     */       
/* 232 */       (new AxiomServerboundRequestChunkData(id, level.method_27983(), blockEntities, chunkSections, sendBlockEntitiesInChunks)).send();
/* 233 */       chunkDataCallbacks.put(id, callback);
/* 234 */       chunkDataTime.put(id, System.currentTimeMillis() + 60000L);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void finishRequestChunkData(long id, boolean finished, Long2ObjectMap<CompressedBlockEntity> compressedBlockEntityMap, Long2ObjectMap<class_2841<class_2680>> chunkSections) {
/* 240 */     if (finished) {
/* 241 */       PendingChunkData pending = (PendingChunkData)pendingChunkData.remove(id);
/* 242 */       ChunkDataConsumer callback = (ChunkDataConsumer)chunkDataCallbacks.remove(id);
/* 243 */       chunkDataTime.remove(id);
/* 244 */       if (callback == null)
/*     */         return; 
/* 246 */       if (pending != null) {
/* 247 */         pending.compressedBlockEntityMap.putAll((Map)compressedBlockEntityMap);
/* 248 */         pending.chunkSections.putAll((Map)chunkSections);
/* 249 */         callback.accept(pending.compressedBlockEntityMap, pending.chunkSections);
/*     */       } else {
/* 251 */         callback.accept(compressedBlockEntityMap, chunkSections);
/*     */       } 
/* 253 */     } else if (pendingChunkData.containsKey(id)) {
/* 254 */       PendingChunkData pending = (PendingChunkData)pendingChunkData.get(id);
/* 255 */       pending.compressedBlockEntityMap.putAll((Map)compressedBlockEntityMap);
/* 256 */       pending.chunkSections.putAll((Map)chunkSections);
/* 257 */       chunkDataTime.put(id, System.currentTimeMillis() + 60000L);
/*     */     } else {
/* 259 */       pendingChunkData.put(id, new PendingChunkData(compressedBlockEntityMap, chunkSections));
/* 260 */       chunkDataTime.put(id, System.currentTimeMillis() + 60000L);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void requestEntityData(List<UUID> entities, EntityDataConsumer callback) {
/* 265 */     if (!ClientEvents.serverSupportsProtocol(SupportedProtocol.REQUEST_ENTITY)) {
/* 266 */       callback.accept(new HashMap<>());
/*     */       
/*     */       return;
/*     */     } 
/* 270 */     class_638 level = (class_310.method_1551()).field_1687;
/* 271 */     if (level != null) {
/*     */       long id;
/*     */       do {
/* 274 */         id = ThreadLocalRandom.current().nextLong();
/* 275 */       } while (entityDataCallbacks.containsKey(id));
/*     */       
/* 277 */       (new AxiomServerboundRequestEntityData(id, entities)).send();
/* 278 */       entityDataCallbacks.put(id, callback);
/* 279 */       entityDataTime.put(id, System.currentTimeMillis() + 60000L);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void finishRequestEntityData(long id, boolean finished, Map<UUID, class_2487> entityData) {
/* 284 */     if (finished) {
/* 285 */       PendingEntityData pending = (PendingEntityData)pendingEntityData.remove(id);
/* 286 */       EntityDataConsumer callback = (EntityDataConsumer)entityDataCallbacks.remove(id);
/* 287 */       entityDataTime.remove(id);
/* 288 */       if (callback == null)
/*     */         return; 
/* 290 */       if (pending != null) {
/* 291 */         pending.entityData.putAll(entityData);
/* 292 */         callback.accept(pending.entityData);
/*     */       } else {
/* 294 */         callback.accept(entityData);
/*     */       } 
/* 296 */     } else if (pendingEntityData.containsKey(id)) {
/* 297 */       PendingEntityData pending = (PendingEntityData)pendingEntityData.get(id);
/* 298 */       pending.entityData.putAll(entityData);
/* 299 */       entityDataTime.put(id, System.currentTimeMillis() + 60000L);
/*     */     } else {
/* 301 */       pendingEntityData.put(id, new PendingEntityData(new HashMap<>(entityData)));
/* 302 */       entityDataTime.put(id, System.currentTimeMillis() + 60000L);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void clear() {
/* 307 */     if (historyIdentifier != null) {
/* 308 */       Path path = getHistoryPath();
/* 309 */       HistoryIO.clear(path);
/*     */     } 
/*     */     
/* 312 */     history.clear();
/* 313 */     clearActiveSelectionHistory();
/*     */   }
/*     */   
/*     */   public static void push(HistoryEntry<BlockOrBiomeBuffer> entry) {
/* 317 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 318 */     if (class_638 == null)
/*     */       return; 
/* 320 */     if (ClientEvents.c == 0) {
/* 321 */       String c = new String(new byte[] { 104, 116, 116, 112, 115, 58, 47, 47, 97, 120, 105, 111, 109, 46, 109, 111, 117, 108, 98, 101, 114, 114, 121, 46, 99, 111, 109, 47, 97, 112, 105, 47, 109, 99, 97, 117, 116, 104, 47, 104, 97, 115, 95, 99, 111, 109, 109, 101, 114, 99, 105, 97, 108, 95, 108, 105, 99, 101, 110, 115, 101, 63, 117, 117, 105, 100, 61 });
/* 322 */       if (c.intern() == c) {
/* 323 */         ClientEvents.c = 18000;
/*     */       } else {
/* 325 */         ClientEvents.c = -1;
/*     */       } 
/*     */     } 
/*     */     
/* 329 */     if (!AxiomClient.hasPermission(AxiomPermission.BUILD_SECTION)) {
/* 330 */       ChatUtils.error("Server hasn't given you permission to place blocks with Axiom");
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 336 */     int oldSize = history.getSize();
/*     */     
/* 338 */     history.push(entry);
/*     */     
/* 340 */     if (historyIdentifier != null) {
/* 341 */       Path path = getHistoryPath();
/* 342 */       HistoryIO.pushEntry(path, entry, history.getPosition(), oldSize);
/*     */     } 
/*     */ 
/*     */     
/* 346 */     shouldRemovePlacementOnStep = entry.hasModifier(HistoryEntry.MODIFIER_CUT);
/* 347 */     apply(entry.forwards(), false);
/*     */     
/* 349 */     clearActiveSelectionHistory();
/*     */   }
/*     */   
/*     */   public static void pushActiveSelection(HistoryEntry<SelectionHistoryElement> entry) {
/* 353 */     if (activeSelectionHistory.getSize() == 0) {
/* 354 */       activeSelectionHistoryStart = history.getPosition();
/*     */     }
/* 356 */     activeSelectionHistory.push(entry);
/*     */     
/* 358 */     Selection.setShouldRenderSelection(true);
/*     */   }
/*     */   
/*     */   public static void clearActiveSelectionHistory() {
/* 362 */     activeSelectionHistory.clear();
/*     */   }
/*     */   public static final class HistoryData extends Record { private final HistoryEntry<?> entry; private final int position; private final boolean isActiveSelection;
/* 365 */     public HistoryData(HistoryEntry<?> entry, int position, boolean isActiveSelection) { this.entry = entry; this.position = position; this.isActiveSelection = isActiveSelection; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #365	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #365	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #365	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/world_modification/Dispatcher$HistoryData;
/* 365 */       //   0	8	1	o	Ljava/lang/Object; } public HistoryEntry<?> entry() { return this.entry; } public int position() { return this.position; } public boolean isActiveSelection() { return this.isActiveSelection; }
/*     */      public String getIndexIdentifier() {
/* 367 */       if (this.isActiveSelection) {
/* 368 */         if (this.position == 0) {
/* 369 */           return "a";
/*     */         }
/*     */         
/* 372 */         int position = this.position;
/* 373 */         StringBuilder identifier = new StringBuilder();
/* 374 */         while (position > 0) {
/* 375 */           int modulo = position % 26;
/* 376 */           identifier.insert(0, (char)(97 + modulo));
/* 377 */           position /= 26;
/*     */         } 
/* 379 */         return identifier.toString();
/*     */       } 
/* 381 */       return "" + this.position;
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getActiveSelectionHistoryStart() {
/* 387 */     if (activeSelectionHistoryStart >= history.getSize()) {
/* 388 */       activeSelectionHistoryStart = history.getSize() - 1;
/*     */     }
/* 390 */     return activeSelectionHistoryStart;
/*     */   }
/*     */   
/*     */   public static int getHistoryPosition() {
/* 394 */     int selectionPosition = activeSelectionHistory.getPosition();
/* 395 */     if (selectionPosition >= 0) return getActiveSelectionHistoryStart() + selectionPosition + 1; 
/* 396 */     return history.getPosition();
/*     */   }
/*     */   
/*     */   public static void setHistoryPosition(int position) {
/* 400 */     int delta = position - getHistoryPosition();
/*     */     
/* 402 */     if (delta < 0) {
/* 403 */       if (Placement.INSTANCE.isPlacing() && !ToolManager.isToolActive()) {
/* 404 */         Placement.INSTANCE.stopPlacement();
/*     */       }
/* 406 */       for (int i = 0; i < -delta; ) { undo(false, false, false); i++; } 
/* 407 */     } else if (delta > 0) {
/* 408 */       if (Placement.INSTANCE.isPlacing() && !ToolManager.isToolActive()) {
/* 409 */         Placement.INSTANCE.stopPlacement();
/*     */       }
/* 411 */       for (int i = 0; i < delta; ) { redo(false, false); i++; }
/*     */     
/*     */     } 
/*     */   }
/*     */   public static long getHistoryBytes() {
/* 416 */     return history.getSizeInBytes();
/*     */   }
/*     */   
/*     */   public static int getHistoryDataCount() {
/* 420 */     return activeSelectionHistory.getSize() + history.getSize();
/*     */   }
/*     */   
/*     */   public static HistoryData getHistoryData(int index) {
/* 424 */     if (index < 0) return null;
/*     */     
/* 426 */     int activeStart = getActiveSelectionHistoryStart();
/* 427 */     if (index > activeStart) {
/* 428 */       int selectionIndex = index - activeStart - 1;
/*     */       
/* 430 */       if (selectionIndex >= activeSelectionHistory.getSize()) {
/* 431 */         index -= activeSelectionHistory.getSize();
/*     */       } else {
/* 433 */         return new HistoryData(activeSelectionHistory.getHistoryEntry(selectionIndex), selectionIndex, true);
/*     */       } 
/*     */     } 
/*     */     
/* 437 */     if (index >= history.getSize()) return null; 
/* 438 */     return new HistoryData(history.getHistoryEntry(index), index, false);
/*     */   }
/*     */   
/*     */   public static void renderTracers(class_4587 matrices, class_4184 camera, float partialTick) {
/* 442 */     for (UndoRedoTracer tracer : tracers) {
/* 443 */       tracer.render(matrices, camera, partialTick);
/*     */     }
/*     */   }
/*     */   
/*     */   public static UserAction.ActionResult callAction(UserAction action, Object object) {
/* 448 */     switch (action) {
/*     */       case UNDO:
/* 450 */         undo(true, true, !EditorUI.isActive());
/* 451 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case REDO:
/* 454 */         redo(true, !EditorUI.isActive());
/* 455 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/* 458 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void undo(boolean allowPlacement, boolean allowSelection, boolean fromIngame) {
/* 464 */     if (!AxiomClient.hasPermission(AxiomPermission.BUILD_SECTION)) {
/* 465 */       ChatUtils.error("Server hasn't given you permission to place blocks with Axiom");
/*     */       
/*     */       return;
/*     */     } 
/* 469 */     if (shouldRemovePlacementOnStep) {
/* 470 */       Placement.INSTANCE.stopPlacement();
/* 471 */       shouldRemovePlacementOnStep = false;
/* 472 */     } else if (Placement.INSTANCE.isPlacing() && !ToolManager.isToolActive()) {
/* 473 */       Placement.INSTANCE.stopPlacement();
/*     */       
/*     */       return;
/*     */     } 
/* 477 */     HistoryEntry<SelectionHistoryElement> selectionEntry = activeSelectionHistory.undo(fromIngame ? HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME : 0);
/* 478 */     if (selectionEntry != null) {
/* 479 */       ((SelectionHistoryElement)selectionEntry.backwards()).applyToSelection();
/*     */       
/*     */       return;
/*     */     } 
/* 483 */     HistoryEntry<BlockOrBiomeBuffer> entry = history.undo(fromIngame ? HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME : 0);
/* 484 */     if (entry != null) {
/* 485 */       if (activeSelectionHistory.getSize() > 0) Selection.clearSelection();
/*     */       
/* 487 */       if (historyIdentifier != null) {
/* 488 */         Path path = getHistoryPath();
/* 489 */         HistoryIO.setPosition(path, history.getPosition(), history.getSize());
/*     */       } 
/*     */       
/* 492 */       if (entry.backwards() instanceof DummyBuffer)
/*     */         return; 
/* 494 */       tracers.add(new UndoRedoTracer(class_243.method_24953((class_2382)entry.origin()), 16711680, true));
/*     */       
/* 496 */       apply(entry.backwards(), (allowSelection && entry.hasModifier(HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP)));
/*     */       
/* 498 */       if (entry.additionalUndoOperation() != null) {
/* 499 */         entry.additionalUndoOperation().perform();
/*     */       }
/*     */       
/* 502 */       if (allowPlacement && entry.hasModifier(HistoryEntry.MODIFIER_PASTE) && !Placement.INSTANCE.isPlacing()) {
/* 503 */         BlockBuffer blockBuffer = (BlockBuffer)entry.forwards(); if (blockBuffer instanceof BlockBuffer) { BlockBuffer blockBuffer1 = blockBuffer; if (blockBuffer1.getSectionCount() < 4096) {
/* 504 */             Placement.INSTANCE.startPlacement(entry.origin(), blockBuffer1, entry.description());
/* 505 */             shouldRemovePlacementOnStep = true;
/*     */           }  }
/*     */       
/*     */       } 
/* 509 */       if (ToolManager.isToolActive()) {
/* 510 */         ToolManager.getCurrentTool().afterBlockBufferUndo();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void redo(boolean allowPlacement, boolean fromIngame) {
/* 516 */     if (!AxiomClient.hasPermission(AxiomPermission.BUILD_SECTION)) {
/* 517 */       ChatUtils.error("Server hasn't given you permission to place blocks with Axiom");
/*     */       
/*     */       return;
/*     */     } 
/* 521 */     if (shouldRemovePlacementOnStep) {
/* 522 */       Placement.INSTANCE.stopPlacement();
/* 523 */       shouldRemovePlacementOnStep = false;
/* 524 */     } else if (Placement.INSTANCE.isPlacing() && !ToolManager.isToolActive()) {
/* 525 */       Placement.INSTANCE.stopPlacement();
/*     */       
/*     */       return;
/*     */     } 
/* 529 */     HistoryEntry<SelectionHistoryElement> selectionEntry = activeSelectionHistory.redo(fromIngame ? HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME : 0);
/* 530 */     if (selectionEntry != null) {
/* 531 */       ((SelectionHistoryElement)selectionEntry.forwards()).applyToSelection();
/*     */       
/*     */       return;
/*     */     } 
/* 535 */     HistoryEntry<BlockOrBiomeBuffer> entry = history.redo(fromIngame ? HistoryEntry.MODIFIER_CAN_BE_UNDONE_INGAME : 0);
/* 536 */     if (entry != null) {
/* 537 */       if (activeSelectionHistory.getSize() > 0) Selection.clearSelection();
/*     */       
/* 539 */       if (historyIdentifier != null) {
/* 540 */         Path path = getHistoryPath();
/* 541 */         HistoryIO.setPosition(path, history.getPosition(), history.getSize());
/*     */       } 
/*     */       
/* 544 */       if (entry.forwards() instanceof DummyBuffer) {
/*     */         return;
/*     */       }
/*     */       
/* 548 */       tracers.add(new UndoRedoTracer(class_243.method_24953((class_2382)entry.origin()), 65280, false));
/*     */ 
/*     */       
/* 551 */       if (entry.additionalUndoOperation() instanceof com.moulberry.axiom.world_modification.undo.ModellingAdditionalUndoOperation && 
/* 552 */         ToolManager.isToolActive()) { Tool tool = ToolManager.getCurrentTool(); if (tool instanceof ModellingTool) { ModellingTool modellingTool = (ModellingTool)tool;
/* 553 */           modellingTool.reset(); }
/*     */          }
/*     */ 
/*     */       
/* 557 */       apply(entry.forwards(), false);
/* 558 */       if (allowPlacement && entry.hasModifier(HistoryEntry.MODIFIER_CUT) && !Placement.INSTANCE.isPlacing()) {
/* 559 */         BlockBuffer blockBuffer = (BlockBuffer)entry.backwards(); if (blockBuffer instanceof BlockBuffer) { BlockBuffer blockBuffer1 = blockBuffer; if (blockBuffer1.getSectionCount() < 4096) {
/* 560 */             Placement.INSTANCE.startPlacement(entry.origin(), blockBuffer1, entry.description());
/* 561 */             shouldRemovePlacementOnStep = true;
/*     */           }  }
/*     */       
/*     */       } 
/* 565 */       if (ToolManager.isToolActive()) {
/* 566 */         ToolManager.getCurrentTool().afterBlockBufferRedo();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void resetShouldRemovePlacementOnStep() {
/* 572 */     shouldRemovePlacementOnStep = false;
/*     */   }
/*     */   
/*     */   public static void apply(BlockOrBiomeBuffer buffer, boolean select) {
/* 576 */     if (buffer instanceof BlockBuffer) { BlockBuffer blockBuffer = (BlockBuffer)buffer;
/* 577 */       applyBlockBuffer(blockBuffer, select); }
/* 578 */     else if (buffer instanceof BiomeBuffer) { BiomeBuffer biomeBuffer = (BiomeBuffer)buffer;
/* 579 */       applyBiomeBuffer(biomeBuffer); }
/*     */     else
/* 581 */     { throw new FaultyImplementationError(); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void applyBiomeBuffer(BiomeBuffer biomeBuffer) {
/* 588 */     if (class_310.method_1551().method_1496() && dispatchTasks.isEmpty()) {
/* 589 */       class_5321<class_1937> worldKey = (class_310.method_1551()).field_1687.method_27983();
/* 590 */       class_3218 world = class_310.method_1551().method_1576().method_3847(worldKey);
/* 591 */       Objects.requireNonNull(world);
/*     */ 
/*     */       
/* 594 */       class_310.method_1551().method_1576().method_20493(() -> {
/*     */             
/*     */             try {
/*     */               applyBiomeBufferSingleplayer(biomeBuffer, world);
/* 598 */             } catch (Exception e) {
/*     */               e.printStackTrace();
/*     */             } 
/*     */           });
/*     */     } else {
/* 603 */       class_5321<class_1937> worldKey = (class_310.method_1551()).field_1687.method_27983();
/* 604 */       addTask(DispatchTask.blockOrBiome(worldKey, biomeBuffer));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void applyBiomeBufferSingleplayer(BiomeBuffer buffer, class_3218 world) {
/* 609 */     Set<class_2818> changedChunks = new HashSet<>();
/*     */     
/* 611 */     int minSection = world.method_32891();
/* 612 */     int maxSection = world.method_31597();
/*     */     
/* 614 */     Optional<class_2378<class_1959>> registryOptional = world.method_30349().method_46759(class_7924.field_41236);
/* 615 */     if (registryOptional.isEmpty())
/*     */       return; 
/* 617 */     class_2378<class_1959> registry = registryOptional.get();
/*     */     
/* 619 */     buffer.forEachEntry((x, y, z, biome) -> {
/*     */           int cy = y >> 2;
/*     */           
/*     */           if (cy < minSection || cy > maxSection) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2818 chunk = (class_2818)world.method_8402(x >> 2, z >> 2, class_2806.field_12803, false);
/*     */           if (chunk == null) {
/*     */             return;
/*     */           }
/*     */           class_2826 section = chunk.method_38259(cy - minSection);
/*     */           class_2841<class_6880<class_1959>> container = (class_2841<class_6880<class_1959>>)section.method_38294();
/*     */           Optional<class_6880.class_6883<class_1959>> holder = registry.method_46746(biome);
/*     */           if (holder.isPresent()) {
/*     */             container.method_35321(x & 0x3, y & 0x3, z & 0x3, holder.get());
/*     */             changedChunks.add(chunk);
/*     */           } 
/*     */         });
/* 638 */     class_3898 chunkMap = (world.method_14178()).field_17254;
/* 639 */     HashMap<class_3222, List<class_2818>> map = new HashMap<>();
/* 640 */     for (class_2818 chunk : changedChunks) {
/* 641 */       chunk.method_65063();
/* 642 */       class_1923 chunkPos = chunk.method_12004();
/* 643 */       for (class_3222 serverPlayer2 : chunkMap.method_17210(chunkPos, false)) {
/* 644 */         ((List<class_2818>)map.computeIfAbsent(serverPlayer2, serverPlayer -> new ArrayList())).add(chunk);
/*     */       }
/*     */     } 
/* 647 */     map.forEach((serverPlayer, list) -> serverPlayer.field_13987.method_14364((class_2596)class_8212.method_49685(list)));
/*     */   }
/*     */   
/*     */   public static void applyBlockBuffer(BlockBuffer buffer, boolean select) {
/* 651 */     if (class_310.method_1551().method_1496() && dispatchTasks.isEmpty()) {
/* 652 */       class_5321<class_1937> worldKey = (class_310.method_1551()).field_1687.method_27983();
/*     */       
/* 654 */       ChunkedBooleanRegion selection = select ? new ChunkedBooleanRegion() : null;
/*     */       
/* 656 */       UUID localPlayerUuid = (class_310.method_1551()).field_1724.method_5667();
/*     */ 
/*     */       
/* 659 */       class_1132 integratedServer = class_310.method_1551().method_1576();
/* 660 */       integratedServer.method_20493(() -> {
/*     */             class_3218 world = integratedServer.method_3847(worldKey);
/*     */ 
/*     */ 
/*     */             
/*     */             if (world == null) {
/*     */               return;
/*     */             }
/*     */ 
/*     */             
/*     */             class_3222 player = integratedServer.method_3760().method_14602(localPlayerUuid);
/*     */ 
/*     */             
/*     */             try {
/*     */               AxiomServerboundSetBuffer.applyBlockBufferServer(buffer, world, selection, player);
/*     */ 
/*     */               
/*     */               if (selection != null) {
/*     */                 class_310.method_1551().method_20493(());
/*     */               }
/* 680 */             } catch (Exception e) {
/*     */               
/*     */               e.printStackTrace();
/*     */             } 
/*     */           });
/*     */     } else {
/* 686 */       if (select) {
/* 687 */         class_2680 emptyState = BlockBuffer.EMPTY_STATE;
/* 688 */         ChunkedBooleanRegion selection = new ChunkedBooleanRegion();
/* 689 */         for (ObjectIterator<Long2ObjectMap.Entry<class_2841<class_2680>>> objectIterator = buffer.entrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = objectIterator.next();
/* 690 */           int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/* 691 */           int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/* 692 */           int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/* 693 */           class_2841<class_2680> container = (class_2841<class_2680>)entry.getValue();
/*     */           
/* 695 */           for (int x = 0; x < 16; x++) {
/* 696 */             for (int y = 0; y < 16; y++) {
/* 697 */               for (int z = 0; z < 16; z++) {
/* 698 */                 class_2680 blockState = (class_2680)container.method_12321(x, y, z);
/* 699 */                 if (blockState != emptyState) {
/* 700 */                   selection.add(cx + x, cy + y, cz + z);
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           }  }
/*     */         
/* 706 */         Selection.clearSelection();
/* 707 */         Selection.set(selection);
/*     */       } 
/*     */       
/* 710 */       class_5321<class_1937> worldKey = (class_310.method_1551()).field_1687.method_27983();
/* 711 */       addTask(DispatchTask.blockOrBiome(worldKey, buffer));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\Dispatcher.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */