/*     */ package com.moulberry.axiom.tools.magic_select;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortArrayFIFOQueue;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2826;
/*     */ 
/*     */ public class MagicSelectionFast {
/*     */   private static final class ArrayCalculatedSection extends Record implements CalculatedSection {
/*     */     private final boolean[] contains;
/*     */     private final int chunkOriginX;
/*     */     private final int chunkOriginY;
/*     */     private final int chunkOriginZ;
/*     */     
/*  21 */     private ArrayCalculatedSection(boolean[] contains, int chunkOriginX, int chunkOriginY, int chunkOriginZ) { this.contains = contains; this.chunkOriginX = chunkOriginX; this.chunkOriginY = chunkOriginY; this.chunkOriginZ = chunkOriginZ; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #21	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  21 */       //   0	7	0	this	Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection; } public boolean[] contains() { return this.contains; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #21	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #21	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;
/*  21 */       //   0	8	1	o	Ljava/lang/Object; } public int chunkOriginX() { return this.chunkOriginX; } public int chunkOriginY() { return this.chunkOriginY; } public int chunkOriginZ() { return this.chunkOriginZ; }
/*     */     
/*     */     public void check(ChunkedBooleanRegion region, IntWrapper count, int x, int y, int z, PositionSet alreadyChecked, LongArrayFIFOQueue toCheck, ShortArrayFIFOQueue sharedQueue) {
/*  24 */       int localX = x & 0xF;
/*  25 */       int localY = y & 0xF;
/*  26 */       int localZ = z & 0xF;
/*  27 */       short index = (short)(localZ * 16 * 16 + localY * 16 + localX);
/*     */       
/*  29 */       if (!this.contains[index])
/*  30 */         return;  this.contains[index] = false;
/*     */       
/*  32 */       sharedQueue.enqueue(index);
/*  33 */       while (!sharedQueue.isEmpty()) {
/*  34 */         short packed = sharedQueue.dequeueShort();
/*     */         
/*  36 */         int locZ = packed >> 8 & 0xF;
/*  37 */         int locY = packed >> 4 & 0xF;
/*  38 */         int locX = packed & 0xF;
/*     */         
/*  40 */         region.add(this.chunkOriginX + locX, this.chunkOriginY + locY, this.chunkOriginZ + locZ);
/*  41 */         count.value++;
/*  42 */         for (int xo = -1; xo <= 1; xo++) {
/*  43 */           for (int yo = -1; yo <= 1; yo++) {
/*  44 */             for (int zo = -1; zo <= 1; zo++) {
/*  45 */               int newLocX = locX + xo;
/*  46 */               int newLocY = locY + yo;
/*  47 */               int newLocZ = locZ + zo;
/*     */               
/*  49 */               if (((newLocX | newLocY | newLocZ) & 0x10) != 0) {
/*  50 */                 if (alreadyChecked.add(this.chunkOriginX + newLocX, this.chunkOriginY + newLocY, this.chunkOriginZ + newLocZ)) {
/*  51 */                   toCheck.enqueue(class_2338.method_10064(this.chunkOriginX + newLocX, this.chunkOriginY + newLocY, this.chunkOriginZ + newLocZ));
/*     */                 }
/*     */               } else {
/*  54 */                 short packedO = (short)(newLocZ * 16 * 16 + newLocY * 16 + newLocX);
/*  55 */                 if (this.contains[packedO]) {
/*  56 */                   this.contains[packedO] = false;
/*  57 */                   sharedQueue.enqueue(packedO);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class BooleanCalculatedSection implements CalculatedSection {
/*     */     boolean contains;
/*     */     int chunkOriginX;
/*     */     int chunkOriginY;
/*     */     int chunkOriginZ;
/*     */     boolean alreadyChecked = false;
/*     */     
/*     */     public BooleanCalculatedSection(boolean contains, int chunkOriginX, int chunkOriginY, int chunkOriginZ) {
/*  75 */       this.contains = contains;
/*  76 */       this.chunkOriginX = chunkOriginX;
/*  77 */       this.chunkOriginY = chunkOriginY;
/*  78 */       this.chunkOriginZ = chunkOriginZ;
/*     */     }
/*     */ 
/*     */     
/*     */     public void check(ChunkedBooleanRegion region, IntWrapper count, int posX, int posY, int posZ, PositionSet alreadyChecked, LongArrayFIFOQueue toCheck, ShortArrayFIFOQueue sharedQueue) {
/*  83 */       if (this.alreadyChecked)
/*  84 */         return;  this.alreadyChecked = true;
/*     */       
/*  86 */       if (this.contains) {
/*  87 */         for (int i = this.chunkOriginX; i <= this.chunkOriginX + 15; i++) {
/*  88 */           for (int j = this.chunkOriginY; j <= this.chunkOriginY + 15; j++) {
/*  89 */             for (int z = this.chunkOriginZ; z <= this.chunkOriginZ + 15; z++) {
/*  90 */               region.add(i, j, z);
/*  91 */               alreadyChecked.add(i, j, z);
/*     */             } 
/*     */           } 
/*     */         } 
/*  95 */         count.value += 4096;
/*     */ 
/*     */         
/*  98 */         for (int y = this.chunkOriginY - 1; y <= this.chunkOriginY + 16; y++) {
/*  99 */           for (int z = this.chunkOriginZ - 1; z <= this.chunkOriginZ + 16; z++) {
/* 100 */             if (alreadyChecked.add(this.chunkOriginX - 1, y, z)) {
/* 101 */               toCheck.enqueue(class_2338.method_10064(this.chunkOriginX - 1, y, z));
/*     */             }
/* 103 */             if (alreadyChecked.add(this.chunkOriginX + 16, y, z))
/* 104 */               toCheck.enqueue(class_2338.method_10064(this.chunkOriginX + 16, y, z)); 
/*     */           } 
/*     */         } 
/*     */         int x;
/* 108 */         for (x = this.chunkOriginX; x <= this.chunkOriginX + 15; x++) {
/* 109 */           for (int z = this.chunkOriginZ - 1; z <= this.chunkOriginZ + 16; z++) {
/* 110 */             if (alreadyChecked.add(x, this.chunkOriginY - 1, z)) {
/* 111 */               toCheck.enqueue(class_2338.method_10064(x, this.chunkOriginY - 1, z));
/*     */             }
/* 113 */             if (alreadyChecked.add(x, this.chunkOriginY + 16, z)) {
/* 114 */               toCheck.enqueue(class_2338.method_10064(x, this.chunkOriginY + 16, z));
/*     */             }
/*     */           } 
/*     */         } 
/* 118 */         for (x = this.chunkOriginX; x <= this.chunkOriginX + 15; x++) {
/* 119 */           for (int j = this.chunkOriginY; j <= this.chunkOriginY + 15; j++) {
/* 120 */             if (alreadyChecked.add(x, j, this.chunkOriginZ - 1)) {
/* 121 */               toCheck.enqueue(class_2338.method_10064(x, j, this.chunkOriginZ - 1));
/*     */             }
/* 123 */             if (alreadyChecked.add(x, j, this.chunkOriginZ - 1)) {
/* 124 */               toCheck.enqueue(class_2338.method_10064(x, j, this.chunkOriginZ - 1));
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static CalculatedSection calculateSection(class_1937 world, int cx, int cy, int cz, class_2248 block) {
/* 133 */     class_2818 chunk = world.method_8497(cx, cz);
/* 134 */     int sectionIndex = chunk.method_31603(cy);
/* 135 */     if (sectionIndex < 0 || sectionIndex >= chunk.method_32890()) {
/* 136 */       return new BooleanCalculatedSection(false, cx << 4, cy << 4, cz << 4);
/*     */     }
/*     */     
/* 139 */     class_2826 section = chunk.method_38259(sectionIndex);
/*     */     
/* 141 */     if (section.method_38292()) {
/* 142 */       return new BooleanCalculatedSection((block == class_2246.field_10124), cx << 4, cy << 4, cz << 4);
/*     */     }
/*     */     
/* 145 */     if (section.method_19523(state -> (state.method_26204() == block))) {
/* 146 */       int index = 0;
/* 147 */       int count = 0;
/* 148 */       boolean[] contains = new boolean[4096];
/*     */       
/* 150 */       for (int z = 0; z < 16; z++) {
/* 151 */         for (int y = 0; y < 16; y++) {
/* 152 */           for (int x = 0; x < 16; x++) {
/* 153 */             class_2680 blockState = section.method_12254(x, y, z);
/* 154 */             if (blockState.method_26204() == block) {
/* 155 */               contains[index] = true;
/* 156 */               count++;
/*     */             } 
/* 158 */             index++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 163 */       if (count == 0)
/* 164 */         return new BooleanCalculatedSection(false, cx << 4, cy << 4, cz << 4); 
/* 165 */       if (count == 4096) {
/* 166 */         return new BooleanCalculatedSection(true, cx << 4, cy << 4, cz << 4);
/*     */       }
/* 168 */       return new ArrayCalculatedSection(contains, cx << 4, cy << 4, cz << 4);
/*     */     } 
/*     */     
/* 171 */     return new BooleanCalculatedSection(false, cx << 4, cy << 4, cz << 4);
/*     */   }
/*     */   
/*     */   public static class MagicSelectionTask
/*     */   {
/*     */     public Long2ObjectMap<MagicSelectionFast.CalculatedSection> calculatedSections;
/* 177 */     public PositionSet alreadyChecked = new PositionSet();
/* 178 */     public LongArrayFIFOQueue toCheck = new LongArrayFIFOQueue();
/*     */     public class_1937 world;
/*     */     public ChunkedBooleanRegion region;
/*     */     public class_2248 originalBlock;
/*     */     
/*     */     public MagicSelectionTask(ChunkedBooleanRegion region, class_1937 world, class_2338 position) {
/* 184 */       this.calculatedSections = (Long2ObjectMap<MagicSelectionFast.CalculatedSection>)new Long2ObjectOpenHashMap();
/* 185 */       this.originalBlock = world.method_8320(position).method_26204();
/* 186 */       this.region = region;
/* 187 */       this.world = world;
/*     */       
/* 189 */       this.toCheck.enqueue(class_2338.method_10064(position.method_10263(), position.method_10264(), position.method_10260()));
/* 190 */       this.alreadyChecked.add(position.method_10263(), position.method_10264(), position.method_10260());
/*     */     }
/*     */     
/*     */     public void fill(int until) {
/* 194 */       IntWrapper count = new IntWrapper();
/* 195 */       ShortArrayFIFOQueue sharedQueue = new ShortArrayFIFOQueue(64);
/*     */       
/* 197 */       while (!this.toCheck.isEmpty() && count.value < until) {
/* 198 */         long pos = this.toCheck.dequeueLong();
/*     */         
/* 200 */         int x = class_2338.method_10061(pos);
/* 201 */         int y = class_2338.method_10071(pos);
/* 202 */         int z = class_2338.method_10083(pos);
/* 203 */         int cx = x >> 4;
/* 204 */         int cy = y >> 4;
/* 205 */         int cz = z >> 4;
/*     */         
/* 207 */         MagicSelectionFast.CalculatedSection section = (MagicSelectionFast.CalculatedSection)this.calculatedSections.computeIfAbsent(
/* 208 */             class_2338.method_10064(cx, cy, cz), k -> MagicSelectionFast.calculateSection(this.world, cx, cy, cz, this.originalBlock));
/* 209 */         section.check(this.region, count, x, y, z, this.alreadyChecked, this.toCheck, sharedQueue);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface CalculatedSection {
/*     */     void check(ChunkedBooleanRegion param1ChunkedBooleanRegion, IntWrapper param1IntWrapper, int param1Int1, int param1Int2, int param1Int3, PositionSet param1PositionSet, LongArrayFIFOQueue param1LongArrayFIFOQueue, ShortArrayFIFOQueue param1ShortArrayFIFOQueue);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionFast.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */