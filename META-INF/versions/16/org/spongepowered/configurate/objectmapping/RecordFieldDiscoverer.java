/*     */ package META-INF.versions.16.org.spongepowered.configurate.objectmapping;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import java.lang.reflect.AnnotatedElement;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.RecordComponent;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import org.spongepowered.configurate.objectmapping.FieldDiscoverer;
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
/*     */ final class RecordFieldDiscoverer
/*     */   implements FieldDiscoverer<Object[]>
/*     */ {
/*  39 */   static final org.spongepowered.configurate.objectmapping.RecordFieldDiscoverer INSTANCE = new org.spongepowered.configurate.objectmapping.RecordFieldDiscoverer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <V> FieldDiscoverer.InstanceFactory<Object[]> discover(AnnotatedType target, FieldDiscoverer.FieldCollector<Object[], V> collector) throws SerializationException {
/*  56 */     Class<?> clazz = GenericTypeReflector.erase(target.getType());
/*  57 */     if (!clazz.isRecord()) {
/*  58 */       return null;
/*     */     }
/*     */     try {
/*  61 */       RecordComponent[] recordComponents = clazz.getRecordComponents();
/*  62 */       Class<?>[] constructorParams = new Class[recordComponents.length];
/*  63 */       for (int i = 0, recordComponentsLength = recordComponents.length; i < recordComponentsLength; i++) {
/*     */         
/*  65 */         RecordComponent component = recordComponents[i];
/*  66 */         Method accessor = component.getAccessor();
/*  67 */         accessor.setAccessible(true);
/*     */         
/*  69 */         String name = component.getName();
/*  70 */         AnnotatedType genericType = component.getAnnotatedType();
/*  71 */         constructorParams[i] = GenericTypeReflector.erase(genericType.getType());
/*     */         
/*  73 */         Field backingField = clazz.getDeclaredField(name);
/*  74 */         backingField.setAccessible(true);
/*     */ 
/*     */         
/*  77 */         AnnotatedType resolvedType = GenericTypeReflector.resolveExactType(genericType, target);
/*  78 */         AnnotatedElement annotationContainer = Types.combinedAnnotations(new AnnotatedElement[] { (AnnotatedElement)component, backingField, accessor });
/*  79 */         int targetIdx = i;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  87 */         Objects.requireNonNull(accessor); collector.accept(name, resolvedType, annotationContainer, (intermediate, el, implicitSupplier) -> { if (el != null) { intermediate[targetIdx] = el; }
/*     */               else
/*     */               { intermediate[targetIdx] = implicitSupplier.get(); }
/*     */             
/*     */             }x$0 -> rec$.invoke(x$0, new Object[0]));
/*  92 */       }  Constructor<?> clazzConstructor = clazz.getDeclaredConstructor(constructorParams);
/*  93 */       clazzConstructor.setAccessible(true);
/*     */       
/*  95 */       return (FieldDiscoverer.InstanceFactory<Object[]>)new Object(this, recordComponents, constructorParams, clazzConstructor, target);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 122 */     catch (NoSuchFieldException|NoSuchMethodException ex) {
/* 123 */       throw new SerializationException(target.getType(), "Record class did not have fields and accessors aligning specification", ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\META-INF\versions\16\org\spongepowered\configurate\objectmapping\RecordFieldDiscoverer.class
 * Java compiler version: 16 (60.0)
 * JD-Core Version:       1.1.3
 */