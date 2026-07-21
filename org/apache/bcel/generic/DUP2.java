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
/*    */ public class DUP2
/*    */   extends StackInstruction
/*    */   implements PushInstruction
/*    */ {
/*    */   public DUP2() {
/* 29 */     super((short)92);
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
/* 43 */     v.visitDUP2(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\DUP2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */