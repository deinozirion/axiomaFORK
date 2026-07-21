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
/*    */ public class LLOAD
/*    */   extends LoadInstruction
/*    */ {
/*    */   LLOAD() {
/* 32 */     super((short)22, (short)30);
/*    */   }
/*    */   
/*    */   public LLOAD(int n) {
/* 36 */     super((short)22, (short)30, n);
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
/* 47 */     super.accept(v);
/* 48 */     v.visitLLOAD(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LLOAD.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */