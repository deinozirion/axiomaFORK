/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import java.lang.reflect.Array;
/*     */ import java.util.AbstractList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.NoSuchElementException;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ public class JoinedList<E> extends AbstractList<E> {
/*     */   private final List<E> first;
/*     */   
/*     */   public JoinedList(List<E> first, List<E> second) {
/*  14 */     this.first = first;
/*  15 */     this.second = second;
/*     */   }
/*     */   private final List<E> second;
/*     */   
/*     */   public int size() {
/*  20 */     return this.first.size() + this.second.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  25 */     return (this.first.isEmpty() && this.second.isEmpty());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(Object o) {
/*  30 */     return (this.first.contains(o) || this.second.contains(o));
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public Iterator<E> iterator() {
/*  36 */     return new Iterator<E>() {
/*  37 */         private final Iterator<E> firstIterator = JoinedList.this.first.iterator();
/*  38 */         private final Iterator<E> secondIterator = JoinedList.this.second.iterator();
/*     */         
/*     */         private boolean iteratingFirst = true;
/*     */         
/*     */         public boolean hasNext() {
/*  43 */           if (this.iteratingFirst) {
/*  44 */             boolean hasNext = this.firstIterator.hasNext();
/*  45 */             if (hasNext) return true; 
/*  46 */             this.iteratingFirst = false;
/*     */           } 
/*  48 */           return this.secondIterator.hasNext();
/*     */         }
/*     */ 
/*     */         
/*     */         public E next() {
/*  53 */           if (!hasNext()) throw new NoSuchElementException(); 
/*  54 */           if (this.iteratingFirst) {
/*  55 */             return this.firstIterator.next();
/*     */           }
/*  57 */           return this.secondIterator.next();
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public void remove() {
/*  63 */           if (!hasNext()) throw new NoSuchElementException(); 
/*  64 */           if (this.iteratingFirst) {
/*  65 */             this.firstIterator.remove();
/*     */           } else {
/*  67 */             this.secondIterator.remove();
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public Object[] toArray() {
/*  76 */     Object[] array = this.first.toArray(new Object[size()]);
/*  77 */     System.arraycopy(this.second.toArray(), 0, array, this.first.size(), this.second.size());
/*  78 */     return array;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public <T> T[] toArray(@NotNull T[] a) {
/*  85 */     if (a.length < size()) {
/*  86 */       a = (T[])Array.newInstance(a.getClass().getComponentType(), size());
/*     */     }
/*     */     
/*  89 */     Object[] array = this.first.toArray((Object[])a);
/*  90 */     System.arraycopy(this.second.toArray(), 0, array, this.first.size(), this.second.size());
/*  91 */     return (T[])array;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean add(E e) {
/*  96 */     return this.second.add(e);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(Object o) {
/* 101 */     if (this.first.remove(o)) {
/* 102 */       return true;
/*     */     }
/* 104 */     return this.second.remove(o);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 109 */     this.first.clear();
/* 110 */     this.second.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public E get(int index) {
/* 115 */     if (index >= this.first.size()) {
/* 116 */       return this.second.get(index - this.first.size());
/*     */     }
/* 118 */     return this.first.get(index);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public E set(int index, E element) {
/* 124 */     if (index >= this.first.size()) {
/* 125 */       return this.second.set(index - this.first.size(), element);
/*     */     }
/* 127 */     return this.first.set(index, element);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(int index, E element) {
/* 133 */     if (index >= this.first.size()) {
/* 134 */       this.second.add(index - this.first.size(), element);
/*     */     } else {
/* 136 */       this.first.add(index, element);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public E remove(int index) {
/* 142 */     if (index >= this.first.size()) {
/* 143 */       return this.second.remove(index - this.first.size());
/*     */     }
/* 145 */     return this.first.remove(index);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int indexOf(Object o) {
/* 151 */     int firstIndex = this.first.indexOf(o);
/* 152 */     if (firstIndex != -1) return firstIndex; 
/* 153 */     return this.second.indexOf(o) + this.first.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public int lastIndexOf(Object o) {
/* 158 */     int secondIndex = this.second.lastIndexOf(o);
/* 159 */     if (secondIndex != -1) return secondIndex + this.first.size(); 
/* 160 */     return this.first.lastIndexOf(o);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\JoinedList.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */