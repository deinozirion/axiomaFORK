/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class AnalyzeBlocksOperation {
/*     */   public static final class InformationEntry extends Record { private final CustomBlock block;
/*     */     private final int count;
/*     */     
/*  18 */     public InformationEntry(CustomBlock block, int count) { this.block = block; this.count = count; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  18 */       //   0	7	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry; } public CustomBlock block() { return this.block; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #18	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$InformationEntry;
/*  18 */       //   0	8	1	o	Ljava/lang/Object; } public int count() { return this.count; }
/*     */      } public static final class Information extends Record { private final List<AnalyzeBlocksOperation.InformationEntry> list; private final int total;
/*  20 */     public Information(List<AnalyzeBlocksOperation.InformationEntry> list, int total) { this.list = list; this.total = total; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #20	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #20	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #20	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/operations/AnalyzeBlocksOperation$Information;
/*  20 */       //   0	8	1	o	Ljava/lang/Object; } public List<AnalyzeBlocksOperation.InformationEntry> list() { return this.list; } public int total() { return this.total; }
/*     */      public Information(Map<CustomBlock, IntWrapper> map) {
/*  22 */       this(sort(map));
/*     */     }
/*     */     
/*     */     public Information(List<AnalyzeBlocksOperation.InformationEntry> list) {
/*  26 */       this(list, count(list));
/*     */     }
/*     */     
/*     */     private static int count(List<AnalyzeBlocksOperation.InformationEntry> list) {
/*  30 */       int count = 0;
/*  31 */       for (AnalyzeBlocksOperation.InformationEntry informationEntry : list) {
/*  32 */         count += informationEntry.count();
/*     */       }
/*  34 */       return count;
/*     */     }
/*     */     
/*     */     private static List<AnalyzeBlocksOperation.InformationEntry> sort(Map<CustomBlock, IntWrapper> map) {
/*  38 */       List<AnalyzeBlocksOperation.InformationEntry> list = new ArrayList<>();
/*  39 */       for (Map.Entry<CustomBlock, IntWrapper> entry : map.entrySet()) {
/*  40 */         list.add(new AnalyzeBlocksOperation.InformationEntry(entry.getKey(), ((IntWrapper)entry.getValue()).value));
/*     */       }
/*  42 */       list.sort(Comparator.comparingInt(k -> -k.count));
/*  43 */       return list;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static Information analyze(boolean filterBlockEntities) {
/*  48 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*     */     
/*  50 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  51 */       return analyze(aabb, filterBlockEntities); }
/*  52 */      if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  53 */       return analyze(set, filterBlockEntities); }
/*     */     
/*  55 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Information analyze(SelectionBuffer.AABB aabb, boolean filterBlockEntities) {
/*  60 */     class_638 world = (class_310.method_1551()).field_1687;
/*  61 */     if (world == null) return null;
/*     */     
/*  63 */     int minX = aabb.min().method_10263();
/*  64 */     int minY = aabb.min().method_10264();
/*  65 */     int minZ = aabb.min().method_10260();
/*  66 */     int maxX = aabb.max().method_10263();
/*  67 */     int maxY = aabb.max().method_10264();
/*  68 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  70 */     minY = Math.max(world.method_31607(), minY);
/*  71 */     maxY = Math.min(world.method_31600(), maxY);
/*     */     
/*  73 */     Map<CustomBlock, IntWrapper> map = new HashMap<>();
/*  74 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  75 */     for (int x = minX; x <= maxX; x++) {
/*  76 */       for (int y = minY; y <= maxY; y++) {
/*  77 */         for (int z = minZ; z <= maxZ; z++) {
/*  78 */           class_2680 blockState = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  79 */           if (blockState.method_26204() != class_2246.field_10243)
/*     */           {
/*  81 */             if (!filterBlockEntities || blockState.method_31709()) {
/*     */               
/*  83 */               CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(blockState);
/*  84 */               if (customBlockState != null) {
/*  85 */                 ((IntWrapper)map.computeIfAbsent((K)customBlockState.getCustomBlock(), k -> new IntWrapper())).value++;
/*     */               } else {
/*  87 */                 ((IntWrapper)map.computeIfAbsent((K)blockState.method_26204(), k -> new IntWrapper())).value++;
/*     */               } 
/*     */             }  } 
/*     */         } 
/*     */       } 
/*  92 */     }  return new Information(map);
/*     */   }
/*     */   
/*     */   private static Information analyze(SelectionBuffer.Set set, boolean filterBlockEntities) {
/*  96 */     class_638 world = (class_310.method_1551()).field_1687;
/*  97 */     if (world == null) return null;
/*     */     
/*  99 */     Map<CustomBlock, IntWrapper> map = new HashMap<>();
/* 100 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 101 */     set.selectionRegion.forEach((x, y, z) -> {
/*     */           class_2680 blockState = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           if (blockState.method_26204() == class_2246.field_10243)
/*     */             return; 
/*     */           if (filterBlockEntities && !blockState.method_31709())
/*     */             return; 
/*     */           CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(blockState);
/*     */           if (customBlockState != null) {
/*     */             ((IntWrapper)map.computeIfAbsent((K)customBlockState.getCustomBlock(), ())).value++;
/*     */           } else {
/*     */             ((IntWrapper)map.computeIfAbsent((K)blockState.method_26204(), ())).value++;
/*     */           } 
/*     */         });
/* 114 */     return new Information(map);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\AnalyzeBlocksOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */