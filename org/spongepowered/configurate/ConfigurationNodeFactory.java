/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.util.Map;
/*     */ import java.util.stream.Collector;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.util.CheckedConsumer;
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
/*     */ @FunctionalInterface
/*     */ public interface ConfigurationNodeFactory<N extends ConfigurationNode>
/*     */ {
/*     */   default ConfigurationOptions defaultOptions() {
/*  45 */     return ConfigurationOptions.defaults();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default N createNode() {
/*  67 */     return createNode(defaultOptions());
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
/*     */   default <E extends Exception> N createNode(CheckedConsumer<N, E> action) throws E {
/*  81 */     N node = createNode();
/*  82 */     action.accept(node);
/*  83 */     return node;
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
/*     */ 
/*     */   
/*     */   default <E extends Exception> N createNode(ConfigurationOptions options, CheckedConsumer<N, E> action) throws E {
/* 101 */     N node = createNode(options);
/* 102 */     action.accept(node);
/* 103 */     return node;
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
/*     */   default <V> Collector<Map.Entry<?, V>, N, N> toMapCollector(TypeToken<V> valueType) {
/* 118 */     return Collector.of(this::createNode, (node, entry) -> {
/*     */           try {
/*     */             node.node(new Object[] { entry.getKey() }, ).set(valueType, entry.getValue());
/* 121 */           } catch (SerializationException e) {
/*     */             throw new IllegalArgumentException(e);
/*     */           } 
/*     */         }(a, b) -> {
/*     */           a.mergeFrom(b);
/*     */           return a;
/*     */         }new Collector.Characteristics[0]);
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
/*     */   default <V> Collector<Map.Entry<?, V>, N, N> toMapCollector(Class<V> valueType) {
/* 142 */     return Collector.of(this::createNode, (node, entry) -> {
/*     */           try {
/*     */             node.node(new Object[] { entry.getKey() }, ).set(valueType, entry.getValue());
/* 145 */           } catch (SerializationException e) {
/*     */             throw new IllegalArgumentException(e);
/*     */           } 
/*     */         }(a, b) -> {
/*     */           a.mergeFrom(b);
/*     */           return a;
/*     */         }new Collector.Characteristics[0]);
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
/*     */   default <V> Collector<V, N, N> toListCollector(TypeToken<V> valueType) {
/* 166 */     return Collector.of(this::createNode, (node, value) -> {
/*     */           try {
/*     */             node.appendListNode().set(valueType, value);
/* 169 */           } catch (SerializationException e) {
/*     */             throw new IllegalArgumentException(e);
/*     */           } 
/*     */         }(a, b) -> {
/*     */           a.mergeFrom(b);
/*     */           return a;
/*     */         }new Collector.Characteristics[0]);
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
/*     */   default <V> Collector<V, N, N> toListCollector(Class<V> valueType) {
/* 190 */     return Collector.of(this::createNode, (node, value) -> {
/*     */           try {
/*     */             node.appendListNode().set(valueType, value);
/* 193 */           } catch (SerializationException e) {
/*     */             throw new IllegalArgumentException(e);
/*     */           } 
/*     */         }(a, b) -> {
/*     */           a.mergeFrom(b);
/*     */           return a;
/*     */         }new Collector.Characteristics[0]);
/*     */   }
/*     */   
/*     */   N createNode(ConfigurationOptions paramConfigurationOptions);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ConfigurationNodeFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */