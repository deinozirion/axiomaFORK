/*    */ package io.leangen.geantyref;
/*    */ 
/*    */ import java.lang.annotation.Annotation;
/*    */ import java.lang.reflect.AnnotatedArrayType;
/*    */ import java.lang.reflect.AnnotatedType;
/*    */ import java.lang.reflect.Type;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class AnnotatedArrayTypeImpl
/*    */   extends AnnotatedTypeImpl
/*    */   implements AnnotatedArrayType
/*    */ {
/*    */   private AnnotatedType componentType;
/*    */   
/*    */   AnnotatedArrayTypeImpl(Type type, Annotation[] annotations, AnnotatedType componentType) {
/* 18 */     super(type, annotations);
/* 19 */     this.componentType = componentType;
/*    */   }
/*    */   
/*    */   static AnnotatedArrayType createArrayType(AnnotatedType componentType, Annotation[] annotations) {
/* 23 */     return new AnnotatedArrayTypeImpl(GenericArrayTypeImpl.createArrayType(componentType.getType()), annotations, componentType);
/*    */   }
/*    */ 
/*    */   
/*    */   public AnnotatedType getAnnotatedGenericComponentType() {
/* 28 */     return this.componentType;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object other) {
/* 33 */     return (other instanceof AnnotatedArrayType && super
/* 34 */       .equals(other) && ((AnnotatedArrayType)other)
/* 35 */       .getAnnotatedGenericComponentType().equals(this.componentType));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 40 */     return 127 * super.hashCode() ^ this.componentType.hashCode();
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 45 */     return this.componentType.toString() + " " + annotationsString() + "[]";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\AnnotatedArrayTypeImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */