/*     */ package io.leangen.geantyref;
/*     */ 
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.util.AbstractMap;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AnnotatedTypeMap<K extends AnnotatedType, V>
/*     */   implements Map<K, V>
/*     */ {
/*     */   private final Map<K, V> inner;
/*     */   
/*     */   public AnnotatedTypeMap() {
/*  42 */     this(new HashMap<>());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnnotatedTypeMap(Map<K, V> inner) {
/*  52 */     Objects.requireNonNull(inner);
/*  53 */     if (!inner.isEmpty()) {
/*  54 */       throw new IllegalArgumentException("The provided map must be empty");
/*     */     }
/*  56 */     this.inner = inner;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/*  64 */     return this.inner.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  72 */     return this.inner.isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsKey(Object key) {
/*  80 */     return (key instanceof AnnotatedType && this.inner.containsKey(GenericTypeReflector.toCanonical((AnnotatedType)key)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsValue(Object value) {
/*  88 */     return this.inner.containsValue(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V get(Object key) {
/*  96 */     return (key instanceof AnnotatedType) ? this.inner.get(GenericTypeReflector.toCanonical((AnnotatedType)key)) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V put(K key, V value) {
/* 104 */     return this.inner.put(GenericTypeReflector.toCanonical(key), value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V remove(Object key) {
/* 112 */     return (key instanceof AnnotatedType) ? this.inner.remove(GenericTypeReflector.toCanonical((AnnotatedType)key)) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putAll(Map<? extends K, ? extends V> m) {
/* 122 */     Map<? extends K, ? extends V> canonical = (Map<? extends K, ? extends V>)m.entrySet().stream().map(e -> new AbstractMap.SimpleEntry<>(GenericTypeReflector.toCanonical((AnnotatedType)e.getKey()), e.getValue())).collect(Collectors.toMap(AbstractMap.SimpleEntry::getKey, AbstractMap.SimpleEntry::getValue));
/* 123 */     this.inner.putAll(canonical);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 131 */     this.inner.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<K> keySet() {
/* 139 */     return this.inner.keySet();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<V> values() {
/* 147 */     return this.inner.values();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<Map.Entry<K, V>> entrySet() {
/* 155 */     return this.inner.entrySet();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 164 */     return this.inner.equals(o);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 172 */     return this.inner.hashCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V getOrDefault(Object key, V defaultValue) {
/* 180 */     return (key instanceof AnnotatedType) ? this.inner.getOrDefault(GenericTypeReflector.toCanonical((AnnotatedType)key), defaultValue) : defaultValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void forEach(BiConsumer<? super K, ? super V> action) {
/* 188 */     this.inner.forEach(action);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void replaceAll(BiFunction<? super K, ? super V, ? extends V> function) {
/* 196 */     this.inner.replaceAll(function);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V putIfAbsent(K key, V value) {
/* 204 */     return this.inner.putIfAbsent(GenericTypeReflector.toCanonical(key), value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean remove(Object key, Object value) {
/* 212 */     return (key instanceof AnnotatedType && this.inner.remove(GenericTypeReflector.toCanonical((AnnotatedType)key), value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean replace(K key, V oldValue, V newValue) {
/* 220 */     return this.inner.replace(GenericTypeReflector.toCanonical(key), oldValue, newValue);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V replace(K key, V value) {
/* 228 */     return this.inner.replace(GenericTypeReflector.toCanonical(key), value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
/* 236 */     return this.inner.computeIfAbsent(GenericTypeReflector.toCanonical(key), mappingFunction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
/* 244 */     return this.inner.computeIfPresent(GenericTypeReflector.toCanonical(key), remappingFunction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
/* 252 */     return this.inner.compute(GenericTypeReflector.toCanonical(key), remappingFunction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
/* 260 */     return this.inner.merge(GenericTypeReflector.toCanonical(key), value, remappingFunction);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\AnnotatedTypeMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */