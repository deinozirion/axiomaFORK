/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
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
/*     */ final class ScalarConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>>
/*     */   implements ConfigValue<N, A>
/*     */ {
/*     */   private final A holder;
/*     */   private volatile Object value;
/*     */   
/*     */   ScalarConfigValue(A holder) {
/*  34 */     this.holder = holder;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object get() {
/*  39 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Object value) {
/*  44 */     if (value != null && !this.holder.options().acceptsType(value.getClass())) {
/*  45 */       throw new IllegalArgumentException("Configuration does not accept objects of type " + value.getClass());
/*     */     }
/*  47 */     this.value = value;
/*     */   }
/*     */ 
/*     */   
/*     */   public A putChild(Object key, A value) {
/*  52 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public A putChildIfAbsent(Object key, A value) {
/*  57 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public A child(Object key) {
/*  62 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterable<A> iterateChildren() {
/*  67 */     return Collections.emptySet();
/*     */   }
/*     */ 
/*     */   
/*     */   public ScalarConfigValue<N, A> copy(A holder) {
/*  72 */     ScalarConfigValue<N, A> copy = new ScalarConfigValue(holder);
/*  73 */     copy.value = this.value;
/*  74 */     return copy;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  79 */     Object value = this.value;
/*  80 */     return ((value instanceof String && ((String)value).isEmpty()) || (value instanceof Collection && ((Collection)value)
/*  81 */       .isEmpty()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  86 */     this.value = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/*  91 */     if (this == other) {
/*  92 */       return true;
/*     */     }
/*  94 */     if (!(other instanceof ScalarConfigValue)) {
/*  95 */       return false;
/*     */     }
/*  97 */     ScalarConfigValue<?, ?> that = (ScalarConfigValue<?, ?>)other;
/*  98 */     return Objects.equals(this.value, that.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 103 */     return 7 + Objects.hashCode(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 108 */     return "ScalarConfigValue{value=" + this.value + '}';
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ScalarConfigValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */