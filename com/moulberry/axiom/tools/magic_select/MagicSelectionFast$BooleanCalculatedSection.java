/*     */ package com.moulberry.axiom.tools.magic_select;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortArrayFIFOQueue;
/*     */ import net.minecraft.class_2338;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class BooleanCalculatedSection
/*     */   implements MagicSelectionFast.CalculatedSection
/*     */ {
/*     */   boolean contains;
/*     */   int chunkOriginX;
/*     */   int chunkOriginY;
/*     */   int chunkOriginZ;
/*     */   boolean alreadyChecked = false;
/*     */   
/*     */   public BooleanCalculatedSection(boolean contains, int chunkOriginX, int chunkOriginY, int chunkOriginZ) {
/*  75 */     this.contains = contains;
/*  76 */     this.chunkOriginX = chunkOriginX;
/*  77 */     this.chunkOriginY = chunkOriginY;
/*  78 */     this.chunkOriginZ = chunkOriginZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public void check(ChunkedBooleanRegion region, IntWrapper count, int posX, int posY, int posZ, PositionSet alreadyChecked, LongArrayFIFOQueue toCheck, ShortArrayFIFOQueue sharedQueue) {
/*  83 */     if (this.alreadyChecked)
/*  84 */       return;  this.alreadyChecked = true;
/*     */     
/*  86 */     if (this.contains) {
/*  87 */       for (int i = this.chunkOriginX; i <= this.chunkOriginX + 15; i++) {
/*  88 */         for (int j = this.chunkOriginY; j <= this.chunkOriginY + 15; j++) {
/*  89 */           for (int z = this.chunkOriginZ; z <= this.chunkOriginZ + 15; z++) {
/*  90 */             region.add(i, j, z);
/*  91 */             alreadyChecked.add(i, j, z);
/*     */           } 
/*     */         } 
/*     */       } 
/*  95 */       count.value += 4096;
/*     */ 
/*     */       
/*  98 */       for (int y = this.chunkOriginY - 1; y <= this.chunkOriginY + 16; y++) {
/*  99 */         for (int z = this.chunkOriginZ - 1; z <= this.chunkOriginZ + 16; z++) {
/* 100 */           if (alreadyChecked.add(this.chunkOriginX - 1, y, z)) {
/* 101 */             toCheck.enqueue(class_2338.method_10064(this.chunkOriginX - 1, y, z));
/*     */           }
/* 103 */           if (alreadyChecked.add(this.chunkOriginX + 16, y, z))
/* 104 */             toCheck.enqueue(class_2338.method_10064(this.chunkOriginX + 16, y, z)); 
/*     */         } 
/*     */       } 
/*     */       int x;
/* 108 */       for (x = this.chunkOriginX; x <= this.chunkOriginX + 15; x++) {
/* 109 */         for (int z = this.chunkOriginZ - 1; z <= this.chunkOriginZ + 16; z++) {
/* 110 */           if (alreadyChecked.add(x, this.chunkOriginY - 1, z)) {
/* 111 */             toCheck.enqueue(class_2338.method_10064(x, this.chunkOriginY - 1, z));
/*     */           }
/* 113 */           if (alreadyChecked.add(x, this.chunkOriginY + 16, z)) {
/* 114 */             toCheck.enqueue(class_2338.method_10064(x, this.chunkOriginY + 16, z));
/*     */           }
/*     */         } 
/*     */       } 
/* 118 */       for (x = this.chunkOriginX; x <= this.chunkOriginX + 15; x++) {
/* 119 */         for (int j = this.chunkOriginY; j <= this.chunkOriginY + 15; j++) {
/* 120 */           if (alreadyChecked.add(x, j, this.chunkOriginZ - 1)) {
/* 121 */             toCheck.enqueue(class_2338.method_10064(x, j, this.chunkOriginZ - 1));
/*     */           }
/* 123 */           if (alreadyChecked.add(x, j, this.chunkOriginZ - 1))
/* 124 */             toCheck.enqueue(class_2338.method_10064(x, j, this.chunkOriginZ - 1)); 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionFast$BooleanCalculatedSection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */