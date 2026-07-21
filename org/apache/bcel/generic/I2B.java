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
/*    */ public class I2B
/*    */   extends ConversionInstruction
/*    */ {
/*    */   public I2B() {
/* 32 */     super((short)145);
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
/* 43 */     v.visitTypedInstruction(this);
/* 44 */     v.visitStackProducer(this);
/* 45 */     v.visitStackConsumer(this);
/* 46 */     v.visitConversionInstruction(this);
/* 47 */     v.visitI2B(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\I2B.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */