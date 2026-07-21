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
/*    */ public abstract class VerificationException
/*    */   extends VerifierConstraintViolatedException
/*    */ {
/*    */   private static final long serialVersionUID = 8012776320318623652L;
/*    */   
/*    */   VerificationException() {}
/*    */   
/*    */   VerificationException(String message) {
/* 39 */     super(message);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   VerificationException(String message, Throwable initCause) {
/* 46 */     super(message, initCause);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\exc\VerificationException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */