/*     */ package org.apache.bcel.verifier.statics;
/*     */ 
/*     */ import org.apache.bcel.Repository;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.verifier.PassVerifier;
/*     */ import org.apache.bcel.verifier.VerificationResult;
/*     */ import org.apache.bcel.verifier.Verifier;
/*     */ import org.apache.bcel.verifier.exc.LoadingException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Pass1Verifier
/*     */   extends PassVerifier
/*     */ {
/*     */   private JavaClass jc;
/*     */   private final Verifier myOwner;
/*     */   
/*     */   public Pass1Verifier(Verifier owner) {
/*  53 */     this.myOwner = owner;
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
/*     */   public VerificationResult do_verify() {
/*     */     JavaClass jc;
/*     */     try {
/* 126 */       jc = getJavaClass();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 134 */       if (jc != null && !this.myOwner.getClassName().equals(jc.getClassName()) && !jc.getClassName().endsWith(this.myOwner.getClassName())) {
/* 135 */         throw new LoadingException("Wrong name: the internal name of the .class file '" + jc.getClassName() + "' does not match the file's name '" + this.myOwner
/* 136 */             .getClassName() + "'.");
/*     */       }
/* 138 */     } catch (LoadingException|org.apache.bcel.classfile.ClassFormatException e) {
/* 139 */       return new VerificationResult(2, e.getMessage());
/* 140 */     } catch (RuntimeException e) {
/*     */ 
/*     */       
/* 143 */       return new VerificationResult(2, "Parsing via BCEL did not succeed.  exception occurred:\n" + e.toString());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 148 */     if (jc != null) {
/* 149 */       return VerificationResult.VR_OK;
/*     */     }
/*     */ 
/*     */     
/* 153 */     return new VerificationResult(2, "Repository.lookup() failed. FILE NOT FOUND?");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private JavaClass getJavaClass() {
/* 161 */     if (this.jc == null) {
/*     */       try {
/* 163 */         this.jc = Repository.lookupClass(this.myOwner.getClassName());
/* 164 */       } catch (ClassNotFoundException classNotFoundException) {}
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 171 */     return this.jc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getMessages() {
/* 182 */     return ArrayUtils.EMPTY_STRING_ARRAY;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\statics\Pass1Verifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */