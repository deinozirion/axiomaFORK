/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import java.text.NumberFormat;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class FillOperation
/*     */ {
/*  19 */   public static int FILL_INSIDE = 1;
/*  20 */   public static int FILL_WALLS = 2;
/*  21 */   public static int FILL_CEILING = 4;
/*  22 */   public static int FILL_FLOOR = 8;
/*  23 */   public static int FILL_EXTERIOR = FILL_WALLS | FILL_CEILING | FILL_FLOOR;
/*  24 */   public static int FILL_ALL = FILL_INSIDE | FILL_EXTERIOR;
/*     */   
/*     */   public static void fill(class_2680 blockState) {
/*  27 */     fill(blockState, FILL_ALL);
/*     */   }
/*     */   
/*     */   public static void fill(class_2680 blockState, int fillFlags) {
/*  31 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  32 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  33 */       fillAABB(aabb, blockState, fillFlags); }
/*  34 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  35 */       fillSet(set, blockState, fillFlags); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void fillAABB(SelectionBuffer.AABB aabb, class_2680 blockState, int fillFlags) {
/*  40 */     if ((fillFlags & FILL_ALL) == 0)
/*     */       return; 
/*  42 */     class_638 world = (class_310.method_1551()).field_1687;
/*  43 */     if (world == null)
/*     */       return; 
/*  45 */     BlockBuffer setOperation = new BlockBuffer();
/*  46 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  48 */     int changeCount = 0;
/*     */     
/*  50 */     int minX = aabb.min().method_10263();
/*  51 */     int minY = aabb.min().method_10264();
/*  52 */     int minZ = aabb.min().method_10260();
/*  53 */     int maxX = aabb.max().method_10263();
/*  54 */     int maxY = aabb.max().method_10264();
/*  55 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  57 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  59 */     if ((fillFlags & FILL_INSIDE) != 0) {
/*  60 */       if ((fillFlags & FILL_WALLS) == 0) {
/*  61 */         minX++;
/*  62 */         minZ++;
/*  63 */         maxX--;
/*  64 */         maxZ--;
/*     */       } 
/*  66 */       if ((fillFlags & FILL_CEILING) == 0) {
/*  67 */         maxY--;
/*     */       }
/*  69 */       if ((fillFlags & FILL_FLOOR) == 0) {
/*  70 */         minY++;
/*     */       }
/*     */       
/*  73 */       for (int x = minX; x <= maxX; x++) {
/*  74 */         for (int y = minY; y <= maxY; y++) {
/*  75 */           for (int z = minZ; z <= maxZ; z++) {
/*  76 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  77 */             if (block.method_26204() != class_2246.field_10243 && 
/*  78 */               block != blockState) {
/*  79 */               setOperation.set(x, y, z, blockState);
/*  80 */               previousBlocksForUndo.set(x, y, z, block);
/*  81 */               changeCount++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/*  87 */       if ((fillFlags & FILL_WALLS) != 0) {
/*  88 */         for (int y = minY; y <= maxY; y++) {
/*  89 */           for (int x = minX; x <= maxX; x++) {
/*  90 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, minZ));
/*  91 */             if (block.method_26204() != class_2246.field_10243) {
/*  92 */               if (block != blockState) {
/*  93 */                 setOperation.set(x, y, minZ, blockState);
/*  94 */                 previousBlocksForUndo.set(x, y, minZ, block);
/*  95 */                 changeCount++;
/*     */               } 
/*     */               
/*  98 */               block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, maxZ));
/*  99 */               if (block.method_26204() != class_2246.field_10243 && 
/* 100 */                 block != blockState) {
/* 101 */                 setOperation.set(x, y, maxZ, blockState);
/* 102 */                 previousBlocksForUndo.set(x, y, maxZ, block);
/* 103 */                 changeCount++;
/*     */               } 
/*     */             } 
/* 106 */           }  for (int z = minZ + 1; z <= maxZ - 1; z++) {
/* 107 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(minX, y, z));
/* 108 */             if (block.method_26204() != class_2246.field_10243) {
/* 109 */               if (block != blockState) {
/* 110 */                 setOperation.set(minX, y, z, blockState);
/* 111 */                 previousBlocksForUndo.set(minX, y, z, block);
/* 112 */                 changeCount++;
/*     */               } 
/*     */               
/* 115 */               block = world.method_8320((class_2338)mutableBlockPos.method_10103(maxX, y, z));
/* 116 */               if (block.method_26204() != class_2246.field_10243 && 
/* 117 */                 block != blockState) {
/* 118 */                 setOperation.set(maxX, y, z, blockState);
/* 119 */                 previousBlocksForUndo.set(maxX, y, z, block);
/* 120 */                 changeCount++;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 125 */         minX++;
/* 126 */         minZ++;
/* 127 */         maxX--;
/* 128 */         maxZ--;
/*     */       } 
/* 130 */       boolean ceiling = ((fillFlags & FILL_CEILING) != 0);
/* 131 */       boolean floor = ((fillFlags & FILL_FLOOR) != 0);
/*     */       
/* 133 */       if (floor && ceiling) {
/* 134 */         for (int x = minX; x <= maxX; x++) {
/* 135 */           for (int z = minZ; z <= maxZ; z++) {
/* 136 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, minY, z));
/* 137 */             if (block.method_26204() != class_2246.field_10243) {
/* 138 */               if (block != blockState) {
/* 139 */                 setOperation.set(x, minY, z, blockState);
/* 140 */                 previousBlocksForUndo.set(x, minY, z, block);
/* 141 */                 changeCount++;
/*     */               } 
/*     */               
/* 144 */               block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, maxY, z));
/* 145 */               if (block.method_26204() != class_2246.field_10243 && 
/* 146 */                 block != blockState)
/* 147 */               { setOperation.set(x, maxY, z, blockState);
/* 148 */                 previousBlocksForUndo.set(x, maxY, z, block);
/* 149 */                 changeCount++; } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 153 */       } else if (floor) {
/* 154 */         for (int x = minX; x <= maxX; x++) {
/* 155 */           for (int z = minZ; z <= maxZ; z++) {
/* 156 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, minY, z));
/* 157 */             if (block.method_26204() != class_2246.field_10243 && 
/* 158 */               block != blockState) {
/* 159 */               setOperation.set(x, minY, z, blockState);
/* 160 */               previousBlocksForUndo.set(x, minY, z, block);
/* 161 */               changeCount++;
/*     */             } 
/*     */           } 
/*     */         } 
/* 165 */       } else if (ceiling) {
/* 166 */         for (int x = minX; x <= maxX; x++) {
/* 167 */           for (int z = minZ; z <= maxZ; z++) {
/* 168 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, maxY, z));
/* 169 */             if (block.method_26204() != class_2246.field_10243 && 
/* 170 */               block != blockState) {
/* 171 */               setOperation.set(x, maxY, z, blockState);
/* 172 */               previousBlocksForUndo.set(x, maxY, z, block);
/* 173 */               changeCount++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 180 */     if (changeCount == 0)
/*     */       return; 
/* 182 */     String countString = NumberFormat.getInstance().format(changeCount);
/* 183 */     String blockName = AxiomI18n.get(blockState.method_26204().method_63499());
/* 184 */     String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/* 185 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void fillSet(SelectionBuffer.Set set, class_2680 blockState, int fillFlags) {
/* 189 */     if ((fillFlags & FILL_ALL) == 0)
/*     */       return; 
/* 191 */     class_638 world = (class_310.method_1551()).field_1687;
/* 192 */     if (world == null)
/*     */       return; 
/* 194 */     BlockBuffer setOperation = new BlockBuffer();
/* 195 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 197 */     IntWrapper changeCount = new IntWrapper();
/*     */     
/* 199 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 201 */     if ((fillFlags & FILL_ALL) == FILL_ALL) {
/* 202 */       set.selectionRegion.forEach((x, y, z) -> {
/*     */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)); if (block.method_26204() == class_2246.field_10243)
/*     */               return; 
/*     */             if (block != blockState) {
/*     */               setOperation.set(x, y, z, blockState);
/*     */               previousBlocksForUndo.set(x, y, z, block);
/*     */               changeCount.value++;
/*     */             } 
/*     */           });
/* 211 */     } else if ((fillFlags & FILL_INSIDE) != 0) {
/* 212 */       boolean ceiling = ((fillFlags & FILL_CEILING) != 0);
/* 213 */       boolean floor = ((fillFlags & FILL_FLOOR) != 0);
/* 214 */       boolean walls = ((fillFlags & FILL_WALLS) != 0);
/*     */       
/* 216 */       if (!ceiling && !floor && !walls) {
/* 217 */         set.selectionRegion.forEach((x, y, z) -> {
/*     */               if (!set.selectionRegion.contains(x, y + 1, z))
/*     */                 return;  if (!set.selectionRegion.contains(x, y - 1, z))
/*     */                 return;  if (!set.selectionRegion.contains(x + 1, y, z))
/*     */                 return;  if (!set.selectionRegion.contains(x - 1, y, z))
/*     */                 return;  if (!set.selectionRegion.contains(x, y, z + 1))
/*     */                 return;  if (!set.selectionRegion.contains(x, y, z - 1))
/*     */                 return;  class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */               if (block.method_26204() == class_2246.field_10243)
/*     */                 return; 
/*     */               if (block != blockState) {
/*     */                 setOperation.set(x, y, z, blockState);
/*     */                 previousBlocksForUndo.set(x, y, z, block);
/*     */                 changeCount.value++;
/*     */               } 
/*     */             });
/*     */       } else {
/* 234 */         set.selectionRegion.forEach((x, y, z) -> {
/*     */               if (!ceiling && !set.selectionRegion.contains(x, y + 1, z))
/*     */                 return;  if (!floor && !set.selectionRegion.contains(x, y - 1, z))
/*     */                 return;  if (!walls) {
/*     */                 if (!set.selectionRegion.contains(x + 1, y, z))
/*     */                   return;  if (!set.selectionRegion.contains(x - 1, y, z))
/*     */                   return;  if (!set.selectionRegion.contains(x, y, z + 1))
/*     */                   return;  if (!set.selectionRegion.contains(x, y, z - 1))
/*     */                   return; 
/*     */               }  class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */               if (block.method_26204() == class_2246.field_10243)
/*     */                 return; 
/*     */               if (block != blockState) {
/*     */                 setOperation.set(x, y, z, blockState);
/*     */                 previousBlocksForUndo.set(x, y, z, block);
/*     */                 changeCount.value++;
/*     */               } 
/*     */             });
/*     */       } 
/*     */     } else {
/* 254 */       boolean ceiling = ((fillFlags & FILL_CEILING) != 0);
/* 255 */       boolean floor = ((fillFlags & FILL_FLOOR) != 0);
/* 256 */       boolean walls = ((fillFlags & FILL_WALLS) != 0);
/*     */       
/* 258 */       if (ceiling && !floor && !walls) {
/*     */         
/* 260 */         set.selectionRegion.forEach((x, y, z) -> {
/*     */               if (set.selectionRegion.contains(x, y + 1, z))
/*     */                 return;  class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */               if (block.method_26204() == class_2246.field_10243)
/*     */                 return; 
/*     */               if (block != blockState) {
/*     */                 setOperation.set(x, y, z, blockState);
/*     */                 previousBlocksForUndo.set(x, y, z, block);
/*     */                 changeCount.value++;
/*     */               } 
/*     */             });
/* 271 */       } else if (!ceiling && floor && !walls) {
/*     */         
/* 273 */         set.selectionRegion.forEach((x, y, z) -> {
/*     */               if (set.selectionRegion.contains(x, y - 1, z))
/*     */                 return;  class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */               if (block.method_26204() == class_2246.field_10243)
/*     */                 return; 
/*     */               if (block != blockState) {
/*     */                 setOperation.set(x, y, z, blockState);
/*     */                 previousBlocksForUndo.set(x, y, z, block);
/*     */                 changeCount.value++;
/*     */               } 
/*     */             });
/* 284 */       } else if (!ceiling && !floor && walls) {
/*     */         
/* 286 */         set.selectionRegion.forEach((x, y, z) -> {
/*     */               if (set.selectionRegion.contains(x + 1, y, z) && set.selectionRegion.contains(x - 1, y, z) && set.selectionRegion.contains(x, y, z + 1) && set.selectionRegion.contains(x, y, z - 1)) {
/*     */                 return;
/*     */               }
/*     */               
/*     */               class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */               
/*     */               if (block.method_26204() == class_2246.field_10243) {
/*     */                 return;
/*     */               }
/*     */               if (block != blockState) {
/*     */                 setOperation.set(x, y, z, blockState);
/*     */                 previousBlocksForUndo.set(x, y, z, block);
/*     */                 changeCount.value++;
/*     */               } 
/*     */             });
/*     */       } else {
/* 303 */         set.selectionRegion.forEach((x, y, z) -> {
/*     */               if ((ceiling && !set.selectionRegion.contains(x, y + 1, z)) || (floor && !set.selectionRegion.contains(x, y - 1, z)) || (walls && (!set.selectionRegion.contains(x + 1, y, z) || !set.selectionRegion.contains(x - 1, y, z) || !set.selectionRegion.contains(x, y, z + 1) || !set.selectionRegion.contains(x, y, z - 1)))) {
/*     */                 class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */                 
/*     */                 if (block.method_26204() == class_2246.field_10243) {
/*     */                   return;
/*     */                 }
/*     */                 
/*     */                 if (block != blockState) {
/*     */                   setOperation.set(x, y, z, blockState);
/*     */                   previousBlocksForUndo.set(x, y, z, block);
/*     */                   changeCount.value++;
/*     */                 } 
/*     */               } 
/*     */             });
/*     */       } 
/*     */     } 
/* 320 */     if (changeCount.value == 0)
/*     */       return; 
/* 322 */     String countString = NumberFormat.getInstance().format(changeCount.value);
/* 323 */     String blockName = AxiomI18n.get(blockState.method_26204().method_63499());
/* 324 */     String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/* 325 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.selectionRegion.getCenter(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\FillOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */