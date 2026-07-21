/*    */ package com.fasterxml.jackson.axiom.databind;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonLocation;
/*    */ import com.fasterxml.jackson.axiom.core.JsonProcessingException;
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
/*    */ public abstract class DatabindException
/*    */   extends JsonProcessingException
/*    */ {
/*    */   private static final long serialVersionUID = 3L;
/*    */   
/*    */   protected DatabindException(String msg, JsonLocation loc, Throwable rootCause) {
/* 22 */     super(msg, loc, rootCause);
/*    */   }
/*    */   
/*    */   protected DatabindException(String msg) {
/* 26 */     super(msg);
/*    */   }
/*    */   
/*    */   protected DatabindException(String msg, JsonLocation loc) {
/* 30 */     this(msg, loc, null);
/*    */   }
/*    */   
/*    */   protected DatabindException(String msg, Throwable rootCause) {
/* 34 */     this(msg, null, rootCause);
/*    */   }
/*    */   
/*    */   public abstract void prependPath(Object paramObject, String paramString);
/*    */   
/*    */   public abstract void prependPath(Object paramObject, int paramInt);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\DatabindException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */