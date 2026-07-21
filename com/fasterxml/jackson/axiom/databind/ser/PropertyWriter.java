/*    */ package com.fasterxml.jackson.axiom.databind.ser;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonGenerator;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*    */ import com.fasterxml.jackson.axiom.databind.PropertyMetadata;
/*    */ import com.fasterxml.jackson.axiom.databind.PropertyName;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializerProvider;
/*    */ import com.fasterxml.jackson.axiom.databind.introspect.BeanPropertyDefinition;
/*    */ import com.fasterxml.jackson.axiom.databind.introspect.ConcreteBeanPropertyBase;
/*    */ import com.fasterxml.jackson.axiom.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
/*    */ import com.fasterxml.jackson.axiom.databind.node.ObjectNode;
/*    */ import java.io.Serializable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class PropertyWriter
/*    */   extends ConcreteBeanPropertyBase
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   
/*    */   protected PropertyWriter(PropertyMetadata md) {
/* 27 */     super(md);
/*    */   }
/*    */   
/*    */   protected PropertyWriter(BeanPropertyDefinition propDef) {
/* 31 */     super(propDef.getMetadata());
/*    */   }
/*    */   
/*    */   protected PropertyWriter(PropertyWriter base) {
/* 35 */     super(base);
/*    */   }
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
/*    */   public abstract String getName();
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
/*    */   public abstract PropertyName getFullName();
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
/*    */   public <A extends java.lang.annotation.Annotation> A findAnnotation(Class<A> acls) {
/* 71 */     A ann = getAnnotation(acls);
/* 72 */     if (ann == null) {
/* 73 */       ann = getContextAnnotation(acls);
/*    */     }
/* 75 */     return ann;
/*    */   }
/*    */   
/*    */   public abstract <A extends java.lang.annotation.Annotation> A getAnnotation(Class<A> paramClass);
/*    */   
/*    */   public abstract <A extends java.lang.annotation.Annotation> A getContextAnnotation(Class<A> paramClass);
/*    */   
/*    */   public abstract void serializeAsField(Object paramObject, JsonGenerator paramJsonGenerator, SerializerProvider paramSerializerProvider) throws Exception;
/*    */   
/*    */   public abstract void serializeAsOmittedField(Object paramObject, JsonGenerator paramJsonGenerator, SerializerProvider paramSerializerProvider) throws Exception;
/*    */   
/*    */   public abstract void serializeAsElement(Object paramObject, JsonGenerator paramJsonGenerator, SerializerProvider paramSerializerProvider) throws Exception;
/*    */   
/*    */   public abstract void serializeAsPlaceholder(Object paramObject, JsonGenerator paramJsonGenerator, SerializerProvider paramSerializerProvider) throws Exception;
/*    */   
/*    */   public abstract void depositSchemaProperty(JsonObjectFormatVisitor paramJsonObjectFormatVisitor, SerializerProvider paramSerializerProvider) throws JsonMappingException;
/*    */   
/*    */   @Deprecated
/*    */   public abstract void depositSchemaProperty(ObjectNode paramObjectNode, SerializerProvider paramSerializerProvider) throws JsonMappingException;
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ser\PropertyWriter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */