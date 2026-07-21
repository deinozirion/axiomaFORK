/*    */ package com.fasterxml.jackson.axiom.databind.jsontype.impl;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.DatabindContext;
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeIdResolver;
/*    */ import com.fasterxml.jackson.axiom.databind.type.TypeFactory;
/*    */ import java.io.IOException;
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
/*    */ public abstract class TypeIdResolverBase
/*    */   implements TypeIdResolver
/*    */ {
/*    */   protected final TypeFactory _typeFactory;
/*    */   protected final JavaType _baseType;
/*    */   
/*    */   protected TypeIdResolverBase() {
/* 34 */     this(null, null);
/*    */   }
/*    */   
/*    */   protected TypeIdResolverBase(JavaType baseType, TypeFactory typeFactory) {
/* 38 */     this._baseType = baseType;
/* 39 */     this._typeFactory = typeFactory;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void init(JavaType bt) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String idFromBaseType() {
/* 53 */     return idFromValueAndType(null, this._baseType.getRawClass());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public JavaType typeFromId(DatabindContext context, String id) throws IOException {
/* 60 */     throw new IllegalStateException("Sub-class " + getClass().getName() + " MUST implement `typeFromId(DatabindContext,String)");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getDescForKnownTypeIds() {
/* 70 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\jsontype\impl\TypeIdResolverBase.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */