/*    */ package com.auth0.jwt.impl;
/*    */ 
/*    */ import com.auth0.jwt.interfaces.Claim;
/*    */ import com.auth0.jwt.interfaces.Header;
/*    */ import com.fasterxml.jackson.axiom.core.ObjectCodec;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonNode;
/*    */ import java.io.Serializable;
/*    */ import java.util.Collections;
/*    */ import java.util.Map;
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
/*    */ class BasicHeader
/*    */   implements Header, Serializable
/*    */ {
/*    */   private static final long serialVersionUID = -4659137688548605095L;
/*    */   private final String algorithm;
/*    */   private final String type;
/*    */   private final String contentType;
/*    */   private final String keyId;
/*    */   private final Map<String, JsonNode> tree;
/*    */   private final ObjectCodec objectCodec;
/*    */   
/*    */   BasicHeader(String algorithm, String type, String contentType, String keyId, Map<String, JsonNode> tree, ObjectCodec objectCodec) {
/* 35 */     this.algorithm = algorithm;
/* 36 */     this.type = type;
/* 37 */     this.contentType = contentType;
/* 38 */     this.keyId = keyId;
/* 39 */     this.tree = (tree == null) ? Collections.<String, JsonNode>emptyMap() : Collections.<String, JsonNode>unmodifiableMap(tree);
/* 40 */     this.objectCodec = objectCodec;
/*    */   }
/*    */   
/*    */   Map<String, JsonNode> getTree() {
/* 44 */     return this.tree;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getAlgorithm() {
/* 49 */     return this.algorithm;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getType() {
/* 54 */     return this.type;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getContentType() {
/* 59 */     return this.contentType;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getKeyId() {
/* 64 */     return this.keyId;
/*    */   }
/*    */ 
/*    */   
/*    */   public Claim getHeaderClaim(String name) {
/* 69 */     return JsonNodeClaim.extractClaim(name, this.tree, this.objectCodec);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\BasicHeader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */