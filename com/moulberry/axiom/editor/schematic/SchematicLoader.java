/*     */ package com.moulberry.axiom.editor.schematic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.block_maps.LegacyBlocks;
/*     */ import com.moulberry.axiom.clipboard.ClipboardObject;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.DFUHelper;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.minecraft.class_1936;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2259;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2378;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2591;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2756;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2843;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_7923;
/*     */ 
/*     */ public class SchematicLoader {
/*     */   public static class SchematicLoadException extends RuntimeException {
/*     */     public SchematicLoadException(String message) {
/*  45 */       super(message);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static Path getDefaultSchematicDir() {
/*  51 */     Path worldeditSchematicsDir = FabricLoader.getInstance().getConfigDir().resolve("worldedit").resolve("schematics");
/*  52 */     if (Files.exists(worldeditSchematicsDir, new java.nio.file.LinkOption[0])) {
/*  53 */       return worldeditSchematicsDir;
/*     */     }
/*  55 */     return FabricLoader.getInstance().getGameDir();
/*     */   }
/*     */   static final class SpongeSchematic extends Record { private final int dataVersion; private final int width; private final int height; private final int length; private final String name; private final class_2487 palette; private final byte[] blockData; private final class_2499 blockEntities; private final class_2487 remainingTag;
/*     */     
/*  59 */     SpongeSchematic(int dataVersion, int width, int height, int length, String name, class_2487 palette, byte[] blockData, class_2499 blockEntities, class_2487 remainingTag) { this.dataVersion = dataVersion; this.width = width; this.height = height; this.length = length; this.name = name; this.palette = palette; this.blockData = blockData; this.blockEntities = blockEntities; this.remainingTag = remainingTag; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #59	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  59 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic; } public int dataVersion() { return this.dataVersion; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #59	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #59	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;
/*  59 */       //   0	8	1	o	Ljava/lang/Object; } public int width() { return this.width; } public int height() { return this.height; } public int length() { return this.length; } public String name() { return this.name; } public class_2487 palette() { return this.palette; } public byte[] blockData() { return this.blockData; } public class_2499 blockEntities() { return this.blockEntities; } public class_2487 remainingTag() { return this.remainingTag; }
/*     */     
/*     */     public static SpongeSchematic parse(class_2487 compoundTag) {
/*  62 */       Optional<Integer> versionOptional = VersionUtilsNbt.helperCompoundTagGetInt(compoundTag, "Version");
/*     */       
/*  64 */       if (versionOptional.isEmpty()) {
/*  65 */         throw new SchematicLoader.SchematicLoadException("Missing 'Version' int tag");
/*     */       }
/*     */       
/*  68 */       int version = ((Integer)versionOptional.get()).intValue();
/*  69 */       if (version == 2)
/*  70 */         return parseV2(compoundTag); 
/*  71 */       if (version == 3) {
/*  72 */         return parseV3(compoundTag);
/*     */       }
/*  74 */       throw new SchematicLoader.SchematicLoadException("Unsupported version, expected 2 or 3, but got " + version);
/*     */     }
/*     */ 
/*     */     
/*     */     public static SpongeSchematic parseV2(class_2487 compoundTag) {
/*  79 */       Optional<Integer> dataVersionOptional = VersionUtilsNbt.helperCompoundTagGetInt(compoundTag, "DataVersion");
/*  80 */       if (dataVersionOptional.isEmpty()) {
/*  81 */         throw new SchematicLoader.SchematicLoadException("Missing 'DataVersion' int tag");
/*     */       }
/*  83 */       Optional<Short> widthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Width");
/*  84 */       if (widthOptional.isEmpty()) {
/*  85 */         throw new SchematicLoader.SchematicLoadException("Missing 'Width' short tag");
/*     */       }
/*  87 */       Optional<Short> heightOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Height");
/*  88 */       if (heightOptional.isEmpty()) {
/*  89 */         throw new SchematicLoader.SchematicLoadException("Missing 'Height' short tag");
/*     */       }
/*  91 */       Optional<Short> lengthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Length");
/*  92 */       if (lengthOptional.isEmpty()) {
/*  93 */         throw new SchematicLoader.SchematicLoadException("Missing 'Length' short tag");
/*     */       }
/*  95 */       Optional<class_2487> paletteOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Palette");
/*  96 */       if (paletteOptional.isEmpty()) {
/*  97 */         throw new SchematicLoader.SchematicLoadException("Missing 'Palette' compound tag");
/*     */       }
/*  99 */       Optional<byte[]> blockDataOptional = VersionUtilsNbt.helperCompoundTagGetByteArray(compoundTag, "BlockData");
/* 100 */       if (blockDataOptional.isEmpty()) {
/* 101 */         throw new SchematicLoader.SchematicLoadException("Missing 'BlockData' byte array tag");
/*     */       }
/*     */       
/* 104 */       int schematicDataVersion = ((Integer)dataVersionOptional.get()).intValue();
/* 105 */       class_2487 palette = paletteOptional.get();
/* 106 */       byte[] blockData = blockDataOptional.get();
/*     */       
/* 108 */       String name = "";
/* 109 */       Optional<class_2487> metadataOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Metadata");
/* 110 */       if (metadataOptional.isPresent()) {
/* 111 */         class_2487 metadata = metadataOptional.get();
/* 112 */         name = VersionUtilsNbt.helperCompoundTagGetString(metadata, "Name").orElse("");
/*     */       } 
/*     */       
/* 115 */       int width = ((Short)widthOptional.get()).shortValue() & 0xFFFF;
/* 116 */       int height = ((Short)heightOptional.get()).shortValue() & 0xFFFF;
/* 117 */       int length = ((Short)lengthOptional.get()).shortValue() & 0xFFFF;
/*     */       
/* 119 */       class_2499 blockEntities = NbtHelper.getList(compoundTag, "BlockEntities", 10);
/*     */       
/* 121 */       class_2487 remaining = compoundTag.method_10553();
/*     */ 
/*     */       
/* 124 */       compoundTag.method_10551("Version");
/* 125 */       compoundTag.method_10551("DataVersion");
/* 126 */       compoundTag.method_10551("Palette");
/* 127 */       compoundTag.method_10551("PaletteMax");
/* 128 */       compoundTag.method_10551("BlockData");
/* 129 */       compoundTag.method_10551("Width");
/* 130 */       compoundTag.method_10551("Height");
/* 131 */       compoundTag.method_10551("Length");
/* 132 */       compoundTag.method_10551("BlockEntities");
/*     */       
/* 134 */       return new SpongeSchematic(schematicDataVersion, width, height, length, name, palette, blockData, blockEntities, remaining);
/*     */     }
/*     */     
/*     */     public static SpongeSchematic parseV3(class_2487 compoundTag) {
/* 138 */       Optional<Integer> dataVersionOptional = VersionUtilsNbt.helperCompoundTagGetInt(compoundTag, "DataVersion");
/* 139 */       if (dataVersionOptional.isEmpty()) {
/* 140 */         throw new SchematicLoader.SchematicLoadException("Missing 'DataVersion' int tag");
/*     */       }
/* 142 */       Optional<Short> widthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Width");
/* 143 */       if (widthOptional.isEmpty()) {
/* 144 */         throw new SchematicLoader.SchematicLoadException("Missing 'Width' short tag");
/*     */       }
/* 146 */       Optional<Short> heightOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Height");
/* 147 */       if (heightOptional.isEmpty()) {
/* 148 */         throw new SchematicLoader.SchematicLoadException("Missing 'Height' short tag");
/*     */       }
/* 150 */       Optional<Short> lengthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Length");
/* 151 */       if (lengthOptional.isEmpty()) {
/* 152 */         throw new SchematicLoader.SchematicLoadException("Missing 'Length' short tag");
/*     */       }
/* 154 */       Optional<class_2487> blocksOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Blocks");
/* 155 */       if (blocksOptional.isEmpty()) {
/* 156 */         throw new SchematicLoader.SchematicLoadException("Missing 'Blocks' compound tag");
/*     */       }
/* 158 */       class_2487 blocks = blocksOptional.get();
/*     */       
/* 160 */       Optional<class_2487> paletteOptional = VersionUtilsNbt.helperCompoundTagGetCompound(blocks, "Palette");
/* 161 */       if (paletteOptional.isEmpty()) {
/* 162 */         throw new SchematicLoader.SchematicLoadException("Missing 'Palette' compound tag inside 'Blocks'");
/*     */       }
/* 164 */       Optional<byte[]> dataOptional = VersionUtilsNbt.helperCompoundTagGetByteArray(blocks, "Data");
/* 165 */       if (dataOptional.isEmpty()) {
/* 166 */         throw new SchematicLoader.SchematicLoadException("Missing 'Data' byte array tag inside 'Blocks'");
/*     */       }
/*     */       
/* 169 */       int schematicDataVersion = ((Integer)dataVersionOptional.get()).intValue();
/* 170 */       class_2487 palette = paletteOptional.get();
/* 171 */       byte[] blockData = dataOptional.get();
/*     */       
/* 173 */       String name = "";
/* 174 */       Optional<class_2487> metadataOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Metadata");
/* 175 */       if (metadataOptional.isPresent()) {
/* 176 */         class_2487 metadata = metadataOptional.get();
/* 177 */         name = VersionUtilsNbt.helperCompoundTagGetString(metadata, "Name").orElse("");
/*     */       } 
/*     */       
/* 180 */       int width = ((Short)widthOptional.get()).shortValue() & 0xFFFF;
/* 181 */       int height = ((Short)heightOptional.get()).shortValue() & 0xFFFF;
/* 182 */       int length = ((Short)lengthOptional.get()).shortValue() & 0xFFFF;
/*     */       
/* 184 */       class_2499 blockEntities = NbtHelper.getList(compoundTag, "BlockEntities", 10);
/*     */       
/* 186 */       class_2487 remaining = compoundTag.method_10553();
/*     */ 
/*     */       
/* 189 */       compoundTag.method_10551("Version");
/* 190 */       compoundTag.method_10551("DataVersion");
/* 191 */       compoundTag.method_10551("BlockData");
/* 192 */       compoundTag.method_10551("Width");
/* 193 */       compoundTag.method_10551("Height");
/* 194 */       compoundTag.method_10551("Length");
/* 195 */       compoundTag.method_10551("Blocks");
/*     */       
/* 197 */       return new SpongeSchematic(schematicDataVersion, width, height, length, name, palette, blockData, blockEntities, remaining);
/*     */     } }
/*     */ 
/*     */   
/*     */   public static ClipboardObject loadSponge(class_2487 compoundTag) throws SchematicLoadException {
/* 202 */     int currentDataVersion = DFUHelper.DATA_VERSION;
/*     */     
/* 204 */     SpongeSchematic schem = SpongeSchematic.parse(compoundTag);
/* 205 */     class_2487 palette = schem.palette;
/*     */     
/* 207 */     Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
/* 208 */     for (String key : palette.method_10541()) {
/*     */       try {
/*     */         class_2680 blockState;
/* 211 */         if (currentDataVersion <= schem.dataVersion) {
/* 212 */           class_2259.class_7211 result = class_2259.method_41957(VersionUtils.createLookup((class_2378)class_7923.field_41175), key, false);
/* 213 */           blockState = result.comp_622();
/*     */         } else {
/* 215 */           class_2487 blockTag = DFUHelper.createBlockTag(key);
/* 216 */           blockState = DFUHelper.updateBlockState(blockTag, schem.dataVersion).result().orElse(class_2246.field_10124.method_9564());
/*     */         } 
/*     */         
/* 219 */         int2ObjectOpenHashMap.put(VersionUtilsNbt.helperCompoundTagGetIntOr(palette, key, -1), blockState);
/* 220 */       } catch (Exception e) {
/* 221 */         e.printStackTrace();
/* 222 */         throw new SchematicLoadException("Unable to parse BlockState: " + key);
/*     */       } 
/*     */     } 
/*     */     
/* 226 */     ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */     
/* 228 */     class_2540 buf = new class_2540(Unpooled.wrappedBuffer(schem.blockData));
/* 229 */     for (int y = 0; y < schem.height; y++) {
/* 230 */       for (int z = 0; z < schem.length; z++) {
/* 231 */         for (int x = 0; x < schem.width; x++) {
/* 232 */           int blockId = buf.method_10816();
/* 233 */           class_2680 blockState = (class_2680)int2ObjectOpenHashMap.get(blockId);
/* 234 */           if (blockState == null) blockState = class_2246.field_10124.method_9564(); 
/* 235 */           blockRegion.addBlockWithoutDirty(x - schem.width / 2, y - schem.height / 2, z - schem.length / 2, blockState);
/*     */         } 
/*     */       } 
/*     */     } 
/* 239 */     blockRegion.dirtyAll();
/*     */ 
/*     */     
/* 242 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/* 243 */     if (schem.blockEntities != null && !schem.blockEntities.isEmpty()) {
/* 244 */       ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*     */       
/* 246 */       for (class_2520 blockEntityTag : schem.blockEntities) {
/* 247 */         class_2487 blockEntity = (class_2487)blockEntityTag;
/*     */         
/* 249 */         Optional<int[]> posOptional = VersionUtilsNbt.helperCompoundTagGetIntArray(blockEntity, "Pos");
/* 250 */         if (posOptional.isEmpty())
/* 251 */           continue;  Optional<String> idOptional = VersionUtilsNbt.helperCompoundTagGetString(blockEntity, "Id");
/* 252 */         if (idOptional.isEmpty())
/*     */           continue; 
/* 254 */         int[] pos = posOptional.get();
/* 255 */         String id = idOptional.get();
/* 256 */         int x = pos[0] - schem.width / 2;
/* 257 */         int i = pos[1] - schem.height / 2;
/* 258 */         int z = pos[2] - schem.length / 2;
/*     */         
/* 260 */         class_2591<?> type = class_7923.field_41181.method_17966(class_2960.method_60654(id)).orElse(null);
/* 261 */         if (type == null || 
/* 262 */           !type.method_20526(blockRegion.getBlockStateOrAir(x, i, z)))
/*     */           continue; 
/* 264 */         blockEntity.method_10551("Pos");
/* 265 */         blockEntity.method_10551("Id");
/*     */         
/* 267 */         if (blockEntity.method_10541().size() == 1) {
/* 268 */           String key = blockEntity.method_10541().iterator().next();
/* 269 */           if (key.equals("Data")) {
/* 270 */             blockEntity = blockEntity.method_10562("Data");
/*     */           }
/*     */         } 
/*     */         
/* 274 */         CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(blockEntity, baos);
/* 275 */         long2ObjectOpenHashMap.put(class_2338.method_10064(x, i, z), compressedBlockEntity);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 280 */     return (ClipboardObject)new ClipboardObject.Anonymous(blockRegion, (Long2ObjectMap)long2ObjectOpenHashMap, List.of(), schem.name, 45.0F, true, compoundTag);
/*     */   }
/*     */   
/*     */   public static ClipboardObject loadLitematic(class_2487 compoundTag) throws SchematicLoadException {
/* 284 */     int litematicDataVersion = VersionUtilsNbt.helperCompoundTagGetIntOr(compoundTag, "MinecraftDataVersion", 0);
/*     */     
/* 286 */     String name = "";
/* 287 */     Optional<class_2487> metadataOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Metadata");
/* 288 */     if (metadataOptional.isPresent()) {
/* 289 */       class_2487 metadata = metadataOptional.get();
/* 290 */       name = VersionUtilsNbt.helperCompoundTagGetString(metadata, "Name").orElse("");
/*     */     } 
/*     */     
/* 293 */     ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/* 294 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 296 */     class_2487 regions = compoundTag.method_10562("Regions");
/* 297 */     for (String regionName : regions.method_10541()) {
/* 298 */       class_2487 region = regions.method_10562(regionName);
/*     */       
/* 300 */       loadLitematicRegion(region, blockRegion, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, litematicDataVersion);
/*     */     } 
/*     */     
/* 303 */     blockRegion.dirtyAll();
/*     */     
/* 305 */     return (ClipboardObject)new ClipboardObject.Anonymous(blockRegion, (Long2ObjectMap)long2ObjectOpenHashMap, List.of(), name, 45.0F, true, null);
/*     */   }
/*     */   
/*     */   private static void loadLitematicRegion(class_2487 region, ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntityMap, int schemDataVersion) {
/* 309 */     int currentDataVersion = DFUHelper.DATA_VERSION;
/*     */     
/* 311 */     Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
/*     */     
/* 313 */     class_2499 palette = NbtHelper.getList(region, "BlockStatePalette", 10);
/* 314 */     for (int i = 0; i < palette.size(); i++) {
/* 315 */       class_2680 blockState; class_2487 entryTag = palette.method_10602(i);
/*     */ 
/*     */       
/* 318 */       if (currentDataVersion <= schemDataVersion) {
/* 319 */         blockState = class_2680.field_24734.parse((DynamicOps)class_2509.field_11560, entryTag).result().orElse(class_2246.field_10124.method_9564());
/*     */       } else {
/* 321 */         blockState = DFUHelper.updateBlockState(entryTag, schemDataVersion).result().orElse(class_2246.field_10124.method_9564());
/*     */       } 
/*     */       
/* 324 */       int2ObjectOpenHashMap.put(i, blockState);
/*     */     } 
/*     */     
/* 327 */     class_2487 size = region.method_10562("Size");
/* 328 */     int width = VersionUtilsNbt.helperCompoundTagGetIntOr(size, "x", 0);
/* 329 */     int height = VersionUtilsNbt.helperCompoundTagGetIntOr(size, "y", 0);
/* 330 */     int length = VersionUtilsNbt.helperCompoundTagGetIntOr(size, "z", 0);
/*     */     
/* 332 */     class_2487 position = region.method_10562("Position");
/* 333 */     int offsetX = VersionUtilsNbt.helperCompoundTagGetIntOr(position, "x", 0);
/* 334 */     int offsetY = VersionUtilsNbt.helperCompoundTagGetIntOr(position, "y", 0);
/* 335 */     int offsetZ = VersionUtilsNbt.helperCompoundTagGetIntOr(position, "z", 0);
/*     */     
/* 337 */     if (width < 0) {
/* 338 */       offsetX += width + 1;
/* 339 */       width = -width;
/*     */     } 
/* 341 */     if (height < 0) {
/* 342 */       offsetY += height + 1;
/* 343 */       height = -height;
/*     */     } 
/* 345 */     if (length < 0) {
/* 346 */       offsetZ += length + 1;
/* 347 */       length = -length;
/*     */     } 
/*     */     
/* 350 */     int bitsPerEntry = Math.max(2, 32 - Integer.numberOfLeadingZeros(palette.size() - 1));
/* 351 */     int entryMask = (1 << bitsPerEntry) - 1;
/* 352 */     long[] blockStateData = VersionUtilsNbt.helperCompoundTagGetLongArray(region, "BlockStates").orElse(new long[0]);
/*     */     
/* 354 */     int currentLongIndex = 0;
/* 355 */     int currentLongBitPosition = 0;
/*     */     
/* 357 */     for (int y = 0; y < height; y++) {
/* 358 */       for (int z = 0; z < length; z++) {
/* 359 */         for (int x = 0; x < width; x++) {
/* 360 */           long value = blockStateData[currentLongIndex] >>> currentLongBitPosition & entryMask;
/*     */           
/* 362 */           int overflowBits = currentLongBitPosition + bitsPerEntry - 64;
/*     */           
/* 364 */           if (overflowBits > 0) {
/* 365 */             value |= (blockStateData[currentLongIndex + 1] & (1L << overflowBits) - 1L) << bitsPerEntry - overflowBits;
/*     */           }
/*     */           
/* 368 */           currentLongBitPosition += bitsPerEntry;
/* 369 */           if (currentLongBitPosition >= 64) {
/* 370 */             currentLongIndex++;
/* 371 */             currentLongBitPosition -= 64;
/*     */           } 
/*     */           
/* 374 */           class_2680 blockState = (class_2680)int2ObjectOpenHashMap.get((int)value);
/* 375 */           blockRegion.addBlockWithoutDirty(x + offsetX, y + offsetY, z + offsetZ, blockState);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 381 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*     */     
/* 383 */     for (class_2520 blockEntityTag : NbtHelper.getList(region, "TileEntities", 10)) {
/* 384 */       class_2487 blockEntity = (class_2487)blockEntityTag;
/*     */       
/* 386 */       int x = VersionUtilsNbt.helperCompoundTagGetIntOr(blockEntity, "x", 0);
/* 387 */       int j = VersionUtilsNbt.helperCompoundTagGetIntOr(blockEntity, "y", 0);
/* 388 */       int z = VersionUtilsNbt.helperCompoundTagGetIntOr(blockEntity, "z", 0);
/*     */       
/* 390 */       blockEntity.method_10551("x");
/* 391 */       blockEntity.method_10551("y");
/* 392 */       blockEntity.method_10551("z");
/*     */       
/* 394 */       if (blockEntity.method_33133()) {
/*     */         continue;
/*     */       }
/*     */       
/* 398 */       class_2680 blockState = blockRegion.getBlockStateOrAir(x + offsetX, j + offsetY, z + offsetZ);
/*     */       
/* 400 */       for (class_2591<?> blockEntityType : (Iterable<class_2591<?>>)class_7923.field_41181) {
/* 401 */         if (blockEntityType.method_20526(blockState)) {
/* 402 */           CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(blockEntity, baos);
/* 403 */           blockEntityMap.put(class_2338.method_10064(x + offsetX, j + offsetY, z + offsetZ), compressedBlockEntity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ClipboardObject loadLegacy(class_2487 compoundTag) throws SchematicLoadException {
/* 412 */     Optional<byte[]> blocksOptional = VersionUtilsNbt.helperCompoundTagGetByteArray(compoundTag, "Blocks");
/* 413 */     if (blocksOptional.isEmpty()) {
/* 414 */       throw new SchematicLoadException("Missing 'Blocks' byte array tag");
/*     */     }
/* 416 */     Optional<byte[]> dataOptional = VersionUtilsNbt.helperCompoundTagGetByteArray(compoundTag, "Data");
/* 417 */     if (dataOptional.isEmpty()) {
/* 418 */       throw new SchematicLoadException("Missing 'Data' byte array tag");
/*     */     }
/* 420 */     Optional<Short> widthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Width");
/* 421 */     if (widthOptional.isEmpty()) {
/* 422 */       throw new SchematicLoadException("Missing 'Width' short tag");
/*     */     }
/* 424 */     Optional<Short> heightOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Height");
/* 425 */     if (heightOptional.isEmpty()) {
/* 426 */       throw new SchematicLoadException("Missing 'Height' short tag");
/*     */     }
/* 428 */     Optional<Short> lengthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Length");
/* 429 */     if (lengthOptional.isEmpty()) {
/* 430 */       throw new SchematicLoadException("Missing 'Length' short tag");
/*     */     }
/*     */     
/* 433 */     int width = ((Short)widthOptional.get()).shortValue();
/* 434 */     int height = ((Short)heightOptional.get()).shortValue();
/* 435 */     int length = ((Short)lengthOptional.get()).shortValue();
/*     */     
/* 437 */     int maxIndex = width * height * length;
/* 438 */     int minX = -Math.floorDiv(width, 2);
/* 439 */     int minY = -Math.floorDiv(height, 2);
/* 440 */     int minZ = -Math.floorDiv(length, 2);
/*     */     
/* 442 */     byte[] legacyBlockIds = blocksOptional.get();
/* 443 */     byte[] legacyBlockData = dataOptional.get();
/*     */     
/* 445 */     ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */     
/* 447 */     class_2680[] legacyBlocks = LegacyBlocks.getLegacyBlocks();
/*     */     
/* 449 */     for (int index = 0; index < maxIndex; index++) {
/* 450 */       int blockId = legacyBlockIds[index] & 0xFF;
/* 451 */       int blockData = legacyBlockData[index] & 0xFF;
/*     */       
/* 453 */       class_2680 blockState = legacyBlocks[blockId * 16 + blockData];
/* 454 */       if (blockState == null) {
/* 455 */         blockState = legacyBlocks[blockId * 16];
/* 456 */         if (blockState == null) {
/*     */           continue;
/*     */         }
/*     */       } 
/*     */       
/* 461 */       int x = index % width + minX;
/* 462 */       int z = index % width * length / width + minZ;
/* 463 */       int y = index / width * length + minY;
/*     */       
/* 465 */       chunkedBlockRegion.addBlockWithoutDirty(x, y, z, blockState);
/*     */       continue;
/*     */     } 
/* 468 */     class_2350[] directions = class_2350.values();
/* 469 */     class_2338.class_2339 mutableBlockPos1 = new class_2338.class_2339();
/* 470 */     class_2338.class_2339 mutableBlockPos2 = new class_2338.class_2339();
/*     */     
/* 472 */     ChunkedBlockRegion updatedRegion = new ChunkedBlockRegion();
/*     */     
/* 474 */     chunkedBlockRegion.forEachEntry((x, y, z, block) -> {
/*     */           if (block.method_26204() instanceof net.minecraft.class_2320) {
/*     */             class_2756 half = (class_2756)block.method_11654((class_2769)class_2741.field_12533);
/*     */             
/*     */             if (half == class_2756.field_12609) {
/*     */               class_2680 below = chunkedBlockRegion.getBlockStateOrAir(x, y - 1, z);
/*     */               
/*     */               if (below.method_26204() instanceof net.minecraft.class_2320) {
/*     */                 block = (class_2680)below.method_11657((class_2769)class_2741.field_12533, (Comparable)class_2756.field_12609);
/*     */               }
/*     */             } 
/*     */           } else if (block.method_26204() instanceof net.minecraft.class_2323) {
/*     */             class_2756 half = (class_2756)block.method_11654((class_2769)class_2741.field_12533);
/*     */             if (half == class_2756.field_12609) {
/*     */               class_2680 below = chunkedBlockRegion.getBlockStateOrAir(x, y - 1, z);
/*     */               if (below.method_26204() instanceof net.minecraft.class_2323) {
/*     */                 block = (class_2680)block.method_11657((class_2769)class_2741.field_12481, below.method_11654((class_2769)class_2741.field_12481));
/*     */                 block = (class_2680)block.method_11657((class_2769)class_2741.field_12537, below.method_11654((class_2769)class_2741.field_12537));
/*     */               } 
/*     */             } else {
/*     */               class_2680 above = chunkedBlockRegion.getBlockStateOrAir(x, y + 1, z);
/*     */               if (above.method_26204() instanceof net.minecraft.class_2323) {
/*     */                 block = (class_2680)block.method_11657((class_2769)class_2741.field_12520, above.method_11654((class_2769)class_2741.field_12520));
/*     */                 block = (class_2680)block.method_11657((class_2769)class_2741.field_12484, above.method_11654((class_2769)class_2741.field_12484));
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           updatedRegion.addBlock(x, y, z, block);
/*     */         });
/* 503 */     updatedRegion.forEachEntry((x, y, z, block) -> {
/*     */           try {
/*     */             for (class_2350 direction : directions) {
/*     */               mutableBlockPos1.method_10103(x, y, z);
/*     */               mutableBlockPos2.method_25505((class_2382)mutableBlockPos1, direction);
/*     */               block = class_2843.method_12351(block, direction, (class_1936)updatedRegion, (class_2338)mutableBlockPos1, (class_2338)mutableBlockPos2);
/*     */             } 
/* 510 */           } catch (Exception exception) {}
/*     */           
/*     */           chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block);
/*     */         });
/* 514 */     chunkedBlockRegion.dirtyAll();
/* 515 */     return (ClipboardObject)new ClipboardObject.Anonymous(chunkedBlockRegion, (Long2ObjectMap)new Long2ObjectOpenHashMap(), List.of(), "", 45.0F, true, compoundTag);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\schematic\SchematicLoader.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */