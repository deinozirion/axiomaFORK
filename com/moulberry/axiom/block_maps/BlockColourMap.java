/*     */ package com.moulberry.axiom.block_maps;
/*     */ 
/*     */ import com.harium.storage.kdtree.KDTree;
/*     */ import com.moulberry.axiom.DefaultBlocks;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.class_1921;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2464;
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2682;
/*     */ import net.minecraft.class_4696;
/*     */ import net.minecraft.class_7923;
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
/*     */ public class BlockColourMap
/*     */ {
/*  38 */   public static int FLAG_SOLID = 1;
/*  39 */   public static int FLAG_OPAQUE = 2;
/*  40 */   public static int FLAG_FULL_CUBE = 4;
/*  41 */   public static int FLAG_SAME_TEXTURE = 8;
/*  42 */   public static int FLAG_NO_ORES = 16;
/*  43 */   public static int FLAG_NO_GLAZED_TERRACOTTA = 32;
/*  44 */   public static int FLAG_NO_TILE_ENTITIES = 64;
/*     */   
/*  46 */   private static final KDTree<class_2680> tree = new KDTree(3);
/*  47 */   private static final Map<CustomBlock, double[]> colourMap = (Map)new HashMap<>();
/*  48 */   private static final Set<CustomBlock> sameTextureSet = new HashSet<>();
/*     */   
/*     */   private static boolean coloursDirty = true;
/*  51 */   private static int lastTreeFlags = -1;
/*     */   
/*     */   private static void recalculateColours() {
/*  54 */     if (!coloursDirty) {
/*     */       return;
/*     */     }
/*  57 */     coloursDirty = false;
/*     */     
/*  59 */     colourMap.clear();
/*  60 */     sameTextureSet.clear();
/*     */     
/*  62 */     LinkedHashSet<class_2680> blockStates = new LinkedHashSet<>();
/*     */     
/*  64 */     for (CustomBlock block : ServerCustomBlocks.customBlockMap.values()) {
/*  65 */       class_2680 defaultState = block.axiom$defaultCustomState().getVanillaState();
/*  66 */       blockStates.add(defaultState);
/*     */     } 
/*     */     
/*  69 */     for (class_2248 block : class_7923.field_41175) {
/*  70 */       class_2680 defaultState = DefaultBlocks.forBlock(block);
/*  71 */       blockStates.add(defaultState);
/*     */     } 
/*     */     
/*  74 */     List<BlockColourComputation.BlockColourResult> results = BlockColourComputation.calculateColours(blockStates);
/*     */     
/*  76 */     for (BlockColourComputation.BlockColourResult result : results) {
/*  77 */       CustomBlock customBlock = ServerCustomBlocks.getCustomOrVanillaStateFor(result.blockState()).getCustomBlock();
/*     */       
/*  79 */       double[] lab = { result.l(), result.a(), result.b() };
/*  80 */       colourMap.put(customBlock, lab);
/*     */       
/*  82 */       if (result.numTextures() <= 1) {
/*  83 */         sameTextureSet.add(customBlock);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void recalculateTree(int flags) {
/*  89 */     recalculateColours();
/*     */     
/*  91 */     if (lastTreeFlags == flags) {
/*     */       return;
/*     */     }
/*  94 */     lastTreeFlags = flags;
/*     */     
/*  96 */     tree.clear();
/*     */     
/*  98 */     for (Iterator<Map.Entry<CustomBlock, double[]>> iterator = colourMap.entrySet().iterator(); iterator.hasNext(); ) { Map.Entry<CustomBlock, double[]> entry = iterator.next();
/*  99 */       CustomBlock block = entry.getKey();
/* 100 */       double[] lab = entry.getValue();
/*     */       
/* 102 */       class_2680 defaultState = block.axiom$defaultCustomState().getVanillaState();
/*     */       
/* 104 */       if (defaultState.method_26217() != class_2464.field_11458 || 
/* 105 */         isHardIgnore(defaultState.method_26204()) || ((
/* 106 */         flags & FLAG_SOLID) != 0 && !isSolid(defaultState)) || ((
/* 107 */         flags & FLAG_OPAQUE) != 0 && !isOpaque(defaultState)) || ((
/* 108 */         flags & FLAG_FULL_CUBE) != 0 && !isFullCube(defaultState.method_26218((class_1922)class_2682.field_12294, class_2338.field_10980))) || ((
/* 109 */         flags & FLAG_SAME_TEXTURE) != 0 && !sameTextureSet.contains(block)) || ((
/* 110 */         flags & FLAG_NO_ORES) != 0 && isOre(defaultState)) || ((
/* 111 */         flags & FLAG_NO_GLAZED_TERRACOTTA) != 0 && isGlazedTerracotta(defaultState)) || ((
/* 112 */         flags & FLAG_NO_TILE_ENTITIES) != 0 && isTileEntity(defaultState)))
/*     */         continue; 
/* 114 */       tree.edit(lab, old -> {
/*     */             if (old != null) {
/*     */               String oldName = old.method_26204().method_40142().method_40237().method_29177().method_12832();
/*     */               String newName = defaultState.method_26204().method_40142().method_40237().method_29177().method_12832();
/*     */               return (oldName.length() <= newName.length()) ? old : defaultState;
/*     */             } 
/*     */             return defaultState;
/*     */           }); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void invalidateCache() {
/* 132 */     colourMap.clear();
/* 133 */     tree.clear();
/* 134 */     coloursDirty = true;
/* 135 */     lastTreeFlags = -1;
/*     */   }
/*     */   
/*     */   private static boolean isSolid(class_2680 blockState) {
/* 139 */     return blockState.method_51366();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isOpaque(class_2680 blockState) {
/* 146 */     return ((class_4696.method_23679(blockState) == class_1921.method_23577() || blockState.method_26204() instanceof net.minecraft.class_2372) && !(blockState.method_26204() instanceof net.minecraft.class_2397));
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isFullCube(class_265 shape) {
/* 151 */     return (shape == class_259.method_1077());
/*     */   }
/*     */   
/*     */   private static boolean isOre(class_2680 blockState) {
/* 155 */     return blockState.method_26204().method_40142().method_40237().method_29177().method_12832().contains("_ore");
/*     */   }
/*     */   
/*     */   private static boolean isGlazedTerracotta(class_2680 blockState) {
/* 159 */     return (blockState.method_26204() instanceof net.minecraft.class_2366 || blockState
/* 160 */       .method_26204().method_40142().method_40237().method_29177().method_12832().contains("_glazed_terracotta"));
/*     */   }
/*     */   
/*     */   private static boolean isTileEntity(class_2680 blockState) {
/* 164 */     return (blockState.method_31709() || blockState.method_26204() instanceof net.minecraft.class_2426);
/*     */   }
/*     */   
/*     */   public static boolean isHardIgnore(class_2248 block) {
/* 168 */     return (block instanceof net.minecraft.class_2384 || block == class_2246.field_22113);
/*     */   }
/*     */   
/*     */   public static boolean isFullSolidOpaque(class_2680 blockState) {
/* 172 */     return (blockState.method_26217() == class_2464.field_11458 && 
/* 173 */       isFullCube(blockState.method_26218((class_1922)class_2682.field_12294, class_2338.field_10980)) && 
/* 174 */       isSolid(blockState) && 
/* 175 */       isOpaque(blockState));
/*     */   }
/*     */ 
/*     */   
/*     */   public static double[] getLab(class_2248 block) {
/* 180 */     recalculateColours();
/* 181 */     return colourMap.get(block);
/*     */   }
/*     */   
/*     */   public static double[] getLab(CustomBlock block) {
/* 185 */     recalculateColours();
/* 186 */     return colourMap.get(block);
/*     */   }
/*     */   
/* 189 */   private static final ThreadLocal<double[]> bufferLocal = (ThreadLocal)new ThreadLocal<>();
/*     */   
/*     */   public static class_2680 getNearestLab(double l, double a, double b, int flags) {
/* 192 */     recalculateTree(flags);
/*     */     
/* 194 */     double[] buffer = bufferLocal.get();
/* 195 */     if (buffer == null) {
/* 196 */       buffer = new double[3];
/* 197 */       bufferLocal.set(buffer);
/*     */     } 
/* 199 */     buffer[0] = l;
/* 200 */     buffer[1] = a;
/* 201 */     buffer[2] = b;
/* 202 */     return (class_2680)tree.nearest(buffer);
/*     */   }
/*     */   
/*     */   public static List<class_2680> getNearestLabN(double l, double a, double b, int flags, int count) {
/* 206 */     recalculateTree(flags);
/*     */     
/* 208 */     double[] buffer = bufferLocal.get();
/* 209 */     if (buffer == null) {
/* 210 */       buffer = new double[3];
/* 211 */       bufferLocal.set(buffer);
/*     */     } 
/* 213 */     buffer[0] = l;
/* 214 */     buffer[1] = a;
/* 215 */     buffer[2] = b;
/* 216 */     return tree.nearest(buffer, count);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\BlockColourMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */