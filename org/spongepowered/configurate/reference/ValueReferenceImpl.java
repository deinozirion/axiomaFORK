/*     */ package org.spongepowered.configurate.reference;
/*     */ 
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.Function;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.NodePath;
/*     */ import org.spongepowered.configurate.ScopedConfigurationNode;
/*     */ import org.spongepowered.configurate.reactive.Disposable;
/*     */ import org.spongepowered.configurate.reactive.Publisher;
/*     */ import org.spongepowered.configurate.reactive.Subscriber;
/*     */ import org.spongepowered.configurate.reactive.TransactionFailedException;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.serialize.TypeSerializer;
/*     */ import org.spongepowered.configurate.util.CheckedFunction;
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
/*     */ class ValueReferenceImpl<T, N extends ScopedConfigurationNode<N>>
/*     */   implements ValueReference<T, N>, Publisher<T>
/*     */ {
/*     */   private final ManualConfigurationReference<N> root;
/*     */   private final NodePath path;
/*     */   private final TypeToken<T> type;
/*     */   private final TypeSerializer<T> serializer;
/*     */   private final Publisher.Cached<T> deserialized;
/*     */   
/*     */   ValueReferenceImpl(ManualConfigurationReference<N> root, NodePath path, TypeToken<T> type, T def) throws SerializationException {
/*  47 */     this.root = root;
/*  48 */     this.path = path;
/*  49 */     this.type = type;
/*  50 */     TypeSerializer<T> serializer = root.node().options().serializers().get(type);
/*  51 */     if (serializer == null) {
/*  52 */       throw new SerializationException(this.path, type.getType(), "Unsupported type" + type);
/*     */     }
/*  54 */     this.serializer = serializer;
/*     */     
/*  56 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  63 */       .deserialized = root.updateListener.map(n -> { try { return (CheckedFunction)deserializedValueFrom((N)n, (T)def); } catch (SerializationException e) { root.errorListener.submit(UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.VALUE, e)); throw new TransactionFailedException(e); }  }).cache(deserializedValueFrom(root.node(), def));
/*     */   }
/*     */ 
/*     */   
/*     */   ValueReferenceImpl(ManualConfigurationReference<N> root, NodePath path, Class<T> type, T def) throws SerializationException {
/*  68 */     this(root, path, TypeToken.get(type), def);
/*     */   }
/*     */   
/*     */   private T deserializedValueFrom(N parent, T defaultVal) throws SerializationException {
/*  72 */     ScopedConfigurationNode scopedConfigurationNode = parent.node((Iterable)this.path);
/*  73 */     if (!scopedConfigurationNode.virtual()) {
/*  74 */       return (T)this.serializer.deserialize(this.type.getType(), (ConfigurationNode)scopedConfigurationNode);
/*     */     }
/*  76 */     T defaultOrEmpty = (defaultVal == null) ? (T)this.serializer.emptyValue(this.type.getType(), scopedConfigurationNode.options()) : defaultVal;
/*  77 */     if (scopedConfigurationNode.options().shouldCopyDefaults()) {
/*  78 */       this.serializer.serialize(this.type.getType(), defaultOrEmpty, (ConfigurationNode)scopedConfigurationNode);
/*     */     }
/*  80 */     return defaultOrEmpty;
/*     */   }
/*     */ 
/*     */   
/*     */   public T get() {
/*  85 */     return (T)this.deserialized.get();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean set(T value) {
/*     */     try {
/*  91 */       this.serializer.serialize(this.type.getType(), value, (ConfigurationNode)node());
/*  92 */       this.deserialized.submit(value);
/*  93 */       return true;
/*  94 */     } catch (SerializationException e) {
/*  95 */       this.root.errorListener.submit(UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.SAVING, e));
/*  96 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setAndSave(T value) {
/*     */     try {
/* 103 */       if (set(value)) {
/* 104 */         this.root.save();
/* 105 */         return true;
/*     */       } 
/* 107 */     } catch (ConfigurateException e) {
/* 108 */       this.root.errorListener.submit(UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.SAVING, e));
/*     */     } 
/* 110 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Publisher<Boolean> setAndSaveAsync(T value) {
/* 115 */     return Publisher.execute(() -> { this.serializer.serialize(this.type.getType(), value, (ConfigurationNode)node()); this.deserialized.submit(value); this.root.save(); return Boolean.valueOf(true); }this.root
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 120 */         .updates().executor());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean update(Function<T, ? extends T> action) {
/*     */     try {
/* 126 */       return set(action.apply(get()));
/* 127 */     } catch (Exception t) {
/* 128 */       this.root.errorListener.submit(UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.VALUE, t));
/* 129 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Publisher<Boolean> updateAsync(Function<T, ? extends T> action) {
/* 135 */     return Publisher.execute(() -> { T orig = get(); T updated = action.apply(orig); this.serializer.serialize(this.type.getType(), updated, (ConfigurationNode)node()); this.deserialized.submit(updated); this.root.save(); return Boolean.valueOf(true); }this.root
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 142 */         .updates().executor());
/*     */   }
/*     */ 
/*     */   
/*     */   public N node() {
/* 147 */     return (N)this.root.node().node((Iterable)this.path);
/*     */   }
/*     */ 
/*     */   
/*     */   public Disposable subscribe(Subscriber<? super T> subscriber) {
/* 152 */     return this.deserialized.subscribe(subscriber);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasSubscribers() {
/* 157 */     return this.deserialized.hasSubscribers();
/*     */   }
/*     */ 
/*     */   
/*     */   public Executor executor() {
/* 162 */     return this.deserialized.executor();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reference\ValueReferenceImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */