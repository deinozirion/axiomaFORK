/*     */ package com.moulberry.axiom.datagen;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2510;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_4719;
/*     */ import net.minecraft.class_7923;
/*     */ import net.minecraft.class_7924;
/*     */ import net.minecraft.class_8177;
/*     */ 
/*     */ public class MaterialBlockTagGenerator {
/*  18 */   public static final Map<class_2248, String> blockToMaterialMap = Map.ofEntries(new Map.Entry[] { 
/*  19 */         Map.entry(class_2246.field_10340, "stone"), 
/*  20 */         Map.entry(class_2246.field_10277, "stone"), 
/*  21 */         Map.entry(class_2246.field_10360, "stone"), 
/*  22 */         Map.entry(class_2246.field_10445, "cobblestone"), 
/*  23 */         Map.entry(class_2246.field_9989, "cobblestone"), 
/*  24 */         Map.entry(class_2246.field_10492, "cobblestone"), 
/*  25 */         Map.entry(class_2246.field_28888, "deepslate"), 
/*  26 */         Map.entry(class_2246.field_29224, "deepslate"), 
/*  27 */         Map.entry(class_2246.field_28904, "deepslate"), 
/*  28 */         Map.entry(class_2246.field_38420, "deepslate"), 
/*  29 */         Map.entry(class_2246.field_29031, "deepslate"), 
/*  30 */         Map.entry(class_2246.field_28892, "deepslate"), 
/*  31 */         Map.entry(class_2246.field_28896, "deepslate"), 
/*  32 */         Map.entry(class_2246.field_29223, "deepslate"), 
/*  33 */         Map.entry(class_2246.field_28900, "deepslate"), 
/*  34 */         Map.entry(class_2246.field_29222, "deepslate"), 
/*  35 */         Map.entry(class_2246.field_10104, "bricks"), 
/*  36 */         Map.entry(class_2246.field_10056, "stone_brick"), 
/*  37 */         Map.entry(class_2246.field_10065, "stone_brick"), 
/*  38 */         Map.entry(class_2246.field_10416, "stone_brick"), 
/*  39 */         Map.entry(class_2246.field_10552, "stone_brick"), 
/*  40 */         Map.entry(class_2246.field_10387, "stone_brick"), 
/*  41 */         Map.entry(class_2246.field_10480, "stone_brick"), 
/*  42 */         Map.entry(class_2246.field_10100, "stone_brick"), 
/*  43 */         Map.entry(class_2246.field_10176, "stone_brick"), 
/*  44 */         Map.entry(class_2246.field_37557, "mud_brick"), 
/*  45 */         Map.entry(class_2246.field_10266, "nether_brick"), 
/*  46 */         Map.entry(class_2246.field_23866, "nether_brick"), 
/*  47 */         Map.entry(class_2246.field_23867, "nether_brick"), 
/*  48 */         Map.entry(class_2246.field_9986, "nether_brick"), 
/*  49 */         Map.entry(class_2246.field_9979, "sandstone"), 
/*  50 */         Map.entry(class_2246.field_10467, "sandstone"), 
/*  51 */         Map.entry(class_2246.field_10292, "sandstone"), 
/*  52 */         Map.entry(class_2246.field_10361, "sandstone"), 
/*  53 */         Map.entry(class_2246.field_10344, "sandstone"), 
/*  54 */         Map.entry(class_2246.field_10483, "sandstone"), 
/*  55 */         Map.entry(class_2246.field_10117, "sandstone"), 
/*  56 */         Map.entry(class_2246.field_10518, "sandstone"), 
/*  57 */         Map.entry(class_2246.field_10161, "oak"), 
/*  58 */         Map.entry(class_2246.field_10298, "oak"), 
/*  59 */         Map.entry(class_2246.field_9975, "spruce"), 
/*  60 */         Map.entry(class_2246.field_10148, "birch"), 
/*  61 */         Map.entry(class_2246.field_10218, "acacia"), 
/*  62 */         Map.entry(class_2246.field_10211, "bamboo"), 
/*  63 */         Map.entry(class_2246.field_40294, "bamboo"), 
/*  64 */         Map.entry(class_2246.field_41072, "bamboo"), 
/*  65 */         Map.entry(class_2246.field_40295, "bamboo"), 
/*  66 */         Map.entry(class_2246.field_41073, "bamboo"), 
/*  67 */         Map.entry(class_2246.field_42751, "cherry"), 
/*  68 */         Map.entry(class_2246.field_22126, "crimson"), 
/*  69 */         Map.entry(class_2246.field_22118, "crimson"), 
/*  70 */         Map.entry(class_2246.field_22119, "crimson"), 
/*  71 */         Map.entry(class_2246.field_22505, "crimson"), 
/*  72 */         Map.entry(class_2246.field_22506, "crimson"), 
/*  73 */         Map.entry(class_2246.field_22127, "warped"), 
/*  74 */         Map.entry(class_2246.field_22111, "warped"), 
/*  75 */         Map.entry(class_2246.field_22112, "warped"), 
/*  76 */         Map.entry(class_2246.field_22503, "warped"), 
/*  77 */         Map.entry(class_2246.field_22504, "warped"), 
/*     */         
/*  79 */         Map.entry(class_2246.field_54735, "pale_oak"),
/*     */         
/*  81 */         Map.entry(class_2246.field_10075, "dark_oak"), 
/*  82 */         Map.entry(class_2246.field_10334, "jungle"), 
/*  83 */         Map.entry(class_2246.field_37577, "mangrove"), 
/*  84 */         Map.entry(class_2246.field_37546, "mangrove"), 
/*  85 */         Map.entry(class_2246.field_37547, "mangrove"), 
/*  86 */         Map.entry(class_2246.field_10153, "quartz"), 
/*  87 */         Map.entry(class_2246.field_9978, "quartz"), 
/*  88 */         Map.entry(class_2246.field_10044, "quartz"), 
/*  89 */         Map.entry(class_2246.field_10437, "quartz"), 
/*  90 */         Map.entry(class_2246.field_23868, "quartz"), 
/*  91 */         Map.entry(class_2246.field_10135, "prismarine"), 
/*  92 */         Map.entry(class_2246.field_10006, "prismarine"), 
/*  93 */         Map.entry(class_2246.field_10297, "prismarine"), 
/*  94 */         Map.entry(class_2246.field_10286, "purpur"), 
/*  95 */         Map.entry(class_2246.field_10505, "purpur"), 
/*  96 */         Map.entry(class_2246.field_10474, "granite"), 
/*  97 */         Map.entry(class_2246.field_10289, "granite"), 
/*  98 */         Map.entry(class_2246.field_10508, "diorite"), 
/*  99 */         Map.entry(class_2246.field_10346, "diorite"), 
/* 100 */         Map.entry(class_2246.field_10115, "andesite"), 
/* 101 */         Map.entry(class_2246.field_10093, "andesite"), 
/* 102 */         Map.entry(class_2246.field_23869, "blackstone"), 
/* 103 */         Map.entry(class_2246.field_23880, "blackstone"), 
/* 104 */         Map.entry(class_2246.field_23873, "blackstone"), 
/* 105 */         Map.entry(class_2246.field_23876, "blackstone"), 
/* 106 */         Map.entry(class_2246.field_23874, "blackstone"), 
/* 107 */         Map.entry(class_2246.field_23875, "blackstone"), 
/* 108 */         Map.entry(class_2246.field_10471, "end_stone"), 
/* 109 */         Map.entry(class_2246.field_10462, "end_stone"), 
/* 110 */         Map.entry(class_2246.field_27119, "copper"), 
/* 111 */         Map.entry(class_2246.field_33509, "copper"), 
/* 112 */         Map.entry(class_2246.field_27124, "copper"), 
/* 113 */         Map.entry(class_2246.field_27116, "copper"), 
/* 114 */         Map.entry(class_2246.field_27121, "copper"), 
/* 115 */         Map.entry(class_2246.field_27117, "copper"), 
/* 116 */         Map.entry(class_2246.field_27122, "copper"), 
/* 117 */         Map.entry(class_2246.field_27118, "copper"), 
/* 118 */         Map.entry(class_2246.field_27123, "copper"), 
/*     */         
/* 120 */         Map.entry(class_2246.field_27133, "copper"), 
/* 121 */         Map.entry(class_2246.field_27134, "copper"), 
/* 122 */         Map.entry(class_2246.field_27135, "copper"), 
/* 123 */         Map.entry(class_2246.field_33407, "copper"), 
/* 124 */         Map.entry(class_2246.field_27138, "copper"), 
/* 125 */         Map.entry(class_2246.field_33408, "copper"), 
/* 126 */         Map.entry(class_2246.field_27136, "copper"), 
/* 127 */         Map.entry(class_2246.field_27137, "copper"), 
/*     */ 
/*     */         
/* 130 */         Map.entry(class_2246.field_47054, "copper"), 
/* 131 */         Map.entry(class_2246.field_47055, "copper"), 
/* 132 */         Map.entry(class_2246.field_47056, "copper"), 
/* 133 */         Map.entry(class_2246.field_47057, "copper"), 
/* 134 */         Map.entry(class_2246.field_47058, "copper"), 
/* 135 */         Map.entry(class_2246.field_47059, "copper"), 
/* 136 */         Map.entry(class_2246.field_47060, "copper"), 
/* 137 */         Map.entry(class_2246.field_47061, "copper"), 
/*     */         
/* 139 */         Map.entry(class_2246.field_47072, "copper"), 
/* 140 */         Map.entry(class_2246.field_47073, "copper"), 
/* 141 */         Map.entry(class_2246.field_47074, "copper"), 
/* 142 */         Map.entry(class_2246.field_47075, "copper"), 
/* 143 */         Map.entry(class_2246.field_47076, "copper"), 
/* 144 */         Map.entry(class_2246.field_47077, "copper"), 
/* 145 */         Map.entry(class_2246.field_47078, "copper"), 
/* 146 */         Map.entry(class_2246.field_47079, "copper"), 
/*     */         
/* 148 */         Map.entry(class_2246.field_47064, "copper"), 
/* 149 */         Map.entry(class_2246.field_47065, "copper"), 
/* 150 */         Map.entry(class_2246.field_47066, "copper"), 
/* 151 */         Map.entry(class_2246.field_47067, "copper"), 
/* 152 */         Map.entry(class_2246.field_47068, "copper"), 
/* 153 */         Map.entry(class_2246.field_47069, "copper"), 
/* 154 */         Map.entry(class_2246.field_47070, "copper"), 
/* 155 */         Map.entry(class_2246.field_47071, "copper"),
/*     */ 
/*     */         
/* 158 */         Map.entry(class_2246.field_10085, "iron"), 
/* 159 */         Map.entry(class_2246.field_33508, "iron"), 
/* 160 */         Map.entry(class_2246.field_10576, "iron"), 
/* 161 */         Map.entry(class_2246.field_10205, "gold"), 
/* 162 */         Map.entry(class_2246.field_33510, "gold"), 
/* 163 */         Map.entry(class_2246.field_10415, "terracotta"), 
/*     */ 
/*     */         
/* 166 */         Map.entry(class_2246.field_27165, "tuff"), 
/* 167 */         Map.entry(class_2246.field_47034, "tuff"), 
/* 168 */         Map.entry(class_2246.field_47030, "tuff"), 
/* 169 */         Map.entry(class_2246.field_47035, "tuff"), 
/* 170 */         Map.entry(class_2246.field_47039, "tuff"), 
/*     */ 
/*     */ 
/*     */         
/* 174 */         Map.entry(class_2246.field_55053, "resin"), 
/* 175 */         Map.entry(class_2246.field_55054, "resin"), 
/* 176 */         Map.entry(class_2246.field_55059, "resin"), 
/* 177 */         Map.entry(class_2246.field_55058, "resin") });
/*     */ 
/*     */ 
/*     */   
/* 181 */   public static final Map<class_8177, String> setTypeToMaterialMap = Map.ofEntries(new Map.Entry[] { 
/* 182 */         Map.entry(class_8177.field_42819, "iron"), 
/*     */         
/* 184 */         Map.entry(class_8177.field_47100, "copper"), 
/*     */         
/* 186 */         Map.entry(class_8177.field_42820, "gold"), 
/* 187 */         Map.entry(class_8177.field_42821, "stone"), 
/* 188 */         Map.entry(class_8177.field_42822, "blackstone"), 
/* 189 */         Map.entry(class_8177.field_42823, "oak"), 
/* 190 */         Map.entry(class_8177.field_42824, "spruce"), 
/* 191 */         Map.entry(class_8177.field_42825, "birch"), 
/* 192 */         Map.entry(class_8177.field_42826, "acacia"), 
/* 193 */         Map.entry(class_8177.field_42827, "cherry"), 
/* 194 */         Map.entry(class_8177.field_42828, "jungle"), 
/*     */         
/* 196 */         Map.entry(class_8177.field_54792, "pale_oak"), 
/*     */         
/* 198 */         Map.entry(class_8177.field_42829, "dark_oak"), 
/* 199 */         Map.entry(class_8177.field_42830, "crimson"), 
/* 200 */         Map.entry(class_8177.field_42831, "warped"), 
/* 201 */         Map.entry(class_8177.field_42832, "mangrove"), 
/* 202 */         Map.entry(class_8177.field_42833, "bamboo") });
/*     */ 
/*     */   
/* 205 */   public static final Map<class_4719, String> woodTypeToMaterialMap = Map.ofEntries(new Map.Entry[] { 
/* 206 */         Map.entry(class_4719.field_21676, "oak"), 
/* 207 */         Map.entry(class_4719.field_21677, "spruce"), 
/* 208 */         Map.entry(class_4719.field_21678, "birch"), 
/* 209 */         Map.entry(class_4719.field_21679, "acacia"), 
/* 210 */         Map.entry(class_4719.field_42837, "cherry"), 
/* 211 */         Map.entry(class_4719.field_21680, "jungle"), 
/*     */         
/* 213 */         Map.entry(class_4719.field_54795, "pale_oak"), 
/*     */         
/* 215 */         Map.entry(class_4719.field_21681, "dark_oak"), 
/* 216 */         Map.entry(class_4719.field_22183, "crimson"), 
/* 217 */         Map.entry(class_4719.field_22184, "warped"), 
/* 218 */         Map.entry(class_4719.field_37657, "mangrove"), 
/* 219 */         Map.entry(class_4719.field_40350, "bamboo") });
/*     */ 
/*     */   
/*     */   public static void addTags(class_7225.class_7874 arg, AxiomTagCreator<class_2248> builderFunction) {
/* 223 */     for (class_2248 block : class_7923.field_41175) {
/* 224 */       class_2960 location = ((class_5321)block.method_40142().method_40230().get()).method_29177();
/* 225 */       if (block instanceof class_2323) { class_2323 doorBlock = (class_2323)block;
/* 226 */         String material = setTypeToMaterialMap.get(doorBlock.field_42757);
/* 227 */         forMaterial(material).add(block); continue; }
/* 228 */        if (block instanceof class_2533) { class_2533 trapDoorBlock = (class_2533)block;
/* 229 */         String material = setTypeToMaterialMap.get(trapDoorBlock.field_42779);
/* 230 */         forMaterial(material).add(block); continue; }
/* 231 */        if (block instanceof class_2231) { class_2231 pressurePlateBlock = (class_2231)block;
/* 232 */         String material = setTypeToMaterialMap.get(pressurePlateBlock.field_42726);
/* 233 */         forMaterial(material).add(block); continue; }
/* 234 */        if (block instanceof class_2510) { class_2510 stairBlock = (class_2510)block;
/* 235 */         String material = blockToMaterialMap.get(stairBlock.field_11579);
/* 236 */         if (material == null) {
/* 237 */           throw new RuntimeException("Missing material for: " + String.valueOf(stairBlock.field_11579));
/*     */         }
/*     */         
/* 240 */         Set<class_2248> set = forMaterial(material);
/* 241 */         set.add(block);
/*     */         
/* 243 */         String ns = location.method_12836();
/* 244 */         String path = location.method_12832();
/*     */         
/* 246 */         Objects.requireNonNull(set); class_7923.field_41175.method_17966(class_2960.method_60655(ns, path.replace("_stairs", "_slab"))).ifPresent(set::add);
/*     */         
/* 248 */         Objects.requireNonNull(set); class_7923.field_41175.method_17966(class_2960.method_60655(ns, path.replace("_stairs", "_wall"))).ifPresent(set::add);
/*     */         
/* 250 */         Objects.requireNonNull(set); class_7923.field_41175.method_17966(class_2960.method_60655(ns, path.replace("_stairs", "_fence"))).ifPresent(set::add); continue; }
/* 251 */        if (blockToMaterialMap.containsKey(block)) {
/* 252 */         forMaterial(blockToMaterialMap.get(block)).add(block); continue;
/* 253 */       }  if (block instanceof net.minecraft.class_2366 || location.method_12832().endsWith("_terracotta")) {
/* 254 */         forMaterial("terracotta").add(block);
/*     */       }
/*     */     } 
/*     */     
/* 258 */     for (Map.Entry<class_2248, String> entry : blockToMaterialMap.entrySet()) {
/* 259 */       class_2960 location = ((class_5321)((class_2248)entry.getKey()).method_40142().method_40230().get()).method_29177();
/* 260 */       String ns = location.method_12836();
/* 261 */       String path = location.method_12832();
/* 262 */       class_7923.field_41175.method_17966(class_2960.method_60655(ns, path + "_slab"))
/* 263 */         .ifPresent(block -> forMaterial((String)entry.getValue()).add(block));
/* 264 */       class_7923.field_41175.method_17966(class_2960.method_60655(ns, path + "_wall"))
/* 265 */         .ifPresent(block -> forMaterial((String)entry.getValue()).add(block));
/*     */     } 
/*     */     
/* 268 */     class_8177.method_49232().forEach(type -> {
/*     */           String material = setTypeToMaterialMap.get(type);
/*     */           
/*     */           String name = type.comp_1289();
/*     */           
/*     */           List<Optional<class_2248>> blocks = new ArrayList<>();
/*     */           
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_stairs")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_slab")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_fence")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_fence_gate")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_door")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_trapdoor")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_pressure_plate")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_button")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_sign")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_wall_sign")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_hanging_sign")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_wall_hanging_sign")));
/*     */           LinkedHashSet<class_2248> builder = forMaterial(material);
/*     */           blocks.forEach(());
/*     */         });
/* 290 */     class_4719.method_24026().forEach(type -> {
/*     */           String material = woodTypeToMaterialMap.get(type);
/*     */           
/*     */           String name = type.comp_1299();
/*     */           
/*     */           List<Optional<class_2248>> blocks = new ArrayList<>();
/*     */           
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_log")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_wood")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", "stripped_" + name + "_log")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", "stripped_" + name + "_wood")));
/*     */           blocks.add(class_7923.field_41175.method_17966(class_2960.method_60655("minecraft", name + "_planks")));
/*     */           LinkedHashSet<class_2248> builder = forMaterial(material);
/*     */           blocks.forEach(());
/*     */         });
/* 305 */     for (Map.Entry<String, LinkedHashSet<class_2248>> entry : materialMap.entrySet()) {
/* 306 */       boolean containsStairVariant = false;
/* 307 */       boolean containsSlabVariant = false;
/*     */       
/* 309 */       for (class_2248 block : entry.getValue()) {
/* 310 */         containsStairVariant |= block instanceof class_2510;
/* 311 */         containsSlabVariant |= block instanceof net.minecraft.class_2482;
/*     */       } 
/*     */       
/* 314 */       if ((containsStairVariant || containsSlabVariant) && (
/* 315 */         !containsStairVariant || !containsSlabVariant)) {
/* 316 */         throw new RuntimeException((String)entry.getKey() + " contained one variant, but not the other\ncontainsStairVariant = " + (String)entry.getKey() + "\ncontainsSlabVariant = " + containsStairVariant + "\n");
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 322 */       AxiomTagAppender<class_2248> axiomTagAppender = builderFunction.create(
/* 323 */           class_6862.method_40092(class_7924.field_41254, class_2960.method_60655("material", entry.getKey())));
/*     */       
/* 325 */       for (class_2248 block : entry.getValue()) {
/* 326 */         axiomTagAppender.add(block);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 332 */     AxiomTagAppender<class_2248> builder = builderFunction.create(
/* 333 */         class_6862.method_40092(class_7924.field_41254, class_2960.method_60655("material", "wood")));
/*     */ 
/*     */     
/* 336 */     class_4719.method_24026().forEach(type -> {
/*     */           String material = woodTypeToMaterialMap.get(type);
/*     */ 
/*     */           
/*     */           builder.addTag(class_6862.method_40092(class_7924.field_41254, class_2960.method_60655("material", material)));
/*     */         });
/*     */     
/* 343 */     for (class_2248 block : class_7923.field_41175) {
/* 344 */       boolean inMaterial = false;
/* 345 */       for (LinkedHashSet<class_2248> set : materialMap.values()) {
/* 346 */         if (set.contains(block)) {
/* 347 */           if (inMaterial) {
/* 348 */             throw new RuntimeException(String.valueOf(block) + " is in two materials at once!");
/*     */           }
/* 350 */           inMaterial = true;
/*     */         } 
/*     */       } 
/*     */       
/* 354 */       if (inMaterial)
/*     */         continue; 
/* 356 */       if (block instanceof class_2510 || block instanceof net.minecraft.class_2482 || block instanceof net.minecraft.class_2544) {
/* 357 */         throw new RuntimeException(String.valueOf(block) + " is missing a material!");
/*     */       }
/*     */       
/* 360 */       if (block instanceof net.minecraft.class_2473 || 
/* 361 */         block instanceof net.minecraft.class_2202 || 
/* 362 */         block instanceof net.minecraft.class_2362 || 
/* 363 */         block instanceof net.minecraft.class_2397 || 
/* 364 */         block instanceof net.minecraft.class_3713 || 
/* 365 */         block instanceof net.minecraft.class_3718 || 
/* 366 */         block instanceof net.minecraft.class_4849 || 
/* 367 */         block instanceof net.minecraft.class_4771 || 
/* 368 */         block instanceof net.minecraft.class_4774)
/* 369 */         continue;  String path = ((class_5321)block.method_40142().method_40230().get()).method_29177().method_12832();
/* 370 */       if (path.endsWith("_ore") || 
/* 371 */         path.equals("warped_wart_block") || 
/* 372 */         path.equals("crimson_wart_block") || 
/* 373 */         path.equals("lodestone"))
/*     */         continue; 
/* 375 */       for (String material : blockToMaterialMap.values()) {
/* 376 */         if ((!material.equals("stone") || !path.contains("redstone")) && (
/* 377 */           !material.equals("stone") || !path.contains("glowstone")) && (
/* 378 */           !material.equals("stone") || !path.contains("sandstone")) && (
/* 379 */           !material.equals("stone") || !path.contains("dripstone")) && 
/* 380 */           path.contains(material)) {
/* 381 */           throw new RuntimeException(String.valueOf(block) + " contains '" + String.valueOf(block) + "'. Should it be part of the '" + material + "' material?");
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/* 387 */   private static final Map<String, LinkedHashSet<class_2248>> materialMap = new HashMap<>();
/*     */   private static LinkedHashSet<class_2248> forMaterial(String material) {
/* 389 */     if (!blockToMaterialMap.values().contains(material)) {
/* 390 */       throw new RuntimeException("Unknown material: " + material);
/*     */     }
/* 392 */     return materialMap.computeIfAbsent(material, type -> new LinkedHashSet());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\datagen\MaterialBlockTagGenerator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */