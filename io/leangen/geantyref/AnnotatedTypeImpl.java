/*    */ package io.leangen.geantyref;
/*    */ 
/*    */ import java.lang.annotation.Annotation;
/*    */ import java.lang.reflect.AnnotatedType;
/*    */ import java.lang.reflect.Type;
/*    */ import java.util.Arrays;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.stream.Collectors;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class AnnotatedTypeImpl
/*    */   implements AnnotatedType
/*    */ {
/*    */   protected Type type;
/*    */   protected Map<Class<? extends Annotation>, Annotation> annotations;
/*    */   
/*    */   AnnotatedTypeImpl(Type type) {
/* 23 */     this(type, new Annotation[0]);
/*    */   }
/*    */   
/*    */   AnnotatedTypeImpl(Type type, Annotation[] annotations) {
/* 27 */     this.type = Objects.<Type>requireNonNull(type);
/* 28 */     this.annotations = new LinkedHashMap<>();
/* 29 */     for (Annotation annotation : annotations) {
/* 30 */       this.annotations.put(annotation.annotationType(), annotation);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public Type getType() {
/* 36 */     return this.type;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <T extends Annotation> T getAnnotation(Class<T> annotationClass) {
/* 42 */     return (T)this.annotations.get(annotationClass);
/*    */   }
/*    */ 
/*    */   
/*    */   public Annotation[] getAnnotations() {
/* 47 */     return (Annotation[])this.annotations.values().toArray((Object[])new Annotation[0]);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Annotation[] getDeclaredAnnotations() {
/* 53 */     return getAnnotations();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object other) {
/* 58 */     if (this == other) {
/* 59 */       return true;
/*    */     }
/* 61 */     if (!(other instanceof AnnotatedType)) {
/* 62 */       return false;
/*    */     }
/* 64 */     AnnotatedType that = (AnnotatedType)other;
/* 65 */     return (getType().equals(that.getType()) && Arrays.equals((Object[])getAnnotations(), (Object[])that.getAnnotations()));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 70 */     return 127 * getType().hashCode() ^ Arrays.hashCode((Object[])getAnnotations());
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 75 */     return annotationsString() + GenericTypeReflector.getTypeName(this.type);
/*    */   }
/*    */   
/*    */   String annotationsString() {
/* 79 */     return this.annotations.isEmpty() ? "" : ((String)this.annotations.values().stream()
/* 80 */       .map(Annotation::toString)
/* 81 */       .collect(Collectors.joining(", ")) + " ");
/*    */   }
/*    */   
/*    */   String typesString(AnnotatedType[] types) {
/* 85 */     return Arrays.<AnnotatedType>stream(types)
/* 86 */       .map(Object::toString)
/* 87 */       .collect(Collectors.joining(", "));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\AnnotatedTypeImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */