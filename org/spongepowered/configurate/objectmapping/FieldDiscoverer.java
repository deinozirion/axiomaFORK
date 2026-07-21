/*     */ package org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import java.lang.reflect.AnnotatedElement;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import org.spongepowered.configurate.serialize.SerializationException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface FieldDiscoverer<I>
/*     */ {
/*     */   static FieldDiscoverer<?> record() {
/*  57 */     return RecordFieldDiscoverer.INSTANCE;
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
/*     */   static FieldDiscoverer<?> object(CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory) {
/*  72 */     return new ObjectFieldDiscoverer(Objects.<CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException>>requireNonNull(instanceFactory, "instanceFactory"), null);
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
/*     */   static FieldDiscoverer<?> object(CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException> instanceFactory, String instanceUnavailableErrorMessage) {
/*  91 */     Objects.requireNonNull(instanceUnavailableErrorMessage, "instanceUnavailableErrorMessage");
/*  92 */     return new ObjectFieldDiscoverer(Objects.<CheckedFunction<AnnotatedType, Supplier<Object>, SerializationException>>requireNonNull(instanceFactory, "instanceFactory"), instanceUnavailableErrorMessage);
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
/*     */   static FieldDiscoverer<?> emptyConstructorObject() {
/* 106 */     return ObjectFieldDiscoverer.EMPTY_CONSTRUCTOR_INSTANCE;
/*     */   }
/*     */   
/*     */   <V> InstanceFactory<I> discover(AnnotatedType paramAnnotatedType, FieldCollector<I, V> paramFieldCollector) throws SerializationException;
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface FieldCollector<I, V> {
/*     */     void accept(String param1String, AnnotatedType param1AnnotatedType, AnnotatedElement param1AnnotatedElement, FieldData.Deserializer<I> param1Deserializer, CheckedFunction<V, Object, Exception> param1CheckedFunction);
/*     */   }
/*     */   
/*     */   public static interface MutableInstanceFactory<I> extends InstanceFactory<I> {
/*     */     void complete(Object param1Object, I param1I) throws SerializationException;
/*     */   }
/*     */   
/*     */   public static interface InstanceFactory<I> {
/*     */     I begin();
/*     */     
/*     */     Object complete(I param1I) throws SerializationException;
/*     */     
/*     */     boolean canCreateInstances();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurate\objectmapping\FieldDiscoverer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */