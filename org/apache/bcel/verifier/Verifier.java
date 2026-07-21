/*     */ package org.apache.bcel.verifier;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import org.apache.bcel.Repository;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.classfile.Utility;
/*     */ import org.apache.bcel.verifier.statics.Pass1Verifier;
/*     */ import org.apache.bcel.verifier.statics.Pass2Verifier;
/*     */ import org.apache.bcel.verifier.statics.Pass3aVerifier;
/*     */ import org.apache.bcel.verifier.structurals.Pass3bVerifier;
/*     */ import org.apache.commons.lang3.ArrayUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Verifier
/*     */ {
/*  46 */   static final Verifier[] EMPTY_ARRAY = new Verifier[0];
/*     */   
/*     */   private final String className;
/*     */   
/*     */   private Pass1Verifier p1v;
/*     */   
/*     */   private Pass2Verifier p2v;
/*     */   
/*     */   public static void main(String[] args) {
/*  55 */     System.out.println("JustIce by Enver Haase, (C) 2001-2002.\n<http://bcel.sourceforge.net>\n<https://commons.apache.org/bcel>\n");
/*  56 */     for (int index = 0; index < args.length; index++) {
/*     */       try {
/*  58 */         if (args[index].endsWith(".class")) {
/*  59 */           int dotclasspos = args[index].lastIndexOf(".class");
/*  60 */           if (dotclasspos != -1) {
/*  61 */             args[index] = args[index].substring(0, dotclasspos);
/*     */           }
/*     */         } 
/*  64 */         args[index] = Utility.pathToPackage(args[index]);
/*  65 */         System.out.println("Now verifying: " + args[index] + "\n");
/*  66 */         verifyType(args[index]);
/*  67 */         Repository.clearCache();
/*  68 */         System.gc();
/*  69 */       } catch (ClassNotFoundException e) {
/*  70 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   static void verifyType(String fullyQualifiedClassName) throws ClassNotFoundException {
/*  76 */     Verifier verifier = VerifierFactory.getVerifier(fullyQualifiedClassName);
/*     */     
/*  78 */     VerificationResult verificationResult = verifier.doPass1();
/*  79 */     System.out.println("Pass 1:\n" + verificationResult);
/*  80 */     verificationResult = verifier.doPass2();
/*  81 */     System.out.println("Pass 2:\n" + verificationResult);
/*  82 */     if (verificationResult == VerificationResult.VR_OK) {
/*  83 */       JavaClass jc = Repository.lookupClass(fullyQualifiedClassName);
/*  84 */       for (int i = 0; i < (jc.getMethods()).length; i++) {
/*  85 */         verificationResult = verifier.doPass3a(i);
/*  86 */         System.out.println("Pass 3a, method number " + i + " ['" + jc.getMethods()[i] + "']:\n" + verificationResult);
/*  87 */         verificationResult = verifier.doPass3b(i);
/*  88 */         System.out.println("Pass 3b, method number " + i + " ['" + jc.getMethods()[i] + "']:\n" + verificationResult);
/*     */       } 
/*     */     } 
/*  91 */     System.out.println("Warnings:");
/*  92 */     String[] warnings = verifier.getMessages();
/*  93 */     if (warnings.length == 0) {
/*  94 */       System.out.println("<none>");
/*     */     }
/*  96 */     for (String warning : warnings) {
/*  97 */       System.out.println(warning);
/*     */     }
/*  99 */     System.out.println("\n");
/*     */     
/* 101 */     verifier.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 116 */   private final Map<String, Pass3aVerifier> p3avs = new HashMap<>();
/*     */ 
/*     */   
/* 119 */   private final Map<String, Pass3bVerifier> p3bvs = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verifier(String fullyQualifiedClassName) {
/* 127 */     this.className = fullyQualifiedClassName;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerificationResult doPass1() {
/* 132 */     if (this.p1v == null) {
/* 133 */       this.p1v = new Pass1Verifier(this);
/*     */     }
/* 135 */     return this.p1v.verify();
/*     */   }
/*     */ 
/*     */   
/*     */   public VerificationResult doPass2() {
/* 140 */     if (this.p2v == null) {
/* 141 */       this.p2v = new Pass2Verifier(this);
/*     */     }
/* 143 */     return this.p2v.verify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VerificationResult doPass3a(int methodNo) {
/* 153 */     return ((Pass3aVerifier)this.p3avs.computeIfAbsent(Integer.toString(methodNo), k -> new Pass3aVerifier(this, methodNo))).verify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VerificationResult doPass3b(int methodNo) {
/* 163 */     return ((Pass3bVerifier)this.p3bvs.computeIfAbsent(Integer.toString(methodNo), k -> new Pass3bVerifier(this, methodNo))).verify();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void flush() {
/* 171 */     this.p1v = null;
/* 172 */     this.p2v = null;
/* 173 */     this.p3avs.clear();
/* 174 */     this.p3bvs.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getClassName() {
/* 185 */     return this.className;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getMessages() throws ClassNotFoundException {
/* 193 */     List<String> messages = new ArrayList<>();
/* 194 */     if (this.p1v != null) {
/* 195 */       this.p1v.getMessagesList().forEach(element -> messages.add("Pass 1: " + element));
/*     */     }
/* 197 */     if (this.p2v != null) {
/* 198 */       this.p2v.getMessagesList().forEach(element -> messages.add("Pass 2: " + element));
/*     */     }
/* 200 */     for (Pass3aVerifier pv : this.p3avs.values()) {
/* 201 */       int meth = pv.getMethodNo();
/* 202 */       for (String element : pv.getMessages()) {
/* 203 */         messages.add("Pass 3a, method " + meth + " ('" + Repository.lookupClass(this.className).getMethods()[meth] + "'): " + element);
/*     */       }
/*     */     } 
/* 206 */     for (Pass3bVerifier pv : this.p3bvs.values()) {
/* 207 */       int meth = pv.getMethodNo();
/* 208 */       for (String element : pv.getMessages()) {
/* 209 */         messages.add("Pass 3b, method " + meth + " ('" + Repository.lookupClass(this.className).getMethods()[meth] + "'): " + element);
/*     */       }
/*     */     } 
/*     */     
/* 213 */     return messages.<String>toArray(ArrayUtils.EMPTY_STRING_ARRAY);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\Verifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */