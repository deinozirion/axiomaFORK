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
/*    */ public class DUP
/*    */   extends StackInstruction
/*    */   implements PushInstruction
/*    */ {
/*    */   public DUP() {
/* 29 */     super((short)89);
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
/* 40 */     v.visitStackProducer(this);
/* 41 */     v.visitPushInstruction(this);
/* 42 */     v.visitStackInstruction(this);
/* 43 */     v.visitDUP(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\DUP.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */