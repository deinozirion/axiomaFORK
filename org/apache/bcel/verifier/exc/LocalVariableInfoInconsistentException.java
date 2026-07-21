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
/*    */ public class LocalVariableInfoInconsistentException
/*    */   extends ClassConstraintException
/*    */ {
/*    */   private static final long serialVersionUID = -2833180480144304190L;
/*    */   
/*    */   public LocalVariableInfoInconsistentException() {}
/*    */   
/*    */   public LocalVariableInfoInconsistentException(String message) {
/* 37 */     super(message);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\exc\LocalVariableInfoInconsistentException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */