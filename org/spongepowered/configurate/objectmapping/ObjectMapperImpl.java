/*     */ package org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Processor;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.serialize.TypeSerializer;
/*     */ import org.spongepowered.configurate.util.CheckedFunction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ObjectMapperImpl<I, V>
/*     */   implements ObjectMapper<V>
/*     */ {
/*     */   private final Type type;
/*     */   private final List<FieldData<I, V>> fields;
/*     */   final FieldDiscoverer.InstanceFactory<I> instanceFactory;
/*     */   
/*     */   ObjectMapperImpl(Type type, List<FieldData<I, V>> fields, FieldDiscoverer.InstanceFactory<I> instanceFactory) {
/*  40 */     this.type = type;
/*  41 */     this.fields = Collections.unmodifiableList(fields);
/*  42 */     this.instanceFactory = instanceFactory;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public V load(ConfigurationNode source) throws SerializationException {
/*  48 */     return load0(source, intermediate -> this.instanceFactory.complete((I)intermediate));
/*     */   }
/*     */   
/*     */   final V load0(ConfigurationNode source, CheckedFunction<I, V, SerializationException> completer) throws SerializationException {
/*  52 */     I intermediate = this.instanceFactory.begin();
/*  53 */     List<FieldData<I, V>> unseenFields = null;
/*     */     
/*  55 */     SerializationException failure = null;
/*  56 */     for (FieldData<I, V> field : this.fields) {
/*  57 */       ConfigurationNode node = field.resolveNode(source);
/*  58 */       if (node == null) {
/*     */         continue;
/*     */       }
/*     */       try {
/*     */         Supplier<Object> implicitInitializer;
/*  63 */         TypeSerializer<?> serial = field.serializerFrom(node);
/*  64 */         Object newVal = node.isNull() ? null : serial.deserialize(field.resolvedType().getType(), node);
/*  65 */         field.validate(newVal);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  71 */         if (newVal == null && node.options().implicitInitialization()) {
/*  72 */           implicitInitializer = (() -> serial.emptyValue(field.resolvedType().getType(), node.options()));
/*     */         } else {
/*  74 */           implicitInitializer = (() -> null);
/*     */         } 
/*     */ 
/*     */         
/*  78 */         field.deserializer().accept(intermediate, newVal, implicitInitializer);
/*     */         
/*  80 */         if (newVal == null && source.options().shouldCopyDefaults()) {
/*  81 */           if (unseenFields == null) {
/*  82 */             unseenFields = new ArrayList<>();
/*     */           }
/*  84 */           unseenFields.add(field);
/*     */         } 
/*  86 */       } catch (SerializationException ex) {
/*  87 */         Objects.requireNonNull(node); ex.initPath(node::path);
/*  88 */         ex.initType(field.resolvedType().getType());
/*     */         
/*  90 */         if (failure == null) {
/*  91 */           failure = ex; continue;
/*     */         } 
/*  93 */         failure.addSuppressed((Throwable)ex);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  98 */     if (failure != null) {
/*  99 */       throw failure;
/*     */     }
/*     */     
/* 102 */     V complete = (V)completer.apply(intermediate);
/* 103 */     if (unseenFields != null) {
/* 104 */       for (FieldData<I, V> field : unseenFields) {
/* 105 */         saveSingle(field, complete, source);
/*     */       }
/*     */     }
/* 108 */     return complete;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(V value, ConfigurationNode target) throws SerializationException {
/* 113 */     for (FieldData<I, V> field : this.fields) {
/* 114 */       saveSingle(field, value, target);
/*     */     }
/*     */     
/* 117 */     if (target.virtual()) {
/* 118 */       target.set(Collections.emptyMap());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void saveSingle(FieldData<I, V> field, V value, ConfigurationNode target) throws SerializationException {
/* 124 */     ConfigurationNode node = field.resolveNode(target);
/* 125 */     if (node == null) {
/*     */       return;
/*     */     }
/*     */     
/*     */     try {
/*     */       Object fieldVal;
/*     */       try {
/* 132 */         fieldVal = field.serializer().apply(value);
/* 133 */       } catch (SerializationException ex) {
/* 134 */         throw ex;
/* 135 */       } catch (Exception ex) {
/* 136 */         throw new SerializationException(node, field.resolvedType().getType(), ex);
/*     */       } 
/*     */       
/* 139 */       if (fieldVal == null) {
/* 140 */         node.set(null);
/*     */       } else {
/* 142 */         TypeSerializer<Object> serial = (TypeSerializer)field.serializerFrom(node);
/* 143 */         serial.serialize(field.resolvedType().getType(), fieldVal, node);
/* 144 */         for (Processor<?> processor : field.processors()) {
/* 145 */           processor.process(fieldVal, node);
/*     */         }
/*     */       } 
/* 148 */     } catch (SerializationException ex) {
/* 149 */       Object fieldVal; Objects.requireNonNull(node); fieldVal.initPath(node::path);
/* 150 */       fieldVal.initType(field.resolvedType().getType());
/* 151 */       throw fieldVal;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public List<FieldData<I, V>> fields() {
/* 157 */     return this.fields;
/*     */   }
/*     */ 
/*     */   
/*     */   public Type mappedType() {
/* 162 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canCreateInstances() {
/* 167 */     return this.instanceFactory.canCreateInstances();
/*     */   }
/*     */   
/*     */   static final class Mutable<I, V>
/*     */     extends ObjectMapperImpl<I, V> implements ObjectMapper.Mutable<V> {
/*     */     Mutable(Type type, List<FieldData<I, V>> fields, FieldDiscoverer.MutableInstanceFactory<I> instanceFactory) {
/* 173 */       super(type, fields, instanceFactory);
/*     */     }
/*     */ 
/*     */     
/*     */     public void load(V value, ConfigurationNode node) throws SerializationException {
/* 178 */       load0(node, intermediate -> {
/*     */             ((FieldDiscoverer.MutableInstanceFactory)this.instanceFactory).complete(value, intermediate);
/*     */             return value;
/*     */           });
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\ObjectMapperImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */