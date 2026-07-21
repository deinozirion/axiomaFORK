/*     */ package org.apache.bcel.verifier;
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
/*     */ public class VerificationResult
/*     */ {
/*     */   public static final int VERIFIED_NOTYET = 0;
/*     */   public static final int VERIFIED_OK = 1;
/*     */   public static final int VERIFIED_REJECTED = 2;
/*     */   private static final String VERIFIED_NOTYET_MSG = "Not yet verified.";
/*     */   private static final String VERIFIED_OK_MSG = "Passed verification.";
/*  49 */   public static final VerificationResult VR_NOTYET = new VerificationResult(0, "Not yet verified.");
/*     */ 
/*     */   
/*  52 */   public static final VerificationResult VR_OK = new VerificationResult(1, "Passed verification.");
/*     */ 
/*     */   
/*     */   private final int numeric;
/*     */ 
/*     */   
/*     */   private final String detailMessage;
/*     */ 
/*     */   
/*     */   public VerificationResult(int status, String message) {
/*  62 */     this.numeric = status;
/*  63 */     this.detailMessage = message;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  71 */     if (!(o instanceof VerificationResult)) {
/*  72 */       return false;
/*     */     }
/*  74 */     VerificationResult other = (VerificationResult)o;
/*  75 */     return (other.numeric == this.numeric && other.detailMessage.equals(this.detailMessage));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMessage() {
/*  80 */     return this.detailMessage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStatus() {
/*  87 */     return this.numeric;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  95 */     return this.numeric ^ this.detailMessage.hashCode();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 103 */     String ret = "";
/* 104 */     if (this.numeric == 0) {
/* 105 */       ret = "VERIFIED_NOTYET";
/*     */     }
/* 107 */     if (this.numeric == 1) {
/* 108 */       ret = "VERIFIED_OK";
/*     */     }
/* 110 */     if (this.numeric == 2) {
/* 111 */       ret = "VERIFIED_REJECTED";
/*     */     }
/* 113 */     ret = ret + "\n" + this.detailMessage + "\n";
/* 114 */     return ret;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\verifier\VerificationResult.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */