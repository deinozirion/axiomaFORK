/*    */ package org.antlr.axiom.v4.runtime.misc;
/*    */ 
/*    */ import java.util.concurrent.CancellationException;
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
/*    */ public class ParseCancellationException
/*    */   extends CancellationException
/*    */ {
/*    */   public ParseCancellationException() {}
/*    */   
/*    */   public ParseCancellationException(String message) {
/* 28 */     super(message);
/*    */   }
/*    */   
/*    */   public ParseCancellationException(Throwable cause) {
/* 32 */     initCause(cause);
/*    */   }
/*    */   
/*    */   public ParseCancellationException(String message, Throwable cause) {
/* 36 */     super(message);
/* 37 */     initCause(cause);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\ParseCancellationException.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */