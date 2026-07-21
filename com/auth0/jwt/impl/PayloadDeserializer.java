/*    */ package com.auth0.jwt.impl;
/*    */ 
/*    */ import com.auth0.jwt.exceptions.JWTDecodeException;
/*    */ import com.auth0.jwt.interfaces.Payload;
/*    */ import com.fasterxml.jackson.axiom.core.JacksonException;
/*    */ import com.fasterxml.jackson.axiom.core.JsonParser;
/*    */ import com.fasterxml.jackson.axiom.core.JsonProcessingException;
/*    */ import com.fasterxml.jackson.axiom.core.ObjectCodec;
/*    */ import com.fasterxml.jackson.axiom.core.TreeNode;
/*    */ import com.fasterxml.jackson.axiom.core.type.TypeReference;
/*    */ import com.fasterxml.jackson.axiom.databind.DeserializationContext;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonNode;
/*    */ import com.fasterxml.jackson.axiom.databind.deser.std.StdDeserializer;
/*    */ import java.io.IOException;
/*    */ import java.time.Instant;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class PayloadDeserializer
/*    */   extends StdDeserializer<Payload>
/*    */ {
/*    */   PayloadDeserializer() {
/* 29 */     super(Payload.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public Payload deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
/* 34 */     Map<String, JsonNode> tree = (Map<String, JsonNode>)p.getCodec().readValue(p, new TypeReference<Map<String, JsonNode>>() {  }
/*    */       );
/* 36 */     if (tree == null) {
/* 37 */       throw new JWTDecodeException("Parsing the Payload's JSON resulted on a Null map");
/*    */     }
/*    */     
/* 40 */     String issuer = getString(tree, "iss");
/* 41 */     String subject = getString(tree, "sub");
/* 42 */     List<String> audience = getStringOrArray(p.getCodec(), tree, "aud");
/* 43 */     Instant expiresAt = getInstantFromSeconds(tree, "exp");
/* 44 */     Instant notBefore = getInstantFromSeconds(tree, "nbf");
/* 45 */     Instant issuedAt = getInstantFromSeconds(tree, "iat");
/* 46 */     String jwtId = getString(tree, "jti");
/*    */     
/* 48 */     return new PayloadImpl(issuer, subject, audience, expiresAt, notBefore, issuedAt, jwtId, tree, p.getCodec());
/*    */   }
/*    */ 
/*    */   
/*    */   List<String> getStringOrArray(ObjectCodec codec, Map<String, JsonNode> tree, String claimName) throws JWTDecodeException {
/* 53 */     JsonNode node = tree.get(claimName);
/* 54 */     if (node == null || node.isNull() || (!node.isArray() && !node.isTextual())) {
/* 55 */       return null;
/*    */     }
/* 57 */     if (node.isTextual() && !node.asText().isEmpty()) {
/* 58 */       return Collections.singletonList(node.asText());
/*    */     }
/*    */     
/* 61 */     List<String> list = new ArrayList<>(node.size());
/* 62 */     for (int i = 0; i < node.size(); i++) {
/*    */       try {
/* 64 */         list.add((String)codec.treeToValue((TreeNode)node.get(i), String.class));
/* 65 */       } catch (JsonProcessingException e) {
/* 66 */         throw new JWTDecodeException("Couldn't map the Claim's array contents to String", e);
/*    */       } 
/*    */     } 
/* 69 */     return list;
/*    */   }
/*    */   
/*    */   Instant getInstantFromSeconds(Map<String, JsonNode> tree, String claimName) {
/* 73 */     JsonNode node = tree.get(claimName);
/* 74 */     if (node == null || node.isNull()) {
/* 75 */       return null;
/*    */     }
/* 77 */     if (!node.canConvertToLong()) {
/* 78 */       throw new JWTDecodeException(
/* 79 */           String.format("The claim '%s' contained a non-numeric date value.", new Object[] { claimName }));
/*    */     }
/* 81 */     return Instant.ofEpochSecond(node.asLong());
/*    */   }
/*    */   
/*    */   String getString(Map<String, JsonNode> tree, String claimName) {
/* 85 */     JsonNode node = tree.get(claimName);
/* 86 */     if (node == null || node.isNull()) {
/* 87 */       return null;
/*    */     }
/* 89 */     return node.asText(null);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\PayloadDeserializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */