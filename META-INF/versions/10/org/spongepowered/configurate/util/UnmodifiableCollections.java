/*     */ package META-INF.versions.10.org.spongepowered.configurate.util;
/*     */ 
/*     */ import java.util.Collections;
/*     */ import java.util.LinkedHashMap;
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
/*     */ public final class UnmodifiableCollections
/*     */ {
/*     */   public static <E> List<E> copyOf(List<E> original) {
/*  46 */     return List.copyOf(original);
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
/*     */   public static <E> Set<E> copyOf(Set<E> original) {
/*  58 */     return Set.copyOf(original);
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
/*     */   public static <K, V> Map<K, V> copyOf(Map<? extends K, ? extends V> original) {
/*  71 */     return Map.copyOf(original);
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
/*     */   @SafeVarargs
/*     */   public static <E> List<E> toList(E... original) {
/*  87 */     return List.of((Object[])original);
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
/*     */   @SafeVarargs
/*     */   public static <E> Set<E> toSet(E... original) {
/* 101 */     return Set.of((Object[])original);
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
/*     */   public static <K, V> Map<K, V> buildMap(Consumer<Map<K, V>> handler) {
/* 114 */     LinkedHashMap<K, V> builder = new LinkedHashMap<>();
/* 115 */     ((Consumer<LinkedHashMap<K, V>>)Objects.requireNonNull(handler, "handler")).accept(builder);
/* 116 */     return Collections.unmodifiableMap(builder);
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
/* 130 */     return Map.entry(key, value);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\META-INF\versions\10\org\spongepowered\configurat\\util\UnmodifiableCollections.class
 * Java compiler version: 10 (54.0)
 * JD-Core Version:       1.1.3
 */