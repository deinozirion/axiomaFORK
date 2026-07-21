/*     */ package com.moulberry.axiom.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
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
/*     */ public class Empty
/*     */   implements SelectionBuffer
/*     */ {
/*     */   public int size() {
/*  86 */     return 0;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public class_2338 center() {
/*  91 */     return null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public class_2338 min() {
/*  96 */     return null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public class_2338 max() {
/* 101 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionHistoryElement createHistoryElement() {
/* 106 */     return SelectionHistoryElement.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(int x, int y, int z) {
/* 111 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 116 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer modify(UnaryOperator<ChunkedBooleanRegion> consumer, boolean history) {
/* 121 */     return (new SelectionBuffer.Set(new ChunkedBooleanRegion())).modify(consumer, history);
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer addAABB(class_2338 min, class_2338 max, boolean history) {
/* 126 */     SelectionBuffer buffer = new SelectionBuffer.AABB(min, max);
/* 127 */     if (history) buffer.pushActiveSelectionHistory(null, 0, SelectionHistoryElement.EMPTY); 
/* 128 */     return buffer;
/*     */   }
/*     */   
/*     */   public SelectionBuffer subtractAABB(class_2338 min, class_2338 max, boolean history) {
/* 132 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer intersectAABB(class_2338 min, class_2338 max, boolean history) {
/* 137 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer addSet(PositionSet set, boolean history) {
/* 142 */     SelectionBuffer buffer = new SelectionBuffer.Set(new ChunkedBooleanRegion(set));
/* 143 */     if (history) buffer.pushActiveSelectionHistory(null, 0, SelectionHistoryElement.EMPTY); 
/* 144 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer subtractSet(PositionSet set, boolean history) {
/* 149 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer intersectSet(PositionSet set, boolean history) {
/* 154 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer move(int x, int y, int z, boolean history) {
/* 159 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void callDelete() {}
/*     */ 
/*     */   
/*     */   public CompletableFuture<SelectionBuffer.CopyResult> callCopy(boolean cut, boolean copyAir) {
/* 168 */     return CompletableFuture.completedFuture(null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void forEach(TriIntConsumer consumer) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int effects) {}
/*     */ 
/*     */   
/*     */   public SelectionBuffer optimize() {
/* 181 */     return this;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\SelectionBuffer$Empty.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */