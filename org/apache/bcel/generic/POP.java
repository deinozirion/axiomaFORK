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
/*    */ public class POP
/*    */   extends StackInstruction
/*    */   implements PopInstruction
/*    */ {
/*    */   public POP() {
/* 29 */     super((short)87);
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
/* 41 */     v.visitPopInstruction(this);
/* 42 */     v.visitStackInstruction(this);
/* 43 */     v.visitPOP(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\POP.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */