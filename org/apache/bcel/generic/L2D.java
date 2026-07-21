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
/*    */ public class L2D
/*    */   extends ConversionInstruction
/*    */ {
/*    */   public L2D() {
/* 29 */     super((short)138);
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
/* 44 */     v.visitL2D(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\L2D.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */