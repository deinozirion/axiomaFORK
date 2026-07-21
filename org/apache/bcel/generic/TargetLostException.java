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
/*    */ public final class TargetLostException
/*    */   extends Exception
/*    */ {
/*    */   private static final long serialVersionUID = -6857272667645328384L;
/*    */   private final InstructionHandle[] targets;
/*    */   
/*    */   TargetLostException(InstructionHandle[] t, String mesg) {
/* 52 */     super(mesg);
/* 53 */     this.targets = t;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InstructionHandle[] getTargets() {
/* 60 */     return this.targets;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\TargetLostException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */