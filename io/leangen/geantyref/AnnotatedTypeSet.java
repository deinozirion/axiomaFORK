/*     */ package io.leangen.geantyref;
/*     */ 
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.util.Collection;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AnnotatedTypeSet<E extends AnnotatedType>
/*     */   implements Set<E>
/*     */ {
/*     */   private final Set<E> inner;
/*     */   
/*     */   public AnnotatedTypeSet() {
/*  29 */     this(new HashSet<>());
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotatedTypeSet(Set<E> inner) {
/*  34 */     this.inner = inner;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  39 */     return this.inner.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  44 */     return this.inner.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(Object o) {
/*  49 */     return (o instanceof AnnotatedType && this.inner.contains(GenericTypeReflector.toCanonical((AnnotatedType)o)));
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<E> iterator() {
/*  54 */     return this.inner.iterator();
/*     */   }
/*     */ 
/*     */   
/*     */   public Object[] toArray() {
/*  59 */     return this.inner.toArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> T[] toArray(T[] a) {
/*  64 */     return this.inner.toArray(a);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean add(E e) {
/*  69 */     return this.inner.add(GenericTypeReflector.toCanonical(e));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(Object o) {
/*  74 */     return (o instanceof AnnotatedType && this.inner.remove(GenericTypeReflector.toCanonical((AnnotatedType)o)));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsAll(Collection<?> c) {
/*  79 */     return this.inner.containsAll(canonical(c));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addAll(Collection<? extends E> c) {
/*  84 */     return this.inner.addAll((Collection<? extends E>)c.stream()
/*  85 */         .map(GenericTypeReflector::toCanonical)
/*  86 */         .collect(Collectors.toList()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean retainAll(Collection<?> c) {
/*  91 */     return this.inner.retainAll(canonical(c));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeAll(Collection<?> c) {
/*  96 */     return this.inner.removeAll(canonical(c));
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 101 */     this.inner.clear();
/*     */   }
/*     */   
/*     */   private Collection<?> canonical(Collection<?> c) {
/* 105 */     return (Collection)c.stream()
/* 106 */       .map(e -> (e instanceof AnnotatedType) ? GenericTypeReflector.<AnnotatedType>toCanonical((AnnotatedType)e) : e)
/* 107 */       .collect(Collectors.toList());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\AnnotatedTypeSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */