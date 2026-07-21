/*    */ package com.auth0.jwt.impl;
/*    */ 
/*    */ import com.auth0.jwt.exceptions.JWTDecodeException;
/*    */ import com.auth0.jwt.interfaces.Header;
/*    */ import com.auth0.jwt.interfaces.JWTPartsParser;
/*    */ import com.auth0.jwt.interfaces.Payload;
/*    */ import com.fasterxml.jackson.axiom.annotation.JsonInclude;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonDeserializer;
/*    */ import com.fasterxml.jackson.axiom.databind.Module;
/*    */ import com.fasterxml.jackson.axiom.databind.ObjectMapper;
/*    */ import com.fasterxml.jackson.axiom.databind.ObjectReader;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializationFeature;
/*    */ import com.fasterxml.jackson.axiom.databind.module.SimpleModule;
/*    */ import java.io.IOException;
/*    */ 
/*    */ public class JWTParser
/*    */   implements JWTPartsParser
/*    */ {
/* 19 */   private static final ObjectMapper DEFAULT_OBJECT_MAPPER = createDefaultObjectMapper();
/* 20 */   private static final ObjectReader DEFAULT_PAYLOAD_READER = DEFAULT_OBJECT_MAPPER.readerFor(Payload.class);
/* 21 */   private static final ObjectReader DEFAULT_HEADER_READER = DEFAULT_OBJECT_MAPPER.readerFor(Header.class);
/*    */   
/*    */   private final ObjectReader payloadReader;
/*    */   private final ObjectReader headerReader;
/*    */   
/*    */   public JWTParser() {
/* 27 */     this.payloadReader = DEFAULT_PAYLOAD_READER;
/* 28 */     this.headerReader = DEFAULT_HEADER_READER;
/*    */   }
/*    */   
/*    */   JWTParser(ObjectMapper mapper) {
/* 32 */     addDeserializers(mapper);
/*    */     
/* 34 */     this.payloadReader = mapper.readerFor(Payload.class);
/* 35 */     this.headerReader = mapper.readerFor(Header.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public Payload parsePayload(String json) throws JWTDecodeException {
/* 40 */     if (json == null) {
/* 41 */       throw decodeException();
/*    */     }
/*    */     
/*    */     try {
/* 45 */       return (Payload)this.payloadReader.readValue(json);
/* 46 */     } catch (IOException e) {
/* 47 */       throw decodeException(json);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Header parseHeader(String json) throws JWTDecodeException {
/* 53 */     if (json == null) {
/* 54 */       throw decodeException();
/*    */     }
/*    */     
/*    */     try {
/* 58 */       return (Header)this.headerReader.readValue(json);
/* 59 */     } catch (IOException e) {
/* 60 */       throw decodeException(json);
/*    */     } 
/*    */   }
/*    */   
/*    */   static void addDeserializers(ObjectMapper mapper) {
/* 65 */     SimpleModule module = new SimpleModule();
/* 66 */     module.addDeserializer(Payload.class, (JsonDeserializer)new PayloadDeserializer());
/* 67 */     module.addDeserializer(Header.class, (JsonDeserializer)new HeaderDeserializer());
/* 68 */     mapper.registerModule((Module)module);
/*    */   }
/*    */   
/*    */   static ObjectMapper getDefaultObjectMapper() {
/* 72 */     return DEFAULT_OBJECT_MAPPER;
/*    */   }
/*    */   
/*    */   private static ObjectMapper createDefaultObjectMapper() {
/* 76 */     ObjectMapper mapper = new ObjectMapper();
/* 77 */     mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
/* 78 */     mapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);
/*    */     
/* 80 */     addDeserializers(mapper);
/*    */     
/* 82 */     return mapper;
/*    */   }
/*    */   
/*    */   private static JWTDecodeException decodeException() {
/* 86 */     return decodeException(null);
/*    */   }
/*    */   
/*    */   private static JWTDecodeException decodeException(String json) {
/* 90 */     return new JWTDecodeException(String.format("The string '%s' doesn't have a valid JSON format.", new Object[] { json }));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\JWTParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */