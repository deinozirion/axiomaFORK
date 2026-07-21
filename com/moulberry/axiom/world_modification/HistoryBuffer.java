/*    */ package com.moulberry.axiom.world_modification;
/*    */ 
/*    */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class HistoryBuffer<T>
/*    */ {
/* 11 */   private final List<HistoryEntry<T>> entries = new ArrayList<>();
/* 12 */   private int position = -1;
/* 13 */   private long sizeInBytes = 0L;
/*    */   
/*    */   public int getPosition() {
/* 16 */     return this.position;
/*    */   }
/*    */   
/*    */   public long getSizeInBytes() {
/* 20 */     return this.sizeInBytes;
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public void unsafeSetPosition(int position) {
/* 25 */     if (position < -1 || position > this.entries.size()) throw new FaultyImplementationError(); 
/* 26 */     this.position = position;
/*    */   }
/*    */   
/*    */   public int getSize() {
/* 30 */     return this.entries.size();
/*    */   }
/*    */   @Nullable
/*    */   public HistoryEntry<T> getHistoryEntry(int index) {
/* 34 */     return this.entries.get(index);
/*    */   }
/*    */   
/*    */   public void clear() {
/* 38 */     this.entries.clear();
/* 39 */     this.position = -1;
/* 40 */     this.sizeInBytes = 0L;
/*    */   }
/*    */ 
/*    */   
/*    */   public void push(HistoryEntry<T> entry) {
/* 45 */     while (this.entries.size() - 1 > this.position) {
/* 46 */       HistoryEntry<T> removed = this.entries.remove(this.entries.size() - 1);
/* 47 */       this.sizeInBytes -= removed.bytes();
/*    */     } 
/*    */     
/* 50 */     this.entries.add(entry);
/* 51 */     this.sizeInBytes += entry.bytes();
/* 52 */     this.position++;
/*    */   }
/*    */   
/*    */   public boolean canUndo() {
/* 56 */     return (this.position >= 0);
/*    */   }
/*    */   @Nullable
/*    */   public HistoryEntry<T> undo(int requiredModifiers) {
/* 60 */     if (!canUndo()) return null;
/*    */     
/* 62 */     HistoryEntry<T> entry = this.entries.get(this.position);
/* 63 */     if (requiredModifiers != 0 && !entry.hasModifier(requiredModifiers)) return null;
/*    */     
/* 65 */     this.position--;
/* 66 */     return entry;
/*    */   }
/*    */   
/*    */   public boolean canRedo() {
/* 70 */     return (this.position < this.entries.size() - 1);
/*    */   }
/*    */   @Nullable
/*    */   public HistoryEntry<T> redo(int requiredModifiers) {
/* 74 */     if (!canRedo()) return null;
/*    */     
/* 76 */     HistoryEntry<T> entry = this.entries.get(this.position + 1);
/* 77 */     if (requiredModifiers != 0 && !entry.hasModifier(requiredModifiers)) return null;
/*    */     
/* 79 */     this.position++;
/* 80 */     return entry;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\HistoryBuffer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */