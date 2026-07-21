/*     */ package org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import com.google.auto.value.AutoValue;
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.util.List;
/*     */ import java.util.function.Supplier;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Constraint;
/*     */ import org.spongepowered.configurate.objectmapping.meta.NodeResolver;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Processor;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @AutoValue
/*     */ public abstract class FieldData<I, O>
/*     */ {
/*     */   static <I, O> FieldData<I, O> of(String name, AnnotatedType resolvedFieldType, List<Constraint<?>> constraints, List<Processor<?>> processors, Deserializer<I> deserializer, CheckedFunction<O, Object, Exception> serializer, NodeResolver resolver) {
/*  63 */     return new AutoValue_FieldData<>(name, resolvedFieldType, 
/*  64 */         UnmodifiableCollections.copyOf(constraints), 
/*  65 */         UnmodifiableCollections.copyOf(processors), deserializer, serializer, resolver);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract String name();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract AnnotatedType resolvedType();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   abstract List<Constraint<?>> constraints();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   abstract List<Processor<?>> processors();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   abstract Deserializer<I> deserializer();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   abstract CheckedFunction<O, Object, Exception> serializer();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   abstract NodeResolver nodeResolver();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isValid(Object instance) {
/*     */     try {
/* 110 */       validate(instance);
/* 111 */       return true;
/* 112 */     } catch (SerializationException ex) {
/* 113 */       return false;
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
/*     */   public void validate(Object instance) throws SerializationException {
/* 126 */     if (instance != null && !GenericTypeReflector.erase(GenericTypeReflector.box(resolvedType().getType())).isInstance(instance)) {
/* 127 */       throw new SerializationException("Object " + instance + " is not of expected type " + resolvedType().getType());
/*     */     }
/*     */     
/* 130 */     for (Constraint<?> constraint : constraints()) {
/* 131 */       constraint.validate(instance);
/*     */     }
/*     */   }
/*     */   
/*     */   TypeSerializer<?> serializerFrom(ConfigurationNode node) throws SerializationException {
/* 136 */     TypeSerializer<?> serial = node.options().serializers().get(resolvedType().getType());
/* 137 */     if (serial == null) {
/* 138 */       throw new SerializationException("No TypeSerializer found for field " + name() + " of type " + resolvedType().getType());
/*     */     }
/* 140 */     return serial;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurationNode resolveNode(ConfigurationNode source) {
/* 151 */     return nodeResolver().resolve(source);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Deserializer<I> {
/*     */     void accept(I param1I, Object param1Object, Supplier<Object> param1Supplier);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\FieldData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */