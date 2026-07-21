/*     */ package org.spongepowered.configurate;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.stream.Collector;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.serialize.TypeSerializer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface ScopedConfigurationNode<N extends ScopedConfigurationNode<N>>
/*     */   extends ConfigurationNode
/*     */ {
/*     */   default N set(Type type, Object value) throws SerializationException {
/* 105 */     if (value == null) {
/* 106 */       return set((Object)null);
/*     */     }
/* 108 */     Class<?> erasedType = GenericTypeReflector.erase(type);
/* 109 */     if (!erasedType.isInstance(value)) {
/* 110 */       throw new SerializationException(this, type, "Got a value of unexpected type " + value
/* 111 */           .getClass().getName() + ", when the value should be an instance of " + erasedType.getSimpleName());
/*     */     }
/*     */     
/* 114 */     TypeSerializer<?> serial = options().serializers().get(type);
/* 115 */     if (serial != null) {
/* 116 */       serial.serialize(type, value, (ConfigurationNode)self());
/* 117 */     } else if (options().acceptsType(value.getClass())) {
/* 118 */       raw(value);
/*     */     } else {
/* 120 */       throw new SerializationException(this, type, "No serializer available for type " + type);
/*     */     } 
/* 122 */     return self();
/*     */   }
/*     */ 
/*     */   
/*     */   default <V> N set(Class<V> type, V value) throws SerializationException {
/* 127 */     return set(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   default <V> N set(TypeToken<V> type, V value) throws SerializationException {
/* 132 */     return set(type.getType(), value);
/*     */   }
/*     */ 
/*     */   
/*     */   default <V> N setList(Class<V> elementType, List<V> items) throws SerializationException {
/* 137 */     super.setList(elementType, items);
/* 138 */     return self();
/*     */   }
/*     */ 
/*     */   
/*     */   default <V> N setList(TypeToken<V> elementType, List<V> items) throws SerializationException {
/* 143 */     super.setList(elementType, items);
/* 144 */     return self();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <V> Collector<Map.Entry<?, V>, N, N> toMapCollector(TypeToken<V> valueType) {
/* 171 */     return (Collector)super.toMapCollector(valueType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <V> Collector<Map.Entry<?, V>, N, N> toMapCollector(Class<V> valueType) {
/* 180 */     return (Collector)super.toMapCollector(valueType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <V> Collector<V, N, N> toListCollector(TypeToken<V> valueType) {
/* 189 */     return (Collector)super.toListCollector(valueType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <V> Collector<V, N, N> toListCollector(Class<V> valueType) {
/* 198 */     return (Collector)super.toListCollector(valueType);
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
/*     */   default <E extends Exception> N act(CheckedConsumer<? super N, E> action) throws E {
/* 212 */     action.accept(self());
/* 213 */     return self();
/*     */   }
/*     */   
/*     */   N self();
/*     */   
/*     */   N appendListNode();
/*     */   
/*     */   N copy();
/*     */   
/*     */   N node(Object... paramVarArgs);
/*     */   
/*     */   N node(Iterable<?> paramIterable);
/*     */   
/*     */   N parent();
/*     */   
/*     */   N from(ConfigurationNode paramConfigurationNode);
/*     */   
/*     */   N mergeFrom(ConfigurationNode paramConfigurationNode);
/*     */   
/*     */   N set(Object paramObject) throws SerializationException;
/*     */   
/*     */   N raw(Object paramObject);
/*     */   
/*     */   List<N> childrenList();
/*     */   
/*     */   Map<Object, N> childrenMap();
/*     */   
/*     */   <V> N hint(RepresentationHint<V> paramRepresentationHint, V paramV);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\ScopedConfigurationNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */