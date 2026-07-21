/*    */ package com.fasterxml.jackson.axiom.databind.ser.std;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonGenerator;
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonSerializable;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializerProvider;
/*    */ import com.fasterxml.jackson.axiom.databind.annotation.JacksonStdImpl;
/*    */ import com.fasterxml.jackson.axiom.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeSerializer;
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
/*    */ @JacksonStdImpl
/*    */ public class SerializableSerializer
/*    */   extends StdSerializer<JsonSerializable>
/*    */ {
/* 25 */   public static final SerializableSerializer instance = new SerializableSerializer();
/*    */   protected SerializableSerializer() {
/* 27 */     super(JsonSerializable.class);
/*    */   }
/*    */   
/*    */   public boolean isEmpty(SerializerProvider serializers, JsonSerializable value) {
/* 31 */     if (value instanceof JsonSerializable.Base) {
/* 32 */       return ((JsonSerializable.Base)value).isEmpty(serializers);
/*    */     }
/* 34 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void serialize(JsonSerializable value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
/* 39 */     value.serialize(gen, serializers);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void serializeWithType(JsonSerializable value, JsonGenerator gen, SerializerProvider serializers, TypeSerializer typeSer) throws IOException {
/* 45 */     value.serializeWithType(gen, serializers, typeSer);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void acceptJsonFormatVisitor(JsonFormatVisitorWrapper visitor, JavaType typeHint) throws JsonMappingException {
/* 52 */     visitor.expectAnyFormat(typeHint);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ser\std\SerializableSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */