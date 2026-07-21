/*     */ package org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.lang.reflect.Type;
/*     */ import java.util.List;
/*     */ import org.spongepowered.configurate.ConfigurationNode;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Constraint;
/*     */ import org.spongepowered.configurate.objectmapping.meta.NodeResolver;
/*     */ import org.spongepowered.configurate.objectmapping.meta.Processor;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.serialize.TypeSerializer;
/*     */ import org.spongepowered.configurate.util.NamingScheme;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface ObjectMapper<V>
/*     */ {
/*     */   static Factory factory() {
/*  75 */     return ObjectMapperFactoryImpl.INSTANCE;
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
/*     */   static Factory.Builder emptyFactoryBuilder() {
/*  89 */     return new ObjectMapperFactoryImpl.Builder();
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
/*     */   static Factory.Builder factoryBuilder() {
/* 103 */     return ObjectMapperFactoryImpl.defaultBuilder();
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
/*     */   V load(ConfigurationNode paramConfigurationNode) throws SerializationException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void save(V paramV, ConfigurationNode paramConfigurationNode) throws SerializationException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   List<? extends FieldData<?, V>> fields();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Type mappedType();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean canCreateInstances();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface Factory
/*     */   {
/*     */     default <V> ObjectMapper<V> get(TypeToken<V> type) throws SerializationException {
/* 197 */       return (ObjectMapper)get(type.getType());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default <V> ObjectMapper<V> get(Class<V> clazz) throws SerializationException {
/* 214 */       return (ObjectMapper)get(clazz);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     ObjectMapper<?> get(Type param1Type) throws SerializationException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     TypeSerializer<Object> asTypeSerializer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static interface Builder
/*     */     {
/*     */       Builder defaultNamingScheme(NamingScheme param2NamingScheme);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       Builder addNodeResolver(NodeResolver.Factory param2Factory);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       Builder addDiscoverer(FieldDiscoverer<?> param2FieldDiscoverer);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       default <A extends java.lang.annotation.Annotation> Builder addProcessor(Class<A> definition, Processor.Factory<A, Object> factory) {
/* 299 */         return addProcessor(definition, Object.class, factory);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       <A extends java.lang.annotation.Annotation, T> Builder addProcessor(Class<A> param2Class, Class<T> param2Class1, Processor.Factory<A, T> param2Factory);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       <A extends java.lang.annotation.Annotation, T> Builder addConstraint(Class<A> param2Class, Class<T> param2Class1, Constraint.Factory<A, T> param2Factory);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       ObjectMapper.Factory build();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       default <A extends java.lang.annotation.Annotation> Builder addConstraint(Class<A> definition, Constraint.Factory<A, Object> factory) {
/* 331 */         return addConstraint(definition, Object.class, factory); } } } public static interface Mutable<V> extends ObjectMapper<V> { void load(V param1V, ConfigurationNode param1ConfigurationNode) throws SerializationException; } public static interface Builder { default <A extends java.lang.annotation.Annotation> Builder addConstraint(Class<A> definition, Constraint.Factory<A, Object> factory) { return addConstraint(definition, Object.class, factory); }
/*     */ 
/*     */     
/*     */     Builder defaultNamingScheme(NamingScheme param1NamingScheme);
/*     */     
/*     */     Builder addNodeResolver(NodeResolver.Factory param1Factory);
/*     */     
/*     */     Builder addDiscoverer(FieldDiscoverer<?> param1FieldDiscoverer);
/*     */     
/*     */     default <A extends java.lang.annotation.Annotation> Builder addProcessor(Class<A> definition, Processor.Factory<A, Object> factory) {
/*     */       return addProcessor(definition, Object.class, factory);
/*     */     }
/*     */     
/*     */     <A extends java.lang.annotation.Annotation, T> Builder addProcessor(Class<A> param1Class, Class<T> param1Class1, Processor.Factory<A, T> param1Factory);
/*     */     
/*     */     <A extends java.lang.annotation.Annotation, T> Builder addConstraint(Class<A> param1Class, Class<T> param1Class1, Constraint.Factory<A, T> param1Factory);
/*     */     
/*     */     ObjectMapper.Factory build(); }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\ObjectMapper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */