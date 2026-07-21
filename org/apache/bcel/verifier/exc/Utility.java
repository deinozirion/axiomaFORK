/*    */ package org.apache.bcel.verifier.exc;
/*    */ 
/*    */ import java.io.PrintWriter;
/*    */ import java.io.StringWriter;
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
/*    */ public final class Utility
/*    */ {
/*    */   public static String getStackTrace(Throwable t) {
/* 30 */     StringWriter sw = new StringWriter();
/* 31 */     PrintWriter pw = new PrintWriter(sw);
/* 32 */     t.printStackTrace(pw);
/* 33 */     return sw.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\exc\Utility.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */