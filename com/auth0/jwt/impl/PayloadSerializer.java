/*    */ package com.auth0.jwt.impl;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonGenerator;
/*    */ import java.io.IOException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PayloadSerializer
/*    */   extends ClaimsSerializer<PayloadClaimsHolder>
/*    */ {
/*    */   public PayloadSerializer() {
/* 21 */     super(PayloadClaimsHolder.class);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeClaim(Map.Entry<String, Object> entry, JsonGenerator gen) throws IOException {
/* 26 */     if ("aud".equals(entry.getKey())) {
/* 27 */       writeAudience(gen, entry);
/*    */     } else {
/* 29 */       super.writeClaim(entry, gen);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void writeAudience(JsonGenerator gen, Map.Entry<String, Object> e) throws IOException {
/* 38 */     if (e.getValue() instanceof String) {
/* 39 */       gen.writeFieldName(e.getKey());
/* 40 */       gen.writeString((String)e.getValue());
/*    */     } else {
/* 42 */       List<String> audArray = new ArrayList<>();
/* 43 */       if (e.getValue() instanceof String[]) {
/* 44 */         audArray = Arrays.asList((String[])e.getValue());
/* 45 */       } else if (e.getValue() instanceof List) {
/* 46 */         List<?> audList = (List)e.getValue();
/* 47 */         for (Object aud : audList) {
/* 48 */           if (aud instanceof String) {
/* 49 */             audArray.add((String)aud);
/*    */           }
/*    */         } 
/*    */       } 
/* 53 */       if (audArray.size() == 1) {
/* 54 */         gen.writeFieldName(e.getKey());
/* 55 */         gen.writeString(audArray.get(0));
/* 56 */       } else if (audArray.size() > 1) {
/* 57 */         gen.writeFieldName(e.getKey());
/* 58 */         gen.writeStartArray();
/* 59 */         for (String aud : audArray) {
/* 60 */           gen.writeString(aud);
/*    */         }
/* 62 */         gen.writeEndArray();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\PayloadSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */