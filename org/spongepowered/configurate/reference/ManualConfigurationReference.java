/*     */ package org.spongepowered.configurate.reference;
/*     */ 
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.Function;
/*     */ import org.spongepowered.configurate.ConfigurateException;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.NodePath;
/*     */ import org.spongepowered.configurate.ScopedConfigurationNode;
/*     */ import org.spongepowered.configurate.loader.ConfigurationLoader;
/*     */ import org.spongepowered.configurate.reactive.Processor;
/*     */ import org.spongepowered.configurate.reactive.Publisher;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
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
/*     */ class ManualConfigurationReference<N extends ScopedConfigurationNode<N>>
/*     */   implements ConfigurationReference<N>
/*     */ {
/*     */   protected volatile N node;
/*     */   private final ConfigurationLoader<? extends N> loader;
/*     */   protected final Processor.TransactionalIso<N> updateListener;
/*     */   protected final Processor.Iso<Map.Entry<ConfigurationReference.ErrorPhase, Throwable>> errorListener;
/*     */   
/*     */   ManualConfigurationReference(ConfigurationLoader<? extends N> loader, Executor taskExecutor) {
/*  48 */     this.loader = loader;
/*  49 */     this.updateListener = Processor.createTransactional(taskExecutor);
/*  50 */     this.errorListener = Processor.create(taskExecutor);
/*  51 */     this.errorListener.fallbackHandler(it -> {
/*     */           System.err.println("Unhandled error while performing a " + it.getKey() + " for a configuration reference: " + it.getValue());
/*     */           ((Throwable)it.getValue()).printStackTrace();
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void load() throws ConfigurateException {
/*  60 */     synchronized (this.loader) {
/*  61 */       this.updateListener.submit(this.node = (N)this.loader.load());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void save() throws ConfigurateException {
/*  67 */     save((ConfigurationNode)this.node);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ConfigurationNode newNode) throws ConfigurateException {
/*  73 */     Objects.requireNonNull(newNode, "newNode");
/*  74 */     synchronized (this.loader) {
/*  75 */       N n = this.node;
/*  76 */       if (n.getClass().equals(newNode.getClass())) {
/*     */         
/*  78 */         this.node = (N)newNode;
/*  79 */         this.loader.save((ConfigurationNode)this.node);
/*  80 */         if (newNode != n) {
/*  81 */           this.updateListener.submit(this.node);
/*     */         }
/*     */       } else {
/*  84 */         this.loader.save((ConfigurationNode)this.node.from(newNode));
/*  85 */         this.updateListener.submit(this.node);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final Publisher<N> saveAsync() {
/*  92 */     return Publisher.execute(() -> { save(); return (ScopedConfigurationNode)node(); }this.updateListener
/*     */ 
/*     */         
/*  95 */         .executor());
/*     */   }
/*     */ 
/*     */   
/*     */   public final Publisher<N> updateAsync(Function<N, ? extends N> updater) {
/* 100 */     return Publisher.execute(() -> { ScopedConfigurationNode scopedConfigurationNode = updater.apply(node()); save((ConfigurationNode)scopedConfigurationNode); return scopedConfigurationNode; }this.updateListener
/*     */ 
/*     */ 
/*     */         
/* 104 */         .executor());
/*     */   }
/*     */ 
/*     */   
/*     */   public final N node() {
/* 109 */     return this.node;
/*     */   }
/*     */ 
/*     */   
/*     */   public final ConfigurationLoader<? extends N> loader() {
/* 114 */     return this.loader;
/*     */   }
/*     */ 
/*     */   
/*     */   public final N get(Object... path) {
/* 119 */     return (N)node().node(path);
/*     */   }
/*     */ 
/*     */   
/*     */   public final N get(Iterable<?> path) {
/* 124 */     return (N)node().node(path);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final <T> ValueReference<T, N> referenceTo(TypeToken<T> type, NodePath path, T def) throws SerializationException {
/* 130 */     return new ValueReferenceImpl<>(this, path, type, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public final <T> ValueReference<T, N> referenceTo(Class<T> type, NodePath path, T def) throws SerializationException {
/* 135 */     return new ValueReferenceImpl<>(this, path, type, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public final Publisher<N> updates() {
/* 140 */     return (Publisher<N>)this.updateListener;
/*     */   }
/*     */ 
/*     */   
/*     */   public final Publisher<Map.Entry<ConfigurationReference.ErrorPhase, Throwable>> errors() {
/* 145 */     return (Publisher<Map.Entry<ConfigurationReference.ErrorPhase, Throwable>>)this.errorListener;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 150 */     this.updateListener.onClose();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\reference\ManualConfigurationReference.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */