/*    */ package com.fasterxml.jackson.axiom.core;
/*    */ 
/*    */ import java.io.IOException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class JacksonException
/*    */   extends IOException
/*    */ {
/*    */   private static final long serialVersionUID = 123L;
/*    */   
/*    */   protected JacksonException(String msg) {
/* 18 */     super(msg);
/*    */   }
/*    */   
/*    */   protected JacksonException(Throwable t) {
/* 22 */     super(t);
/*    */   }
/*    */   
/*    */   protected JacksonException(String msg, Throwable rootCause) {
/* 26 */     super(msg, rootCause);
/*    */   }
/*    */   
/*    */   public abstract JsonLocation getLocation();
/*    */   
/*    */   public abstract String getOriginalMessage();
/*    */   
/*    */   public abstract Object getProcessor();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\core\JacksonException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */