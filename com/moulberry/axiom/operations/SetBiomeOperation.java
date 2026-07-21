/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.world_modification.BiomeBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import net.minecraft.class_1959;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_6880;
/*     */ 
/*     */ public class SetBiomeOperation {
/*     */   public static void setBiome(class_5321<class_1959> biome, boolean fillVertically) {
/*  20 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*     */     
/*  22 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  23 */       setBiomeAABB(aabb, biome, fillVertically); }
/*  24 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  25 */       setBiomeSet(set, biome, fillVertically); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void setBiomeAABB(SelectionBuffer.AABB aabb, class_5321<class_1959> biome, boolean fillVertically) {
/*  30 */     class_638 world = (class_310.method_1551()).field_1687;
/*  31 */     if (world == null)
/*     */       return; 
/*  33 */     BiomeBuffer setOperation = new BiomeBuffer();
/*  34 */     BiomeBuffer previousBiomesForUndo = new BiomeBuffer();
/*     */     
/*  36 */     int minX = aabb.min().method_10263() >> 2;
/*  37 */     int minZ = aabb.min().method_10260() >> 2;
/*  38 */     int maxX = aabb.max().method_10263() >> 2;
/*  39 */     int maxZ = aabb.max().method_10260() >> 2;
/*     */     
/*  41 */     if (fillVertically)
/*  42 */     { for (int bx = minX; bx <= maxX; bx++) {
/*  43 */         for (int bz = minZ; bz <= maxZ; bz++) {
/*  44 */           class_2818 chunk = (class_2818)world.method_8402(bx >> 2, bz >> 2, class_2806.field_12803, false);
/*  45 */           if (chunk != null) {
/*     */             
/*  47 */             int sectionCount = chunk.method_32890();
/*  48 */             int minSection = chunk.method_32891();
/*  49 */             for (int i = 0; i < sectionCount; i++) {
/*  50 */               class_2826 section = chunk.method_38259(i);
/*  51 */               for (int y = 0; y < 4; y++) {
/*  52 */                 class_6880<class_1959> oldBiome = section.method_38293(bx & 0x3, y, bz & 0x3);
/*  53 */                 if (oldBiome instanceof class_6880.class_6883) { class_6880.class_6883<class_1959> reference = (class_6880.class_6883<class_1959>)oldBiome;
/*  54 */                   class_5321<class_1959> oldBiomeKey = reference.method_40237();
/*     */                   
/*  56 */                   if (oldBiomeKey != biome) {
/*  57 */                     int by = (i + minSection << 2) + y;
/*  58 */                     setOperation.set(bx, by, bz, biome);
/*  59 */                     previousBiomesForUndo.set(bx, by, bz, oldBiomeKey);
/*     */                   }  }
/*     */               
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }  }
/*  67 */     else { int minY = aabb.min().method_10264() >> 2;
/*  68 */       int maxY = aabb.max().method_10264() >> 2;
/*     */       
/*  70 */       for (int bx = minX; bx <= maxX; bx++) {
/*  71 */         for (int by = minY; by <= maxY; by++) {
/*  72 */           for (int bz = minZ; bz <= maxZ; bz++) {
/*  73 */             class_2818 chunk = (class_2818)world.method_8402(bx >> 2, bz >> 2, class_2806.field_12803, false);
/*  74 */             if (chunk != null) {
/*     */               
/*  76 */               int sectionIndex = world.method_31603(by >> 2);
/*  77 */               if (sectionIndex >= 0 && sectionIndex < chunk.method_32890()) {
/*  78 */                 class_2826 section = chunk.method_38259(sectionIndex);
/*     */                 
/*  80 */                 class_6880<class_1959> oldBiome = section.method_38293(bx & 0x3, by & 0x3, bz & 0x3);
/*  81 */                 if (oldBiome instanceof class_6880.class_6883) { class_6880.class_6883<class_1959> reference = (class_6880.class_6883<class_1959>)oldBiome;
/*  82 */                   class_5321<class_1959> oldBiomeKey = reference.method_40237();
/*     */                   
/*  84 */                   if (oldBiomeKey != biome) {
/*  85 */                     setOperation.set(bx, by, bz, biome);
/*  86 */                     previousBiomesForUndo.set(bx, by, bz, oldBiomeKey);
/*     */                   }  }
/*     */               
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }  }
/*  94 */      String historyDescription = "Set biome to " + String.valueOf(biome.method_29177());
/*  95 */     Dispatcher.push(new HistoryEntry(setOperation, previousBiomesForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void setBiomeSet(SelectionBuffer.Set set, class_5321<class_1959> biome, boolean fillVertically) {
/*  99 */     class_638 world = (class_310.method_1551()).field_1687;
/* 100 */     if (world == null)
/*     */       return; 
/* 102 */     PositionSet alreadyChecked = new PositionSet();
/* 103 */     BiomeBuffer setOperation = new BiomeBuffer();
/* 104 */     BiomeBuffer previousBiomesForUndo = new BiomeBuffer();
/*     */     
/* 106 */     if (fillVertically) {
/* 107 */       set.selectionRegion.forEach((x, y, z) -> {
/*     */             int bx = x >> 2;
/*     */             int bz = z >> 2;
/*     */             if (alreadyChecked.add(bx, 0, bz)) {
/*     */               class_2818 chunk = (class_2818)world.method_8402(bx >> 2, bz >> 2, class_2806.field_12803, false);
/*     */               if (chunk == null) {
/*     */                 return;
/*     */               }
/*     */               int sectionCount = chunk.method_32890();
/*     */               int minSection = chunk.method_32891();
/*     */               for (int i = 0; i < sectionCount; i++) {
/*     */                 class_2826 section = chunk.method_38259(i);
/*     */                 for (int ly = 0; ly < 4; ly++) {
/*     */                   class_6880<class_1959> oldBiome = section.method_38293(bx & 0x3, ly, bz & 0x3);
/*     */                   if (oldBiome instanceof class_6880.class_6883) {
/*     */                     class_6880.class_6883<class_1959> reference = (class_6880.class_6883<class_1959>)oldBiome;
/*     */                     class_5321<class_1959> oldBiomeKey = reference.method_40237();
/*     */                     if (oldBiomeKey != biome) {
/*     */                       int by = (i + minSection << 2) + ly;
/*     */                       setOperation.set(bx, by, bz, biome);
/*     */                       previousBiomesForUndo.set(bx, by, bz, oldBiomeKey);
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           });
/*     */     } else {
/* 135 */       set.selectionRegion.forEach((x, y, z) -> {
/*     */             int bx = x >> 2;
/*     */             int by = y >> 2;
/*     */             int bz = z >> 2;
/*     */             if (alreadyChecked.add(bx, by, bz)) {
/*     */               class_2818 chunk = (class_2818)world.method_8402(bx >> 2, bz >> 2, class_2806.field_12803, false);
/*     */               if (chunk == null) {
/*     */                 return;
/*     */               }
/*     */               int sectionIndex = world.method_31603(by >> 2);
/*     */               if (sectionIndex < 0 || sectionIndex >= chunk.method_32890()) {
/*     */                 return;
/*     */               }
/*     */               class_2826 section = chunk.method_38259(sectionIndex);
/*     */               class_6880<class_1959> oldBiome = section.method_38293(bx & 0x3, by & 0x3, bz & 0x3);
/*     */               if (oldBiome instanceof class_6880.class_6883) {
/*     */                 class_6880.class_6883<class_1959> reference = (class_6880.class_6883<class_1959>)oldBiome;
/*     */                 class_5321<class_1959> oldBiomeKey = reference.method_40237();
/*     */                 if (oldBiomeKey != biome) {
/*     */                   setOperation.set(bx, by, bz, biome);
/*     */                   previousBiomesForUndo.set(bx, by, bz, oldBiomeKey);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           });
/*     */     } 
/* 161 */     String historyDescription = "Set biome to " + String.valueOf(biome.method_29177());
/* 162 */     Dispatcher.push(new HistoryEntry(setOperation, previousBiomesForUndo, set.selectionRegion.getCenter(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\SetBiomeOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */