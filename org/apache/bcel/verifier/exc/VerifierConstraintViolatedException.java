/*    */ package org.apache.bcel.verifier.exc;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class VerifierConstraintViolatedException
/*    */   extends RuntimeException
/*    */ {
/*    */   private static final long serialVersionUID = 2946136970490179465L;
/*    */   private String detailMessage;
/*    */   
/*    */   VerifierConstraintViolatedException() {}
/*    */   
/*    */   VerifierConstraintViolatedException(String message) {
/* 42 */     super(message);
/* 43 */     this.detailMessage = message;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   VerifierConstraintViolatedException(String message, Throwable initCause) {
/* 50 */     super(message, initCause);
/* 51 */     this.detailMessage = message;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void extendMessage(String pre, String post) {
/* 60 */     if (pre == null) {
/* 61 */       pre = "";
/*    */     }
/* 63 */     if (this.detailMessage == null) {
/* 64 */       this.detailMessage = "";
/*    */     }
/* 66 */     if (post == null) {
/* 67 */       post = "";
/*    */     }
/* 69 */     this.detailMessage = pre + this.detailMessage + post;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getMessage() {
/* 79 */     return this.detailMessage;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\exc\VerifierConstraintViolatedException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */