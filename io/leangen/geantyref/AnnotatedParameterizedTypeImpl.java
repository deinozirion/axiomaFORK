/*    */ package io.leangen.geantyref;
/*    */ 
/*    */ import java.lang.annotation.Annotation;
/*    */ import java.lang.reflect.AnnotatedParameterizedType;
/*    */ import java.lang.reflect.AnnotatedType;
/*    */ import java.lang.reflect.ParameterizedType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class AnnotatedParameterizedTypeImpl
/*    */   extends AnnotatedTypeImpl
/*    */   implements AnnotatedParameterizedType
/*    */ {
/*    */   private AnnotatedType[] typeArguments;
/*    */   
/*    */   AnnotatedParameterizedTypeImpl(ParameterizedType rawType, Annotation[] annotations, AnnotatedType[] typeArguments) {
/* 20 */     super(rawType, annotations);
/* 21 */     this.typeArguments = typeArguments;
/*    */   }
/*    */ 
/*    */   
/*    */   public AnnotatedType[] getAnnotatedActualTypeArguments() {
/* 26 */     return this.typeArguments;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object other) {
/* 31 */     if (!(other instanceof AnnotatedParameterizedType) || !super.equals(other)) {
/* 32 */       return false;
/*    */     }
/* 34 */     return GenericTypeReflector.typeArraysEqual(this.typeArguments, ((AnnotatedParameterizedType)other).getAnnotatedActualTypeArguments());
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 39 */     return 127 * super.hashCode() ^ GenericTypeReflector.hashCode(this.typeArguments);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 44 */     ParameterizedType rawType = (ParameterizedType)this.type;
/* 45 */     String rawName = GenericTypeReflector.getTypeName(rawType.getRawType());
/*    */     
/* 47 */     StringBuilder typeName = new StringBuilder();
/* 48 */     if (rawType.getOwnerType() != null) {
/* 49 */       typeName.append(GenericTypeReflector.getTypeName(rawType.getOwnerType())).append('.');
/*    */ 
/*    */       
/* 52 */       String prefix = (rawType.getOwnerType() instanceof ParameterizedType) ? (((Class)((ParameterizedType)rawType.getOwnerType()).getRawType()).getName() + '$') : (((Class)rawType.getOwnerType()).getName() + '$');
/* 53 */       if (rawName.startsWith(prefix))
/* 54 */         rawName = rawName.substring(prefix.length()); 
/*    */     } 
/* 56 */     typeName.append(rawName);
/* 57 */     return annotationsString() + typeName.toString() + "<" + typesString(this.typeArguments) + ">";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\io\leangen\geantyref\AnnotatedParameterizedTypeImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */