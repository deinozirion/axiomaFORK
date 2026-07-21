/*     */ package org.spongepowered.configurate.serialize;
/*     */ 
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.lang.reflect.ParameterizedType;
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.Collections;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import org.spongepowered.configurate.BasicConfigurationNode;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.ConfigurationOptions;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class MapSerializer
/*     */   implements TypeSerializer<Map<?, ?>>
/*     */ {
/*  37 */   static final TypeToken<Map<?, ?>> TYPE = new TypeToken<Map<?, ?>>()
/*     */     {
/*     */     
/*     */     };
/*     */ 
/*     */   
/*     */   public Map<?, ?> deserialize(Type type, ConfigurationNode node) throws SerializationException {
/*  44 */     Map<Object, Object> ret = new LinkedHashMap<>();
/*  45 */     if (node.isMap()) {
/*  46 */       if (!(type instanceof ParameterizedType)) {
/*  47 */         throw new SerializationException(type, "Raw types are not supported for collections");
/*     */       }
/*  49 */       ParameterizedType param = (ParameterizedType)type;
/*  50 */       if ((param.getActualTypeArguments()).length != 2) {
/*  51 */         throw new SerializationException(type, "Map expected two type arguments!");
/*     */       }
/*  53 */       Type key = param.getActualTypeArguments()[0];
/*  54 */       Type value = param.getActualTypeArguments()[1];
/*  55 */       TypeSerializer<?> keySerial = node.options().serializers().get(key);
/*  56 */       TypeSerializer<?> valueSerial = node.options().serializers().get(value);
/*     */       
/*  58 */       if (keySerial == null) {
/*  59 */         throw new SerializationException(type, "No type serializer available for key type " + key);
/*     */       }
/*     */       
/*  62 */       if (valueSerial == null) {
/*  63 */         throw new SerializationException(type, "No type serializer available for value type " + value);
/*     */       }
/*     */       
/*  66 */       BasicConfigurationNode keyNode = BasicConfigurationNode.root(node.options());
/*     */       
/*  68 */       for (Map.Entry<Object, ? extends ConfigurationNode> ent : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)node.childrenMap().entrySet()) {
/*  69 */         ret.put(Objects.requireNonNull(keySerial.deserialize(key, (ConfigurationNode)keyNode.set(ent.getKey())), "key"), 
/*  70 */             Objects.requireNonNull(valueSerial.deserialize(value, ent.getValue()), "value"));
/*     */       }
/*     */     } 
/*  73 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void serialize(Type type, Map<?, ?> obj, ConfigurationNode node) throws SerializationException {
/*  79 */     if (!(type instanceof ParameterizedType)) {
/*  80 */       throw new SerializationException(type, "Raw types are not supported for collections");
/*     */     }
/*  82 */     ParameterizedType param = (ParameterizedType)type;
/*  83 */     if ((param.getActualTypeArguments()).length != 2) {
/*  84 */       throw new SerializationException(type, "Map expected two type arguments!");
/*     */     }
/*  86 */     Type key = param.getActualTypeArguments()[0];
/*  87 */     Type value = param.getActualTypeArguments()[1];
/*  88 */     TypeSerializer<?> keySerial = node.options().serializers().get(key);
/*  89 */     TypeSerializer<?> valueSerial = node.options().serializers().get(value);
/*     */     
/*  91 */     if (keySerial == null) {
/*  92 */       throw new SerializationException(type, "No type serializer available for key type " + key);
/*     */     }
/*     */     
/*  95 */     if (valueSerial == null) {
/*  96 */       throw new SerializationException(type, "No type serializer available for value type " + value);
/*     */     }
/*     */     
/*  99 */     if (obj == null || obj.isEmpty()) {
/* 100 */       node.set(Collections.emptyMap());
/*     */     } else {
/*     */       Set<Object> unvisitedKeys;
/* 103 */       if (node.empty()) {
/* 104 */         node.raw(Collections.emptyMap());
/* 105 */         unvisitedKeys = Collections.emptySet();
/*     */       } else {
/* 107 */         unvisitedKeys = new HashSet(node.childrenMap().keySet());
/*     */       } 
/* 109 */       BasicConfigurationNode keyNode = BasicConfigurationNode.root(node.options());
/* 110 */       for (Map.Entry<?, ?> ent : obj.entrySet()) {
/* 111 */         keySerial.serialize(key, ent.getKey(), (ConfigurationNode)keyNode);
/* 112 */         Object keyObj = Objects.requireNonNull(keyNode.raw(), "Key must not be null!");
/* 113 */         ConfigurationNode child = node.node(new Object[] { keyObj });
/*     */         try {
/* 115 */           valueSerial.serialize(value, ent.getValue(), child);
/* 116 */         } catch (SerializationException ex) {
/* 117 */           Objects.requireNonNull(child); ex.initPath(child::path);
/*     */         } finally {
/* 119 */           unvisitedKeys.remove(keyObj);
/*     */         } 
/*     */       } 
/*     */       
/* 123 */       for (Object unusedChild : unvisitedKeys) {
/* 124 */         node.removeChild(unusedChild);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<?, ?> emptyValue(Type specificType, ConfigurationOptions options) {
/* 131 */     return new LinkedHashMap<>();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\serialize\MapSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */