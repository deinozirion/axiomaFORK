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
/*    */ public class SWAP
/*    */   extends StackInstruction
/*    */   implements StackConsumer, StackProducer
/*    */ {
/*    */   public SWAP() {
/* 29 */     super((short)95);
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
/* 40 */     v.visitStackConsumer(this);
/* 41 */     v.visitStackProducer(this);
/* 42 */     v.visitStackInstruction(this);
/* 43 */     v.visitSWAP(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\SWAP.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */