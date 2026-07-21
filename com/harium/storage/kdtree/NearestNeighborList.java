/*    */ package com.harium.storage.kdtree;
/*    */ 
/*    */ import java.util.PriorityQueue;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class NearestNeighborList<T>
/*    */ {
/*    */   PriorityQueue<NeighborEntry<T>> m_Queue;
/*    */   
/*    */   static class NeighborEntry<T>
/*    */     implements Comparable<NeighborEntry<T>>
/*    */   {
/*    */     final T data;
/*    */     final double value;
/*    */     
/*    */     public NeighborEntry(T data, double value) {
/* 36 */       this.data = data;
/* 37 */       this.value = value;
/*    */     }
/*    */ 
/*    */     
/*    */     public int compareTo(NeighborEntry<T> t) {
/* 42 */       return Double.compare(t.value, this.value);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 49 */   int m_Capacity = 0;
/*    */ 
/*    */   
/*    */   public NearestNeighborList(int capacity) {
/* 53 */     this.m_Capacity = capacity;
/* 54 */     this.m_Queue = new PriorityQueue<>(this.m_Capacity);
/*    */   }
/*    */   
/*    */   public double getMaxPriority() {
/* 58 */     NeighborEntry p = this.m_Queue.peek();
/* 59 */     return (p == null) ? Double.POSITIVE_INFINITY : p.value;
/*    */   }
/*    */   
/*    */   public boolean insert(T object, double priority) {
/* 63 */     if (isCapacityReached()) {
/* 64 */       if (priority > getMaxPriority())
/*    */       {
/* 66 */         return false;
/*    */       }
/* 68 */       this.m_Queue.add(new NeighborEntry<>(object, priority));
/*    */       
/* 70 */       this.m_Queue.poll();
/*    */     } else {
/* 72 */       this.m_Queue.add(new NeighborEntry<>(object, priority));
/*    */     } 
/* 74 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isCapacityReached() {
/* 78 */     return (this.m_Queue.size() >= this.m_Capacity);
/*    */   }
/*    */   
/*    */   public T getHighest() {
/* 82 */     NeighborEntry<T> p = this.m_Queue.peek();
/* 83 */     return (p == null) ? null : p.data;
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 87 */     return (this.m_Queue.size() == 0);
/*    */   }
/*    */   
/*    */   public int getSize() {
/* 91 */     return this.m_Queue.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public T removeHighest() {
/* 96 */     NeighborEntry<T> p = this.m_Queue.poll();
/* 97 */     return (p == null) ? null : p.data;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\harium\storage\kdtree\NearestNeighborList.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */