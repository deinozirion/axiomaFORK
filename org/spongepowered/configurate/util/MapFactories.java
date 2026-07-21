/*     */ package org.spongepowered.configurate.util;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.ConcurrentMap;
/*     */ import java.util.concurrent.ConcurrentSkipListMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class MapFactories
/*     */ {
/*     */   public static MapFactory unordered() {
/*  44 */     return DefaultFactory.UNORDERED;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MapFactory sorted(Comparator<Object> comparator) {
/*  55 */     return new SortedMapFactory(Objects.<Comparator>requireNonNull(comparator, "comparator"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MapFactory sortedNatural() {
/*  66 */     return DefaultFactory.SORTED_NATURAL;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MapFactory insertionOrdered() {
/*  76 */     return DefaultFactory.INSERTION_ORDERED;
/*     */   }
/*     */   
/*     */   private enum DefaultFactory implements MapFactory {
/*  80 */     UNORDERED
/*     */     {
/*     */       public <K, V> ConcurrentMap<K, V> create() {
/*  83 */         return new ConcurrentHashMap<>();
/*     */       }
/*     */     },
/*  86 */     SORTED_NATURAL
/*     */     {
/*     */       public <K, V> ConcurrentMap<K, V> create() {
/*  89 */         return new ConcurrentSkipListMap<>();
/*     */       }
/*     */     },
/*  92 */     INSERTION_ORDERED
/*     */     {
/*     */       public <K, V> Map<K, V> create() {
/*  95 */         return new LinkedHashMap<>();
/*     */       }
/*     */     };
/*     */   }
/*     */   
/*     */   private static final class SortedMapFactory implements MapFactory {
/*     */     private final Comparator<Object> comparator;
/*     */     
/*     */     private SortedMapFactory(Comparator<Object> comparator) {
/* 104 */       this.comparator = comparator;
/*     */     }
/*     */ 
/*     */     
/*     */     public <K, V> ConcurrentMap<K, V> create() {
/* 109 */       return new ConcurrentSkipListMap<>((Comparator)this.comparator);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/* 114 */       return (obj instanceof SortedMapFactory && this.comparator.equals(((SortedMapFactory)obj).comparator));
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 119 */       return this.comparator.hashCode();
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 124 */       return "SortedMapFactory{comparator=" + this.comparator + '}';
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\MapFactories.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */