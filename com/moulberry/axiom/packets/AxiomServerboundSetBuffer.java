/*     */ package com.moulberry.axiom.packets;
/*     */ import com.moulberry.axiom.AxiomServer;
/*     */ import com.moulberry.axiom.hooks.ServerLevelExt;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.world_modification.BiomeBuffer;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.BlockOrBiomeBuffer;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_1923;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_1959;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2343;
/*     */ import net.minecraft.class_2378;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2596;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_2902;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3218;
/*     */ import net.minecraft.class_3222;
/*     */ import net.minecraft.class_3898;
/*     */ import net.minecraft.class_4158;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_6880;
/*     */ import net.minecraft.class_7477;
/*     */ import net.minecraft.class_7924;
/*     */ import net.minecraft.class_8212;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AxiomServerboundSetBuffer implements AxiomServerboundPacket {
/*  50 */   public static final class_2960 IDENTIFIER = class_2960.method_60654("axiom:set_buffer");
/*     */   
/*     */   private final class_5321<class_1937> world;
/*     */   private final BlockOrBiomeBuffer buffer;
/*     */   private final int clientAvailableDispatchSends;
/*     */   private final class_2540 rawByteBuf;
/*     */   private final int rawByteBufReaderIndex;
/*     */   
/*     */   public AxiomServerboundSetBuffer(class_5321<class_1937> world, BlockOrBiomeBuffer buffer, int clientAvailableDispatchSends) {
/*  59 */     this.world = world;
/*  60 */     this.buffer = buffer;
/*  61 */     this.clientAvailableDispatchSends = clientAvailableDispatchSends;
/*  62 */     this.rawByteBuf = null;
/*  63 */     this.rawByteBufReaderIndex = 0;
/*     */   }
/*     */   
/*     */   public AxiomServerboundSetBuffer(class_2540 friendlyByteBuf) {
/*  67 */     this.world = null;
/*  68 */     this.buffer = null;
/*  69 */     this.clientAvailableDispatchSends = Integer.MAX_VALUE;
/*  70 */     this.rawByteBuf = friendlyByteBuf;
/*  71 */     this.rawByteBufReaderIndex = friendlyByteBuf.readerIndex();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_2960 id() {
/*  76 */     return IDENTIFIER;
/*     */   }
/*     */   public static AxiomServerboundSetBuffer read(class_2540 friendlyByteBuf) {
/*     */     BiomeBuffer biomeBuffer;
/*  80 */     class_5321<class_1937> world = friendlyByteBuf.method_44112(class_7924.field_41223);
/*  81 */     friendlyByteBuf.method_10790();
/*     */ 
/*     */ 
/*     */     
/*  85 */     byte type = friendlyByteBuf.readByte();
/*  86 */     if (type == 0) {
/*  87 */       BlockBuffer blockBuffer = BlockBuffer.loadRaw(friendlyByteBuf);
/*  88 */     } else if (type == 1) {
/*  89 */       biomeBuffer = BiomeBuffer.load(friendlyByteBuf);
/*     */     } else {
/*  91 */       throw new RuntimeException("Unknown buffer type: " + type);
/*     */     } 
/*     */     
/*  94 */     int clientAvailableDispatchSends = friendlyByteBuf.method_10816();
/*     */     
/*  96 */     return new AxiomServerboundSetBuffer(world, (BlockOrBiomeBuffer)biomeBuffer, clientAvailableDispatchSends);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(class_2540 friendlyByteBuf) {
/* 101 */     if (this.rawByteBuf != null) {
/* 102 */       this.rawByteBuf.method_52988(this.rawByteBufReaderIndex);
/* 103 */       friendlyByteBuf.method_52975((ByteBuf)this.rawByteBuf);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 108 */       throw new class_2548(new RuntimeException("Not a serializable AxiomServerboundSetBuffer"));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handle(MinecraftServer server, class_3222 player) {
/* 114 */     if (!AxiomServerboundPacket.canUseAxiom(player, AxiomPermission.BUILD_SECTION)) {
/*     */       return;
/*     */     }
/*     */     
/* 118 */     class_3218 level = server.method_3847(this.world);
/* 119 */     if (level == null)
/*     */       return; 
/* 121 */     BlockOrBiomeBuffer blockOrBiomeBuffer = this.buffer; if (blockOrBiomeBuffer instanceof BlockBuffer) { BlockBuffer blockBuffer = (BlockBuffer)blockOrBiomeBuffer;
/* 122 */       if (!AxiomServer.consumeDispatchSends(player, blockBuffer.getSectionCount(), this.clientAvailableDispatchSends)) {
/*     */         return;
/*     */       }
/* 125 */       applyBlockBufferServer(blockBuffer, level, null, player); }
/* 126 */     else { blockOrBiomeBuffer = this.buffer; if (blockOrBiomeBuffer instanceof BiomeBuffer) { BiomeBuffer biomeBuffer = (BiomeBuffer)blockOrBiomeBuffer;
/* 127 */         if (!AxiomServer.consumeDispatchSends(player, biomeBuffer.map.map.size(), this.clientAvailableDispatchSends)) {
/*     */           return;
/*     */         }
/* 130 */         applyBiomeBufferServer(biomeBuffer, level); }
/*     */       else
/* 132 */       { throw new RuntimeException("Unknown buffer type: " + String.valueOf(this.buffer.getClass())); }
/*     */        }
/*     */   
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void applyBlockBufferServer(BlockBuffer buffer, class_3218 world, @Nullable ChunkedBooleanRegion selection, @Nullable class_3222 source) {
/*     */     int sortChunkX, sortChunkY, sortChunkZ;
/* 294 */     class_2338.class_2339 blockPos = new class_2338.class_2339();
/*     */     
/* 296 */     class_2680 emptyState = BlockBuffer.EMPTY_STATE;
/*     */     
/* 298 */     boolean hasStarlight = FabricLoader.getInstance().isModLoaded("starlight");
/* 299 */     boolean sendGameMasterBlockWarning = false;
/* 300 */     boolean canEditNbt = (source == null || AxiomServer.canUseAxiom(source, AxiomPermission.BUILD_NBT));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 305 */     if (source != null) {
/* 306 */       sortChunkX = source.method_31477() >> 4;
/* 307 */       sortChunkY = source.method_31478() >> 4;
/* 308 */       sortChunkZ = source.method_31479() >> 4;
/*     */     } else {
/* 310 */       sortChunkX = 0;
/* 311 */       sortChunkY = 0;
/* 312 */       sortChunkZ = 0;
/*     */     } 
/*     */ 
/*     */     
/* 316 */     List<Long2ObjectMap.Entry<class_2841<class_2680>>> entries = new ArrayList<>((Collection<? extends Long2ObjectMap.Entry<class_2841<class_2680>>>)buffer.entrySet());
/* 317 */     entries.sort(Comparator.comparingLong(entry -> {
/*     */             long pos = entry.getLongKey();
/*     */             
/*     */             int posX = class_2338.method_10061(pos);
/*     */             int posY = class_2338.method_10071(pos);
/*     */             int posZ = class_2338.method_10083(pos);
/*     */             return (Math.abs(posX - sortChunkX) + Math.abs(posY - sortChunkY) + Math.abs(posZ - sortChunkZ));
/*     */           }));
/* 325 */     for (ObjectIterator<Long2ObjectMap.Entry<class_2841<class_2680>>> objectIterator = buffer.entrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = objectIterator.next();
/* 326 */       int cx = class_2338.method_10061(entry.getLongKey());
/* 327 */       int cy = class_2338.method_10071(entry.getLongKey());
/* 328 */       int cz = class_2338.method_10083(entry.getLongKey());
/* 329 */       class_2841<class_2680> container = (class_2841<class_2680>)entry.getValue();
/*     */       
/* 331 */       if (cy < world.method_32891() || cy > world.method_31597()) {
/*     */         continue;
/*     */       }
/*     */       
/* 335 */       class_2818 chunk = world.method_8497(cx, cz);
/*     */       
/* 337 */       class_2826 section = chunk.method_38259(world.method_31603(cy));
/* 338 */       class_2841<class_2680> sectionStates = section.method_12265();
/* 339 */       boolean hasOnlyAir = section.method_38292();
/*     */       
/* 341 */       class_2902 worldSurface = null;
/* 342 */       class_2902 oceanFloor = null;
/* 343 */       class_2902 motionBlocking = null;
/* 344 */       class_2902 motionBlockingNoLeaves = null;
/* 345 */       for (Map.Entry<class_2902.class_2903, class_2902> heightmap : (Iterable<Map.Entry<class_2902.class_2903, class_2902>>)chunk.method_12011()) {
/* 346 */         switch ((class_2902.class_2903)heightmap.getKey()) { case field_13202:
/* 347 */             worldSurface = heightmap.getValue();
/* 348 */           case field_13200: oceanFloor = heightmap.getValue();
/* 349 */           case field_13197: motionBlocking = heightmap.getValue();
/* 350 */           case field_13203: motionBlockingNoLeaves = heightmap.getValue(); }
/*     */ 
/*     */ 
/*     */       
/*     */       } 
/* 355 */       short[] lightUpdates = hasStarlight ? null : ((ServerLevelExt)world).axiom$getPendingLightUpdates(cx, cy, cz);
/* 356 */       boolean sectionChanged = false;
/* 357 */       boolean relightStarlight = false;
/*     */       
/* 359 */       boolean containerMaybeHasPoi = container.method_19526(class_7477::method_46397);
/* 360 */       boolean sectionMaybeHasPoi = section.method_19523(class_7477::method_46397);
/*     */       
/* 362 */       Short2ObjectMap<CompressedBlockEntity> blockEntityChunkMap = canEditNbt ? buffer.getBlockEntityChunkMap(entry.getLongKey()) : null;
/*     */       
/* 364 */       for (int x = 0; x < 16; x++) {
/* 365 */         for (int y = 0; y < 16; y++) {
/* 366 */           for (int z = 0; z < 16; z++) {
/* 367 */             class_2680 blockState = (class_2680)container.method_12321(x, y, z);
/* 368 */             if (blockState != emptyState) {
/*     */               
/* 370 */               int bx = cx * 16 + x;
/* 371 */               int by = cy * 16 + y;
/* 372 */               int bz = cz * 16 + z;
/*     */               
/* 374 */               if (selection != null) {
/* 375 */                 selection.add(bx, by, bz);
/*     */               }
/*     */               
/* 378 */               if (!hasOnlyAir || !blockState.method_26215()) {
/*     */ 
/*     */ 
/*     */                 
/* 382 */                 class_2248 block = blockState.method_26204();
/*     */                 
/* 384 */                 class_2680 old = section.method_12256(x, y, z, blockState, true);
/* 385 */                 if (blockState != old) {
/* 386 */                   sectionChanged = true;
/* 387 */                   blockPos.method_10103(bx, by, bz);
/*     */                   
/* 389 */                   motionBlocking.method_12597(x, by, z, blockState);
/* 390 */                   motionBlockingNoLeaves.method_12597(x, by, z, blockState);
/* 391 */                   oceanFloor.method_12597(x, by, z, blockState);
/* 392 */                   worldSurface.method_12597(x, by, z, blockState);
/*     */ 
/*     */                   
/* 395 */                   if (VersionUtils.hasDifferentLightProperties((class_1922)chunk, (class_2338)blockPos, old, blockState)) {
/* 396 */                     if (hasStarlight) {
/* 397 */                       relightStarlight = true;
/*     */                     } else {
/* 399 */                       chunk.method_12018().method_51536((class_1922)chunk, x, by, z);
/* 400 */                       lightUpdates[y + z * 16] = (short)(lightUpdates[y + z * 16] | 1 << x);
/*     */                     } 
/*     */                   }
/*     */ 
/*     */                   
/* 405 */                   Optional<class_6880<class_4158>> newPoi = containerMaybeHasPoi ? class_7477.method_43989(blockState) : Optional.<class_6880<class_4158>>empty();
/* 406 */                   Optional<class_6880<class_4158>> oldPoi = sectionMaybeHasPoi ? class_7477.method_43989(old) : Optional.<class_6880<class_4158>>empty();
/* 407 */                   if (!Objects.equals(oldPoi, newPoi)) {
/* 408 */                     if (oldPoi.isPresent()) world.method_19494().method_19112((class_2338)blockPos); 
/* 409 */                     if (newPoi.isPresent()) world.method_19494().method_19115((class_2338)blockPos, newPoi.get());
/*     */                   
/*     */                   } 
/*     */                 } 
/* 413 */                 if (blockState.method_31709()) {
/* 414 */                   blockPos.method_10103(bx, by, bz);
/*     */                   
/* 416 */                   class_2586 blockEntity = chunk.method_12201((class_2338)blockPos, class_2818.class_2819.field_12859);
/*     */                   
/* 418 */                   if (blockEntity == null) {
/*     */                     
/* 420 */                     blockEntity = ((class_2343)block).method_10123((class_2338)blockPos, blockState);
/* 421 */                     if (blockEntity != null) {
/* 422 */                       chunk.method_12216(blockEntity);
/*     */                     }
/* 424 */                   } else if (blockEntity.method_11017().method_20526(blockState)) {
/*     */                     
/* 426 */                     blockEntity.method_31664(blockState);
/* 427 */                     chunk.method_31723(blockEntity);
/*     */                   } else {
/*     */                     
/* 430 */                     chunk.method_12041((class_2338)blockPos);
/*     */                     
/* 432 */                     blockEntity = ((class_2343)block).method_10123((class_2338)blockPos, blockState);
/* 433 */                     if (blockEntity != null) {
/* 434 */                       chunk.method_12216(blockEntity);
/*     */                     }
/*     */                   } 
/* 437 */                   if (blockEntity != null && blockEntityChunkMap != null) {
/* 438 */                     if (blockEntity instanceof net.minecraft.class_5552 && source != null && !source.method_64475(2)) {
/* 439 */                       sendGameMasterBlockWarning = true;
/*     */                     } else {
/* 441 */                       int key = x | y << 4 | z << 8;
/* 442 */                       CompressedBlockEntity savedBlockEntity = (CompressedBlockEntity)blockEntityChunkMap.get((short)key);
/* 443 */                       if (savedBlockEntity != null) {
/* 444 */                         SerializationUtils.loadBlockEntity(blockEntity, savedBlockEntity.decompress(), world.method_30349());
/* 445 */                         sectionChanged = true;
/*     */                       } 
/*     */                     } 
/*     */                   }
/* 449 */                 } else if (old.method_31709()) {
/* 450 */                   chunk.method_12041((class_2338)blockPos);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 456 */       }  boolean nowHasOnlyAir = section.method_38292();
/* 457 */       if (hasOnlyAir != nowHasOnlyAir) {
/* 458 */         world.method_14178().method_17293().method_15551(class_4076.method_18676(cx, cy, cz), nowHasOnlyAir);
/*     */         
/* 460 */         world.method_14178().method_62872(cx, cy, cz, nowHasOnlyAir);
/*     */       } 
/*     */ 
/*     */       
/* 464 */       if (sectionChanged) {
/* 465 */         ((ServerLevelExt)world).axiom$markChunkDirty(cx, cz);
/* 466 */         chunk.method_65063();
/*     */       } 
/*     */       
/* 469 */       if (relightStarlight) {
/* 470 */         ((ServerLevelExt)world).axiom$relightChunkStarlight(cx, cz);
/*     */       } }
/*     */ 
/*     */     
/* 474 */     if (sendGameMasterBlockWarning && source != null) {
/* 475 */       source.method_64398((class_2561)class_2561.method_43470("Unable to set data for Game Master block since you don't have op").method_27692(class_124.field_1061));
/*     */     }
/*     */   }
/*     */   
/*     */   private static void applyBiomeBufferServer(BiomeBuffer biomeBuffer, class_3218 world) {
/* 480 */     Set<class_2818> changedChunks = new HashSet<>();
/*     */     
/* 482 */     int minSection = world.method_32891();
/* 483 */     int maxSection = world.method_31597();
/*     */     
/* 485 */     Optional<class_2378<class_1959>> registryOptional = world.method_30349().method_46759(class_7924.field_41236);
/* 486 */     if (registryOptional.isEmpty())
/*     */       return; 
/* 488 */     class_2378<class_1959> registry = registryOptional.get();
/*     */     
/* 490 */     biomeBuffer.forEachEntry((x, y, z, biome) -> {
/*     */           int cy = y >> 2;
/*     */           
/*     */           if (cy < minSection || cy > maxSection) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2818 chunk = world.method_8497(x >> 2, z >> 2);
/*     */           
/*     */           class_2826 section = chunk.method_38259(cy - minSection);
/*     */           
/*     */           class_2841<class_6880<class_1959>> container = (class_2841<class_6880<class_1959>>)section.method_38294();
/*     */           Optional<class_6880.class_6883<class_1959>> holder = registry.method_46746(biome);
/*     */           if (holder.isPresent()) {
/*     */             container.method_35321(x & 0x3, y & 0x3, z & 0x3, holder.get());
/*     */             changedChunks.add(chunk);
/*     */           } 
/*     */         });
/* 508 */     class_3898 chunkMap = (world.method_14178()).field_17254;
/* 509 */     HashMap<class_3222, List<class_2818>> map = new HashMap<>();
/* 510 */     for (class_2818 chunk : changedChunks) {
/* 511 */       chunk.method_65063();
/* 512 */       class_1923 chunkPos = chunk.method_12004();
/* 513 */       for (class_3222 serverPlayer2 : chunkMap.method_17210(chunkPos, false)) {
/* 514 */         ((List<class_2818>)map.computeIfAbsent(serverPlayer2, serverPlayer -> new ArrayList())).add(chunk);
/*     */       }
/*     */     } 
/* 517 */     map.forEach((serverPlayer, list) -> serverPlayer.field_13987.method_14364((class_2596)class_8212.method_49685(list)));
/*     */   }
/*     */   
/*     */   public static void register() {
/* 521 */     AxiomServerboundPacket.register(IDENTIFIER, AxiomServerboundSetBuffer::read);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\packets\AxiomServerboundSetBuffer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */