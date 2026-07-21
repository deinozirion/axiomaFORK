/*     */ package com.fasterxml.jackson.axiom.core;
/*     */ 
/*     */ import com.fasterxml.jackson.axiom.core.exc.StreamReadException;
/*     */ import com.fasterxml.jackson.axiom.core.util.RequestPayload;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JsonParseException
/*     */   extends StreamReadException
/*     */ {
/*     */   private static final long serialVersionUID = 2L;
/*     */   
/*     */   @Deprecated
/*     */   public JsonParseException(String msg, JsonLocation loc) {
/*  23 */     super(msg, loc, null);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public JsonParseException(String msg, JsonLocation loc, Throwable root) {
/*  28 */     super(msg, loc, root);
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
/*     */ 
/*     */   
/*     */   public JsonParseException(JsonParser p, String msg) {
/*  42 */     super(p, msg);
/*     */   }
/*     */ 
/*     */   
/*     */   public JsonParseException(JsonParser p, String msg, Throwable root) {
/*  47 */     super(p, msg, root);
/*     */   }
/*     */ 
/*     */   
/*     */   public JsonParseException(JsonParser p, String msg, JsonLocation loc) {
/*  52 */     super(p, msg, loc);
/*     */   }
/*     */ 
/*     */   
/*     */   public JsonParseException(JsonParser p, String msg, JsonLocation loc, Throwable root) {
/*  57 */     super(msg, loc, root);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JsonParseException withParser(JsonParser p) {
/*  74 */     this._processor = p;
/*  75 */     return this;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JsonParseException withRequestPayload(RequestPayload payload) {
/*  92 */     this._requestPayload = payload;
/*  93 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public JsonParser getProcessor() {
/*  99 */     return super.getProcessor();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RequestPayload getRequestPayload() {
/* 105 */     return super.getRequestPayload();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getRequestPayloadAsString() {
/* 111 */     return super.getRequestPayloadAsString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMessage() {
/* 117 */     return super.getMessage();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\core\JsonParseException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */