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
/*    */ public class L2I
/*    */   extends ConversionInstruction
/*    */ {
/*    */   public L2I() {
/* 29 */     super((short)136);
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
/* 40 */     v.visitTypedInstruction(this);
/* 41 */     v.visitStackProducer(this);
/* 42 */     v.visitStackConsumer(this);
/* 43 */     v.visitConversionInstruction(this);
/* 44 */     v.visitL2I(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\L2I.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */