/*     */ package org.spongepowered.configurate.util;
/*     */ 
/*     */ import io.leangen.geantyref.GenericTypeReflector;
/*     */ import io.leangen.geantyref.TypeFactory;
/*     */ import io.leangen.geantyref.TypeToken;
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.AnnotatedElement;
/*     */ import java.lang.reflect.Array;
/*     */ import java.lang.reflect.GenericArrayType;
/*     */ import java.lang.reflect.ParameterizedType;
/*     */ import java.lang.reflect.Type;
/*     */ import java.lang.reflect.TypeVariable;
/*     */ import java.lang.reflect.WildcardType;
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Deque;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.Spliterators;
/*     */ import java.util.function.UnaryOperator;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Types
/*     */ {
/*     */   private static final Map<Type, Type> BOXED_TO_PRIMITIVE;
/*     */   private static final Map<Type, Type> PRIMITIVE_TO_BOXED;
/*     */   
/*     */   static {
/*  63 */     BOXED_TO_PRIMITIVE = UnmodifiableCollections.buildMap(m -> {
/*     */           m.put(Boolean.class, boolean.class);
/*     */           
/*     */           m.put(Character.class, char.class);
/*     */           m.put(Byte.class, byte.class);
/*     */           m.put(Short.class, short.class);
/*     */           m.put(Integer.class, int.class);
/*     */           m.put(Long.class, long.class);
/*     */           m.put(Float.class, float.class);
/*     */           m.put(Double.class, double.class);
/*     */           m.put(Void.class, void.class);
/*     */         });
/*  75 */     PRIMITIVE_TO_BOXED = UnmodifiableCollections.buildMap(m -> {
/*     */           m.put(boolean.class, Boolean.class);
/*     */           m.put(char.class, Character.class);
/*     */           m.put(byte.class, Byte.class);
/*     */           m.put(short.class, Short.class);
/*     */           m.put(int.class, Integer.class);
/*     */           m.put(long.class, Long.class);
/*     */           m.put(float.class, Float.class);
/*     */           m.put(double.class, Double.class);
/*     */           m.put(void.class, Void.class);
/*     */         });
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
/*     */   public static boolean isArray(Type input) {
/* 101 */     if (input instanceof Class)
/* 102 */       return ((Class)input).isArray(); 
/* 103 */     if (input instanceof ParameterizedType) {
/* 104 */       return isArray(((ParameterizedType)input).getRawType());
/*     */     }
/* 106 */     return input instanceof GenericArrayType;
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
/*     */   public static boolean isBoxedPrimitive(Type input) {
/* 120 */     return BOXED_TO_PRIMITIVE.containsKey(input);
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
/*     */   public static Type unbox(Type input) {
/* 132 */     Type ret = BOXED_TO_PRIMITIVE.get(input);
/* 133 */     return (ret == null) ? input : ret;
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
/*     */   public static Object defaultValue(Class<?> type) {
/* 147 */     Objects.requireNonNull(type, "type");
/*     */     
/* 149 */     if (!type.isPrimitive() || type == void.class)
/* 150 */       return null; 
/* 151 */     if (type == boolean.class)
/* 152 */       return Boolean.FALSE; 
/* 153 */     if (type == char.class)
/* 154 */       return Character.valueOf(false); 
/* 155 */     if (type == byte.class)
/* 156 */       return Byte.valueOf((byte)0); 
/* 157 */     if (type == short.class)
/* 158 */       return Short.valueOf((short)0); 
/* 159 */     if (type == int.class)
/* 160 */       return Integer.valueOf(0); 
/* 161 */     if (type == long.class)
/* 162 */       return Long.valueOf(0L); 
/* 163 */     if (type == float.class)
/* 164 */       return Float.valueOf(0.0F); 
/* 165 */     if (type == double.class) {
/* 166 */       return Double.valueOf(0.0D);
/*     */     }
/*     */     
/* 169 */     return Array.get(Array.newInstance(type, 1), 0);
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
/*     */   public static Type box(Type input) {
/* 182 */     Type ret = PRIMITIVE_TO_BOXED.get(input);
/* 183 */     return (ret == null) ? input : ret;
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
/*     */   public static <T> TypeToken<List<T>> makeListType(TypeToken<T> elementType) {
/* 196 */     return TypeToken.get(TypeFactory.parameterizedClass(List.class, new Type[] { elementType.getType() }));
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
/*     */   public static AnnotatedElement combinedAnnotations(AnnotatedElement... elements) {
/* 210 */     return new CombinedAnnotations(Arrays.<AnnotatedElement>copyOf(elements, elements.length));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Type requireCompleteParameters(Type input) {
/* 221 */     if (GenericTypeReflector.isMissingTypeParameters(input)) {
/* 222 */       throw new IllegalArgumentException("Provided type " + input + " is a raw type, which is not accepted.");
/*     */     }
/* 224 */     return input;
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
/*     */   public static Stream<Type> allSuperTypes(Type type) {
/* 238 */     return calculateSuperTypes(type, false);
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
/*     */   public static Stream<Type> allSuperTypesAndInterfaces(Type type) {
/* 252 */     return calculateSuperTypes(type, true);
/*     */   }
/*     */   
/*     */   private static Stream<Type> calculateSuperTypes(Type type, boolean includeInterfaces) {
/* 256 */     Objects.requireNonNull(type, "type");
/* 257 */     return StreamSupport.stream(Spliterators.spliterator(new SuperTypesIterator(type, includeInterfaces), Long.MAX_VALUE, 1280), false);
/*     */   }
/*     */ 
/*     */   
/*     */   static class SuperTypesIterator
/*     */     implements Iterator<Type>
/*     */   {
/*     */     private final boolean includeInterfaces;
/*     */     
/* 266 */     private final Deque<Type> types = new ArrayDeque<>();
/* 267 */     private final Set<Type> seen = new HashSet<>();
/*     */     
/*     */     SuperTypesIterator(Type base, boolean includeInterfaces) {
/* 270 */       this.types.add(base);
/* 271 */       this.includeInterfaces = includeInterfaces;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean hasNext() {
/* 276 */       return !this.types.isEmpty();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Type next() {
/* 282 */       Type head = this.types.removeLast();
/*     */ 
/*     */ 
/*     */       
/* 286 */       if ((head instanceof Class && ((Class)head).isArray()) || head instanceof GenericArrayType) {
/*     */         Type componentType;
/*     */         
/* 289 */         if (head instanceof Class) {
/* 290 */           componentType = ((Class)head).getComponentType();
/*     */         } else {
/* 292 */           componentType = ((GenericArrayType)head).getGenericComponentType();
/*     */         } 
/*     */         
/* 295 */         addSuperClassAndInterface(componentType, GenericTypeReflector.erase(componentType), TypeFactory::arrayOf);
/* 296 */       } else if (head instanceof Class || head instanceof ParameterizedType) {
/*     */         Class<?> clazz;
/* 298 */         if (head instanceof ParameterizedType) {
/* 299 */           ParameterizedType parameterized = (ParameterizedType)head;
/* 300 */           clazz = (Class)parameterized.getRawType();
/*     */         } else {
/* 302 */           clazz = (Class)head;
/*     */         } 
/* 304 */         addSuperClassAndInterface(head, clazz, null);
/* 305 */       } else if (head instanceof TypeVariable) {
/* 306 */         addAllIfUnseen(head, ((TypeVariable)head).getBounds());
/* 307 */       } else if (head instanceof WildcardType) {
/* 308 */         Type[] upperBounds = ((WildcardType)head).getUpperBounds();
/* 309 */         if (upperBounds.length == 1) {
/* 310 */           Type upperBound = upperBounds[0];
/* 311 */           addSuperClassAndInterface(head, GenericTypeReflector.erase(upperBound), TypeFactory::wildcardExtends);
/*     */         } else {
/* 313 */           addAllIfUnseen(head, ((WildcardType)head).getUpperBounds());
/*     */         } 
/*     */       } 
/* 316 */       return head;
/*     */     }
/*     */     
/*     */     private void addAllIfUnseen(Type base, Type... types) {
/* 320 */       for (Type type : types) {
/* 321 */         addIfUnseen(GenericTypeReflector.resolveType(type, base));
/*     */       }
/*     */     }
/*     */     
/*     */     private void addIfUnseen(Type type) {
/* 326 */       if (this.seen.add(type)) {
/* 327 */         this.types.addLast(type);
/*     */       }
/*     */     }
/*     */     
/*     */     private void addSuperClassAndInterface(Type base, Class<?> actualClass, UnaryOperator<Type> postProcess) {
/* 332 */       if (this.includeInterfaces) {
/* 333 */         for (Type itf : actualClass.getGenericInterfaces()) {
/* 334 */           if (postProcess != null) {
/* 335 */             addIfUnseen(postProcess.apply(GenericTypeReflector.resolveType(itf, base)));
/*     */           } else {
/* 337 */             addIfUnseen(GenericTypeReflector.resolveType(itf, base));
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/* 342 */       if (actualClass.getSuperclass() != null) {
/* 343 */         Type resolved = GenericTypeReflector.resolveType(actualClass.getGenericSuperclass(), base);
/* 344 */         addIfUnseen((postProcess == null) ? resolved : postProcess.apply(resolved));
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   static class CombinedAnnotations implements AnnotatedElement {
/* 350 */     private static final Annotation[] EMPTY_ANNOTATION_ARRAY = new Annotation[0];
/*     */     
/*     */     private final AnnotatedElement[] elements;
/*     */     
/*     */     CombinedAnnotations(AnnotatedElement[] elements) {
/* 355 */       this.elements = elements;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isAnnotationPresent(Class<? extends Annotation> annotationClass) {
/* 360 */       for (AnnotatedElement element : this.elements) {
/* 361 */         if (element.isAnnotationPresent(annotationClass)) {
/* 362 */           return true;
/*     */         }
/*     */       } 
/* 365 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public <T extends Annotation> T getAnnotation(Class<T> annotationClass) {
/* 370 */       T ret = null;
/* 371 */       for (AnnotatedElement element : this.elements) {
/* 372 */         ret = element.getAnnotation(annotationClass);
/* 373 */         if (ret != null) {
/*     */           break;
/*     */         }
/*     */       } 
/* 377 */       return ret;
/*     */     }
/*     */ 
/*     */     
/*     */     public Annotation[] getAnnotations() {
/* 382 */       List<Annotation> annotations = new ArrayList<>();
/* 383 */       for (AnnotatedElement element : this.elements) {
/* 384 */         Annotation[] annotation = element.getAnnotations();
/* 385 */         if (annotation.length > 0) {
/* 386 */           annotations.addAll(Arrays.asList(annotation));
/*     */         }
/*     */       } 
/* 389 */       return annotations.<Annotation>toArray(EMPTY_ANNOTATION_ARRAY);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public <T extends Annotation> T[] getAnnotationsByType(Class<T> annotationClass) {
/* 395 */       List<T> annotations = new ArrayList<>();
/* 396 */       for (AnnotatedElement element : this.elements) {
/* 397 */         T[] annotation = element.getAnnotationsByType(annotationClass);
/* 398 */         if (annotation.length > 0) {
/* 399 */           annotations.addAll(Arrays.asList(annotation));
/*     */         }
/*     */       } 
/* 402 */       return (T[])annotations.<Annotation>toArray(EMPTY_ANNOTATION_ARRAY);
/*     */     }
/*     */ 
/*     */     
/*     */     public <T extends Annotation> T getDeclaredAnnotation(Class<T> annotationClass) {
/* 407 */       T ret = null;
/* 408 */       for (AnnotatedElement element : this.elements) {
/* 409 */         ret = element.getDeclaredAnnotation(annotationClass);
/* 410 */         if (ret != null) {
/*     */           break;
/*     */         }
/*     */       } 
/* 414 */       return ret;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public <T extends Annotation> T[] getDeclaredAnnotationsByType(Class<T> annotationClass) {
/* 420 */       List<T> annotations = new ArrayList<>();
/* 421 */       for (AnnotatedElement element : this.elements) {
/* 422 */         T[] annotation = element.getDeclaredAnnotationsByType(annotationClass);
/* 423 */         if (annotation.length > 0) {
/* 424 */           annotations.addAll(Arrays.asList(annotation));
/*     */         }
/*     */       } 
/* 427 */       return (T[])annotations.<Annotation>toArray(EMPTY_ANNOTATION_ARRAY);
/*     */     }
/*     */ 
/*     */     
/*     */     public Annotation[] getDeclaredAnnotations() {
/* 432 */       List<Annotation> annotations = new ArrayList<>();
/* 433 */       for (AnnotatedElement element : this.elements) {
/* 434 */         Annotation[] annotation = element.getDeclaredAnnotations();
/* 435 */         if (annotation.length > 0) {
/* 436 */           annotations.addAll(Arrays.asList(annotation));
/*     */         }
/*     */       } 
/* 439 */       return annotations.<Annotation>toArray(EMPTY_ANNOTATION_ARRAY);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\spongepowered\configurat\\util\Types.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */