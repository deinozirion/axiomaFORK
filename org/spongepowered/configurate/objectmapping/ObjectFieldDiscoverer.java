/*     */ package org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import java.lang.reflect.AnnotatedElement;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
/*     */ import org.spongepowered.configurate.util.CheckedFunction;
/*     */ import org.spongepowered.configurate.util.Types;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ObjectFieldDiscoverer
/*     */   implements FieldDiscoverer<Map<Field, Object>>
/*     */ {
/*     */   static final ObjectFieldDiscoverer EMPTY_CONSTRUCTOR_INSTANCE;
/*     */   private final CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory;
/*     */   private final String instanceUnavailableErrorMessage;
/*     */   
/*     */   static {
/*  39 */     EMPTY_CONSTRUCTOR_INSTANCE = new ObjectFieldDiscoverer(type -> {
/*     */           try {
/*     */             Constructor<?> constructor = GenericTypeReflector.erase(type.getType()).getDeclaredConstructor(new Class[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             constructor.setAccessible(true);
/*     */ 
/*     */ 
/*     */             
/*     */             return ();
/*  51 */           } catch (NoSuchMethodException e) {
/*     */             return null;
/*     */           } 
/*     */         }"Objects must have a zero-argument constructor to be able to create new instances");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ObjectFieldDiscoverer(CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory, String instanceUnavailableErrorMessage) {
/*  62 */     this.instanceFactory = instanceFactory;
/*  63 */     if (instanceUnavailableErrorMessage == null) {
/*  64 */       this.instanceUnavailableErrorMessage = "Unable to create instances for this type!";
/*     */     } else {
/*  66 */       this.instanceUnavailableErrorMessage = instanceUnavailableErrorMessage;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <V> FieldDiscoverer.InstanceFactory<Map<Field, Object>> discover(final AnnotatedType target, FieldDiscoverer.FieldCollector<Map<Field, Object>, V> collector) throws SerializationException {
/*  73 */     Class<?> clazz = GenericTypeReflector.erase(target.getType());
/*  74 */     if (clazz.isInterface()) {
/*  75 */       throw new SerializationException(target.getType(), "ObjectMapper can only work with concrete types");
/*     */     }
/*     */     
/*  78 */     final Supplier<Object> maker = (Supplier<Object>)this.instanceFactory.apply(target);
/*     */     
/*  80 */     AnnotatedType collectType = target;
/*  81 */     Class<?> collectClass = clazz;
/*     */     while (true) {
/*  83 */       collectFields(collectType, collector);
/*  84 */       collectClass = collectClass.getSuperclass();
/*  85 */       if (collectClass.equals(Object.class)) {
/*     */         break;
/*     */       }
/*  88 */       collectType = GenericTypeReflector.getExactSuperType(collectType, collectClass);
/*     */     } 
/*     */     
/*  91 */     return new FieldDiscoverer.MutableInstanceFactory<Map<Field, Object>>()
/*     */       {
/*     */         public Map<Field, Object> begin()
/*     */         {
/*  95 */           return new HashMap<>();
/*     */         }
/*     */ 
/*     */         
/*     */         public void complete(Object instance, Map<Field, Object> intermediate) throws SerializationException {
/* 100 */           for (Map.Entry<Field, Object> entry : intermediate.entrySet()) {
/*     */             
/*     */             try {
/* 103 */               if (entry.getValue() instanceof ObjectFieldDiscoverer.ImplicitProvider) {
/* 104 */                 Object implicit = ((ObjectFieldDiscoverer.ImplicitProvider)entry.getValue()).provider.get();
/* 105 */                 if (implicit != null && (
/* 106 */                   (Field)entry.getKey()).get(instance) == null) {
/* 107 */                   ((Field)entry.getKey()).set(instance, implicit);
/*     */                 }
/*     */                 continue;
/*     */               } 
/* 111 */               ((Field)entry.getKey()).set(instance, entry.getValue());
/*     */             }
/* 113 */             catch (IllegalAccessException e) {
/* 114 */               throw new SerializationException(target.getType(), e);
/*     */             } 
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/*     */         public Object complete(Map<Field, Object> intermediate) throws SerializationException {
/* 121 */           Object instance = (maker == null) ? null : maker.get();
/* 122 */           if (instance == null) {
/* 123 */             throw new SerializationException(target.getType(), ObjectFieldDiscoverer.this.instanceUnavailableErrorMessage);
/*     */           }
/* 125 */           complete(instance, intermediate);
/* 126 */           return instance;
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean canCreateInstances() {
/* 131 */           return (maker != null);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   private void collectFields(AnnotatedType clazz, FieldDiscoverer.FieldCollector<Map<Field, Object>, ?> fieldMaker) {
/* 138 */     for (Field field : GenericTypeReflector.erase(clazz.getType()).getDeclaredFields()) {
/* 139 */       if ((field.getModifiers() & 0x88) == 0) {
/*     */ 
/*     */ 
/*     */         
/* 143 */         field.setAccessible(true);
/* 144 */         AnnotatedType fieldType = GenericTypeReflector.getFieldType(field, clazz);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 152 */         Objects.requireNonNull(field); fieldMaker.accept(field.getName(), fieldType, Types.combinedAnnotations(new AnnotatedElement[] { fieldType, field }, ), (intermediate, val, implicitProvider) -> { if (val != null) { intermediate.put(field, val); } else { intermediate.put(field, new ImplicitProvider(implicitProvider)); }  }field::get);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   static class ImplicitProvider {
/*     */     final Supplier<Object> provider;
/*     */     
/*     */     ImplicitProvider(Supplier<Object> provider) {
/* 161 */       this.provider = provider;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\ObjectFieldDiscoverer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */