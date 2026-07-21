/*    */ package org.antlr.axiom.v4.runtime.misc;
/*    */ 
/*    */ import java.lang.reflect.Method;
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
/*    */ public class TestRig
/*    */ {
/*    */   public static void main(String[] args) {
/*    */     try {
/* 20 */       Class<?> testRigClass = Class.forName("org.antlr.axiom.v4.gui.TestRig");
/* 21 */       System.err.println("Warning: TestRig moved to org.antlr.v4.gui.TestRig; calling automatically");
/*    */       try {
/* 23 */         Method mainMethod = testRigClass.getMethod("main", new Class[] { String[].class });
/* 24 */         mainMethod.invoke(null, new Object[] { args });
/*    */       }
/* 26 */       catch (Exception nsme) {
/* 27 */         System.err.println("Problems calling org.antlr.v4.gui.TestRig.main(args)");
/*    */       }
/*    */     
/* 30 */     } catch (ClassNotFoundException cnfe) {
/* 31 */       System.err.println("Use of TestRig now requires the use of the tool jar, antlr-4.X-complete.jar");
/* 32 */       System.err.println("Maven users need group ID org.antlr and artifact ID antlr4");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\misc\TestRig.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */