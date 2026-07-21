/*     */ package com.moulberry.axiom.tools.magic_select;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortArrayFIFOQueue;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2248;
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
/*     */ public class MagicSelectionTask
/*     */ {
/*     */   public Long2ObjectMap<MagicSelectionFast.CalculatedSection> calculatedSections;
/* 177 */   public PositionSet alreadyChecked = new PositionSet();
/* 178 */   public LongArrayFIFOQueue toCheck = new LongArrayFIFOQueue();
/*     */   public class_1937 world;
/*     */   public ChunkedBooleanRegion region;
/*     */   public class_2248 originalBlock;
/*     */   
/*     */   public MagicSelectionTask(ChunkedBooleanRegion region, class_1937 world, class_2338 position) {
/* 184 */     this.calculatedSections = (Long2ObjectMap<MagicSelectionFast.CalculatedSection>)new Long2ObjectOpenHashMap();
/* 185 */     this.originalBlock = world.method_8320(position).method_26204();
/* 186 */     this.region = region;
/* 187 */     this.world = world;
/*     */     
/* 189 */     this.toCheck.enqueue(class_2338.method_10064(position.method_10263(), position.method_10264(), position.method_10260()));
/* 190 */     this.alreadyChecked.add(position.method_10263(), position.method_10264(), position.method_10260());
/*     */   }
/*     */   
/*     */   public void fill(int until) {
/* 194 */     IntWrapper count = new IntWrapper();
/* 195 */     ShortArrayFIFOQueue sharedQueue = new ShortArrayFIFOQueue(64);
/*     */     
/* 197 */     while (!this.toCheck.isEmpty() && count.value < until) {
/* 198 */       long pos = this.toCheck.dequeueLong();
/*     */       
/* 200 */       int x = class_2338.method_10061(pos);
/* 201 */       int y = class_2338.method_10071(pos);
/* 202 */       int z = class_2338.method_10083(pos);
/* 203 */       int cx = x >> 4;
/* 204 */       int cy = y >> 4;
/* 205 */       int cz = z >> 4;
/*     */       
/* 207 */       MagicSelectionFast.CalculatedSection section = (MagicSelectionFast.CalculatedSection)this.calculatedSections.computeIfAbsent(
/* 208 */           class_2338.method_10064(cx, cy, cz), k -> MagicSelectionFast.calculateSection(this.world, cx, cy, cz, this.originalBlock));
/* 209 */       section.check(this.region, count, x, y, z, this.alreadyChecked, this.toCheck, sharedQueue);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\magic_select\MagicSelectionFast$MagicSelectionTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */