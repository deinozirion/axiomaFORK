/*     */ package org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.AnnotatedElement;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.Modifier;
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import org.spongepowered.configurate.BasicConfigurationNode;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.ConfigurationOptions;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Comment;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Constraint;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Matches;
/*     */ import org.spongepowered.configurate.objectmapping.meta.NodeResolver;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Processor;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Required;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.serialize.TypeSerializer;
/*     */ import org.spongepowered.configurate.util.CheckedFunction;
/*     */ import org.spongepowered.configurate.util.NamingScheme;
/*     */ import org.spongepowered.configurate.util.NamingSchemes;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class ObjectMapperFactoryImpl
/*     */   implements ObjectMapper.Factory, TypeSerializer<Object>
/*     */ {
/*     */   private static final int MAXIMUM_MAPPERS_SIZE = 64;
/*     */   
/*  62 */   private final Map<Type, ObjectMapper<?>> mappers = new LinkedHashMap<Type, ObjectMapper<?>>()
/*     */     {
/*     */       protected boolean removeEldestEntry(Map.Entry<Type, ObjectMapper<?>> eldest) {
/*  65 */         return (size() > 64);
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private final List<NodeResolver.Factory> resolverFactories;
/*     */   private final List<FieldDiscoverer<?>> fieldDiscoverers;
/*     */   
/*     */   ObjectMapperFactoryImpl(Builder builder) {
/*  74 */     this.resolverFactories = new ArrayList<>(builder.resolvers);
/*  75 */     Collections.reverse(this.resolverFactories);
/*     */ 
/*     */     
/*  78 */     NamingScheme scheme = builder.namingScheme;
/*  79 */     if (scheme != null) {
/*  80 */       this.resolverFactories.add((name, element) -> {
/*     */             String key = scheme.coerce(name);
/*     */             
/*     */             return ();
/*     */           });
/*     */     }
/*  86 */     this.fieldDiscoverers = new ArrayList<>(builder.discoverer);
/*  87 */     Collections.reverse(this.fieldDiscoverers);
/*  88 */     this.constraints = new HashMap<>();
/*  89 */     for (Definition<?, ?, ? extends Constraint.Factory<?, ?>> def : (Iterable<Definition<?, ?, ? extends Constraint.Factory<?, ?>>>)builder.constraints) {
/*  90 */       ((List<Definition<?, ?, ? extends Constraint.Factory<?, ?>>>)this.constraints.computeIfAbsent((Class)def.annotation(), k -> new ArrayList())).add(def);
/*     */     }
/*  92 */     this.constraints.values().forEach(Collections::reverse);
/*     */     
/*  94 */     this.processors = new HashMap<>();
/*  95 */     for (Definition<?, ?, ? extends Processor.Factory<?, ?>> def : (Iterable<Definition<?, ?, ? extends Processor.Factory<?, ?>>>)builder.processors) {
/*  96 */       ((List<Definition<?, ?, ? extends Processor.Factory<?, ?>>>)this.processors.computeIfAbsent((Class)def.annotation(), k -> new ArrayList())).add(def);
/*     */     }
/*  98 */     this.processors.values().forEach(Collections::reverse);
/*     */   }
/*     */   private final Map<Class<? extends Annotation>, List<Definition<?, ?, ? extends Constraint.Factory<?, ?>>>> constraints; private final Map<Class<? extends Annotation>, List<Definition<?, ?, ? extends Processor.Factory<?, ?>>>> processors; public static final String CLASS_KEY = "__class__";
/*     */   
/*     */   public ObjectMapper<?> get(Type type) throws SerializationException {
/* 103 */     Objects.requireNonNull(type, "type");
/* 104 */     if (GenericTypeReflector.isMissingTypeParameters(type)) {
/* 105 */       throw new SerializationException(type, "Raw types are not supported!");
/*     */     }
/*     */     
/* 108 */     synchronized (this.mappers) {
/* 109 */       return computeFromMap((Map)this.mappers, type, this::computeMapper);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeSerializer<Object> asTypeSerializer() {
/* 115 */     return this;
/*     */   }
/*     */   
/*     */   private ObjectMapper<?> computeMapper(Type type) throws SerializationException {
/* 119 */     for (FieldDiscoverer<?> discoverer : this.fieldDiscoverers) {
/* 120 */       ObjectMapper<?> result = newMapper(type, discoverer);
/* 121 */       if (result != null) {
/* 122 */         return result;
/*     */       }
/*     */     } 
/*     */     
/* 126 */     throw new SerializationException(type, "Could not find factory for type " + type);
/*     */   }
/*     */   
/*     */   private <I, V> ObjectMapper<V> newMapper(Type type, FieldDiscoverer<I> discoverer) throws SerializationException {
/* 130 */     List<FieldData<I, V>> fields = new ArrayList<>();
/* 131 */     FieldDiscoverer.InstanceFactory<I> candidate = discoverer.discover(GenericTypeReflector.annotate(type), (name, fieldType, container, deserializer, serializer) -> makeData(fields, name, fieldType, container, deserializer, serializer));
/*     */ 
/*     */     
/* 134 */     if (candidate == null) {
/* 135 */       return null;
/*     */     }
/*     */     
/* 138 */     if (candidate instanceof FieldDiscoverer.MutableInstanceFactory) {
/* 139 */       return new ObjectMapperImpl.Mutable<>(type, fields, (FieldDiscoverer.MutableInstanceFactory<I>)candidate);
/*     */     }
/* 141 */     return new ObjectMapperImpl<>(type, fields, candidate);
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
/*     */   private <I, O> void makeData(List<FieldData<I, O>> fields, String name, AnnotatedType type, AnnotatedElement container, FieldData.Deserializer<I> deserializer, CheckedFunction<O, Object, Exception> serializer) {
/* 156 */     NodeResolver resolver = null;
/* 157 */     for (NodeResolver.Factory factory : this.resolverFactories) {
/* 158 */       NodeResolver next = factory.make(name, container);
/* 159 */       if (next != null) {
/* 160 */         if (next != NodeResolver.SKIP_FIELD) {
/* 161 */           resolver = next;
/*     */         }
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 167 */     if (resolver == null) {
/*     */       return;
/*     */     }
/*     */     
/* 171 */     Type normalizedType = GenericTypeReflector.box(type.getType());
/* 172 */     List<Constraint<?>> constraints = new ArrayList<>();
/* 173 */     List<Processor<?>> processors = new ArrayList<>();
/* 174 */     for (Annotation annotation : container.getAnnotations()) {
/* 175 */       List<Definition<?, ?, ? extends Constraint.Factory<?, ?>>> definitions = this.constraints.get(annotation.annotationType());
/* 176 */       if (definitions != null) {
/* 177 */         for (Definition<?, ?, ? extends Constraint.Factory<?, ?>> def : definitions) {
/* 178 */           if (GenericTypeReflector.isSuperType(def.type(), normalizedType)) {
/* 179 */             constraints.add(((Constraint.Factory)def.factory()).make(annotation, type.getType()));
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 184 */       List<Definition<?, ?, ? extends Processor.Factory<?, ?>>> processorDefs = this.processors.get(annotation.annotationType());
/* 185 */       if (processorDefs != null) {
/* 186 */         for (Definition<?, ?, ? extends Processor.Factory<?, ?>> processorDef : processorDefs) {
/* 187 */           if (GenericTypeReflector.isSuperType(processorDef.type(), normalizedType)) {
/* 188 */             processors.add(((Processor.Factory)processorDef.factory()).make(annotation, type.getType()));
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 194 */     fields.add(FieldData.of(name, type, constraints, processors, deserializer, serializer, resolver));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object deserialize(Type type, ConfigurationNode node) throws SerializationException {
/* 203 */     Type clazz = instantiableType(node, type, node.node(new Object[] { "__class__" }).getString());
/* 204 */     return get(clazz).load(node);
/*     */   }
/*     */ 
/*     */   
/*     */   private Type instantiableType(ConfigurationNode node, Type type, String configuredName) throws SerializationException {
/*     */     Type retClass;
/* 210 */     Class<?> rawType = GenericTypeReflector.erase(type);
/* 211 */     if (rawType.isInterface() || Modifier.isAbstract(rawType.getModifiers())) {
/* 212 */       if (configuredName == null) {
/* 213 */         throw new SerializationException(node, type, "No available configured type for instances of this type");
/*     */       }
/*     */       try {
/* 216 */         retClass = Class.forName(configuredName);
/* 217 */       } catch (ClassNotFoundException e) {
/* 218 */         throw new SerializationException(node, type, "Unknown class of object " + configuredName, e);
/*     */       } 
/* 220 */       if (!GenericTypeReflector.isSuperType(type, retClass)) {
/* 221 */         throw new SerializationException(node, type, "Configured type " + configuredName + " does not extend " + rawType
/* 222 */             .getCanonicalName());
/*     */       }
/*     */     } else {
/*     */       
/* 226 */       retClass = type;
/*     */     } 
/* 228 */     return retClass;
/*     */   }
/*     */ 
/*     */   
/*     */   public void serialize(Type type, Object obj, ConfigurationNode node) throws SerializationException {
/*     */     ObjectMapper<?> mapper;
/* 234 */     if (obj == null) {
/* 235 */       ConfigurationNode clazz = node.node(new Object[] { "__class__" });
/* 236 */       node.set(null);
/* 237 */       if (!clazz.virtual()) {
/* 238 */         node.node(new Object[] { "__class__" }).set(clazz);
/*     */       }
/*     */       return;
/*     */     } 
/* 242 */     Class<?> rawType = GenericTypeReflector.erase(type);
/*     */     
/* 244 */     if (rawType.isInterface() || Modifier.isAbstract(rawType.getModifiers())) {
/*     */       
/* 246 */       node.node(new Object[] { "__class__" }).set(obj.getClass().getName());
/* 247 */       mapper = get(obj.getClass());
/*     */     } else {
/* 249 */       mapper = get(type);
/*     */     } 
/* 251 */     mapper.save(obj, node);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object emptyValue(Type specificType, ConfigurationOptions options) {
/*     */     try {
/* 258 */       return get(specificType).load((ConfigurationNode)BasicConfigurationNode.root(options.shouldCopyDefaults(false)));
/* 259 */     } catch (SerializationException ex) {
/* 260 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class StacklessWrapper
/*     */     extends RuntimeException
/*     */   {
/*     */     private static final long serialVersionUID = 1759625646560465255L;
/*     */ 
/*     */ 
/*     */     
/*     */     StacklessWrapper(Throwable cause) {
/* 275 */       super(cause);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public synchronized Throwable fillInStackTrace() {
/* 281 */       return this;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static <K, V, E extends Exception> V computeFromMap(Map<K, V> map, K key, CheckedFunction<K, V, E> creator) throws E {
/*     */     try {
/* 288 */       return map.computeIfAbsent(key, k -> {
/*     */             try {
/*     */               return creator.apply(k);
/* 291 */             } catch (Exception e) {
/*     */               if (e instanceof RuntimeException) {
/*     */                 throw (E)e;
/*     */               }
/*     */               
/*     */               throw (E)new StacklessWrapper(e);
/*     */             } 
/*     */           });
/* 299 */     } catch (StacklessWrapper ex) {
/* 300 */       throw (E)ex.getCause();
/*     */     } 
/*     */   }
/*     */   
/*     */   static ObjectMapper.Factory.Builder defaultBuilder() {
/* 305 */     return (new Builder())
/* 306 */       .defaultNamingScheme((NamingScheme)NamingSchemes.LOWER_CASE_DASHED)
/*     */       
/* 308 */       .addNodeResolver(NodeResolver.nodeKey())
/* 309 */       .addNodeResolver(NodeResolver.keyFromSetting())
/* 310 */       .addNodeResolver(NodeResolver.nodeFromParent())
/*     */       
/* 312 */       .<Comment>addProcessor(Comment.class, Processor.comments())
/* 313 */       .<Matches, String>addConstraint(Matches.class, String.class, Constraint.pattern())
/* 314 */       .<Required>addConstraint(Required.class, Constraint.required())
/*     */       
/* 316 */       .addDiscoverer(FieldDiscoverer.emptyConstructorObject())
/* 317 */       .addDiscoverer(FieldDiscoverer.record());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 323 */   static final ObjectMapper.Factory INSTANCE = defaultBuilder().build();
/*     */   
/*     */   static class Builder
/*     */     implements ObjectMapper.Factory.Builder {
/*     */     private NamingScheme namingScheme;
/* 328 */     private final List<NodeResolver.Factory> resolvers = new ArrayList<>();
/* 329 */     private final List<FieldDiscoverer<?>> discoverer = new ArrayList<>();
/* 330 */     private final List<Definition<?, ?, ? extends Constraint.Factory<?, ?>>> constraints = new ArrayList<>();
/* 331 */     private final List<Definition<?, ?, ? extends Processor.Factory<?, ?>>> processors = new ArrayList<>();
/*     */ 
/*     */     
/*     */     public ObjectMapper.Factory.Builder defaultNamingScheme(NamingScheme scheme) {
/* 335 */       this.namingScheme = scheme;
/* 336 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Builder addNodeResolver(NodeResolver.Factory resolver) {
/* 341 */       this.resolvers.add(resolver);
/* 342 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Builder addDiscoverer(FieldDiscoverer<?> discoverer) {
/* 347 */       this.discoverer.add(discoverer);
/* 348 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public <A extends Annotation, T> Builder addProcessor(Class<A> definition, Class<T> valueType, Processor.Factory<A, T> factory) {
/* 354 */       this.processors.add(Definition.of(definition, valueType, factory));
/* 355 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public <A extends Annotation, T> Builder addConstraint(Class<A> definition, Class<T> valueType, Constraint.Factory<A, T> factory) {
/* 361 */       this.constraints.add(Definition.of(definition, valueType, factory));
/* 362 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public ObjectMapper.Factory build() {
/* 367 */       return new ObjectMapperFactoryImpl(this);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\ObjectMapperFactoryImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */