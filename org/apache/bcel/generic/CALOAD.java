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
/*    */ public class CALOAD
/*    */   extends ArrayInstruction
/*    */   implements StackProducer
/*    */ {
/*    */   public CALOAD() {
/* 32 */     super((short)52);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void accept(Visitor v) {
/* 43 */     v.visitStackProducer(this);
/* 44 */     v.visitExceptionThrower(this);
/* 45 */     v.visitTypedInstruction(this);
/* 46 */     v.visitArrayInstruction(this);
/* 47 */     v.visitCALOAD(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\CALOAD.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */