/*     */ package com.auth0.jwt.impl;
/*     */ 
/*     */ import com.auth0.jwt.exceptions.JWTDecodeException;
/*     */ import com.auth0.jwt.interfaces.Claim;
/*     */ import com.fasterxml.jackson.axiom.core.JsonParser;
/*     */ import com.fasterxml.jackson.axiom.core.JsonProcessingException;
/*     */ import com.fasterxml.jackson.axiom.core.ObjectCodec;
/*     */ import com.fasterxml.jackson.axiom.core.TreeNode;
/*     */ import com.fasterxml.jackson.axiom.core.type.TypeReference;
/*     */ import com.fasterxml.jackson.axiom.databind.JsonNode;
/*     */ import java.io.IOException;
/*     */ import java.lang.reflect.Array;
/*     */ import java.time.Instant;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ class JsonNodeClaim
/*     */   implements Claim
/*     */ {
/*     */   private final ObjectCodec codec;
/*     */   private final JsonNode data;
/*     */   
/*     */   private JsonNodeClaim(JsonNode node, ObjectCodec codec) {
/*  28 */     this.data = node;
/*  29 */     this.codec = codec;
/*     */   }
/*     */ 
/*     */   
/*     */   public Boolean asBoolean() {
/*  34 */     return (isMissing() || isNull() || !this.data.isBoolean()) ? null : Boolean.valueOf(this.data.asBoolean());
/*     */   }
/*     */ 
/*     */   
/*     */   public Integer asInt() {
/*  39 */     return (isMissing() || isNull() || !this.data.isNumber()) ? null : Integer.valueOf(this.data.asInt());
/*     */   }
/*     */ 
/*     */   
/*     */   public Long asLong() {
/*  44 */     return (isMissing() || isNull() || !this.data.isNumber()) ? null : Long.valueOf(this.data.asLong());
/*     */   }
/*     */ 
/*     */   
/*     */   public Double asDouble() {
/*  49 */     return (isMissing() || isNull() || !this.data.isNumber()) ? null : Double.valueOf(this.data.asDouble());
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/*  54 */     return (isMissing() || isNull() || !this.data.isTextual()) ? null : this.data.asText();
/*     */   }
/*     */ 
/*     */   
/*     */   public Date asDate() {
/*  59 */     if (isMissing() || isNull() || !this.data.canConvertToLong()) {
/*  60 */       return null;
/*     */     }
/*  62 */     long seconds = this.data.asLong();
/*  63 */     return new Date(seconds * 1000L);
/*     */   }
/*     */ 
/*     */   
/*     */   public Instant asInstant() {
/*  68 */     if (isMissing() || isNull() || !this.data.canConvertToLong()) {
/*  69 */       return null;
/*     */     }
/*  71 */     long seconds = this.data.asLong();
/*  72 */     return Instant.ofEpochSecond(seconds);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T[] asArray(Class<T> clazz) throws JWTDecodeException {
/*  78 */     if (isMissing() || isNull() || !this.data.isArray()) {
/*  79 */       return null;
/*     */     }
/*     */     
/*  82 */     T[] arr = (T[])Array.newInstance(clazz, this.data.size());
/*  83 */     for (int i = 0; i < this.data.size(); i++) {
/*     */       try {
/*  85 */         arr[i] = (T)this.codec.treeToValue((TreeNode)this.data.get(i), clazz);
/*  86 */       } catch (JsonProcessingException e) {
/*  87 */         throw new JWTDecodeException("Couldn't map the Claim's array contents to " + clazz.getSimpleName(), e);
/*     */       } 
/*     */     } 
/*  90 */     return arr;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> List<T> asList(Class<T> clazz) throws JWTDecodeException {
/*  95 */     if (isMissing() || isNull() || !this.data.isArray()) {
/*  96 */       return null;
/*     */     }
/*     */     
/*  99 */     List<T> list = new ArrayList<>();
/* 100 */     for (int i = 0; i < this.data.size(); i++) {
/*     */       try {
/* 102 */         list.add((T)this.codec.treeToValue((TreeNode)this.data.get(i), clazz));
/* 103 */       } catch (JsonProcessingException e) {
/* 104 */         throw new JWTDecodeException("Couldn't map the Claim's array contents to " + clazz.getSimpleName(), e);
/*     */       } 
/*     */     } 
/* 107 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Object> asMap() throws JWTDecodeException {
/* 112 */     if (isMissing() || isNull() || !this.data.isObject()) {
/* 113 */       return null;
/*     */     }
/*     */     
/* 116 */     TypeReference<Map<String, Object>> mapType = new TypeReference<Map<String, Object>>() {  }
/*     */       ;
/*     */     
/* 119 */     try { JsonParser parser = this.codec.treeAsTokens((TreeNode)this.data); 
/* 120 */       try { Map<String, Object> map = (Map)parser.readValueAs(mapType);
/* 121 */         if (parser != null) parser.close();  return map; } catch (Throwable throwable) { if (parser != null) try { parser.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException e)
/* 122 */     { throw new JWTDecodeException("Couldn't map the Claim value to Map", e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> T as(Class<T> clazz) throws JWTDecodeException {
/*     */     try {
/* 129 */       if (isMissing() || isNull()) {
/* 130 */         return null;
/*     */       }
/* 132 */       return (T)this.codec.treeToValue((TreeNode)this.data, clazz);
/* 133 */     } catch (JsonProcessingException e) {
/* 134 */       throw new JWTDecodeException("Couldn't map the Claim value to " + clazz.getSimpleName(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isNull() {
/* 140 */     return (!isMissing() && this.data.isNull());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isMissing() {
/* 145 */     return (this.data == null || this.data.isMissingNode());
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 150 */     if (isMissing())
/* 151 */       return "Missing claim"; 
/* 152 */     if (isNull()) {
/* 153 */       return "Null claim";
/*     */     }
/* 155 */     return this.data.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Claim extractClaim(String claimName, Map<String, JsonNode> tree, ObjectCodec objectCodec) {
/* 167 */     JsonNode node = tree.get(claimName);
/* 168 */     return claimFromNode(node, objectCodec);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Claim claimFromNode(JsonNode node, ObjectCodec objectCodec) {
/* 179 */     return new JsonNodeClaim(node, objectCodec);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\JsonNodeClaim.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */