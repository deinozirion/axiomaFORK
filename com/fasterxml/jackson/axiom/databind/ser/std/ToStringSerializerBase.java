/*    */ package com.fasterxml.jackson.axiom.databind.ser.std;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonGenerator;
/*    */ import com.fasterxml.jackson.axiom.core.JsonToken;
/*    */ import com.fasterxml.jackson.axiom.core.type.WritableTypeId;
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonNode;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializerProvider;
/*    */ import com.fasterxml.jackson.axiom.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeSerializer;
/*    */ import java.io.IOException;
/*    */ import java.lang.reflect.Type;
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
/*    */ public abstract class ToStringSerializerBase
/*    */   extends StdSerializer<Object>
/*    */ {
/*    */   public ToStringSerializerBase(Class<?> handledType) {
/* 29 */     super(handledType, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEmpty(SerializerProvider prov, Object value) {
/* 34 */     return valueToString(value).isEmpty();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void serialize(Object value, JsonGenerator gen, SerializerProvider provider) throws IOException {
/* 41 */     gen.writeString(valueToString(value));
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
/*    */   
/*    */   public void serializeWithType(Object value, JsonGenerator g, SerializerProvider provider, TypeSerializer typeSer) throws IOException {
/* 56 */     WritableTypeId typeIdDef = typeSer.writeTypePrefix(g, typeSer
/* 57 */         .typeId(value, JsonToken.VALUE_STRING));
/* 58 */     serialize(value, g, provider);
/* 59 */     typeSer.writeTypeSuffix(g, typeIdDef);
/*    */   }
/*    */ 
/*    */   
/*    */   public JsonNode getSchema(SerializerProvider provider, Type typeHint) throws JsonMappingException {
/* 64 */     return (JsonNode)createSchemaNode("string", true);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void acceptJsonFormatVisitor(JsonFormatVisitorWrapper visitor, JavaType typeHint) throws JsonMappingException {
/* 70 */     visitStringFormat(visitor, typeHint);
/*    */   }
/*    */   
/*    */   public abstract String valueToString(Object paramObject);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ser\std\ToStringSerializerBase.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */