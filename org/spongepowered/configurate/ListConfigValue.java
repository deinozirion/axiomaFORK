/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/*     */ import org.spongepowered.configurate.serialize.Scalars;
/*     */ import org.spongepowered.configurate.util.UnmodifiableCollections;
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
/*     */ final class ListConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>>
/*     */   implements ConfigValue<N, A>
/*     */ {
/*  37 */   static final AtomicReferenceFieldUpdater<ListConfigValue, List> VALUES_HANDLE = AtomicReferenceFieldUpdater.newUpdater(ListConfigValue.class, List.class, "values");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  45 */   static final Object UNALLOCATED_IDX = new Object()
/*     */     {
/*     */       public String toString() {
/*  48 */         return "<list unallocated>";
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   private final A holder;
/*     */ 
/*     */ 
/*     */   
/*     */   static boolean likelyListKey(Object key) {
/*  59 */     return (key instanceof Integer || key == UNALLOCATED_IDX);
/*     */   }
/*     */ 
/*     */   
/*  63 */   volatile List<A> values = new ArrayList<>();
/*     */   
/*     */   ListConfigValue(A holder) {
/*  66 */     this.holder = holder;
/*     */   }
/*     */   
/*     */   ListConfigValue(A holder, Object startValue) {
/*  70 */     this.holder = holder;
/*  71 */     if (startValue != null) {
/*  72 */       A child = (A)holder.createNode(Integer.valueOf(0));
/*  73 */       ((AbstractConfigurationNode)child).attached = true;
/*  74 */       child.raw(startValue);
/*  75 */       this.values.add(child);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Object get() {
/*  81 */     List<A> values = this.values;
/*  82 */     synchronized (values) {
/*  83 */       List<Object> ret = new ArrayList(values.size());
/*  84 */       for (AbstractConfigurationNode abstractConfigurationNode : values) {
/*  85 */         ret.add(abstractConfigurationNode.raw());
/*     */       }
/*  87 */       return ret;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<N> unwrapped() {
/*  92 */     List<A> orig = this.values;
/*  93 */     synchronized (orig) {
/*  94 */       List<N> ret = new ArrayList<>(orig.size());
/*  95 */       for (AbstractConfigurationNode abstractConfigurationNode : orig) {
/*  96 */         ret.add((N)abstractConfigurationNode.self());
/*     */       }
/*  98 */       return Collections.unmodifiableList(ret);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(Object value) {
/* 105 */     if (!(value instanceof Collection)) {
/* 106 */       value = Collections.singleton(value);
/*     */     }
/* 108 */     Collection<?> valueAsList = (Collection)value;
/* 109 */     List<A> newValue = new ArrayList<>(valueAsList.size());
/*     */     
/* 111 */     int count = 0;
/* 112 */     for (Object o : valueAsList) {
/* 113 */       if (o == null) {
/*     */         continue;
/*     */       }
/*     */       
/* 117 */       A child = (A)this.holder.createNode(Integer.valueOf(count));
/* 118 */       newValue.add(count, child);
/* 119 */       ((AbstractConfigurationNode)child).attached = true;
/* 120 */       child.raw(o);
/* 121 */       count++;
/*     */     } 
/* 123 */     detachNodes(VALUES_HANDLE.getAndSet(this, newValue));
/*     */   }
/*     */ 
/*     */   
/*     */   public A putChild(Object key, A value) {
/* 128 */     return putChildInternal(key, value, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public A putChildIfAbsent(Object key, A value) {
/* 133 */     return putChildInternal(key, value, true);
/*     */   }
/*     */   
/*     */   private A putChildInternal(Object index, A value, boolean onlyIfAbsent) {
/* 137 */     if (index == UNALLOCATED_IDX) {
/* 138 */       if (value != null) {
/*     */         List<A> values;
/*     */         
/*     */         do {
/* 142 */           values = this.values;
/* 143 */           values.add(value);
/* 144 */           ((AbstractConfigurationNode)value).key = Integer.valueOf(values.lastIndexOf(value));
/* 145 */         } while (!VALUES_HANDLE.compareAndSet(this, values, values));
/*     */       } 
/* 147 */       return null;
/*     */     } 
/* 149 */     return putChildInternal(((Integer)index).intValue(), value, onlyIfAbsent);
/*     */   }
/*     */ 
/*     */   
/*     */   private A putChildInternal(int index, A value, boolean onlyIfAbsent) {
/* 154 */     A ret = null;
/*     */     while (true) {
/*     */       AbstractConfigurationNode abstractConfigurationNode;
/* 157 */       List<A> values = this.values;
/* 158 */       synchronized (values) {
/* 159 */         if (value == null) {
/*     */           
/* 161 */           if (index >= 0 && index < values.size())
/*     */           {
/* 163 */             abstractConfigurationNode = (AbstractConfigurationNode)values.remove(index);
/*     */             
/* 165 */             for (int i = index; i < values.size(); i++) {
/* 166 */               ((AbstractConfigurationNode)values.get(i)).key = Integer.valueOf(index);
/*     */             }
/*     */           }
/*     */         
/*     */         }
/* 171 */         else if (index >= 0 && index < values.size()) {
/* 172 */           if (onlyIfAbsent) {
/* 173 */             return values.get(index);
/*     */           }
/* 175 */           abstractConfigurationNode = (AbstractConfigurationNode)values.set(index, value);
/*     */         } else {
/*     */           
/* 178 */           values.add(index, value);
/*     */         } 
/*     */       } 
/*     */       
/* 182 */       if (VALUES_HANDLE.compareAndSet(this, values, values))
/* 183 */         return (A)abstractConfigurationNode; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public A child(Object key) {
/* 188 */     Integer value = (Integer)Scalars.INTEGER.tryDeserialize(key);
/* 189 */     if (value == null || value.intValue() < 0) {
/* 190 */       return null;
/*     */     }
/*     */     
/* 193 */     List<A> values = this.values;
/* 194 */     synchronized (values) {
/* 195 */       if (value.intValue() >= values.size()) {
/* 196 */         return null;
/*     */       }
/* 198 */       return values.get(value.intValue());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterable<A> iterateChildren() {
/* 204 */     List<A> values = this.values;
/* 205 */     synchronized (values) {
/* 206 */       return UnmodifiableCollections.copyOf(values);
/*     */     } 
/*     */   }
/*     */   
/*     */   public ListConfigValue<N, A> copy(A holder) {
/*     */     List<A> copyValues;
/* 212 */     ListConfigValue<N, A> copy = new ListConfigValue(holder);
/*     */ 
/*     */     
/* 215 */     List<A> values = this.values;
/* 216 */     synchronized (values) {
/* 217 */       copyValues = new ArrayList<>(values.size());
/* 218 */       for (AbstractConfigurationNode abstractConfigurationNode : values) {
/* 219 */         copyValues.add((A)abstractConfigurationNode.copy(holder));
/*     */       }
/*     */     } 
/*     */     
/* 223 */     copy.values = copyValues;
/* 224 */     return copy;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 229 */     return this.values.isEmpty();
/*     */   }
/*     */   
/*     */   private void detachNodes(List<? extends AbstractConfigurationNode<?, ?>> children) {
/* 233 */     synchronized (children) {
/* 234 */       for (AbstractConfigurationNode<?, ?> node : children) {
/* 235 */         node.attached = false;
/* 236 */         if (Objects.equals(node.parent(), this.holder)) {
/* 237 */           node.clear();
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 246 */     List<A> oldValues = VALUES_HANDLE.getAndSet(this, new ArrayList());
/* 247 */     detachNodes(oldValues);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 252 */     if (this == other) {
/* 253 */       return true;
/*     */     }
/* 255 */     if (!(other instanceof ListConfigValue)) {
/* 256 */       return false;
/*     */     }
/* 258 */     ListConfigValue<?, ?> that = (ListConfigValue<?, ?>)other;
/* 259 */     return Objects.equals(this.values, that.values);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 264 */     return this.values.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 269 */     return "ListConfigValue{values=" + this.values.toString() + '}';
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ListConfigValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */