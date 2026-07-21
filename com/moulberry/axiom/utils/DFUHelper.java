/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import net.minecraft.class_1208;
/*     */ import net.minecraft.class_155;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2359;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2499;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3551;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DFUHelper
/*     */ {
/*  29 */   public static final int DATA_VERSION = class_155.method_16673().method_37912().method_38494();
/*     */ 
/*     */ 
/*     */   
/*     */   public static void checkContainerFormat() {
/*     */     class_2487 compoundTag;
/*  35 */     class_2841<class_2680> container = new class_2841((class_2359)class_2248.field_10651, class_2246.field_10560.method_9564(), class_2841.class_6563.field_34569);
/*     */     
/*  37 */     class_2520 encoded = (class_2520)VersionUtils.getOrThrow(BlockBuffer.getCodecForEmptyBlockState(BlockBuffer.EMPTY_STATE).encodeStart((DynamicOps)class_2509.field_11560, container));
/*     */     
/*  39 */     if (encoded instanceof class_2487) { compoundTag = (class_2487)encoded; } else { throw new RuntimeException("Encoded PalettedContainer isn't a CompoundTag"); }
/*  40 */      if (!hasExpectedPaletteTag(compoundTag)) throw new RuntimeException("Encoded PalettedContainer doesn't have palette");
/*     */     
/*  42 */     class_2499 paletteList = NbtHelper.getList(compoundTag, "palette", 10);
/*     */     
/*  44 */     if (paletteList.isEmpty()) throw new RuntimeException("Encoded PalettedContainer's palette is empty");
/*     */     
/*  46 */     for (class_2520 entry : paletteList) {
/*  47 */       class_2487 entryCompound; if (entry instanceof class_2487) { entryCompound = (class_2487)entry; }
/*  48 */       else { throw new RuntimeException("Encoded PalettedContainer's palette element isn't a CompoundTag"); }
/*     */       
/*  50 */       if (!entryCompound.method_10545("Name")) {
/*  51 */         throw new RuntimeException("Encoded PalettedContainer's palette element doesn't contain 'Name'");
/*     */       }
/*  53 */       if (!entryCompound.method_10545("Properties")) {
/*  54 */         throw new RuntimeException("Encoded PalettedContainer's palette element doesn't contain 'Properties'");
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class_2487 updatePalettedContainer(class_2487 tag, int fromVersion) {
/*  60 */     if (!hasExpectedPaletteTag(tag)) {
/*  61 */       Axiom.LOGGER.warn("'palette' tag missing from PalettedContainer NBT, unable to upgrade...");
/*  62 */       return tag;
/*     */     } 
/*     */     
/*  65 */     if (fromVersion == DATA_VERSION) return tag;
/*     */     
/*  67 */     tag = tag.method_10553();
/*     */     
/*  69 */     class_2499 newPalette = new class_2499();
/*  70 */     for (class_2520 entry : NbtHelper.getList(tag, "palette", 10)) {
/*  71 */       Dynamic<class_2520> dynamic = new Dynamic((DynamicOps)class_2509.field_11560, entry);
/*  72 */       Dynamic<class_2520> output = class_3551.method_15450().update(class_1208.field_5720, dynamic, fromVersion, DATA_VERSION);
/*  73 */       newPalette.add(output.getValue());
/*     */     } 
/*     */     
/*  76 */     tag.method_10566("palette", (class_2520)newPalette);
/*  77 */     return tag;
/*     */   }
/*     */   
/*     */   public static DataResult<class_2680> updateBlockState(class_2487 tag, int fromVersion) {
/*  81 */     Dynamic<class_2520> dynamic = new Dynamic((DynamicOps)class_2509.field_11560, tag);
/*  82 */     Dynamic<class_2520> output = class_3551.method_15450().update(class_1208.field_5720, dynamic, fromVersion, DATA_VERSION);
/*  83 */     return class_2680.field_24734.parse(output);
/*     */   }
/*     */   
/*     */   public static class_2487 createBlockTag(String input) throws CommandSyntaxException {
/*  87 */     class_2487 blockTag = new class_2487();
/*     */     
/*  89 */     StringReader reader = new StringReader(input);
/*  90 */     class_2960 blockResourceLocation = class_2960.method_12835(reader);
/*  91 */     blockTag.method_10582("Name", blockResourceLocation.toString());
/*     */     
/*  93 */     class_2487 properties = new class_2487();
/*     */     
/*  95 */     if (reader.canRead() && reader.peek() == '[') {
/*  96 */       reader.skip();
/*  97 */       reader.skipWhitespace();
/*  98 */       while (reader.canRead() && reader.peek() != ']') {
/*  99 */         reader.skipWhitespace();
/*     */         
/* 101 */         String property = reader.readString();
/* 102 */         if (!reader.canRead() || reader.peek() != '=') {
/* 103 */           throw new RuntimeException("Expected =");
/*     */         }
/*     */         
/* 106 */         reader.skip();
/* 107 */         reader.skipWhitespace();
/*     */         
/* 109 */         String value = reader.readString();
/*     */         
/* 111 */         properties.method_10582(property, value);
/*     */         
/* 113 */         reader.skipWhitespace();
/* 114 */         if (!reader.canRead())
/* 115 */           break;  if (reader.peek() == ',') {
/* 116 */           reader.skip();
/*     */           continue;
/*     */         } 
/* 119 */         if (reader.peek() == ']')
/*     */           break; 
/*     */       } 
/*     */     } 
/* 123 */     blockTag.method_10566("Properties", (class_2520)properties);
/* 124 */     return blockTag;
/*     */   }
/*     */   
/*     */   private static boolean hasExpectedPaletteTag(class_2487 tag) {
/* 128 */     if (!tag.method_10545("palette")) return false;
/*     */     
/* 130 */     class_2499 listTag = (class_2499)tag.method_10580("palette");
/* 131 */     if (listTag == null) return false;
/*     */     
/* 133 */     return (listTag.isEmpty() || listTag.method_10534(0).method_10711() == 10);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\DFUHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */