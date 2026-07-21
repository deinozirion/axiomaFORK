/*    */ package com.fasterxml.jackson.axiom.core.type;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ResolvedType
/*    */ {
/*    */   public abstract Class<?> getRawClass();
/*    */   
/*    */   public abstract boolean hasRawClass(Class<?> paramClass);
/*    */   
/*    */   public abstract boolean isAbstract();
/*    */   
/*    */   public abstract boolean isConcrete();
/*    */   
/*    */   public abstract boolean isThrowable();
/*    */   
/*    */   public abstract boolean isArrayType();
/*    */   
/*    */   public abstract boolean isEnumType();
/*    */   
/*    */   public abstract boolean isInterface();
/*    */   
/*    */   public abstract boolean isPrimitive();
/*    */   
/*    */   public abstract boolean isFinal();
/*    */   
/*    */   public abstract boolean isContainerType();
/*    */   
/*    */   public abstract boolean isCollectionLikeType();
/*    */   
/*    */   public boolean isReferenceType() {
/* 61 */     return (getReferencedType() != null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract boolean isMapLikeType();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract boolean hasGenericTypes();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Deprecated
/*    */   public Class<?> getParameterSource() {
/* 88 */     return null;
/*    */   }
/*    */   
/*    */   public abstract ResolvedType getKeyType();
/*    */   
/*    */   public abstract ResolvedType getContentType();
/*    */   
/*    */   public abstract ResolvedType getReferencedType();
/*    */   
/*    */   public abstract int containedTypeCount();
/*    */   
/*    */   public abstract ResolvedType containedType(int paramInt);
/*    */   
/*    */   public abstract String containedTypeName(int paramInt);
/*    */   
/*    */   public abstract String toCanonical();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\core\type\ResolvedType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */