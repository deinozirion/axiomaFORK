/*     */ package org.spongepowered.configurate.util;
/*     */ 
/*     */ import java.util.AbstractMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class UnmodifiableCollections
/*     */ {
/*     */   public static <E> List<E> copyOf(List<E> original) {
/*  52 */     switch (original.size()) {
/*     */       case 0:
/*  54 */         return Collections.emptyList();
/*     */       case 1:
/*  56 */         return Collections.singletonList(original.get(0));
/*     */     } 
/*  58 */     return Collections.unmodifiableList(new ArrayList<>(original));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <E> Set<E> copyOf(Set<E> original) {
/*  71 */     switch (original.size()) {
/*     */       case 0:
/*  73 */         return Collections.emptySet();
/*     */       case 1:
/*  75 */         return Collections.singleton(original.iterator().next());
/*     */     } 
/*  77 */     return Collections.unmodifiableSet(new LinkedHashSet<>(original));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <K, V> Map<K, V> copyOf(Map<K, V> original) {
/*     */     Map.Entry<K, V> entry;
/*  91 */     switch (original.size()) {
/*     */       case 0:
/*  93 */         return Collections.emptyMap();
/*     */       case 1:
/*  95 */         entry = original.entrySet().iterator().next();
/*  96 */         return Collections.singletonMap(entry.getKey(), entry.getValue());
/*     */     } 
/*  98 */     if (original instanceof LinkedHashMap) {
/*  99 */       return Collections.unmodifiableMap(new LinkedHashMap<>(original));
/*     */     }
/* 101 */     return Collections.unmodifiableMap(new HashMap<>(original));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   public static <E> List<E> toList(E... original) {
/* 118 */     switch (original.length) {
/*     */       case 0:
/* 120 */         return Collections.emptyList();
/*     */       case 1:
/* 122 */         return Collections.singletonList(original[0]);
/*     */     } 
/* 124 */     return Collections.unmodifiableList(new ArrayList<>(Arrays.asList(original)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   public static <E> Set<E> toSet(E... original) {
/* 139 */     switch (original.length) {
/*     */       case 0:
/* 141 */         return Collections.emptySet();
/*     */       case 1:
/* 143 */         return Collections.singleton(original[0]);
/*     */     } 
/* 145 */     return Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(original)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <K, V> Map<K, V> buildMap(Consumer<Map<K, V>> handler) {
/* 159 */     Map<K, V> builder = new LinkedHashMap<>();
/* 160 */     ((Consumer<Map<K, V>>)Objects.<Consumer<Map<K, V>>>requireNonNull(handler, "handler")).accept(builder);
/* 161 */     return Collections.unmodifiableMap(builder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <K, V> Map.Entry<K, V> immutableMapEntry(K key, V value) {
/* 175 */     return new AbstractMap.SimpleImmutableEntry<>(key, value);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\UnmodifiableCollections.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */