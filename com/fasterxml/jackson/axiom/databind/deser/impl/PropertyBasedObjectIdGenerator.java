/*    */ package com.fasterxml.jackson.axiom.databind.deser.impl;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.annotation.ObjectIdGenerator;
/*    */ import com.fasterxml.jackson.axiom.annotation.ObjectIdGenerators;
/*    */ 
/*    */ 
/*    */ public class PropertyBasedObjectIdGenerator
/*    */   extends ObjectIdGenerators.PropertyGenerator
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   
/*    */   public PropertyBasedObjectIdGenerator(Class<?> scope) {
/* 13 */     super(scope);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object generateId(Object forPojo) {
/* 18 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */   
/*    */   public ObjectIdGenerator<Object> forScope(Class<?> scope) {
/* 23 */     return (scope == this._scope) ? (ObjectIdGenerator<Object>)this : (ObjectIdGenerator<Object>)new PropertyBasedObjectIdGenerator(scope);
/*    */   }
/*    */ 
/*    */   
/*    */   public ObjectIdGenerator<Object> newForSerialization(Object context) {
/* 28 */     return (ObjectIdGenerator<Object>)this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ObjectIdGenerator.IdKey key(Object key) {
/* 33 */     if (key == null) {
/* 34 */       return null;
/*    */     }
/*    */     
/* 37 */     return new ObjectIdGenerator.IdKey(getClass(), this._scope, key);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\deser\impl\PropertyBasedObjectIdGenerator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */