/*     */ package org.spongepowered.configurate.serialize;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ScalarSerializer<T>
/*     */   implements TypeSerializer<T>
/*     */ {
/*     */   private final TypeToken<T> type;
/*     */   
/*     */   protected ScalarSerializer(TypeToken<T> type) {
/*  55 */     Type boxed = GenericTypeReflector.box(type.getType());
/*  56 */     this.type = (boxed == type.getType()) ? type : TypeToken.get(boxed);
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
/*     */   protected ScalarSerializer(Class<T> type) {
/*  68 */     if ((type.getTypeParameters()).length > 0) {
/*  69 */       throw new IllegalArgumentException("Provided type " + type + " has type parameters but was not provided as a TypeToken!");
/*     */     }
/*  71 */     this.type = TypeToken.get(type);
/*     */   }
/*     */ 
/*     */   
/*     */   ScalarSerializer(Type type) {
/*  76 */     this.type = TypeToken.get(type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final TypeToken<T> type() {
/*  87 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public final T deserialize(Type type, ConfigurationNode node) throws SerializationException {
/*  92 */     ConfigurationNode deserializeFrom = node;
/*  93 */     if (node.isList()) {
/*  94 */       List<? extends ConfigurationNode> children = node.childrenList();
/*  95 */       if (children.size() == 1) {
/*  96 */         deserializeFrom = children.get(0);
/*     */       }
/*     */     } 
/*     */     
/* 100 */     if (deserializeFrom.isList() || deserializeFrom.isMap()) {
/* 101 */       throw new SerializationException(type, "Value must be provided as a scalar!");
/*     */     }
/*     */     
/* 104 */     Object value = deserializeFrom.rawScalar();
/* 105 */     if (value == null) {
/* 106 */       throw new SerializationException(type, "No scalar value present");
/*     */     }
/*     */     
/* 109 */     type = GenericTypeReflector.box(type);
/* 110 */     T possible = cast(value);
/* 111 */     if (possible != null) {
/* 112 */       return possible;
/*     */     }
/*     */     
/* 115 */     return deserialize(type, value);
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
/*     */   public final T deserialize(Object value) throws SerializationException {
/* 130 */     T possible = cast(value);
/* 131 */     if (possible != null) {
/* 132 */       return possible;
/*     */     }
/*     */     
/* 135 */     return deserialize(type().getType(), value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract T deserialize(Type paramType, Object paramObject) throws SerializationException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void serialize(Type type, T obj, ConfigurationNode node) {
/* 153 */     if (obj == null) {
/* 154 */       node.raw(null);
/*     */       
/*     */       return;
/*     */     } 
/* 158 */     if (node.options().acceptsType(obj.getClass())) {
/* 159 */       node.raw(obj);
/*     */       
/*     */       return;
/*     */     } 
/* 163 */     Objects.requireNonNull(node.options()); node.raw(serialize(obj, node.options()::acceptsType));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract Object serialize(T paramT, Predicate<Class<?>> paramPredicate);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private T cast(Object value) {
/* 180 */     Class<?> rawType = GenericTypeReflector.erase(type().getType());
/* 181 */     if (rawType.isInstance(value)) {
/* 182 */       return (T)value;
/*     */     }
/* 184 */     return null;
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
/*     */   public final T tryDeserialize(Object obj) {
/* 197 */     if (obj == null) {
/* 198 */       return null;
/*     */     }
/*     */     
/*     */     try {
/* 202 */       return deserialize(obj);
/* 203 */     } catch (SerializationException ex) {
/* 204 */       return null;
/*     */     } 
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
/*     */   public final String serializeToString(T item) {
/* 217 */     if (item instanceof CharSequence) {
/* 218 */       return item.toString();
/*     */     }
/*     */     
/* 221 */     return (String)serialize(item, clazz -> clazz.isAssignableFrom(String.class));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\ScalarSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */