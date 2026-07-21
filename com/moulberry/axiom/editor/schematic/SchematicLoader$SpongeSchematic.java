/*     */ package com.moulberry.axiom.editor.schematic;
/*     */ 
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.utils.NbtHelper;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class SpongeSchematic
/*     */   extends Record
/*     */ {
/*     */   private final int dataVersion;
/*     */   private final int width;
/*     */   private final int height;
/*     */   private final int length;
/*     */   private final String name;
/*     */   private final class_2487 palette;
/*     */   private final byte[] blockData;
/*     */   private final class_2499 blockEntities;
/*     */   private final class_2487 remainingTag;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #59	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #59	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #59	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lcom/moulberry/axiom/editor/schematic/SchematicLoader$SpongeSchematic;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   SpongeSchematic(int dataVersion, int width, int height, int length, String name, class_2487 palette, byte[] blockData, class_2499 blockEntities, class_2487 remainingTag) {
/*  59 */     this.dataVersion = dataVersion; this.width = width; this.height = height; this.length = length; this.name = name; this.palette = palette; this.blockData = blockData; this.blockEntities = blockEntities; this.remainingTag = remainingTag; } public int dataVersion() { return this.dataVersion; } public int width() { return this.width; } public int height() { return this.height; } public int length() { return this.length; } public String name() { return this.name; } public class_2487 palette() { return this.palette; } public byte[] blockData() { return this.blockData; } public class_2499 blockEntities() { return this.blockEntities; } public class_2487 remainingTag() { return this.remainingTag; }
/*     */   
/*     */   public static SpongeSchematic parse(class_2487 compoundTag) {
/*  62 */     Optional<Integer> versionOptional = VersionUtilsNbt.helperCompoundTagGetInt(compoundTag, "Version");
/*     */     
/*  64 */     if (versionOptional.isEmpty()) {
/*  65 */       throw new SchematicLoader.SchematicLoadException("Missing 'Version' int tag");
/*     */     }
/*     */     
/*  68 */     int version = ((Integer)versionOptional.get()).intValue();
/*  69 */     if (version == 2)
/*  70 */       return parseV2(compoundTag); 
/*  71 */     if (version == 3) {
/*  72 */       return parseV3(compoundTag);
/*     */     }
/*  74 */     throw new SchematicLoader.SchematicLoadException("Unsupported version, expected 2 or 3, but got " + version);
/*     */   }
/*     */ 
/*     */   
/*     */   public static SpongeSchematic parseV2(class_2487 compoundTag) {
/*  79 */     Optional<Integer> dataVersionOptional = VersionUtilsNbt.helperCompoundTagGetInt(compoundTag, "DataVersion");
/*  80 */     if (dataVersionOptional.isEmpty()) {
/*  81 */       throw new SchematicLoader.SchematicLoadException("Missing 'DataVersion' int tag");
/*     */     }
/*  83 */     Optional<Short> widthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Width");
/*  84 */     if (widthOptional.isEmpty()) {
/*  85 */       throw new SchematicLoader.SchematicLoadException("Missing 'Width' short tag");
/*     */     }
/*  87 */     Optional<Short> heightOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Height");
/*  88 */     if (heightOptional.isEmpty()) {
/*  89 */       throw new SchematicLoader.SchematicLoadException("Missing 'Height' short tag");
/*     */     }
/*  91 */     Optional<Short> lengthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Length");
/*  92 */     if (lengthOptional.isEmpty()) {
/*  93 */       throw new SchematicLoader.SchematicLoadException("Missing 'Length' short tag");
/*     */     }
/*  95 */     Optional<class_2487> paletteOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Palette");
/*  96 */     if (paletteOptional.isEmpty()) {
/*  97 */       throw new SchematicLoader.SchematicLoadException("Missing 'Palette' compound tag");
/*     */     }
/*  99 */     Optional<byte[]> blockDataOptional = VersionUtilsNbt.helperCompoundTagGetByteArray(compoundTag, "BlockData");
/* 100 */     if (blockDataOptional.isEmpty()) {
/* 101 */       throw new SchematicLoader.SchematicLoadException("Missing 'BlockData' byte array tag");
/*     */     }
/*     */     
/* 104 */     int schematicDataVersion = ((Integer)dataVersionOptional.get()).intValue();
/* 105 */     class_2487 palette = paletteOptional.get();
/* 106 */     byte[] blockData = blockDataOptional.get();
/*     */     
/* 108 */     String name = "";
/* 109 */     Optional<class_2487> metadataOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Metadata");
/* 110 */     if (metadataOptional.isPresent()) {
/* 111 */       class_2487 metadata = metadataOptional.get();
/* 112 */       name = VersionUtilsNbt.helperCompoundTagGetString(metadata, "Name").orElse("");
/*     */     } 
/*     */     
/* 115 */     int width = ((Short)widthOptional.get()).shortValue() & 0xFFFF;
/* 116 */     int height = ((Short)heightOptional.get()).shortValue() & 0xFFFF;
/* 117 */     int length = ((Short)lengthOptional.get()).shortValue() & 0xFFFF;
/*     */     
/* 119 */     class_2499 blockEntities = NbtHelper.getList(compoundTag, "BlockEntities", 10);
/*     */     
/* 121 */     class_2487 remaining = compoundTag.method_10553();
/*     */ 
/*     */     
/* 124 */     compoundTag.method_10551("Version");
/* 125 */     compoundTag.method_10551("DataVersion");
/* 126 */     compoundTag.method_10551("Palette");
/* 127 */     compoundTag.method_10551("PaletteMax");
/* 128 */     compoundTag.method_10551("BlockData");
/* 129 */     compoundTag.method_10551("Width");
/* 130 */     compoundTag.method_10551("Height");
/* 131 */     compoundTag.method_10551("Length");
/* 132 */     compoundTag.method_10551("BlockEntities");
/*     */     
/* 134 */     return new SpongeSchematic(schematicDataVersion, width, height, length, name, palette, blockData, blockEntities, remaining);
/*     */   }
/*     */   
/*     */   public static SpongeSchematic parseV3(class_2487 compoundTag) {
/* 138 */     Optional<Integer> dataVersionOptional = VersionUtilsNbt.helperCompoundTagGetInt(compoundTag, "DataVersion");
/* 139 */     if (dataVersionOptional.isEmpty()) {
/* 140 */       throw new SchematicLoader.SchematicLoadException("Missing 'DataVersion' int tag");
/*     */     }
/* 142 */     Optional<Short> widthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Width");
/* 143 */     if (widthOptional.isEmpty()) {
/* 144 */       throw new SchematicLoader.SchematicLoadException("Missing 'Width' short tag");
/*     */     }
/* 146 */     Optional<Short> heightOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Height");
/* 147 */     if (heightOptional.isEmpty()) {
/* 148 */       throw new SchematicLoader.SchematicLoadException("Missing 'Height' short tag");
/*     */     }
/* 150 */     Optional<Short> lengthOptional = VersionUtilsNbt.helperCompoundTagGetShort(compoundTag, "Length");
/* 151 */     if (lengthOptional.isEmpty()) {
/* 152 */       throw new SchematicLoader.SchematicLoadException("Missing 'Length' short tag");
/*     */     }
/* 154 */     Optional<class_2487> blocksOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Blocks");
/* 155 */     if (blocksOptional.isEmpty()) {
/* 156 */       throw new SchematicLoader.SchematicLoadException("Missing 'Blocks' compound tag");
/*     */     }
/* 158 */     class_2487 blocks = blocksOptional.get();
/*     */     
/* 160 */     Optional<class_2487> paletteOptional = VersionUtilsNbt.helperCompoundTagGetCompound(blocks, "Palette");
/* 161 */     if (paletteOptional.isEmpty()) {
/* 162 */       throw new SchematicLoader.SchematicLoadException("Missing 'Palette' compound tag inside 'Blocks'");
/*     */     }
/* 164 */     Optional<byte[]> dataOptional = VersionUtilsNbt.helperCompoundTagGetByteArray(blocks, "Data");
/* 165 */     if (dataOptional.isEmpty()) {
/* 166 */       throw new SchematicLoader.SchematicLoadException("Missing 'Data' byte array tag inside 'Blocks'");
/*     */     }
/*     */     
/* 169 */     int schematicDataVersion = ((Integer)dataVersionOptional.get()).intValue();
/* 170 */     class_2487 palette = paletteOptional.get();
/* 171 */     byte[] blockData = dataOptional.get();
/*     */     
/* 173 */     String name = "";
/* 174 */     Optional<class_2487> metadataOptional = VersionUtilsNbt.helperCompoundTagGetCompound(compoundTag, "Metadata");
/* 175 */     if (metadataOptional.isPresent()) {
/* 176 */       class_2487 metadata = metadataOptional.get();
/* 177 */       name = VersionUtilsNbt.helperCompoundTagGetString(metadata, "Name").orElse("");
/*     */     } 
/*     */     
/* 180 */     int width = ((Short)widthOptional.get()).shortValue() & 0xFFFF;
/* 181 */     int height = ((Short)heightOptional.get()).shortValue() & 0xFFFF;
/* 182 */     int length = ((Short)lengthOptional.get()).shortValue() & 0xFFFF;
/*     */     
/* 184 */     class_2499 blockEntities = NbtHelper.getList(compoundTag, "BlockEntities", 10);
/*     */     
/* 186 */     class_2487 remaining = compoundTag.method_10553();
/*     */ 
/*     */     
/* 189 */     compoundTag.method_10551("Version");
/* 190 */     compoundTag.method_10551("DataVersion");
/* 191 */     compoundTag.method_10551("BlockData");
/* 192 */     compoundTag.method_10551("Width");
/* 193 */     compoundTag.method_10551("Height");
/* 194 */     compoundTag.method_10551("Length");
/* 195 */     compoundTag.method_10551("Blocks");
/*     */     
/* 197 */     return new SpongeSchematic(schematicDataVersion, width, height, length, name, palette, blockData, blockEntities, remaining);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\schematic\SchematicLoader$SpongeSchematic.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */