/*    */ package org.luaj.vm2.compiler;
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
/*    */ class InstructionPtr
/*    */ {
/*    */   final int[] code;
/*    */   final int idx;
/*    */   
/*    */   InstructionPtr(int[] code, int idx) {
/* 29 */     this.code = code;
/* 30 */     this.idx = idx;
/*    */   }
/*    */   
/*    */   int get() {
/* 34 */     return this.code[this.idx];
/*    */   }
/*    */   
/*    */   void set(int value) {
/* 38 */     this.code[this.idx] = value;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\compiler\InstructionPtr.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */