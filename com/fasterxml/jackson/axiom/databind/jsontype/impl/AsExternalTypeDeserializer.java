/*    */ package com.fasterxml.jackson.axiom.databind.jsontype.impl;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.annotation.JsonTypeInfo;
/*    */ import com.fasterxml.jackson.axiom.databind.BeanProperty;
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeDeserializer;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeIdResolver;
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
/*    */ public class AsExternalTypeDeserializer
/*    */   extends AsArrayTypeDeserializer
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   
/*    */   public AsExternalTypeDeserializer(JavaType bt, TypeIdResolver idRes, String typePropertyName, boolean typeIdVisible, JavaType defaultImpl) {
/* 28 */     super(bt, idRes, typePropertyName, typeIdVisible, defaultImpl);
/*    */   }
/*    */ 
/*    */   
/*    */   public AsExternalTypeDeserializer(AsExternalTypeDeserializer src, BeanProperty property) {
/* 33 */     super(src, property);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeDeserializer forProperty(BeanProperty prop) {
/* 38 */     if (prop == this._property) {
/* 39 */       return this;
/*    */     }
/* 41 */     return new AsExternalTypeDeserializer(this, prop);
/*    */   }
/*    */   
/*    */   public JsonTypeInfo.As getTypeInclusion() {
/* 45 */     return JsonTypeInfo.As.EXTERNAL_PROPERTY;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean _usesExternalId() {
/* 50 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\jsontype\impl\AsExternalTypeDeserializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */