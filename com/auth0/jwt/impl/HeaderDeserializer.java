/*    */ package com.auth0.jwt.impl;
/*    */ 
/*    */ import com.auth0.jwt.exceptions.JWTDecodeException;
/*    */ import com.auth0.jwt.interfaces.Header;
/*    */ import com.fasterxml.jackson.axiom.core.JacksonException;
/*    */ import com.fasterxml.jackson.axiom.core.JsonParser;
/*    */ import com.fasterxml.jackson.axiom.core.type.TypeReference;
/*    */ import com.fasterxml.jackson.axiom.databind.DeserializationContext;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonNode;
/*    */ import com.fasterxml.jackson.axiom.databind.deser.std.StdDeserializer;
/*    */ import java.io.IOException;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class HeaderDeserializer
/*    */   extends StdDeserializer<Header>
/*    */ {
/*    */   HeaderDeserializer() {
/* 25 */     super(Header.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public Header deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
/* 30 */     Map<String, JsonNode> tree = (Map<String, JsonNode>)p.getCodec().readValue(p, new TypeReference<Map<String, JsonNode>>() {  }
/*    */       );
/* 32 */     if (tree == null) {
/* 33 */       throw new JWTDecodeException("Parsing the Header's JSON resulted on a Null map");
/*    */     }
/*    */     
/* 36 */     String algorithm = getString(tree, "alg");
/* 37 */     String type = getString(tree, "typ");
/* 38 */     String contentType = getString(tree, "cty");
/* 39 */     String keyId = getString(tree, "kid");
/* 40 */     return new BasicHeader(algorithm, type, contentType, keyId, tree, p.getCodec());
/*    */   }
/*    */   
/*    */   String getString(Map<String, JsonNode> tree, String claimName) {
/* 44 */     JsonNode node = tree.get(claimName);
/* 45 */     if (node == null || node.isNull()) {
/* 46 */       return null;
/*    */     }
/* 48 */     return node.asText(null);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\HeaderDeserializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */