/*     */ package org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import java.lang.invoke.MethodHandle;
/*     */ import java.lang.invoke.MethodHandles;
/*     */ import java.lang.invoke.MethodType;
/*     */ import java.lang.reflect.AnnotatedElement;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.Array;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class RecordFieldDiscoverer
/*     */   implements FieldDiscoverer<Object[]>
/*     */ {
/*  42 */   static final RecordFieldDiscoverer INSTANCE = new RecordFieldDiscoverer();
/*     */ 
/*     */   
/*  45 */   private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
/*     */   private static final MethodHandle CLASS_IS_RECORD;
/*     */   private static final MethodHandle CLASS_GET_RECORD_COMPONENTS;
/*     */   private static final MethodHandle RECORD_COMPONENT_GET_ANNOTATED_TYPE;
/*     */   private static final MethodHandle RECORD_COMPONENT_GET_NAME;
/*     */   private static final MethodHandle RECORD_COMPONENT_GET_ACCESSOR;
/*     */   
/*     */   static {
/*  53 */     MethodHandle classIsRecord = null;
/*  54 */     MethodHandle classGetRecordComponents = null;
/*  55 */     MethodHandle recordComponentGetAnnotatedType = null;
/*  56 */     MethodHandle recordComponentGetName = null;
/*  57 */     MethodHandle recordComponentGetAccessor = null;
/*     */     try {
/*  59 */       classIsRecord = LOOKUP.findVirtual(Class.class, "isRecord", MethodType.methodType(boolean.class));
/*  60 */       Class<?> recordComponent = Class.forName("java.lang.reflect.RecordComponent");
/*  61 */       Class<?> recordComponentArray = Array.newInstance(recordComponent, 0).getClass();
/*  62 */       classGetRecordComponents = LOOKUP.findVirtual(Class.class, "getRecordComponents", MethodType.methodType(recordComponentArray));
/*  63 */       recordComponentGetAnnotatedType = LOOKUP.findVirtual(recordComponent, "getAnnotatedType", MethodType.methodType(AnnotatedType.class));
/*  64 */       recordComponentGetAccessor = LOOKUP.findVirtual(recordComponent, "getAccessor", MethodType.methodType(Method.class));
/*  65 */       recordComponentGetName = LOOKUP.findVirtual(recordComponent, "getName", MethodType.methodType(String.class));
/*     */     }
/*  67 */     catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  71 */     CLASS_IS_RECORD = classIsRecord;
/*  72 */     CLASS_GET_RECORD_COMPONENTS = classGetRecordComponents;
/*  73 */     RECORD_COMPONENT_GET_ANNOTATED_TYPE = recordComponentGetAnnotatedType;
/*  74 */     RECORD_COMPONENT_GET_NAME = recordComponentGetName;
/*  75 */     RECORD_COMPONENT_GET_ACCESSOR = recordComponentGetAccessor;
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
/*     */   public <V> FieldDiscoverer.InstanceFactory<Object[]> discover(final AnnotatedType target, FieldDiscoverer.FieldCollector<Object[], V> collector) throws SerializationException {
/*  93 */     if (CLASS_IS_RECORD != null && CLASS_GET_RECORD_COMPONENTS != null && RECORD_COMPONENT_GET_ANNOTATED_TYPE != null && RECORD_COMPONENT_GET_NAME != null && RECORD_COMPONENT_GET_ACCESSOR != null) {
/*     */       
/*  95 */       Class<?> clazz = GenericTypeReflector.erase(target.getType());
/*     */       try {
/*  97 */         if (CLASS_IS_RECORD.invoke(clazz)) {
/*     */           
/*  99 */           final AnnotatedElement[] recordComponents = CLASS_GET_RECORD_COMPONENTS.invoke(clazz);
/* 100 */           final Class<?>[] constructorParams = new Class[recordComponents.length];
/* 101 */           for (int i = 0, recordComponentsLength = recordComponents.length; i < recordComponentsLength; i++) {
/*     */             
/* 103 */             AnnotatedElement component = recordComponents[i];
/* 104 */             Method accessor = RECORD_COMPONENT_GET_ACCESSOR.invoke(component);
/* 105 */             accessor.setAccessible(true);
/*     */             
/* 107 */             String name = RECORD_COMPONENT_GET_NAME.invoke(component);
/* 108 */             AnnotatedType genericType = RECORD_COMPONENT_GET_ANNOTATED_TYPE.invoke(component);
/* 109 */             constructorParams[i] = GenericTypeReflector.erase(genericType.getType());
/*     */             
/* 111 */             Field backingField = clazz.getDeclaredField(name);
/* 112 */             backingField.setAccessible(true);
/*     */ 
/*     */             
/* 115 */             AnnotatedType resolvedType = GenericTypeReflector.resolveExactType(genericType, target);
/* 116 */             AnnotatedElement annotationContainer = Types.combinedAnnotations(new AnnotatedElement[] { component, backingField, accessor });
/* 117 */             int targetIdx = i;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 125 */             Objects.requireNonNull(accessor); collector.accept(name, resolvedType, annotationContainer, (intermediate, el, implicitSupplier) -> { if (el != null) { intermediate[targetIdx] = el; }
/*     */                   else { intermediate[targetIdx] = implicitSupplier.get(); }
/*     */                 
/*     */                 }x$0 -> rec$.invoke(x$0, new Object[0]));
/* 129 */           }  final Constructor<?> clazzConstructor = clazz.getDeclaredConstructor(constructorParams);
/* 130 */           clazzConstructor.setAccessible(true);
/*     */           
/* 132 */           return new FieldDiscoverer.InstanceFactory<Object[]>()
/*     */             {
/*     */               public Object[] begin() {
/* 135 */                 return new Object[recordComponents.length];
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public Object complete(Object[] intermediate) throws SerializationException {
/* 141 */                 for (int i = 0, length = intermediate.length; i < length; i++) {
/* 142 */                   if (intermediate[i] == null && constructorParams[i].isPrimitive()) {
/* 143 */                     intermediate[i] = Types.defaultValue(constructorParams[i]);
/*     */                   }
/*     */                 } 
/*     */                 
/*     */                 try {
/* 148 */                   return clazzConstructor.newInstance(intermediate);
/* 149 */                 } catch (InstantiationException|IllegalAccessException|java.lang.reflect.InvocationTargetException e) {
/* 150 */                   throw new SerializationException(target.getType(), e);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean canCreateInstances() {
/* 156 */                 return true;
/*     */               }
/*     */             };
/*     */         } 
/* 160 */       } catch (SerializationException ex) {
/* 161 */         throw ex;
/* 162 */       } catch (Throwable throwable) {}
/*     */     } 
/*     */ 
/*     */     
/* 166 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\RecordFieldDiscoverer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */