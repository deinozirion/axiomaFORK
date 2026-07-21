/*     */ package io.leangen.geantyref;
/*     */ 
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.AnnotatedType;
/*     */ import java.lang.reflect.GenericDeclaration;
/*     */ import java.lang.reflect.Type;
/*     */ import java.lang.reflect.TypeVariable;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.stream.Collectors;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TypeVariableImpl<D extends GenericDeclaration>
/*     */   implements TypeVariable<D>
/*     */ {
/*     */   private final Map<Class<? extends Annotation>, Annotation> annotations;
/*     */   private final D genericDeclaration;
/*     */   private final String name;
/*     */   private final AnnotatedType[] bounds;
/*     */   
/*     */   TypeVariableImpl(TypeVariable<D> variable, AnnotatedType[] bounds) {
/*  27 */     this(variable, variable.getAnnotations(), bounds);
/*     */   }
/*     */   
/*     */   TypeVariableImpl(TypeVariable<D> variable, Annotation[] annotations, AnnotatedType[] bounds) {
/*  31 */     Objects.requireNonNull(variable);
/*  32 */     this.genericDeclaration = variable.getGenericDeclaration();
/*  33 */     this.name = variable.getName();
/*  34 */     this.annotations = new HashMap<>();
/*  35 */     for (Annotation annotation : annotations) {
/*  36 */       this.annotations.put(annotation.annotationType(), annotation);
/*     */     }
/*  38 */     if (bounds == null || bounds.length == 0) {
/*  39 */       throw new IllegalArgumentException("There must be at least one bound. For an unbound variable, the bound must be Object");
/*     */     }
/*  41 */     this.bounds = bounds;
/*     */   }
/*     */   
/*     */   private static AnnotatedType[] annotateBounds(Type[] bounds) {
/*  45 */     if (bounds == null || bounds.length == 0) {
/*  46 */       throw new IllegalArgumentException("There must be at least one bound. For an unbound variable, the bound must be Object");
/*     */     }
/*  48 */     return (AnnotatedType[])Arrays.<Type>stream(bounds).map(GenericTypeReflector::annotate).toArray(x$0 -> new AnnotatedType[x$0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public Type[] getBounds() {
/*  53 */     return (Type[])Arrays.<AnnotatedType>stream(this.bounds).map(AnnotatedType::getType).toArray(x$0 -> new Type[x$0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public D getGenericDeclaration() {
/*  58 */     return this.genericDeclaration;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  63 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotatedType[] getAnnotatedBounds() {
/*  68 */     return this.bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T extends Annotation> T getAnnotation(Class<T> annotationClass) {
/*  74 */     return (T)this.annotations.get(annotationClass);
/*     */   }
/*     */ 
/*     */   
/*     */   public Annotation[] getAnnotations() {
/*  79 */     return (Annotation[])this.annotations.values().toArray((Object[])new Annotation[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Annotation[] getDeclaredAnnotations() {
/*  85 */     return getAnnotations();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/*  90 */     if (this == other) {
/*  91 */       return true;
/*     */     }
/*  93 */     if (other instanceof TypeVariable) {
/*  94 */       TypeVariable that = (TypeVariable)other;
/*  95 */       return (Objects.equals(this.genericDeclaration, that.getGenericDeclaration()) && Objects.equals(this.name, that.getName()));
/*     */     } 
/*  97 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 103 */     return this.genericDeclaration.hashCode() ^ this.name.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 108 */     return annotationsString() + getName();
/*     */   }
/*     */   
/*     */   private String annotationsString() {
/* 112 */     return this.annotations.isEmpty() ? "" : ((String)this.annotations.values().stream()
/* 113 */       .map(Annotation::toString)
/* 114 */       .collect(Collectors.joining(", ")) + " ");
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\TypeVariableImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */