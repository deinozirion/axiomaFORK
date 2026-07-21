/*     */ package com.fasterxml.jackson.axiom.databind.jsonFormatVisitors;
/*     */ 
/*     */ import com.fasterxml.jackson.axiom.annotation.JsonValue;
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
/*     */ public enum JsonValueFormat
/*     */ {
/*  16 */   COLOR("color"),
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  23 */   DATE("date"),
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  30 */   DATE_TIME("date-time"),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  35 */   EMAIL("email"),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  40 */   HOST_NAME("host-name"),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  45 */   IP_ADDRESS("ip-address"),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  50 */   IPV6("ipv6"),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  55 */   PHONE("phone"),
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  61 */   REGEX("regex"),
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  67 */   STYLE("style"),
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  74 */   TIME("time"),
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  79 */   URI("uri"),
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  87 */   UTC_MILLISEC("utc-millisec"),
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  94 */   UUID("uuid");
/*     */   
/*     */   private final String _desc;
/*     */ 
/*     */   
/*     */   JsonValueFormat(String desc) {
/* 100 */     this._desc = desc;
/*     */   }
/*     */   
/*     */   @JsonValue
/*     */   public String toString() {
/* 105 */     return this._desc;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\jsonFormatVisitors\JsonValueFormat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */