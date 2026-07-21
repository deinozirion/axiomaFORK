/*    */ package com.moulberry.axiom.tools.magic_select;
/*    */ 
/*    */ import com.moulberry.axiom.collections.PositionSet;
/*    */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*    */ import it.unimi.dsi.fastutil.shorts.ShortArrayFIFOQueue;
/*    */ 
/*    */ final class ArrayCalculatedSection extends Record implements MagicSelectionFast.CalculatedSection {
/*    */   private final boolean[] contains;
/*    */   private final int chunkOriginX;
/*    */   private final int chunkOriginY;
/*    */   private final int chunkOriginZ;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #21	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #21	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;
/*    */   }
/*    */   
/* 21 */   private ArrayCalculatedSection(boolean[] contains, int chunkOriginX, int chunkOriginY, int chunkOriginZ) { this.contains = contains; this.chunkOriginX = chunkOriginX; this.chunkOriginY = chunkOriginY; this.chunkOriginZ = chunkOriginZ; } public boolean[] contains() { return this.contains; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #21	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/tools/magic_select/MagicSelectionFast$ArrayCalculatedSection;
/* 21 */     //   0	8	1	o	Ljava/lang/Object; } public int chunkOriginX() { return this.chunkOriginX; } public int chunkOriginY() { return this.chunkOriginY; } public int chunkOriginZ() { return this.chunkOriginZ; }
/*    */   
/*    */   public void check(ChunkedBooleanRegion region, IntWrapper count, int x, int y, int z, PositionSet alreadyChecked, LongArrayFIFOQueue toCheck, ShortArrayFIFOQueue sharedQueue) {
/* 24 */     int localX = x & 0xF;
/* 25 */     int localY = y & 0xF;
/* 26 */     int localZ = z & 0xF;
/* 27 */     short index = (short)(localZ * 16 * 16 + localY * 16 + localX);
/*    */     
/* 29 */     if (!this.contains[index])
/* 30 */       return;  this.contains[index] = false;
/*    */     
/* 32 */     sharedQueue.enqueue(index);
/* 33 */     while (!sharedQueue.isEmpty()) {
/* 34 */       short packed = sharedQueue.dequeueShort();
/*    */       
/* 36 */       int locZ = packed >> 8 & 0xF;
/* 37 */       int locY = packed >> 4 & 0xF;
/* 38 */       int locX = packed & 0xF;
/*    */       
/* 40 */       region.add(this.chunkOriginX + locX, this.chunkOriginY + locY, this.chunkOriginZ + locZ);
/* 41 */       count.value++;
/* 42 */       for (int xo = -1; xo <= 1; xo++) {
/* 43 */         for (int yo = -1; yo <= 1; yo++) {
/* 44 */           for (int zo = -1; zo <= 1; zo++) {
/* 45 */             int newLocX = locX + xo;
/* 46 */             int newLocY = locY + yo;
/* 47 */             int newLocZ = locZ + zo;
/*    */             
/* 49 */             if (((newLocX | newLocY | newLocZ) & 0x10) != 0) {
/* 50 */               if (alreadyChecked.add(this.chunkOriginX + newLocX, this.chunkOriginY + newLocY, this.chunkOriginZ + newLocZ)) {
/* 51 */                 toCheck.enqueue(class_2338.method_10064(this.chunkOriginX + newLocX, this.chunkOriginY + newLocY, this.chunkOriginZ + newLocZ));
/*    */               }
/*    */             } else {
/* 54 */               short packedO = (short)(newLocZ * 16 * 16 + newLocY * 16 + newLocX);
/* 55 */               if (this.contains[packedO]) {
/* 56 */                 this.contains[packedO] = false;
/* 57 */                 sharedQueue.enqueue(packedO);
/*    */               } 
/*    */             } 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionFast$ArrayCalculatedSection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */