/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.util.Collections;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class MapConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>>
/*     */   implements ConfigValue<N, A>
/*     */ {
/*     */   private final A holder;
/*     */   volatile Map<Object, A> values;
/*     */   
/*     */   MapConfigValue(A holder) {
/*  36 */     this.holder = holder;
/*  37 */     this.values = newMap();
/*     */   }
/*     */   
/*     */   private Map<Object, A> newMap() {
/*  41 */     Map<Object, A> ret = this.holder.options().mapFactory().create();
/*  42 */     if (!(ret instanceof java.util.concurrent.ConcurrentMap)) {
/*  43 */       return Collections.synchronizedMap(ret);
/*     */     }
/*  45 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object get() {
/*  51 */     Map<Object, Object> value = new LinkedHashMap<>();
/*  52 */     for (Map.Entry<Object, A> ent : this.values.entrySet()) {
/*  53 */       value.put(ent.getKey(), ((AbstractConfigurationNode)ent.getValue()).raw());
/*     */     }
/*  55 */     return value;
/*     */   }
/*     */   
/*     */   public Map<Object, N> unwrapped() {
/*  59 */     Map<Object, N> unwrapped = new LinkedHashMap<>();
/*  60 */     this.values.forEach((k, v) -> unwrapped.put(k, v.self()));
/*  61 */     return Collections.unmodifiableMap(unwrapped);
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Object value) {
/*  66 */     if (value instanceof Map) {
/*  67 */       Map<Object, A> newValue = newMap();
/*  68 */       for (Map.Entry<?, ?> ent : (Iterable<Map.Entry<?, ?>>)((Map)value).entrySet()) {
/*  69 */         if (ent.getValue() == null) {
/*     */           continue;
/*     */         }
/*  72 */         A child = (A)this.holder.createNode(ent.getKey());
/*  73 */         newValue.put(ent.getKey(), child);
/*  74 */         ((AbstractConfigurationNode)child).attached = true;
/*  75 */         child.raw(ent.getValue());
/*     */       } 
/*  77 */       synchronized (this) {
/*  78 */         Map<Object, A> oldMap = this.values;
/*  79 */         this.values = newValue;
/*  80 */         detachChildren(oldMap);
/*     */       } 
/*     */     } else {
/*  83 */       throw new IllegalArgumentException("Map configuration values can only be set to values of type Map");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public A putChild(Object key, A value) {
/*  89 */     if (value == null) {
/*  90 */       return this.values.remove(key);
/*     */     }
/*  92 */     return this.values.put(key, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public A putChildIfAbsent(Object key, A value) {
/*  98 */     if (value == null) {
/*  99 */       return this.values.remove(key);
/*     */     }
/* 101 */     return this.values.putIfAbsent(key, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public A child(Object key) {
/* 107 */     return this.values.get(key);
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterable<A> iterateChildren() {
/* 112 */     return this.values.values();
/*     */   }
/*     */ 
/*     */   
/*     */   public MapConfigValue<N, A> copy(A holder) {
/* 117 */     MapConfigValue<N, A> copy = new MapConfigValue(holder);
/* 118 */     for (Map.Entry<Object, A> ent : this.values.entrySet()) {
/* 119 */       copy.values.put(ent.getKey(), (A)((AbstractConfigurationNode)ent.getValue()).copy(holder));
/*     */     }
/* 121 */     return copy;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 126 */     return this.values.isEmpty();
/*     */   }
/*     */   
/*     */   private void detachChildren(Map<Object, ? extends AbstractConfigurationNode<?, ?>> map) {
/* 130 */     for (AbstractConfigurationNode<?, ?> value : map.values()) {
/* 131 */       value.attached = false;
/* 132 */       if (Objects.equals(value.parent(), this.holder)) {
/* 133 */         value.clear();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 140 */     synchronized (this) {
/* 141 */       Map<Object, A> oldMap = this.values;
/* 142 */       this.values = newMap();
/* 143 */       detachChildren(oldMap);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 149 */     if (this == other) {
/* 150 */       return true;
/*     */     }
/* 152 */     if (!(other instanceof MapConfigValue)) {
/* 153 */       return false;
/*     */     }
/* 155 */     MapConfigValue<?, ?> that = (MapConfigValue<?, ?>)other;
/* 156 */     return Objects.equals(this.values, that.values);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 161 */     return this.values.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 166 */     return "MapConfigValue{values=" + this.values + '}';
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\MapConfigValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */