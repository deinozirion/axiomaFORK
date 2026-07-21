/*    */ package com.auth0.jwt.impl;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonGenerator;
/*    */ import com.fasterxml.jackson.axiom.databind.SerializerProvider;
/*    */ import com.fasterxml.jackson.axiom.databind.ser.std.StdSerializer;
/*    */ import java.io.IOException;
/*    */ import java.time.Instant;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ClaimsSerializer<T extends ClaimsHolder>
/*    */   extends StdSerializer<T>
/*    */ {
/*    */   public ClaimsSerializer(Class<T> t) {
/* 21 */     super(t);
/*    */   }
/*    */ 
/*    */   
/*    */   public void serialize(T holder, JsonGenerator gen, SerializerProvider provider) throws IOException {
/* 26 */     gen.writeStartObject();
/* 27 */     for (Map.Entry<String, Object> entry : holder.getClaims().entrySet()) {
/* 28 */       writeClaim(entry, gen);
/*    */     }
/* 30 */     gen.writeEndObject();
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
/*    */   protected void writeClaim(Map.Entry<String, Object> entry, JsonGenerator gen) throws IOException {
/* 43 */     gen.writeFieldName(entry.getKey());
/* 44 */     handleSerialization(entry.getValue(), gen);
/*    */   }
/*    */   
/*    */   private static void handleSerialization(Object value, JsonGenerator gen) throws IOException {
/* 48 */     if (value instanceof Date) {
/* 49 */       gen.writeNumber(dateToSeconds((Date)value));
/* 50 */     } else if (value instanceof Instant) {
/* 51 */       gen.writeNumber(instantToSeconds((Instant)value));
/* 52 */     } else if (value instanceof Map) {
/* 53 */       serializeMap((Map<?, ?>)value, gen);
/* 54 */     } else if (value instanceof List) {
/* 55 */       serializeList((List)value, gen);
/*    */     } else {
/* 57 */       gen.writeObject(value);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static void serializeMap(Map<?, ?> map, JsonGenerator gen) throws IOException {
/* 62 */     gen.writeStartObject();
/* 63 */     for (Map.Entry<?, ?> entry : map.entrySet()) {
/* 64 */       gen.writeFieldName((String)entry.getKey());
/* 65 */       Object value = entry.getValue();
/* 66 */       handleSerialization(value, gen);
/*    */     } 
/* 68 */     gen.writeEndObject();
/*    */   }
/*    */   
/*    */   private static void serializeList(List<?> list, JsonGenerator gen) throws IOException {
/* 72 */     gen.writeStartArray();
/* 73 */     for (Object entry : list) {
/* 74 */       handleSerialization(entry, gen);
/*    */     }
/* 76 */     gen.writeEndArray();
/*    */   }
/*    */   
/*    */   private static long instantToSeconds(Instant instant) {
/* 80 */     return instant.getEpochSecond();
/*    */   }
/*    */   
/*    */   private static long dateToSeconds(Date date) {
/* 84 */     return date.getTime() / 1000L;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\ClaimsSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */