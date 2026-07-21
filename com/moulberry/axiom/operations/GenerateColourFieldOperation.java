/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.DefaultBlocks;
/*     */ import com.moulberry.axiom.block_maps.BlockColourMap;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.OkLabColourUtils;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_7923;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GenerateColourFieldOperation
/*     */ {
/*     */   public static void generateColourField() {
/*  35 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  36 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  37 */       generateColourFieldAABB(aabb); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void generateColourFieldAABB(SelectionBuffer.AABB aabb) {
/*  42 */     int minX = aabb.min().method_10263();
/*  43 */     int minY = aabb.min().method_10264();
/*  44 */     int minZ = aabb.min().method_10260();
/*  45 */     int maxX = aabb.max().method_10263();
/*  46 */     int maxY = aabb.max().method_10264();
/*  47 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  49 */     ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */     
/*  51 */     for (int x = minX; x <= maxX; x++) {
/*  52 */       for (int y = minY; y <= maxY; y++) {
/*  53 */         for (int z = minZ; z <= maxZ; z++) {
/*  54 */           blockRegion.addBlock(x, y, z, class_2246.field_10124.method_9564());
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  59 */     int collisions = 0;
/*  60 */     int missing = 0;
/*     */     
/*  62 */     Map<CustomBlock, double[]> labValues = (Map)new HashMap<>();
/*  63 */     Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
/*  64 */     double minL = 3.4028234663852886E38D;
/*  65 */     double maxL = 1.401298464324817E-45D;
/*  66 */     double minA = 3.4028234663852886E38D;
/*  67 */     double maxA = 1.401298464324817E-45D;
/*  68 */     double minB = 3.4028234663852886E38D;
/*  69 */     double maxB = 1.401298464324817E-45D;
/*     */     
/*  71 */     LinkedHashSet<class_2680> blockStates = new LinkedHashSet<>();
/*     */     
/*  73 */     for (CustomBlock value : ServerCustomBlocks.customBlockMap.values()) {
/*  74 */       blockStates.add(value.axiom$defaultCustomState().getVanillaState());
/*     */     }
/*  76 */     for (class_2248 block : class_7923.field_41175) {
/*  77 */       if (BlockColourMap.isHardIgnore(block))
/*  78 */         continue;  blockStates.add(DefaultBlocks.forBlock(block));
/*     */     } 
/*     */ 
/*     */     
/*  82 */     label106: for (class_2680 blockState : blockStates) {
/*  83 */       if (!BlockColourMap.isFullSolidOpaque(blockState))
/*     */         continue; 
/*  85 */       CustomBlock customBlock = ServerCustomBlocks.getCustomOrVanillaStateFor(blockState).getCustomBlock();
/*     */       
/*  87 */       double[] lab = BlockColourMap.getLab(customBlock);
/*  88 */       if (lab != null) {
/*  89 */         int rgb = OkLabColourUtils.lab2rgb(lab[0], lab[1], lab[2]);
/*     */         
/*  91 */         List<CustomBlock> existingBlocks = (List<CustomBlock>)int2ObjectOpenHashMap.get(rgb);
/*  92 */         if (existingBlocks != null) {
/*  93 */           class_2960 current = customBlock.axiom$getResourceLocation();
/*  94 */           Iterator<CustomBlock> existingBlockIterator = existingBlocks.iterator();
/*  95 */           while (existingBlockIterator.hasNext()) {
/*  96 */             CustomBlock existingBlock = existingBlockIterator.next();
/*  97 */             class_2960 other = existingBlock.axiom$getResourceLocation();
/*     */             
/*  99 */             if (current.method_12836().equals(other.method_12836())) {
/* 100 */               if (current.method_12832().endsWith(other.method_12832()))
/*     */                 continue label106; 
/* 102 */               if (other.method_12832().endsWith(current.method_12832())) {
/* 103 */                 existingBlockIterator.remove();
/* 104 */                 labValues.remove(existingBlock);
/*     */               } 
/*     */             } 
/*     */           } 
/* 108 */           existingBlocks.add(customBlock);
/*     */         } else {
/* 110 */           existingBlocks = new ArrayList<>();
/* 111 */           existingBlocks.add(customBlock);
/* 112 */           int2ObjectOpenHashMap.put(rgb, existingBlocks);
/*     */         } 
/*     */ 
/*     */         
/* 116 */         labValues.put(customBlock, lab);
/* 117 */         minL = Math.min(minL, lab[0]);
/* 118 */         maxL = Math.max(maxL, lab[0]);
/* 119 */         minA = Math.min(minA, lab[1]);
/* 120 */         maxA = Math.max(maxA, lab[1]);
/* 121 */         minB = Math.min(minB, lab[2]);
/* 122 */         maxB = Math.max(maxB, lab[2]);
/*     */       } 
/*     */     } 
/*     */     
/* 126 */     for (Map.Entry<CustomBlock, double[]> entry : labValues.entrySet()) {
/* 127 */       double doubleX, doubleZ; CustomBlock block = entry.getKey();
/* 128 */       double[] lab = entry.getValue();
/*     */ 
/*     */ 
/*     */       
/* 132 */       if (maxX - minX > maxZ - minZ) {
/* 133 */         doubleX = (lab[0] - minL) / (maxL - minL) * (maxX - minX) + minX;
/* 134 */         doubleZ = (lab[2] - minB) / (maxB - minB) * (maxZ - minZ) + minZ;
/*     */       } else {
/* 136 */         doubleX = (lab[2] - minB) / (maxB - minB) * (maxX - minX) + minX;
/* 137 */         doubleZ = (lab[0] - minL) / (maxL - minL) * (maxZ - minZ) + minZ;
/*     */       } 
/*     */       
/* 140 */       double doubleY = (lab[1] - minA) / (maxA - minA) * (maxY - minY) + minY;
/*     */       
/* 142 */       int i = (int)Math.round(doubleX);
/* 143 */       int y = (int)Math.round(doubleY);
/* 144 */       int z = (int)Math.round(doubleZ);
/*     */       
/* 146 */       if (blockRegion.getBlockStateOrAir(i, y, z).method_26215()) {
/* 147 */         blockRegion.addBlock(i, y, z, block.axiom$defaultCustomState().getVanillaState()); continue;
/*     */       } 
/* 149 */       collisions++;
/*     */       
/* 151 */       double minDistanceSq = Double.MAX_VALUE;
/* 152 */       int closestX = 0;
/* 153 */       int closestY = 0;
/* 154 */       int closestZ = 0;
/*     */       
/* 156 */       for (int xo = -3; xo <= 3; xo++) {
/* 157 */         for (int yo = -3; yo <= 3; yo++) {
/* 158 */           for (int zo = -3; zo <= 3; zo++) {
/* 159 */             double dx = doubleX - (i + xo);
/* 160 */             double dy = doubleY - (y + yo);
/* 161 */             double dz = doubleZ - (z + zo);
/* 162 */             double distanceSq = dx * dx + dy * dy + dz * dz;
/*     */             
/* 164 */             if (distanceSq <= minDistanceSq && 
/* 165 */               i + xo >= minX && i + xo <= maxX && y + yo >= minY && y + yo <= maxY && z + zo >= minZ && z + zo <= maxZ && 
/* 166 */               blockRegion.getBlockStateOrAir(i + xo, y + yo, z + zo).method_26215()) {
/*     */               
/* 168 */               minDistanceSq = distanceSq;
/* 169 */               closestX = xo;
/* 170 */               closestY = yo;
/* 171 */               closestZ = zo;
/*     */             } 
/*     */           } 
/*     */         } 
/* 175 */       }  if (closestX == 0 && closestY == 0 && closestZ == 0) {
/* 176 */         missing++; continue;
/*     */       } 
/* 178 */       blockRegion.addBlock(i + closestX, y + closestY, z + closestZ, block.axiom$defaultCustomState().getVanillaState());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 183 */     if (collisions > 0) {
/* 184 */       (class_310.method_1551()).field_1724.method_7353((class_2561)class_2561.method_43470("Encountered " + collisions + " collisions, tried to adjust positions to include every block"), false);
/*     */     }
/* 186 */     if (missing > 0) {
/* 187 */       (class_310.method_1551()).field_1724.method_7353((class_2561)class_2561.method_43470("Missing " + missing + " blocks due to insufficient space"), false);
/*     */     }
/*     */     
/* 190 */     String blockCountString = NumberFormat.getNumberInstance().format(blockRegion.count());
/* 191 */     RegionHelper.pushBlockRegionChange(blockRegion, "Colour Field (" + blockCountString + " blocks)", HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\GenerateColourFieldOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */