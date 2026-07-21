/*    */ package org.apache.bcel.generic;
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
/*    */ public class ReturnaddressType
/*    */   extends Type
/*    */ {
/* 28 */   public static final ReturnaddressType NO_TARGET = new ReturnaddressType();
/*    */ 
/*    */   
/*    */   private InstructionHandle returnTarget;
/*    */ 
/*    */   
/*    */   private ReturnaddressType() {
/* 35 */     super((byte)16, "<return address>");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ReturnaddressType(InstructionHandle returnTarget) {
/* 42 */     super((byte)16, "<return address targeting " + returnTarget + ">");
/* 43 */     this.returnTarget = returnTarget;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object rat) {
/* 51 */     if (!(rat instanceof ReturnaddressType)) {
/* 52 */       return false;
/*    */     }
/* 54 */     ReturnaddressType that = (ReturnaddressType)rat;
/* 55 */     if (this.returnTarget == null || that.returnTarget == null) {
/* 56 */       return (that.returnTarget == this.returnTarget);
/*    */     }
/* 58 */     return that.returnTarget.equals(this.returnTarget);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InstructionHandle getTarget() {
/* 65 */     return this.returnTarget;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 73 */     if (this.returnTarget == null) {
/* 74 */       return 0;
/*    */     }
/* 76 */     return this.returnTarget.hashCode();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ReturnaddressType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */