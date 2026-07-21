/*    */ package com.fasterxml.jackson.axiom.databind.deser.std;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JacksonException;
/*    */ import com.fasterxml.jackson.axiom.core.JsonParser;
/*    */ import com.fasterxml.jackson.axiom.core.JsonToken;
/*    */ import com.fasterxml.jackson.axiom.databind.DeserializationContext;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*    */ import com.fasterxml.jackson.axiom.databind.annotation.JacksonStdImpl;
/*    */ import com.fasterxml.jackson.axiom.databind.deser.NullValueProvider;
/*    */ import com.fasterxml.jackson.axiom.databind.jsontype.TypeDeserializer;
/*    */ import com.fasterxml.jackson.axiom.databind.type.LogicalType;
/*    */ import java.io.IOException;
/*    */ 
/*    */ @JacksonStdImpl
/*    */ public class StringDeserializer
/*    */   extends StdScalarDeserializer<String>
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/* 19 */   public static final StringDeserializer instance = new StringDeserializer();
/*    */   public StringDeserializer() {
/* 21 */     super(String.class);
/*    */   }
/*    */   
/*    */   public LogicalType logicalType() {
/* 25 */     return LogicalType.Textual;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isCachable() {
/* 30 */     return true;
/*    */   }
/*    */   
/*    */   public Object getEmptyValue(DeserializationContext ctxt) throws JsonMappingException {
/* 34 */     return "";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
/* 41 */     if (p.hasToken(JsonToken.VALUE_STRING)) {
/* 42 */       return p.getText();
/*    */     }
/*    */     
/* 45 */     if (p.hasToken(JsonToken.START_ARRAY)) {
/* 46 */       return _deserializeFromArray(p, ctxt);
/*    */     }
/* 48 */     return _parseString(p, ctxt, (NullValueProvider)this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String deserializeWithType(JsonParser p, DeserializationContext ctxt, TypeDeserializer typeDeserializer) throws IOException {
/* 56 */     return deserialize(p, ctxt);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\deser\std\StringDeserializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */