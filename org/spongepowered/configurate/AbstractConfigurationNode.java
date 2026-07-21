/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.Deque;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.serialize.TypeSerializer;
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
/*     */ abstract class AbstractConfigurationNode<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>>
/*     */   implements ScopedConfigurationNode<N>
/*     */ {
/*     */   private final ConfigurationOptions options;
/*     */   volatile boolean attached;
/*     */   volatile Object key;
/*     */   private A parent;
/*     */   volatile ConfigValue<N, A> value;
/*     */   final Map<RepresentationHint<?>, Object> hints;
/*     */   
/*     */   protected AbstractConfigurationNode(Object key, A parent, ConfigurationOptions options) {
/*  80 */     Objects.requireNonNull(options, "options");
/*  81 */     if (((key == null) ? true : false) != ((parent == null) ? true : false)) {
/*  82 */       throw new IllegalArgumentException("A node's key and parent must share the same nullability status");
/*     */     }
/*     */     
/*  85 */     this.key = key;
/*  86 */     this.options = options;
/*  87 */     this.parent = parent;
/*  88 */     this.value = NullConfigValue.instance();
/*  89 */     this.hints = new ConcurrentHashMap<>();
/*     */ 
/*     */     
/*  92 */     if (parent == null) {
/*  93 */       this.attached = true;
/*     */     }
/*     */   }
/*     */   
/*     */   protected AbstractConfigurationNode(A parent, A copyOf) {
/*  98 */     this.options = copyOf.options();
/*  99 */     this.attached = true;
/* 100 */     this.key = ((AbstractConfigurationNode)copyOf).key;
/* 101 */     this.parent = parent;
/* 102 */     this.value = ((AbstractConfigurationNode)copyOf).value.copy(implSelf());
/* 103 */     this.hints = new ConcurrentHashMap<>(((AbstractConfigurationNode)copyOf).hints);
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
/*     */   static <V> V storeDefault(ConfigurationNode node, Type type, V defValue) throws SerializationException {
/* 116 */     Objects.requireNonNull(defValue, "defValue");
/* 117 */     if (node.options().shouldCopyDefaults()) {
/* 118 */       node.set(type, defValue);
/*     */     }
/* 120 */     return defValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public final Object get(Type type) throws SerializationException {
/* 125 */     Objects.requireNonNull(type, "type");
/* 126 */     if (GenericTypeReflector.isMissingTypeParameters(type)) {
/* 127 */       throw new SerializationException(this, type, "Raw types are not supported");
/*     */     }
/*     */     
/* 130 */     TypeSerializer<?> serial = options().serializers().get(type);
/* 131 */     if (this.value instanceof NullConfigValue) {
/* 132 */       if (serial != null && options().implicitInitialization()) {
/* 133 */         Object emptyValue = serial.emptyValue(type, this.options);
/* 134 */         if (emptyValue != null) {
/* 135 */           return storeDefault(this, type, emptyValue);
/*     */         }
/*     */       } 
/* 138 */       return null;
/*     */     } 
/*     */     
/* 141 */     if (serial == null) {
/* 142 */       Object value = raw();
/* 143 */       Class<?> erasure = GenericTypeReflector.erase(type);
/* 144 */       if (erasure.isInstance(value)) {
/* 145 */         return value;
/*     */       }
/* 147 */       return null;
/*     */     } 
/*     */     
/*     */     try {
/* 151 */       return serial.deserialize(type, (ConfigurationNode)self());
/* 152 */     } catch (SerializationException ex) {
/* 153 */       ex.initPath(this::path);
/* 154 */       ex.initType(type);
/* 155 */       throw ex;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final N set(Object newValue) throws SerializationException {
/* 162 */     if (newValue instanceof ConfigurationNode) {
/* 163 */       from((ConfigurationNode)newValue);
/* 164 */       return self();
/*     */     } 
/*     */ 
/*     */     
/* 168 */     if (newValue == null) {
/* 169 */       Object key = this.key;
/* 170 */       if (this.parent == null || key == null) {
/* 171 */         clear();
/*     */       } else {
/* 173 */         this.parent.removeChild(key);
/*     */       } 
/* 175 */       return self();
/* 176 */     }  if (newValue instanceof java.util.Collection || newValue instanceof Map) {
/* 177 */       insertNewValue(newValue, false);
/* 178 */       return self();
/*     */     } 
/* 180 */     return set(newValue.getClass(), newValue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public N from(ConfigurationNode that) {
/* 186 */     if (that == this) {
/* 187 */       return self();
/*     */     }
/*     */     
/* 190 */     this.hints.clear();
/* 191 */     this.hints.putAll(that.ownHints());
/* 192 */     if (that.isList()) {
/*     */       
/* 194 */       attachIfNecessary();
/* 195 */       ListConfigValue<N, A> newList = new ListConfigValue<>(implSelf());
/* 196 */       synchronized (that) {
/* 197 */         List<? extends ConfigurationNode> children = that.childrenList();
/* 198 */         for (int i = 0; i < children.size(); i++) {
/* 199 */           A node = createNode(Integer.valueOf(i));
/* 200 */           ((AbstractConfigurationNode)node).attached = true;
/* 201 */           node.from(children.get(i));
/* 202 */           newList.putChild(Integer.valueOf(i), node);
/*     */         } 
/*     */       } 
/* 205 */       this.value = newList;
/* 206 */     } else if (that.isMap()) {
/*     */       
/* 208 */       attachIfNecessary();
/* 209 */       MapConfigValue<N, A> newMap = new MapConfigValue<>(implSelf());
/* 210 */       synchronized (that) {
/* 211 */         for (Map.Entry<Object, ? extends ConfigurationNode> entry : that.childrenMap().entrySet()) {
/* 212 */           A node = createNode(entry.getKey());
/* 213 */           ((AbstractConfigurationNode)node).attached = true;
/* 214 */           node.from(entry.getValue());
/* 215 */           newMap.putChild(entry.getKey(), node);
/*     */         } 
/*     */       } 
/* 218 */       this.value = newMap;
/*     */     } else {
/*     */       
/* 221 */       raw(that.raw());
/*     */     } 
/*     */     
/* 224 */     return self();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void insertNewValue(Object newValue, boolean onlyIfNull) {
/* 235 */     if (newValue instanceof ConfigurationNode) {
/* 236 */       throw new IllegalArgumentException("Cannot set a node as the raw value of another node");
/*     */     }
/*     */     
/* 239 */     attachIfNecessary();
/*     */     
/* 241 */     synchronized (this) {
/*     */ 
/*     */       
/* 244 */       ConfigValue<N, A> value = this.value, oldValue = value;
/*     */       
/* 246 */       if (onlyIfNull && !(oldValue instanceof NullConfigValue)) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 251 */       if (newValue instanceof java.util.Collection) {
/* 252 */         if (!(value instanceof ListConfigValue)) {
/* 253 */           value = new ListConfigValue<>(implSelf());
/*     */         }
/* 255 */       } else if (newValue instanceof Map) {
/* 256 */         if (!(value instanceof MapConfigValue)) {
/* 257 */           value = new MapConfigValue<>(implSelf());
/*     */         }
/* 259 */       } else if (!(value instanceof ScalarConfigValue)) {
/* 260 */         value = new ScalarConfigValue<>(implSelf());
/*     */       } 
/*     */ 
/*     */       
/* 264 */       value.set(newValue);
/* 265 */       this.value = value;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public N mergeFrom(ConfigurationNode other) {
/* 272 */     if ((virtual() || empty()) && !other.virtual()) {
/* 273 */       return from(other);
/*     */     }
/*     */     
/* 276 */     this.hints.putAll(other.ownHints());
/* 277 */     if (other.isMap()) {
/*     */ 
/*     */       
/* 280 */       synchronized (this) {
/* 281 */         ConfigValue<N, A> newValue = this.value, oldValue = newValue;
/*     */ 
/*     */         
/* 284 */         if (!(oldValue instanceof MapConfigValue)) {
/* 285 */           if (oldValue instanceof NullConfigValue) {
/* 286 */             newValue = new MapConfigValue<>(implSelf());
/*     */           } else {
/* 288 */             return self();
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/* 293 */         for (Map.Entry<Object, ? extends ConfigurationNode> ent : other.childrenMap().entrySet()) {
/* 294 */           A currentChild = newValue.child(ent.getKey());
/*     */           
/* 296 */           if (currentChild != null && currentChild.raw() != null && ((ConfigurationNode)ent.getValue()).raw() == null) {
/*     */             continue;
/*     */           }
/*     */ 
/*     */           
/* 301 */           A newChild = createNode(ent.getKey());
/* 302 */           ((AbstractConfigurationNode)newChild).attached = true;
/* 303 */           newChild.from(ent.getValue());
/*     */           
/* 305 */           A existing = newValue.putChildIfAbsent(ent.getKey(), newChild);
/*     */           
/* 307 */           if (existing != null) {
/* 308 */             existing.mergeFrom((ConfigurationNode)newChild);
/*     */           }
/*     */         } 
/* 311 */         this.value = newValue;
/*     */       } 
/* 313 */     } else if (other.isList()) {
/* 314 */       if (virtual()) {
/* 315 */         from(other);
/*     */       }
/* 317 */     } else if (other.rawScalar() != null) {
/*     */       
/* 319 */       insertNewValue(other.rawScalar(), true);
/*     */     } 
/* 321 */     return self();
/*     */   }
/*     */ 
/*     */   
/*     */   public final Object raw() {
/* 326 */     return this.value.get();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final N raw(Object newValue) {
/* 332 */     if (newValue == null) {
/* 333 */       Object key = this.key;
/* 334 */       if (this.parent == null || key == null) {
/* 335 */         clear();
/*     */       } else {
/* 337 */         this.parent.removeChild(key);
/*     */       } 
/*     */     } else {
/* 340 */       insertNewValue(newValue, false);
/*     */     } 
/*     */     
/* 343 */     return self();
/*     */   }
/*     */ 
/*     */   
/*     */   public final Object rawScalar() {
/* 348 */     ConfigValue<N, A> value = this.value;
/* 349 */     if (value instanceof ScalarConfigValue) {
/* 350 */       return value.get();
/*     */     }
/* 352 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final N node(Object... path) {
/* 358 */     A pointer = implSelf();
/* 359 */     for (Object el : path) {
/* 360 */       pointer = (A)pointer.child(Objects.requireNonNull(el, () -> "element in path " + Arrays.toString(path)), false);
/*     */     }
/* 362 */     return (N)pointer.self();
/*     */   }
/*     */ 
/*     */   
/*     */   public final N node(Iterable<?> path) {
/* 367 */     A pointer = implSelf();
/* 368 */     for (Object el : path) {
/* 369 */       pointer = (A)pointer.child(Objects.requireNonNull(el, () -> "element in path " + path), false);
/*     */     }
/* 371 */     return (N)pointer.self();
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasChild(Object... path) {
/* 376 */     A pointer = implSelf();
/* 377 */     for (Object el : path) {
/* 378 */       A child = ((AbstractConfigurationNode)pointer).value.child(Objects.requireNonNull(el, () -> "element in path " + Arrays.toString(path)));
/* 379 */       if (child == null) {
/* 380 */         return false;
/*     */       }
/* 382 */       pointer = child;
/*     */     } 
/* 384 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasChild(Iterable<?> path) {
/* 389 */     A pointer = implSelf();
/* 390 */     for (Object el : path) {
/* 391 */       A child = ((AbstractConfigurationNode)pointer).value.child(Objects.requireNonNull(el, () -> "element in path " + path));
/* 392 */       if (child == null) {
/* 393 */         return false;
/*     */       }
/* 395 */       pointer = child;
/*     */     } 
/* 397 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean virtual() {
/* 402 */     return !this.attached;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isNull() {
/* 407 */     return this.value instanceof NullConfigValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isList() {
/* 412 */     return this.value instanceof ListConfigValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isMap() {
/* 417 */     return this.value instanceof MapConfigValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public final List<N> childrenList() {
/* 422 */     ConfigValue<N, A> value = this.value;
/* 423 */     return (value instanceof ListConfigValue) ? ((ListConfigValue)value).unwrapped() : Collections.<N>emptyList();
/*     */   }
/*     */ 
/*     */   
/*     */   public final Map<Object, N> childrenMap() {
/* 428 */     ConfigValue<N, A> value = this.value;
/* 429 */     return (value instanceof MapConfigValue) ? ((MapConfigValue)value).unwrapped() : Collections.<Object, N>emptyMap();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean empty() {
/* 434 */     return this.value.isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final A child(Object key, boolean attach) {
/* 445 */     A child = this.value.child(key);
/*     */ 
/*     */     
/* 448 */     if (child == null) {
/* 449 */       if (attach) {
/*     */         
/* 451 */         attachIfNecessary();
/*     */         
/* 453 */         A existingChild = this.value.putChildIfAbsent(key, child = createNode(key));
/* 454 */         if (existingChild != null) {
/* 455 */           child = existingChild;
/*     */         } else {
/* 457 */           attachChild(child);
/*     */         } 
/*     */       } else {
/*     */         
/* 461 */         child = createNode(key);
/*     */       } 
/*     */     }
/*     */     
/* 465 */     return child;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean removeChild(Object key) {
/* 470 */     return (detachIfNonNull((AbstractConfigurationNode)this.value.putChild(key, null)) != null);
/*     */   }
/*     */ 
/*     */   
/*     */   private static <N extends ScopedConfigurationNode<N>, T extends AbstractConfigurationNode<N, T>> T detachIfNonNull(T node) {
/* 475 */     if (node != null) {
/* 476 */       ((AbstractConfigurationNode)node).attached = false;
/* 477 */       node.clear();
/*     */     } 
/* 479 */     return node;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final N appendListNode() {
/* 486 */     return (N)child(ListConfigValue.UNALLOCATED_IDX, false).self();
/*     */   }
/*     */ 
/*     */   
/*     */   public final Object key() {
/* 491 */     return this.key;
/*     */   }
/*     */ 
/*     */   
/*     */   public final NodePath path() {
/* 496 */     N pointer = self();
/* 497 */     if (pointer.parent() == null) {
/* 498 */       return NodePath.path();
/*     */     }
/*     */     
/* 501 */     Deque<Object> pathElements = new ArrayDeque();
/*     */     while (true) {
/* 503 */       pathElements.addFirst(pointer.key());
/* 504 */       ScopedConfigurationNode scopedConfigurationNode = Objects.<ScopedConfigurationNode>requireNonNull(pointer.parent());
/* 505 */       if (scopedConfigurationNode.parent() == null)
/* 506 */         return NodePath.of(pathElements); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final N parent() {
/* 511 */     A parent = this.parent;
/* 512 */     return (parent == null) ? null : (N)parent.self();
/*     */   }
/*     */ 
/*     */   
/*     */   public final ConfigurationOptions options() {
/* 517 */     return this.options;
/*     */   }
/*     */ 
/*     */   
/*     */   public final N copy() {
/* 522 */     return (N)copy((A)null).self();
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
/*     */   final A parentEnsureAttached() {
/* 534 */     A parent = this.parent;
/* 535 */     if (parent != null && parent.virtual()) {
/* 536 */       parent = (A)parent.parentEnsureAttached().attachChildIfAbsent(parent);
/*     */     }
/* 538 */     return this.parent = parent;
/*     */   }
/*     */   
/*     */   protected final void attachIfNecessary() {
/* 542 */     if (!this.attached) {
/* 543 */       A parent = parentEnsureAttached();
/* 544 */       if (parent != null) {
/* 545 */         parent.attachChild(implSelf());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final A attachChildIfAbsent(A child) {
/* 551 */     return attachChild(child, true);
/*     */   }
/*     */   
/*     */   final void attachChild(A child) {
/* 555 */     attachChild(child, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private A attachChild(A child, boolean onlyIfAbsent) {
/*     */     ConfigValue<N, A> oldValue, newValue;
/* 566 */     if (virtual()) {
/* 567 */       throw new IllegalStateException("This parent is not currently attached. This is an internal state violation.");
/*     */     }
/*     */ 
/*     */     
/* 571 */     if (!Objects.equals(child.parentEnsureAttached(), this)) {
/* 572 */       throw new IllegalStateException("Child " + child + " path is not a direct parent of me (" + path() + "), cannot attach");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 578 */     synchronized (this) {
/* 579 */       newValue = oldValue = this.value;
/*     */       
/* 581 */       if (oldValue instanceof MapConfigValue) {
/* 582 */         if (((AbstractConfigurationNode)child).key == ListConfigValue.UNALLOCATED_IDX) {
/* 583 */           newValue = new ListConfigValue<>(implSelf());
/*     */         
/*     */         }
/*     */       }
/* 587 */       else if (ListConfigValue.likelyListKey(((AbstractConfigurationNode)child).key)) {
/*     */         
/* 589 */         if (oldValue instanceof NullConfigValue) {
/*     */           
/* 591 */           newValue = new ListConfigValue<>(implSelf());
/* 592 */         } else if (!(oldValue instanceof ListConfigValue)) {
/*     */ 
/*     */           
/* 595 */           newValue = new ListConfigValue<>(implSelf(), oldValue.get());
/*     */         } 
/*     */       } else {
/*     */         
/* 599 */         newValue = new MapConfigValue<>(implSelf());
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 604 */       Object childKey = ((AbstractConfigurationNode)child).key;
/* 605 */       if (childKey == null) {
/* 606 */         throw new IllegalArgumentException("Cannot attach a child with null key");
/*     */       }
/*     */       
/* 609 */       if (onlyIfAbsent) {
/* 610 */         A oldChild = newValue.putChildIfAbsent(childKey, child);
/* 611 */         if (oldChild != null) {
/* 612 */           return oldChild;
/*     */         }
/*     */       } else {
/* 615 */         detachIfNonNull((AbstractConfigurationNode)newValue.putChild(childKey, child));
/*     */       } 
/* 617 */       this.value = newValue;
/*     */     } 
/*     */     
/* 620 */     if (newValue != oldValue) {
/* 621 */       oldValue.clear();
/*     */     }
/* 623 */     ((AbstractConfigurationNode)child).attached = true;
/* 624 */     return child;
/*     */   }
/*     */   
/*     */   protected final void clear() {
/* 628 */     synchronized (this) {
/* 629 */       ConfigValue<N, A> oldValue = this.value;
/* 630 */       this.value = NullConfigValue.instance();
/* 631 */       oldValue.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final <S, T, E extends Exception> T visit(ConfigurationVisitor<S, T, E> visitor, S state) throws E {
/* 637 */     return visitInternal(visitor, state);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final <S, T> T visit(ConfigurationVisitor.Safe<S, T> visitor, S state) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: aload_2
/*     */     //   3: invokespecial visitInternal : (Lorg/spongepowered/configurate/ConfigurationVisitor;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   6: areturn
/*     */     //   7: astore_3
/*     */     //   8: new java/lang/AssertionError
/*     */     //   11: dup
/*     */     //   12: ldc_w 'Exception was thrown on a Safe visitor'
/*     */     //   15: aload_3
/*     */     //   16: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   19: athrow
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #643	-> 0
/*     */     //   #644	-> 7
/*     */     //   #646	-> 8
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   8	12	3	ex	Lorg/spongepowered/configurate/VisitorSafeNoopException;
/*     */     //   0	20	0	this	Lorg/spongepowered/configurate/AbstractConfigurationNode;
/*     */     //   0	20	1	visitor	Lorg/spongepowered/configurate/ConfigurationVisitor$Safe;
/*     */     //   0	20	2	state	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	20	0	this	Lorg/spongepowered/configurate/AbstractConfigurationNode<TN;TA;>;
/*     */     //   0	20	1	visitor	Lorg/spongepowered/configurate/ConfigurationVisitor$Safe<TS;TT;>;
/*     */     //   0	20	2	state	TS;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   0	6	7	org/spongepowered/configurate/VisitorSafeNoopException
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private <S, T, E extends Exception> T visitInternal(ConfigurationVisitor<S, T, E> visitor, S state) throws E {
/* 652 */     visitor.beginVisit((ConfigurationNode)self(), state);
/* 653 */     if (!(this.value instanceof NullConfigValue)) {
/* 654 */       LinkedList<Object> toVisit = new LinkedList();
/* 655 */       toVisit.add(this);
/*     */       
/*     */       Object active;
/* 658 */       while ((active = toVisit.pollFirst()) != null) {
/*     */         
/* 660 */         A current = (A)VisitorNodeEnd.popFromVisitor(active, visitor, state);
/* 661 */         if (current == null) {
/*     */           continue;
/*     */         }
/*     */         
/*     */         try {
/* 666 */           visitor.enterNode((ConfigurationNode)current.self(), state);
/* 667 */           ConfigValue<N, A> value = ((AbstractConfigurationNode)current).value;
/* 668 */           if (value instanceof MapConfigValue) {
/* 669 */             visitor.enterMappingNode((ConfigurationNode)current.self(), state);
/* 670 */             toVisit.addFirst(new VisitorNodeEnd((ConfigurationNode)current, true));
/* 671 */             toVisit.addAll(0, ((MapConfigValue)value).values.values()); continue;
/* 672 */           }  if (value instanceof ListConfigValue) {
/* 673 */             visitor.enterListNode((ConfigurationNode)current.self(), state);
/* 674 */             toVisit.addFirst(new VisitorNodeEnd((ConfigurationNode)current, false));
/* 675 */             toVisit.addAll(0, ((ListConfigValue)value).values); continue;
/* 676 */           }  if (value instanceof ScalarConfigValue) {
/* 677 */             visitor.enterScalarNode((ConfigurationNode)current.self(), state); continue;
/* 678 */           }  if (!(value instanceof NullConfigValue)) {
/* 679 */             throw (E)new IllegalStateException("Unknown value type " + value.getClass() + " at " + current.path());
/*     */           }
/* 681 */         } catch (Exception ex) {
/*     */           
/* 683 */           if (ex instanceof ConfigurateException) {
/* 684 */             Objects.requireNonNull(current); ((ConfigurateException)ex).initPath(current::path);
/*     */           } 
/* 686 */           throw (E)ex;
/*     */         } 
/*     */       } 
/*     */     } 
/* 690 */     return visitor.endVisit(state);
/*     */   }
/*     */ 
/*     */   
/*     */   public final <V> N hint(RepresentationHint<V> hint, V value) {
/* 695 */     if (value == null) {
/* 696 */       this.hints.remove(hint);
/*     */     } else {
/* 698 */       this.hints.put(hint, value);
/*     */     } 
/*     */     
/* 701 */     return self();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final <V> V hint(RepresentationHint<V> hint) {
/* 707 */     Object value = this.hints.get(hint);
/* 708 */     if (value != null) {
/* 709 */       return (V)value;
/*     */     }
/* 711 */     A parent = this.parent;
/* 712 */     if (parent != null && hint.inheritable()) {
/* 713 */       return (V)parent.hint(hint);
/*     */     }
/* 715 */     return hint.defaultValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final <V> V ownHint(RepresentationHint<V> hint) {
/* 722 */     return (V)this.hints.get(hint);
/*     */   }
/*     */ 
/*     */   
/*     */   public final Map<RepresentationHint<?>, ?> ownHints() {
/* 727 */     return UnmodifiableCollections.copyOf(this.hints);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 732 */     if (this == o) {
/* 733 */       return true;
/*     */     }
/*     */     
/* 736 */     if (!(o instanceof AbstractConfigurationNode)) {
/* 737 */       return false;
/*     */     }
/*     */     
/* 740 */     AbstractConfigurationNode<?, ?> that = (AbstractConfigurationNode<?, ?>)o;
/* 741 */     return (Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 746 */     return Objects.hashCode(this.key) ^ Objects.hashCode(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 751 */     return "AbstractConfigurationNode{key=" + this.key + ", value=" + this.value + '}';
/*     */   }
/*     */   
/*     */   protected abstract A copy(A paramA);
/*     */   
/*     */   protected abstract A createNode(Object paramObject);
/*     */   
/*     */   protected abstract A implSelf();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\AbstractConfigurationNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */