/*     */ package com.moulberry.axiom;
/*     */ import com.moulberry.axiom.hooks.PalettedContainerExt;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_1959;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_6880;
/*     */ import net.minecraft.class_7522;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AsyncChunkProvider {
/*  18 */   private static final class_2680 DEFAULT_STATE = class_2246.field_10243.method_9564();
/*  19 */   private final Long2ObjectMap<class_2841<class_2680>> containerMap = (Long2ObjectMap<class_2841<class_2680>>)new Long2ObjectOpenHashMap();
/*  20 */   private final Long2ObjectMap<class_7522<class_6880<class_1959>>> biomeContainerMap = (Long2ObjectMap<class_7522<class_6880<class_1959>>>)new Long2ObjectOpenHashMap();
/*     */   private final class_1937 level;
/*     */   private final int minSectionY;
/*     */   private final int maxSectionY;
/*     */   private final int maxWorldY;
/*     */   
/*     */   public AsyncChunkProvider(class_1937 level) {
/*  27 */     this.level = level;
/*  28 */     this.minSectionY = level.method_32891();
/*  29 */     this.maxSectionY = level.method_31597();
/*  30 */     this.maxWorldY = level.method_31600();
/*     */   }
/*     */   
/*     */   public int getMaxY() {
/*  34 */     return this.maxWorldY;
/*     */   }
/*     */   
/*     */   public class_2680 getBlockState(class_2338 blockPos) {
/*  38 */     return get(blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260());
/*     */   }
/*     */   @Nullable
/*     */   public class_2841<class_2680> getSection(int sectionX, int sectionY, int sectionZ) {
/*  42 */     if (sectionY < this.minSectionY || sectionY > this.maxSectionY) {
/*  43 */       return null;
/*     */     }
/*     */     
/*  46 */     long pos = class_2338.method_10064(sectionX, sectionY, sectionZ);
/*  47 */     return (class_2841<class_2680>)this.containerMap.computeIfAbsent(pos, k -> {
/*     */           class_2818 chunk = (class_2818)this.level.method_8402(sectionX, sectionZ, class_2806.field_12803, false);
/*     */           if (chunk == null) {
/*     */             return null;
/*     */           }
/*     */           class_2826 levelChunkSection = chunk.method_38259(chunk.method_31603(sectionY));
/*     */           class_2841<class_2680> container = levelChunkSection.method_12265();
/*     */           ((PalettedContainerExt)container).axiom$lock();
/*     */           try {
/*     */             return container.method_39957();
/*     */           } finally {
/*     */             ((PalettedContainerExt)container).axiom$unlock();
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   public class_2680 get(int x, int y, int z) {
/*  64 */     int sectionY = y >> 4;
/*  65 */     if (sectionY < this.minSectionY || sectionY > this.maxSectionY) {
/*  66 */       return DEFAULT_STATE;
/*     */     }
/*     */     
/*  69 */     class_2841<class_2680> section = getSection(x >> 4, sectionY, z >> 4);
/*  70 */     if (section == null) {
/*  71 */       return DEFAULT_STATE;
/*     */     }
/*  73 */     return (class_2680)section.method_12321(x & 0xF, y & 0xF, z & 0xF);
/*     */   }
/*     */   @Nullable
/*     */   public class_7522<class_6880<class_1959>> getBiomeSection(int sectionX, int sectionY, int sectionZ) {
/*  77 */     if (sectionY < this.minSectionY || sectionY > this.maxSectionY) {
/*  78 */       return null;
/*     */     }
/*     */     
/*  81 */     long pos = class_2338.method_10064(sectionX, sectionY, sectionZ);
/*  82 */     return (class_7522<class_6880<class_1959>>)this.biomeContainerMap.computeIfAbsent(pos, k -> {
/*     */           class_2818 chunk = (class_2818)this.level.method_8402(sectionX, sectionZ, class_2806.field_12803, false);
/*     */           if (chunk == null)
/*     */             return null; 
/*     */           class_2826 levelChunkSection = chunk.method_38259(chunk.method_31603(sectionY));
/*     */           return levelChunkSection.method_38294();
/*     */         });
/*     */   }
/*     */   @Nullable
/*     */   public class_6880<class_1959> getBiome(int quartX, int quartY, int quartZ) {
/*  92 */     int sectionY = quartY >> 2;
/*  93 */     if (sectionY < this.minSectionY || sectionY > this.maxSectionY) {
/*  94 */       return null;
/*     */     }
/*     */     
/*  97 */     class_7522<class_6880<class_1959>> section = getBiomeSection(quartX >> 2, quartY >> 2, quartZ >> 2);
/*  98 */     if (section == null) {
/*  99 */       return null;
/*     */     }
/* 101 */     return (class_6880<class_1959>)section.method_12321(quartX & 0x3, quartY & 0x3, quartZ & 0x3);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\AsyncChunkProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */