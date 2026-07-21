/*     */ package com.moulberry.axiom.blueprint;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.block_maps.BlockEntityMap;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.DFUHelper;
/*     */ import com.moulberry.axiom.utils.DynamicTextureSupplier;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2507;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2591;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3551;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ 
/*     */ public class BlueprintIo {
/*  44 */   private static final IOException NOT_VALID_BLUEPRINT = new IOException("Not a valid Blueprint"); private static final int MAGIC = 182827830;
/*     */   public static BlueprintHeader readHeader(InputStream inputStream) throws IOException {
/*  46 */     if (inputStream.available() < 4) throw NOT_VALID_BLUEPRINT; 
/*  47 */     DataInputStream dataInputStream = new DataInputStream(inputStream);
/*     */     
/*  49 */     int magic = dataInputStream.readInt();
/*  50 */     if (magic != 182827830) throw NOT_VALID_BLUEPRINT;
/*     */     
/*  52 */     dataInputStream.readInt();
/*  53 */     class_2487 headerTag = class_2507.method_10627(dataInputStream);
/*  54 */     return BlueprintHeader.load(headerTag);
/*     */   }
/*     */   public static DynamicTextureSupplier readThumbnail(InputStream inputStream) throws IOException {
/*     */     class_1011 nativeImage;
/*  58 */     if (inputStream.available() < 4) throw NOT_VALID_BLUEPRINT; 
/*  59 */     DataInputStream dataInputStream = new DataInputStream(inputStream);
/*     */     
/*  61 */     int magic = dataInputStream.readInt();
/*  62 */     if (magic != 182827830) throw NOT_VALID_BLUEPRINT;
/*     */     
/*  64 */     int headerLength = dataInputStream.readInt();
/*  65 */     if (dataInputStream.skip(headerLength) < headerLength) throw NOT_VALID_BLUEPRINT;
/*     */     
/*  67 */     int thumbnailLength = dataInputStream.readInt();
/*  68 */     byte[] thumbnailBytes = dataInputStream.readNBytes(thumbnailLength);
/*  69 */     if (thumbnailBytes.length < thumbnailLength) throw NOT_VALID_BLUEPRINT;
/*     */ 
/*     */     
/*  72 */     MemoryStack memoryStack = MemoryStack.stackPush(); 
/*  73 */     try { ByteBuffer byteBuffer = memoryStack.malloc(thumbnailBytes.length);
/*  74 */       byteBuffer.put(thumbnailBytes);
/*  75 */       byteBuffer.rewind();
/*  76 */       nativeImage = class_1011.method_4324(byteBuffer);
/*  77 */       if (memoryStack != null) memoryStack.close();  } catch (Throwable throwable) { if (memoryStack != null)
/*     */         try { memoryStack.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/*  79 */      return new DynamicTextureSupplier(nativeImage);
/*     */   }
/*     */   
/*     */   public static RawBlueprint readRawBlueprint(InputStream inputStream) throws IOException {
/*  83 */     if (inputStream.available() < 4) throw NOT_VALID_BLUEPRINT; 
/*  84 */     DataInputStream dataInputStream = new DataInputStream(inputStream);
/*     */     
/*  86 */     int magic = dataInputStream.readInt();
/*  87 */     if (magic != 182827830) throw NOT_VALID_BLUEPRINT;
/*     */ 
/*     */     
/*  90 */     dataInputStream.readInt();
/*  91 */     class_2487 headerTag = class_2507.method_10627(dataInputStream);
/*  92 */     BlueprintHeader header = BlueprintHeader.load(headerTag);
/*     */ 
/*     */     
/*  95 */     int thumbnailLength = dataInputStream.readInt();
/*  96 */     byte[] thumbnailBytes = dataInputStream.readNBytes(thumbnailLength);
/*  97 */     if (thumbnailBytes.length < thumbnailLength) throw NOT_VALID_BLUEPRINT;
/*     */     
/*  99 */     int currentDataVersion = DFUHelper.DATA_VERSION;
/*     */ 
/*     */     
/* 102 */     dataInputStream.readInt();
/* 103 */     class_2487 blockDataTag = class_2507.method_10629(dataInputStream, class_2505.method_53898());
/* 104 */     int blueprintDataVersion = VersionUtilsNbt.helperCompoundTagGetIntOr(blockDataTag, "DataVersion", 0);
/* 105 */     if (blueprintDataVersion == 0) blueprintDataVersion = currentDataVersion;
/*     */     
/* 107 */     class_2499 listTag = NbtHelper.getList(blockDataTag, "BlockRegion", 10);
/* 108 */     Long2ObjectMap<class_2841<class_2680>> blockMap = readBlocks(listTag, blueprintDataVersion, header.emptyBlockState());
/*     */ 
/*     */     
/* 111 */     class_2499 blockEntitiesTag = NbtHelper.getList(blockDataTag, "BlockEntities", 10);
/* 112 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 114 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 115 */     Set<String> loggedWarnings = new HashSet<>();
/* 116 */     for (class_2520 tag : blockEntitiesTag) {
/* 117 */       class_2487 blockEntityCompound = (class_2487)tag;
/*     */ 
/*     */       
/* 120 */       if (blueprintDataVersion != currentDataVersion) {
/* 121 */         Dynamic<class_2520> dynamic = new Dynamic((DynamicOps)class_2509.field_11560, blockEntityCompound);
/* 122 */         Dynamic<class_2520> output = class_3551.method_15450().update(class_1208.field_5727, dynamic, blueprintDataVersion, currentDataVersion);
/*     */         
/* 124 */         blockEntityCompound = (class_2487)output.getValue();
/*     */       } 
/*     */       
/* 127 */       int x = VersionUtilsNbt.helperCompoundTagGetIntOr(blockEntityCompound, "x", 0);
/* 128 */       int y = VersionUtilsNbt.helperCompoundTagGetIntOr(blockEntityCompound, "y", 0);
/* 129 */       int z = VersionUtilsNbt.helperCompoundTagGetIntOr(blockEntityCompound, "z", 0);
/* 130 */       class_2338 blockPos = new class_2338(x, y, z);
/* 131 */       long pos = blockPos.method_10063();
/*     */       
/* 133 */       String id = VersionUtilsNbt.helperCompoundTagGetStringOr(blockEntityCompound, "id", "");
/* 134 */       class_2591<?> type = class_7923.field_41181.method_17966(class_2960.method_60654(id)).orElse(null);
/*     */       
/* 136 */       if (type != null) {
/* 137 */         class_2841<class_2680> container = (class_2841<class_2680>)blockMap.get(class_2338.method_10064(blockPos
/* 138 */               .method_10263() >> 4, blockPos
/* 139 */               .method_10264() >> 4, blockPos
/* 140 */               .method_10260() >> 4));
/*     */ 
/*     */         
/* 143 */         if (container == null) {
/*     */           continue;
/*     */         }
/*     */         
/* 147 */         class_2680 blockState = (class_2680)container.method_12321(blockPos.method_10263() & 0xF, blockPos.method_10264() & 0xF, blockPos.method_10260() & 0xF);
/* 148 */         if (type.method_20526(blockState)) {
/* 149 */           class_2487 newTag = blockEntityCompound.method_10553();
/* 150 */           newTag.method_10551("x");
/* 151 */           newTag.method_10551("y");
/* 152 */           newTag.method_10551("z");
/* 153 */           newTag.method_10551("id");
/* 154 */           CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(newTag, baos);
/* 155 */           long2ObjectOpenHashMap.put(pos, compressedBlockEntity); continue;
/* 156 */         }  if (loggedWarnings.add(id))
/* 157 */           Axiom.LOGGER.info("BlockState " + class_2259.method_9685(blockState) + " isn't valid for BlockEntity with id " + id);  continue;
/*     */       } 
/* 159 */       if (loggedWarnings.add(id)) {
/* 160 */         Axiom.LOGGER.info("Unknown id for Block Entity: " + id);
/*     */       }
/*     */     } 
/*     */     
/* 164 */     class_2499 entitiesTag = NbtHelper.getList(blockDataTag, "Entities", 10);
/* 165 */     List<class_2487> entities = new ArrayList<>();
/* 166 */     for (class_2520 tag : entitiesTag) {
/* 167 */       class_2487 entityCompound = (class_2487)tag;
/*     */ 
/*     */       
/* 170 */       if (blueprintDataVersion != currentDataVersion) {
/* 171 */         Dynamic<class_2520> dynamic = new Dynamic((DynamicOps)class_2509.field_11560, entityCompound);
/* 172 */         Dynamic<class_2520> output = class_3551.method_15450().update(class_1208.field_5729, dynamic, blueprintDataVersion, currentDataVersion);
/*     */         
/* 174 */         entityCompound = (class_2487)output.getValue();
/*     */       } 
/*     */       
/* 177 */       entities.add(entityCompound);
/*     */     } 
/*     */     
/* 180 */     return new RawBlueprint(header, thumbnailBytes, blockMap, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, entities);
/*     */   }
/*     */   
/*     */   public static Long2ObjectMap<class_2841<class_2680>> readBlocks(class_2499 list, int dataVersion, class_2680 empty) {
/* 184 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 186 */     Codec<class_2841<class_2680>> containerCodec = BlockBuffer.getCodecForEmptyBlockState(empty);
/*     */     
/* 188 */     for (class_2520 tag : list) {
/* 189 */       if (tag instanceof class_2487) { class_2487 compoundTag = (class_2487)tag;
/* 190 */         int cx = VersionUtilsNbt.helperCompoundTagGetIntOr(compoundTag, "X", 0);
/* 191 */         int cy = VersionUtilsNbt.helperCompoundTagGetIntOr(compoundTag, "Y", 0);
/* 192 */         int cz = VersionUtilsNbt.helperCompoundTagGetIntOr(compoundTag, "Z", 0);
/*     */         
/* 194 */         class_2487 blockStates = compoundTag.method_10562("BlockStates");
/* 195 */         blockStates = DFUHelper.updatePalettedContainer(blockStates, dataVersion);
/* 196 */         class_2841<class_2680> container = (class_2841<class_2680>)VersionUtils.getOrThrow(containerCodec.parse((DynamicOps)class_2509.field_11560, blockStates));
/* 197 */         long2ObjectOpenHashMap.put(class_2338.method_10064(cx, cy, cz), container); }
/*     */     
/*     */     } 
/*     */     
/* 201 */     return (Long2ObjectMap<class_2841<class_2680>>)long2ObjectOpenHashMap;
/*     */   }
/*     */   
/*     */   public static Blueprint createFromRaw(RawBlueprint rawBlueprint) throws IOException {
/*     */     class_1011 nativeImage;
/* 206 */     MemoryStack memoryStack = MemoryStack.stackPush(); 
/* 207 */     try { ByteBuffer byteBuffer = memoryStack.malloc((rawBlueprint.thumbnail()).length);
/* 208 */       byteBuffer.put(rawBlueprint.thumbnail());
/* 209 */       byteBuffer.rewind();
/* 210 */       nativeImage = class_1011.method_4324(byteBuffer);
/* 211 */       if (memoryStack != null) memoryStack.close();  } catch (Throwable throwable) { if (memoryStack != null)
/*     */         try { memoryStack.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/* 213 */      class_2680 emptyBlockState = rawBlueprint.header().emptyBlockState();
/*     */     
/* 215 */     DynamicTextureSupplier thumbnail = new DynamicTextureSupplier(nativeImage);
/*     */     
/* 217 */     ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/* 218 */     for (ObjectIterator<Long2ObjectMap.Entry<class_2841<class_2680>>> objectIterator = rawBlueprint.blocks().long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = objectIterator.next();
/* 219 */       long key = entry.getLongKey();
/* 220 */       class_2841<class_2680> value = (class_2841<class_2680>)entry.getValue();
/*     */       
/* 222 */       int cx = class_2338.method_10061(key);
/* 223 */       int cy = class_2338.method_10071(key);
/* 224 */       int cz = class_2338.method_10083(key);
/*     */       
/* 226 */       for (int z = 0; z < 16; z++) {
/* 227 */         for (int y = 0; y < 16; y++) {
/* 228 */           for (int x = 0; x < 16; x++) {
/* 229 */             class_2680 state = (class_2680)value.method_12321(x, y, z);
/* 230 */             if (state != emptyBlockState) {
/* 231 */               chunkedBlockRegion.addBlockWithoutDirty(cx * 16 + x, cy * 16 + y, cz * 16 + z, state);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */     
/* 237 */     chunkedBlockRegion.dirtyAll();
/*     */     
/* 239 */     return new Blueprint(rawBlueprint.header(), thumbnail, chunkedBlockRegion, rawBlueprint.blockEntities(), rawBlueprint.entities());
/*     */   }
/*     */   
/*     */   public static Blueprint readBlueprint(InputStream inputStream) throws IOException {
/* 243 */     return createFromRaw(readRawBlueprint(inputStream));
/*     */   }
/*     */   
/*     */   public static void writeHeader(Path inPath, Path outPath, BlueprintHeader newHeader) throws IOException {
/*     */     byte[] thumbnailAndBlockBytes;
/* 248 */     InputStream inputStream = new BufferedInputStream(Files.newInputStream(inPath, new java.nio.file.OpenOption[0])); 
/* 249 */     try { if (inputStream.available() < 4) throw NOT_VALID_BLUEPRINT; 
/* 250 */       DataInputStream dataInputStream = new DataInputStream(inputStream);
/*     */       
/* 252 */       int magic = dataInputStream.readInt();
/* 253 */       if (magic != 182827830) throw NOT_VALID_BLUEPRINT;
/*     */ 
/*     */       
/* 256 */       int headerLength = dataInputStream.readInt();
/* 257 */       if (dataInputStream.skip(headerLength) < headerLength) throw NOT_VALID_BLUEPRINT;
/*     */       
/* 259 */       thumbnailAndBlockBytes = dataInputStream.readAllBytes();
/* 260 */       inputStream.close(); } catch (Throwable throwable) { try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 262 */      OutputStream outputStream = new BufferedOutputStream(Files.newOutputStream(outPath, new java.nio.file.OpenOption[0])); 
/* 263 */     try { DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
/*     */       
/* 265 */       dataOutputStream.writeInt(182827830);
/*     */ 
/*     */       
/* 268 */       class_2487 headerTag = newHeader.save(new class_2487());
/* 269 */       ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 270 */       DataOutputStream os = new DataOutputStream(baos); 
/* 271 */       try { class_2507.method_10628(headerTag, os);
/* 272 */         os.close(); } catch (Throwable throwable) { try { os.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/* 273 */        dataOutputStream.writeInt(baos.size());
/* 274 */       baos.writeTo(dataOutputStream);
/*     */ 
/*     */       
/* 277 */       dataOutputStream.write(thumbnailAndBlockBytes);
/* 278 */       outputStream.close(); }
/*     */     catch (Throwable throwable) { try { outputStream.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 282 */      } public static void writeRaw(OutputStream outputStream, RawBlueprint rawBlueprint) throws IOException { DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
/*     */     
/* 284 */     dataOutputStream.writeInt(182827830);
/*     */ 
/*     */     
/* 287 */     class_2487 headerTag = rawBlueprint.header().save(new class_2487());
/* 288 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 289 */     DataOutputStream os = new DataOutputStream(baos); 
/* 290 */     try { class_2507.method_10628(headerTag, os);
/* 291 */       os.close(); } catch (Throwable throwable) { try { os.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/* 292 */      dataOutputStream.writeInt(baos.size());
/* 293 */     baos.writeTo(dataOutputStream);
/*     */ 
/*     */     
/* 296 */     dataOutputStream.writeInt((rawBlueprint.thumbnail()).length);
/* 297 */     dataOutputStream.write(rawBlueprint.thumbnail());
/*     */ 
/*     */     
/* 300 */     class_2487 compound = new class_2487();
/* 301 */     class_2499 savedBlockRegions = new class_2499();
/*     */     
/* 303 */     Codec<class_2841<class_2680>> blockStateCodec = BlockBuffer.getCodecForEmptyBlockState(rawBlueprint.header().emptyBlockState());
/*     */     
/* 305 */     for (ObjectIterator<Long2ObjectMap.Entry<class_2841<class_2680>>> objectIterator = rawBlueprint.blocks().long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = objectIterator.next();
/* 306 */       long pos = entry.getLongKey();
/* 307 */       class_2841<class_2680> container = (class_2841<class_2680>)entry.getValue();
/*     */       
/* 309 */       int cx = class_2338.method_10061(pos);
/* 310 */       int cy = class_2338.method_10071(pos);
/* 311 */       int cz = class_2338.method_10083(pos);
/*     */       
/* 313 */       class_2487 tag = new class_2487();
/* 314 */       tag.method_10569("X", cx);
/* 315 */       tag.method_10569("Y", cy);
/* 316 */       tag.method_10569("Z", cz);
/* 317 */       class_2520 encoded = (class_2520)VersionUtils.getOrThrow(blockStateCodec.encodeStart((DynamicOps)class_2509.field_11560, container));
/* 318 */       tag.method_10566("BlockStates", encoded);
/* 319 */       savedBlockRegions.add(tag); }
/*     */ 
/*     */     
/* 322 */     compound.method_10569("DataVersion", DFUHelper.DATA_VERSION);
/* 323 */     compound.method_10566("BlockRegion", (class_2520)savedBlockRegions);
/*     */ 
/*     */     
/* 326 */     class_2499 blockEntitiesTag = new class_2499();
/* 327 */     rawBlueprint.blockEntities().forEach((pos, compressedBlockEntity) -> {
/*     */           int x = class_2338.method_10061(pos.longValue());
/*     */           
/*     */           int y = class_2338.method_10071(pos.longValue());
/*     */           
/*     */           int z = class_2338.method_10083(pos.longValue());
/*     */           class_2841<class_2680> container = (class_2841<class_2680>)rawBlueprint.blocks().get(class_2338.method_10064(x >> 4, y >> 4, z >> 4));
/*     */           class_2680 blockState = (class_2680)container.method_12321(x & 0xF, y & 0xF, z & 0xF);
/*     */           class_2591<?> type = BlockEntityMap.get(blockState.method_26204());
/*     */           if (type == null) {
/*     */             return;
/*     */           }
/*     */           class_2960 resourceLocation = class_2591.method_11033(type);
/*     */           if (resourceLocation != null) {
/*     */             class_2487 tag = compressedBlockEntity.decompress();
/*     */             tag.method_10569("x", x);
/*     */             tag.method_10569("y", y);
/*     */             tag.method_10569("z", z);
/*     */             tag.method_10582("id", resourceLocation.toString());
/*     */             blockEntitiesTag.add(tag);
/*     */           } 
/*     */         });
/* 349 */     compound.method_10566("BlockEntities", (class_2520)blockEntitiesTag);
/*     */ 
/*     */     
/* 352 */     class_2499 entitiesTag = new class_2499();
/* 353 */     entitiesTag.addAll(rawBlueprint.entities());
/* 354 */     compound.method_10566("Entities", (class_2520)entitiesTag);
/*     */     
/* 356 */     baos.reset();
/* 357 */     class_2507.method_10634(compound, baos);
/* 358 */     dataOutputStream.writeInt(baos.size());
/* 359 */     baos.writeTo(dataOutputStream); }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void write(OutputStream outputStream, @NotNull BlueprintHeader header, @NotNull class_1011 thumbnail, @NotNull ChunkedBlockRegion chunkedBlockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities) throws IOException {
/* 364 */     DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
/*     */     
/* 366 */     dataOutputStream.writeInt(182827830);
/*     */ 
/*     */     
/* 369 */     class_2487 headerTag = header.save(new class_2487());
/* 370 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 371 */     DataOutputStream os = new DataOutputStream(baos); 
/* 372 */     try { class_2507.method_10628(headerTag, os);
/* 373 */       os.close(); } catch (Throwable throwable) { try { os.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/* 374 */      dataOutputStream.writeInt(baos.size());
/* 375 */     baos.writeTo(dataOutputStream);
/*     */ 
/*     */     
/* 378 */     byte[] thumbnailBytes = ((NativeImageExt)thumbnail).axiom$asByteArray();
/* 379 */     dataOutputStream.writeInt(thumbnailBytes.length);
/* 380 */     dataOutputStream.write(thumbnailBytes);
/*     */ 
/*     */     
/* 383 */     class_2487 compound = saveBlockData(new class_2487(), chunkedBlockRegion, blockEntities, entities);
/* 384 */     baos.reset();
/* 385 */     class_2507.method_10634(compound, baos);
/* 386 */     dataOutputStream.writeInt(baos.size());
/* 387 */     baos.writeTo(dataOutputStream);
/*     */   }
/*     */ 
/*     */   
/*     */   private static class_2487 saveBlockData(class_2487 compound, ChunkedBlockRegion chunkedBlockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities) {
/* 392 */     class_2499 savedBlockRegions = new class_2499();
/* 393 */     chunkedBlockRegion.save(savedBlockRegions);
/* 394 */     compound.method_10569("DataVersion", DFUHelper.DATA_VERSION);
/* 395 */     compound.method_10566("BlockRegion", (class_2520)savedBlockRegions);
/*     */ 
/*     */     
/* 398 */     class_2499 blockEntitiesTag = new class_2499();
/* 399 */     blockEntities.forEach((pos, compressedBlockEntity) -> {
/*     */           int x = class_2338.method_10061(pos.longValue());
/*     */           
/*     */           int y = class_2338.method_10071(pos.longValue());
/*     */           
/*     */           int z = class_2338.method_10083(pos.longValue());
/*     */           class_2680 blockState = chunkedBlockRegion.getBlockStateOrAir(x, y, z);
/*     */           class_2591<?> type = BlockEntityMap.get(blockState.method_26204());
/*     */           if (type == null) {
/*     */             return;
/*     */           }
/*     */           class_2960 resourceLocation = class_2591.method_11033(type);
/*     */           if (resourceLocation != null) {
/*     */             class_2487 tag = compressedBlockEntity.decompress();
/*     */             tag.method_10569("x", x);
/*     */             tag.method_10569("y", y);
/*     */             tag.method_10569("z", z);
/*     */             tag.method_10582("id", resourceLocation.toString());
/*     */             blockEntitiesTag.add(tag);
/*     */           } 
/*     */         });
/* 420 */     compound.method_10566("BlockEntities", (class_2520)blockEntitiesTag);
/*     */ 
/*     */     
/* 423 */     class_2499 entitiesTag = new class_2499();
/* 424 */     entitiesTag.addAll(entities);
/* 425 */     compound.method_10566("Entities", (class_2520)entitiesTag);
/*     */     
/* 427 */     return compound;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\blueprint\BlueprintIo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */