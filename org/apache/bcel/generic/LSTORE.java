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
/*    */ public class LSTORE
/*    */   extends StoreInstruction
/*    */ {
/*    */   LSTORE() {
/* 32 */     super((short)55, (short)63);
/*    */   }
/*    */   
/*    */   public LSTORE(int n) {
/* 36 */     super((short)55, (short)63, n);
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
/* 48 */     v.visitLSTORE(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LSTORE.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */