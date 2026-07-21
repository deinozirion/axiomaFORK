/*    */ package org.apache.bcel.verifier;
/*    */ 
/*    */ import org.apache.bcel.classfile.Utility;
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
/*    */ public abstract class NativeVerifier
/*    */ {
/*    */   public static void main(String[] args) {
/* 32 */     if (args.length != 1) {
/* 33 */       System.out.println("Verifier front-end: need exactly one argument.");
/* 34 */       System.exit(1);
/*    */     } 
/* 36 */     int dotclasspos = args[0].lastIndexOf(".class");
/* 37 */     if (dotclasspos != -1) {
/* 38 */       args[0] = args[0].substring(0, dotclasspos);
/*    */     }
/* 40 */     args[0] = Utility.pathToPackage(args[0]);
/*    */     
/*    */     try {
/* 43 */       Class.forName(args[0]);
/* 44 */     } catch (ExceptionInInitializerError eiie) {
/* 45 */       System.out.println("NativeVerifier: ExceptionInInitializerError encountered on '" + args[0] + "'.");
/* 46 */       System.out.println(eiie);
/* 47 */       System.exit(1);
/* 48 */     } catch (LinkageError le) {
/* 49 */       System.out.println("NativeVerifier: LinkageError encountered on '" + args[0] + "'.");
/* 50 */       System.out.println(le);
/* 51 */       System.exit(1);
/* 52 */     } catch (ClassNotFoundException cnfe) {
/* 53 */       System.out.println("NativeVerifier: FILE NOT FOUND: '" + args[0] + "'.");
/* 54 */       System.exit(1);
/* 55 */     } catch (Throwable t) {
/* 56 */       System.out.println("NativeVerifier: Unspecified verification error on '" + args[0] + "'.");
/* 57 */       System.exit(1);
/*    */     } 
/* 59 */     System.out.println("NativeVerifier: Class file '" + args[0] + "' seems to be okay.");
/* 60 */     System.exit(0);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\NativeVerifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */