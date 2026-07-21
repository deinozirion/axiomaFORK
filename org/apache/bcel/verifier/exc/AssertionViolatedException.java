/*    */ package org.apache.bcel.verifier.exc;
/*    */ 
/*    */ import java.util.Arrays;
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
/*    */ public final class AssertionViolatedException
/*    */   extends RuntimeException
/*    */ {
/*    */   private static final long serialVersionUID = -129822266349567409L;
/*    */   private String detailMessage;
/*    */   
/*    */   public static void main(String[] args) {
/* 32 */     AssertionViolatedException ave = new AssertionViolatedException(Arrays.toString((Object[])args));
/* 33 */     ave.extendMessage("\nFOUND:\n\t", "\nExiting!!\n");
/* 34 */     throw ave;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AssertionViolatedException() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AssertionViolatedException(String message) {
/* 49 */     super(message = "INTERNAL ERROR: " + message);
/* 50 */     this.detailMessage = message;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AssertionViolatedException(String message, Throwable initCause) {
/* 59 */     super(message = "INTERNAL ERROR: " + message, initCause);
/* 60 */     this.detailMessage = message;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void extendMessage(String pre, String post) {
/* 69 */     if (pre == null) {
/* 70 */       pre = "";
/*    */     }
/* 72 */     if (this.detailMessage == null) {
/* 73 */       this.detailMessage = "";
/*    */     }
/* 75 */     if (post == null) {
/* 76 */       post = "";
/*    */     }
/* 78 */     this.detailMessage = pre + this.detailMessage + post;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getMessage() {
/* 88 */     return this.detailMessage;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\exc\AssertionViolatedException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */