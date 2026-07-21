/*    */ package org.apache.bcel.verifier;
/*    */ 
/*    */ import org.apache.bcel.Repository;
/*    */ import org.apache.bcel.classfile.JavaClass;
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
/*    */ public class TransitiveHull
/*    */   implements VerifierFactoryObserver
/*    */ {
/*    */   private int indent;
/*    */   
/*    */   public static void main(String[] args) {
/* 34 */     if (args.length != 1) {
/* 35 */       System.out.println("Need exactly one argument: The root class to verify.");
/* 36 */       System.exit(1);
/*    */     } 
/* 38 */     int dotclasspos = args[0].lastIndexOf(".class");
/* 39 */     if (dotclasspos != -1) {
/* 40 */       args[0] = args[0].substring(0, dotclasspos);
/*    */     }
/* 42 */     args[0] = Utility.pathToPackage(args[0]);
/* 43 */     TransitiveHull th = new TransitiveHull();
/* 44 */     VerifierFactory.attach(th);
/* 45 */     VerifierFactory.getVerifier(args[0]);
/* 46 */     VerifierFactory.detach(th);
/*    */   }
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
/*    */   public void update(String className) {
/* 59 */     System.gc();
/* 60 */     for (int i = 0; i < this.indent; i++) {
/* 61 */       System.out.print(" ");
/*    */     }
/* 63 */     System.out.println(className);
/* 64 */     this.indent++;
/* 65 */     Verifier v = VerifierFactory.getVerifier(className);
/*    */     
/* 67 */     VerificationResult vr = v.doPass1();
/* 68 */     if (vr != VerificationResult.VR_OK) {
/* 69 */       System.out.println("Pass 1:\n" + vr);
/*    */     }
/* 71 */     vr = v.doPass2();
/* 72 */     if (vr != VerificationResult.VR_OK) {
/* 73 */       System.out.println("Pass 2:\n" + vr);
/*    */     }
/* 75 */     if (vr == VerificationResult.VR_OK) {
/*    */       try {
/* 77 */         JavaClass jc = Repository.lookupClass(v.getClassName());
/* 78 */         for (int j = 0; j < (jc.getMethods()).length; j++) {
/* 79 */           vr = v.doPass3a(j);
/* 80 */           if (vr != VerificationResult.VR_OK) {
/* 81 */             System.out.println(v.getClassName() + ", Pass 3a, method " + j + " ['" + jc.getMethods()[j] + "']:\n" + vr);
/*    */           }
/* 83 */           vr = v.doPass3b(j);
/* 84 */           if (vr != VerificationResult.VR_OK) {
/* 85 */             System.out.println(v.getClassName() + ", Pass 3b, method " + j + " ['" + jc.getMethods()[j] + "']:\n" + vr);
/*    */           }
/*    */         } 
/* 88 */       } catch (ClassNotFoundException e) {
/* 89 */         System.err.println("Could not find class " + v.getClassName() + " in Repository");
/*    */       } 
/*    */     }
/* 92 */     this.indent--;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\TransitiveHull.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */