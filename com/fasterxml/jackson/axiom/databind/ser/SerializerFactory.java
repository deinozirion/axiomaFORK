/*    */ package com.fasterxml.jackson.axiom.databind.ser;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonSerializer;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializationConfig;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializerProvider;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeSerializer;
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
/*    */ 
/*    */ public abstract class SerializerFactory
/*    */ {
/*    */   public abstract SerializerFactory withAdditionalSerializers(Serializers paramSerializers);
/*    */   
/*    */   public abstract SerializerFactory withAdditionalKeySerializers(Serializers paramSerializers);
/*    */   
/*    */   public abstract SerializerFactory withSerializerModifier(BeanSerializerModifier paramBeanSerializerModifier);
/*    */   
/*    */   public abstract JsonSerializer<Object> createSerializer(SerializerProvider paramSerializerProvider, JavaType paramJavaType) throws JsonMappingException;
/*    */   
/*    */   public abstract TypeSerializer createTypeSerializer(SerializationConfig paramSerializationConfig, JavaType paramJavaType) throws JsonMappingException;
/*    */   
/*    */   public JsonSerializer<Object> createKeySerializer(SerializerProvider prov, JavaType type, JsonSerializer<Object> defaultImpl) throws JsonMappingException {
/* 87 */     return createKeySerializer(prov.getConfig(), type, defaultImpl);
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public abstract JsonSerializer<Object> createKeySerializer(SerializationConfig paramSerializationConfig, JavaType paramJavaType, JsonSerializer<Object> paramJsonSerializer) throws JsonMappingException;
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ser\SerializerFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */